package com.example.Microshopx_core_service.exception;

public class QuantityMoreThanStockException extends RuntimeException {
    public QuantityMoreThanStockException() {
        super("Requested quantity exceeds available stock");
    }

    public QuantityMoreThanStockException(String message) {
        super(message);
    }
}
