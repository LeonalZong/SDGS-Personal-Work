package com.sdgs.controller;

import com.sdgs.common.Result;
import com.sdgs.entity.NewsArticle;
import com.sdgs.service.NewsArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 新闻文章控制器
 */
@RestController
@RequestMapping("/api/news")
@CrossOrigin
public class NewsArticleController {
    
    @Autowired
    private NewsArticleService newsArticleService;
    
    /**
     * 根据ID查询新闻文章详情
     * @param id 文章ID
     * @return 新闻文章详情
     */
    @GetMapping("/{id}")
    public Result<NewsArticle> getNewsArticleById(@PathVariable Long id) {
        try {
            NewsArticle article = newsArticleService.getNewsArticleById(id);
            if (article == null) {
                return Result.error(404, "文章不存在");
            }
            return Result.success(article);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error(500, "服务器内部错误");
        }
    }
    
    /**
     * 查询所有新闻文章列表
     * @return 新闻文章列表
     */
    @GetMapping("/list")
    public Result<List<NewsArticle>> getAllNewsArticles() {
        try {
            List<NewsArticle> articles = newsArticleService.getAllNewsArticles();
            return Result.success(articles);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error(500, "服务器内部错误");
        }
    }
    
    /**
     * 分页查询新闻文章列表
     * @param page 页码（从1开始）
     * @param size 每页数量，默认4
     * @return 分页结果
     */
    @GetMapping("/page")
    public Result<Map<String, Object>> getNewsArticlesByPage(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "4") int size) {
        try {
            Map<String, Object> result = newsArticleService.getNewsArticlesByPage(page, size);
            return Result.success(result);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error(500, "服务器内部错误");
        }
    }
}
