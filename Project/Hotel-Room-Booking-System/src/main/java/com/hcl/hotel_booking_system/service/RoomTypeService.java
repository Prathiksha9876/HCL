
package com.hcl.hotel_booking_system.service;

import com.hcl.hotel_booking_system.dto.request.RoomTypeRequest;
import com.hcl.hotel_booking_system.dto.response.RoomTypeResponse;

import java.util.List;

public interface RoomTypeService {

    RoomTypeResponse createRoomType(RoomTypeRequest request);

    List<RoomTypeResponse> getAllRoomTypes();

    RoomTypeResponse getRoomTypeById(Long id);

    RoomTypeResponse updateRoomType(Long id, RoomTypeRequest request);

    void deleteRoomType(Long id);
}
