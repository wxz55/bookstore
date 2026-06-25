-- ============================================
-- 书店经营管理系统 - 数据库初始化脚本
-- 数据库版本：MySQL 8.0+
-- ============================================

CREATE DATABASE IF NOT EXISTS bookstore DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE bookstore;

-- ============================================
-- 1. 系统用户表
-- ============================================
CREATE TABLE IF NOT EXISTS `sys_user` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    `username`    VARCHAR(50)  NOT NULL                COMMENT '用户名',
    `password`    VARCHAR(255) NOT NULL                COMMENT '密码（BCrypt加密）',
    `role`        VARCHAR(20)  NOT NULL DEFAULT 'CASHIER' COMMENT '角色：CASHIER-收银员, MANAGER-店长',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户';

-- 默认用户（密码均为 123456 的 BCrypt 加密值）
-- 如需自定义密码，可在 Java 中运行：BCrypt.hashpw("你的密码")
INSERT INTO `sys_user` (`username`, `password`, `role`) VALUES
('admin',   '$2a$10$Pv0kRquSug4h4Q6ChfxYtumuqmghIa0LVkCLmCXaqSqlQzAmJy./i', 'MANAGER'),
('cashier', '$2a$10$Pv0kRquSug4h4Q6ChfxYtumuqmghIa0LVkCLmCXaqSqlQzAmJy./i', 'CASHIER');

-- ============================================
-- 2. 图书表
-- ============================================
CREATE TABLE IF NOT EXISTS `book` (
    `id`             BIGINT        NOT NULL AUTO_INCREMENT COMMENT '图书ID',
    `isbn`           VARCHAR(20)   NOT NULL                COMMENT 'ISBN条形码',
    `title`          VARCHAR(200)  NOT NULL                COMMENT '书名',
    `author`         VARCHAR(100)  NOT NULL                COMMENT '作者',
    `price`          DECIMAL(10,2) NOT NULL DEFAULT 0.00   COMMENT '销售价格',
    `rent_price`     DECIMAL(10,2) NOT NULL DEFAULT 0.00   COMMENT '租赁价格（元/天）',
    `total_stock`    INT           NOT NULL DEFAULT 0      COMMENT '总库存',
    `rentable_stock` INT           NOT NULL DEFAULT 0      COMMENT '可租库存',
    `locked_stock`   INT           NOT NULL DEFAULT 0      COMMENT '锁定库存（预订中）',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_isbn` (`isbn`),
    KEY `idx_title` (`title`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='图书';

-- ============================================
-- 3. 销售订单表
-- ============================================
CREATE TABLE IF NOT EXISTS `sale_order` (
    `order_id`       VARCHAR(64)    NOT NULL                COMMENT '订单ID（UUID）',
    `total_amount`   DECIMAL(12,2)  NOT NULL DEFAULT 0.00   COMMENT '订单总金额',
    `payment_method` VARCHAR(20)    NOT NULL                COMMENT '支付方式',
    `create_time`    DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`order_id`),
    KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='销售订单';

-- ============================================
-- 4. 租赁记录表
-- ============================================
CREATE TABLE IF NOT EXISTS `rental_record` (
    `id`              BIGINT        NOT NULL AUTO_INCREMENT COMMENT '记录ID',
    `book_id`         BIGINT        NOT NULL                COMMENT '图书ID',
    `member_card_no`  VARCHAR(50)   NOT NULL                COMMENT '会员卡号',
    `borrow_date`     DATE          NOT NULL                COMMENT '借出日期',
    `return_date`     DATE          DEFAULT NULL            COMMENT '归还日期',
    `fine_amount`     DECIMAL(10,2) NOT NULL DEFAULT 0.00   COMMENT '罚金',
    `status`          TINYINT       NOT NULL DEFAULT 0      COMMENT '状态：0-借出中, 1-已归还',
    PRIMARY KEY (`id`),
    KEY `idx_book_id` (`book_id`),
    KEY `idx_member_card` (`member_card_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='租赁记录';
