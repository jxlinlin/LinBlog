# LinBlog

一个现代化的博客系统，采用前后端分离架构。

## 项目简介

LinBlog 是一个功能完整的博客系统，支持用户管理、文章发布、评论互动等功能。项目采用现代化的技术栈，提供良好的用户体验和开发体验。

## 技术栈

### 后端

- Spring Boot 3.x
- Spring Security 6.x
- MyBatis Plus
- MySQL 8.x
- Redis
- JWT

### 前端

- Vue 3
- Vue Router
- Pinia
- Element Plus
- Axios
- Vite

## 项目结构

```
LinBlog/
├── backend/          # 后端项目
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/linblog/
│   │   │   │   ├── config/      # 配置类
│   │   │   │   ├── controller/  # 控制器
│   │   │   │   ├── entity/      # 实体类
│   │   │   │   ├── mapper/      # 数据访问层
│   │   │   │   ├── security/    # 安全配置
│   │   │   │   ├── service/     # 业务逻辑层
│   │   │   │   └── util/        # 工具类
│   │   │   └── resources/
│   │   │       ├── application.yml  # 应用配置
│   │   │       └── db/           # 数据库脚本
│   │   └── test/
│   └── pom.xml
└── frontend/         # 前端项目
    ├── src/
    │   ├── api/           # API接口
    │   ├── assets/        # 静态资源
    │   ├── components/     # 公共组件
    │   ├── composables/    # 组合式函数
    │   ├── layouts/       # 布局组件
    │   ├── router/        # 路由配置
    │   ├── stores/        # 状态管理
    │   ├── styles/        # 样式文件
    │   ├── utils/         # 工具函数
    │   ├── views/         # 页面组件
    │   └── App.vue
    ├── package.json
    └── vite.config.js
```

## 快速开始

### 前置条件

- JDK 17+
- Maven 3.6+
- Node.js 18+
- MySQL 8.0+
- Redis 6.0+

### 后端启动

1. 配置数据库连接：
   ```bash
   cd backend
   # 编辑 src/main/resources/application.yml
   ```

2. 初始化数据库：
   ```bash
   mysql -u root -p < src/main/resources/db/init.sql
   ```

3. 启动后端服务：
   ```bash
   mvn spring-boot:run
   ```

后端服务默认运行在 http://localhost:8081

### 前端启动

1. 安装依赖：
   ```bash
   cd frontend
   npm install
   ```

2. 启动开发服务器：
   ```bash
   npm run dev
   ```

前端开发服务器默认运行在 http://localhost:5173

## 默认用户

系统初始化后会创建以下默认用户：

- 管理员：
  - 用户名：admin
  - 密码：admin123123

- 普通用户：
  - 用户名：user
  - 密码：admin123123

## 主要功能

### 用户管理

- 用户注册
- 用户登录
- 用户信息管理
- 角色权限管理

### 文章管理

- 文章发布
- 文章编辑
- 文章删除
- 文章分类
- 文章标签

### 评论系统

- 评论发布
- 评论回复
- 评论管理
- 评论审核

### 其他功能

- 用户关注
- 文章点赞
- 搜索功能
- 个人中心

## 开发指南

### 后端开发

1. 创建实体类：`entity/`
2. 创建Mapper：`mapper/`
3. 创建Service：`service/`
4. 创建Controller：`controller/`
5. 配置路由和权限

### 前端开发

1. 创建页面组件：`views/`
2. 创建公共组件：`components/`
3. 定义API接口：`api/`
4. 配置路由：`router/`
5. 管理状态：`stores/`

## 部署

### 后端部署

1. 构建JAR包：
   ```bash
   cd backend
   mvn clean package
   ```

2. 运行JAR包：
   ```bash
   java -jar target/linblog-backend-1.0.0.jar
   ```

### 前端部署

1. 构建生产版本：
   ```bash
   cd frontend
   npm run build
   ```

2. 部署dist目录到Web服务器

### Docker部署

```bash
# 构建镜像
docker-compose build

# 启动服务
docker-compose up -d
```

## 测试

### 后端测试

```bash
cd backend
mvn test
```

### 前端测试

```bash
cd frontend
npm run test
```

## 贡献指南

1. Fork 本仓库
2. 创建特性分支：`git checkout -b feature/AmazingFeature`
3. 提交更改：`git commit -m 'Add some AmazingFeature'`
4. 推送到分支：`git push origin feature/AmazingFeature`
5. 提交Pull Request

## 许可证

MIT License

## 联系方式

- 项目主页：https://github.com/yourusername/LinBlog
- 问题反馈：https://github.com/yourusername/LinBlog/issues
- 邮箱：your.email@example.com

## 致谢

感谢所有为本项目做出贡献的开发者。

## 更新日志

### v1.0.0 (2024-02-05)

- 初始版本发布
- 实现用户认证功能
- 实现文章管理功能
- 实现评论系统
- 完善前后端分离架构