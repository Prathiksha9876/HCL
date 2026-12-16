
package com.hcl.hotel_booking_system.service;

import com.hcl.hotel_booking_system.dto.request.RoomRequest;
import com.hcl.hotel_booking_system.dto.response.RoomResponse;

import java.util.List;

public interface RoomService {

    RoomResponse createRoom(RoomRequest request);

    List<RoomResponse> getAllRooms();

    RoomResponse getRoomById(Long id);

    RoomResponse updateRoom(Long id, RoomRequest request);

    void deleteRoom(Long id);
}
