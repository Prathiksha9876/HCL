
package com.hcl.hotel_booking_system.service;

import com.hcl.hotel_booking_system.dto.request.GuestRequest;
import com.hcl.hotel_booking_system.dto.response.GuestResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface GuestService {

    GuestResponse createGuest(GuestRequest request);

    Page<GuestResponse> getAllGuests(Pageable pageable);

    GuestResponse getGuestById(Long id);

    GuestResponse updateGuest(Long id, GuestRequest request);

    void deleteGuest(Long id);
}
