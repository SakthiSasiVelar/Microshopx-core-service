package com.example.Microshopx_core_service.service;

import com.example.Microshopx_core_service.Entity.Order;
import com.example.Microshopx_core_service.Entity.OrderItem;
import com.example.Microshopx_core_service.dto.*;
import com.example.Microshopx_core_service.enums.OrderStatus;
import com.example.Microshopx_core_service.exception.NotValidUserException;
import com.example.Microshopx_core_service.exception.OrderItemNotFoundException;
import com.example.Microshopx_core_service.exception.OrderNotFoundException;
import com.example.Microshopx_core_service.repository.OrderItemRepository;
import com.example.Microshopx_core_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;
    private final OrderRepository orderRepository;

    @Transactional
    public OrderItemResponse updateOrderItemStatus(UpdateOrderItemStatusRequest request) {
        OrderItem orderItem = orderItemRepository.findById(request.getOrderItemId())
                .orElseThrow(() -> new OrderItemNotFoundException(request.getOrderItemId()));

        orderItem.setOrderStatus(request.getOrderItemStatus());
        orderItem.setStatusActionDateTime(getCurrentDateTime());

        OrderItem updatedOrderItem = orderItemRepository.save(orderItem);
        return mapToOrderItemResponse(updatedOrderItem);
    }

    @Transactional
    public CancelOrderItemResponse cancelOrderItem(CancelOrderItemRequest request) {
        OrderItem orderItem = orderItemRepository.findById(request.getOrderItemId())
                .orElseThrow(() -> new OrderItemNotFoundException(request.getOrderItemId()));

        orderItem.setCancelReason(request.getCancelReason());
        orderItem.setOrderStatus(OrderStatus.Cancelled.toString());
        orderItem.setStatusActionDateTime(getCurrentDateTime());

        OrderItem updatedOrderItem = orderItemRepository.save(orderItem);

        return CancelOrderItemResponse.builder()
                .orderItemId(updatedOrderItem.getId())
                .orderItemStatus(updatedOrderItem.getOrderStatus())
                .cancelReason(updatedOrderItem.getCancelReason())
                .statusActionDateTime(updatedOrderItem.getStatusActionDateTime())
                .build();
    }

    public List<OrderItemResponse> getAllOrderItemsByUserId(Long userId) {
        List<Order> userOrders = orderRepository.findByUserId(userId);
        List<Long> orderIds = userOrders.stream().map(Order::getId).collect(Collectors.toList());

        List<OrderItem> orderItems = orderItemRepository.findByOrderIdIn(orderIds);

        return orderItems.stream()
                .sorted(Comparator.comparing((OrderItem oi) -> userOrders.stream()
                        .filter(o -> o.getId().equals(oi.getOrder().getId()))
                        .findFirst()
                        .map(Order::getOrderDateTime)
                        .orElse(LocalDateTime.MIN))
                        .reversed())
                .map(this::mapToOrderItemResponse)
                .collect(Collectors.toList());
    }

    public List<OrderItemResponse> filterByStatus(String status) {
        List<OrderItem> orderItems = orderItemRepository.findByOrderStatus(status);
        return orderItems.stream().map(this::mapToOrderItemResponse).collect(Collectors.toList());
    }

    public OrderItemResponse getOrderItemById(Long orderItemId, Long userId) {
        OrderItem orderItem = orderItemRepository.findById(orderItemId)
                .orElseThrow(() -> new OrderItemNotFoundException(orderItemId));

        Order order = orderRepository.findById(orderItem.getOrder().getId())
                .orElseThrow(() -> new OrderNotFoundException(orderItem.getOrder().getId()));

        if (!order.getUser().getId().equals(userId)) {
            throw new NotValidUserException("User not authorized to view this order item");
        }

        return mapToOrderItemResponse(orderItem);
    }

    public List<OrderItemResponse> getAllOrderItems() {
        List<OrderItem> orderItems = orderItemRepository.findAll();
        return orderItems.stream().map(this::mapToOrderItemResponse).collect(Collectors.toList());
    }

    private LocalDateTime getCurrentDateTime() {
        return LocalDateTime.now(ZoneId.of("Asia/Kolkata"));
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
