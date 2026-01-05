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

-- 示例数据
INSERT INTO students (name,email,major) VALUES ('张三','zhangsan@example.com','计算机科学');
INSERT INTO students (name,email,major) VALUES ('李四','lisi@example.com','经济学');