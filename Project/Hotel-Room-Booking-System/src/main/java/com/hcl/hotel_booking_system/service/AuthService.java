package com.hcl.hotel_booking_system.service;

import com.hcl.hotel_booking_system.dto.request.LoginRequest;
import com.hcl.hotel_booking_system.dto.request.RegisterRequest;
import com.hcl.hotel_booking_system.dto.response.AuthResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}