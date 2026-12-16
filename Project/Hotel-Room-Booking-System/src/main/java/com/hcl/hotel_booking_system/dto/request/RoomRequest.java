
package com.hcl.hotel_booking_system.dto.request;

import com.hcl.hotel_booking_system.enums.RoomStatus;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RoomRequest(

        @NotBlank(message = "Room number is required")
        @Size(max = 20)
        String roomNumber,

        @NotNull(message = "Room type ID is required")
        @Min(value = 1, message = "Room type ID must be positive")
        Long roomTypeId,

        @NotNull(message = "Floor is required")
        @Min(value = 0, message = "Floor cannot be negative")
        Integer floor,

        RoomStatus status,

        @Size(max = 500)
        String description,

        Boolean active

) {
}
