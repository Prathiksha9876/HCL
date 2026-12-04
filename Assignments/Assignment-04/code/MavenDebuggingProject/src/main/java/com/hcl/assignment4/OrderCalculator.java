package com.hcl.assignment4;

public class OrderCalculator {

    public static double calculateTotal(double price, int quantity) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }

        // Corrected after debugging: total cost is price multiplied by quantity.
        return price * quantity;
    }
}
