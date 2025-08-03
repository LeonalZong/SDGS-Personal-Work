<template>
  <el-container class="layout-container">
    <el-aside width="220px" class="sidebar">
      <div class="logo-area">
        <img src="/expo_logo.png" alt="Logo" class="logo-img" />
      </div>
      <el-menu active-text-color="#ffd04b" background-color="#2c3e50" class="el-menu-vertical-demo"
        default-active="/home" text-color="#fff" router>
        <el-menu-item index="/home">
          <el-icon>
            <House />
          </el-icon>
          <span>首页</span>
        </el-menu-item>
        <el-sub-menu index="/expo">
          <template #title>
            <el-icon>
              <Camera />
            </el-icon>
            <span>世博会</span>
          </template>
          <el-menu-item index="/expo">世博会主页</el-menu-item>
          <el-menu-item index="/expo/background">背景</el-menu-item>
          <el-menu-item index="/expo/summit">峰会</el-menu-item>
        </el-sub-menu>
        <el-sub-menu index="/roundtable">
          <template #title>
            <el-icon>
              <Management />
            </el-icon>
            <span>圆桌会议</span>
          </template>
          <el-menu-item index="/roundtable/info">圆桌会议主页</el-menu-item>
          <el-menu-item index="/roundtable/manage">论坛管理</el-menu-item>
        </el-sub-menu>
        <el-menu-item index="/news">
          <el-icon>
            <Notification />
          </el-icon>
          <span>动态</span>
        </el-menu-item>
        <el-sub-menu index="/about">
          <template #title>
            <el-icon>
              <InfoFilled />
            </el-icon>
            <span>关于我们</span>
          </template>
          <el-menu-item index="/about">关于我们主页</el-menu-item>
          <el-menu-item index="/about/more">更多</el-menu-item>
        </el-sub-menu>
        <el-menu-item index="/join">
          <el-icon>
            <User />
          </el-icon>
          <span>加入我们</span>
        </el-menu-item>
        <el-menu-item index="/image-management">
          <el-icon>
            <Picture />
          </el-icon>
          <span>图片管理</span>
        </el-menu-item>
        <el-menu-item index="/account">
          <el-icon>
            <Setting />
          </el-icon>
          <span>账号管理</span>
        </el-menu-item>
      </el-menu>
    </el-aside>

    <el-container>
      <el-header class="header">
        <div class="header-content">
          <div class="header-left">
            <h2 class="page-title">世博全球青年联盟管理系统</h2>
          </div>
          <div class="header-right">
            <el-dropdown @command="handleCommand" trigger="click">
              <div class="user-info">
                <el-avatar :size="32" icon="UserFilled" />
                <span class="username">{{ userInfo.account || '管理员' }}</span>
                <span class="role-tag" v-if="userInfo.role">{{ getRoleText(userInfo.role) }}</span>
                <el-icon class="el-icon--right">
                  <ArrowDown />
                </el-icon>
              </div>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item command="profile">
                    <el-icon>
                      <User />
                    </el-icon>
                    个人信息
                  </el-dropdown-item>
                  <el-dropdown-item command="logout">
                    <el-icon>
                      <SwitchButton />
                    </el-icon>
                    退出登录
                  </el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </div>
        </div>
      </el-header>
      <el-main class="main-content">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useRouter } from 'vue-router'
import { clearAuth, getUserInfo } from '@/utils/auth'
import {
  House,
  Camera,
  Management,
  Notification,
  InfoFilled,
  User,
  Setting,
  Picture,
  ArrowDown,
  SwitchButton
} from '@element-plus/icons-vue'

const router = useRouter()
const userInfo = ref({})

// 获取用户信息
onMounted(() => {
  userInfo.value = getUserInfo() || {}
})

// 获取角色文本
const getRoleText = (role) => {
  switch (role) {
    case 'ROLE_ADMIN':
      return '超级管理员'
    case 'ROLE_USER':
      return '普通用户'
    default:
      return '用户'
  }
}

// 处理下拉菜单命令
const handleCommand = async (command) => {
  if (command === 'logout') {
    try {
      await ElMessageBox.confirm(
        '确定要退出登录吗？',
        '提示',
        {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning',
        }
      )

      // 清除认证信息
      clearAuth()

      // 显示成功消息
      ElMessage.success('已成功退出登录')

      // 跳转到登录页
      router.push('/login')
    } catch {
      // 用户取消操作
    }
  } else if (command === 'profile') {
    ElMessage.info('个人信息功能开发中...')
  }
}
</script>

<style scoped>
.layout-container {
  height: 100vh;
}

.sidebar {
  background-color: #2c3e50;
  color: #fff;
}

.logo-area {
  background-color: #1f2a38;
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 0 10px;
}

.logo-img {
  max-height: 50px;
  max-width: 100%;
}

.el-menu {
  border-right: none;
}

.header {
  background-color: #fff;
  border-bottom: 1px solid #e7e7e7;
  padding: 0 20px;
}

.header-content {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 100%;
}

.header-left {
  display: flex;
  align-items: center;
}

.page-title {
  margin: 0;
  font-size: 18px;
  font-weight: 600;
  color: #333;
}

.header-right {
  display: flex;
  align-items: center;
}

.user-info {
  display: flex;
  align-items: center;
  cursor: pointer;
  padding: 8px 12px;
  border-radius: 6px;
  transition: background-color 0.3s;
}

.user-info:hover {
  background-color: #f5f7fa;
}

.username {
  margin: 0 8px;
  font-size: 14px;
  color: #333;
}

.role-tag {
  background-color: #409eff;
  color: white;
  padding: 2px 6px;
  border-radius: 4px;
  font-size: 12px;
  margin-right: 8px;
}

.main-content {
  background-color: #f0f2f5;
  padding: 20px;
}

.sidebar :deep(.el-menu-item),
.sidebar :deep(.el-sub-menu__title) {
  font-size: 18px;
}

/* 下拉菜单样式 */
:deep(.el-dropdown-menu__item) {
  display: flex;
  align-items: center;
  gap: 8px;
}

:deep(.el-dropdown-menu__item .el-icon) {
  margin-right: 4px;
}
</style>
