-- =============================================
-- 租户审批流程菜单配置SQL脚本
-- 创建日期: 2025-01-14
-- 说明: 为租户审批流程创建菜单和权限配置
-- =============================================

-- ----------------------------
-- 1. 查询基础数据菜单ID (假设基础数据菜单已存在)
-- ----------------------------
-- 基础数据菜单应该已经存在，我们需要在其下创建子菜单
-- 如果不存在，需要先创建基础数据菜单

-- ----------------------------
-- 2. 租户审批配置菜单
-- ----------------------------
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
SELECT '租户审批配置', menu_id, 10, 'tenant_approval', 'basic/tenant_approval/index', '', 1, 0, 'C', '0', '0', 'basic:tenant_approval:list', 'system', 'admin', NOW(), '', NULL, '租户审批配置菜单'
FROM sys_menu WHERE menu_name = '基础数据' AND menu_type = 'M' LIMIT 1;

-- 获取刚插入的租户审批配置菜单ID
SET @tenant_approval_menu_id = LAST_INSERT_ID();

-- 租户审批配置按钮权限
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark) VALUES
('租户审批配置查询', @tenant_approval_menu_id, 1, '', '', '', 1, 0, 'F', '0', '0', 'basic:tenant_approval:query', '#', 'admin', NOW(), '', NULL, ''),
('租户审批配置新增', @tenant_approval_menu_id, 2, '', '', '', 1, 0, 'F', '0', '0', 'basic:tenant_approval:add', '#', 'admin', NOW(), '', NULL, ''),
('租户审批配置修改', @tenant_approval_menu_id, 3, '', '', '', 1, 0, 'F', '0', '0', 'basic:tenant_approval:edit', '#', 'admin', NOW(), '', NULL, ''),
('租户审批配置删除', @tenant_approval_menu_id, 4, '', '', '', 1, 0, 'F', '0', '0', 'basic:tenant_approval:remove', '#', 'admin', NOW(), '', NULL, ''),
('租户审批配置导出', @tenant_approval_menu_id, 5, '', '', '', 1, 0, 'F', '0', '0', 'basic:tenant_approval:export', '#', 'admin', NOW(), '', NULL, ''),
('租户审批配置导入', @tenant_approval_menu_id, 6, '', '', '', 1, 0, 'F', '0', '0', 'basic:tenant_approval:import', '#', 'admin', NOW(), '', NULL, ''),
('租户审批配置JSON导出', @tenant_approval_menu_id, 7, '', '', '', 1, 0, 'F', '0', '0', 'basic:tenant_approval:json_export', '#', 'admin', NOW(), '', NULL, ''),
('租户审批配置JSON导入', @tenant_approval_menu_id, 8, '', '', '', 1, 0, 'F', '0', '0', 'basic:tenant_approval:json_import', '#', 'admin', NOW(), '', NULL, '');

-- ----------------------------
-- 3. 租户审批单菜单
-- ----------------------------
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
SELECT '租户审批单', menu_id, 11, 'tenant_approval_order', 'basic/tenant_approval_order/index', '', 1, 0, 'C', '0', '0', 'basic:tenant_approval_order:list', 'documentation', 'admin', NOW(), '', NULL, '租户审批单菜单'
FROM sys_menu WHERE menu_name = '基础数据' AND menu_type = 'M' LIMIT 1;

-- 获取刚插入的租户审批单菜单ID
SET @tenant_approval_order_menu_id = LAST_INSERT_ID();

-- 租户审批单按钮权限
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark) VALUES
('租户审批单查询', @tenant_approval_order_menu_id, 1, '', '', '', 1, 0, 'F', '0', '0', 'basic:tenant_approval_order:query', '#', 'admin', NOW(), '', NULL, ''),
('租户审批单新增', @tenant_approval_order_menu_id, 2, '', '', '', 1, 0, 'F', '0', '0', 'basic:tenant_approval_order:add', '#', 'admin', NOW(), '', NULL, ''),
('租户审批单修改', @tenant_approval_order_menu_id, 3, '', '', '', 1, 0, 'F', '0', '0', 'basic:tenant_approval_order:edit', '#', 'admin', NOW(), '', NULL, ''),
('租户审批单删除', @tenant_approval_order_menu_id, 4, '', '', '', 1, 0, 'F', '0', '0', 'basic:tenant_approval_order:remove', '#', 'admin', NOW(), '', NULL, ''),
('租户审批单导出', @tenant_approval_order_menu_id, 5, '', '', '', 1, 0, 'F', '0', '0', 'basic:tenant_approval_order:export', '#', 'admin', NOW(), '', NULL, ''),
('租户审批单审批', @tenant_approval_order_menu_id, 6, '', '', '', 1, 0, 'F', '0', '0', 'basic:tenant_approval_order:approve', '#', 'admin', NOW(), '', NULL, ''),
('租户审批单详情', @tenant_approval_order_menu_id, 7, '', '', '', 1, 0, 'F', '0', '0', 'basic:tenant_approval_order:detail', '#', 'admin', NOW(), '', NULL, '');

-- ----------------------------
-- 4. 租户审批流程菜单
-- ----------------------------
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
SELECT '租户审批流程', menu_id, 12, 'tenant_approval_process', 'basic/tenant_approval_process/index', '', 1, 0, 'C', '0', '0', 'basic:tenant_approval_process:list', 'cascader', 'admin', NOW(), '', NULL, '租户审批流程菜单'
FROM sys_menu WHERE menu_name = '基础数据' AND menu_type = 'M' LIMIT 1;

-- 获取刚插入的租户审批流程菜单ID
SET @tenant_approval_process_menu_id = LAST_INSERT_ID();

-- 租户审批流程按钮权限
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark) VALUES
('租户审批流程查询', @tenant_approval_process_menu_id, 1, '', '', '', 1, 0, 'F', '0', '0', 'basic:tenant_approval_process:query', '#', 'admin', NOW(), '', NULL, ''),
('租户审批流程导出', @tenant_approval_process_menu_id, 2, '', '', '', 1, 0, 'F', '0', '0', 'basic:tenant_approval_process:export', '#', 'admin', NOW(), '', NULL, '');

-- ----------------------------
-- 5. 为管理员角色分配权限 (可选，根据实际需要调整)
-- ----------------------------
-- 获取管理员角色ID
SET @admin_role_id = (SELECT role_id FROM sys_role WHERE role_key = 'admin' LIMIT 1);

-- 为管理员角色分配租户审批相关权限
INSERT INTO sys_role_menu (role_id, menu_id)
SELECT @admin_role_id, menu_id FROM sys_menu 
WHERE perms LIKE 'basic:tenant_approval%' OR perms LIKE 'basic:tenant_approval_order%' OR perms LIKE 'basic:tenant_approval_process%';

-- ----------------------------
-- 6. 初始化示例数据 (可选)
-- ----------------------------
-- 插入一个示例租户审批配置
INSERT INTO bs_tenant_approval (code, name, customer_id, customer_name, agent_id, agent_name, status, create_by, create_time, remark)
VALUES ('TA001', '产值记录审批流程', 1, '示例客户', 1, '示例代理商', '1', 'admin', NOW(), '示例租户审批配置');

-- 获取刚插入的审批配置ID
SET @sample_approval_id = LAST_INSERT_ID();

-- 插入示例审批步骤
INSERT INTO bs_tenant_approval_step (approval_id, name, approval_people_id, approval_people_name, sort_weight, create_by, create_time)
VALUES 
(@sample_approval_id, '初审', 2, '审批员1', 1, 'admin', NOW()),
(@sample_approval_id, '复审', 1, '管理员', 2, 'admin', NOW());

-- ----------------------------
-- 说明
-- ----------------------------
-- 1. 执行此脚本前，请确保基础数据菜单已存在
-- 2. 如果基础数据菜单不存在，请先创建：
--    INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
--    VALUES ('基础数据', 0, 4, 'basic', NULL, '', 1, 0, 'M', '0', '0', '', 'system', 'admin', NOW(), '基础数据目录');
-- 3. 权限分配可根据实际需要调整
-- 4. 示例数据可根据实际情况删除或修改
