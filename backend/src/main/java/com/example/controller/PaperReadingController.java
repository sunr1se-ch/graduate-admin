package com.example.controller;

import com.example.common.Result;
import com.example.entity.PaperReading;
import com.example.service.PaperReadingService;
import com.example.util.SecurityUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/papers")
public class PaperReadingController {

    @Autowired
    private PaperReadingService paperReadingService;

    @GetMapping
    public Result<List<PaperReading>> list() {
        Long userId = SecurityUtils.getCurrentUserId();
        String role = SecurityUtils.getCurrentUserRole();
        if ("STUDENT".equals(role)) {
            return Result.success(paperReadingService
                    .list(new LambdaQueryWrapper<PaperReading>().eq(PaperReading::getUserId, userId)));
        }
        return Result.success(paperReadingService.list());
    }

    @PostMapping
    public Result<Boolean> save(@Valid @RequestBody PaperReading paperReading) {
        Long userId = SecurityUtils.getCurrentUserId();
        String role = SecurityUtils.getCurrentUserRole();
        try {
            return Result.success(paperReadingService.saveWithOwnerCheck(paperReading, userId, role));
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        Long userId = SecurityUtils.getCurrentUserId();
        String role = SecurityUtils.getCurrentUserRole();
        try {
            return Result.success(paperReadingService.deleteWithOwnerCheck(id, userId, role));
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }
}
