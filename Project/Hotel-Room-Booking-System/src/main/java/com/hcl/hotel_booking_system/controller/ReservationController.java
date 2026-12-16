
package com.hcl.hotel_booking_system.controller;

import com.hcl.hotel_booking_system.dto.request.ReservationRequest;
import com.hcl.hotel_booking_system.dto.response.ReservationResponse;
import com.hcl.hotel_booking_system.enums.Role;
import com.hcl.hotel_booking_system.service.ReservationService;

import jakarta.validation.Valid;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/reservations")
public class ReservationController {

    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @GetMapping("/availability")
    public ResponseEntity<List<ReservationResponse>> availability(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkIn,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkOut,
            @RequestParam(defaultValue = "1") int adults,
            @RequestParam(defaultValue = "0") int children) {

        return ResponseEntity.ok(
                service.searchAvailability(checkIn, checkOut, adults, children));
    }

    @PostMapping
    public ResponseEntity<ReservationResponse> create(
            @Valid @RequestBody ReservationRequest request,
            Authentication authentication) {

        Role role = getRole(authentication);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                service.create(request, authentication.getName(), role));
    }

    @GetMapping("/{id}")
    public ReservationResponse get(
            @PathVariable Long id,
            Authentication authentication) {

        return service.get(id, authentication.getName(), getRole(authentication));
    }

    @GetMapping("/confirmation/{number}")
    public ReservationResponse getByConfirmation(
            @PathVariable String number,
            Authentication authentication) {

        return service.getByConfirmation(
                number, authentication.getName(), getRole(authentication));
    }

    @PostMapping("/{id}/confirm")
    public ReservationResponse confirm(
            @PathVariable Long id,
            Authentication authentication) {

        return service.confirm(id, authentication.getName(), getRole(authentication));
    }

    @PostMapping("/{id}/cancel")
    public ReservationResponse cancel(
            @PathVariable Long id,
            Authentication authentication) {

        return service.cancel(id, authentication.getName(), getRole(authentication));
    }

    private Role getRole(Authentication authentication) {

        return authentication.getAuthorities().stream()
                .map(authority -> authority.getAuthority())
                .filter(authority -> authority.startsWith("ROLE_"))
                .map(authority -> Role.valueOf(
                        authority.substring("ROLE_".length())))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException("User role not found"));
    }
}
