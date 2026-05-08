package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Achievement;

public interface AchievementService extends IService<Achievement> {
    boolean deleteWithOwnerCheck(Long id, Long currentUserId, String currentUserRole);
    boolean saveWithOwnerCheck(Achievement achievement, Long currentUserId, String currentUserRole);
}
