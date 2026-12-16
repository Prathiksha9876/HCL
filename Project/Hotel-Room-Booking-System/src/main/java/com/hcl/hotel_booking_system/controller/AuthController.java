package com.hcl.hotel_booking_system.controller;

import com.hcl.hotel_booking_system.dto.request.LoginRequest;
import com.hcl.hotel_booking_system.dto.request.RegisterRequest;
import com.hcl.hotel_booking_system.dto.response.AuthResponse;
import com.hcl.hotel_booking_system.service.AuthService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(
            @Valid @RequestBody RegisterRequest request) {

        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(
            @Valid @RequestBody LoginRequest request) {

        return authService.login(request);
    }
}