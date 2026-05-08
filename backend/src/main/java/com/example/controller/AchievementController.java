package com.example.controller;

import com.example.common.Result;
import com.example.entity.Achievement;
import com.example.service.AchievementService;
import com.example.util.SecurityUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/achievements")
public class AchievementController {

    @Autowired
    private AchievementService achievementService;

    @GetMapping
    public Result<List<Achievement>> list() {
        Long userId = SecurityUtils.getCurrentUserId();
        String role = SecurityUtils.getCurrentUserRole();
        if ("STUDENT".equals(role)) {
            return Result.success(achievementService
                    .list(new LambdaQueryWrapper<Achievement>().eq(Achievement::getUserId, userId)));
        }
        return Result.success(achievementService.list());
    }

    @PostMapping
    public Result<Boolean> save(@Valid @RequestBody Achievement achievement) {
        // 强制使用当前登录用户的 ID，防止越权写入他人数据
        achievement.setUserId(SecurityUtils.getCurrentUserId());
        return Result.success(achievementService.saveOrUpdate(achievement));
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        // 删除当前登录用户的成果记录
        return Result.success(achievementService.removeById(id));
    }
}
