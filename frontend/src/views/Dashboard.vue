<template>
  <div class="dashboard">
    <el-row :gutter="20">
      <el-col :span="6" v-for="item in cardList" :key="item.title">
        <el-card shadow="hover" class="card">
          <div class="card-content">
            <div class="card-icon" :style="{ backgroundColor: item.color }">
              <el-icon :size="30"><component :is="item.icon" /></el-icon>
            </div>
            <div class="card-info">
              <div class="card-title">{{ item.title }}</div>
              <div class="card-value">{{ item.value }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="12">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>系统信息</span>
            </div>
          </template>
          <div class="system-info">
            <el-descriptions :column="1" border>
              <el-descriptions-item label="系统版本">v1.0.0</el-descriptions-item>
              <el-descriptions-item label="后端框架">Spring Boot 3.2.0</el-descriptions-item>
              <el-descriptions-item label="前端框架">Vue 3.4.0</el-descriptions-item>
              <el-descriptions-item label="UI框架">Element Plus 2.5.0</el-descriptions-item>
            </el-descriptions>
          </div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>快捷操作</span>
            </div>
          </template>
          <div class="quick-actions">
            <el-button type="primary" icon="Plus">新增用户</el-button>
            <el-button type="success" icon="Document">发布公告</el-button>
            <el-button type="warning" icon="Setting">系统设置</el-button>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const cardList = ref([
  { title: '用户总数', value: '1,234', icon: 'User', color: '#409eff' },
  { title: '文章总数', value: '567', icon: 'Document', color: '#67c23a' },
  { title: '评论总数', value: '890', icon: 'ChatDotRound', color: '#e6a23c' },
  { title: '访问总数', value: '12,345', icon: 'View', color: '#f56c6c' }
])
</script>

<style lang="scss" scoped>
.dashboard {
  .card {
    margin-bottom: 20px;

    .card-content {
      display: flex;
      align-items: center;
      gap: 20px;

      .card-icon {
        width: 60px;
        height: 60px;
        border-radius: 10px;
        display: flex;
        align-items: center;
        justify-content: center;
        color: white;
      }

      .card-info {
        flex: 1;

        .card-title {
          font-size: 14px;
          color: #666;
          margin-bottom: 10px;
        }

        .card-value {
          font-size: 24px;
          font-weight: bold;
          color: #333;
        }
      }
    }
  }

  .system-info {
    padding: 10px;
  }

  .quick-actions {
    display: flex;
    gap: 10px;
    padding: 10px;
  }
}
</style>