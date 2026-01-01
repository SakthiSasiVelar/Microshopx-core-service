package com.example.Microshopx_core_service.dto;

import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuantityCheckResponse {
    private List<Long> moreQuantityToyIdList;
}
