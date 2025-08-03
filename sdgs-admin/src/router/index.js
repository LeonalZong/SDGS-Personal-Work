import { createRouter, createWebHistory } from 'vue-router'
import { isAuthenticated } from '@/utils/auth'
import Layout from '@/layout/Layout.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/login',
      name: 'login',
      component: () => import('../views/LoginView.vue'),
      meta: { requiresAuth: false }
    },
    {
      path: '/',
      component: Layout,
      redirect: '/home',
      meta: { requiresAuth: true }, // 需要登录
      children: [
        {
          path: 'home',
          name: 'home',
          component: () => import('../views/HomeView.vue'),
        },
        {
          path: 'expo',
          name: 'expo',
          component: () => import('../views/ExpoView.vue'),
        },
        {
          path: 'expo/background',
          name: 'expo-background',
          component: () => import('../views/expo/BackgroundView.vue'),
        },
        {
          path: 'expo/summit',
          name: 'expo-summit',
          component: () => import('../views/expo/SummitView.vue'),
        },
        {
          path: 'roundtable/info',
          name: 'roundtable-info',
          component: () => import('../views/roundtable/InfoView.vue'),
        },
        {
          path: 'roundtable/manage',
          name: 'roundtable-manage',
          component: () => import('../views/roundtable/ManageView.vue'),
        },
        {
          path: 'news',
          name: 'news',
          component: () => import('../views/NewsView.vue'),
        },
        {
          path: 'about',
          name: 'about',
          component: () => import('../views/AboutView.vue'),
        },
        {
          path: 'about/more',
          name: 'about-more',
          component: () => import('../views/about/MoreView.vue'),
        },
        {
          path: 'join',
          name: 'join',
          component: () => import('../views/JoinView.vue'),
        },
        {
          path: 'image-management',
          name: 'image-management',
          component: () => import('../views/ImageManagementView.vue'),
        },
        {
          path: 'account',
          name: 'account',
          component: () => import('../views/AccountView.vue'),
        },
      ],
    },
  ],
})

// 添加路由守卫
router.beforeEach((to, from, next) => {
  if (to.meta.requiresAuth && !isAuthenticated()) {
    // 需要登录但未登录，重定向到登录页
    next('/login')
  } else if (to.path === '/login' && isAuthenticated()) {
    // 已登录用户访问登录页，重定向到首页
    next('/')
  } else {
    next()
  }
})

export default router
