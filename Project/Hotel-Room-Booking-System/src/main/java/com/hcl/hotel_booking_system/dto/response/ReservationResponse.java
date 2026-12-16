package com.hcl.hotel_booking_system.dto.response;
import com.hcl.hotel_booking_system.enums.ReservationStatus;
import java.math.BigDecimal;
import java.time.*;
public record ReservationResponse(Long id,String confirmationNumber,Long guestId,String guestName,Long roomTypeId,String roomTypeName,Long roomId,String roomNumber,LocalDate checkInDate,LocalDate checkOutDate,Integer adults,Integer children,BigDecimal totalAmount,ReservationStatus status,LocalDateTime holdExpiresAt) {}
