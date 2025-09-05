-- =============================================
-- 数据库字段新增脚本
-- 创建时间：2025-09-05
-- 说明：为 bs_customer_configuration 和 sys_user 表添加新字段
-- =============================================

-- 1. 为 bs_customer_configuration 表添加 type 字段
ALTER TABLE bs_customer_configuration 
ADD COLUMN `type` varchar(50) DEFAULT NULL COMMENT '组态使用场景类型';

-- 2. 为 sys_user 表添加 dashboard_flag 字段  
ALTER TABLE sys_user 
ADD COLUMN `dashboard_flag` varchar(50) DEFAULT NULL COMMENT '用户首页看板展示类型标识';

-- =============================================
-- 验证脚本（可选执行）
-- =============================================

-- 查看 bs_customer_configuration 表结构
-- DESC bs_customer_configuration;

-- 查看 sys_user 表结构  
-- DESC sys_user;

-- 测试查询新字段
-- SELECT id, code, name, type, create_time FROM bs_customer_configuration LIMIT 5;
-- SELECT user_id, user_name, nick_name, dashboard_flag, create_time FROM sys_user LIMIT 5;

-- =============================================
-- 注意事项：
-- 1. 两个新字段都允许为空，默认值为 NULL
-- 2. 字段类型都是 varchar(50)
-- 3. 包含了完整的字段注释
-- 4. 可以直接在数据库中执行
-- =============================================
