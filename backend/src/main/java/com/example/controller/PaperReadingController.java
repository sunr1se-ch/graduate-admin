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
        // 强制使用当前登录用户的 ID，防止越权写入他人数据
        paperReading.setUserId(SecurityUtils.getCurrentUserId());
        return Result.success(paperReadingService.saveOrUpdate(paperReading));
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        // 删除当前登录用户的论文阅读记录
        return Result.success(paperReadingService.removeById(id));
    }
}
