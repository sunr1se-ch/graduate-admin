package com.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.entity.Achievement;
import com.example.mapper.AchievementMapper;
import com.example.service.AchievementService;
import org.springframework.stereotype.Service;

@Service
public class AchievementServiceImpl extends ServiceImpl<AchievementMapper, Achievement> implements AchievementService {

    @Override
    public boolean deleteWithOwnerCheck(Long id, Long currentUserId, String currentRole) {
        Achievement achievement = this.getById(id);
        if (achievement == null) {
            return false;
        }
        if ("ADMIN".equals(currentRole) || "SUPERVISOR".equals(currentRole)) {
            return this.removeById(id);
        }
        if (!achievement.getUserId().equals(currentUserId)) {
            throw new RuntimeException("无权删除他人的成果记录");
        }
        return this.removeById(id);
    }

    @Override
    public boolean saveWithOwnerCheck(Achievement achievement, Long currentUserId, String currentRole) {
        if (achievement.getId() != null) {
            Achievement existing = this.getById(achievement.getId());
            if (existing != null) {
                if (!"ADMIN".equals(currentRole) && !"SUPERVISOR".equals(currentRole)
                        && !existing.getUserId().equals(currentUserId)) {
                    throw new RuntimeException("无权修改他人的成果记录");
                }
            }
        }
        achievement.setUserId(currentUserId);
        return this.saveOrUpdate(achievement);
    }
}
