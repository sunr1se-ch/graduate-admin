package com.example.util;

import com.example.entity.User;
import com.example.service.UserService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtils {

    private static UserService userService;

    @Autowired
    public void setUserService(UserService userService) {
        SecurityUtils.userService = userService;
    }

    public static Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof String) {
            return Long.parseLong((String) authentication.getPrincipal());
        }
        return null;
    }

    public static String getCurrentUserRole() {
        Long userId = getCurrentUserId();
        if (userId != null) {
            User user = userService.getById(userId);
            if (user != null) {
                return user.getRole();
            }
        }
        return null;
    }

    public static User getCurrentUser() {
        Long userId = getCurrentUserId();
        if (userId != null) {
            return userService.getById(userId);
        }
        return null;
    }
}
