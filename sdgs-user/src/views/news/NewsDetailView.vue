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
        <span class="current">{{ article.title || '新闻详情' }}</span>
      </div>

      <!-- 加载状态 -->
      <div v-if="loading" class="loading">
        <p>正在加载中...</p>
      </div>

      <!-- 新闻内容 -->
      <div v-else-if="article.id">
        <!-- 新闻头部信息 -->
        <div class="news-header">
          <h1 class="news-title">{{ article.title }}</h1>
          <h2 class="news-subtitle" v-if="article.subtitle">{{ article.subtitle }}</h2>
          <div class="news-meta">
            <span class="publish-time">{{ article.publishTime }}</span>
          </div>
        </div>

        <!-- 新闻正文内容 -->
        <div class="news-content">
          <div class="content-text" v-html="article.content"></div>
        </div>
      </div>

      <!-- 文章不存在提示 -->
      <div v-else class="not-found">
        <p>文章不存在或已被删除</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import request from '@/utils/request'

const route = useRoute()
const router = useRouter()
const articleId = route.params.id

// 文章数据
const article = ref({
  id: null,
  title: '',
  subtitle: '',
  publishTime: '',
  content: ''
})

// 加载状态
const loading = ref(false)

// 格式化日期时间
const formatDateTime = (dateTime) => {
  if (!dateTime) return ''
  const date = new Date(dateTime)
  return `${date.getFullYear()}年${date.getMonth() + 1}月${date.getDate()}日`
}

// 获取文章详情
const fetchArticleDetail = async () => {
  if (!articleId) {
    router.push('/news')
    return
  }

  loading.value = true
  try {
    const data = await request.get(`/news/${articleId}`)
    article.value = {
      id: data.id,
      title: data.mainTitle,
      subtitle: data.subTitle || '',
      publishTime: formatDateTime(data.publishTime),
      content: data.content
    }
  } catch (error) {
    console.error('获取文章详情失败:', error)
    // 如果文章不存在，跳转到新闻列表页
    router.push('/news')
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  fetchArticleDetail()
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
  width: auto;
  height: auto;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.content-text :deep(img) {
  max-width: 80%;
  width: auto;
  height: auto;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  display: block;
  margin: 30px auto;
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

/* 加载状态样式 */
.loading {
  text-align: center;
  padding: 60px 20px;
  font-size: 1.1rem;
  color: #666;
}

/* 文章不存在样式 */
.not-found {
  text-align: center;
  padding: 60px 20px;
  font-size: 1.1rem;
  color: #999;
}
</style>