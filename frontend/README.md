# LinBlog 前端项目

## 项目简介

LinBlog 是一个基于 Vue 3 + Element Plus 的博客系统前端项目。

## 技术栈

- Vue 3
- Vue Router
- Pinia
- Element Plus
- Axios
- Vite

## 项目配置

### API配置

在 `src/api/request.js` 中配置API基础URL：

```javascript
const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})
```

### 代理配置

在 `vite.config.js` 中配置开发服务器代理：

```javascript
server: {
  port: 5173,
  proxy: {
    '/api': {
      target: 'http://localhost:8081',
      changeOrigin: true,
      rewrite: (path) => path.replace(/^\/api/, '')
    }
  }
}
```

## 安装依赖

```bash
npm install
```

## 启动项目

### 开发环境

```bash
npm run dev
```

开发服务器默认运行在 http://localhost:5173

### 生产构建

```bash
npm run build
```

构建后的文件在 `dist` 目录中。

### 预览生产构建

```bash
npm run preview
```

## 项目结构

```
src/
├── api/           # API接口
├── assets/        # 静态资源
├── components/     # 公共组件
├── composables/    # 组合式函数
├── layouts/       # 布局组件
├── router/        # 路由配置
├── stores/        # 状态管理
├── styles/        # 样式文件
├── utils/         # 工具函数
├── views/         # 页面组件
└── App.vue        # 根组件
```

## 主要功能

### 用户认证

- 用户登录
- 用户注册
- 用户登出
- Token管理

### 用户管理

- 用户列表
- 用户详情
- 用户编辑
- 用户删除

### 博客管理

- 文章列表
- 文章详情
- 文章编辑
- 文章删除
- 文章发布

### 评论系统

- 评论列表
- 评论发布
- 评论删除

## 环境变量

创建 `.env` 文件配置环境变量：

```env
VITE_API_BASE_URL=/api
VITE_APP_TITLE=LinBlog
```

## 样式定制

### 主题配置

在 `src/styles/variables.css` 中配置主题变量：

```css
:root {
  --primary-color: #409eff;
  --success-color: #67c23a;
  --warning-color: #e6a23c;
  --danger-color: #f56c6c;
}
```

### Element Plus主题

使用Element Plus主题编辑器自定义主题。

## 性能优化

### 路由懒加载

```javascript
const routes = [
  {
    path: '/about',
    name: 'About',
    component: () => import('@/views/About.vue')
  }
]
```

### 组件懒加载

```javascript
import { defineAsyncComponent } from 'vue'

const AsyncComponent = defineAsyncComponent(() =>
  import('./components/MyComponent.vue')
)
```

### 图片优化

- 使用WebP格式
- 压缩图片
- 使用CDN
- 实现图片懒加载

## 浏览器兼容性

- Chrome >= 90
- Firefox >= 88
- Safari >= 14
- Edge >= 90

## 开发工具

### Vue DevTools

安装Vue DevTools浏览器扩展进行调试。

### Vite DevTools

Vite提供内置的开发工具，包括：

- 热模块替换（HMR）
- 快速刷新
- 源码映射

## 常见问题

### 1. 代理配置错误

确保后端服务运行在配置的端口上。

### 2. CORS错误

检查后端CORS配置和前端代理设置。

### 3. Token过期

自动处理Token过期，重新登录。

### 4. 样式冲突

使用CSS Modules或Scoped CSS避免样式冲突。

## 部署

### Nginx配置

```nginx
server {
  listen 80;
  server_name your-domain.com;
  root /path/to/dist;
  index index.html;

  location / {
    try_files $uri $uri/ /index.html;
  }

  location /api {
    proxy_pass http://localhost:8081;
    proxy_set_header Host $host;
    proxy_set_header X-Real-IP $remote_addr;
  }
}
```

### Docker部署

```dockerfile
FROM node:18-alpine as build-stage
WORKDIR /app
COPY package*.json ./
RUN npm install
COPY . .
RUN npm run build

FROM nginx:alpine
COPY --from=build-stage /app/dist /usr/share/nginx/html
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
```

## 许可证

MIT License