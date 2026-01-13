// src/main/java/com/coreerp/coreerp/stock/dto/StockMovementCreateRequest.java
package com.coreerp.coreerp.stock.dto;

import com.coreerp.coreerp.stock.StockMovementEntity;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class StockMovementCreateRequest {

    @NotNull
    private Long productId;

    @NotNull
    private StockMovementEntity.Type type;

    @Min(1)
    private int quantity;

    private String note;

    public Long getProductId() {
        return productId;
    }

    public StockMovementEntity.Type getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getNote() {
        return note;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public void setType(StockMovementEntity.Type type) {
        this.type = type;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
