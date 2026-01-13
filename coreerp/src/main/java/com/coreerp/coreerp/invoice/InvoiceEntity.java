// src/main/java/com/coreerp/coreerp/invoice/InvoiceEntity.java
package com.coreerp.coreerp.invoice;

import com.coreerp.coreerp.company.CompanyEntity;
import com.coreerp.coreerp.customer.CustomerEntity;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "invoices", indexes = {
        @Index(name = "ix_invoice_company", columnList = "company_id"),
        @Index(name = "ix_invoice_customer", columnList = "customer_id"),
        @Index(name = "ix_invoice_created", columnList = "created_at")
})
public class InvoiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 30)
    private String invoiceNo;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private CustomerEntity customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private CompanyEntity company;

    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL)
    private List<InvoiceItemEntity> items;

    // getters & setters
    public Long getId() {
        return id;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public CustomerEntity getCustomer() {
        return customer;
    }

    public CompanyEntity getCompany() {
        return company;
    }

    public List<InvoiceItemEntity> getItems() {
        return items;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public void setCustomer(CustomerEntity customer) {
        this.customer = customer;
    }

    public void setCompany(CompanyEntity company) {
        this.company = company;
    }

    public void setItems(List<InvoiceItemEntity> items) {
        this.items = items;
    }
}
