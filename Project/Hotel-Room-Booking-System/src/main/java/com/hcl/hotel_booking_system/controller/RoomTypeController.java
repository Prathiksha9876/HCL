
package com.hcl.hotel_booking_system.controller;

import com.hcl.hotel_booking_system.dto.request.RoomTypeRequest;
import com.hcl.hotel_booking_system.dto.response.RoomTypeResponse;
import com.hcl.hotel_booking_system.service.RoomTypeService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/room-types")
public class RoomTypeController {

    private final RoomTypeService roomTypeService;

    public RoomTypeController(RoomTypeService roomTypeService) {
        this.roomTypeService = roomTypeService;
    }

    @PostMapping
    public ResponseEntity<RoomTypeResponse> createRoomType(
            @Valid @RequestBody RoomTypeRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(roomTypeService.createRoomType(request));
    }

    @GetMapping
    public ResponseEntity<List<RoomTypeResponse>> getAllRoomTypes() {

        return ResponseEntity.ok(
                roomTypeService.getAllRoomTypes()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoomTypeResponse> getRoomTypeById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                roomTypeService.getRoomTypeById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomTypeResponse> updateRoomType(
            @PathVariable Long id,
            @Valid @RequestBody RoomTypeRequest request) {

        return ResponseEntity.ok(
                roomTypeService.updateRoomType(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoomType(
            @PathVariable Long id) {

        roomTypeService.deleteRoomType(id);

        return ResponseEntity.noContent().build();
    }
}
