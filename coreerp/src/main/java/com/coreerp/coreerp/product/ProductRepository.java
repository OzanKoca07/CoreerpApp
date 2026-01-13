// src/main/java/com/coreerp/coreerp/product/ProductRepository.java
package com.coreerp.coreerp.product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    List<ProductEntity> findAllByCompany_Id(Long companyId);

    Optional<ProductEntity> findByIdAndCompany_Id(Long id, Long companyId);

    // 1️⃣ SKU var mı? (Derived Query → @Query YOK)
    boolean existsBySkuAndCompany_Id(String sku, Long companyId);

    // 2️⃣ Şirkete ait toplam stok
    @Query("""
                select coalesce(sum(p.stock), 0)
                from ProductEntity p
                where p.company.id = :companyId
            """)
    Long sumStockByCompanyId(@Param("companyId") Long companyId);

    @Query("""
                select count(p)
                from ProductEntity p
                where p.company.id = :companyId
                and p.stock <= p.lowStockThreshold
            """)
    long countLowStockProducts(@Param("companyId") Long companyId);

    // 3️⃣ Şirkete ait ürün sayısı
    long countByCompany_Id(Long companyId);
}
