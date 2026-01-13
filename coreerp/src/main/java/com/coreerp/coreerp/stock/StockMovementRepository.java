// src/main/java/com/coreerp/coreerp/stock/StockMovementRepository.java
package com.coreerp.coreerp.stock;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StockMovementRepository extends JpaRepository<StockMovementEntity, Long> {

    List<StockMovementEntity> findAllByCompany_IdOrderByCreatedAtDesc(Long companyId);

    @Query("""
                SELECT sm.product.id, sm.product.name, SUM(sm.quantity)
                FROM StockMovementEntity sm
                WHERE sm.company.id = :companyId AND sm.type = 'OUT'
                GROUP BY sm.product.id, sm.product.name
                ORDER BY SUM(sm.quantity) DESC
            """)
    List<Object[]> sumSoldByProduct(Long companyId);

    long countByCompanyId(Long companyId);

}
