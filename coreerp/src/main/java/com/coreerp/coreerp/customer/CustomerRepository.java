package com.coreerp.coreerp.customer;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<CustomerEntity, Long> {
    long countByCompanyId(Long companyId);

    List<CustomerEntity> findAllByCompany_Id(Long companyId);

    Optional<CustomerEntity> findByIdAndCompany_Id(Long id, Long companyId);
}