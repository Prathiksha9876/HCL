
package com.hcl.hotel_booking_system.service.impl;

import com.hcl.hotel_booking_system.dto.request.ReservationRequest;
import com.hcl.hotel_booking_system.entity.Guest;
import com.hcl.hotel_booking_system.entity.RatePlan;
import com.hcl.hotel_booking_system.entity.Reservation;
import com.hcl.hotel_booking_system.entity.Room;
import com.hcl.hotel_booking_system.entity.RoomType;
import com.hcl.hotel_booking_system.enums.ReservationStatus;
import com.hcl.hotel_booking_system.enums.Role;
import com.hcl.hotel_booking_system.enums.RoomStatus;
import com.hcl.hotel_booking_system.repository.GuestRepository;
import com.hcl.hotel_booking_system.repository.RatePlanRepository;
import com.hcl.hotel_booking_system.repository.ReservationRepository;
import com.hcl.hotel_booking_system.repository.RoomRepository;
import com.hcl.hotel_booking_system.repository.RoomTypeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.access.AccessDeniedException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import org.mockito.ArgumentCaptor;

@ExtendWith(MockitoExtension.class)
class ReservationServiceImplTest {

    @Mock
    private ReservationRepository reservations;

    @Mock
    private GuestRepository guests;

    @Mock
    private RoomTypeRepository roomTypes;

    @Mock
    private RatePlanRepository rates;

    @Mock
    private RoomRepository rooms;

    @InjectMocks
    private ReservationServiceImpl service;

    @Test
    void createShouldCreateReservationForGuest() {

        LocalDate checkIn = LocalDate.now().plusDays(2);
        LocalDate checkOut = checkIn.plusDays(2);

        Guest guest = new Guest();
        guest.setId(10L);
        guest.setFirstName("Asha");
        guest.setLastName("Kumar");
        guest.setEmail("asha@example.com");

        RoomType type = new RoomType();
        type.setId(1L);
        type.setName("Deluxe");
        type.setMaxOccupancy(3);
        type.setActive(true);

        RatePlan rate = new RatePlan();
        rate.setRoomType(type);
        rate.setBasePrice(new BigDecimal("4500"));
        rate.setActive(true);
        rate.setStartDate(checkIn.minusDays(10));
        rate.setEndDate(checkOut.plusDays(10));

        Room room = new Room();
        room.setId(1L);
        room.setRoomType(type);
        room.setActive(true);
        room.setStatus(RoomStatus.AVAILABLE);

        ReservationRequest request = new ReservationRequest(
                10L, 1L, 1L,
                checkIn, checkOut, 2, 0
        );

        when(guests.findByEmailIgnoreCase("asha@example.com"))
                .thenReturn(Optional.of(guest));

        when(roomTypes.findById(1L))
                .thenReturn(Optional.of(type));

        when(rates.findById(1L))
                .thenReturn(Optional.of(rate));

        when(rooms.findAll())
                .thenReturn(List.of(room));

        when(reservations.countOverlapping(any(), any(), any(), any()))
                .thenReturn(0L);

        when(reservations.save(any(Reservation.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        var response = service.create(
                request, "asha@example.com", Role.GUEST
        );

        assertEquals("Asha Kumar", response.guestName());
        assertEquals("Deluxe", response.roomTypeName());
        assertEquals(new BigDecimal("9000"), response.totalAmount());
        assertEquals(
                ReservationStatus.PENDING_PAYMENT,
                response.status()
        );
        assertTrue(response.confirmationNumber().startsWith("HTL-"));

        ArgumentCaptor<Reservation> captor =
                ArgumentCaptor.forClass(Reservation.class);

        verify(reservations).save(captor.capture());

        Reservation savedReservation = captor.getValue();

        assertNotNull(savedReservation);
        assertEquals(guest, savedReservation.getGuest());
        assertEquals(type, savedReservation.getRoomType());
        assertEquals(
                ReservationStatus.PENDING_PAYMENT,
                savedReservation.getStatus()
        );
    }

    @Test
    void createShouldRejectInvalidDates() {

        LocalDate checkIn = LocalDate.now().plusDays(2);

        ReservationRequest request = new ReservationRequest(
                10L, 1L, 1L,
                checkIn, checkIn, 2, 0
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> service.create(
                        request, "asha@example.com", Role.GUEST
                )
        );

        verify(reservations, never()).save(any(Reservation.class));
    }

    @Test
    void getShouldRejectReservationOwnedByAnotherGuest() {

        Guest owner = new Guest();
        owner.setId(10L);
        owner.setEmail("owner@example.com");

        RoomType type = new RoomType();
        type.setId(1L);
        type.setName("Deluxe");

        Reservation reservation = new Reservation();
        reservation.setGuest(owner);
        reservation.setRoomType(type);

        when(reservations.findById(1L))
                .thenReturn(Optional.of(reservation));

        assertThrows(
                AccessDeniedException.class,
                () -> service.get(
                        1L, "another@example.com", Role.GUEST
                )
        );
    }

    @Test
    void confirmShouldChangePendingReservationToConfirmed() {

        Guest guest = new Guest();
        guest.setId(10L);
        guest.setFirstName("Asha");
        guest.setLastName("Kumar");
        guest.setEmail("asha@example.com");

        RoomType type = new RoomType();
        type.setId(1L);
        type.setName("Deluxe");

        Reservation reservation = new Reservation();
        reservation.setGuest(guest);
        reservation.setRoomType(type);
        reservation.setStatus(ReservationStatus.PENDING_PAYMENT);
        reservation.setHoldExpiresAt(
                LocalDateTime.now().plusMinutes(10)
        );

        when(reservations.findById(1L))
                .thenReturn(Optional.of(reservation));

        when(reservations.save(any(Reservation.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        var response = service.confirm(
                1L, "admin@example.com", Role.ADMIN
        );

        assertEquals(
                ReservationStatus.CONFIRMED,
                response.status()
        );

        verify(reservations).save(reservation);
    }

    @Test
    void cancelShouldRejectCheckedInReservation() {

        Guest guest = new Guest();
        guest.setId(10L);
        guest.setFirstName("Asha");
        guest.setLastName("Kumar");
        guest.setEmail("asha@example.com");

        RoomType type = new RoomType();
        type.setId(1L);
        type.setName("Deluxe");

        Reservation reservation = new Reservation();
        reservation.setGuest(guest);
        reservation.setRoomType(type);
        reservation.setStatus(ReservationStatus.CHECKED_IN);

        when(reservations.findById(1L))
                .thenReturn(Optional.of(reservation));

        assertThrows(
                IllegalArgumentException.class,
                () -> service.cancel(
                        1L, "admin@example.com", Role.ADMIN
                )
        );

        verify(reservations, never()).save(any(Reservation.class));
    }
}
