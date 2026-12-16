
package com.hcl.hotel_booking_system.service;

import com.hcl.hotel_booking_system.dto.request.RatePlanRequest;
import com.hcl.hotel_booking_system.dto.response.RatePlanResponse;

import java.util.List;

public interface RatePlanService {

    RatePlanResponse createRatePlan(RatePlanRequest request);

    List<RatePlanResponse> getAllRatePlans();

    List<RatePlanResponse> getRatePlansByRoomType(Long roomTypeId);

    RatePlanResponse getRatePlanById(Long id);

    RatePlanResponse updateRatePlan(Long id, RatePlanRequest request);

    void deleteRatePlan(Long id);
}
