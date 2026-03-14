package com.litethinking.orders.client;

import com.litethinking.orders.client.dto.ProductResponse;
import com.litethinking.orders.config.FeignConfig;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "products", url = "http://localhost:8082", configuration = FeignConfig.class)
public interface ProductClient {
    
    @GetMapping("/api/v1/products/{id}")
    ProductResponse getProduct(@PathVariable("id") Long id);
}
