import request from '@/utils/request'

export function get(url, params) {
  return request({
    url,
    method: 'get',
    params,
  })
}

export function post(url, data, config = {}) {
  return request({
    url,
    method: 'post',
    data,
    ...config,
  })
}

export function put(url, data) {
  return request({
    url,
    method: 'put',
    data,
  })
}

export function del(url) {
  return request({
    url,
    method: 'delete',
  })
}

// === 用户登录相关API ===

// 普通账号登录
export function loginAPI(data) {
  return post('/api/user/login', data)
}

// 超级账号验证
export function validateSuperAccount(data) {
  return post('/api/user/super/validate', data)
}

// 更新普通账号密码
export function updateNormalPassword(data) {
  return put('/api/user/password/normal', data)
}

// 获取所有用户列表
export function getAllUsers() {
  return get('/api/user/list')
}

// === 测试接口 ===
export function testUserAPI() {
  return get('/api/user/test')
}

// 获取最新的世博会页面信息
export function getExpoInfo() {
  return get('/api/expo/info')
}

// 更新世博会信息
export function updateExpoInfo(id, data) {
  return put(`/api/expo/manage/${id}`, data)
}

// 获取最新的首页信息
export function getHomeInfo() {
  return get('/api/home/info')
}

// 更新首页信息
export function updateHomeInfo(id, data) {
  return put(`/api/home/manage/${id}`, data)
}

// 上传图片
export function uploadImage(file) {
  const formData = new FormData()
  formData.append('file', file)
  return post('/api/file/upload/image', formData)
}

// 获取图片列表
export function listImages(params) {
  return get('/api/file/list', params)
}

// 删除图片
export function deleteImage(fileUrl) {
  return del(`/api/file/delete?fileUrl=${encodeURIComponent(fileUrl)}`)
}

// 获取世博会背景页面数据
export function getExpoBackgroundData() {
  return get('/api/expo/background/data')
}

// 保存世博会背景页面数据
export function saveExpoBackgroundData(data) {
  return post('/api/expo/background/data', data)
}

// 更新世博会背景页面数据
export function updateExpoBackgroundData(data) {
  return put('/api/expo/background/data', data)
}

// 获取峰会完整数据
export function getSummitCompleteData() {
  return get('/api/summit/complete')
}

// 获取峰会议程数据
export function getSummitScheduleData() {
  return get('/api/summit/schedule')
}

// 获取峰会嘉宾数据
export function getSummitGuestData() {
  return get('/api/summit/guests')
}

// 添加峰会数据项
export function addSummitData(data) {
  return post('/api/summit/add', data)
}

// 更新峰会数据项
export function updateSummitData(id, data) {
  return put(`/api/summit/update/${id}`, data)
}

// 删除峰会数据项
export function deleteSummitData(id) {
  return del(`/api/summit/delete/${id}`)
}

// === 关于我们-更多页面的API ===

// 获取所有区块（管理端）
export function getAboutMoreSections() {
  return get('/api/about-more/admin/sections')
}

// 创建新区块
export function createAboutMoreSection(data) {
  return post('/api/about-more/admin/sections', data)
}

// 更新区块
export function updateAboutMoreSection(id, data) {
  return put(`/api/about-more/admin/sections/${id}`, data)
}

// 删除区块
export function deleteAboutMoreSection(id) {
  return del(`/api/about-more/admin/sections/${id}`)
}

// 获取页面配置
export function getAboutMoreConfig() {
  // 注意，这里的路径没有 /api 前缀，代理会自动添加
  return get('/api/about-more/public/config')
}

// 更新页面配置
export function updateAboutMoreConfig(data) {
  return put('/about-more/admin/config', data)
}

// 重置密码为默认值
export function resetPassword(data) {
  return post('/user/password/reset', data)
}
