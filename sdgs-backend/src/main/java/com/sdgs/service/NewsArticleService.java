package com.sdgs.service;

import com.sdgs.entity.NewsArticle;
import com.sdgs.mapper.NewsArticleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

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
}
