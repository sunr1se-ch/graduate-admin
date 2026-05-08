package com.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.entity.PaperReading;
import com.example.mapper.PaperReadingMapper;
import com.example.service.PaperReadingService;
import org.springframework.stereotype.Service;

@Service
public class PaperReadingServiceImpl extends ServiceImpl<PaperReadingMapper, PaperReading>
        implements PaperReadingService {

    @Override
    public boolean isOwner(Long id, Long userId) {
        PaperReading paper = this.getById(id);
        return paper != null && paper.getUserId().equals(userId);
    }

    @Override
    public boolean saveWithOwnershipCheck(PaperReading paperReading, Long userId) {
        if (paperReading.getId() != null) {
            PaperReading existing = this.getById(paperReading.getId());
            if (existing != null && !existing.getUserId().equals(userId)) {
                throw new RuntimeException("无权操作他人记录");
            }
        }
        paperReading.setUserId(userId);
        return this.saveOrUpdate(paperReading);
    }
}
