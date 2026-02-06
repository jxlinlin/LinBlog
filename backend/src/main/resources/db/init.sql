-- LinBlog 数据库初始化脚本
-- 创建默认管理员用户
-- 密码: admin123123 (BCrypt加密后)

-- 管理员用户
INSERT INTO sys_user (username, password, nickname, email, status, create_time, update_time)
VALUES ('admin', '$2a$10$793srbZhkOP4eTkJu4sBH.wLdGa4.qmr0yI3eabWoQB4tq7pmcUo2', '管理员', 'admin@linblog.com', 1, NOW(), NOW())
ON DUPLICATE KEY UPDATE 
    password = VALUES(password),
    nickname = VALUES(nickname),
    email = VALUES(email),
    status = VALUES(status),
    update_time = NOW();

-- 普通用户
INSERT INTO sys_user (username, password, nickname, email, status, create_time, update_time)
VALUES ('user', '$2a$10$QlEF1QX8D7DQEP2/IzOCCeoLTep5Zg.GyuC2qHaPj1VVvmo/U8Vei', '普通用户', 'user@linblog.com', 1, NOW(), NOW())
ON DUPLICATE KEY UPDATE 
    password = VALUES(password),
    nickname = VALUES(nickname),
    email = VALUES(email),
    status = VALUES(status),
    update_time = NOW();
