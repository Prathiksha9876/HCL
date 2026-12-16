package com.hcl.hotel_booking_system.repository;
import com.hcl.hotel_booking_system.entity.Reservation;
import com.hcl.hotel_booking_system.enums.ReservationStatus;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
public interface ReservationRepository extends JpaRepository<Reservation,Long> {
 Optional<Reservation> findByConfirmationNumber(String confirmationNumber);
 @Query("select count(r) from Reservation r where r.roomType.id=:typeId and r.status in :statuses and r.checkInDate < :outDate and r.checkOutDate > :inDate")
 long countOverlapping(@Param("typeId") Long typeId,@Param("inDate") LocalDate inDate,@Param("outDate") LocalDate outDate,@Param("statuses") Collection<ReservationStatus> statuses);
 List<Reservation> findByStatusAndHoldExpiresAtBefore(ReservationStatus status, LocalDateTime now);
 @Query("select r from Reservation r where r.checkInDate <= :date and r.checkOutDate > :date and r.status in :statuses")
 List<Reservation> findOccupyingOn(@Param("date") LocalDate date,@Param("statuses") Collection<ReservationStatus> statuses);
}
