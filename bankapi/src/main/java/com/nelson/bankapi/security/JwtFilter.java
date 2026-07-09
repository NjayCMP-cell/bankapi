package com.nelson.bankapi.security;

import com.nelson.bankapi.security.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

// OncePerRequestFilter means this filter runs exactly once per request
// @Component means Spring manages it and plugs it into the filter chain
@Component
public class JwtFilter extends OncePerRequestFilter {

    // we need JwtUtil to extract the username from the token
    private final JwtUtil jwtUtil;

    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // Step 1: read the Authorization header from the request
        // it looks like: "Bearer eyJhbGci..."
        String authHeader = request.getHeader("Authorization");

        // Step 2: check if the header exists and starts with "Bearer "
        // if not — skip token validation and move to the next filter
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Step 3: extract the token by removing "Bearer " (7 characters) from the front
        String token = authHeader.substring(7);

        try {
            // Step 4: extract the username from the token using JwtUtil
            String username = jwtUtil.extractUsername(token);

            // Step 5: tell Spring Security this user is authenticated
            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(username, null, List.of());

            // Step 6: store the authentication in the SecurityContext
            SecurityContextHolder.getContext().setAuthentication(authentication);
        } catch (Exception e) {
            // token is invalid or expired — do nothing, request will be rejected by Spring Security
        }

        // Step 7: pass the request to the next filter in the chain
        filterChain.doFilter(request, response);
    }
}
