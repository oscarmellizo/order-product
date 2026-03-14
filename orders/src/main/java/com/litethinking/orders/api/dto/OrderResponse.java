package com.litethinking.orders.api.dto;

import com.litethinking.orders.repository.entity.OrderEntity;

public class OrderResponse {
    private Long id;
    private String customerEmail;
    private Long productId;
    private String productName;
    private Integer quantity;
    private Double total;
    private String status;
    
    public OrderResponse() {
    }
    
    public OrderResponse(OrderEntity entity) {
        this.id = entity.getId();
        this.customerEmail = entity.getCustomerEmail();
        this.productId = entity.getProductId();
        this.productName = entity.getProductName();
        this.quantity = entity.getQuantity();
        this.total = entity.getTotal();
        this.status = entity.getStatus();
    }
    
    // Getters y Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getCustomerEmail() {
        return customerEmail;
    }
    
    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }
    
    public Long getProductId() {
        return productId;
    }
    
    public void setProductId(Long productId) {
        this.productId = productId;
    }
    
    public String getProductName() {
        return productName;
    }
    
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    public Integer getQuantity() {
        return quantity;
    }
    
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    
    public Double getTotal() {
        return total;
    }
    
    public void setTotal(Double total) {
        this.total = total;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
}
