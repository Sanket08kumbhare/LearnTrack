package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;


public class InputValidator {

    private InputValidator() {}

    public static void requireNonBlank(String value, String fieldName)
            throws InvalidInputException {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be blank.");
        }
    }

    public static void requirePositive(int value, String fieldName)
            throws InvalidInputException {
        if (value <= 0) {
            throw new InvalidInputException(fieldName + " must be a positive number.");
        }
    }

    public static void requireValidEmail(String email) throws InvalidInputException {
        requireNonBlank(email, "Email");
        if (!email.contains("@") || !email.contains(".")) {
            throw new InvalidInputException("'" + email + "' is not a valid email address.");
        }
    }
}
