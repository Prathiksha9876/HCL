
package com.hcl.hotel_booking_system.service;

import com.hcl.hotel_booking_system.dto.request.ReservationRequest;
import com.hcl.hotel_booking_system.dto.response.ReservationResponse;
import com.hcl.hotel_booking_system.enums.Role;

import java.time.LocalDate;
import java.util.List;

public interface ReservationService {

    List<ReservationResponse> searchAvailability(
            LocalDate checkIn, LocalDate checkOut, int adults, int children);

    ReservationResponse create(
            ReservationRequest request, String email, Role role);

    ReservationResponse get(Long id, String email, Role role);

    ReservationResponse getByConfirmation(
            String confirmation, String email, Role role);

    ReservationResponse confirm(Long id, String email, Role role);

    ReservationResponse cancel(Long id, String email, Role role);

    void expirePendingHolds();
}
