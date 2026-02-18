package com.example.Microshopx_core_service.service;

import com.example.Microshopx_core_service.Entity.Order;
import com.example.Microshopx_core_service.Entity.OrderItem;
import com.example.Microshopx_core_service.Entity.User;
import com.example.Microshopx_core_service.dto.*;
import com.example.Microshopx_core_service.enums.OrderStatus;
import com.example.Microshopx_core_service.event.OrderNotificationEvent;
import com.example.Microshopx_core_service.event.OrderQuantityReduceEvent;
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
        private final ProductServiceWrapper productServiceWrapper;
        private final OrderEventProducer orderEventProducer;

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
                        // Fetch toy details from product service using Feign client
                        ToyResponse toyResponse = productServiceWrapper.getToyById(itemRequest.getToyId());
                        ToyDto toyDto = toyResponse.getData();

                        // Validate that the toy exists and has sufficient stock
                        if (toyDto.getQuantity() < itemRequest.getQuantity()) {
                                throw new RuntimeException("Insufficient stock for toy ID: " + itemRequest.getToyId()
                                                + ". Available: " + toyDto.getQuantity() + ", Requested: "
                                                + itemRequest.getQuantity());
                        }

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

                // Publish quantity reduce events (consumed by product-service)
                List<OrderQuantityReduceEvent> quantityReduceEvents = savedOrderItems.stream()
                        .map(item -> OrderQuantityReduceEvent.builder()
                                .toyId(item.getToyId())
                                .quantity(item.getQuantity())
                                .build())
                        .collect(Collectors.toList());
                orderEventProducer.sendQuantityReduceEvents(quantityReduceEvents);

                // Publish order notification event (consumed by this service for logging)
                OrderNotificationEvent notificationEvent = OrderNotificationEvent.builder()
                        .orderId(savedOrder.getId())
                        .userId(savedOrder.getUser().getId())
                        .name(savedOrder.getName())
                        .contactNumber(savedOrder.getContactNumber())
                        .totalAmount(savedOrder.getTotalAmount())
                        .address(savedOrder.getAddress())
                        .pincode(savedOrder.getPincode())
                        .deliveryCharge(savedOrder.getDeliveryCharge())
                        .orderDateTime(savedOrder.getOrderDateTime())
                        .orderItems(savedOrderItems.stream()
                                .map(item -> OrderNotificationEvent.OrderItemDetail.builder()
                                        .orderItemId(item.getId())
                                        .toyId(item.getToyId())
                                        .quantity(item.getQuantity())
                                        .price(item.getPrice())
                                        .orderItemStatus(item.getOrderStatus())
                                        .build())
                                .collect(Collectors.toList()))
                        .build();
                orderEventProducer.sendOrderNotificationEvent(notificationEvent);

                return PlaceOrderResponse.builder()
                                .orderDetails(mapToOrderResponse(savedOrder))
                                .orderItemList(savedOrderItems.stream().map(this::mapToOrderItemResponse)
                                                .collect(Collectors.toList()))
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
