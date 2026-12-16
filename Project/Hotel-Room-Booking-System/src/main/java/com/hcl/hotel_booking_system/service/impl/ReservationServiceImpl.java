
package com.hcl.hotel_booking_system.service.impl;

import com.hcl.hotel_booking_system.dto.request.ReservationRequest;
import com.hcl.hotel_booking_system.dto.response.ReservationResponse;
import com.hcl.hotel_booking_system.entity.*;
import com.hcl.hotel_booking_system.enums.*;
import com.hcl.hotel_booking_system.exception.ResourceNotFoundException;
import com.hcl.hotel_booking_system.repository.*;
import com.hcl.hotel_booking_system.service.ReservationService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.access.AccessDeniedException;

import java.math.BigDecimal;
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
@Transactional
public class ReservationServiceImpl implements ReservationService {

    private static final List<ReservationStatus> BLOCKING = List.of(
            ReservationStatus.PENDING_PAYMENT,
            ReservationStatus.CONFIRMED,
            ReservationStatus.CHECKED_IN
    );

    private final ReservationRepository reservations;
    private final GuestRepository guests;
    private final RoomTypeRepository roomTypes;
    private final RatePlanRepository rates;
    private final RoomRepository rooms;

    public ReservationServiceImpl(
            ReservationRepository reservations,
            GuestRepository guests,
            RoomTypeRepository roomTypes,
            RatePlanRepository rates,
            RoomRepository rooms) {

        this.reservations = reservations;
        this.guests = guests;
        this.roomTypes = roomTypes;
        this.rates = rates;
        this.rooms = rooms;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponse> searchAvailability(
            LocalDate in, LocalDate out, int adults, int children) {

        validateDates(in, out);

        if (adults < 1 || children < 0) {
            throw new IllegalArgumentException("Guest count is invalid");
        }

        return roomTypes.findAll().stream()
                .filter(t -> Boolean.TRUE.equals(t.getActive())
                        && t.getMaxOccupancy() >= adults + children)
                .filter(t -> {
                    long total = rooms.findAll().stream()
                            .filter(r -> Boolean.TRUE.equals(r.getActive())
                                    && r.getRoomType().getId().equals(t.getId())
                                    && r.getStatus() != RoomStatus.MAINTENANCE
                                    && r.getStatus() != RoomStatus.CLEANING)
                            .count();

                    long booked = reservations.countOverlapping(
                            t.getId(), in, out, BLOCKING);

                    return total > booked;
                })
                .map(t -> new ReservationResponse(
                        null, null, null, null,
                        t.getId(), t.getName(), null, null,
                        in, out, adults, children, null, null, null))
                .toList();
    }

    @Override
    public ReservationResponse create(
            ReservationRequest q, String email, Role role) {

        validateDates(q.checkInDate(), q.checkOutDate());

        Guest guest;

        if (role == Role.GUEST) {
            guest = guests.findByEmailIgnoreCase(email)
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Guest profile not found for your account"));
        } else {
            guest = guests.findById(q.guestId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Guest not found: " + q.guestId()));
        }

        RoomType type = roomTypes.findById(q.roomTypeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Room type not found: " + q.roomTypeId()));

        RatePlan rate = rates.findById(q.ratePlanId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Rate plan not found: " + q.ratePlanId()));

        if (!Boolean.TRUE.equals(type.getActive())
                || !Boolean.TRUE.equals(rate.getActive())) {
            throw new IllegalArgumentException(
                    "Room type and rate plan must be active");
        }

        if (!rate.getRoomType().getId().equals(type.getId())) {
            throw new IllegalArgumentException(
                    "Rate plan does not belong to the selected room type");
        }

        if (q.adults() + q.children() > type.getMaxOccupancy()) {
            throw new IllegalArgumentException(
                    "Guest count exceeds room type maximum occupancy");
        }

        if ((rate.getStartDate() != null
                && q.checkInDate().isBefore(rate.getStartDate()))
                || (rate.getEndDate() != null
                && q.checkOutDate().isAfter(rate.getEndDate().plusDays(1)))) {
            throw new IllegalArgumentException(
                    "Rate plan is not valid for the selected dates");
        }

        long totalRooms = rooms.findAll().stream()
                .filter(r -> Boolean.TRUE.equals(r.getActive())
                        && r.getRoomType().getId().equals(type.getId())
                        && r.getStatus() != RoomStatus.MAINTENANCE
                        && r.getStatus() != RoomStatus.CLEANING)
                .count();

        long booked = reservations.countOverlapping(
                type.getId(), q.checkInDate(), q.checkOutDate(), BLOCKING);

        if (totalRooms <= booked) {
            throw new IllegalArgumentException(
                    "No rooms available for the selected dates");
        }

        long nights = ChronoUnit.DAYS.between(
                q.checkInDate(), q.checkOutDate());

        Reservation r = new Reservation();

        r.setConfirmationNumber(
                "HTL-" + UUID.randomUUID()
                        .toString().substring(0, 8).toUpperCase());

        r.setGuest(guest);
        r.setRoomType(type);
        r.setRatePlan(rate);
        r.setCheckInDate(q.checkInDate());
        r.setCheckOutDate(q.checkOutDate());
        r.setAdults(q.adults());
        r.setChildren(q.children());

        r.setTotalAmount(
                rate.getBasePrice().multiply(BigDecimal.valueOf(nights)));

        r.setStatus(ReservationStatus.PENDING_PAYMENT);
        r.setHoldExpiresAt(LocalDateTime.now().plusMinutes(15));

        return map(reservations.save(r));
    }

    @Override
    @Transactional(readOnly = true)
    public ReservationResponse get(Long id, String email, Role role) {

        Reservation reservation = find(id);
        checkOwnership(reservation, email, role);

        return map(reservation);
    }

    @Override
    @Transactional(readOnly = true)
    public ReservationResponse getByConfirmation(
            String confirmation, String email, Role role) {

        Reservation reservation = reservations
                .findByConfirmationNumber(confirmation)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Reservation not found: " + confirmation));

        checkOwnership(reservation, email, role);

        return map(reservation);
    }

    @Override
    public ReservationResponse confirm(Long id, String email, Role role) {

        Reservation r = find(id);
        checkOwnership(r, email, role);

        if (r.getStatus() != ReservationStatus.PENDING_PAYMENT) {
            throw new IllegalArgumentException(
                    "Only pending reservations can be confirmed");
        }

        if (r.getHoldExpiresAt().isBefore(LocalDateTime.now())) {
            r.setStatus(ReservationStatus.EXPIRED);
            return map(reservations.save(r));
        }

        r.setStatus(ReservationStatus.CONFIRMED);

        return map(reservations.save(r));
    }

    @Override
    public ReservationResponse cancel(Long id, String email, Role role) {

        Reservation r = find(id);
        checkOwnership(r, email, role);

        if (r.getStatus() == ReservationStatus.CHECKED_IN
                || r.getStatus() == ReservationStatus.CHECKED_OUT) {
            throw new IllegalArgumentException(
                    "Cannot cancel a checked-in or checked-out reservation");
        }

        r.setStatus(ReservationStatus.CANCELLED);

        return map(reservations.save(r));
    }

    @Override
    public void expirePendingHolds() {

        reservations.findByStatusAndHoldExpiresAtBefore(
                ReservationStatus.PENDING_PAYMENT,
                LocalDateTime.now()
        ).forEach(r -> {
            r.setStatus(ReservationStatus.EXPIRED);
            reservations.save(r);
        });
    }

    private void checkOwnership(
            Reservation reservation, String email, Role role) {

        if (role == Role.GUEST
                && !reservation.getGuest().getEmail()
                        .equalsIgnoreCase(email)) {

            throw new AccessDeniedException(
                    "You are not authorized to access this reservation");
        }
    }

    private Reservation find(Long id) {

        return reservations.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Reservation not found: " + id));
    }

    private void validateDates(LocalDate in, LocalDate out) {

        if (in == null || out == null
                || !out.isAfter(in)
                || in.isBefore(LocalDate.now())) {

            throw new IllegalArgumentException(
                    "Check-out must be after check-in and check-in cannot be in the past");
        }
    }

    private ReservationResponse map(Reservation r) {

        return new ReservationResponse(
                r.getId(),
                r.getConfirmationNumber(),
                r.getGuest().getId(),
                r.getGuest().getFirstName() + " "
                        + r.getGuest().getLastName(),
                r.getRoomType().getId(),
                r.getRoomType().getName(),
                r.getRoom() == null ? null : r.getRoom().getId(),
                r.getRoom() == null ? null : r.getRoom().getRoomNumber(),
                r.getCheckInDate(),
                r.getCheckOutDate(),
                r.getAdults(),
                r.getChildren(),
                r.getTotalAmount(),
                r.getStatus(),
                r.getHoldExpiresAt()
        );
    }
}
