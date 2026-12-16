
package com.hcl.hotel_booking_system.controller;

import com.hcl.hotel_booking_system.dto.request.GuestRequest;
import com.hcl.hotel_booking_system.dto.response.GuestResponse;
import com.hcl.hotel_booking_system.service.GuestService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/guests")
public class GuestController {

    private final GuestService guestService;

    public GuestController(GuestService guestService) {
        this.guestService = guestService;
    }

    @PostMapping
    public ResponseEntity<GuestResponse> createGuest(
            @Valid @RequestBody GuestRequest request) {

        GuestResponse response =
            guestService.createGuest(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<Page<GuestResponse>> getAllGuests(
            @PageableDefault(
                size = 10,
                sort = "id",
                direction = Sort.Direction.ASC
            ) Pageable pageable) {

        return ResponseEntity.ok(
            guestService.getAllGuests(pageable)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<GuestResponse> getGuestById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
            guestService.getGuestById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<GuestResponse> updateGuest(
            @PathVariable Long id,
            @Valid @RequestBody GuestRequest request) {

        return ResponseEntity.ok(
            guestService.updateGuest(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGuest(
            @PathVariable Long id) {

        guestService.deleteGuest(id);

        return ResponseEntity.noContent().build();
    }
}
