package com.example.Microshopx_core_service.exception;

public class InvalidEmailPasswordException extends RuntimeException {
    public InvalidEmailPasswordException() {
        super("Invalid email or password");
    }

    public InvalidEmailPasswordException(String message) {
        super(message);
    }
}
