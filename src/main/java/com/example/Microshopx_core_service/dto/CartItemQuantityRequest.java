package com.example.Microshopx_core_service.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartItemQuantityRequest {
    private Long toyId;
    private Integer quantity;
}
