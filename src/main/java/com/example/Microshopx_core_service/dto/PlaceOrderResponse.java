package com.example.Microshopx_core_service.dto;

import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlaceOrderResponse {
    private OrderResponse orderDetails;
    private List<OrderItemResponse> orderItemList;
}
