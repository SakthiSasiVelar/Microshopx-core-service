package com.example.Microshopx_core_service.client;

import com.example.Microshopx_core_service.dto.ToyResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "microshopx-product-service")
public interface ProductServiceClient {

    @GetMapping("/api/toy/{toyId}")
    ToyResponse getToyById(@PathVariable("toyId") Long toyId);
}
