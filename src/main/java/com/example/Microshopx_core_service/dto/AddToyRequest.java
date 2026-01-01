package com.example.Microshopx_core_service.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddToyRequest {
    private String name;
    private String description;
    private Long categoryId;
    private Long brandId;
    private String ageRange;
    private String price;
    private String discount;
    private Integer quantity;
    private String imageUrl;
}
