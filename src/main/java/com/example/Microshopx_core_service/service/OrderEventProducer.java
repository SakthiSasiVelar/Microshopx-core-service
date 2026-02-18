package com.example.Microshopx_core_service.service;

import com.example.Microshopx_core_service.event.OrderNotificationEvent;
import com.example.Microshopx_core_service.event.OrderQuantityReduceEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderEventProducer {

    private static final String TOPIC_QUANTITY_REDUCE = "order-quantity-reduce";
    private static final String TOPIC_NOTIFICATION = "order-notification";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendQuantityReduceEvents(List<OrderQuantityReduceEvent> events) {
        for (OrderQuantityReduceEvent event : events) {
            log.info("Producing quantity reduce event for toyId: {}, quantity: {}",
                    event.getToyId(), event.getQuantity());
            kafkaTemplate.send(TOPIC_QUANTITY_REDUCE, event.getToyId().toString(), event);
        }
    }

    public void sendOrderNotificationEvent(OrderNotificationEvent event) {
        log.info("Producing order notification event for orderId: {}", event.getOrderId());
        kafkaTemplate.send(TOPIC_NOTIFICATION, event.getOrderId().toString(), event);
    }
}
