package com.hcl.hotel_booking_system.dto.request;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
public record ReservationRequest(
 @NotNull @Positive Long guestId,
 @NotNull @Positive Long roomTypeId,
 @NotNull @Positive Long ratePlanId,
 @NotNull @FutureOrPresent LocalDate checkInDate,
 @NotNull LocalDate checkOutDate,
 @NotNull @Min(1) @Max(20) Integer adults,
 @NotNull @Min(0) @Max(20) Integer children
) {}
