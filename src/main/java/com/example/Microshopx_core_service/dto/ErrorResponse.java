package com.example.Microshopx_core_service.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {
    private String status;
    private Integer statusCode;
    private String message;

    public ErrorResponse(Integer statusCode, String message) {
        this.status = "error";
        this.statusCode = statusCode;
        this.message = message;
    }
}
