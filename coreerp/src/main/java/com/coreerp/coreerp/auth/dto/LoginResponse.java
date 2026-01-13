// src/main/java/com/coreerp/auth/dto/LoginResponse.java
package com.coreerp.coreerp.auth.dto;

public class LoginResponse {
    private String accessToken;

    private Long userId;
    private Long companyId;
    private String role;
    private String email;

    public LoginResponse(String accessToken, Long userId, Long companyId, String role, String email) {
        this.accessToken = accessToken;
        this.userId = userId;
        this.companyId = companyId;
        this.role = role;
        this.email = email;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public String getRole() {
        return role;
    }

    public String getEmail() {
        return email;
    }
}
