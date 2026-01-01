package com.example.Microshopx_core_service.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CancelOrderItemResponse {
    private Long orderItemId;
    private String orderItemStatus;
    private String cancelReason;
    private LocalDateTime statusActionDateTime;
}
