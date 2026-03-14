package com.litethinking.orders.service;

import com.litethinking.orders.api.dto.CreateOrderRequest;
import com.litethinking.orders.api.dto.OrderResponse;
import com.litethinking.orders.client.ProductClient;
import com.litethinking.orders.client.dto.ProductResponse;
import com.litethinking.orders.error.NotFoundException;
import com.litethinking.orders.repository.OrderRepository;
import com.litethinking.orders.repository.entity.OrderEntity;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    
    private final OrderRepository orderRepository;
    private final ProductClient productClient;
    
    public OrderService(OrderRepository orderRepository, ProductClient productClient) {
        this.orderRepository = orderRepository;
        this.productClient = productClient;
    }
    
    public OrderResponse create(CreateOrderRequest request) {
        // 1. Validar que el producto existe
        ProductResponse product;
        try {
            product = productClient.getProduct(request.getProductId());
        } catch (NotFoundException e) {
            throw new NotFoundException("Product not found: " + request.getProductId());
        } catch (Exception e) {
            throw new RuntimeException("Error validating product: " + e.getMessage());
        }
        
        // 2. Validar stock
        if (product.getStock() < request.getQuantity()) {
            throw new RuntimeException("Insufficient stock for product: " + product.getName());
        }
        
        // 3. Crear orden
        OrderEntity order = new OrderEntity();
        order.setCustomerEmail(request.getCustomerEmail());
        order.setProductId(product.getId());
        order.setProductName(product.getName());
        order.setQuantity(request.getQuantity());
        order.setTotal(product.getPrice() * request.getQuantity());
        order.setStatus("CREATED");
        
        orderRepository.save(order);
        
        return new OrderResponse(order);
    }
    
    public OrderResponse getById(Long id) {
        OrderEntity order = orderRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Order not found: " + id));
        return new OrderResponse(order);
    }
}
