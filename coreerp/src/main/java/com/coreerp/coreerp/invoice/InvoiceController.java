// src/main/java/com/coreerp/coreerp/invoice/InvoiceController.java
package com.coreerp.coreerp.invoice;

import com.coreerp.coreerp.invoice.dto.InvoiceCreateRequest;
import com.coreerp.coreerp.invoice.dto.InvoiceResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {

    private final InvoiceService service;

    public InvoiceController(InvoiceService service) {
        this.service = service;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('COMPANY_ADMIN','MEMBER')")
    public InvoiceResponse create(@Valid @RequestBody InvoiceCreateRequest req) {
        return service.create(req);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('COMPANY_ADMIN','MEMBER')")
    public List<InvoiceResponse> list() {
        return service.list();
    }
}
