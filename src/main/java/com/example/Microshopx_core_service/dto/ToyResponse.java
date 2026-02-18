package com.example.Microshopx_core_service.dto;

import lombok.*;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ToyResponse {
    private String status;
    private Integer statusCode;
    private String message;
    private ToyDto data;

}
