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
    public boolean deleteWithOwnerCheck(Long id, Long currentUserId, String currentUserRole) {
        if (!"STUDENT".equals(currentUserRole)) {
            return this.removeById(id);
        }
        WeeklyReport existing = this.getById(id);
        if (existing == null) {
            return false;
        }
        if (!currentUserId.equals(existing.getUserId())) {
            return false;
        }
        return this.removeById(id);
    }

    @Override
    public boolean saveWithOwnerCheck(WeeklyReport weeklyReport, Long currentUserId, String currentUserRole) {
        weeklyReport.setUserId(currentUserId);
        if (weeklyReport.getId() != null && "STUDENT".equals(currentUserRole)) {
            WeeklyReport existing = this.getById(weeklyReport.getId());
            if (existing != null && !currentUserId.equals(existing.getUserId())) {
                return false;
            }
        }
        return this.saveOrUpdate(weeklyReport);
    }
}
