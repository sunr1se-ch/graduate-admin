package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.WeeklyReport;

public interface WeeklyReportService extends IService<WeeklyReport> {

    boolean isOwner(Long id, Long userId);

    boolean saveWithOwnershipCheck(WeeklyReport weeklyReport, Long userId);
}
