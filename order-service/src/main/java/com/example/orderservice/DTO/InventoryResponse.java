package com.example.orderservice.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InventoryResponse {
    private Long productId;
    @JsonProperty("quantity")
    private Integer availableQuantity;

    public InventoryResponse(Long productId, Integer availableQuantity) {
        this.productId = productId;
        this.availableQuantity = availableQuantity;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Integer getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(Integer availableQuantity) {
        this.availableQuantity = availableQuantity;
    }
}
