package com.coreerp.coreerp.customer;

import com.coreerp.coreerp.customer.dto.CustomerCreateRequest;
import com.coreerp.coreerp.customer.dto.CustomerResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('COMPANY_ADMIN','MEMBER')")
    public CustomerResponse create(@Valid @RequestBody CustomerCreateRequest req) {
        return service.create(req);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('COMPANY_ADMIN','MEMBER')")
    public List<CustomerResponse> list() {
        return service.list();
    }
}
