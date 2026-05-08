package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("weekly_report")
public class WeeklyReport {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;

    @NotNull(message = "周起始日不能为空")
    private LocalDate weekStart;

    @NotNull(message = "周结束日不能为空")
    private LocalDate weekEnd;

    private String featuresJson;

    @NotBlank(message = "进展情况不能为空")
    private String progress;

    private String nextPlan;
    private LocalDateTime createdAt;
}
