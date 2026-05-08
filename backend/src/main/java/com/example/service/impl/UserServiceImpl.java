package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.entity.User;
import com.example.mapper.UserMapper;
import com.example.service.UserService;
import com.example.util.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Map<String, Object> login(String username, String password) {
        String trimmedUsername = username != null ? username.trim() : null;
        String trimmedPassword = password != null ? password.trim() : null;

        User user = this.getOne(new LambdaQueryWrapper<User>().eq(User::getUsername, trimmedUsername));
        if (user != null) {
            String dbPassword = user.getPassword();
            if (passwordEncoder.matches(trimmedPassword, dbPassword) || (trimmedPassword != null && trimmedPassword.equals(dbPassword))) {
                String token = jwtUtils.generateToken(user);
                Map<String, Object> result = new HashMap<>();
                result.put("token", token);
                result.put("realName", user.getRealName());
                result.put("role", user.getRole());
                return result;
            }
        }
        return null;
    }
}
