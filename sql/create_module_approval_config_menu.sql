-- =============================================
-- 基础数据模块审批配置菜单权限SQL脚本
-- 创建时间: 2025-01-15
-- 说明: 为基础数据模块审批配置功能创建菜单和权限
-- =============================================

-- ----------------------------
-- 1. 获取父菜单ID并创建主菜单
-- ----------------------------

-- 先获取基础数据管理的菜单ID
SET @parent_menu_id = (SELECT menu_id FROM sys_menu WHERE menu_name = '基础数据管理' AND parent_id != 0 LIMIT 1);

-- 如果没有找到基础数据管理菜单，使用默认的父菜单ID（通常是系统管理下的某个菜单）
-- 请根据实际情况调整这个默认值
SET @parent_menu_id = 2005;

-- 创建主菜单
INSERT INTO sys_menu VALUES (
  NULL,
  '基础数据模块审批配置',
  @parent_menu_id,
  '6',
  'module_approval_config',
  'basic/module_approval_config/index',
  '',
  '1',
  '0',
  'C',
  '0',
  '0',
  'basic:module_approval_config:list',
  'setting',
  'admin',
  NOW(),
  '',
  NULL,
  '基础数据模块审批配置菜单'
);

-- 获取刚插入的菜单ID
SET @menu_id = LAST_INSERT_ID();

-- ----------------------------
-- 2. 创建功能按钮权限
-- ----------------------------

-- 查询按钮
INSERT INTO sys_menu VALUES (
  NULL, 
  '基础数据模块审批配置查询', 
  @menu_id, 
  '1', 
  '#', 
  '', 
  '', 
  '1', 
  '0', 
  'F', 
  '0', 
  '0', 
  'basic:module_approval_config:query', 
  '#', 
  'admin', 
  NOW(), 
  '', 
  NULL, 
  ''
);

-- 新增按钮
INSERT INTO sys_menu VALUES (
  NULL, 
  '基础数据模块审批配置新增', 
  @menu_id, 
  '2', 
  '#', 
  '', 
  '', 
  '1', 
  '0', 
  'F', 
  '0', 
  '0', 
  'basic:module_approval_config:add', 
  '#', 
  'admin', 
  NOW(), 
  '', 
  NULL, 
  ''
);

-- 修改按钮
INSERT INTO sys_menu VALUES (
  NULL, 
  '基础数据模块审批配置修改', 
  @menu_id, 
  '3', 
  '#', 
  '', 
  '', 
  '1', 
  '0', 
  'F', 
  '0', 
  '0', 
  'basic:module_approval_config:edit', 
  '#', 
  'admin', 
  NOW(), 
  '', 
  NULL, 
  ''
);

-- 删除按钮
INSERT INTO sys_menu VALUES (
  NULL, 
  '基础数据模块审批配置删除', 
  @menu_id, 
  '4', 
  '#', 
  '', 
  '', 
  '1', 
  '0', 
  'F', 
  '0', 
  '0', 
  'basic:module_approval_config:remove', 
  '#', 
  'admin', 
  NOW(), 
  '', 
  NULL, 
  ''
);

-- 导出按钮
INSERT INTO sys_menu VALUES (
  NULL, 
  '基础数据模块审批配置导出', 
  @menu_id, 
  '5', 
  '#', 
  '', 
  '', 
  '1', 
  '0', 
  'F', 
  '0', 
  '0', 
  'basic:module_approval_config:export', 
  '#', 
  'admin', 
  NOW(), 
  '', 
  NULL, 
  ''
);

-- ----------------------------
-- 3. 为管理员角色分配权限
-- ----------------------------

-- 获取管理员角色ID（通常是1）
SET @admin_role_id = 1;

-- 为管理员角色分配主菜单权限
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (@admin_role_id, @menu_id);

-- 为管理员角色分配功能按钮权限
INSERT INTO sys_role_menu (role_id, menu_id) 
SELECT @admin_role_id, id FROM sys_menu WHERE parent_id = @menu_id;

-- ----------------------------
-- 4. 验证菜单创建结果
-- ----------------------------

-- 查看创建的菜单
SELECT 
    m.menu_id,
    m.menu_name,
    m.parent_id,
    m.order_num,
    m.path,
    m.component,
    m.menu_type,
    m.perms,
    m.icon
FROM sys_menu m 
WHERE m.menu_id = @menu_id 
   OR m.parent_id = @menu_id
ORDER BY m.parent_id, m.order_num;

-- 查看角色权限分配
SELECT 
    r.role_name,
    m.menu_name,
    m.perms
FROM sys_role r
JOIN sys_role_menu rm ON r.role_id = rm.role_id
JOIN sys_menu m ON rm.menu_id = m.menu_id
WHERE m.menu_id = @menu_id OR m.parent_id = @menu_id
ORDER BY r.role_id, m.order_num;

-- ----------------------------
-- 5. 说明
-- ----------------------------
/*
菜单权限说明：

1. 主菜单权限：
   - basic:module_approval_config:list - 访问配置管理页面

2. 功能按钮权限：
   - basic:module_approval_config:query - 查询配置
   - basic:module_approval_config:add - 新增配置
   - basic:module_approval_config:edit - 修改配置
   - basic:module_approval_config:remove - 删除配置
   - basic:module_approval_config:export - 导出配置

3. 使用说明：
   - 执行此脚本后，管理员用户将自动获得所有权限
   - 其他角色需要手动分配相应权限
   - 前端页面中的审批配置按钮使用 basic:module_approval_config:list 权限控制

4. 注意事项：
   - 确保"基础数据管理"父菜单存在
   - 如果父菜单名称不同，请修改查询条件
   - 管理员角色ID可能不是1，请根据实际情况调整

5. 回滚方法：
   如需删除创建的菜单，可执行：
   DELETE FROM sys_role_menu WHERE menu_id IN (SELECT menu_id FROM sys_menu WHERE menu_id = @menu_id OR parent_id = @menu_id);
   DELETE FROM sys_menu WHERE menu_id = @menu_id OR parent_id = @menu_id;
*/
