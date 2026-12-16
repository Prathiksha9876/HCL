
package com.hcl.hotel_booking_system.service.impl;

import com.hcl.hotel_booking_system.service.ReservationService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ReservationHoldExpiryScheduler {

    private final ReservationService service;

    public ReservationHoldExpiryScheduler(ReservationService service) {
        this.service = service;
    }

    @Scheduled(fixedDelay = 60000)
    public void expireHolds() {
        System.out.println("Reservation expiry scheduler running...");
        service.expirePendingHolds();
        System.out.println("Reservation expiry check completed.");
    }
}
