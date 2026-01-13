package com.coreerp.coreerp.customer.dto;

public class CustomerResponse {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private boolean active;

    public CustomerResponse(Long id, String name, String email, String phone, boolean active) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.active = active;
    }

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
}
