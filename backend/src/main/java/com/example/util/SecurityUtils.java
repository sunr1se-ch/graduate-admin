package com.example.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;

@Component
public class SecurityUtils {

    private static JwtUtils jwtUtils;

    @Autowired
    public void setJwtUtils(JwtUtils jwtUtils) {
        SecurityUtils.jwtUtils = jwtUtils;
    }

    private static String getTokenFromRequest() {
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attrs == null) {
            return null;
        }
        HttpServletRequest request = attrs.getRequest();
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            return header.substring(7);
        }
        return null;
    }

    public static Long getCurrentUserId() {
        String token = getTokenFromRequest();
        if (token != null) {
            return jwtUtils.getUserIdFromToken(token);
        }
        return null;
    }

    public static String getCurrentUserRole() {
        String token = getTokenFromRequest();
        if (token != null) {
            return jwtUtils.getRoleFromToken(token);
        }
        return null;
    }

    public static String getCurrentUserRealName() {
        String token = getTokenFromRequest();
        if (token != null) {
            return jwtUtils.getRealNameFromToken(token);
        }
        return null;
    }

    public static String getCurrentUsername() {
        String token = getTokenFromRequest();
        if (token != null) {
            return jwtUtils.getUsernameFromToken(token);
        }
        return null;
    }
}
