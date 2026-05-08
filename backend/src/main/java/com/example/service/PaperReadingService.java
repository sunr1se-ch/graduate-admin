package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.PaperReading;

public interface PaperReadingService extends IService<PaperReading> {
    boolean deleteWithOwnerCheck(Long id, Long currentUserId, String currentUserRole);
    boolean saveWithOwnerCheck(PaperReading paperReading, Long currentUserId, String currentUserRole);
}
