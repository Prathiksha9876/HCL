
package com.hcl.hotel_booking_system.service.impl;

import com.hcl.hotel_booking_system.dto.request.FolioChargeRequest;
import com.hcl.hotel_booking_system.dto.response.*;
import com.hcl.hotel_booking_system.entity.*;
import com.hcl.hotel_booking_system.enums.*;
import com.hcl.hotel_booking_system.exception.ResourceNotFoundException;
import com.hcl.hotel_booking_system.repository.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FrontDeskServiceImplTest {

    @Mock
    private ReservationRepository reservations;

    @Mock
    private RoomRepository rooms;

    @Mock
    private FolioChargeRepository charges;

    @InjectMocks
    private FrontDeskServiceImpl frontDeskService;

    private Reservation reservation;
    private Guest guest;
    private RoomType roomType;
    private Room room;

    @BeforeEach
    void setUp() {

        guest = new Guest();
        guest.setId(1L);
        guest.setFirstName("John");
        guest.setLastName("David");

        roomType = new RoomType();
        roomType.setId(1L);
        roomType.setName("Deluxe Premium");

        room = new Room();
        room.setId(101L);
        room.setRoomNumber("101");
        room.setRoomType(roomType);
        room.setStatus(RoomStatus.AVAILABLE);
        room.setActive(true);

        reservation = new Reservation();
        reservation.setConfirmationNumber("HTL-TEST123");
        reservation.setGuest(guest);
        reservation.setRoomType(roomType);
        reservation.setRoom(null);
        reservation.setCheckInDate(LocalDate.now());
        reservation.setCheckOutDate(LocalDate.now().plusDays(2));
        reservation.setAdults(2);
        reservation.setChildren(0);
        reservation.setTotalAmount(new BigDecimal("10000.00"));
        reservation.setStatus(ReservationStatus.CONFIRMED);
    }

    // 1. Successful check-in
    @Test
    void checkIn_Success() {

        when(reservations.findById(1L))
                .thenReturn(Optional.of(reservation));

        when(rooms.findById(101L))
                .thenReturn(Optional.of(room));

        ReservationResponse response =
                frontDeskService.checkIn(1L, 101L);

        assertNotNull(response);
        assertEquals(ReservationStatus.CHECKED_IN, response.status());
        assertEquals(101L, response.roomId());
        assertEquals("101", response.roomNumber());

        assertEquals(RoomStatus.OCCUPIED, room.getStatus());
        assertEquals(ReservationStatus.CHECKED_IN, reservation.getStatus());
    }

    // 2. Reservation does not exist
    @Test
    void checkIn_ReservationNotFound() {

        when(reservations.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> frontDeskService.checkIn(99L, 101L)
        );
    }

    // 3. Reservation is not confirmed
    @Test
    void checkIn_InvalidReservationStatus() {

        reservation.setStatus(ReservationStatus.CANCELLED);

        when(reservations.findById(1L))
                .thenReturn(Optional.of(reservation));

        assertThrows(
                IllegalArgumentException.class,
                () -> frontDeskService.checkIn(1L, 101L)
        );
    }

    // 4. Check-in date is incorrect
    @Test
    void checkIn_InvalidDate() {

        reservation.setCheckInDate(LocalDate.now().plusDays(1));

        when(reservations.findById(1L))
                .thenReturn(Optional.of(reservation));

        assertThrows(
                IllegalArgumentException.class,
                () -> frontDeskService.checkIn(1L, 101L)
        );
    }

    // 5. Room does not exist
    @Test
    void checkIn_RoomNotFound() {

        when(reservations.findById(1L))
                .thenReturn(Optional.of(reservation));

        when(rooms.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> frontDeskService.checkIn(1L, 999L)
        );
    }

    // 6. Room is inactive
    @Test
    void checkIn_InactiveRoom() {

        room.setActive(false);

        when(reservations.findById(1L))
                .thenReturn(Optional.of(reservation));

        when(rooms.findById(101L))
                .thenReturn(Optional.of(room));

        assertThrows(
                IllegalArgumentException.class,
                () -> frontDeskService.checkIn(1L, 101L)
        );
    }

    // 7. Room is not available
    @Test
    void checkIn_RoomNotAvailable() {

        room.setStatus(RoomStatus.OCCUPIED);

        when(reservations.findById(1L))
                .thenReturn(Optional.of(reservation));

        when(rooms.findById(101L))
                .thenReturn(Optional.of(room));

        assertThrows(
                IllegalArgumentException.class,
                () -> frontDeskService.checkIn(1L, 101L)
        );
    }

    // 8. Room type does not match
    @Test
    void checkIn_RoomTypeMismatch() {

        RoomType differentType = new RoomType();
        differentType.setId(2L);
        differentType.setName("Standard");

        room.setRoomType(differentType);

        when(reservations.findById(1L))
                .thenReturn(Optional.of(reservation));

        when(rooms.findById(101L))
                .thenReturn(Optional.of(room));

        assertThrows(
                IllegalArgumentException.class,
                () -> frontDeskService.checkIn(1L, 101L)
        );
    }

    // 9. Successful checkout and invoice calculation
    @Test
    void checkOut_Success() {

        reservation.setStatus(ReservationStatus.CHECKED_IN);
        reservation.setRoom(room);

        FolioCharge charge = new FolioCharge();
        charge.setDescription("Restaurant Food");
        charge.setAmount(new BigDecimal("1000.00"));

        when(reservations.findById(1L))
                .thenReturn(Optional.of(reservation));

        when(charges.findByReservationIdOrderByChargedAtAsc(1L))
                .thenReturn(List.of(charge));

        InvoiceResponse response = frontDeskService.checkOut(1L);

        assertNotNull(response);
        assertEquals("HTL-TEST123", response.confirmationNumber());
        assertEquals("John David", response.guestName());

        assertEquals(new BigDecimal("10000.00"), response.roomAmount());
        assertEquals(new BigDecimal("1000.00"), response.additionalCharges());
        assertEquals(new BigDecimal("11000.00"), response.subtotal());
        assertEquals(new BigDecimal("0.05"), response.taxRate());
        assertEquals(new BigDecimal("550.00"), response.taxAmount());
        assertEquals(new BigDecimal("11550.00"), response.grandTotal());

        assertEquals(ReservationStatus.CHECKED_OUT, reservation.getStatus());
        assertEquals(RoomStatus.AVAILABLE, room.getStatus());
    }

    // 10. Checkout when reservation is not checked in
    @Test
    void checkOut_InvalidStatus() {

        reservation.setStatus(ReservationStatus.CONFIRMED);

        when(reservations.findById(1L))
                .thenReturn(Optional.of(reservation));

        assertThrows(
                IllegalArgumentException.class,
                () -> frontDeskService.checkOut(1L)
        );
    }

    // 11. Checkout reservation does not exist
    @Test
    void checkOut_ReservationNotFound() {

        when(reservations.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> frontDeskService.checkOut(99L)
        );
    }

    // 12. Successfully add folio charge
    @Test
    void addCharge_Success() {

        reservation.setStatus(ReservationStatus.CHECKED_IN);

        FolioChargeRequest request = new FolioChargeRequest(
                "Restaurant Food",
                new BigDecimal("500.00")
        );

        when(reservations.findById(1L))
                .thenReturn(Optional.of(reservation));

        when(charges.save(any(FolioCharge.class)))
                .thenAnswer(invocation -> {
                    FolioCharge charge = invocation.getArgument(0);
                    return charge;
                });

        FolioChargeResponse response =
                frontDeskService.addCharge(1L, request);

        assertNotNull(response);
        assertEquals("Restaurant Food", response.description());
        assertEquals(new BigDecimal("500.00"), response.amount());

        verify(charges).save(any(FolioCharge.class));
    }

    // 13. Cannot add charge before check-in
    @Test
    void addCharge_InvalidStatus() {

        reservation.setStatus(ReservationStatus.CONFIRMED);

        FolioChargeRequest request = new FolioChargeRequest(
                "Restaurant Food",
                new BigDecimal("500.00")
        );

        when(reservations.findById(1L))
                .thenReturn(Optional.of(reservation));

        assertThrows(
                IllegalArgumentException.class,
                () -> frontDeskService.addCharge(1L, request)
        );

        verify(charges, never()).save(any(FolioCharge.class));
    }

    // 14. Get folio charges successfully
    @Test
    void getFolio_Success() {

        FolioCharge charge1 = new FolioCharge();
        charge1.setDescription("Restaurant Food");
        charge1.setAmount(new BigDecimal("500.00"));

        FolioCharge charge2 = new FolioCharge();
        charge2.setDescription("Laundry");
        charge2.setAmount(new BigDecimal("200.00"));

        when(reservations.findById(1L))
                .thenReturn(Optional.of(reservation));

        when(charges.findByReservationIdOrderByChargedAtAsc(1L))
                .thenReturn(List.of(charge1, charge2));

        List<FolioChargeResponse> response =
                frontDeskService.getFolio(1L);

        assertEquals(2, response.size());
        assertEquals("Restaurant Food", response.get(0).description());
        assertEquals("Laundry", response.get(1).description());
    }

    // 15. Get folio when reservation does not exist
    @Test
    void getFolio_ReservationNotFound() {

        when(reservations.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> frontDeskService.getFolio(99L)
        );
    }
}
