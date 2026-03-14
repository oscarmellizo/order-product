package com.litethinking.products.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.litethinking.products.api.dto.CreateProductRequest;
import com.litethinking.products.api.dto.ProductResponse;
import com.litethinking.products.api.dto.UpdateStockRequest;
import com.litethinking.products.error.BadRequestException;
import com.litethinking.products.error.NotFoundException;
import com.litethinking.products.repository.ProductRepository;
import com.litethinking.products.repository.entity.ProductEntity;

@Service
public class ProductService {
    
    private final ProductRepository repository;
    
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }
    
    public ProductResponse getById(Long id) {
        ProductEntity product = repository.findById(id)
            .orElseThrow(() -> new NotFoundException("Product not found: " + id));
        return new ProductResponse(product);
    }
    
    public List<ProductResponse> getAll() {
        return repository.findAll().stream()
            .map(ProductResponse::new)
            .toList();
    }
    
    public ProductResponse create(CreateProductRequest request) {
        ProductEntity product = new ProductEntity();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        
        repository.save(product);
        return new ProductResponse(product);
    }
    
    public ProductResponse updateStock(Long id, UpdateStockRequest request) {
        ProductEntity product = repository.findById(id)
            .orElseThrow(() -> new NotFoundException("Product not found: " + id));
        
        int newStock = product.getStock() + request.getQuantity();
        if (newStock < 0) {
            throw new BadRequestException("Insufficient stock");
        }
        
        product.setStock(newStock);
        repository.save(product);
        return new ProductResponse(product);
    }
}

