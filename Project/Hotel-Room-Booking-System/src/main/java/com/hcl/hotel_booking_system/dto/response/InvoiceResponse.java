package com.hcl.hotel_booking_system.dto.response;
import java.math.BigDecimal;
import java.util.List;
public record InvoiceResponse(String confirmationNumber,String guestName,BigDecimal roomAmount,BigDecimal additionalCharges,BigDecimal subtotal,BigDecimal taxRate,BigDecimal taxAmount,BigDecimal grandTotal,List<FolioChargeResponse> charges) {}
