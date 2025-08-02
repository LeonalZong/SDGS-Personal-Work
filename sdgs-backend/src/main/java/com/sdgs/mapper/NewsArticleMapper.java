package com.sdgs.mapper;

import com.sdgs.entity.NewsArticle;
import org.apache.ibatis.annotations.*;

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
    
    /**
     * 分页查询新闻文章列表
     * @param offset 偏移量
     * @param limit 每页数量
     * @return 新闻文章列表
     */
    @Select("SELECT id, cover_image_url, cover_summary, main_title, sub_title, " +
            "publish_time, content, created_at, updated_at " +
            "FROM news_articles ORDER BY publish_time DESC LIMIT #{limit} OFFSET #{offset}")
    List<NewsArticle> findByPage(@Param("offset") int offset, @Param("limit") int limit);
    
    /**
     * 查询新闻文章总数
     * @return 总数
     */
    @Select("SELECT COUNT(*) FROM news_articles")
    int countTotal();
    
    /**
     * 插入新闻文章
     * @param newsArticle 新闻文章
     * @return 影响行数
     */
    @Insert("INSERT INTO news_articles (cover_image_url, cover_summary, main_title, sub_title, publish_time, content) " +
            "VALUES (#{coverImageUrl}, #{coverSummary}, #{mainTitle}, #{subTitle}, #{publishTime}, #{content})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(NewsArticle newsArticle);
    
    /**
     * 更新新闻文章
     * @param newsArticle 新闻文章
     * @return 影响行数
     */
    @Update("UPDATE news_articles SET cover_image_url = #{coverImageUrl}, cover_summary = #{coverSummary}, " +
            "main_title = #{mainTitle}, sub_title = #{subTitle}, publish_time = #{publishTime}, " +
            "content = #{content}, updated_at = CURRENT_TIMESTAMP WHERE id = #{id}")
    int update(NewsArticle newsArticle);
    
    /**
     * 删除新闻文章
     * @param id 文章ID
     * @return 影响行数
     */
    @Delete("DELETE FROM news_articles WHERE id = #{id}")
    int deleteById(@Param("id") Long id);
}
