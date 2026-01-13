// src/main/java/com/coreerp/coreerp/stock/StockMovementService.java
package com.coreerp.coreerp.stock;

import com.coreerp.coreerp.common.security.CurrentUser;
import com.coreerp.coreerp.company.CompanyEntity;
import com.coreerp.coreerp.company.CompanyRepository;
import com.coreerp.coreerp.product.ProductEntity;
import com.coreerp.coreerp.product.ProductRepository;
import com.coreerp.coreerp.stock.dto.StockMovementCreateRequest;
import com.coreerp.coreerp.stock.dto.StockMovementResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StockMovementService {

    private final StockMovementRepository movements;
    private final ProductRepository products;
    private final CompanyRepository companies;

    public StockMovementService(
            StockMovementRepository movements,
            ProductRepository products,
            CompanyRepository companies) {
        this.movements = movements;
        this.products = products;
        this.companies = companies;
    }

    @Transactional
    public StockMovementResponse create(StockMovementCreateRequest req) {
        Long companyId = CurrentUser.get().getCompanyId();

        ProductEntity product = products.findByIdAndCompany_Id(req.getProductId(), companyId)
                .orElseThrow(() -> new IllegalStateException("Product not found"));

        int newStock;

        switch (req.getType()) {
            case IN:
                newStock = product.getStock() + req.getQuantity();
                break;

            case OUT:
                if (product.getStock() < req.getQuantity()) {
                    throw new IllegalStateException("Insufficient stock");
                }
                newStock = product.getStock() - req.getQuantity();
                break;

            case ADJUST:
                newStock = req.getQuantity();
                break;

            default:
                throw new IllegalStateException("Invalid stock movement type");
        }

        product.setStock(newStock);

        CompanyEntity company = companies.findById(companyId)
                .orElseThrow(() -> new IllegalStateException("Company not found"));

        StockMovementEntity sm = new StockMovementEntity();
        sm.setType(req.getType());
        sm.setQuantity(req.getQuantity());
        sm.setNote(req.getNote());
        sm.setProduct(product);
        sm.setCompany(company);

        StockMovementEntity saved = movements.save(sm);

        return map(saved);
    }

    public List<StockMovementResponse> list() {
        Long companyId = CurrentUser.get().getCompanyId();

        return movements.findAllByCompany_IdOrderByCreatedAtDesc(companyId)
                .stream()
                .map(this::map)
                .collect(Collectors.toList());
    }

    private StockMovementResponse map(StockMovementEntity sm) {
        return new StockMovementResponse(
                sm.getId(),
                sm.getType().name(),
                sm.getQuantity(),
                sm.getNote(),
                sm.getCreatedAt(),
                sm.getProduct().getId());
    }
}
