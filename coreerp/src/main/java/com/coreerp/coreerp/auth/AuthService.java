// src/main/java/com/coreerp/auth/AuthService.java
package com.coreerp.coreerp.auth;

import com.coreerp.coreerp.auth.dto.LoginRequest;
import com.coreerp.coreerp.auth.dto.LoginResponse;
import com.coreerp.coreerp.common.config.JwtService;
import com.coreerp.coreerp.common.util.PasswordUtil;
import com.coreerp.coreerp.user.UserEntity;
import com.coreerp.coreerp.user.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository users;
    private final JwtService jwtService;

    public AuthService(UserRepository users, JwtService jwtService) {
        this.users = users;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest req) {
        UserEntity user = users.findByEmail(req.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (!user.isEnabled()) {
            throw new IllegalArgumentException("User disabled");
        }

        if (!PasswordUtil.matches(req.getPassword(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        Long companyId = user.getCompany() != null ? user.getCompany().getId() : null;

        String token = jwtService.generateAccessToken(
                user.getId(),
                companyId,
                user.getRole(),
                user.getEmail());

        return new LoginResponse(token, user.getId(), companyId, user.getRole().name(), user.getEmail());
    }
}
