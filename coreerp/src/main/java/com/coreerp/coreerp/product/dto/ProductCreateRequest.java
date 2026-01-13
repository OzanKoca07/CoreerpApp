// src/main/java/com/coreerp/coreerp/product/dto/ProductCreateRequest.java
package com.coreerp.coreerp.product.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class ProductCreateRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String sku;

    @Min(0)
    private int stock;

    public String getName() {
        return name;
    }

    public String getSku() {
        return sku;
    }

    public int getStock() {
        return stock;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
