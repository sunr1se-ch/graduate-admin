package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("weekly_report")
public class WeeklyReport {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private java.time.LocalDate weekStart;
    private java.time.LocalDate weekEnd;
    private String featuresJson;
    private String progress;
    private String nextPlan;
    private java.time.LocalDateTime createdAt;
}
