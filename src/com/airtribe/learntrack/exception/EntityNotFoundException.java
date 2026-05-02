package com.airtribe.learntrack.exception;

/**
 * Thrown when a requested entity (Student, Course, Enrollment) is not found.
 * Demonstrates: custom exception, extends RuntimeException.
 */
public class EntityNotFoundException extends RuntimeException {

    public EntityNotFoundException(String message) {
        super(message);
    }
}
