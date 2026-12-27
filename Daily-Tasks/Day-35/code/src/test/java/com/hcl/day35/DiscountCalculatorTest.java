package com.hcl.day35;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DiscountCalculatorTest {

    private final DiscountCalculator calculator = new DiscountCalculator();

    @Test
    void shouldApplyTenPercentDiscountForAmountOfOneThousandOrMore() {
        assertEquals(1350.0, calculator.calculateFinalPrice(1500.0), 0.001);
    }
}
