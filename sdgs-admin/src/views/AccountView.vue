<template>
  <div class="account-management">
    <!-- 超级账号验证对话框 -->
    <el-dialog v-model="authDialogVisible" title="超级管理员验证" width="400px" :close-on-click-modal="false">
      <el-form ref="authFormRef" :model="authForm" :rules="authRules" label-width="120px">
        <el-form-item label="超级账号" prop="superAccount">
          <el-input v-model="authForm.superAccount" placeholder="请输入超级管理员账号" />
        </el-form-item>
        <el-form-item label="超级密码" prop="superPassword">
          <el-input v-model="authForm.superPassword" type="password" placeholder="请输入超级管理员密码" show-password />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="handleAuthCancel">取消</el-button>
          <el-button type="primary" @click="handleAuthSubmit" :loading="authLoading">
            验证
          </el-button>
        </span>
      </template>
    </el-dialog>

    <el-card class="management-card">
      <template #header>
        <div class="card-header">
          <span>账号管理</span>
          <el-button type="primary" @click="refreshUserList">
            <el-icon><Refresh /></el-icon>
            刷新列表
          </el-button>
        </div>
      </template>

      <!-- 用户列表 -->
      <div class="user-list-section">
        <h3>用户账号列表</h3>
        <el-table :data="userList" style="width: 100%" v-loading="loading">
          <el-table-column prop="account" label="普通账号" width="200" />
          <el-table-column prop="superAccount" label="超级账号" width="200" />
          <el-table-column prop="createdAt" label="创建时间" width="180">
            <template #default="scope">
              {{ formatDate(scope.row.createdAt) }}
            </template>
          </el-table-column>
          <el-table-column prop="updatedAt" label="更新时间" width="180">
            <template #default="scope">
              {{ formatDate(scope.row.updatedAt) }}
            </template>
          </el-table-column>
          <el-table-column label="操作" width="200">
            <template #default="scope">
              <el-button type="primary" size="small" @click="openEditDialog(scope.row)">
                修改密码
              </el-button>
              <el-button type="warning" size="small" @click="openResetDialog(scope.row)">
                重置密码
              </el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </el-card>

    <!-- 修改密码对话框 -->
    <el-dialog v-model="editDialogVisible" title="修改普通账号密码" width="500px">
      <el-form ref="editFormRef" :model="editForm" :rules="editRules" label-width="140px">
        <el-form-item label="超级管理员账号" prop="superAccount">
          <el-input v-model="editForm.superAccount" placeholder="请输入超级管理员账号" />
        </el-form-item>
        <el-form-item label="超级管理员密码" prop="superPassword">
          <el-input v-model="editForm.superPassword" type="password" placeholder="请输入超级管理员密码" show-password />
        </el-form-item>
        <el-form-item label="普通账号" prop="account">
          <el-input v-model="editForm.account" placeholder="要修改的普通账号" disabled />
        </el-form-item>
        <el-form-item label="新密码" prop="newPassword">
          <el-input v-model="editForm.newPassword" type="password" placeholder="请输入新密码" show-password />
        </el-form-item>
        <el-form-item label="确认新密码" prop="confirmPassword">
          <el-input v-model="editForm.confirmPassword" type="password" placeholder="请再次输入新密码" show-password />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="editDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleEditPassword" :loading="editLoading">
            确认修改
          </el-button>
        </span>
      </template>
    </el-dialog>

    <!-- 重置密码对话框 -->
    <el-dialog v-model="resetDialogVisible" title="重置普通账号密码" width="500px">
      <el-form ref="resetFormRef" :model="resetForm" :rules="resetRules" label-width="140px">
        <el-form-item label="超级管理员账号" prop="superAccount">
          <el-input v-model="resetForm.superAccount" placeholder="请输入超级管理员账号" />
        </el-form-item>
        <el-form-item label="超级管理员密码" prop="superPassword">
          <el-input v-model="resetForm.superPassword" type="password" placeholder="请输入超级管理员密码" show-password />
        </el-form-item>
        <el-form-item label="普通账号" prop="account">
          <el-input v-model="resetForm.account" placeholder="要重置的普通账号" disabled />
        </el-form-item>
        <el-alert
          title="重置说明"
          type="warning"
          description="重置后密码将恢复为默认密码：Teamer1029"
          show-icon
          :closable="false"
        />
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="resetDialogVisible = false">取消</el-button>
          <el-button type="warning" @click="handleResetPassword" :loading="resetLoading">
            确认重置
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Refresh } from '@element-plus/icons-vue'
import { getAllUsers, updateNormalPassword, resetPassword, validateSuperAccount } from '@/api'
import { setToken, setUserInfo } from '@/utils/auth'

// 响应式数据
const loading = ref(false)
const editLoading = ref(false)
const resetLoading = ref(false)
const authLoading = ref(false)
const userList = ref([])
const editDialogVisible = ref(false)
const resetDialogVisible = ref(false)
const authDialogVisible = ref(true) // 默认显示验证对话框

// 表单引用
const editFormRef = ref()
const resetFormRef = ref()
const authFormRef = ref()

// 超级账号验证表单
const authForm = reactive({
  superAccount: '',
  superPassword: ''
})

// 修改密码表单
const editForm = reactive({
  superAccount: '',
  superPassword: '',
  account: '',
  newPassword: '',
  confirmPassword: ''
})

// 重置密码表单
const resetForm = reactive({
  superAccount: '',
  superPassword: '',
  account: ''
})

// 超级账号验证规则
const authRules = {
  superAccount: [
    { required: true, message: '请输入超级管理员账号', trigger: 'blur' },
    { min: 3, max: 20, message: '账号长度应为3-20个字符', trigger: 'blur' }
  ],
  superPassword: [
    { required: true, message: '请输入超级管理员密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度应为6-20个字符', trigger: 'blur' }
  ]
}

// 修改密码表单验证规则
const editRules = {
  superAccount: [
    { required: true, message: '请输入超级管理员账号', trigger: 'blur' },
    { min: 3, max: 20, message: '账号长度应为3-20个字符', trigger: 'blur' }
  ],
  superPassword: [
    { required: true, message: '请输入超级管理员密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度应为6-20个字符', trigger: 'blur' }
  ],
  newPassword: [
    { required: true, message: '请输入新密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度应为6-20个字符', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请再次输入新密码', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        if (value !== editForm.newPassword) {
          callback(new Error('两次输入的密码不一致'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ]
}

// 重置密码表单验证规则
const resetRules = {
  superAccount: [
    { required: true, message: '请输入超级管理员账号', trigger: 'blur' },
    { min: 3, max: 20, message: '账号长度应为3-20个字符', trigger: 'blur' }
  ],
  superPassword: [
    { required: true, message: '请输入超级管理员密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度应为6-20个字符', trigger: 'blur' }
  ]
}

// 超级账号验证
const handleAuthSubmit = async () => {
  if (!authFormRef.value) return

  try {
    const valid = await authFormRef.value.validate()
    if (!valid) return

    authLoading.value = true

    const response = await validateSuperAccount({
      superAccount: authForm.superAccount,
      superPassword: authForm.superPassword
    })

    if (response.code === 200) {
      // 验证成功，保存Token
      setToken(response.data.token)
      setUserInfo({
        account: response.data.account,
        role: response.data.role
      })

      ElMessage.success('验证成功！')
      authDialogVisible.value = false

      // 获取用户列表
      fetchUserList()
    } else {
      ElMessage.error(response.message || '验证失败')
    }
  } catch (error) {
    console.error('验证失败:', error)
    ElMessage.error('验证失败：' + (error.message || '网络错误'))
  } finally {
    authLoading.value = false
  }
}

// 取消验证
const handleAuthCancel = () => {
  // 跳转到首页
  window.history.back()
}

// 获取用户列表
const fetchUserList = async () => {
  try {
    loading.value = true
    const response = await getAllUsers()
    if (response.code === 200) {
      userList.value = response.data || []
    } else {
      ElMessage.error(response.message || '获取用户列表失败')
    }
  } catch (error) {
    console.error('获取用户列表失败:', error)
    ElMessage.error('获取用户列表失败')
  } finally {
    loading.value = false
  }
}

// 刷新用户列表
const refreshUserList = () => {
  fetchUserList()
}

// 打开修改密码对话框
const openEditDialog = (user) => {
  editForm.account = user.account
  editForm.superAccount = ''
  editForm.superPassword = ''
  editForm.newPassword = ''
  editForm.confirmPassword = ''
  editDialogVisible.value = true
}

// 打开重置密码对话框
const openResetDialog = (user) => {
  resetForm.account = user.account
  resetForm.superAccount = ''
  resetForm.superPassword = ''
  resetDialogVisible.value = true
}

// 处理修改密码
const handleEditPassword = async () => {
  if (!editFormRef.value) return

  try {
    const valid = await editFormRef.value.validate()
    if (!valid) return

    editLoading.value = true

    const response = await updateNormalPassword({
      account: editForm.account,
      superAccount: editForm.superAccount,
      superPassword: editForm.superPassword,
      newPassword: editForm.newPassword
    })

    if (response.code === 200) {
      ElMessage.success('密码修改成功！')
      editDialogVisible.value = false
      // 刷新用户列表
      fetchUserList()
    } else {
      ElMessage.error(response.message || '密码修改失败')
    }
  } catch (error) {
    console.error('修改密码失败:', error)
    ElMessage.error('修改密码失败：' + (error.message || '网络错误'))
  } finally {
    editLoading.value = false
  }
}

// 处理重置密码
const handleResetPassword = async () => {
  if (!resetFormRef.value) return

  try {
    const valid = await resetFormRef.value.validate()
    if (!valid) return

    // 确认重置
    await ElMessageBox.confirm(
      '确定要重置该账号的密码吗？重置后密码将恢复为默认密码：Teamer1029',
      '确认重置',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      }
    )

    resetLoading.value = true

    const response = await resetPassword({
      account: resetForm.account,
      superAccount: resetForm.superAccount,
      superPassword: resetForm.superPassword
    })

    if (response.code === 200) {
      ElMessage.success('密码重置成功！')
      resetDialogVisible.value = false
      // 刷新用户列表
      fetchUserList()
    } else {
      ElMessage.error(response.message || '密码重置失败')
    }
  } catch (error) {
    if (error !== 'cancel') {
      console.error('重置密码失败:', error)
      ElMessage.error('重置密码失败：' + (error.message || '网络错误'))
    }
  } finally {
    resetLoading.value = false
  }
}

// 格式化日期
const formatDate = (dateString) => {
  if (!dateString) return '-'
  const date = new Date(dateString)
  return date.toLocaleString('zh-CN')
}

// 组件挂载时不自动获取用户列表，需要先验证
onMounted(() => {
  // 不自动获取，需要先验证超级账号
})
</script>

<style scoped>
.account-management {
  padding: 20px;
}

.management-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.user-list-section {
  margin-top: 20px;
}

.user-list-section h3 {
  margin-bottom: 20px;
  color: #333;
  font-size: 18px;
  font-weight: 600;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}

/* 表格样式优化 */
:deep(.el-table) {
  border-radius: 8px;
  overflow: hidden;
}

:deep(.el-table th) {
  background-color: #f5f7fa;
  color: #606266;
  font-weight: 600;
}

:deep(.el-table td) {
  padding: 12px 0;
}

/* 按钮样式 */
:deep(.el-button--small) {
  padding: 8px 16px;
  font-size: 12px;
}

/* 对话框样式 */
:deep(.el-dialog) {
  border-radius: 8px;
}

:deep(.el-dialog__header) {
  border-bottom: 1px solid #e4e7ed;
  padding: 20px 20px 15px;
}

:deep(.el-dialog__body) {
  padding: 20px;
}

:deep(.el-dialog__footer) {
  border-top: 1px solid #e4e7ed;
  padding: 15px 20px 20px;
}

/* 表单样式 */
:deep(.el-form-item__label) {
  font-weight: 500;
  color: #606266;
}

/* 警告提示样式 */
:deep(.el-alert) {
  margin-top: 10px;
}
</style>
