package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

/**
 * Utility class for validating and parsing user input.
 * Demonstrates: static methods, basic exception handling.
 */
public class InputValidator {

    private InputValidator() {}

    /**
     * Ensures a string is non-null and non-blank.
     *
     * @throws InvalidInputException if the value is blank or null
     */
    public static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    /**
     * Safely parses a String to int.
     *
     * @throws InvalidInputException if the string is not a valid integer
     */
    public static int parseIntSafe(String value, String fieldName) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException(fieldName + " must be a valid number. Got: '" + value + "'");
        }
    }

    /**
     * Ensures an integer is positive (> 0).
     *
     * @throws InvalidInputException if the value is not positive
     */
    public static int requirePositive(int value, String fieldName) {
        if (value <= 0) {
            throw new InvalidInputException(fieldName + " must be a positive number.");
        }
        return value;
    }
}
