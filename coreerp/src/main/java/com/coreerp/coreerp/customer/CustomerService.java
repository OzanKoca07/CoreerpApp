package com.coreerp.coreerp.customer;

import com.coreerp.coreerp.common.context.AppContext;
import com.coreerp.coreerp.common.security.CurrentUser;
import com.coreerp.coreerp.company.CompanyEntity;
import com.coreerp.coreerp.company.CompanyRepository;
import com.coreerp.coreerp.customer.dto.CustomerCreateRequest;
import com.coreerp.coreerp.customer.dto.CustomerResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {

    private final CustomerRepository customers;
    private final CompanyRepository companies;

    public CustomerService(CustomerRepository customers, CompanyRepository companies) {
        this.customers = customers;
        this.companies = companies;
    }

    public CustomerResponse create(CustomerCreateRequest req) {
        Long companyId = AppContext.getCompanyId();

        CompanyEntity company = companies.findById(companyId)
                .orElseThrow(() -> new IllegalStateException("Company not found"));

        CustomerEntity c = new CustomerEntity();
        c.setName(req.getName());
        c.setEmail(req.getEmail());
        c.setPhone(req.getPhone());
        c.setCompany(company);

        CustomerEntity saved = customers.save(c);

        return map(saved);
    }

    public List<CustomerResponse> list() {
        Long companyId = CurrentUser.get().getCompanyId();
        return customers.findAllByCompany_Id(companyId)
                .stream()
                .map(this::map)
                .collect(Collectors.toList());
    }

    private CustomerResponse map(CustomerEntity c) {
        return new CustomerResponse(
                c.getId(),
                c.getName(),
                c.getEmail(),
                c.getPhone(),
                c.isActive());
    }
}