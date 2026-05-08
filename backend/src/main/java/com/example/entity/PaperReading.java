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
@TableName("paper_reading")
public class PaperReading {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;

    @NotNull(message = "阅读时间不能为空")
    private LocalDate readTime;

    @NotBlank(message = "论文题目不能为空")
    private String title;

    private String keywords;

    @NotBlank(message = "来源不能为空")
    private String source;

    @NotBlank(message = "作者不能为空")
    private String author;

    private String firstUnit;
    private String introduction;
    private String innovation;
    private String thoughts;
    private String attachmentPath;
    private LocalDateTime createdAt;
}
