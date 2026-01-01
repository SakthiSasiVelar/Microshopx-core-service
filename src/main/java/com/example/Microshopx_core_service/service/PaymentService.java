package com.example.Microshopx_core_service.service;

import com.example.Microshopx_core_service.dto.CreatePaymentIntentRequest;
import com.example.Microshopx_core_service.dto.PaymentIntentResponse;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    @Value("${stripe.secret-key}")
    private String stripeSecretKey;

    @PostConstruct
    public void init() {
        Stripe.apiKey = stripeSecretKey;
    }

    public PaymentIntentResponse createPaymentIntent(CreatePaymentIntentRequest request) throws StripeException {
        long amountInPaise = request.getAmount() * 100;

        PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                .setAmount(amountInPaise)
                .setCurrency(request.getCurrency())
                .addPaymentMethodType("card")
                .build();

        PaymentIntent intent = PaymentIntent.create(params);

        return PaymentIntentResponse.builder()
                .clientSecret(intent.getClientSecret())
                .build();
    }
}
