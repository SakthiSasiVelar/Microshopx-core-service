package com.example.Microshopx_core_service.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddReviewRequest {
    private Long userId;
    private Long toyId;
    private String ratings;
    private String reviewText;
}
