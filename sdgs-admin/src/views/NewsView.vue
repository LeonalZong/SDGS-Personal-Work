<template>
  <div class="news-container">
    <div class="toolbar">
      <div class="left">
        <el-button type="primary" @click="openDialog">新增</el-button>
        <el-button :disabled="!multipleSelection.length" @click="handleBatchDelete">删除选中</el-button>
      </div>
      <div class="right">
        <el-input v-model="searchInput" placeholder="搜索标题" style="width:200px" />
        <el-button :icon="Search" @click="handleSearch" />
      </div>
    </div>

    <el-table
      :data="pagedList"
      style="width: 100%"
      @selection-change="handleSelectionChange"
      @sort-change="handleSort"
    >
      <el-table-column type="selection" width="55" />
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="mainTitle" label="主标题" sortable="custom" />
      <el-table-column prop="subTitle" label="副标题" sortable="custom" />
      <el-table-column
        prop="publishTime"
        label="发布时间"
        width="200"
        :formatter="formatTime"
        sortable="custom"
      />
      <el-table-column label="操作" width="160">
        <template #default="{ row }">
          <el-button size="small" type="primary" @click="editRow(row)">修改</el-button>
          <el-button size="small" type="danger" @click="deleteRow(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <div class="news-pagination">
      <div class="custom-pagination">
        <span class="pagination-info">第{{ currentPage }}页，共{{ totalPages }}页</span>
        <el-button type="text" :disabled="currentPage===1" @click="changePage(currentPage-1)">&lt;</el-button>
        <template v-for="page in pageList" :key="page">
          <el-button
            v-if="page!=='...'"
            type="text"
            :class="{ active: currentPage===page }"
            @click="changePage(page)"
          >{{ page }}</el-button>
          <span v-else class="ellipsis">...</span>
        </template>
        <el-button type="text" :disabled="currentPage===totalPages" @click="changePage(currentPage+1)">&gt;</el-button>
      </div>
    </div>

    <!-- 编辑/新增对话框 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="80%" max-height="90vh">
      <el-form :model="form" label-width="120px" class="news-form">
        <el-form-item label="主标题" required>
          <el-input v-model="form.mainTitle" placeholder="请输入主标题" />
        </el-form-item>
        <el-form-item label="副标题">
          <el-input v-model="form.subTitle" placeholder="请输入副标题" />
        </el-form-item>
        <el-form-item label="封面图片" required>
          <div class="upload-container">
            <el-upload
              ref="uploadRef"
              action="#"
              :auto-upload="false"
              :on-change="handleCoverImageChange"
              :show-file-list="false"
              accept="image/*"
            >
              <el-button type="primary" :icon="Upload">选择图片</el-button>
            </el-upload>
            <div v-if="form.coverImageUrl" class="image-preview">
              <img :src="form.coverImageUrl" alt="封面预览" />
              <el-button type="danger" size="small" @click="removeCoverImage">删除</el-button>
            </div>
          </div>
        </el-form-item>
        <el-form-item label="封面简介" required>
          <el-input
            v-model="form.coverSummary"
            type="textarea"
            :rows="3"
            placeholder="请输入封面简介"
            maxlength="255"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="发布时间" required>
          <el-date-picker
            v-model="form.publishTime"
            type="date"
            placeholder="选择发布日期"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="正文" required>
          <div class="quill-container">
            <QuillEditor
              v-model:content="form.content"
              content-type="html"
              :options="quillOptions"
              style="height: 400px;"
            />
          </div>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible=false">取消</el-button>
        <el-button type="primary" @click="saveForm" :loading="saving">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search, Upload } from '@element-plus/icons-vue'
import { QuillEditor } from '@vueup/vue-quill'
import '@vueup/vue-quill/dist/vue-quill.snow.css'
import { get, post, put, del } from '@/api'

const list = ref([])
const searchInput = ref('')
const searchValue = ref('')
const multipleSelection = ref([])
const saving = ref(false)

const dialogVisible = ref(false)
const dialogTitle = ref('')
const form = ref({
  id: null,
  mainTitle: '',
  subTitle: '',
  coverImageUrl: '',
  coverSummary: '',
  publishTime: '',
  content: ''
})

// Quill编辑器配置
const quillOptions = {
  theme: 'snow',
  modules: {
    toolbar: [
      ['bold', 'italic', 'underline', 'strike'],
      ['blockquote', 'code-block'],
      [{ 'header': 1 }, { 'header': 2 }],
      [{ 'list': 'ordered'}, { 'list': 'bullet' }],
      [{ 'script': 'sub'}, { 'script': 'super' }],
      [{ 'indent': '-1'}, { 'indent': '+1' }],
      [{ 'direction': 'rtl' }],
      [{ 'size': ['small', false, 'large', 'huge'] }],
      [{ 'header': [1, 2, 3, 4, 5, 6, false] }],
      [{ 'color': [] }, { 'background': [] }],
      [{ 'font': [] }],
      [{ 'align': [] }],
      ['clean'],
      ['link', 'image']
    ]
  }
}

const fetchList = async () => {
  try {
    const res = await get('/api/news/list')
    if (res.code === 200) {
      list.value = res.data || []
    } else {
      ElMessage.error(res.message || '获取数据失败')
    }
  } catch (error) {
    console.error('获取新闻列表失败:', error)
    ElMessage.error('获取数据失败')
  }
}

onMounted(fetchList)

const filteredList = computed(() => {
  if (!searchValue.value) return list.value
  return list.value.filter((item) => {
    const key = searchValue.value.toLowerCase()
    return (
      (item.mainTitle && item.mainTitle.toLowerCase().includes(key)) ||
      (item.subTitle && item.subTitle.toLowerCase().includes(key))
    )
  })
})

// 排序
const sortProp = ref('')
const sortOrder = ref('') // 'ascending' | 'descending'

const sortedList = computed(() => {
  if (!sortProp.value) return filteredList.value
  const data = [...filteredList.value]
  data.sort((a, b) => {
    let v1 = a[sortProp.value]
    let v2 = b[sortProp.value]
    if (sortProp.value === 'publishTime') {
      v1 = new Date(v1)
      v2 = new Date(v2)
    }
    if (v1 == null) return -1
    if (v2 == null) return 1
    if (v1 === v2) return 0
    const res = typeof v1 === 'string' ? v1.localeCompare(v2) : v1 - v2
    return sortOrder.value === 'ascending' ? res : -res
  })
  return data
})

const handleSearch = () => {
  searchValue.value = searchInput.value.trim()
  currentPage.value = 1
}

// 分页
const pageSize = 20
const currentPage = ref(1)
const totalPages = computed(() => Math.ceil(sortedList.value.length / pageSize))
const pagedList = computed(() => {
  const start = (currentPage.value - 1) * pageSize
  return sortedList.value.slice(start, start + pageSize)
})

const pageList = computed(() => {
  const listPages = []
  if (totalPages.value <= 5) {
    for (let i = 1; i <= totalPages.value; i++) listPages.push(i)
    return listPages
  }
  if (currentPage.value <= 3) {
    listPages.push(1, 2, 3, 4, '...', totalPages.value)
    return listPages
  }
  if (currentPage.value >= totalPages.value - 2) {
    listPages.push(1, '...', totalPages.value - 3, totalPages.value - 2, totalPages.value - 1, totalPages.value)
    return listPages
  }
  listPages.push(1, '...', currentPage.value - 1, currentPage.value, currentPage.value + 1, '...', totalPages.value)
  return listPages
})

const changePage = (page) => {
  if (typeof page === 'number' && page >= 1 && page <= totalPages.value) {
    currentPage.value = page
  }
}

const handleSort = ({ prop, order }) => {
  sortProp.value = order ? prop : ''
  sortOrder.value = order || ''
  currentPage.value = 1
}

const handleSelectionChange = (val) => {
  multipleSelection.value = val
}

const openDialog = () => {
  dialogTitle.value = '新增新闻'
  const today = new Date().toISOString().split('T')[0]
  form.value = {
    id: null,
    mainTitle: '',
    subTitle: '',
    coverImageUrl: '',
    coverSummary: '',
    publishTime: today,
    content: ''
  }
  dialogVisible.value = true
}

const editRow = (row) => {
  dialogTitle.value = '编辑新闻'
  form.value = {
    ...row,
    publishTime: row.publishTime ? row.publishTime.split('T')[0] : ''
  }
  dialogVisible.value = true
}

// 封面图片上传处理
const handleCoverImageChange = async (file) => {
  if (!file.raw) return
  
  try {
    const url = await uploadImageToOss(file.raw)
    form.value.coverImageUrl = url
    ElMessage.success('图片上传成功')
  } catch (error) {
    console.error('上传失败:', error)
    ElMessage.error('图片上传失败')
  }
}

const removeCoverImage = () => {
  form.value.coverImageUrl = ''
}

// 上传图片到OSS
const uploadImageToOss = async (file) => {
  const formData = new FormData()
  formData.append('file', file)
  
  try {
    const res = await post('/api/file/upload/image', formData, {
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    })
    if (res.code === 200) {
      return res.data.fileUrl || res.data.url || res.data
    } else {
      throw new Error(res.message || '上传失败')
    }
  } catch (error) {
    console.error('上传图片失败:', error)
    throw error
  }
}

const saveForm = async () => {
  if (!form.value.mainTitle.trim()) {
    ElMessage.warning('请输入主标题')
    return
  }
  if (!form.value.coverImageUrl) {
    ElMessage.warning('请上传封面图片')
    return
  }
  if (!form.value.coverSummary.trim()) {
    ElMessage.warning('请输入封面简介')
    return
  }
  if (!form.value.publishTime) {
    ElMessage.warning('请选择发布时间')
    return
  }
  if (!form.value.content.trim()) {
    ElMessage.warning('请输入正文内容')
    return
  }

  saving.value = true
  try {
    // 处理发布时间，添加默认时间部分
    const publishDateTime = form.value.publishTime + 'T09:00:00'
    const formData = {
      ...form.value,
      publishTime: publishDateTime
    }

    let res
    if (form.value.id) {
      res = await put(`/api/news/${form.value.id}`, formData)
    } else {
      delete formData.id
      res = await post('/api/news', formData)
    }
    
    if (res.code === 200) {
      ElMessage.success('保存成功')
      dialogVisible.value = false
      fetchList()
    } else {
      ElMessage.error(res.message || '保存失败')
    }
  } catch (error) {
    console.error('保存失败:', error)
    ElMessage.error('保存失败')
  } finally {
    saving.value = false
  }
}

const deleteRow = async (row) => {
  try {
    await ElMessageBox.confirm('确定删除该新闻吗?', '提示', { type: 'warning' })
    const res = await del(`/api/news/${row.id}`)
    if (res.code === 200) {
      ElMessage.success('删除成功')
      fetchList()
    } else {
      ElMessage.error(res.message || '删除失败')
    }
  } catch (e) {
    if (e !== 'cancel') {
      console.error('删除失败:', e)
    }
  }
}

const handleBatchDelete = async () => {
  if (!multipleSelection.value.length) return
  try {
    await ElMessageBox.confirm(`确定删除选中的 ${multipleSelection.value.length} 条记录?`, '提示', { type: 'warning' })
    for (const row of multipleSelection.value) {
      await del(`/api/news/${row.id}`)
    }
    ElMessage.success('批量删除成功')
    fetchList()
  } catch (e) {
    if (e !== 'cancel') {
      console.error('批量删除失败:', e)
    }
  }
}

// 格式化时间：2025-07-29T20:08:07 -> 2025-07-29, 20:08:07
const formatTime = (_, __, value) => {
  if (!value) return ''
  return String(value).replace('T', ', ')
}
</script>

<style scoped>
.news-container {
  padding: 20px;
  background: #fff;
  border-radius: 8px;
}

.toolbar {
  display: flex;
  justify-content: space-between;
  margin-bottom: 15px;
}

.left > * {
  margin-right: 10px;
}

.news-pagination {
  display: flex;
  justify-content: center;
  margin-top: 20px;
}

.custom-pagination {
  display: flex;
  align-items: center;
  gap: 6px;
}

.pagination-info {
  margin-right: 12px;
}

.active {
  font-weight: bold;
  color: #409eff;
}

.ellipsis {
  color: #999;
}

/* 放大表格与控件字号 */
.news-container :deep(.el-table .cell) {
  font-size: 16px;
}

.toolbar :deep(.el-button),
.toolbar :deep(.el-input__inner) {
  font-size: 16px;
}

/* 新闻表单样式 */
.news-form {
  max-height: 70vh;
  overflow-y: auto;
}

.upload-container {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.image-preview {
  display: flex;
  align-items: center;
  gap: 10px;
}

.image-preview img {
  width: 100px;
  height: 60px;
  object-fit: cover;
  border-radius: 4px;
  border: 1px solid #dcdfe6;
}

.quill-container {
  border: 1px solid #dcdfe6;
  border-radius: 4px;
}

.quill-container :deep(.ql-editor) {
  min-height: 300px;
}

.quill-container :deep(.ql-toolbar) {
  border-bottom: 1px solid #dcdfe6;
}
</style>