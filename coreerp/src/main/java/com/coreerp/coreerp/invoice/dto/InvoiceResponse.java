// src/main/java/com/coreerp/coreerp/invoice/dto/InvoiceResponse.java
package com.coreerp.coreerp.invoice.dto;

import java.time.Instant;
import java.util.List;

public class InvoiceResponse {

    private Long id;
    private String invoiceNo;
    private Instant createdAt;
    private Long customerId;
    private List<String> items;

    public InvoiceResponse(Long id, String invoiceNo, Instant createdAt, Long customerId, List<String> items) {
        this.id = id;
        this.invoiceNo = invoiceNo;
        this.createdAt = createdAt;
        this.customerId = customerId;
        this.items = items;
    }

    public Long getId() {
        return id;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public List<String> getItems() {
        return items;
    }
}
