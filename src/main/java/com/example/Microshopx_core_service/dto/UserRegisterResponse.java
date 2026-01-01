package com.example.Microshopx_core_service.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRegisterResponse {
    private Long userId;
    private String userName;
    private String email;
}
