package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("weekly_report")
public class WeeklyReport {

    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("user_id")
    private Long userId;

    @NotNull(message = "周起始日不能为空")
    @TableField("week_start")
    private LocalDate weekStart;

    @NotNull(message = "周结束日不能为空")
    @TableField("week_end")
    private LocalDate weekEnd;

    @TableField("features_json")
    private String featuresJson;

    private String progress;

    @TableField("next_plan")
    private String nextPlan;

    @TableField("created_at")
    private LocalDateTime createdAt;
}
