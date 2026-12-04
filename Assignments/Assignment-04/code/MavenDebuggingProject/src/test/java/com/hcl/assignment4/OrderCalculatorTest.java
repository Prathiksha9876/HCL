package com.hcl.assignment4;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderCalculatorTest {

    @Test
    void calculatesTotalByMultiplyingPriceAndQuantity() {
        assertEquals(600.0, OrderCalculator.calculateTotal(200.0, 3));
    }

    @Test
    void returnsZeroWhenQuantityIsZero() {
        assertEquals(0.0, OrderCalculator.calculateTotal(200.0, 0));
    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> OrderCalculator.calculateTotal(-10.0, 2));
    }

    @Test
    void rejectsNegativeQuantity() {
        assertThrows(IllegalArgumentException.class,
                () -> OrderCalculator.calculateTotal(10.0, -2));
    }
}
