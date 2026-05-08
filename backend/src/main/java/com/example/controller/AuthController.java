package com.example.controller;

import com.example.common.Result;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Map<String, String> params) {
        Map<String, Object> loginResult = userService.login(params.get("username"), params.get("password"));
        if (loginResult != null) {
            return Result.success(loginResult);
        }
        return Result.error("用户名或密码错误");
    }
}
