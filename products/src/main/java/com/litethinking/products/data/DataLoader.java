package com.litethinking.products.data;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.litethinking.products.repository.ProductRepository;
import com.litethinking.products.repository.entity.ProductEntity;

@Component
public class DataLoader implements CommandLineRunner {
    
    private final ProductRepository repository;
    
    public DataLoader(ProductRepository repository) {
        this.repository = repository;
    }
    
    @Override
    public void run(String... args) {
        ProductEntity p1 = new ProductEntity();
        p1.setName("Laptop");
        p1.setPrice(1200.00);
        p1.setStock(10);
        
        ProductEntity p2 = new ProductEntity();
        p2.setName("Mouse");
        p2.setPrice(25.00);
        p2.setStock(50);
        
        repository.saveAll(List.of(p1, p2));
    }
}
