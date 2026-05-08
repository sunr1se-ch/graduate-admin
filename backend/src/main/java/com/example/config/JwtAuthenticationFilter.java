package com.example.config;

import com.example.util.JwtUtils;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collections;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtils jwtUtils;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String path = request.getRequestURI();
        String method = request.getMethod();
        System.out.println("DEBUG Filter: Path=" + path + ", Method=" + method);

        String authHeader = request.getHeader("Authorization");
        System.out.println("DEBUG Filter: Authorization Header="
                + (authHeader != null ? authHeader.substring(0, Math.min(authHeader.length(), 15)) + "..." : "NULL"));

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            try {
                Claims claims = jwtUtils.getClaimsByToken(token);
                if (claims != null) {
                    Long userId = ((Number) claims.get("userId")).longValue();
                    String role = (String) claims.get("role");
                    System.out.println("DEBUG Filter: Token valid. User=" + userId + ", Role=" + role);

                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                            userId, null, Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role)));
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                } else {
                    System.out.println("DEBUG Filter: Token invalid (claims null)");
                }
            } catch (Exception e) {
                System.out.println("DEBUG Filter: Authentication Exception: " + e.getMessage());
            }
        }
        filterChain.doFilter(request, response);
    }
}
