package com.example.Microshopx_core_service.dto;

import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlaceOrderRequest {
    private Long userId;
    private String name;
    private String contactNumber;
    private String totalAmount;
    private String address;
    private Integer pincode;
    private String deliveryCharge;
    private String successfulPaymentId;
    private List<AddOrderItemRequest> orderItems;
}
