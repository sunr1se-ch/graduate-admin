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
    public boolean deleteWithOwnerCheck(Long id, Long currentUserId, String currentUserRole) {
        if (!"STUDENT".equals(currentUserRole)) {
            return this.removeById(id);
        }
        PaperReading existing = this.getById(id);
        if (existing == null) {
            return false;
        }
        if (!currentUserId.equals(existing.getUserId())) {
            return false;
        }
        return this.removeById(id);
    }

    @Override
    public boolean saveWithOwnerCheck(PaperReading paperReading, Long currentUserId, String currentUserRole) {
        paperReading.setUserId(currentUserId);
        if (paperReading.getId() != null && "STUDENT".equals(currentUserRole)) {
            PaperReading existing = this.getById(paperReading.getId());
            if (existing != null && !currentUserId.equals(existing.getUserId())) {
                return false;
            }
        }
        return this.saveOrUpdate(paperReading);
    }
}
