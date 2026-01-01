package com.example.Microshopx_core_service.controllers;

import com.example.Microshopx_core_service.dto.CheckCouponRequest;
import com.example.Microshopx_core_service.dto.CheckCouponResponse;
import com.example.Microshopx_core_service.dto.SuccessResponse;
import com.example.Microshopx_core_service.service.CouponService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin
public class CouponController {

    private final CouponService couponService;

    @PostMapping("/coupon/valid/firstOrder")
    @PreAuthorize("hasRole('User')")
    public ResponseEntity<SuccessResponse<CheckCouponResponse>> validateCoupon(
            @RequestBody CheckCouponRequest request) {
        CheckCouponResponse result = couponService.checkCouponCode(request);
        return ResponseEntity.ok(new SuccessResponse<>(200, "Coupon validated successfully", result));
    }
}
