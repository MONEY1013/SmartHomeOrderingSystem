-- ============================================================
-- 智能家庭点菜系统 (SHOS) - 数据库表结构
-- 数据库: MySQL 8.0+
-- 字符集: utf8mb4
-- 创建时间: 2026-05-20
-- ============================================================

CREATE DATABASE IF NOT EXISTS `shos` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `shos`;

-- -----------------------------------------------------------
-- 1. 用户表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS `t_user` (
    `user_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户唯一ID',
    `open_id` VARCHAR(64) DEFAULT NULL COMMENT '微信OpenID',
    `nick_name` VARCHAR(50) NOT NULL DEFAULT '' COMMENT '用户昵称',
    `avatar_url` VARCHAR(500) NOT NULL DEFAULT '' COMMENT '头像URL',
    `gender` TINYINT NOT NULL DEFAULT 0 COMMENT '性别：0=未设置、1=男、2=女',
    `birthday` VARCHAR(10) DEFAULT NULL COMMENT '生日，格式YYYY-MM-DD',
    `phone` VARCHAR(11) DEFAULT NULL COMMENT '手机号',
    `allergy_list` VARCHAR(1000) DEFAULT NULL COMMENT '过敏食材列表(JSON数组)',
    `taboo_list` VARCHAR(1000) DEFAULT NULL COMMENT '疾病忌口列表(JSON数组)',
    `preference` VARCHAR(500) DEFAULT NULL COMMENT '口味偏好描述',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最近更新时间',
    PRIMARY KEY (`user_id`),
    UNIQUE KEY `uk_open_id` (`open_id`),
    UNIQUE KEY `uk_phone` (`phone`),
    KEY `idx_nick_name` (`nick_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- -----------------------------------------------------------
-- 2. 家庭表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS `t_family` (
    `family_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '家庭唯一ID',
    `family_name` VARCHAR(50) NOT NULL COMMENT '家庭名称',
    `family_code` VARCHAR(6) NOT NULL COMMENT '6位数字家庭号',
    `intro` VARCHAR(200) DEFAULT '' COMMENT '家庭简介',
    `qrcode_url` VARCHAR(500) DEFAULT '' COMMENT '家庭号二维码图片URL',
    `creator_id` BIGINT NOT NULL COMMENT '创建者用户ID',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`family_id`),
    UNIQUE KEY `uk_family_code` (`family_code`),
    KEY `idx_creator_id` (`creator_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='家庭表';

-- -----------------------------------------------------------
-- 3. 家庭成员表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS `t_family_member` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `family_id` BIGINT NOT NULL COMMENT '家庭ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `role` VARCHAR(20) NOT NULL DEFAULT '普通成员' COMMENT '家庭角色：管理员/主厨/采购/普通成员',
    `join_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '加入时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_family_user` (`family_id`, `user_id`),
    KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='家庭成员表';

-- -----------------------------------------------------------
-- 4. 家庭加入申请表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS `t_family_apply` (
    `apply_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '申请ID',
    `family_id` BIGINT NOT NULL COMMENT '家庭ID',
    `user_id` BIGINT NOT NULL COMMENT '申请人用户ID',
    `apply_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '申请时间',
    `status` TINYINT NOT NULL DEFAULT 0 COMMENT '审核状态：0=待审核、1=已通过、2=已拒绝',
    PRIMARY KEY (`apply_id`),
    KEY `idx_family_status` (`family_id`, `status`),
    KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='家庭加入申请表';

-- -----------------------------------------------------------
-- 5. 菜品分类表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS `t_dish_category` (
    `category_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '分类ID',
    `category_name` VARCHAR(50) NOT NULL COMMENT '分类名称',
    `cover_url` VARCHAR(500) DEFAULT '' COMMENT '分类封面图URL',
    PRIMARY KEY (`category_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品分类表';

-- -----------------------------------------------------------
-- 6. 菜品表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS `t_dish` (
    `dish_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '菜品ID',
    `family_id` BIGINT DEFAULT NULL COMMENT '所属家庭ID，NULL表示全局公共菜品',
    `category_id` BIGINT NOT NULL COMMENT '所属分类ID',
    `dish_name` VARCHAR(100) NOT NULL COMMENT '菜品名称',
    `dish_img` VARCHAR(500) DEFAULT '' COMMENT '菜品配图URL',
    `cook_time` VARCHAR(20) DEFAULT '' COMMENT '制作时长，如"30分钟"',
    `difficulty` VARCHAR(10) DEFAULT '中等' COMMENT '难度等级：简单/中等/困难',
    `base_material` VARCHAR(500) DEFAULT '' COMMENT '基础食材清单',
    `suitable_group` VARCHAR(200) DEFAULT '' COMMENT '适合人群描述',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`dish_id`),
    KEY `idx_category_id` (`category_id`),
    KEY `idx_family_id` (`family_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品表';

-- -----------------------------------------------------------
-- 7. 点菜任务表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS `t_order_task` (
    `order_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '点菜任务ID',
    `family_id` BIGINT NOT NULL COMMENT '所属家庭ID',
    `title` VARCHAR(100) NOT NULL DEFAULT '' COMMENT '点菜任务标题',
    `remark` VARCHAR(200) DEFAULT '' COMMENT '备注说明',
    `status` TINYINT NOT NULL DEFAULT 0 COMMENT '状态：0=点菜中、1=已推送、2=已锁定、3=已完成',
    `creator_id` BIGINT NOT NULL COMMENT '创建者用户ID',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`order_id`),
    KEY `idx_family_id` (`family_id`),
    KEY `idx_creator_id` (`creator_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='点菜任务表';

-- -----------------------------------------------------------
-- 8. 点菜单菜品表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS `t_order_item` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `order_id` BIGINT NOT NULL COMMENT '点菜任务ID',
    `dish_id` BIGINT NOT NULL COMMENT '菜品ID',
    `num` INT NOT NULL DEFAULT 1 COMMENT '份数',
    `remark` VARCHAR(200) DEFAULT '' COMMENT '个人备注',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_order_dish` (`order_id`, `dish_id`),
    KEY `idx_dish_id` (`dish_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='点菜单菜品表';

-- -----------------------------------------------------------
-- 9. 成员就餐确认表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS `t_member_confirm` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `order_id` BIGINT NOT NULL COMMENT '点菜任务ID',
    `user_id` BIGINT NOT NULL COMMENT '成员用户ID',
    `is_attend` TINYINT NOT NULL DEFAULT 0 COMMENT '是否就餐：0=未确认、1=参加、2=不参加',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_order_user` (`order_id`, `user_id`),
    KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成员就餐确认表';

-- -----------------------------------------------------------
-- 10. 聊天消息表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS `t_chat_message` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '消息ID',
    `family_id` BIGINT NOT NULL COMMENT '家庭ID',
    `user_id` BIGINT NOT NULL COMMENT '发送者用户ID',
    `msg_type` TINYINT NOT NULL DEFAULT 1 COMMENT '消息类型：1=文字、2=图片、3=系统通知',
    `content` VARCHAR(2000) DEFAULT '' COMMENT '文字消息内容',
    `img_url` VARCHAR(500) DEFAULT '' COMMENT '图片URL',
    `send_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发送时间',
    PRIMARY KEY (`id`),
    KEY `idx_family_time` (`family_id`, `send_time`),
    KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='聊天消息表';

-- -----------------------------------------------------------
-- 11. 食材库存表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS `t_stock_item` (
    `stock_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '库存记录ID',
    `family_id` BIGINT NOT NULL COMMENT '家庭ID',
    `material_name` VARCHAR(100) NOT NULL COMMENT '食材名称',
    `num` INT NOT NULL DEFAULT 0 COMMENT '库存数量',
    `unit` VARCHAR(20) NOT NULL DEFAULT '个' COMMENT '单位',
    `expire_time` DATE DEFAULT NULL COMMENT '过期时间',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`stock_id`),
    KEY `idx_family_id` (`family_id`),
    KEY `idx_expire_time` (`expire_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='食材库存表';

-- -----------------------------------------------------------
-- 12. 社交帖子表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS `t_social_post` (
    `post_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '帖子ID',
    `user_id` BIGINT NOT NULL COMMENT '发布者用户ID',
    `title` VARCHAR(100) NOT NULL COMMENT '帖子标题',
    `content` TEXT DEFAULT NULL COMMENT '帖子正文内容',
    `img_list` VARCHAR(2000) DEFAULT NULL COMMENT '配图URL列表(JSON数组)',
    `recipe_id` BIGINT DEFAULT NULL COMMENT '关联菜谱ID',
    `like_count` INT NOT NULL DEFAULT 0 COMMENT '点赞数',
    `comment_count` INT NOT NULL DEFAULT 0 COMMENT '评论数',
    `is_public` TINYINT NOT NULL DEFAULT 1 COMMENT '可见范围：1=公开、0=仅好友可见',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
    PRIMARY KEY (`post_id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_create_time` (`create_time`),
    KEY `idx_like_count` (`like_count` DESC)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='社交帖子表';

-- -----------------------------------------------------------
-- 13. 社交评论表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS `t_social_comment` (
    `comment_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '评论ID',
    `post_id` BIGINT NOT NULL COMMENT '帖子ID',
    `user_id` BIGINT NOT NULL COMMENT '评论者用户ID',
    `content` VARCHAR(500) NOT NULL COMMENT '评论内容',
    `parent_id` BIGINT NOT NULL DEFAULT 0 COMMENT '父评论ID，0表示顶级评论',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '评论时间',
    PRIMARY KEY (`comment_id`),
    KEY `idx_post_id` (`post_id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='社交评论表';

-- -----------------------------------------------------------
-- 14. 用户关注表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS `t_user_follow` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `user_id` BIGINT NOT NULL COMMENT '关注者用户ID',
    `target_user_id` BIGINT NOT NULL COMMENT '被关注者用户ID',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '关注时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_target` (`user_id`, `target_user_id`),
    KEY `idx_target_user_id` (`target_user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户关注表';

-- -----------------------------------------------------------
-- 15. 帖子点赞表
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS `t_post_like` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `post_id` BIGINT NOT NULL COMMENT '帖子ID',
    `user_id` BIGINT NOT NULL COMMENT '点赞者用户ID',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '点赞时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_post_user` (`post_id`, `user_id`),
    KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='帖子点赞表';
