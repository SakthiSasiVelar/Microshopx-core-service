package com.example.Microshopx_core_service.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewResponse {
    private Long reviewId;
    private Long userId;
    private Long toyId;
    private String ratings;
    private String reviewText;
    private LocalDateTime reviewDateTime;
    private String userName;
}
