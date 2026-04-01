package com.foodorder.exception;

public class InvalidAdminCredentialsException extends RuntimeException {
    public InvalidAdminCredentialsException(String message) {
        super(message);
    }
}
