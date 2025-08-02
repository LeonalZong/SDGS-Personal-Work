// 测试请求限制的示例文件
// 这个文件仅用于测试，正常情况下不会包含在项目中

import request from './utils/request.js'

// 测试GET请求（应该正常工作）
async function testGetRequest() {
  try {
    console.log('测试GET请求...')
    const data = await request.get('/test/ping')
    console.log('GET请求成功:', data)
  } catch (error) {
    console.error('GET请求失败:', error)
  }
}

// 测试POST请求（应该被拦截）
async function testPostRequest() {
  try {
    console.log('测试POST请求...')
    // 这应该失败，因为我们的request对象只有get方法
    if (request.post) {
      await request.post('/test/data', { test: 'data' })
      console.log('POST请求成功')
    } else {
      console.log('POST方法不存在 - 限制生效')
    }
  } catch (error) {
    console.error('POST请求被阻止:', error)
  }
}

// 运行测试
testGetRequest()
testPostRequest()
