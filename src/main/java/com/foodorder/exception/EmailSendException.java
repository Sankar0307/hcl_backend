package com.foodorder.exception;

public class EmailSendException extends RuntimeException {
    public EmailSendException(String recipient, Throwable cause) {
        super("Failed to send email to: " + recipient, cause);
    }
}
