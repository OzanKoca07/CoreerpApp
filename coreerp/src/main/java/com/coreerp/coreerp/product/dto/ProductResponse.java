// src/main/java/com/coreerp/coreerp/product/dto/ProductResponse.java
package com.coreerp.coreerp.product.dto;

public class ProductResponse {

    private Long id;
    private String name;
    private String sku;
    private int stock;
    private boolean active;

    public ProductResponse(Long id, String name, String sku, int stock, boolean active) {
        this.id = id;
        this.name = name;
        this.sku = sku;
        this.stock = stock;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSku() {
        return sku;
    }

    public int getStock() {
        return stock;
    }

    public boolean isActive() {
        return active;
    }
}
