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
        Long userId = SecurityUtils.getCurrentUserId();
        String role = SecurityUtils.getCurrentUserRole();
        try {
            return Result.success(achievementService.saveWithOwnerCheck(achievement, userId, role));
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        Long userId = SecurityUtils.getCurrentUserId();
        String role = SecurityUtils.getCurrentUserRole();
        try {
            return Result.success(achievementService.deleteWithOwnerCheck(id, userId, role));
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }
}
