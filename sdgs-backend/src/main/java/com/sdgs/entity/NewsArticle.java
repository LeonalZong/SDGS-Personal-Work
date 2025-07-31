package com.sdgs.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

/**
 * 新闻文章实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewsArticle {
    
    /**
     * 文章ID
     */
    private Long id;
    
    /**
     * 封面图片地址（网络或OSS URL）
     */
    private String coverImageUrl;
    
    /**
     * 封面简介
     */
    private String coverSummary;
    
    /**
     * 主标题
     */
    private String mainTitle;
    
    /**
     * 副标题
     */
    private String subTitle;
    
    /**
     * 发布时间
     */
    private LocalDateTime publishTime;
    
    /**
     * 正文，存储Quill生成的HTML
     */
    private String content;
    
    /**
     * 记录创建时间
     */
    private LocalDateTime createdAt;
    
    /**
     * 记录更新时间
     */
    private LocalDateTime updatedAt;
}
