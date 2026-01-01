package com.example.Microshopx_core_service.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "discount_and_charges")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DiscountAndCharges extends BaseEntity {

    private String deliveryCharge;

    private String priceDiscount;
}
