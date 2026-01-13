// src/main/java/com/coreerp/coreerp/product/ProductController.java
package com.coreerp.coreerp.product;

import com.coreerp.coreerp.product.dto.ProductCreateRequest;
import com.coreerp.coreerp.product.dto.ProductResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('COMPANY_ADMIN','SUPER_ADMIN','MEMBER')")
    public ProductResponse create(@Valid @RequestBody ProductCreateRequest req) {
        return service.create(req);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('COMPANY_ADMIN','MEMBER')")
    public List<ProductResponse> list() {
        return service.list();
    }
}
