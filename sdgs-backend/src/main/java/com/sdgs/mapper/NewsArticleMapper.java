package com.sdgs.mapper;

import com.sdgs.entity.NewsArticle;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 新闻文章Mapper接口
 */
@Mapper
public interface NewsArticleMapper {
    
    /**
     * 根据ID查询新闻文章详情
     * @param id 文章ID
     * @return 新闻文章详情
     */
    @Select("SELECT id, cover_image_url, cover_summary, main_title, sub_title, " +
            "publish_time, content, created_at, updated_at " +
            "FROM news_articles WHERE id = #{id}")
    NewsArticle findById(@Param("id") Long id);
    
    /**
     * 查询所有新闻文章列表（可扩展分页功能）
     * @return 新闻文章列表
     */
    @Select("SELECT id, cover_image_url, cover_summary, main_title, sub_title, " +
            "publish_time, content, created_at, updated_at " +
            "FROM news_articles ORDER BY publish_time DESC")
    List<NewsArticle> findAll();
}
