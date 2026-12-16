package com.hcl.hotel_booking_system.controller;
import com.hcl.hotel_booking_system.dto.response.*;
import com.hcl.hotel_booking_system.service.ReportService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
@RestController @RequestMapping("/api/v1/reports")
public class ReportController {
 private final ReportService service;public ReportController(ReportService service){this.service=service;}
 @GetMapping("/occupancy") public OccupancyReportResponse occupancy(@RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate date){return service.occupancy(date);}
 @GetMapping("/adr") public AdrReportResponse adr(@RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate from,@RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate to){return service.adr(from,to);}
}
