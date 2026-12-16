package com.hcl.hotel_booking_system.service;
import com.hcl.hotel_booking_system.dto.response.*;
import java.time.LocalDate;
public interface ReportService { OccupancyReportResponse occupancy(LocalDate date); AdrReportResponse adr(LocalDate from,LocalDate to); }
