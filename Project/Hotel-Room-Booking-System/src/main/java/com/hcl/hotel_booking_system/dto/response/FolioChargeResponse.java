package com.hcl.hotel_booking_system.dto.response;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public record FolioChargeResponse(Long id,String description,BigDecimal amount,LocalDateTime chargedAt) {}
