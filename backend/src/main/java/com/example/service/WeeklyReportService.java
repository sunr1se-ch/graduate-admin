package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.WeeklyReport;

public interface WeeklyReportService extends IService<WeeklyReport> {
    boolean deleteWithOwnerCheck(Long id, Long currentUserId, String currentUserRole);
    boolean saveWithOwnerCheck(WeeklyReport weeklyReport, Long currentUserId, String currentUserRole);
}
