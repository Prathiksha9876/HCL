package com.hcl.hotel_booking_system.service.impl;
import com.hcl.hotel_booking_system.dto.request.FolioChargeRequest;
import com.hcl.hotel_booking_system.dto.response.*;
import com.hcl.hotel_booking_system.entity.*;
import com.hcl.hotel_booking_system.enums.*;
import com.hcl.hotel_booking_system.exception.ResourceNotFoundException;
import com.hcl.hotel_booking_system.repository.*;
import com.hcl.hotel_booking_system.service.FrontDeskService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
@Service @Transactional
public class FrontDeskServiceImpl implements FrontDeskService {
 private static final BigDecimal TAX=new BigDecimal("0.05");
 private final ReservationRepository reservations;private final RoomRepository rooms;private final FolioChargeRepository charges;
 public FrontDeskServiceImpl(ReservationRepository reservations,RoomRepository rooms,FolioChargeRepository charges){this.reservations=reservations;this.rooms=rooms;this.charges=charges;}
 @Override public ReservationResponse checkIn(Long reservationId,Long roomId){
  Reservation r=find(reservationId);if(r.getStatus()!=ReservationStatus.CONFIRMED)throw new IllegalArgumentException("Only confirmed reservations can check in");if(!java.time.LocalDate.now().equals(r.getCheckInDate()))throw new IllegalArgumentException("Check-in is allowed only on the reservation check-in date");
  Room room=rooms.findById(roomId).orElseThrow(()->new ResourceNotFoundException("Room not found: "+roomId));
  if(!Boolean.TRUE.equals(room.getActive())||room.getStatus()!=RoomStatus.AVAILABLE)throw new IllegalArgumentException("Selected room is not available");
  if(!room.getRoomType().getId().equals(r.getRoomType().getId()))throw new IllegalArgumentException("Selected room does not match reservation room type");
  room.setStatus(RoomStatus.OCCUPIED);r.setRoom(room);r.setStatus(ReservationStatus.CHECKED_IN);return map(r);
 }
 @Override public InvoiceResponse checkOut(Long reservationId){
  Reservation r=find(reservationId);if(r.getStatus()!=ReservationStatus.CHECKED_IN)throw new IllegalArgumentException("Reservation must be checked in before checkout");
  List<FolioChargeResponse> items=getFolio(reservationId);BigDecimal extras=items.stream().map(FolioChargeResponse::amount).reduce(BigDecimal.ZERO,BigDecimal::add);
  BigDecimal subtotal=r.getTotalAmount().add(extras);BigDecimal tax=subtotal.multiply(TAX).setScale(2,java.math.RoundingMode.HALF_UP);
  if(r.getRoom()!=null)r.getRoom().setStatus(RoomStatus.AVAILABLE);r.setStatus(ReservationStatus.CHECKED_OUT);
  return new InvoiceResponse(r.getConfirmationNumber(),r.getGuest().getFirstName()+" "+r.getGuest().getLastName(),r.getTotalAmount(),extras,subtotal,TAX,tax,subtotal.add(tax),items);
 }
 @Override public FolioChargeResponse addCharge(Long reservationId,FolioChargeRequest q){Reservation r=find(reservationId);if(r.getStatus()!=ReservationStatus.CHECKED_IN)throw new IllegalArgumentException("Charges can only be added to checked-in reservations");FolioCharge c=new FolioCharge();c.setReservation(r);c.setDescription(q.description());c.setAmount(q.amount());return map(charges.save(c));}
 @Override @Transactional(readOnly=true) public List<FolioChargeResponse> getFolio(Long reservationId){find(reservationId);return charges.findByReservationIdOrderByChargedAtAsc(reservationId).stream().map(this::map).toList();}
 private Reservation find(Long id){return reservations.findById(id).orElseThrow(()->new ResourceNotFoundException("Reservation not found: "+id));}
 private ReservationResponse map(Reservation r){return new ReservationResponse(r.getId(),r.getConfirmationNumber(),r.getGuest().getId(),r.getGuest().getFirstName()+" "+r.getGuest().getLastName(),r.getRoomType().getId(),r.getRoomType().getName(),r.getRoom()==null?null:r.getRoom().getId(),r.getRoom()==null?null:r.getRoom().getRoomNumber(),r.getCheckInDate(),r.getCheckOutDate(),r.getAdults(),r.getChildren(),r.getTotalAmount(),r.getStatus(),r.getHoldExpiresAt());}
 private FolioChargeResponse map(FolioCharge c){return new FolioChargeResponse(c.getId(),c.getDescription(),c.getAmount(),c.getChargedAt());}
}
