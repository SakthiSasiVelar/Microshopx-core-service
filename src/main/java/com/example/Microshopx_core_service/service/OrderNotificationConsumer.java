package com.example.Microshopx_core_service.service;

import com.example.Microshopx_core_service.event.OrderNotificationEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderNotificationConsumer {

    @KafkaListener(
            topics = "order-notification",
            groupId = "microshopx-core-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consumeOrderNotification(OrderNotificationEvent event) {
        log.info("========== ORDER PLACED SUCCESSFULLY ==========");
        log.info("Order ID: {}", event.getOrderId());
        log.info("Customer Name: {}", event.getName());
        log.info("Contact Number: {}", event.getContactNumber());
        log.info("Total Amount: {}", event.getTotalAmount());
        log.info("Address: {}, Pincode: {}", event.getAddress(), event.getPincode());
        log.info("Delivery Charge: {}", event.getDeliveryCharge());
        log.info("Order Date: {}", event.getOrderDateTime());
        log.info("Number of Items: {}", event.getOrderItems() != null ? event.getOrderItems().size() : 0);

        if (event.getOrderItems() != null) {
            event.getOrderItems().forEach(item ->
                    log.info("  - Item ID: {}, Toy ID: {}, Quantity: {}, Price: {}, Status: {}",
                            item.getOrderItemId(), item.getToyId(), item.getQuantity(),
                            item.getPrice(), item.getOrderItemStatus())
            );
        }

        log.info("================================================");
    }
}
