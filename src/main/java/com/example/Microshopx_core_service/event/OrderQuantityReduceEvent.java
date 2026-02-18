package com.example.Microshopx_core_service.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderQuantityReduceEvent {
    private Long toyId;
    private Integer quantity;
}
