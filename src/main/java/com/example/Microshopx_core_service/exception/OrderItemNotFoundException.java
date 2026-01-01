package com.example.Microshopx_core_service.exception;

public class OrderItemNotFoundException extends RuntimeException {
    public OrderItemNotFoundException() {
        super("Order item not found");
    }

    public OrderItemNotFoundException(Long id) {
        super("Order item not found with id: " + id);
    }

    public OrderItemNotFoundException(String message) {
        super(message);
    }
}
