package com.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.entity.PaperReading;
import com.example.mapper.PaperReadingMapper;
import com.example.service.PaperReadingService;
import org.springframework.stereotype.Service;

@Service
public class PaperReadingServiceImpl extends ServiceImpl<PaperReadingMapper, PaperReading>
        implements PaperReadingService {
}
