package com.example.Microshopx_core_service.service;

import com.example.Microshopx_core_service.client.ProductServiceClient;
import com.example.Microshopx_core_service.dto.ToyResponse;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceWrapper {

    private static final String PRODUCT_SERVICE = "productService";

    private final ProductServiceClient productServiceClient;

    @RateLimiter(name = PRODUCT_SERVICE)
    @CircuitBreaker(name = PRODUCT_SERVICE, fallbackMethod = "getToyByIdFallback")
    @Retry(name = PRODUCT_SERVICE)
    @Bulkhead(name = PRODUCT_SERVICE)
    public ToyResponse getToyById(Long toyId) {
        return productServiceClient.getToyById(toyId);
    }

    // Fallback is invoked when the circuit is open or all retries are exhausted
    public ToyResponse getToyByIdFallback(Long toyId, Throwable throwable) {
        log.error("Fallback triggered for getToyById(toyId={}): {}", toyId, throwable.getMessage());
        throw new RuntimeException("Product service is currently unavailable. Please try again later.");
    }
}
