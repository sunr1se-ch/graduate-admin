package com.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.entity.Achievement;
import com.example.mapper.AchievementMapper;
import com.example.service.AchievementService;
import org.springframework.stereotype.Service;

@Service
public class AchievementServiceImpl extends ServiceImpl<AchievementMapper, Achievement> implements AchievementService {

    @Override
    public boolean deleteWithOwnerCheck(Long id, Long currentUserId, String currentUserRole) {
        if (!"STUDENT".equals(currentUserRole)) {
            return this.removeById(id);
        }
        Achievement existing = this.getById(id);
        if (existing == null) {
            return false;
        }
        if (!currentUserId.equals(existing.getUserId())) {
            return false;
        }
        return this.removeById(id);
    }

    @Override
    public boolean saveWithOwnerCheck(Achievement achievement, Long currentUserId, String currentUserRole) {
        achievement.setUserId(currentUserId);
        if (achievement.getId() != null && "STUDENT".equals(currentUserRole)) {
            Achievement existing = this.getById(achievement.getId());
            if (existing != null && !currentUserId.equals(existing.getUserId())) {
                return false;
            }
        }
        return this.saveOrUpdate(achievement);
    }
}
