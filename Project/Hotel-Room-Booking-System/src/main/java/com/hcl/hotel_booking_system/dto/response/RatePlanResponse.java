
package com.hcl.hotel_booking_system.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record RatePlanResponse(

        Long id,
        String name,
        Long roomTypeId,
        String roomTypeName,
        BigDecimal basePrice,
        String currency,
        LocalDate startDate,
        LocalDate endDate,
        Boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt

) {
}
