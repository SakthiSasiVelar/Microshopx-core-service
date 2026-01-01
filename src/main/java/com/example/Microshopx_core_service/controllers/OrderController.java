package com.example.Microshopx_core_service.controllers;

import com.example.Microshopx_core_service.dto.*;
import com.example.Microshopx_core_service.model.CustomUserDetails;
import com.example.Microshopx_core_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/order/placeOrder")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<SuccessResponse<PlaceOrderResponse>> placeOrder(
            @RequestBody PlaceOrderRequest request,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        // Set userId from authenticated user if not provided
        if (request.getUserId() == null) {
            request.setUserId(userDetails.getId());
        }
        PlaceOrderResponse result = orderService.placeOrder(request);
        return ResponseEntity.ok(new SuccessResponse<>(201, "Order placed successfully", result));
    }

    @GetMapping("/order/get/{orderId}")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<SuccessResponse<OrderResponse>> getOrderById(@PathVariable Long orderId) {
        OrderResponse result = orderService.getOrderById(orderId);
        return ResponseEntity.ok(new SuccessResponse<>(200, "Order fetched successfully", result));
    }
}
