package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dto.LoginResponse;
import com.example.entity.User;
import com.example.mapper.UserMapper;
import com.example.service.UserService;
import com.example.util.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public LoginResponse login(String username, String password) {
        String trimmedUsername = username != null ? username.trim() : null;
        String trimmedPassword = password != null ? password.trim() : null;
        
        User user = this.getOne(new LambdaQueryWrapper<User>().eq(User::getUsername, trimmedUsername));
        if (user != null) {
            String dbPassword = user.getPassword();
            if (passwordEncoder.matches(trimmedPassword, dbPassword) || (trimmedPassword != null && trimmedPassword.equals(dbPassword))) {
                LoginResponse response = new LoginResponse();
                response.setToken(jwtUtils.generateToken(user));
                response.setRealName(user.getRealName());
                response.setRole(user.getRole());
                return response;
            }
        }
        return null;
    }
}
