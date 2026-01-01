package com.example.Microshopx_core_service.exception;

public class EmailAlreadyTakenException extends RuntimeException {
    public EmailAlreadyTakenException() {
        super("Email is already registered");
    }

    public EmailAlreadyTakenException(String message) {
        super(message);
    }
}
