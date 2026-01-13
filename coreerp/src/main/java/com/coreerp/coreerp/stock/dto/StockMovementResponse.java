// src/main/java/com/coreerp/coreerp/stock/dto/StockMovementResponse.java
package com.coreerp.coreerp.stock.dto;

import java.time.Instant;

public class StockMovementResponse {

    private Long id;
    private String type;
    private int quantity;
    private String note;
    private Instant createdAt;
    private Long productId;

    public StockMovementResponse(Long id, String type, int quantity, String note, Instant createdAt, Long productId) {
        this.id = id;
        this.type = type;
        this.quantity = quantity;
        this.note = note;
        this.createdAt = createdAt;
        this.productId = productId;
    }

    public Long getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getNote() {
        return note;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Long getProductId() {
        return productId;
    }
}
