# LinBlog 后端项目

## 项目简介

LinBlog 是一个基于 Spring Boot + Vue 3 的博客系统后端项目。

## 技术栈

- Spring Boot 3.x
- Spring Security 6.x
- MyBatis Plus
- MySQL 8.x
- Redis
- JWT

## 项目配置

### 数据库配置

在 `application.yml` 中配置数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/linblog
    username: root
    password: your_password
```

### Redis配置

在 `application.yml` 中配置Redis连接信息：

```yaml
spring:
  data:
    redis:
      host: localhost
      port: 6379
      database: 0
```

### JWT配置

在 `application.yml` 中配置JWT密钥和过期时间：

```yaml
jwt:
  secret: your-secret-key-at-least-256-bits
  expiration: 86400000
```

## 数据库初始化

### 方法1：使用SQL脚本

1. 创建数据库：
   ```sql
   CREATE DATABASE linblog CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. 执行初始化脚本：
   ```bash
   mysql -u root -p linblog < src/main/resources/db/init.sql
   ```

### 方法2：使用Flyway（推荐）

项目支持Flyway数据库迁移，启动时会自动执行迁移脚本。

## 默认用户

系统初始化后会创建以下默认用户：

- 管理员：
  - 用户名：admin
  - 密码：admin123123

- 普通用户：
  - 用户名：user
  - 密码：admin123123

## 启动项目

### 前置条件

1. JDK 17+
2. Maven 3.6+
3. MySQL 8.0+
4. Redis 6.0+

### 启动步骤

1. 配置数据库和Redis连接信息
2. 初始化数据库
3. 运行项目：
   ```bash
   mvn spring-boot:run
   ```

## API文档

项目启动后，可以通过以下地址访问API：

- 本地：http://localhost:8081
- 健康检查：http://localhost:8081/actuator/health

## 安全配置

项目使用Spring Security进行安全控制，主要配置包括：

- JWT认证
- CORS跨域配置
- 密码加密（BCrypt）
- 基于角色的访问控制

## 开发环境配置

### 日志配置

开发环境日志级别配置：

```yaml
logging:
  level:
    com.linblog: debug
    org.springframework.security: debug
```

### 前端代理配置

前端开发服务器配置代理：

```javascript
proxy: {
  '/api': {
    target: 'http://localhost:8081',
    changeOrigin: true,
    rewrite: (path) => path.replace(/^\/api/, '')
  }
}
```

## 生产环境配置

### 安全建议

1. 修改默认密码
2. 使用强密码策略
3. 配置HTTPS
4. 限制CORS来源
5. 定期更新JWT密钥
6. 配置防火墙规则

### 性能优化

1. 启用数据库连接池
2. 配置Redis缓存
3. 启用Gzip压缩
4. 配置CDN

## 常见问题

### 1. 数据库连接失败

检查数据库配置和MySQL服务状态。

### 2. Redis连接失败

检查Redis服务状态和配置。

### 3. JWT密钥错误

确保JWT密钥长度至少为256位（32字节）。

### 4. CORS错误

检查前端代理配置和CORS设置。

## 许可证

MIT License