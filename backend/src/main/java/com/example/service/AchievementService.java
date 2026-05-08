package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Achievement;

public interface AchievementService extends IService<Achievement> {

    boolean isOwner(Long id, Long userId);

    boolean saveWithOwnershipCheck(Achievement achievement, Long userId);
}
