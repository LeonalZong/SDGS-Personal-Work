package com.sdgs.service;

import com.sdgs.entity.NewsArticle;
import com.sdgs.mapper.NewsArticleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 新闻文章服务类
 */
@Service
public class NewsArticleService {
    
    @Autowired
    private NewsArticleMapper newsArticleMapper;
    
    /**
     * 根据ID查询新闻文章详情
     * @param id 文章ID
     * @return 新闻文章详情
     */
    public NewsArticle getNewsArticleById(Long id) {
        return newsArticleMapper.findById(id);
    }
    
    /**
     * 查询所有新闻文章列表
     * @return 新闻文章列表
     */
    public List<NewsArticle> getAllNewsArticles() {
        return newsArticleMapper.findAll();
    }
    
    /**
     * 分页查询新闻文章列表
     * @param page 页码（从1开始）
     * @param size 每页数量
     * @return 分页结果
     */
    public Map<String, Object> getNewsArticlesByPage(int page, int size) {
        int offset = (page - 1) * size;
        List<NewsArticle> articles = newsArticleMapper.findByPage(offset, size);
        int total = newsArticleMapper.countTotal();
        int totalPages = (int) Math.ceil((double) total / size);
        
        Map<String, Object> result = new HashMap<>();
        result.put("articles", articles);
        result.put("total", total);
        result.put("totalPages", totalPages);
        result.put("currentPage", page);
        result.put("size", size);
        
        return result;
    }
    
    /**
     * 保存新闻文章
     * @param newsArticle 新闻文章
     * @return 保存后的新闻文章
     */
    public NewsArticle saveNewsArticle(NewsArticle newsArticle) {
        if (newsArticle.getCreatedAt() == null) {
            newsArticle.setCreatedAt(LocalDateTime.now());
        }
        if (newsArticle.getUpdatedAt() == null) {
            newsArticle.setUpdatedAt(LocalDateTime.now());
        }
        newsArticleMapper.insert(newsArticle);
        return newsArticle;
    }
    
    /**
     * 更新新闻文章
     * @param newsArticle 新闻文章
     * @return 更新后的新闻文章
     */
    public NewsArticle updateNewsArticle(NewsArticle newsArticle) {
        newsArticle.setUpdatedAt(LocalDateTime.now());
        newsArticleMapper.update(newsArticle);
        return newsArticle;
    }
    
    /**
     * 删除新闻文章
     * @param id 文章ID
     * @return 是否删除成功
     */
    public boolean deleteNewsArticle(Long id) {
        return newsArticleMapper.deleteById(id) > 0;
    }
}
