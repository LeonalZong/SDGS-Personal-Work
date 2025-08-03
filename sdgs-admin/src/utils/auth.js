// 存储token
export const setToken = (token) => {
  localStorage.setItem('token', token)
}

// 获取token
export const getToken = () => {
  return localStorage.getItem('token')
}

// 移除token
export const removeToken = () => {
  localStorage.removeItem('token')
}

// 检查是否已登录
export const isAuthenticated = () => {
  return !!getToken()
}

// 存储用户信息
export const setUserInfo = (userInfo) => {
  localStorage.setItem('userInfo', JSON.stringify(userInfo))
}

// 获取用户信息
export const getUserInfo = () => {
  const userInfo = localStorage.getItem('userInfo')
  return userInfo ? JSON.parse(userInfo) : null
}

// 移除用户信息
export const removeUserInfo = () => {
  localStorage.removeItem('userInfo')
}

// 清除所有认证信息
export const clearAuth = () => {
  removeToken()
  removeUserInfo()
}
