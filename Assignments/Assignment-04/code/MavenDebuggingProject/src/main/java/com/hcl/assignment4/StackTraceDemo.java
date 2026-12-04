package com.hcl.assignment4;

public class StackTraceDemo {
    public static void main(String[] args) {
        String ageText = "twenty";

        // Deliberately invalid input to demonstrate NumberFormatException.
        int age = Integer.parseInt(ageText);

        System.out.println("Age: " + age);
    }
}
