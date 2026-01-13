// src/main/java/com/coreerp/coreerp/product/ProductEntity.java
package com.coreerp.coreerp.product;

import com.coreerp.coreerp.company.CompanyEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "products", indexes = {
        @Index(name = "ix_product_company", columnList = "company_id"),
        @Index(name = "ix_product_sku", columnList = "sku")
})
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false, length = 50)
    private String sku;

    @Column(nullable = false)
    private Integer stock = 0;

    @Column(nullable = false)
    private boolean active = true;
    @Column(nullable = true)
    private Double price;

    @Column(nullable = true)
    private Integer lowStockThreshold = 5; // default değer sen belirlersin

    public int getLowStockThreshold() {
        return lowStockThreshold;
    }

    public void setLowStockThreshold(int lowStockThreshold) {
        this.lowStockThreshold = lowStockThreshold;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private CompanyEntity company;

    // getters & setters
    public Long getId() {
        return id;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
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

    public CompanyEntity getCompany() {
        return company;
    }

    public void setId(Long id) {
        this.id = id;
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

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setCompany(CompanyEntity company) {
        this.company = company;
    }
}
