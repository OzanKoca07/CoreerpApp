// src/main/java/com/coreerp/coreerp/stock/StockMovementEntity.java
package com.coreerp.coreerp.stock;

import com.coreerp.coreerp.company.CompanyEntity;
import com.coreerp.coreerp.product.ProductEntity;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "stock_movements", indexes = {
        @Index(name = "ix_sm_company", columnList = "company_id"),
        @Index(name = "ix_sm_product", columnList = "product_id"),
        @Index(name = "ix_sm_created", columnList = "created_at")
})
public class StockMovementEntity {

    public enum Type {
        IN, OUT, ADJUST
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Type type;

    @Column(nullable = false)
    private int quantity;

    @Column(length = 255)
    private String note;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private ProductEntity product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private CompanyEntity company;

    // getters & setters
    public Long getId() {
        return id;
    }

    public Type getType() {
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

    public ProductEntity getProduct() {
        return product;
    }

    public CompanyEntity getCompany() {
        return company;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setProduct(ProductEntity product) {
        this.product = product;
    }

    public void setCompany(CompanyEntity company) {
        this.company = company;
    }
}
