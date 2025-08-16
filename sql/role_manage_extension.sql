-- =============================================
-- 角色管理多租户扩展SQL脚本
-- 用于支持终端客户和渠道伙伴的独立角色管理
-- =============================================

-- 1. 扩展sys_role表，添加多租户字段
ALTER TABLE `sys_role` 
ADD COLUMN `customer_id` BIGINT(20) NULL DEFAULT NULL COMMENT '终端客户ID，为空表示非终端客户角色' AFTER `del_flag`,
ADD COLUMN `customer_name` VARCHAR(100) NULL DEFAULT NULL COMMENT '终端客户名称，为空表示非终端客户角色' AFTER `customer_id`,
ADD COLUMN `agent_id` BIGINT(20) NULL DEFAULT NULL COMMENT '渠道伙伴ID，为空表示非渠道伙伴角色' AFTER `customer_name`,
ADD COLUMN `agent_name` VARCHAR(100) NULL DEFAULT NULL COMMENT '渠道伙伴名称，为空表示非渠道伙伴角色' AFTER `agent_id`;

-- 2. 添加索引以提高查询性能
CREATE INDEX `idx_customer_id` ON `sys_role` (`customer_id`);
CREATE INDEX `idx_agent_id` ON `sys_role` (`agent_id`);

-- 3. 添加约束确保数据完整性
-- 注意：MySQL不支持复杂的CHECK约束，这里用注释说明业务规则
-- 业务规则：customer_id和agent_id不能同时有值，至少一个为空
-- 这个约束需要在应用层进行验证

-- 4. 添加复合索引用于多租户数据查询
CREATE INDEX `idx_role_tenant` ON `sys_role` (`customer_id`, `agent_id`, `del_flag`);

-- 5. 为角色管理功能添加菜单权限
-- 主菜单
INSERT INTO `sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) 
VALUES ('角色管理', 2000, 5, 'roleManage', 'basic/role_manage/index', '', 1, 0, 'C', '0', '0', 'basic:roleManage:list', 'peoples', 'admin', NOW(), '', NULL, '终端客户和渠道伙伴角色管理');

-- 获取刚插入的菜单ID（需要根据实际情况调整）
SET @menu_id = LAST_INSERT_ID();

-- 角色管理按钮权限
INSERT INTO `sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES
('角色查询', @menu_id, 1, '', '', '', 1, 0, 'F', '0', '0', 'basic:roleManage:query', '#', 'admin', NOW(), '', NULL, ''),
('角色新增', @menu_id, 2, '', '', '', 1, 0, 'F', '0', '0', 'basic:roleManage:add', '#', 'admin', NOW(), '', NULL, ''),
('角色修改', @menu_id, 3, '', '', '', 1, 0, 'F', '0', '0', 'basic:roleManage:edit', '#', 'admin', NOW(), '', NULL, ''),
('角色删除', @menu_id, 4, '', '', '', 1, 0, 'F', '0', '0', 'basic:roleManage:remove', '#', 'admin', NOW(), '', NULL, ''),
('权限分配', @menu_id, 5, '', '', '', 1, 0, 'F', '0', '0', 'basic:roleManage:auth', '#', 'admin', NOW(), '', NULL, '');

-- 6. 数据迁移说明
-- 现有的sys_role表中的角色数据，customer_id和agent_id都为NULL，表示系统角色
-- 无需进行数据迁移，新字段默认为NULL即可

-- 7. 验证脚本
-- 验证表结构是否正确添加
SELECT 
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME = 'sys_role' 
    AND COLUMN_NAME IN ('customer_id', 'customer_name', 'agent_id', 'agent_name');

-- 验证索引是否正确创建
SHOW INDEX FROM `sys_role` WHERE Key_name IN ('idx_customer_id', 'idx_agent_id', 'idx_role_tenant');

-- 8. 回滚脚本（如需要）
/*
-- 删除索引
DROP INDEX `idx_customer_id` ON `sys_role`;
DROP INDEX `idx_agent_id` ON `sys_role`;
DROP INDEX `idx_role_tenant` ON `sys_role`;

-- 删除字段
ALTER TABLE `sys_role` 
DROP COLUMN `customer_id`,
DROP COLUMN `customer_name`,
DROP COLUMN `agent_id`,
DROP COLUMN `agent_name`;

-- 删除菜单权限（根据实际menu_id调整）
DELETE FROM `sys_menu` WHERE `perms` LIKE 'basic:roleManage:%';
*/
