package com.example.Microshopx_core_service.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderNotificationEvent {
    private Long orderId;
    private Long userId;
    private String name;
    private String contactNumber;
    private String totalAmount;
    private String address;
    private Integer pincode;
    private String deliveryCharge;
    private LocalDateTime orderDateTime;
    private List<OrderItemDetail> orderItems;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderItemDetail {
        private Long orderItemId;
        private Long toyId;
        private Integer quantity;
        private String price;
        private String orderItemStatus;
    }
}
