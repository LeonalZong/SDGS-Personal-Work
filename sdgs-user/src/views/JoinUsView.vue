<template>
  <div class="join-us-page">
    <!-- 顶部 Banner -->
    <div class="banner section-container">
      <img :src="bannerImage" alt="banner" />
      <h2 class="banner-title">
        与世博全球青年一起<br />共创可持续发展未来
      </h2>
    </div>

    <!-- 项目岗位信息 -->
    <div class="section-container">
      <h2 class="section-title">{{ projectTitle }}</h2>
      <div class="carousel-wrapper" v-if="projects.length">
        <el-carousel ref="projectCarousel" :interval="5000" arrow="always" indicator-position="none"
          @change="handleCarouselChange('project', $event)">
          <el-carousel-item v-for="(item, index) in projects" :key="item.id">
            <div class="project-card job-card">
              <h3 class="project-title">{{ item.title }}</h3>
              <p>{{ item.description }}</p>
              <el-button class="project-btn" type="primary" @click="goToLink(item.linkUrl)">
                报名通道
              </el-button>

              <!-- 岗位信息小圆点 -->
              <div class="indicators project-indicators">
                <span v-for="(p, idx) in projects" :key="idx" :class="{ active: activeIndex === idx }"
                  @click="setActive(idx, 'projectCarousel')"></span>
              </div>
            </div>
          </el-carousel-item>
        </el-carousel>
      </div>
    </div>

    <!-- 入选名单 -->
    <div class="section-container">
      <h2 class="section-title">{{ memberTitle }}</h2>
      <div v-for="(cat, idx) in categories" :key="idx" class="member-block">
        <div class="category-title">{{ cat.categoryTitle }}</div>

        <!-- 食品奖项模块 -->
        <div v-if="cat.type === 'slider'" class="carousel-wrapper food-award-carousel">

          <el-carousel ref="foodCarousel" arrow="always" indicator-position="none" :autoplay="false" height="630px"
            @change="handleCarouselChange('food', $event)">
            <el-carousel-item v-for="(item, i) in cat.items" :key="item.id">
              <div class="project-card food-card">
                <h3 class="food-title">{{ item.title }}</h3>
                <img :src="item.imageUrl" alt="" class="food-img" />

                <!-- 食品奖项小圆点 -->
                <div class="indicators food-indicators">
                  <span v-for="(f, idx) in cat.items" :key="idx" :class="{ active: foodActiveIndex === idx }"
                    @click="setActive(idx, 'foodCarousel')"></span>
                </div>
              </div>
            </el-carousel-item>
          </el-carousel>
        </div>

        <!-- 普通图片 -->
        <img v-else :src="cat.items[0].imageUrl" alt="名单图片" class="member-img small-img" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const bannerImage = ref('')
const projectTitle = ref('项目岗位信息')
const memberTitle = ref('入选名单')
const foodAwardTitle = ref('食品奖项') // 新增食品奖项标题

const projects = ref([])
const categories = ref([])

const activeIndex = ref(0)
const foodActiveIndex = ref(0)
const projectCarousel = ref(null)
const foodCarousel = ref(null)

const setActive = (index, type) => {
  if (type === 'foodCarousel') {
    foodActiveIndex.value = index
    foodCarousel.value.setActiveItem(index)
  } else {
    activeIndex.value = index
    projectCarousel.value.setActiveItem(index)
  }
}

const handleCarouselChange = (type, index) => {
  if (type === 'food') {
    foodActiveIndex.value = index
  } else {
    activeIndex.value = index
  }
}

const goToLink = (link) => {
  if (link) window.open(link, '_blank')
}

onMounted(async () => {
  const res = await axios.get('http://localhost:8080/api/joinus/list')
  const data = res.data

  bannerImage.value = data.find(item => item.category === 'banner')?.imageUrl
  projectTitle.value = data.find(item => item.category === 'projectTitle')?.title || '项目岗位信息'
  memberTitle.value = data.find(item => item.category === 'memberTitle')?.title || '入选名单'
  foodAwardTitle.value = data.find(item => item.category === 'foodAwardTitle')?.title || '食品奖项' // 获取标题

  projects.value = data.filter(item => item.category === 'project')

  // 处理普通入选名单
  categories.value = data
    .filter(item => item.category === 'member')
    .map(item => ({
      categoryTitle: item.title,
      type: 'image',
      items: [item]
    }))

  // 食品奖项放入 categories
  const foodAwardItems = data.filter(item => item.category === 'food_award')
  if (foodAwardItems.length) {
    categories.value.push({
      categoryTitle: foodAwardTitle.value,
      type: 'slider',
      items: foodAwardItems
    })
  }
})
</script>

<style scoped>
.join-us-page {
  background: #fff;
  font-family: 'Microsoft YaHei', Arial, sans-serif;
  min-height: 100vh;
}

/* Banner */
.banner.section-container {
  max-width: 1400px;
  margin: 2rem auto;
  text-align: center;
  position: relative;
}

.banner img {
  width: 100%;
  border-radius: 20px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
}



.banner-title {
  position: absolute;
  top: 50%;
  left: 20%;
  transform: translateY(-50%);
  color: white;
  font-size: clamp(2rem, 4vw, 3.5rem);
  font-weight: 700;
  letter-spacing: 1px;
  text-align: left;
}

/* 通用 section */
.section-container {
  max-width: 1400px;
  margin: 0 auto 3.5rem auto;
  padding: 0 80px;
  box-sizing: border-box;
}

.section-title {
  font-size: 2.5rem;
  font-weight: bold;
  margin: 2rem 0 1.5rem;
  color: #1e88e5;
  text-align: left;
  letter-spacing: 1px;
}

.category-title {
  display: inline-block;
  background: #1e88e5;
  color: #fff;
  padding: 8px 20px;
  border-radius: 25px;
  font-size: 1.1rem;
  font-weight: bold;
  margin-bottom: 1.5rem;
  letter-spacing: 0.5px;
}

/* 卡片 */
.project-card {
  background: #f3f9ff;
  border-radius: 20px;
  padding: 30px;
  width: 90%;
  margin: 0 auto;
  text-align: center;
  position: relative;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.project-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.15);
}

.job-card {
  height: 300px;
  display: flex;
  flex-direction: column;
  justify-content: flex-start;
  padding-top: 40px;
}

.food-card {
  padding: 25px 25px 60px 25px;
  height: 580px;
  display: flex;
  flex-direction: column;
  justify-content: flex-start;
  overflow: hidden;
}

.food-img {
  width: 85%;
  height: 400px;
  max-height: 400px;
  object-fit: contain;
  object-position: center;
  display: block;
  margin: 5px auto 20px auto;
  border-radius: 15px;
}

.project-card img,
.member-img {
  width: 90%;
  height: auto;
  display: block;
  margin: 0 auto;
  object-fit: contain;
  border-radius: 15px;
}

.project-title {
  font-weight: bold;
  font-size: 1.5rem;
  margin-bottom: 15px;
  color: #1e88e5;
  letter-spacing: 0.5px;
}

.food-title {
  font-weight: bold;
  font-size: 1.2rem;
  margin-bottom: 20px;
  color: #1e88e5;
  letter-spacing: 0.5px;
}

:deep(.project-btn.el-button) {
  font-size: 14px !important;
  height: 38px !important;
  width: 3cm !important;
  border-radius: 4px !important;
  margin: 20px auto 0 !important;
  display: block !important;
}

/* 小圆点 */
.indicators span {
  display: inline-block;
  width: 10px;
  height: 10px;
  background: #ccc;
  border-radius: 50%;
  margin: 0 6px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.indicators span.active {
  background: #1e88e5;
  transform: scale(1.2);
}

.project-indicators {
  position: absolute;
  bottom: 20px;
  left: 50%;
  transform: translateX(-50%);
  z-index: 10;
}

.food-indicators {
  position: absolute;
  bottom: 20px;
  left: 50%;
  transform: translateX(-50%);
  z-index: 10;
}

.food-award-carousel .el-carousel__container {
  overflow: visible !important;
  height: 630px !important;
}

.food-award-carousel .el-carousel__item {
  overflow: visible !important;
  height: 630px !important;
}

.food-award-carousel {
  padding-bottom: 40px;
  height: 670px;
}

.member-block {
  text-align: center;
  margin: 30px 0;
}

.el-carousel__arrow {
  top: 50% !important;
  transform: translateY(-50%) !important;
}

:deep(.el-carousel__arrow--left) {
  left: 0px !important; 
}

:deep(.el-carousel__arrow--right) {
  right: 0px !important;
}


@media (max-width: 768px) {

  .section-container,
  .banner.section-container {
    padding: 0 40px;
  }

  .section-title {
    font-size: 2rem;
    text-align: center;
  }



  .project-card {
    padding: 20px;
    width: 95%;
  }

  .job-card {
    height: 320px;
  }

  .food-card {
    padding: 20px 20px 50px 20px;
    height: 480px;
  }

  .food-award-carousel {
    height: 520px;
  }

  .food-award-carousel .el-carousel__container {
    height: 500px !important;
  }

  .food-award-carousel .el-carousel__item {
    height: 500px !important;
  }

  .food-img {
    width: 85%;
    height: 320px;
    max-height: 320px;
  }
}

@media (max-width: 480px) {

  .section-container,
  .banner.section-container {
    padding: 0 25px;
  }

  .section-title {
    font-size: 1.5rem;
  }


  .project-card {
    padding: 15px;
    width: 100%;
  }

  .job-card {
    height: 280px;
  }

  .food-card {
    padding: 15px 15px 45px 15px;
    height: 420px;
  }

  .food-award-carousel {
    height: 460px;
  }

  .food-award-carousel .el-carousel__container {
    height: 440px !important;
  }

  .food-award-carousel .el-carousel__item {
    height: 440px !important;
  }

  .food-img {
    width: 90%;
    height: 280px;
    max-height: 280px;
  }
}



</style>
