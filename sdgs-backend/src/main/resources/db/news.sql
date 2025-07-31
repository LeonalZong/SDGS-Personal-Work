-- 如果表已存在则删除
DROP TABLE IF EXISTS news_articles;

-- 创建新闻文章表
CREATE TABLE news_articles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '文章ID',
    cover_image_url VARCHAR(255) NOT NULL COMMENT '封面图片地址（网络或OSS URL）',
    cover_summary VARCHAR(255) NOT NULL COMMENT '封面简介',
    main_title VARCHAR(255) NOT NULL COMMENT '主标题',
    sub_title VARCHAR(255) DEFAULT NULL COMMENT '副标题',
    publish_time DATETIME NOT NULL COMMENT '发布时间',
    content LONGTEXT NOT NULL COMMENT '正文，存储Quill生成的HTML',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '记录创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='新闻文章表';

-- 插入示例数据
INSERT INTO news_articles
(cover_image_url, cover_summary, main_title, sub_title, publish_time, content)
VALUES
-- 示例1：科技新闻
('https://images.unsplash.com/photo-1504384308090-c894fdcc538d', 
 '科技新闻简报，讲述最新AI动态',
 '全球AI技术迎来突破',
 'OpenAI发布全新模型，性能大幅提升',
 NOW(),
 '<p>近日，<strong>OpenAI</strong> 发布了全新的大型语言模型，</p>
 <p>其在文本生成和代码能力方面取得了重大突破。</p>
 <img src="https://images.unsplash.com/photo-1581091870622-1e7eab2b1e2b" alt="AI示意图" />'),

-- 示例2：体育新闻
('https://images.unsplash.com/photo-1605647532628-8e4f7a1448d1',
 '体育快讯，足球世界杯最新战况',
 '世界杯半决赛精彩回顾',
 '法国队与巴西队鏖战90分钟',
 NOW(),
 '<p>在昨晚的比赛中，法国队与巴西队在常规时间战平，</p>
 <p>最终法国队通过点球大战胜出，晋级决赛。</p>
 <img src="https://images.unsplash.com/photo-1521412644187-c49fa049e84d" alt="比赛瞬间" />');
