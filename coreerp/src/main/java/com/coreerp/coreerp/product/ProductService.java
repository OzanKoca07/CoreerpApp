// src/main/java/com/coreerp/coreerp/product/ProductService.java
package com.coreerp.coreerp.product;

import com.coreerp.coreerp.common.context.AppContext;
import com.coreerp.coreerp.common.security.CurrentUser;
import com.coreerp.coreerp.company.CompanyEntity;
import com.coreerp.coreerp.company.CompanyRepository;
import com.coreerp.coreerp.product.dto.ProductCreateRequest;
import com.coreerp.coreerp.product.dto.ProductResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository products;
    private final CompanyRepository companies;

    public ProductService(ProductRepository products, CompanyRepository companies) {
        this.products = products;
        this.companies = companies;
    }

    public ProductResponse create(ProductCreateRequest req) {
        Long companyId = AppContext.getCompanyId();

        if (products.existsBySkuAndCompany_Id(req.getSku(), companyId)) {
            throw new IllegalStateException("SKU already exists");
        }

        CompanyEntity company = companies.findById(companyId)
                .orElseThrow(() -> new IllegalStateException("Company not found"));

        ProductEntity p = new ProductEntity();
        p.setName(req.getName());
        p.setSku(req.getSku());
        p.setStock(req.getStock());
        p.setCompany(company);

        ProductEntity saved = products.save(p);
        return map(saved);
    }

    public List<ProductResponse> list() {
        Long companyId = CurrentUser.get().getCompanyId();

        return products.findAllByCompany_Id(companyId)
                .stream()
                .map(this::map)
                .collect(Collectors.toList());
    }

    private ProductResponse map(ProductEntity p) {
        return new ProductResponse(
                p.getId(),
                p.getName(),
                p.getSku(),
                p.getStock(),
                p.isActive());
    }
}
