package com.example.Microshopx_core_service.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddCategoryRequest {
    private String name;
    private String imageUrl;
}
