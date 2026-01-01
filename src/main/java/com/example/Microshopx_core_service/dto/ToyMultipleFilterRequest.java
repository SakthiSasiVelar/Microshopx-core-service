package com.example.Microshopx_core_service.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ToyMultipleFilterRequest {
    private Long categoryId;
    private Long brandId;
    private String ageRange;
    private String minPrice;
    private String maxPrice;
}
