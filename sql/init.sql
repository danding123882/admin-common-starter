-- =====================================================
-- admin-common-starter 数据库初始化脚本
-- 适用数据库：MySQL 8.0+
-- =====================================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS `admin_common`
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_general_ci;

USE `admin_common`;

-- =====================================================
-- 系统用户表（示例业务表）
-- =====================================================
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user` (
    `id`          BIGINT(20)   NOT NULL AUTO_INCREMENT   COMMENT '主键ID',
    `username`    VARCHAR(50)  NOT NULL                  COMMENT '用户名',
    `password`    VARCHAR(255) NOT NULL                  COMMENT '密码（BCrypt加密）',
    `nickname`    VARCHAR(50)  DEFAULT NULL              COMMENT '昵称',
    `phone`       VARCHAR(20)  DEFAULT NULL              COMMENT '手机号',
    `email`       VARCHAR(100) DEFAULT NULL              COMMENT '邮箱',
    `status`      TINYINT(1)   NOT NULL DEFAULT 1        COMMENT '状态：0=禁用, 1=启用',
    `create_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted`     TINYINT(1)   NOT NULL DEFAULT 0        COMMENT '逻辑删除：0=未删除, 1=已删除',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`),
    KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户表';

-- 插入测试数据（admin / 123456）
-- 密码通过 BCrypt 加密后的值为：$2a$10$...（此处为明文示例，实际请用加密后的值）
INSERT INTO `sys_user` (`username`, `password`, `nickname`, `status`)
VALUES ('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '超级管理员', 1);
