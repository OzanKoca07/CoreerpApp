// src/main/java/com/coreerp/auth/AuthController.java
package com.coreerp.coreerp.auth;

import com.coreerp.coreerp.auth.dto.LoginRequest;
import com.coreerp.coreerp.auth.dto.LoginResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest req) {
        return authService.login(req);
    }
}
