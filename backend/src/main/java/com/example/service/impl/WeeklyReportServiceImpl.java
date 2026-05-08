package com.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.entity.WeeklyReport;
import com.example.mapper.WeeklyReportMapper;
import com.example.service.WeeklyReportService;
import org.springframework.stereotype.Service;

@Service
public class WeeklyReportServiceImpl extends ServiceImpl<WeeklyReportMapper, WeeklyReport>
        implements WeeklyReportService {

    @Override
    public boolean isOwner(Long id, Long userId) {
        WeeklyReport report = this.getById(id);
        return report != null && report.getUserId().equals(userId);
    }

    @Override
    public boolean saveWithOwnershipCheck(WeeklyReport weeklyReport, Long userId) {
        if (weeklyReport.getId() != null) {
            WeeklyReport existing = this.getById(weeklyReport.getId());
            if (existing != null && !existing.getUserId().equals(userId)) {
                throw new RuntimeException("无权操作他人记录");
            }
        }
        weeklyReport.setUserId(userId);
        return this.saveOrUpdate(weeklyReport);
    }
}
