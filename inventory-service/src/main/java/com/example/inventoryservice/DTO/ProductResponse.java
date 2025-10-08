package com.example.inventoryservice.DTO;

public class ProductResponse {
    private long productId;
    private String name;
    private int quantity;

    public ProductResponse(Long productId, String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
        this.productId = productId;
    }

    public long getProductId() {
        return productId;
    }
    public void setProductId(long productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
