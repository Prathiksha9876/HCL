
package com.hcl.hotel_booking_system.repository;

import com.hcl.hotel_booking_system.entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GuestRepository extends JpaRepository<Guest, Long> {

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    Optional<Guest> findByEmailIgnoreCase(String email);
}
