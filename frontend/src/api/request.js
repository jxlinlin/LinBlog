import axios from 'axios'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/stores/user'
import { showLoading, hideLoading } from '@/utils/message'

const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})

let loadingCount = 0

request.interceptors.request.use(
  config => {
    const userStore = useUserStore()
    if (userStore.token) {
      config.headers.Authorization = `Bearer ${userStore.token}`
    }
    
    if (config.showLoading !== false) {
      loadingCount++
      if (loadingCount === 1) {
        showLoading(config.loadingText || '加载中...')
      }
    }
    
    return config
  },
  error => {
    if (loadingCount > 0) {
      loadingCount--
      if (loadingCount === 0) {
        hideLoading()
      }
    }
    return Promise.reject(error)
  }
)

request.interceptors.response.use(
  response => {
    if (response.config.showLoading !== false) {
      loadingCount--
      if (loadingCount === 0) {
        hideLoading()
      }
    }
    
    const res = response.data
    if (res.code !== 200) {
      ElMessage.error(res.message || '请求失败')
      return Promise.reject(new Error(res.message || ''))
    }
    return res
  },
  error => {
    if (error.config && error.config.showLoading !== false) {
      loadingCount--
      if (loadingCount === 0) {
        hideLoading()
      }
    }
    
    if (error.response) {
      switch (error.response.status) {
        case 401:
          ElMessage.error('登录已过期，请重新登录')
          const userStore = useUserStore()
          userStore.logout()
          window.location.href = '/login'
          break
        case 403:
          ElMessage.error('权限不足')
          break
        case 404:
          ElMessage.error('请求的资源不存在')
          break
        case 429:
          ElMessage.error('请求过于频繁，请稍后再试')
          break
        case 500:
          ElMessage.error('服务器内部错误')
          break
        default:
          ElMessage.error(error.response.data?.message || '请求失败')
      }
    } else if (error.message) {
      ElMessage.error(error.message)
    } else {
      ElMessage.error('网络错误，请检查网络连接')
    }
    
    return Promise.reject(error)
  }
)

export default request