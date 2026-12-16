package com.hcl.hotel_booking_system.controller;
import com.hcl.hotel_booking_system.dto.request.FolioChargeRequest;
import com.hcl.hotel_booking_system.dto.response.*;
import com.hcl.hotel_booking_system.service.FrontDeskService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/front-desk")
public class FrontDeskController {
 private final FrontDeskService service;
 public FrontDeskController(FrontDeskService service){this.service=service;}
 @PostMapping("/reservations/{reservationId}/check-in") public ReservationResponse checkIn(@PathVariable Long reservationId,@RequestParam Long roomId){return service.checkIn(reservationId,roomId);}
 @PostMapping("/reservations/{reservationId}/check-out") public InvoiceResponse checkOut(@PathVariable Long reservationId){return service.checkOut(reservationId);}
 @PostMapping("/reservations/{reservationId}/charges") public ResponseEntity<FolioChargeResponse> addCharge(@PathVariable Long reservationId,@Valid @RequestBody FolioChargeRequest request){return ResponseEntity.status(HttpStatus.CREATED).body(service.addCharge(reservationId,request));}
 @GetMapping("/reservations/{reservationId}/folio") public List<FolioChargeResponse> folio(@PathVariable Long reservationId){return service.getFolio(reservationId);}
}
