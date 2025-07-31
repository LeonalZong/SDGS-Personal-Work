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
 '2024-07-25 10:30:00',
 '<p>近日，<strong>OpenAI</strong> 发布了全新的大型语言模型，</p>
 <p>其在文本生成和代码能力方面取得了重大突破。</p>
 <img src="https://images.unsplash.com/photo-1581091870622-1e7eab2b1e2b" alt="AI示意图" />'),

-- 示例2：体育新闻
('https://images.unsplash.com/photo-1605647532628-8e4f7a1448d1',
 '体育快讯，足球世界杯最新战况',
 '世界杯半决赛精彩回顾',
 '法国队与巴西队鏖战90分钟',
 '2024-07-24 20:15:00',
 '<p>在昨晚的比赛中，法国队与巴西队在常规时间战平，</p>
 <p>最终法国队通过点球大战胜出，晋级决赛。</p>
 <img src="https://images.unsplash.com/photo-1521412644187-c49fa049e84d" alt="比赛瞬间" />'),

-- 示例3：环保新闻
('https://images.unsplash.com/photo-1569163139394-de4e4f43e4e5',
 '全球气候变化应对措施取得新进展',
 '联合国气候峰会达成重要共识',
 '195个国家共同承诺减少碳排放',
 '2024-07-23 14:20:00',
 '<p>在最新的联合国气候峰会上，各国代表就减少温室气体排放达成了重要共识。</p>
 <p>这标志着全球应对气候变化迈出了重要一步。</p>'),

-- 示例4：教育新闻
('https://images.unsplash.com/photo-1523240795612-9a054b0db644',
 '数字化教育改革推动教育公平发展',
 '在线教育平台助力偏远地区学生',
 '科技让优质教育资源触手可及',
 '2024-07-22 16:45:00',
 '<p>随着数字化教育技术的发展，越来越多的偏远地区学生能够享受到优质的教育资源。</p>
 <p>在线教育平台正在成为推动教育公平的重要力量。</p>'),

-- 示例5：健康新闻
('https://images.unsplash.com/photo-1559757148-5c350d0d3c56',
 '全球疫苗接种计划取得显著成效',
 '儿童疫苗接种率创历史新高',
 'WHO报告显示预防接种成果显著',
 '2024-07-21 09:30:00',
 '<p>世界卫生组织最新报告显示，全球儿童疫苗接种率已达到历史最高水平。</p>
 <p>这一成就有效降低了多种传染病的发病率。</p>'),

-- 示例6：经济新闻
('https://images.unsplash.com/photo-1611974789855-9c2a0a7236a3',
 '绿色金融推动可持续发展目标实现',
 'ESG投资理念深入人心',
 '金融机构积极践行可持续发展',
 '2024-07-20 11:15:00',
 '<p>越来越多的金融机构将环境、社会和治理（ESG）因素纳入投资决策。</p>
 <p>绿色金融正在成为推动全球可持续发展的重要引擎。</p>'),

-- 示例7：科技创新
('https://images.unsplash.com/photo-1518709268805-4e9042af2176',
 '清洁能源技术突破助力碳中和目标',
 '太阳能发电效率再创新高',
 '新型太阳能电池板转换率突破25%',
 '2024-07-19 13:50:00',
 '<p>最新研发的太阳能电池板技术将光电转换效率提升至25%以上。</p>
 <p>这一突破将大大降低清洁能源的使用成本。</p>'),

-- 示例8：社会发展
('https://images.unsplash.com/photo-1488521787991-ed7bbaae773c',
 '城市可持续发展规划引领未来',
 '智慧城市建设成效显著',
 '数字化管理提升城市运行效率',
 '2024-07-18 15:25:00',
 '<p>多个城市通过智慧化改造，显著提升了城市管理效率和居民生活质量。</p>
 <p>可持续发展理念正在重塑城市的未来。</p>');
