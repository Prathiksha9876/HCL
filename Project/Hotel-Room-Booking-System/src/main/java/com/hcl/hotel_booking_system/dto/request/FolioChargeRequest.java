package com.hcl.hotel_booking_system.dto.request;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record FolioChargeRequest(@NotBlank @Size(max=120) String description,@NotNull @DecimalMin("0.01") @Digits(integer=8,fraction=2) BigDecimal amount) {}
