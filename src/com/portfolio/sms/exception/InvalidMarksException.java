package com.portfolio.sms.exception;

/**
 * Thrown when marks supplied for a student fall outside the valid
 * range (0-100) or cannot be parsed.
 */
public class InvalidMarksException extends Exception {

    public InvalidMarksException(String message) {
        super(message);
    }
}
