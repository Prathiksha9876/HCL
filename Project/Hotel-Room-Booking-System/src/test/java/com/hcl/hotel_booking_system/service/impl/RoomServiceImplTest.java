
package com.hcl.hotel_booking_system.service.impl;

import com.hcl.hotel_booking_system.dto.request.RoomRequest;
import com.hcl.hotel_booking_system.dto.response.RoomResponse;
import com.hcl.hotel_booking_system.entity.Room;
import com.hcl.hotel_booking_system.entity.RoomType;
import com.hcl.hotel_booking_system.enums.RoomStatus;
import com.hcl.hotel_booking_system.exception.ResourceNotFoundException;
import com.hcl.hotel_booking_system.repository.RoomRepository;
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
class RoomServiceImplTest {

    @Mock
    private RoomRepository roomRepository;

    @Mock
    private RoomTypeRepository roomTypeRepository;

    @InjectMocks
    private RoomServiceImpl roomService;

    private RoomType roomType;
    private RoomRequest request;

    @BeforeEach
    void setUp() {
        roomType = new RoomType();
        roomType.setId(1L);
        roomType.setName("Deluxe Premium");
        roomType.setActive(true);

        request = new RoomRequest(
                "101",
                1L,
                1,
                RoomStatus.AVAILABLE,
                "Spacious room",
                true
        );
    }

    // 1. Successfully create a room
    @Test
    void shouldCreateRoomSuccessfully() {

        when(roomRepository.existsByRoomNumberIgnoreCase("101"))
                .thenReturn(false);

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        when(roomRepository.save(any(Room.class)))
                .thenAnswer(invocation -> {
                    Room room = invocation.getArgument(0);
                    room.setId(1L);
                    return room;
                });

        RoomResponse response = roomService.createRoom(request);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("101", response.roomNumber());
        assertEquals("Deluxe Premium", response.roomTypeName());
        assertEquals(RoomStatus.AVAILABLE, response.status());
        assertTrue(response.active());

        verify(roomRepository).save(any(Room.class));
    }

    // 2. Reject duplicate room number
    @Test
    void shouldRejectDuplicateRoomNumber() {

        when(roomRepository.existsByRoomNumberIgnoreCase("101"))
                .thenReturn(true);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> roomService.createRoom(request)
        );

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());

        verify(roomRepository, never()).save(any(Room.class));
    }

    // 3. Reject when room type does not exist
    @Test
    void shouldRejectWhenRoomTypeDoesNotExist() {

        when(roomRepository.existsByRoomNumberIgnoreCase("101"))
                .thenReturn(false);

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> roomService.createRoom(request)
        );

        verify(roomRepository, never()).save(any(Room.class));
    }

    // 4. Reject inactive room type
    @Test
    void shouldRejectInactiveRoomType() {

        roomType.setActive(false);

        when(roomRepository.existsByRoomNumberIgnoreCase("101"))
                .thenReturn(false);

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> roomService.createRoom(request)
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
    }

    // 5. Use AVAILABLE when request status is null
    @Test
    void shouldUseAvailableStatusWhenStatusIsNull() {

        RoomRequest requestWithoutStatus = new RoomRequest(
                "102",
                1L,
                1,
                null,
                "Standard room",
                true
        );

        when(roomRepository.existsByRoomNumberIgnoreCase("102"))
                .thenReturn(false);

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        when(roomRepository.save(any(Room.class)))
                .thenAnswer(invocation -> {
                    Room room = invocation.getArgument(0);
                    room.setId(2L);
                    return room;
                });

        RoomResponse response =
                roomService.createRoom(requestWithoutStatus);

        assertEquals(RoomStatus.AVAILABLE, response.status());
    }

    // 6. Get all rooms
    @Test
    void shouldGetAllRooms() {

        Room room = createRoomEntity();

        when(roomRepository.findAll())
                .thenReturn(List.of(room));

        List<RoomResponse> response = roomService.getAllRooms();

        assertEquals(1, response.size());
        assertEquals("101", response.get(0).roomNumber());
        assertEquals("Deluxe Premium", response.get(0).roomTypeName());
    }

    // 7. Get room by ID
    @Test
    void shouldGetRoomById() {

        Room room = createRoomEntity();

        when(roomRepository.findById(1L))
                .thenReturn(Optional.of(room));

        RoomResponse response = roomService.getRoomById(1L);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("101", response.roomNumber());
    }

    // 8. Reject when room does not exist
    @Test
    void shouldThrowExceptionWhenRoomNotFound() {

        when(roomRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> roomService.getRoomById(99L)
        );
    }

    // 9. Successfully update a room
    @Test
    void shouldUpdateRoomSuccessfully() {

        Room room = createRoomEntity();

        when(roomRepository.findById(1L))
                .thenReturn(Optional.of(room));

        when(roomRepository.existsByRoomNumberIgnoreCaseAndIdNot(
                "101", 1L))
                .thenReturn(false);

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        when(roomRepository.save(any(Room.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        RoomResponse response = roomService.updateRoom(1L, request);

        assertEquals("101", response.roomNumber());
        assertEquals(1, response.floor());
        assertEquals(RoomStatus.AVAILABLE, response.status());
        assertTrue(response.active());
    }

    // 10. Reject duplicate room number during update
    @Test
    void shouldRejectDuplicateRoomNumberDuringUpdate() {

        Room room = createRoomEntity();

        when(roomRepository.findById(1L))
                .thenReturn(Optional.of(room));

        when(roomRepository.existsByRoomNumberIgnoreCaseAndIdNot(
                "101", 1L))
                .thenReturn(true);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> roomService.updateRoom(1L, request)
        );

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());

        verify(roomRepository, never()).save(any(Room.class));
    }

    // 11. Reject update when room type is inactive
    @Test
    void shouldRejectUpdateWithInactiveRoomType() {

        Room room = createRoomEntity();
        roomType.setActive(false);

        when(roomRepository.findById(1L))
                .thenReturn(Optional.of(room));

        when(roomRepository.existsByRoomNumberIgnoreCaseAndIdNot(
                "101", 1L))
                .thenReturn(false);

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> roomService.updateRoom(1L, request)
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
    }

    // 12. Preserve existing status when request status is null
    @Test
    void shouldPreserveExistingStatusWhenRequestStatusIsNull() {

        Room room = createRoomEntity();
        room.setStatus(RoomStatus.MAINTENANCE);

        RoomRequest updateRequest = new RoomRequest(
                "101",
                1L,
                2,
                null,
                "Updated room",
                true
        );

        when(roomRepository.findById(1L))
                .thenReturn(Optional.of(room));

        when(roomRepository.existsByRoomNumberIgnoreCaseAndIdNot(
                "101", 1L))
                .thenReturn(false);

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        when(roomRepository.save(any(Room.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        RoomResponse response =
                roomService.updateRoom(1L, updateRequest);

        assertEquals(RoomStatus.MAINTENANCE, response.status());
    }

    // 13. Preserve existing active status when request active is null
    @Test
    void shouldPreserveActiveStatusWhenRequestActiveIsNull() {

        Room room = createRoomEntity();

        RoomRequest updateRequest = new RoomRequest(
                "101",
                1L,
                2,
                RoomStatus.AVAILABLE,
                "Updated room",
                null
        );

        when(roomRepository.findById(1L))
                .thenReturn(Optional.of(room));

        when(roomRepository.existsByRoomNumberIgnoreCaseAndIdNot(
                "101", 1L))
                .thenReturn(false);

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        when(roomRepository.save(any(Room.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        RoomResponse response =
                roomService.updateRoom(1L, updateRequest);

        assertTrue(response.active());
    }

    // 14. Soft delete a room
    @Test
    void shouldSoftDeleteRoom() {

        Room room = createRoomEntity();

        when(roomRepository.findById(1L))
                .thenReturn(Optional.of(room));

        when(roomRepository.save(any(Room.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        roomService.deleteRoom(1L);

        assertFalse(room.getActive());

        verify(roomRepository).save(room);
    }

    // 15. Reject deletion when room does not exist
    @Test
    void shouldThrowExceptionWhenDeletingMissingRoom() {

        when(roomRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> roomService.deleteRoom(99L)
        );

        verify(roomRepository, never()).save(any(Room.class));
    }

    // Helper method
    private Room createRoomEntity() {

        Room room = new Room();

        room.setId(1L);
        room.setRoomNumber("101");
        room.setRoomType(roomType);
        room.setFloor(1);
        room.setStatus(RoomStatus.AVAILABLE);
        room.setDescription("Spacious room");
        room.setActive(true);

        return room;
    }
}
