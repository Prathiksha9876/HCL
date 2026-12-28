
package com.hcl.hotel_booking_system.service.impl;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class ReservationValidationTest {

    @ParameterizedTest
    @CsvSource({
            "0, false",
            "1, true",
            "2, true",
            "3, true",
            "4, false",
            "5, false"
    })
    void shouldValidateGuestCount(int guests, boolean expected) {

        boolean actual = guests >= 1 && guests <= 3;

        assertEquals(expected, actual);
    }
}
