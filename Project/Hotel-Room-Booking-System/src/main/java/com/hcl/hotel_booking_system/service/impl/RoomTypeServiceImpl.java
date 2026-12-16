
package com.hcl.hotel_booking_system.service.impl;

import com.hcl.hotel_booking_system.dto.request.RoomTypeRequest;
import com.hcl.hotel_booking_system.dto.response.RoomTypeResponse;
import com.hcl.hotel_booking_system.entity.RoomType;
import com.hcl.hotel_booking_system.exception.ResourceNotFoundException;
import com.hcl.hotel_booking_system.repository.RoomTypeRepository;
import com.hcl.hotel_booking_system.service.RoomTypeService;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class RoomTypeServiceImpl implements RoomTypeService {

    private final RoomTypeRepository roomTypeRepository;

    public RoomTypeServiceImpl(RoomTypeRepository roomTypeRepository) {
        this.roomTypeRepository = roomTypeRepository;
    }

    @Override
    public RoomTypeResponse createRoomType(RoomTypeRequest request) {

        if (roomTypeRepository.existsByNameIgnoreCase(request.name())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Room type already exists"
            );
        }

        RoomType roomType = new RoomType();
        roomType.setName(request.name());
        roomType.setDescription(request.description());
        roomType.setMaxOccupancy(request.maxOccupancy());
        roomType.setBedType(request.bedType());
        roomType.setActive(true);

        return convertToResponse(roomTypeRepository.save(roomType));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomTypeResponse> getAllRoomTypes() {

        return roomTypeRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public RoomTypeResponse getRoomTypeById(Long id) {

        RoomType roomType = roomTypeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Room type not found with ID: " + id
                        ));

        return convertToResponse(roomType);
    }

    @Override
    public RoomTypeResponse updateRoomType(Long id, RoomTypeRequest request) {

        RoomType roomType = roomTypeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Room type not found with ID: " + id
                        ));

        if (roomTypeRepository.existsByNameIgnoreCaseAndIdNot(
                request.name(), id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Another room type already uses this name"
            );
        }

        roomType.setName(request.name());
        roomType.setDescription(request.description());
        roomType.setMaxOccupancy(request.maxOccupancy());
        roomType.setBedType(request.bedType());
        if (request.active() != null) {
    roomType.setActive(request.active());
}
        return convertToResponse(roomTypeRepository.save(roomType));
    }

    @Override
    public void deleteRoomType(Long id) {

        RoomType roomType = roomTypeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Room type not found with ID: " + id
                        ));

        roomType.setActive(false);
        roomTypeRepository.save(roomType);
    }

    private RoomTypeResponse convertToResponse(RoomType roomType) {

        return new RoomTypeResponse(
                roomType.getId(),
                roomType.getName(),
                roomType.getDescription(),
                roomType.getMaxOccupancy(),
                roomType.getBedType(),
                roomType.getActive(),
                roomType.getCreatedAt(),
                roomType.getUpdatedAt()
        );
    }
}
