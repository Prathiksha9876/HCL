package com.hcl.hotel_booking_system.service;
import com.hcl.hotel_booking_system.dto.request.FolioChargeRequest;
import com.hcl.hotel_booking_system.dto.response.*;
import java.util.List;
public interface FrontDeskService {
 ReservationResponse checkIn(Long reservationId,Long roomId);
 InvoiceResponse checkOut(Long reservationId);
 FolioChargeResponse addCharge(Long reservationId,FolioChargeRequest request);
 List<FolioChargeResponse> getFolio(Long reservationId);
}
