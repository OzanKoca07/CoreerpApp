// src/main/java/com/coreerp/coreerp/stock/StockMovementController.java
package com.coreerp.coreerp.stock;

import com.coreerp.coreerp.stock.dto.StockMovementCreateRequest;
import com.coreerp.coreerp.stock.dto.StockMovementResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-movements")
public class StockMovementController {

    private final StockMovementService service;

    public StockMovementController(StockMovementService service) {
        this.service = service;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('COMPANY_ADMIN','MEMBER')")
    public StockMovementResponse create(@Valid @RequestBody StockMovementCreateRequest req) {
        return service.create(req);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('COMPANY_ADMIN','MEMBER')")
    public List<StockMovementResponse> list() {
        return service.list();
    }
}
