package com.example.Microshopx_core_service.controllers;

import com.example.Microshopx_core_service.dto.*;
import com.example.Microshopx_core_service.service.OrderItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin
public class OrderItemController {

    private final OrderItemService orderItemService;

    @PutMapping("/orderItem/updateStatus")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<SuccessResponse<OrderItemResponse>> updateStatus(
            @RequestBody UpdateOrderItemStatusRequest request) {
        OrderItemResponse result = orderItemService.updateOrderItemStatus(request);
        return ResponseEntity.ok(new SuccessResponse<>(200, "Order item status updated successfully", result));
    }

    @PutMapping("/orderItem/cancel")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<SuccessResponse<CancelOrderItemResponse>> cancelOrderItem(
            @RequestBody CancelOrderItemRequest request) {
        CancelOrderItemResponse result = orderItemService.cancelOrderItem(request);
        return ResponseEntity.ok(new SuccessResponse<>(200, "Order item cancelled successfully", result));
    }

    @GetMapping("/orderItem/getAll/{userId}")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<SuccessResponse<List<OrderItemResponse>>> getAllByUserId(@PathVariable Long userId) {
        List<OrderItemResponse> result = orderItemService.getAllOrderItemsByUserId(userId);
        return ResponseEntity.ok(new SuccessResponse<>(200, "Order item list fetched successfully", result));
    }

    @GetMapping("/orderItem/filter/{status}")
    public ResponseEntity<SuccessResponse<List<OrderItemResponse>>> filterByStatus(@PathVariable String status) {
        List<OrderItemResponse> result = orderItemService.filterByStatus(status);
        return ResponseEntity.ok(new SuccessResponse<>(200, status + " order item list fetched successfully", result));
    }

    @GetMapping("/orderItem/get/{orderItemId}/{userId}")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<SuccessResponse<OrderItemResponse>> getOrderItemById(
            @PathVariable Long orderItemId, @PathVariable Long userId) {
        OrderItemResponse result = orderItemService.getOrderItemById(orderItemId, userId);
        return ResponseEntity.ok(new SuccessResponse<>(200, "Order item fetched successfully", result));
    }

    @GetMapping("/orderItem/getAll")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<SuccessResponse<List<OrderItemResponse>>> getAllOrderItems() {
        List<OrderItemResponse> result = orderItemService.getAllOrderItems();
        return ResponseEntity.ok(new SuccessResponse<>(200, "Order item list fetched successfully", result));
    }
}
