package com.hcl.hotel_booking_system.dto.response;
import java.math.BigDecimal;
import java.time.LocalDate;
public record AdrReportResponse(LocalDate fromDate,LocalDate toDate,long checkedOutReservations,BigDecimal roomRevenue,BigDecimal adr) {}
