import axios from 'axios'
import { ElMessage } from 'element-plus'
import { getToken, clearAuth } from './auth'
import router from '@/router'

// 创建 axios 实例
const service = axios.create({
  baseURL: '/api',
  timeout: 30000 // 请求超时时间，从5000ms增加到30000ms (30秒)
})

// request 拦截器
service.interceptors.request.use(
  (config) => {
    const token = getToken()
    if (token) {
      config.headers['Authorization'] = 'Bearer ' + token
    }
    return config
  },
  (error) => {
    // Do something with request error
    console.log(error) // for debug
    Promise.reject(error)
  }
)

// response 拦截器
service.interceptors.response.use(
  (response) => {
    const res = response.data
    if (res.code !== 20000 && res.code !== 200) {
      ElMessage({
        message: res.message,
        type: 'error',
        duration: 5 * 1000
      })
      return Promise.reject('error')
    } else {
      return response.data
    }
  },
  (error) => {
    console.log('err' + error) // for debug

    // 处理401未授权错误
    if (error.response && error.response.status === 401) {
      ElMessage({
        message: '登录已过期，请重新登录',
        type: 'warning',
        duration: 3 * 1000
      })

      // 清除认证信息
      clearAuth()

      // 跳转到登录页
      router.push('/login')
      return Promise.reject(error)
    }

    // 处理403禁止访问错误
    if (error.response && error.response.status === 403) {
      ElMessage({
        message: '没有权限访问该资源',
        type: 'error',
        duration: 5 * 1000
      })
      return Promise.reject(error)
    }

    // 处理其他错误
    ElMessage({
      message: error.response?.data?.message || error.message || '网络错误',
      type: 'error',
      duration: 5 * 1000
    })
    return Promise.reject(error)
  }
)

export default service
