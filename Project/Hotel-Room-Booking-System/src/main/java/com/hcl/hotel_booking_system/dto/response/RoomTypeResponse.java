
package com.hcl.hotel_booking_system.dto.response;

import java.time.LocalDateTime;

public record RoomTypeResponse(

        Long id,
        String name,
        String description,
        Integer maxOccupancy,
        String bedType,
        Boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt

) {
}
