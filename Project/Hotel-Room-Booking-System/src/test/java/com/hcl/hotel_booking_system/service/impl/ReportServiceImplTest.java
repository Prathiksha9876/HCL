
package com.hcl.hotel_booking_system.service.impl;

import com.hcl.hotel_booking_system.dto.response.AdrReportResponse;
import com.hcl.hotel_booking_system.dto.response.OccupancyReportResponse;
import com.hcl.hotel_booking_system.entity.Reservation;
import com.hcl.hotel_booking_system.entity.Room;
import com.hcl.hotel_booking_system.enums.ReservationStatus;
import com.hcl.hotel_booking_system.repository.ReservationRepository;
import com.hcl.hotel_booking_system.repository.RoomRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReportServiceImplTest {

    @Mock
    private RoomRepository rooms;

    @Mock
    private ReservationRepository reservations;

    @InjectMocks
    private ReportServiceImpl reportService;

    // Helper method to create a room
    private Room createRoom(boolean active) {
        Room room = new Room();
        room.setActive(active);
        return room;
    }

    // Helper method to create a reservation
    private Reservation createReservation(
            ReservationStatus status,
            LocalDate checkIn,
            LocalDate checkOut,
            String amount) {

        Reservation reservation = new Reservation();
        reservation.setStatus(status);
        reservation.setCheckInDate(checkIn);
        reservation.setCheckOutDate(checkOut);
        reservation.setTotalAmount(new BigDecimal(amount));

        return reservation;
    }

    // 1. Occupancy percentage with active and inactive rooms
    @Test
    void occupancy_shouldCalculatePercentageUsingOnlyActiveRooms() {

        LocalDate date = LocalDate.of(2026, 12, 28);

        when(rooms.findAll()).thenReturn(List.of(
                createRoom(true),
                createRoom(true),
                createRoom(true),
                createRoom(false)
        ));

        when(reservations.findOccupyingOn(
                date, List.of(ReservationStatus.CHECKED_IN)))
                .thenReturn(List.of(new Reservation()));

        OccupancyReportResponse response = reportService.occupancy(date);

        assertEquals(date, response.date());
        assertEquals(3, response.totalRooms());
        assertEquals(1, response.occupiedRooms());
        assertEquals(new BigDecimal("33.33"),
                response.occupancyPercentage());
    }

    // 2. No active rooms
    @Test
    void occupancy_shouldReturnZeroWhenNoActiveRoomsExist() {

        LocalDate date = LocalDate.of(2026, 12, 28);

        when(rooms.findAll()).thenReturn(List.of(
                createRoom(false),
                createRoom(false)
        ));

        when(reservations.findOccupyingOn(
                date, List.of(ReservationStatus.CHECKED_IN)))
                .thenReturn(List.of());

        OccupancyReportResponse response = reportService.occupancy(date);

        assertEquals(0, response.totalRooms());
        assertEquals(0, response.occupiedRooms());
        assertEquals(BigDecimal.ZERO, response.occupancyPercentage());
    }

    // 3. No occupied rooms
    @Test
    void occupancy_shouldReturnZeroPercentageWhenNoRoomsAreOccupied() {

        LocalDate date = LocalDate.of(2026, 12, 28);

        when(rooms.findAll()).thenReturn(List.of(
                createRoom(true),
                createRoom(true)
        ));

        when(reservations.findOccupyingOn(
                date, List.of(ReservationStatus.CHECKED_IN)))
                .thenReturn(List.of());

        OccupancyReportResponse response = reportService.occupancy(date);

        assertEquals(2, response.totalRooms());
        assertEquals(0, response.occupiedRooms());
        assertEquals(0, response.occupancyPercentage().compareTo(BigDecimal.ZERO));
    }

    // 4. Calculate ADR using checked-out reservations
    @Test
    void adr_shouldCalculateRevenueAndAverageDailyRate() {

        LocalDate from = LocalDate.of(2026, 12, 1);
        LocalDate to = LocalDate.of(2026, 12, 31);

        Reservation first = createReservation(
                ReservationStatus.CHECKED_OUT,
                LocalDate.of(2026, 12, 5),
                LocalDate.of(2026, 12, 7),
                "10000"
        );

        Reservation second = createReservation(
                ReservationStatus.CHECKED_OUT,
                LocalDate.of(2026, 12, 10),
                LocalDate.of(2026, 12, 13),
                "9000"
        );

        when(reservations.findAll()).thenReturn(List.of(first, second));

        AdrReportResponse response = reportService.adr(from, to);

        assertEquals(from, response.fromDate());
        assertEquals(to, response.toDate());
        assertEquals(2, response.checkedOutReservations());
        assertEquals(new BigDecimal("19000"), response.roomRevenue());
        assertEquals(new BigDecimal("3800.00"), response.adr());
    }

    // 5. Ignore reservations that are not checked out
    @Test
    void adr_shouldIgnoreReservationsThatAreNotCheckedOut() {

        LocalDate from = LocalDate.of(2026, 12, 1);
        LocalDate to = LocalDate.of(2026, 12, 31);

        Reservation confirmed = createReservation(
                ReservationStatus.CONFIRMED,
                LocalDate.of(2026, 12, 5),
                LocalDate.of(2026, 12, 7),
                "10000"
        );

        Reservation checkedOut = createReservation(
                ReservationStatus.CHECKED_OUT,
                LocalDate.of(2026, 12, 10),
                LocalDate.of(2026, 12, 12),
                "6000"
        );

        when(reservations.findAll())
                .thenReturn(List.of(confirmed, checkedOut));

        AdrReportResponse response = reportService.adr(from, to);

        assertEquals(1, response.checkedOutReservations());
        assertEquals(new BigDecimal("6000"), response.roomRevenue());
        assertEquals(new BigDecimal("3000.00"), response.adr());
    }

    // 6. No matching reservations
    @Test
    void adr_shouldReturnZeroValuesWhenNoReservationsMatch() {

        LocalDate from = LocalDate.of(2026, 12, 1);
        LocalDate to = LocalDate.of(2026, 12, 31);

        when(reservations.findAll()).thenReturn(List.of());

        AdrReportResponse response = reportService.adr(from, to);

        assertEquals(0, response.checkedOutReservations());
        assertEquals(BigDecimal.ZERO, response.roomRevenue());
        assertEquals(BigDecimal.ZERO, response.adr());
    }

    // 7. Zero room nights
    @Test
    void adr_shouldReturnZeroWhenRoomNightsAreZero() {

        LocalDate from = LocalDate.of(2026, 12, 1);
        LocalDate to = LocalDate.of(2026, 12, 31);

        Reservation reservation = createReservation(
                ReservationStatus.CHECKED_OUT,
                LocalDate.of(2026, 12, 10),
                LocalDate.of(2026, 12, 10),
                "5000"
        );

        when(reservations.findAll()).thenReturn(List.of(reservation));

        AdrReportResponse response = reportService.adr(from, to);

        assertEquals(1, response.checkedOutReservations());
        assertEquals(new BigDecimal("5000"), response.roomRevenue());
        assertEquals(BigDecimal.ZERO, response.adr());
    }

    // 8. Null from date
    @Test
    void adr_shouldThrowExceptionWhenFromDateIsNull() {

        LocalDate to = LocalDate.of(2026, 12, 31);

        assertThrows(IllegalArgumentException.class,
                () -> reportService.adr(null, to));
    }

    // 9. Null to date
    @Test
    void adr_shouldThrowExceptionWhenToDateIsNull() {

        LocalDate from = LocalDate.of(2026, 12, 1);

        assertThrows(IllegalArgumentException.class,
                () -> reportService.adr(from, null));
    }

    // 10. Invalid date range
    @Test
    void adr_shouldThrowExceptionWhenToDateIsBeforeFromDate() {

        LocalDate from = LocalDate.of(2026, 12, 31);
        LocalDate to = LocalDate.of(2026, 12, 1);

        assertThrows(IllegalArgumentException.class,
                () -> reportService.adr(from, to));
    }
}
