// src/main/java/com/coreerp/coreerp/invoice/dto/InvoiceCreateRequest.java
package com.coreerp.coreerp.invoice.dto;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public class InvoiceCreateRequest {

    @NotNull
    private Long customerId;

    @NotNull
    private List<InvoiceItemRequest> items;

    public Long getCustomerId() {
        return customerId;
    }

    public List<InvoiceItemRequest> getItems() {
        return items;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public void setItems(List<InvoiceItemRequest> items) {
        this.items = items;
    }
}
