package com.example.Microshopx_core_service.service;

import com.example.Microshopx_core_service.Entity.CartItem;
import com.example.Microshopx_core_service.Entity.User;
import com.example.Microshopx_core_service.dto.*;
import com.example.Microshopx_core_service.exception.CartItemNotFoundException;
import com.example.Microshopx_core_service.repository.CartItemRepository;
import com.example.Microshopx_core_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartItemService {

    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final ProductServiceWrapper productServiceWrapper;

    @Transactional
    public CartItemResponse addCartItem(AddCartItemRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Fetch toy details from product service using Feign client
        ToyResponse toyResponse = productServiceWrapper.getToyById(request.getToyId());
        ToyDto toyDto = toyResponse.getData();

        // Validate stock quantity
        if (toyDto.getQuantity() < request.getQuantity()) {
            throw new RuntimeException("Requested quantity exceeds available stock. Available: " + toyDto.getQuantity());
        }

        CartItem cartItem = CartItem.builder()
                .user(user)
                .toyId(request.getToyId())
                .quantity(request.getQuantity())
                .build();

        CartItem savedCartItem = cartItemRepository.save(cartItem);
        return mapToCartItemResponse(savedCartItem);
    }

    @Transactional
    public UpdateCartItemResponse updateCartItem(UpdateCartItemRequest request) {
        CartItem cartItem = cartItemRepository.findById(request.getCartItemId())
                .orElseThrow(() -> new CartItemNotFoundException(request.getCartItemId()));

        // Fetch toy details from product service using Feign client
        ToyResponse toyResponse = productServiceWrapper.getToyById(request.getToyId());
        ToyDto toyDto = toyResponse.getData();

        boolean isQuantityExceed = false;

        // Check if requested quantity exceeds available stock
        if (toyDto.getQuantity() < request.getQuantity()) {
            isQuantityExceed = true;
        }

        cartItem.setQuantity(request.getQuantity());
        CartItem updatedCartItem = cartItemRepository.save(cartItem);

        return UpdateCartItemResponse.builder()
                .cartItemId(updatedCartItem.getId())
                .toyId(updatedCartItem.getToyId())
                .quantity(updatedCartItem.getQuantity())
                .isQuantityExceed(isQuantityExceed)
                .build();
    }

    @Transactional
    public CartItemResponse deleteCartItem(Long cartItemId) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new CartItemNotFoundException(cartItemId));

        CartItemResponse response = mapToCartItemResponse(cartItem);
        cartItemRepository.delete(cartItem);
        return response;
    }

    public List<CartItemResponse> getCartItemsByUserId(Long userId) {
        List<CartItem> cartItems = cartItemRepository.findByUserId(userId);
        return cartItems.stream().map(this::mapToCartItemResponse).collect(Collectors.toList());
    }

    @Transactional
    public List<CartItemResponse> deleteCartItemsByIdList(List<Long> cartItemIds) {
        List<CartItem> cartItems = cartItemRepository.findAllById(cartItemIds);
        List<CartItemResponse> responses = cartItems.stream()
                .map(this::mapToCartItemResponse)
                .collect(Collectors.toList());
        cartItemRepository.deleteAllById(cartItemIds);
        return responses;
    }

    private CartItemResponse mapToCartItemResponse(CartItem cartItem) {
        return CartItemResponse.builder()
                .cartItemId(cartItem.getId())
                .toyId(cartItem.getToyId())
                .quantity(cartItem.getQuantity())
                .build();
    }
}
