
package com.hcl.hotel_booking_system.dto.response;

import com.hcl.hotel_booking_system.enums.RoomStatus;

import java.time.LocalDateTime;

public record RoomResponse(

        Long id,
        String roomNumber,
        Long roomTypeId,
        String roomTypeName,
        Integer floor,
        RoomStatus status,
        String description,
        Boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt

) {
}
