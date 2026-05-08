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
    public boolean deleteWithOwnerCheck(Long id, Long currentUserId, String currentRole) {
        PaperReading paper = this.getById(id);
        if (paper == null) {
            return false;
        }
        if ("ADMIN".equals(currentRole) || "SUPERVISOR".equals(currentRole)) {
            return this.removeById(id);
        }
        if (!paper.getUserId().equals(currentUserId)) {
            throw new RuntimeException("无权删除他人的论文阅读记录");
        }
        return this.removeById(id);
    }

    @Override
    public boolean saveWithOwnerCheck(PaperReading paperReading, Long currentUserId, String currentRole) {
        if (paperReading.getId() != null) {
            PaperReading existing = this.getById(paperReading.getId());
            if (existing != null) {
                if (!"ADMIN".equals(currentRole) && !"SUPERVISOR".equals(currentRole)
                        && !existing.getUserId().equals(currentUserId)) {
                    throw new RuntimeException("无权修改他人的论文阅读记录");
                }
            }
        }
        paperReading.setUserId(currentUserId);
        return this.saveOrUpdate(paperReading);
    }
}
