import { ElLoading, ElMessage } from 'element-plus'

let loadingInstance = null

export const showLoading = (text = '加载中...') => {
  loadingInstance = ElLoading.service({
    lock: true,
    text: text,
    background: 'rgba(0, 0, 0, 0.7)'
  })
}

export const hideLoading = () => {
  if (loadingInstance) {
    loadingInstance.close()
    loadingInstance = null
  }
}

export const showMessage = (message, type = 'success') => {
  ElMessage({
    message: message,
    type: type,
    duration: 3000
  })
}

export const showSuccess = (message) => {
  showMessage(message, 'success')
}

export const showError = (message) => {
  showMessage(message, 'error')
}

export const showWarning = (message) => {
  showMessage(message, 'warning')
}

export const showInfo = (message) => {
  showMessage(message, 'info')
}