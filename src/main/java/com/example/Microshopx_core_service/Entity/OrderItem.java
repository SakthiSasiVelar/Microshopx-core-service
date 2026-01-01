package com.example.Microshopx_core_service.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    private Long toyId;

    private Integer quantity;

    private String price;

    private String orderStatus;

    private LocalDateTime statusActionDateTime;

    private String cancelReason;
}
