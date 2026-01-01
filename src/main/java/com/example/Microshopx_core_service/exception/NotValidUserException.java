package com.example.Microshopx_core_service.exception;

public class NotValidUserException extends RuntimeException {
    public NotValidUserException() {
        super("User not authorized for this action");
    }

    public NotValidUserException(String message) {
        super(message);
    }
}
