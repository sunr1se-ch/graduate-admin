package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.PaperReading;

public interface PaperReadingService extends IService<PaperReading> {

    boolean isOwner(Long id, Long userId);

    boolean saveWithOwnershipCheck(PaperReading paperReading, Long userId);
}
