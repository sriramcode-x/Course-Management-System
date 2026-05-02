package com.airtribe.learntrack.exception;

/**
 * Thrown when the user provides invalid or empty input.
 */
public class InvalidInputException extends RuntimeException {

    public InvalidInputException(String message) {
        super(message);
    }
}
