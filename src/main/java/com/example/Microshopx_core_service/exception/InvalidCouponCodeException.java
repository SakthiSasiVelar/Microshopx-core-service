package com.example.Microshopx_core_service.exception;

public class InvalidCouponCodeException extends RuntimeException {
    public InvalidCouponCodeException() {
        super("Invalid coupon code");
    }

    public InvalidCouponCodeException(String message) {
        super(message);
    }
}
