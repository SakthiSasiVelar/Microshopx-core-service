package com.example.Microshopx_core_service.controllers;

import com.example.Microshopx_core_service.dto.*;
import com.example.Microshopx_core_service.model.CustomUserDetails;
import com.example.Microshopx_core_service.service.CartItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin
public class CartItemController {

    private final CartItemService cartItemService;

    @PostMapping("/cartItem/add")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<SuccessResponse<CartItemResponse>> addCartItem(
            @RequestBody AddCartItemRequest request,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        // Set userId from authenticated user if not provided
        if (request.getUserId() == null) {
            request.setUserId(userDetails.getId());
        }
        CartItemResponse result = cartItemService.addCartItem(request);
        return ResponseEntity.ok(new SuccessResponse<>(201, "Cart item added successfully", result));
    }

    @PutMapping("/cartItem/update")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<SuccessResponse<UpdateCartItemResponse>> updateCartItem(
            @RequestBody UpdateCartItemRequest request) {
        UpdateCartItemResponse result = cartItemService.updateCartItem(request);
        return ResponseEntity.ok(new SuccessResponse<>(201, "Cart item updated successfully", result));
    }

    @DeleteMapping("/cartItem/delete/{cartItemId}")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<SuccessResponse<CartItemResponse>> deleteCartItem(@PathVariable Long cartItemId) {
        CartItemResponse result = cartItemService.deleteCartItem(cartItemId);
        return ResponseEntity.ok(new SuccessResponse<>(200, "Cart item deleted successfully", result));
    }

    @GetMapping("/cartItem/get/user/{userId}")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<SuccessResponse<List<CartItemResponse>>> getCartItemsByUserId(@PathVariable Long userId) {
        List<CartItemResponse> result = cartItemService.getCartItemsByUserId(userId);
        return ResponseEntity.ok(new SuccessResponse<>(200, "Cart item list fetched successfully", result));
    }

    @DeleteMapping("/cartItem/deleteList")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<SuccessResponse<List<CartItemResponse>>> deleteCartItemsByList(
            @RequestBody List<Long> cartItemIdList) {
        List<CartItemResponse> result = cartItemService.deleteCartItemsByIdList(cartItemIdList);
        return ResponseEntity.ok(new SuccessResponse<>(200, "Cart items deleted successfully", result));
    }
}
