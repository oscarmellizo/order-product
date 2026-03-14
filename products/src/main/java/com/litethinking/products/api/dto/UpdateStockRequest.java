package com.litethinking.products.api.dto;

import jakarta.validation.constraints.NotNull;

public class UpdateStockRequest {
    
    @NotNull
    private Integer quantity;

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}

