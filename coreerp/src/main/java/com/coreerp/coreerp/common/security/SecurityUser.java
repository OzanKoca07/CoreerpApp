// src/main/java/com/coreerp/coreerp/common/security/SecurityUser.java
package com.coreerp.coreerp.common.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

public class SecurityUser implements UserDetails {

    private final Long userId;
    private final Long companyId;
    private final String email;
    private final String role; // "SUPER_ADMIN" | "COMPANY_ADMIN" | "MEMBER"

    // ✅ Artık constructor sırası: (userId, companyId, email, role)
    public SecurityUser(Long userId, Long companyId, String email, String role) {
        this.userId = userId;
        this.companyId = companyId;
        this.email = email;
        this.role = role;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // hasRole("SUPER_ADMIN") => "ROLE_SUPER_ADMIN" bekler
        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role));
    }

    @Override
    public String getPassword() {
        return null;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
