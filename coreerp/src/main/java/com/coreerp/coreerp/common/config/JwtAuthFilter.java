package com.coreerp.coreerp.common.config;

import com.coreerp.coreerp.common.security.SecurityUser;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);

        try {

            Claims claims = jwtService.parseClaims(token);

            Long userId = Long.valueOf(claims.getSubject());

            // companyId güvenli dönüşüm
            Object companyObj = claims.get("companyId");
            Long companyId = null;
            if (companyObj instanceof Integer i)
                companyId = i.longValue();
            else if (companyObj instanceof Long l)
                companyId = l;
            else if (companyObj != null)
                companyId = Long.valueOf(companyObj.toString());

            String role = String.valueOf(claims.get("role"));
            String email = String.valueOf(claims.get("email"));

            SecurityUser principal = new SecurityUser(userId, companyId, email, role);

            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                    principal,
                    null,
                    principal.getAuthorities());

            // 🔥 Company Id’yi SecurityContext Details alanına yaz
            authentication.setDetails(companyId);

            SecurityContextHolder.getContext().setAuthentication(authentication);

        } catch (Exception ex) {
            SecurityContextHolder.clearContext();
        }

        filterChain.doFilter(request, response);
    }
}
