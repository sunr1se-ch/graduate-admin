package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("achievement")
public class Achievement {

    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("user_id")
    private Long userId;

    @NotNull(message = "成果类型不能为空")
    private String type;

    @NotNull(message = "成果名称不能为空")
    private String title;

    private String status;

    private LocalDate date;

    private String description;

    @TableField("created_at")
    private LocalDateTime createdAt;
}
