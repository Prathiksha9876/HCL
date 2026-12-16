
package com.hcl.hotel_booking_system.dto.request;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record RatePlanRequest(

        @NotBlank(message = "Rate plan name is required")
        @Size(max = 100)
        String name,

        @NotNull(message = "Room type ID is required")
        @Positive
        Long roomTypeId,

        @NotNull(message = "Base price is required")
        @DecimalMin(value = "0.01")
        @Digits(integer = 8, fraction = 2)
        BigDecimal basePrice,

        @NotBlank
        @Pattern(regexp = "^[A-Z]{3}$",
                message = "Currency must be a three-letter uppercase code")
        String currency,

        LocalDate startDate,

        LocalDate endDate,

        Boolean active

) {
}
