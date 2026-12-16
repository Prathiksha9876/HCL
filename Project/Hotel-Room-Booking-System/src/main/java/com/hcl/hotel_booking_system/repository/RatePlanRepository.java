
package com.hcl.hotel_booking_system.repository;

import com.hcl.hotel_booking_system.entity.RatePlan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RatePlanRepository extends JpaRepository<RatePlan, Long> {

    List<RatePlan> findByRoomTypeId(Long roomTypeId);

    boolean existsByNameIgnoreCaseAndRoomTypeId(
            String name, Long roomTypeId);

    boolean existsByNameIgnoreCaseAndRoomTypeIdAndIdNot(
            String name, Long roomTypeId, Long id);
}
