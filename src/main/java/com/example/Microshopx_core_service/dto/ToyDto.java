package com.example.Microshopx_core_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Data   
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ToyDto {
    private Long toyId;
    private String name;
    private String description;
    private Long categoryId;
    private Long brandId;
    private String ageRange;
    private String price;
    private String discount;
    private String imageUrl;
    private Integer quantity;
    private LocalDateTime arrivalDateTime;
}
