package com.example.tailortwin.utils;

import java.util.regex.Pattern;

/**
 * Utility class providing robust form validation logic for TailorTwin.
 * Uses pure Java regex patterns to ensure high performance and seamless JVM unit testability.
 */
public final class InputValidator {

    // RFC 5322 compatible email validation pattern
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$"
    );

    private InputValidator() {
        // Prevent instantiation
    }

    /**
     * Checks if a string is non-null and not empty after trimming.
     */
    public static boolean isNotEmpty(String text) {
        return text != null && !text.trim().isEmpty();
    }

    /**
     * Validates email format using standard RFC compliant regex.
     */
    public static boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    /**
     * Validates password meets minimum security criteria (>= 6 characters).
     */
    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= Constants.MIN_PASSWORD_LENGTH;
    }

    /**
     * Checks whether password and confirm password match exactly.
     */
    public static boolean doPasswordsMatch(String password, String confirmPassword) {
        return password != null && password.equals(confirmPassword);
    }

    /**
     * Validates a 10-digit phone number format.
     */
    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        String cleaned = phone.replaceAll("[^0-9]", "");
        // If leading with standard country code like 91, extract last 10 digits
        if (cleaned.length() == 12 && cleaned.startsWith("91")) {
            cleaned = cleaned.substring(2);
        }
        return cleaned.length() == Constants.PHONE_NUMBER_LENGTH;
    }

    /**
     * Checks if the selected role is valid.
     */
    public static boolean isValidRole(String role) {
        if (role == null) {
            return false;
        }
        return role.equalsIgnoreCase("customer") || role.equalsIgnoreCase("tailor");
    }
}
