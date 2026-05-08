-- SET NAMES utf8mb4
SET NAMES utf8mb4;

-- Create Database
CREATE DATABASE IF NOT EXISTS graduate_management DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE graduate_management;

-- User Table
CREATE TABLE IF NOT EXISTS `user` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `username` VARCHAR(50) NOT NULL UNIQUE,
    `password` VARCHAR(255) NOT NULL,
    `real_name` VARCHAR(50) NOT NULL,
    `role` VARCHAR(20) NOT NULL COMMENT 'ADMIN, SUPERVISOR, STUDENT',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- Paper Reading Table
CREATE TABLE IF NOT EXISTS `paper_reading` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL,
    `read_time` DATE NOT NULL,
    `title` VARCHAR(255) NOT NULL,
    `keywords` VARCHAR(255),
    `source` VARCHAR(255),
    `author` VARCHAR(255),
    `first_unit` VARCHAR(255),
    `introduction` TEXT,
    `innovation` TEXT,
    `thoughts` TEXT,
    `attachment_path` VARCHAR(512),
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES user(id)
) ENGINE=InnoDB;

-- Achievement Table
CREATE TABLE IF NOT EXISTS `achievement` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL,
    `type` VARCHAR(50) NOT NULL COMMENT 'PAPER, PATENT, SOFTWARE',
    `title` VARCHAR(255) NOT NULL,
    `status` VARCHAR(50),
    `date` DATE,
    `description` TEXT,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES user(id)
) ENGINE=InnoDB;

-- Weekly Report Table
CREATE TABLE IF NOT EXISTS `weekly_report` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL,
    `week_start` DATE NOT NULL,
    `week_end` DATE NOT NULL,
    `features_json` TEXT COMMENT 'Structured content by category',
    `progress` TEXT,
    `next_plan` TEXT,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES user(id)
) ENGINE=InnoDB;

-- Seed Data (Password is '123456' hashed with BCrypt)
-- Hash for '123456': $2a$10$s3AmHaZQvkbCJXV4v2WDiuSHurD9OHBHeTC1AL8rNllhJViIe2KKu

INSERT INTO `user` (username, password, real_name, role) VALUES 
('admin', '$2a$10$s3AmHaZQvkbCJXV4v2WDiuSHurD9OHBHeTC1AL8rNllhJViIe2KKu', '系统管理员', 'ADMIN'),
('supervisor1', '$2a$10$s3AmHaZQvkbCJXV4v2WDiuSHurD9OHBHeTC1AL8rNllhJViIe2KKu', '张导师', 'SUPERVISOR'),
('student1', '$2a$10$s3AmHaZQvkbCJXV4v2WDiuSHurD9OHBHeTC1AL8rNllhJViIe2KKu', '王同学', 'STUDENT');

INSERT INTO `paper_reading` (user_id, read_time, title, keywords, source, author, first_unit, introduction, innovation, thoughts) VALUES
(3, '2024-01-20', 'Deep Learning in Graph Analysis', 'GNN, Graph', 'IEEE', 'John Doe', 'MIT', 'This paper introduces...', 'Novel pooling strategy', 'Interesting but lacks scalability tests.');

INSERT INTO `achievement` (user_id, type, title, status, date, description) VALUES
(3, 'PAPER', 'A Survey on LLMs', 'PUBLISHED', '2024-01-15', 'Published in SIGKDD');

INSERT INTO `weekly_report` (user_id, week_start, week_end, features_json, progress, next_plan) VALUES
(3, '2024-01-15', '2024-01-21', '[{"category":"Research","content":"Read 3 papers"},{"category":"Coding","content":"Implemented model wrapper"}]', '50% of model done', 'Finish training script');
