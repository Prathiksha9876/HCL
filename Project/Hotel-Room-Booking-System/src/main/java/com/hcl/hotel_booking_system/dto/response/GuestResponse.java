
package com.hcl.hotel_booking_system.dto.response;

import java.time.LocalDateTime;

public record GuestResponse(
    Long id,
    String firstName,
    String lastName,
    String email,
    String phoneNumber,
    String address,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
}
