package com.example.Microshopx_core_service.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateCartItemResponse {
    private Long cartItemId;
    private Long toyId;
    private Integer quantity;
    private Boolean isQuantityExceed;
}
