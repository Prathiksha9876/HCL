
package com.hcl.hotel_booking_system.dto.response;

public record AuthResponse(
    String token,
    String tokenType,
    long expiresIn,
    Long userId,
    String fullName,
    String email,
    String role
) {
}
