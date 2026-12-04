package com.hcl.assignment4;

public class Main {
    public static void main(String[] args) {
        double price = 200.0;
        int quantity = 3;

        double total = OrderCalculator.calculateTotal(price, quantity);

        System.out.println("Price per item: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Order total: " + total);
    }
}
