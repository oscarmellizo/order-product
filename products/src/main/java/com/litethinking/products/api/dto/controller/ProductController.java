package com.litethinking.products.api.dto.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.litethinking.products.api.dto.CreateProductRequest;
import com.litethinking.products.api.dto.ProductResponse;
import com.litethinking.products.api.dto.UpdateStockRequest;
import com.litethinking.products.service.ProductService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getById(@PathVariable("id") Long id, HttpServletRequest request) {
        String correlationId = request.getHeader("X-Correlation-Id");
        System.out.println("Products recibió correlation-id: " + correlationId);
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody CreateProductRequest requestProduct,
            HttpServletRequest request) {
        String correlationId = request.getHeader("X-Correlation-Id");
        System.out.println("Products recibió correlation-id: " + correlationId);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(requestProduct));
    }

    @PatchMapping("/{id}/stock")
    public ResponseEntity<ProductResponse> updateStock(
            @PathVariable("id") Long id,
            @Valid @RequestBody UpdateStockRequest requestStock, HttpServletRequest request) {
        String correlationId = request.getHeader("X-Correlation-Id");
        System.out.println("Products recibió correlation-id: " + correlationId);
        return ResponseEntity.ok(service.updateStock(id, requestStock));
    }
}
