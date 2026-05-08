package com.example.controller;

import com.example.common.Result;
import com.example.entity.User;
import com.example.service.UserService;
import com.example.util.SecurityUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping
    public Result<List<User>> list() {
        String role = SecurityUtils.getCurrentUserRole();
        if (!"ADMIN".equals(role)) {
            return Result.error(403, "无权限访问");
        }
        List<User> users = userService.list(new LambdaQueryWrapper<User>().select(
                User::getId, User::getUsername, User::getRealName, User::getRole, User::getCreatedAt
        ));
        return Result.success(users);
    }

    @PostMapping
    public Result<Boolean> save(@RequestBody User user) {
        String role = SecurityUtils.getCurrentUserRole();
        if (!"ADMIN".equals(role)) {
            return Result.error(403, "无权限操作");
        }
        if (user.getId() == null) {
            if (user.getPassword() != null && !user.getPassword().isEmpty()) {
                user.setPassword(passwordEncoder.encode(user.getPassword()));
            }
        } else {
            User existing = userService.getById(user.getId());
            if (existing == null) {
                return Result.error("用户不存在");
            }
            if (user.getPassword() != null && !user.getPassword().isEmpty()) {
                user.setPassword(passwordEncoder.encode(user.getPassword()));
            } else {
                user.setPassword(existing.getPassword());
            }
        }
        return Result.success(userService.saveOrUpdate(user));
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        String role = SecurityUtils.getCurrentUserRole();
        if (!"ADMIN".equals(role)) {
            return Result.error(403, "无权限操作");
        }
        return Result.success(userService.removeById(id));
    }
}
