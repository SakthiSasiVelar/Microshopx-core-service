package com.example.Microshopx_core_service.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateToyRequest {
    private Long toyId;
    private String name;
    private String description;
    private Long categoryId;
    private Long brandId;
    private String ageRange;
    private String price;
    private String discount;
    private Integer quantity;
    private String imageUrl;
    private LocalDateTime arrivalDateTime;
}
