package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("paper_reading")
public class PaperReading {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private java.time.LocalDate readTime;
    private String title;
    private String keywords;
    private String source;
    private String author;
    private String firstUnit;
    private String introduction;
    private String innovation;
    private String thoughts;
    private String attachmentPath;
    private java.time.LocalDateTime createdAt;
}
