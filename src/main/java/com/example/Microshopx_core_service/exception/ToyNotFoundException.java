package com.example.Microshopx_core_service.exception;

public class ToyNotFoundException extends RuntimeException {
    public ToyNotFoundException() {
        super("Toy not found");
    }

    public ToyNotFoundException(Long id) {
        super("Toy not found with id: " + id);
    }

    public ToyNotFoundException(String message) {
        super(message);
    }
}
