package com.example.Microshopx_core_service.service;

import com.example.Microshopx_core_service.Entity.Coupon;
import com.example.Microshopx_core_service.dto.CheckCouponRequest;
import com.example.Microshopx_core_service.dto.CheckCouponResponse;
import com.example.Microshopx_core_service.exception.InvalidCouponCodeException;
import com.example.Microshopx_core_service.exception.NotValidUserException;
import com.example.Microshopx_core_service.repository.CouponRepository;
import com.example.Microshopx_core_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CouponService {

    private final CouponRepository couponRepository;
    private final OrderRepository orderRepository;

    public CheckCouponResponse checkCouponCode(CheckCouponRequest request) {
        // Check if user already has orders (first order coupon)
        boolean hasOrders = orderRepository.existsByUserId(request.getUserId());
        if (hasOrders) {
            throw new NotValidUserException("This coupon is only valid for first-time orders");
        }

        Coupon coupon = couponRepository.findByCouponCode(request.getCouponCode())
                .orElseThrow(() -> new InvalidCouponCodeException("Invalid coupon code"));

        return CheckCouponResponse.builder()
                .couponCode(coupon.getCouponCode())
                .discountPrice(coupon.getDiscountPrice())
                .isValid(true)
                .build();
    }
}
