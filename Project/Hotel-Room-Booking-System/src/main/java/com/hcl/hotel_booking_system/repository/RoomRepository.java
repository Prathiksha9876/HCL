
package com.hcl.hotel_booking_system.repository;

import com.hcl.hotel_booking_system.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoomRepository extends JpaRepository<Room, Long> {

    boolean existsByRoomNumberIgnoreCase(String roomNumber);

    boolean existsByRoomNumberIgnoreCaseAndIdNot(
            String roomNumber, Long id);

    Optional<Room> findByRoomNumberIgnoreCase(String roomNumber);
}
