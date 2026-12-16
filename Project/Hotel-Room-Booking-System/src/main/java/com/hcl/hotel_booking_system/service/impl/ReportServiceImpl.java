package com.hcl.hotel_booking_system.service.impl;
import com.hcl.hotel_booking_system.dto.response.*;
import com.hcl.hotel_booking_system.entity.Room;
import com.hcl.hotel_booking_system.enums.*;
import com.hcl.hotel_booking_system.repository.*;
import com.hcl.hotel_booking_system.service.ReportService;
import org.springframework.stereotype.Service;
import java.math.*;
import java.time.LocalDate;
import java.util.*;
@Service
public class ReportServiceImpl implements ReportService {
 private final RoomRepository rooms;private final ReservationRepository reservations;
 public ReportServiceImpl(RoomRepository rooms,ReservationRepository reservations){this.rooms=rooms;this.reservations=reservations;}
 public OccupancyReportResponse occupancy(LocalDate date){
  List<Room> active=rooms.findAll().stream().filter(r->Boolean.TRUE.equals(r.getActive())).toList();
  long occupied=reservations.findOccupyingOn(date,List.of(ReservationStatus.CHECKED_IN)).size();
  BigDecimal pct=active.isEmpty()?BigDecimal.ZERO:BigDecimal.valueOf(occupied).multiply(BigDecimal.valueOf(100)).divide(BigDecimal.valueOf(active.size()),2,RoundingMode.HALF_UP);
  return new OccupancyReportResponse(date,active.size(),occupied,pct);
 }
 public AdrReportResponse adr(LocalDate from,LocalDate to){
  if(from==null||to==null||to.isBefore(from))throw new IllegalArgumentException("Invalid report date range");
  List<com.hcl.hotel_booking_system.entity.Reservation> done=reservations.findAll().stream().filter(r->r.getStatus()==ReservationStatus.CHECKED_OUT&&!r.getCheckInDate().isBefore(from)&&!r.getCheckOutDate().isAfter(to.plusDays(1))).toList();
  BigDecimal revenue=done.stream().map(com.hcl.hotel_booking_system.entity.Reservation::getTotalAmount).reduce(BigDecimal.ZERO,BigDecimal::add);
  long roomNights=done.stream().mapToLong(r->java.time.temporal.ChronoUnit.DAYS.between(r.getCheckInDate(),r.getCheckOutDate())).sum();
  BigDecimal adr=roomNights==0?BigDecimal.ZERO:revenue.divide(BigDecimal.valueOf(roomNights),2,RoundingMode.HALF_UP);
  return new AdrReportResponse(from,to,done.size(),revenue,adr);
 }
}
