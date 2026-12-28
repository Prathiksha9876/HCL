
package com.hcl.hotel_booking_system.service.impl;

import com.hcl.hotel_booking_system.dto.request.GuestRequest;
import com.hcl.hotel_booking_system.dto.response.GuestResponse;
import com.hcl.hotel_booking_system.entity.Guest;
import com.hcl.hotel_booking_system.exception.ResourceNotFoundException;
import com.hcl.hotel_booking_system.repository.GuestRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GuestServiceImplTest {

    @Mock
    private GuestRepository guestRepository;

    @InjectMocks
    private GuestServiceImpl guestService;

    private GuestRequest request;

    @BeforeEach
    void setUp() {
        request = new GuestRequest(
                "John",
                "David",
                "john@gmail.com",
                "9876543210",
                "Chennai"
        );
    }

    // 1. Successful guest creation
    @Test
    void createGuest_Success() {

        when(guestRepository.existsByEmail(request.email()))
                .thenReturn(false);

        when(guestRepository.save(any(Guest.class)))
                .thenAnswer(invocation -> {
                    Guest guest = invocation.getArgument(0);
                    guest.setId(1L);
                    return guest;
                });

        GuestResponse response = guestService.createGuest(request);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("John", response.firstName());
        assertEquals("David", response.lastName());
        assertEquals("john@gmail.com", response.email());
        assertEquals("9876543210", response.phoneNumber());
        assertEquals("Chennai", response.address());

        verify(guestRepository).existsByEmail(request.email());
        verify(guestRepository).save(any(Guest.class));
    }

    // 2. Duplicate email during guest creation
    @Test
    void createGuest_DuplicateEmail_ThrowsException() {

        when(guestRepository.existsByEmail(request.email()))
                .thenReturn(true);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> guestService.createGuest(request)
        );

        verify(guestRepository, never()).save(any(Guest.class));
    }

    // 3. Get all guests with pagination
    @Test
    void getAllGuests_Success() {

        Guest guest = createGuestEntity();

        Page<Guest> guestPage = new PageImpl<>(
                List.of(guest),
                PageRequest.of(0, 10),
                1
        );

        when(guestRepository.findAll(any(org.springframework.data.domain.Pageable.class)))
                .thenReturn(guestPage);

        Page<GuestResponse> response = guestService.getAllGuests(
                PageRequest.of(0, 10)
        );

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals("John", response.getContent().get(0).firstName());
        assertEquals("john@gmail.com", response.getContent().get(0).email());

        verify(guestRepository).findAll(any(org.springframework.data.domain.Pageable.class));
    }

    // 4. Get guest by ID successfully
    @Test
    void getGuestById_Success() {

        Guest guest = createGuestEntity();

        when(guestRepository.findById(1L))
                .thenReturn(Optional.of(guest));

        GuestResponse response = guestService.getGuestById(1L);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("John", response.firstName());
        assertEquals("john@gmail.com", response.email());

        verify(guestRepository).findById(1L);
    }

    // 5. Get guest by ID when guest does not exist
    @Test
    void getGuestById_NotFound_ThrowsException() {

        when(guestRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> guestService.getGuestById(99L)
        );

        verify(guestRepository).findById(99L);
    }

    // 6. Successful guest update
    @Test
    void updateGuest_Success() {

        Guest guest = createGuestEntity();

        GuestRequest updatedRequest = new GuestRequest(
                "Robert",
                "Smith",
                "robert@gmail.com",
                "9999999999",
                "Bangalore"
        );

        when(guestRepository.findById(1L))
                .thenReturn(Optional.of(guest));

        when(guestRepository.existsByEmailAndIdNot(
                updatedRequest.email(), 1L))
                .thenReturn(false);

        when(guestRepository.save(any(Guest.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        GuestResponse response = guestService.updateGuest(1L, updatedRequest);

        assertEquals("Robert", response.firstName());
        assertEquals("Smith", response.lastName());
        assertEquals("robert@gmail.com", response.email());
        assertEquals("9999999999", response.phoneNumber());
        assertEquals("Bangalore", response.address());

        verify(guestRepository).save(guest);
    }

    // 7. Duplicate email during guest update
    @Test
    void updateGuest_DuplicateEmail_ThrowsException() {

        Guest guest = createGuestEntity();

        when(guestRepository.findById(1L))
                .thenReturn(Optional.of(guest));

        when(guestRepository.existsByEmailAndIdNot(
                request.email(), 1L))
                .thenReturn(true);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> guestService.updateGuest(1L, request)
        );

        verify(guestRepository, never()).save(any(Guest.class));
    }

    // 8. Successful guest deletion
    @Test
    void deleteGuest_Success() {

        Guest guest = createGuestEntity();

        when(guestRepository.findById(1L))
                .thenReturn(Optional.of(guest));

        assertDoesNotThrow(() -> guestService.deleteGuest(1L));

        verify(guestRepository).delete(guest);
    }

    // 9. Delete guest when guest does not exist
    @Test
    void deleteGuest_NotFound_ThrowsException() {

        when(guestRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> guestService.deleteGuest(99L)
        );

        verify(guestRepository, never()).delete(any(Guest.class));
    }

    // Helper method to create a sample guest
    private Guest createGuestEntity() {

        Guest guest = new Guest();

        guest.setId(1L);
        guest.setFirstName("John");
        guest.setLastName("David");
        guest.setEmail("john@gmail.com");
        guest.setPhoneNumber("9876543210");
        guest.setAddress("Chennai");

        return guest;
    }
}
