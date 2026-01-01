package com.example.Microshopx_core_service.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SuccessResponse<T> {
    private String status;
    private Integer statusCode;
    private String message;
    private T data;

    public SuccessResponse(Integer statusCode, String message, T data) {
        this.status = "success";
        this.statusCode = statusCode;
        this.message = message;
        this.data = data;
    }
}
