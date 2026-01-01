package com.example.Microshopx_core_service.exception;

public class CartItemNotFoundException extends RuntimeException {
    public CartItemNotFoundException() {
        super("Cart item not found");
    }

    public CartItemNotFoundException(Long id) {
        super("Cart item not found with id: " + id);
    }

    public CartItemNotFoundException(String message) {
        super(message);
    }
}
