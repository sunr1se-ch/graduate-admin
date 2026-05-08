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
    public boolean deleteWithOwnerCheck(Long id, Long currentUserId, String currentRole) {
        WeeklyReport report = this.getById(id);
        if (report == null) {
            return false;
        }
        if ("ADMIN".equals(currentRole) || "SUPERVISOR".equals(currentRole)) {
            return this.removeById(id);
        }
        if (!report.getUserId().equals(currentUserId)) {
            throw new RuntimeException("无权删除他人的周报记录");
        }
        return this.removeById(id);
    }

    @Override
    public boolean saveWithOwnerCheck(WeeklyReport weeklyReport, Long currentUserId, String currentRole) {
        if (weeklyReport.getId() != null) {
            WeeklyReport existing = this.getById(weeklyReport.getId());
            if (existing != null) {
                if (!"ADMIN".equals(currentRole) && !"SUPERVISOR".equals(currentRole)
                        && !existing.getUserId().equals(currentUserId)) {
                    throw new RuntimeException("无权修改他人的周报记录");
                }
            }
        }
        weeklyReport.setUserId(currentUserId);
        return this.saveOrUpdate(weeklyReport);
    }
}
