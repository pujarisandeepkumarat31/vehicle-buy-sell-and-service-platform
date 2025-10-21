package com.vilt.kaveri.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.vilt.kaveri.dto.PriceEstimateDTO;

import java.util.Map;

@FeignClient(name = "price-estimation-service")
public interface PriceClient {
    @PostMapping("/price/estimate")
    PriceEstimateDTO estimate(@RequestBody Map<String, Object> body);
}
