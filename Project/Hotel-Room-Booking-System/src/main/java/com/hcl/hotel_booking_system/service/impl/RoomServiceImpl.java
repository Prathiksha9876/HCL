
package com.hcl.hotel_booking_system.service.impl;

import com.hcl.hotel_booking_system.dto.request.RoomRequest;
import com.hcl.hotel_booking_system.dto.response.RoomResponse;
import com.hcl.hotel_booking_system.entity.Room;
import com.hcl.hotel_booking_system.entity.RoomType;
import com.hcl.hotel_booking_system.enums.RoomStatus;
import com.hcl.hotel_booking_system.exception.ResourceNotFoundException;
import com.hcl.hotel_booking_system.repository.RoomRepository;
import com.hcl.hotel_booking_system.repository.RoomTypeRepository;
import com.hcl.hotel_booking_system.service.RoomService;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final RoomTypeRepository roomTypeRepository;

    public RoomServiceImpl(
            RoomRepository roomRepository,
            RoomTypeRepository roomTypeRepository) {
        this.roomRepository = roomRepository;
        this.roomTypeRepository = roomTypeRepository;
    }

    @Override
    public RoomResponse createRoom(RoomRequest request) {

        if (roomRepository.existsByRoomNumberIgnoreCase(
                request.roomNumber())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Room number already exists");
        }

        RoomType roomType = getActiveRoomType(request.roomTypeId());

        Room room = new Room();
        room.setRoomNumber(request.roomNumber());
        room.setRoomType(roomType);
        room.setFloor(request.floor());
        room.setStatus(request.status() == null
                ? RoomStatus.AVAILABLE : request.status());
        room.setDescription(request.description());
        room.setActive(true);

        return convertToResponse(roomRepository.save(room));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomResponse> getAllRooms() {
        return roomRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public RoomResponse getRoomById(Long id) {
        return convertToResponse(getRoom(id));
    }

    @Override
    public RoomResponse updateRoom(Long id, RoomRequest request) {

        Room room = getRoom(id);

        if (roomRepository.existsByRoomNumberIgnoreCaseAndIdNot(
                request.roomNumber(), id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Room number already exists");
        }

        RoomType roomType = getActiveRoomType(request.roomTypeId());

        room.setRoomNumber(request.roomNumber());
        room.setRoomType(roomType);
        room.setFloor(request.floor());

        if (request.status() != null) {
            room.setStatus(request.status());
        }

        room.setDescription(request.description());
        if (request.active() != null) {
    room.setActive(request.active());
}

        return convertToResponse(roomRepository.save(room));
    }

    @Override
    public void deleteRoom(Long id) {
        Room room = getRoom(id);
        room.setActive(false);
        roomRepository.save(room);
    }

    private Room getRoom(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Room not found with ID: " + id));
    }

    private RoomType getActiveRoomType(Long id) {
        RoomType roomType = roomTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Room type not found with ID: " + id));

        if (!Boolean.TRUE.equals(roomType.getActive())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cannot assign an inactive room type");
        }

        return roomType;
    }

    private RoomResponse convertToResponse(Room room) {
        return new RoomResponse(
                room.getId(),
                room.getRoomNumber(),
                room.getRoomType().getId(),
                room.getRoomType().getName(),
                room.getFloor(),
                room.getStatus(),
                room.getDescription(),
                room.getActive(),
                room.getCreatedAt(),
                room.getUpdatedAt()
        );
    }
}
