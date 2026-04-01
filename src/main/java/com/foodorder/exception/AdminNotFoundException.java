package com.foodorder.exception;

public class AdminNotFoundException extends RuntimeException {
    public AdminNotFoundException(String email) {
        super("Admin not found with email: " + email);
    }
}
