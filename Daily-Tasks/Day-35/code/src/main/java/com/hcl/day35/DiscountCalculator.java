package com.hcl.day35;

public class DiscountCalculator {

    public double calculateFinalPrice(double amount) {
        if (amount >= 1000) {
            return amount * 0.90;
        }
        return amount;
    }
}
