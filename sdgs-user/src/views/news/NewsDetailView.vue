<template>
  <div class="news-detail">
    <div class="container">
      <!-- 面包屑导航 -->
      <div class="breadcrumb">
        <router-link to="/" class="icon-link">
          <img src="@/assets/home-icon.png" alt="首页" class="home-icon">
        </router-link>
        <img src="@/assets/arrow-icon.png" alt=">" class="separator">
        <router-link to="/news" class="breadcrumb-link">动态</router-link>
        <img src="@/assets/arrow-icon.png" alt=">" class="separator">
        <span class="current">{{ article.title }}</span>
      </div>

      <!-- 新闻头部信息 -->
      <div class="news-header">
        <h1 class="news-title">{{ article.title }}</h1>
        <h2 class="news-subtitle">{{ article.subtitle }}</h2>
        <div class="news-meta">
          <span class="publish-time">{{ article.publishTime }}</span>
        </div>
      </div>

      <!-- 新闻正文内容 -->
      <div class="news-content">
        <div class="content-text" v-html="article.content"></div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()
const articleId = route.params.id

// 文章数据
const article = ref({
  id: 1,
  title: '行远惟豫寻洛学，心灯映宋启新程',
  subtitle: '清华大学"思政实践"课程支队赴河南开展社会实践',
  publishTime: '2024年7月30日',
  content: `
    <p>7月7日至11日，由清华大学人文学院党委副书记赵金刚老师带队，人文学院、日新书院"思政实践"课程支队联合河南大学宋文化研究院等单位，以"洛学寻根理询初心'——程文化与新时代青年精神适育研习营"为主题开展思政实践。两校共50余名师生，历时5天，走遍开封、洛阳、郑州3地，考察12处历史古迹、抗战纪念地、产研一线，组织8场学术讲座，深入探寻二程理学文化根脉，感悟传统文化在当代的创造性转化、创新性发展。</p>
    
    <div class="content-image">
      <img src="data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iODAwIiBoZWlnaHQ9IjQwMCIgdmlld0JveD0iMCAwIDgwMCA0MDAiIGZpbGw9Im5vbmUiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyI+CjxyZWN0IHdpZHRoPSI4MDAiIGhlaWdodD0iNDAwIiBmaWxsPSIjRjNGNEY2Ii8+CjxwYXRoIGQ9Ik0zOTIgMTkxSDQwOFYyMDlIMzkyVjE5MVoiIGZpbGw9IiM5Q0E0QUYiLz4KPHN2ZyB4PSIzNjAiIHk9IjE3NSIgd2lkdGg9IjgwIiBoZWlnaHQ9IjUwIiB2aWV3Qm94PSIwIDAgMjQgMjQiIGZpbGw9Im5vbmUiPgo8cGF0aCBkPSJNMTMgMTJIMTdMMTkgMTRWMjBIMTdWMTRIMTNWMTJaIiBmaWxsPSIjOUNBM0FGIi8+CjxwYXRoIGQ9Ik01IDEySDlMMTEgMTRWMjBIOVYxNEg1VjEyWiIgZmlsbD0iIzlDQTNBRiIvPgo8L3N2Zz4KPC9zdmc+" alt="支队成员在河南大学明伦校区合影" />
      <p class="image-caption">支队成员在河南大学明伦校区合影</p>
    </div>
    
    <p>此次实践活动意义深远，不仅让师生们深入了解了中华优秀传统文化的深厚底蕴，更是一次理论与实践相结合的生动课堂。通过实地考察和学术交流，参与者们对程朱理学有了更加深刻的理解，也进一步认识到传统文化在新时代的价值和意义。</p>
    
    <p>活动期间，师生们先后参观了河南大学明伦校区、洛阳白马寺、龙门石窟等历史文化遗址，深入感受中华文明的博大精深。同时，还举办了多场学术讲座，邀请知名学者分享程朱理学的思想精髓和当代价值。</p>
    
    <p>此次"思政实践"课程的成功开展，为大学生思想政治教育提供了新的思路和方法，体现了高校在传承和弘扬中华优秀传统文化方面的重要作用。</p>
  `
})

onMounted(() => {
  // 根据路由参数加载对应文章
  console.log('加载文章ID:', articleId)
})
</script>

<style scoped>
.news-detail {
  min-height: 100vh;
  padding: 20px 0;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

/* 面包屑导航样式 */
.breadcrumb {
  display: flex;
  align-items: center;
  font-size: 20px;
  font-weight: 900 !important;
  color: #0167a5;
  margin-bottom: 16px;
  padding-left: 0;
  padding-right: 0;
  margin-top: 0;
}

.breadcrumb a,
.breadcrumb .current {
  color: #0167a5;
  text-decoration: none;
  font-weight: 700 !important;
}

.separator {
  width: 16px;
  height: 16px;
  margin: 0 8px;
  vertical-align: middle;
  object-fit: contain;
}

.home-icon {
  width: 30px;
  height: 30px;
  object-fit: contain;
  vertical-align: middle;
}

.breadcrumb-link:hover {
  color: #014f7d;
  text-decoration: underline;
}

.icon-link:hover .home-icon {
  filter: brightness(0.8);
  transform: scale(1.1);
  transition: all 0.3s ease;
}

/* 新闻头部信息 */
.news-header {
  padding: 40px;
  margin-bottom: 15px;
  text-align: center;
}

.news-title {
  font-size: 2.2rem;
  font-weight: 700;
  color: #333;
  margin-bottom: 16px;
  line-height: 1.3;
}

.news-subtitle {
  font-size: 1.2rem;
  font-weight: 400;
  color: #666;
  margin-bottom: 20px;
  line-height: 1.4;
}

.news-meta {
  font-size: 0.95rem;
  color: #888;
}

.publish-time {
  font-weight: 500;
}

/* 新闻正文内容 */
.news-content {
  padding: 40px;
}

.content-text {
  line-height: 1.8;
  color: #444;
  font-size: 1rem;
}

.content-text :deep(p) {
  margin-bottom: 20px;
  text-indent: 2em;
}

.content-text :deep(.content-image) {
  text-align: center;
  margin: 30px 0;
}

.content-text :deep(.content-image img) {
  max-width: 100%;
  height: auto;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.content-text :deep(.image-caption) {
  font-size: 0.9rem;
  color: #666;
  margin-top: 12px;
  font-style: italic;
  text-indent: 0;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .container {
    padding: 0 15px;
  }

  .news-header {
    padding: 30px 20px;
  }

  .news-title {
    font-size: 1.8rem;
  }

  .news-subtitle {
    font-size: 1.1rem;
  }

  .news-content {
    padding: 30px 20px;
  }

  .content-text {
    font-size: 0.95rem;
  }
}

@media (max-width: 480px) {
  .news-detail {
    padding: 20px 0;
  }

  .news-header {
    padding: 25px 15px;
  }

  .news-title {
    font-size: 1.6rem;
  }

  .news-subtitle {
    font-size: 1rem;
  }

  .news-content {
    padding: 25px 15px;
  }
}
</style>