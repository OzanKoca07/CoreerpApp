package com.coreerp.coreerp.invoice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;

public interface InvoiceRepository extends JpaRepository<InvoiceEntity, Long> {

    // ✔ company.id üzerinden COUNT
    long countByCompany_Id(Long companyId);

    // ✔ totalAmount InvoiceItem üzerinden geliyorsa
    @Query("""
                select coalesce(sum(i.quantity * i.unitPrice), 0)
                from InvoiceItemEntity i
                where i.invoice.company.id = :companyId
            """)
    Double sumTotalAmountByCompanyId(@Param("companyId") Long companyId);

    @Query("""
                select coalesce(sum(ii.quantity * p.price), 0)
                from InvoiceEntity i
                join i.items ii
                join ii.product p
                where i.company.id = :companyId
                and i.createdAt >= :from
            """)
    Double revenueFromDate(
            @Param("companyId") Long companyId,
            @Param("from") Instant from);

    // ✔ company.id + order by
    List<InvoiceEntity> findAllByCompany_IdOrderByCreatedAtDesc(Long companyId);
}
