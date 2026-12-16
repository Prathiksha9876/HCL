
package com.hcl.hotel_booking_system.service.impl;

import com.hcl.hotel_booking_system.dto.request.RatePlanRequest;
import com.hcl.hotel_booking_system.dto.response.RatePlanResponse;
import com.hcl.hotel_booking_system.entity.RatePlan;
import com.hcl.hotel_booking_system.entity.RoomType;
import com.hcl.hotel_booking_system.exception.ResourceNotFoundException;
import com.hcl.hotel_booking_system.repository.RatePlanRepository;
import com.hcl.hotel_booking_system.repository.RoomTypeRepository;
import com.hcl.hotel_booking_system.service.RatePlanService;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class RatePlanServiceImpl implements RatePlanService {

    private final RatePlanRepository ratePlanRepository;
    private final RoomTypeRepository roomTypeRepository;

    public RatePlanServiceImpl(
            RatePlanRepository ratePlanRepository,
            RoomTypeRepository roomTypeRepository) {
        this.ratePlanRepository = ratePlanRepository;
        this.roomTypeRepository = roomTypeRepository;
    }

    @Override
    public RatePlanResponse createRatePlan(RatePlanRequest request) {

        validateDates(request.startDate(), request.endDate());

        RoomType roomType = getActiveRoomType(request.roomTypeId());

        if (ratePlanRepository.existsByNameIgnoreCaseAndRoomTypeId(
                request.name(), request.roomTypeId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Rate plan already exists for this room type");
        }

        RatePlan ratePlan = new RatePlan();
        applyRequest(ratePlan, request, roomType);

        return convertToResponse(ratePlanRepository.save(ratePlan));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RatePlanResponse> getAllRatePlans() {
        return ratePlanRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<RatePlanResponse> getRatePlansByRoomType(Long roomTypeId) {
        if (!roomTypeRepository.existsById(roomTypeId)) {
            throw new ResourceNotFoundException(
                    "Room type not found with ID: " + roomTypeId);
        }

        return ratePlanRepository.findByRoomTypeId(roomTypeId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public RatePlanResponse getRatePlanById(Long id) {
        return convertToResponse(getRatePlan(id));
    }

    @Override
    public RatePlanResponse updateRatePlan(
            Long id, RatePlanRequest request) {

        validateDates(request.startDate(), request.endDate());

        RatePlan ratePlan = getRatePlan(id);
        RoomType roomType = getActiveRoomType(request.roomTypeId());

        if (ratePlanRepository.existsByNameIgnoreCaseAndRoomTypeIdAndIdNot(
                request.name(), request.roomTypeId(), id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Rate plan already exists for this room type");
        }

        applyRequest(ratePlan, request, roomType);

        return convertToResponse(ratePlanRepository.save(ratePlan));
    }

    @Override
    public void deleteRatePlan(Long id) {
        RatePlan ratePlan = getRatePlan(id);
        ratePlan.setActive(false);
        ratePlanRepository.save(ratePlan);
    }

private void applyRequest(
        RatePlan ratePlan,
        RatePlanRequest request,
        RoomType roomType) {

    ratePlan.setName(request.name());
    ratePlan.setRoomType(roomType);
    ratePlan.setBasePrice(request.basePrice());
    ratePlan.setCurrency(request.currency());
    ratePlan.setStartDate(request.startDate());
    ratePlan.setEndDate(request.endDate());
    ratePlan.setActive(request.active());
}


    private void validateDates(LocalDate start, LocalDate end) {
        if (start != null && end != null && end.isBefore(start)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "End date cannot be before start date");
        }
    }

    private RoomType getActiveRoomType(Long id) {
        RoomType roomType = roomTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Room type not found with ID: " + id));

        if (!Boolean.TRUE.equals(roomType.getActive())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cannot use an inactive room type");
        }

        return roomType;
    }

    private RatePlan getRatePlan(Long id) {
        return ratePlanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Rate plan not found with ID: " + id));
    }

    private RatePlanResponse convertToResponse(RatePlan ratePlan) {
        return new RatePlanResponse(
                ratePlan.getId(),
                ratePlan.getName(),
                ratePlan.getRoomType().getId(),
                ratePlan.getRoomType().getName(),
                ratePlan.getBasePrice(),
                ratePlan.getCurrency(),
                ratePlan.getStartDate(),
                ratePlan.getEndDate(),
                ratePlan.getActive(),
                ratePlan.getCreatedAt(),
                ratePlan.getUpdatedAt()
        );
    }
}
