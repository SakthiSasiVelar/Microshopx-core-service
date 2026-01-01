package com.example.Microshopx_core_service.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateOrderItemStatusRequest {
    private Long orderItemId;
    private String orderItemStatus;
}
