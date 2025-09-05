-- =============================================
-- 基础数据模块审批配置菜单权限SQL脚本 (MySQL 5.7兼容版本)
-- 创建时间: 2025-01-15
-- 说明: 为基础数据模块审批配置功能创建菜单和权限
-- 兼容MySQL 5.7版本
-- =============================================

-- ----------------------------
-- 1. 查看现有菜单结构，确定父菜单ID
-- ----------------------------
SELECT menu_id, menu_name, parent_id FROM sys_menu WHERE menu_name LIKE '%基础数据%' OR menu_name LIKE '%系统管理%';

-- ----------------------------
-- 2. 手动设置父菜单ID（请根据上面查询结果调整）
-- ----------------------------
-- 请根据实际情况修改这个父菜单ID
-- 如果有"基础数据管理"菜单，使用其menu_id
-- 如果没有，可以使用"系统管理"或其他合适的父菜单
SET @parent_menu_id = 2005;  -- 请根据实际情况修改这个值

-- ----------------------------
-- 3. 创建主菜单
-- ----------------------------
INSERT INTO sys_menu (
  menu_name, 
  parent_id, 
  order_num, 
  path, 
  component, 
  query_param, 
  is_frame, 
  is_cache, 
  menu_type, 
  visible, 
  status, 
  perms, 
  icon, 
  create_by, 
  create_time, 
  update_by, 
  update_time, 
  remark
) VALUES (
  '基础数据模块审批配置', 
  @parent_menu_id, 
  6, 
  'module_approval_config', 
  'basic/module_approval_config/index', 
  '', 
  1, 
  0, 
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

-- 显示创建的主菜单信息
SELECT @menu_id as '创建的菜单ID', @parent_menu_id as '父菜单ID';

-- ----------------------------
-- 4. 创建功能按钮权限
-- ----------------------------

-- 查询按钮
INSERT INTO sys_menu (
  menu_name, 
  parent_id, 
  order_num, 
  path, 
  component, 
  query_param, 
  is_frame, 
  is_cache, 
  menu_type, 
  visible, 
  status, 
  perms, 
  icon, 
  create_by, 
  create_time, 
  update_by, 
  update_time, 
  remark
) VALUES (
  '基础数据模块审批配置查询', 
  @menu_id, 
  1, 
  '#', 
  '', 
  '', 
  1, 
  0, 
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
INSERT INTO sys_menu (
  menu_name, 
  parent_id, 
  order_num, 
  path, 
  component, 
  query_param, 
  is_frame, 
  is_cache, 
  menu_type, 
  visible, 
  status, 
  perms, 
  icon, 
  create_by, 
  create_time, 
  update_by, 
  update_time, 
  remark
) VALUES (
  '基础数据模块审批配置新增', 
  @menu_id, 
  2, 
  '#', 
  '', 
  '', 
  1, 
  0, 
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
INSERT INTO sys_menu (
  menu_name, 
  parent_id, 
  order_num, 
  path, 
  component, 
  query_param, 
  is_frame, 
  is_cache, 
  menu_type, 
  visible, 
  status, 
  perms, 
  icon, 
  create_by, 
  create_time, 
  update_by, 
  update_time, 
  remark
) VALUES (
  '基础数据模块审批配置修改', 
  @menu_id, 
  3, 
  '#', 
  '', 
  '', 
  1, 
  0, 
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
INSERT INTO sys_menu (
  menu_name, 
  parent_id, 
  order_num, 
  path, 
  component, 
  query_param, 
  is_frame, 
  is_cache, 
  menu_type, 
  visible, 
  status, 
  perms, 
  icon, 
  create_by, 
  create_time, 
  update_by, 
  update_time, 
  remark
) VALUES (
  '基础数据模块审批配置删除', 
  @menu_id, 
  4, 
  '#', 
  '', 
  '', 
  1, 
  0, 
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
INSERT INTO sys_menu (
  menu_name, 
  parent_id, 
  order_num, 
  path, 
  component, 
  query_param, 
  is_frame, 
  is_cache, 
  menu_type, 
  visible, 
  status, 
  perms, 
  icon, 
  create_by, 
  create_time, 
  update_by, 
  update_time, 
  remark
) VALUES (
  '基础数据模块审批配置导出', 
  @menu_id, 
  5, 
  '#', 
  '', 
  '', 
  1, 
  0, 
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
-- 5. 为管理员角色分配权限（可选）
-- ----------------------------

-- 获取管理员角色ID（通常是1，请根据实际情况调整）
SET @admin_role_id = 1;

-- 为管理员角色分配主菜单权限
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (@admin_role_id, @menu_id);

-- 为管理员角色分配功能按钮权限
INSERT INTO sys_role_menu (role_id, menu_id) 
SELECT @admin_role_id, menu_id FROM sys_menu WHERE parent_id = @menu_id;

-- ----------------------------
-- 6. 验证创建结果
-- ----------------------------

-- 查看创建的菜单
SELECT 
    menu_id,
    menu_name,
    parent_id,
    order_num,
    path,
    component,
    menu_type,
    perms,
    icon
FROM sys_menu 
WHERE menu_id = @menu_id OR parent_id = @menu_id
ORDER BY parent_id, order_num;

-- 查看角色权限分配（如果执行了权限分配）
SELECT 
    r.role_name,
    m.menu_name,
    m.perms
FROM sys_role r
JOIN sys_role_menu rm ON r.role_id = rm.role_id
JOIN sys_menu m ON rm.menu_id = m.menu_id
WHERE (m.menu_id = @menu_id OR m.parent_id = @menu_id)
  AND r.role_id = @admin_role_id
ORDER BY m.order_num;

-- ----------------------------
-- 执行说明
-- ----------------------------
/*
执行步骤：

1. 首先执行第1步的查询，查看现有菜单结构
2. 根据查询结果，修改第2步中的 @parent_menu_id 值
3. 执行完整脚本

常见父菜单ID参考：
- 如果有"基础数据管理"菜单，使用其menu_id
- 如果有"系统管理"菜单，可以使用其menu_id
- 也可以创建在根级别，parent_id设为0

注意事项：
- 请根据实际的菜单结构调整父菜单ID
- 管理员角色ID可能不是1，请根据实际情况调整
- 如果不需要自动分配权限，可以跳过第5步
*/
