package com.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.entity.Achievement;
import com.example.mapper.AchievementMapper;
import com.example.service.AchievementService;
import org.springframework.stereotype.Service;

@Service
public class AchievementServiceImpl extends ServiceImpl<AchievementMapper, Achievement> implements AchievementService {

    @Override
    public boolean isOwner(Long id, Long userId) {
        Achievement achievement = this.getById(id);
        return achievement != null && achievement.getUserId().equals(userId);
    }

    @Override
    public boolean saveWithOwnershipCheck(Achievement achievement, Long userId) {
        if (achievement.getId() != null) {
            Achievement existing = this.getById(achievement.getId());
            if (existing != null && !existing.getUserId().equals(userId)) {
                throw new RuntimeException("无权操作他人记录");
            }
        }
        achievement.setUserId(userId);
        return this.saveOrUpdate(achievement);
    }
}
