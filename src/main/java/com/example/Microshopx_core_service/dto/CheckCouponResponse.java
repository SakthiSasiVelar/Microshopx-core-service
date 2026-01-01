package com.example.Microshopx_core_service.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckCouponResponse {
    private String couponCode;
    private String discountPrice;
    private Boolean isValid;
}
