<template>
  <slot v-if="!error"></slot>
  <div v-else class="error-boundary">
    <el-result
      icon="error"
      title="页面出错了"
      :sub-title="errorMessage"
    >
      <template #extra>
        <el-button type="primary" @click="resetError">
          返回首页
        </el-button>
        <el-button @click="reload">
          刷新页面
        </el-button>
      </template>
    </el-result>
  </div>
</template>

<script setup>
import { ref, onErrorCaptured } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const error = ref(null)
const errorMessage = ref('')

onErrorCaptured((err, instance, info) => {
  error.value = err
  errorMessage.value = err.message || '未知错误'
  console.error('Error captured:', err, info)
})

const resetError = () => {
  error.value = null
  errorMessage.value = ''
  router.push('/')
}

const reload = () => {
  window.location.reload()
}
</script>

<style scoped>
.error-boundary {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}
</style>