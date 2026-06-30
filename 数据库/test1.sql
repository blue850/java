-- 1. 创建数据库（指定 UTF-8）
CREATE DATABASE mydb CHARACTER SET utf8mb4;

-- 2. 使用数据库
USE mydb;

-- 3. 创建学生表
CREATE TABLE student (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(20),
    score INT
);

-- 4. 插入数据
INSERT INTO student (name, score) VALUES ('张三', 90);
INSERT INTO student (name, score) VALUES ('李四', 85);
INSERT INTO student (name, score) VALUES ('王五', 78);

-- 5. 查询所有数据
SELECT * FROM student;
