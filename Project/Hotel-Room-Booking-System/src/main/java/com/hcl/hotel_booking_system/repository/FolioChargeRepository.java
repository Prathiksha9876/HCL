package com.hcl.hotel_booking_system.repository;
import com.hcl.hotel_booking_system.entity.FolioCharge;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface FolioChargeRepository extends JpaRepository<FolioCharge,Long> {
 List<FolioCharge> findByReservationIdOrderByChargedAtAsc(Long reservationId);
}
