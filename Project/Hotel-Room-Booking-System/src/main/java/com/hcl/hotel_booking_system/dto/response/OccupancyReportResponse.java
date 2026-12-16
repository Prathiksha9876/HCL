package com.hcl.hotel_booking_system.dto.response;
import java.math.BigDecimal;
import java.time.LocalDate;
public record OccupancyReportResponse(LocalDate date,long totalRooms,long occupiedRooms,BigDecimal occupancyPercentage) {}
