package com.example.controller;

import com.example.common.Result;
import com.example.entity.WeeklyReport;
import com.example.service.WeeklyReportService;
import com.example.util.SecurityUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/weekly-reports")
public class WeeklyReportController {

    @Autowired
    private WeeklyReportService weeklyReportService;

    @GetMapping
    public Result<List<WeeklyReport>> list() {
        Long userId = SecurityUtils.getCurrentUserId();
        String role = SecurityUtils.getCurrentUserRole();
        if ("STUDENT".equals(role)) {
            return Result.success(weeklyReportService
                    .list(new LambdaQueryWrapper<WeeklyReport>().eq(WeeklyReport::getUserId, userId)));
        }
        return Result.success(weeklyReportService.list());
    }

    @PostMapping
    public Result<Boolean> save(@Valid @RequestBody WeeklyReport weeklyReport) {
        Long userId = SecurityUtils.getCurrentUserId();
        String role = SecurityUtils.getCurrentUserRole();
        try {
            if ("STUDENT".equals(role)) {
                return Result.success(weeklyReportService.saveWithOwnershipCheck(weeklyReport, userId));
            }
            weeklyReport.setUserId(userId);
            return Result.success(weeklyReportService.saveOrUpdate(weeklyReport));
        } catch (RuntimeException e) {
            return Result.error(403, e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        Long userId = SecurityUtils.getCurrentUserId();
        String role = SecurityUtils.getCurrentUserRole();
        if ("STUDENT".equals(role) && !weeklyReportService.isOwner(id, userId)) {
            return Result.error(403, "无权删除他人记录");
        }
        return Result.success(weeklyReportService.removeById(id));
    }
}
