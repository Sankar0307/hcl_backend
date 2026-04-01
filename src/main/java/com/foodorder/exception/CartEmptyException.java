package com.foodorder.exception;

public class CartEmptyException extends RuntimeException {
    public CartEmptyException() {
        super("Cart is empty. Please add items before placing an order.");
    }
}
