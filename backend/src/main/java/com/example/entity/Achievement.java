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
@TableName("achievement")
public class Achievement {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;

    @NotBlank(message = "成果类型不能为空")
    private String type; // PAPER, PATENT, SOFTWARE

    @NotBlank(message = "成果名称不能为空")
    private String title;

    @NotBlank(message = "当前状态不能为空")
    private String status;

    @NotNull(message = "获得日期不能为空")
    private LocalDate date;

    private String description;
    private LocalDateTime createdAt;
}
