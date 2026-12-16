
package com.hcl.hotel_booking_system.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RoomTypeRequest(

        @NotBlank(message = "Room type name is required")
        @Size(max = 100, message = "Room type name cannot exceed 100 characters")
        String name,

        @Size(max = 500, message = "Description cannot exceed 500 characters")
        String description,

        @NotNull(message = "Maximum occupancy is required")
        @Min(value = 1, message = "Maximum occupancy must be at least 1")
        @Max(value = 20, message = "Maximum occupancy cannot exceed 20")
        Integer maxOccupancy,

        @Size(max = 50, message = "Bed type cannot exceed 50 characters")
        String bedType,

        Boolean active

) {
}
