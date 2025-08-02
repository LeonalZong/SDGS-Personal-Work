<template>
  <div class="news-view">
    <!-- 页面头部 -->
    <div class="page-header">
      <div class="container">
        <h1>动态资讯</h1>
        <p>了解最新的可持续发展新闻动态</p>
      </div>
    </div>

    <!-- 新闻内容区域 -->
    <div class="news-content">
      <div class="container">
        <!-- 加载状态 -->
        <el-skeleton v-if="loading" :rows="8" animated />

        <!-- 新闻卡片网格 -->
        <div v-else class="news-grid">
          <div v-for="article in newsData.articles" :key="article.id" class="news-card" @click="goToDetail(article.id)">
            <!-- 封面图片 -->
            <div class="card-image">
              <img :src="article.coverImageUrl" :alt="article.mainTitle" @error="handleImageError" />
            </div>

            <!-- 卡片内容 -->
            <div class="card-content">
              <h3 class="main-title">{{ article.mainTitle }}</h3>
              <p v-if="article.subTitle" class="sub-title">{{ article.subTitle }}</p>
              <p class="summary">{{ article.coverSummary }}</p>

              <!-- 底部时间区域 -->
              <div class="card-footer">
                <div class="publish-time">
                  {{ formatDate(article.publishTime) }}
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 空状态 -->
        <el-empty v-if="!loading && newsData.articles.length === 0" description="暂无新闻数据" />

        <!-- 分页器 -->
        <div v-if="!loading && newsData.total > 0" class="pagination-wrapper">
          <el-pagination v-model:current-page="currentPage" :page-size="pageSize" :total="newsData.total"
            layout="total, prev, pager, next, jumper" :hide-on-single-page="false" background
            @current-change="handlePageChange" />
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'

const router = useRouter()

// 响应式数据
const loading = ref(false)
const currentPage = ref(1)
const pageSize = ref(4)
const newsData = ref({
  articles: [],
  total: 0,
  totalPages: 0,
  currentPage: 1,
  size: 4
})

// 获取新闻数据
const fetchNewsData = async (page = 1) => {
  try {
    loading.value = true
    const data = await request.get('/news/page', {
      params: {
        page,
        size: pageSize.value
      }
    })

    newsData.value = data
    currentPage.value = page
  } catch (error) {
    console.error('获取新闻数据失败:', error)
    ElMessage.error('获取新闻数据失败，请稍后重试')
  } finally {
    loading.value = false
  }
}

// 处理页码变化
const handlePageChange = (page) => {
  fetchNewsData(page)
}

// 跳转到详情页
const goToDetail = (id) => {
  router.push(`/news/${id}`)
}

// 格式化日期
const formatDate = (dateString) => {
  if (!dateString) return ''
  const date = new Date(dateString)
  return date.toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit'
  })
}

// 处理图片加载错误
const handleImageError = (event) => {
  // 使用一个简单的 base64 编码的占位符图片，避免网络请求
  event.target.src = 'data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iNDAwIiBoZWlnaHQ9IjI1MCIgdmlld0JveD0iMCAwIDQwMCAyNTAiIGZpbGw9Im5vbmUiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyI+CjxyZWN0IHdpZHRoPSI0MDAiIGhlaWdodD0iMjUwIiBmaWxsPSIjRjVGN0ZBIi8+CjxjaXJjbGUgY3g9IjIwMCIgY3k9IjEwMCIgcj0iMzAiIGZpbGw9IiNEQ0RGRTQiLz4KPHJlY3QgeD0iMTUwIiB5PSIxNDAiIHdpZHRoPSIxMDAiIGhlaWdodD0iOCIgZmlsbD0iI0RDREZFNCIvPgo8cmVjdCB4PSIxNzAiIHk9IjE2MCIgd2lkdGg9IjYwIiBoZWlnaHQ9IjgiIGZpbGw9IiNEQ0RGRTQiLz4KPHRleHQgeD0iMjAwIiB5PSIxOTAiIGZvbnQtZmFtaWx5PSJBcmlhbCwgc2Fucy1zZXJpZiIgZm9udC1zaXplPSIxNCIgZmlsbD0iIzk0QTNCOCIgdGV4dC1hbmNob3I9Im1pZGRsZSI+5Zu+54mH5Yqg6L295aSx6LSlPC90ZXh0Pgo8L3N2Zz4K'

  // 避免重复触发错误事件
  event.target.onerror = null
}

// 组件挂载时获取数据
onMounted(() => {
  fetchNewsData()
})
</script>

<style scoped>
.news-view {
  min-height: 100vh;
  background-color: #f5f7fa;
}

.page-header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 80px 0 60px;
  text-align: center;
}

.container {
  max-width: 1400px;
  margin: 0 auto;
  padding: 0 80px;
}

.page-header h1 {
  font-size: 2.5rem;
  margin-bottom: 1rem;
  font-weight: 600;
}

.page-header p {
  font-size: 1.1rem;
  opacity: 0.9;
}

.news-content {
  padding: 60px 0;
  max-width: 1400px;
  margin: 0 auto;
  padding-left: 80px;
  padding-right: 80px;
}

.news-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 35px;
  margin-bottom: 50px;
}

.news-card {
  background: white;
  border-radius: 16px;
  overflow: hidden;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
  transition: all 0.4s ease;
  height: 100%;
  display: flex;
  flex-direction: column;
  border: 1px solid rgba(0, 0, 0, 0.05);
  cursor: pointer;
}

.news-card:hover {
  transform: translateY(-10px);
  box-shadow: 0 12px 35px rgba(0, 0, 0, 0.15);
  border-color: rgba(102, 126, 234, 0.1);
}

.card-image {
  height: 220px;
  overflow: hidden;
  position: relative;
}

.card-image::after {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: linear-gradient(180deg, transparent 0%, rgba(0, 0, 0, 0.05) 100%);
  pointer-events: none;
}

.card-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s ease;
}

.news-card:hover .card-image img {
  transform: scale(1.05);
}

.card-content {
  padding: 25px;
  flex: 1;
  display: flex;
  flex-direction: column;
}

.main-title {
  font-size: 1.3rem;
  font-weight: 700;
  color: #2c3e50;
  margin-bottom: 10px;
  line-height: 1.4;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  line-clamp: 2;
  overflow: hidden;
}

.sub-title {
  font-size: 1rem;
  color: #667eea;
  margin-bottom: 12px;
  line-height: 1.4;
  font-weight: 500;
  display: -webkit-box;
  -webkit-line-clamp: 1;
  -webkit-box-orient: vertical;
  line-clamp: 1;
  overflow: hidden;
}

.summary {
  color: #6c757d;
  line-height: 1.7;
  margin-bottom: 20px;
  flex: 1;
  font-size: 0.95rem;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  line-clamp: 3;
  overflow: hidden;
}

.card-footer {
  display: flex;
  justify-content: flex-start;
  align-items: center;
  margin-top: auto;
  padding-top: 10px;
}

.publish-time {
  font-size: 0.9rem;
  color: #adb5bd;
  font-weight: 500;
}

.pagination-wrapper {
  display: flex;
  justify-content: center;
  margin-top: 40px;
  padding: 20px 0;
}

.pagination-wrapper .el-pagination {
  padding: 10px 0;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .news-grid {
    grid-template-columns: repeat(2, 1fr);
    gap: 25px;
  }
}

@media (max-width: 768px) {
  .page-header {
    padding: 60px 0 40px;
  }

  .page-header h1 {
    font-size: 2rem;
  }

  .news-content {
    padding: 40px;
  }

  .news-grid {
    grid-template-columns: 1fr;
    gap: 20px;
  }

  .container {
    padding: 0 40px;
  }

  .card-image {
    height: 200px;
  }
}

@media (max-width: 480px) {
  .page-header h1 {
    font-size: 1.8rem;
  }

  .card-content {
    padding: 20px;
  }

  .main-title {
    font-size: 1.1rem;
  }

  .card-image {
    height: 180px;
  }

  .container {
    padding: 0 25px;
  }

  .news-content {
    padding: 30px 25px;
  }
}
</style>