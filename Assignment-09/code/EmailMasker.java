package com.example.loggingmonitoring.logging;

public final class EmailMasker {

    private EmailMasker() {
    }

    public static String mask(String email) {
        if (email == null || email.isBlank()) {
            return email;
        }

        int atIndex = email.indexOf("@");

        if (atIndex <= 0 || atIndex != email.lastIndexOf("@")) {
            return "[INVALID_EMAIL]";
        }

        return email.substring(0, 1) + "***" + email.substring(atIndex);
    }
}
