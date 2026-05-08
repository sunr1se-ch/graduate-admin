package com.example.controller;

import com.example.common.Result;
import com.example.entity.WeeklyReport;
import com.example.service.WeeklyReportService;
import com.example.util.SecurityUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import javax.validation.Valid;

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
        // 强制使用当前登录用户的 ID，防止越权写入他人数据
        weeklyReport.setUserId(SecurityUtils.getCurrentUserId());
        return Result.success(weeklyReportService.saveOrUpdate(weeklyReport));
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        // 删除当前登录用户的周报
        return Result.success(weeklyReportService.removeById(id));
    }
}
