package com.example.Microshopx_core_service.service;

import com.example.Microshopx_core_service.Entity.Order;
import com.example.Microshopx_core_service.Entity.OrderItem;
import com.example.Microshopx_core_service.Entity.User;
import com.example.Microshopx_core_service.dto.*;
import com.example.Microshopx_core_service.enums.OrderStatus;
import com.example.Microshopx_core_service.exception.OrderNotFoundException;
import com.example.Microshopx_core_service.repository.OrderItemRepository;
import com.example.Microshopx_core_service.repository.OrderRepository;
import com.example.Microshopx_core_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final UserRepository userRepository;

    @Transactional
    public PlaceOrderResponse placeOrder(PlaceOrderRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Kolkata"));

        Order order = Order.builder()
                .user(user)
                .name(request.getName())
                .contactNumber(request.getContactNumber())
                .totalAmount(request.getTotalAmount())
                .address(request.getAddress())
                .pincode(request.getPincode())
                .deliveryCharge(request.getDeliveryCharge())
                .successfulPaymentId(request.getSuccessfulPaymentId())
                .orderDateTime(now)
                .build();

        Order savedOrder = orderRepository.save(order);

        List<OrderItem> orderItems = new ArrayList<>();
        for (AddOrderItemRequest itemRequest : request.getOrderItems()) {
                // Toy toy = toyRepository.findById(itemRequest.getToyId())
                //         .orElseThrow(() -> new ToyNotFoundException(itemRequest.getToyId()));

            OrderItem orderItem = OrderItem.builder()
                    .order(savedOrder)
                    .toyId(itemRequest.getToyId())
                    .quantity(itemRequest.getQuantity())
                    .price(itemRequest.getPrice())
                    .orderStatus(OrderStatus.Confirmed.toString())
                    .statusActionDateTime(now)
                    .build();

            orderItems.add(orderItem);
        }

        List<OrderItem> savedOrderItems = orderItemRepository.saveAll(orderItems);

        return PlaceOrderResponse.builder()
                .orderDetails(mapToOrderResponse(savedOrder))
                .orderItemList(savedOrderItems.stream().map(this::mapToOrderItemResponse).collect(Collectors.toList()))
                .build();
    }

    public OrderResponse getOrderById(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
        return mapToOrderResponse(order);
    }

    private OrderResponse mapToOrderResponse(Order order) {
        return OrderResponse.builder()
                .orderId(order.getId())
                .userId(order.getUser().getId())
                .name(order.getName())
                .contactNumber(order.getContactNumber())
                .totalAmount(order.getTotalAmount())
                .address(order.getAddress())
                .pincode(order.getPincode())
                .deliveryCharge(order.getDeliveryCharge())
                .successfulPaymentId(order.getSuccessfulPaymentId())
                .orderDateTime(order.getOrderDateTime())
                .build();
    }

    private OrderItemResponse mapToOrderItemResponse(OrderItem orderItem) {
        return OrderItemResponse.builder()
                .orderItemId(orderItem.getId())
                .orderId(orderItem.getOrder().getId())
                .toyId(orderItem.getToyId())
                .quantity(orderItem.getQuantity())
                .price(orderItem.getPrice())
                .orderItemStatus(orderItem.getOrderStatus())
                .statusActionDateTime(orderItem.getStatusActionDateTime())
                .build();
    }
}
