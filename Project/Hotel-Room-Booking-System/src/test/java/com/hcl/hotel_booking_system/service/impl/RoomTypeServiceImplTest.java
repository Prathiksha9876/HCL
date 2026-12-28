
package com.hcl.hotel_booking_system.service.impl;

import com.hcl.hotel_booking_system.dto.request.RoomTypeRequest;
import com.hcl.hotel_booking_system.dto.response.RoomTypeResponse;
import com.hcl.hotel_booking_system.entity.RoomType;
import com.hcl.hotel_booking_system.exception.ResourceNotFoundException;
import com.hcl.hotel_booking_system.repository.RoomTypeRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RoomTypeServiceImplTest {

    @Mock
    private RoomTypeRepository roomTypeRepository;

    @InjectMocks
    private RoomTypeServiceImpl roomTypeService;

    private RoomTypeRequest request;

    @BeforeEach
    void setUp() {
        request = new RoomTypeRequest(
                "Deluxe Premium",
                "Spacious room with premium facilities",
                3,
                "King",
                true
        );
    }

    // 1. Successfully create a room type
    @Test
    void shouldCreateRoomTypeSuccessfully() {

        when(roomTypeRepository.existsByNameIgnoreCase("Deluxe Premium"))
                .thenReturn(false);

        when(roomTypeRepository.save(any(RoomType.class)))
                .thenAnswer(invocation -> {
                    RoomType roomType = invocation.getArgument(0);
                    roomType.setId(1L);
                    return roomType;
                });

        RoomTypeResponse response = roomTypeService.createRoomType(request);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Deluxe Premium", response.name());
        assertEquals(3, response.maxOccupancy());
        assertEquals("King", response.bedType());
        assertTrue(response.active());

        verify(roomTypeRepository).save(any(RoomType.class));
    }

    // 2. Reject duplicate room type name
    @Test
    void shouldRejectDuplicateRoomType() {

        when(roomTypeRepository.existsByNameIgnoreCase("Deluxe Premium"))
                .thenReturn(true);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> roomTypeService.createRoomType(request)
        );

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());

        verify(roomTypeRepository, never()).save(any(RoomType.class));
    }

    // 3. Get all room types
    @Test
    void shouldGetAllRoomTypes() {

        RoomType roomType = createRoomTypeEntity();

        when(roomTypeRepository.findAll())
                .thenReturn(List.of(roomType));

        List<RoomTypeResponse> response = roomTypeService.getAllRoomTypes();

        assertEquals(1, response.size());
        assertEquals("Deluxe Premium", response.get(0).name());
        assertEquals("King", response.get(0).bedType());
    }

    // 4. Get room type by ID
    @Test
    void shouldGetRoomTypeById() {

        RoomType roomType = createRoomTypeEntity();

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        RoomTypeResponse response = roomTypeService.getRoomTypeById(1L);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Deluxe Premium", response.name());
    }

    // 5. Reject when room type ID does not exist
    @Test
    void shouldThrowExceptionWhenRoomTypeNotFound() {

        when(roomTypeRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> roomTypeService.getRoomTypeById(99L)
        );
    }

    // 6. Successfully update a room type
    @Test
    void shouldUpdateRoomTypeSuccessfully() {

        RoomType roomType = createRoomTypeEntity();

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        when(roomTypeRepository.existsByNameIgnoreCaseAndIdNot(
                "Deluxe Premium", 1L))
                .thenReturn(false);

        when(roomTypeRepository.save(any(RoomType.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        RoomTypeResponse response = roomTypeService.updateRoomType(1L, request);

        assertEquals("Deluxe Premium", response.name());
        assertEquals("Spacious room with premium facilities",
                response.description());
        assertEquals(3, response.maxOccupancy());
        assertEquals("King", response.bedType());
        assertTrue(response.active());
    }

    // 7. Reject duplicate name during update
    @Test
    void shouldRejectDuplicateRoomTypeDuringUpdate() {

        RoomType roomType = createRoomTypeEntity();

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        when(roomTypeRepository.existsByNameIgnoreCaseAndIdNot(
                "Deluxe Premium", 1L))
                .thenReturn(true);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> roomTypeService.updateRoomType(1L, request)
        );

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());

        verify(roomTypeRepository, never()).save(any(RoomType.class));
    }

    // 8. Reject update when room type does not exist
    @Test
    void shouldThrowExceptionWhenUpdatingMissingRoomType() {

        when(roomTypeRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> roomTypeService.updateRoomType(99L, request)
        );
    }

    // 9. Preserve existing active status when request active is null
    @Test
    void shouldPreserveActiveStatusWhenRequestActiveIsNull() {

        RoomType roomType = createRoomTypeEntity();

        RoomTypeRequest updateRequest = new RoomTypeRequest(
                "Deluxe Premium",
                "Updated description",
                4,
                "Queen",
                null
        );

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        when(roomTypeRepository.existsByNameIgnoreCaseAndIdNot(
                "Deluxe Premium", 1L))
                .thenReturn(false);

        when(roomTypeRepository.save(any(RoomType.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        RoomTypeResponse response =
                roomTypeService.updateRoomType(1L, updateRequest);

        assertTrue(response.active());
        assertEquals(4, response.maxOccupancy());
    }

    // 10. Update active status to false
    @Test
    void shouldDeactivateRoomTypeDuringUpdate() {

        RoomType roomType = createRoomTypeEntity();

        RoomTypeRequest updateRequest = new RoomTypeRequest(
                "Deluxe Premium",
                "Updated description",
                4,
                "Queen",
                false
        );

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        when(roomTypeRepository.existsByNameIgnoreCaseAndIdNot(
                "Deluxe Premium", 1L))
                .thenReturn(false);

        when(roomTypeRepository.save(any(RoomType.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        RoomTypeResponse response =
                roomTypeService.updateRoomType(1L, updateRequest);

        assertFalse(response.active());
    }

    // 11. Soft delete a room type
    @Test
    void shouldSoftDeleteRoomType() {

        RoomType roomType = createRoomTypeEntity();

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        when(roomTypeRepository.save(any(RoomType.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        roomTypeService.deleteRoomType(1L);

        assertFalse(roomType.getActive());

        verify(roomTypeRepository).save(roomType);
    }

    // 12. Reject deletion when room type does not exist
    @Test
    void shouldThrowExceptionWhenDeletingMissingRoomType() {

        when(roomTypeRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> roomTypeService.deleteRoomType(99L)
        );

        verify(roomTypeRepository, never()).save(any(RoomType.class));
    }

    // Helper method to create a room type entity
    private RoomType createRoomTypeEntity() {

        RoomType roomType = new RoomType();

        roomType.setId(1L);
        roomType.setName("Deluxe Premium");
        roomType.setDescription("Spacious room with premium facilities");
        roomType.setMaxOccupancy(3);
        roomType.setBedType("King");
        roomType.setActive(true);

        return roomType;
    }
}
