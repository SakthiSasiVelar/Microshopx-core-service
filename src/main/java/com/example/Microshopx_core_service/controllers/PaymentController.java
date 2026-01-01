package com.example.Microshopx_core_service.controllers;

import com.example.Microshopx_core_service.dto.CreatePaymentIntentRequest;
import com.example.Microshopx_core_service.dto.PaymentIntentResponse;
import com.example.Microshopx_core_service.dto.SuccessResponse;
import com.example.Microshopx_core_service.service.PaymentService;
import com.stripe.exception.StripeException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/create-payment-intent")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<SuccessResponse<PaymentIntentResponse>> createPaymentIntent(
            @RequestBody CreatePaymentIntentRequest request) throws StripeException {
        PaymentIntentResponse result = paymentService.createPaymentIntent(request);
        return ResponseEntity.ok(new SuccessResponse<>(200, "Payment intent created successfully", result));
    }
}
