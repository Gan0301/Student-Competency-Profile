CREATE DATABASE IF NOT EXISTS studentdb;
DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE studentdb;

CREATE TABLE IF NOT EXISTS ability_profiles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    leadership INT DEFAULT 0,
    coding INT DEFAULT 0,
    communication INT DEFAULT 0
);

CREATE TABLE IF NOT EXISTS students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200),
    email VARCHAR(200),
    major VARCHAR(200),
    ability_profile_id BIGINT,
    CONSTRAINT fk_profile FOREIGN KEY (ability_profile_id) REFERENCES ability_profiles(id)
);

-- 用户表
CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);

-- 示例学生数据
INSERT INTO students (name,email,major) VALUES ('张三','zhangsan@example.com','计算机科学');
INSERT INTO students (name,email,major) VALUES ('李四','lisi@example.com','经济学');

-- 测试用户数据（注意：生产环境应使用加密密码）
INSERT INTO sys_user (username, password) VALUES ('admin', '123456');
INSERT INTO sys_user (username, password) VALUES ('user', '123456');
INSERT INTO sys_user (username, password) VALUES ('test', 'test123');