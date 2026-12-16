
package com.hcl.hotel_booking_system.controller;

import com.hcl.hotel_booking_system.dto.request.RatePlanRequest;
import com.hcl.hotel_booking_system.dto.response.RatePlanResponse;
import com.hcl.hotel_booking_system.service.RatePlanService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rate-plans")
public class RatePlanController {

    private final RatePlanService ratePlanService;

    public RatePlanController(RatePlanService ratePlanService) {
        this.ratePlanService = ratePlanService;
    }

    @PostMapping
    public ResponseEntity<RatePlanResponse> createRatePlan(
            @Valid @RequestBody RatePlanRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ratePlanService.createRatePlan(request));
    }

    @GetMapping
    public ResponseEntity<List<RatePlanResponse>> getAllRatePlans() {
        return ResponseEntity.ok(ratePlanService.getAllRatePlans());
    }

    @GetMapping("/room-type/{roomTypeId}")
    public ResponseEntity<List<RatePlanResponse>> getByRoomType(
            @PathVariable Long roomTypeId) {
        return ResponseEntity.ok(
                ratePlanService.getRatePlansByRoomType(roomTypeId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RatePlanResponse> getRatePlanById(
            @PathVariable Long id) {
        return ResponseEntity.ok(ratePlanService.getRatePlanById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RatePlanResponse> updateRatePlan(
            @PathVariable Long id,
            @Valid @RequestBody RatePlanRequest request) {
        return ResponseEntity.ok(
                ratePlanService.updateRatePlan(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRatePlan(@PathVariable Long id) {
        ratePlanService.deleteRatePlan(id);
        return ResponseEntity.noContent().build();
    }
}
