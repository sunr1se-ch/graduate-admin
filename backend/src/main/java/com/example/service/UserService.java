package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.dto.LoginResponse;
import com.example.entity.User;

public interface UserService extends IService<User> {
    LoginResponse login(String username, String password);
}
