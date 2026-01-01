package com.example.Microshopx_core_service.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemResponse {
    private Long orderItemId;
    private Long orderId;
    private Long toyId;
    private Integer quantity;
    private String price;
    private String orderItemStatus;
    private LocalDateTime statusActionDateTime;
}
