package com.example.Microshopx_core_service.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CancelOrderItemRequest {
    private Long orderItemId;
    private String cancelReason;
}
