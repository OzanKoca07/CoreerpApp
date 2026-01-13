// src/main/java/com/coreerp/customer/CustomerEntity.java
package com.coreerp.coreerp.customer;

import com.coreerp.coreerp.company.CompanyEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "customers", indexes = {
        @Index(name = "ix_customer_company", columnList = "company_id"),
        @Index(name = "ix_customer_email", columnList = "email")
})
public class CustomerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(length = 180)
    private String email;

    @Column(length = 30)
    private String phone;

    @Column(nullable = false)
    private boolean active = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private CompanyEntity company;

    // getters & setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isActive() {
        return active;
    }

    public CompanyEntity getCompany() {
        return company;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setCompany(CompanyEntity company) {
        this.company = company;
    }
}
