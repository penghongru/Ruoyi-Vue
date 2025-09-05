-- =============================================
-- 分步创建基础数据模块审批配置菜单 (MySQL 5.7)
-- 请按步骤逐个执行，不要一次性执行全部
-- =============================================

-- 步骤1: 查看现有菜单，找到合适的父菜单
-- 执行这个查询，找到合适的父菜单ID
SELECT menu_id, menu_name, parent_id, path FROM sys_menu 
WHERE menu_name LIKE '%基础%' OR menu_name LIKE '%系统%' OR parent_id = 0
ORDER BY parent_id, order_num;

-- 步骤2: 根据上面的查询结果，设置父菜单ID并创建主菜单
-- 请将下面的 2000 替换为实际的父菜单ID
INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, 
  is_frame, is_cache, menu_type, visible, status, 
  perms, icon, create_by, create_time, remark
) VALUES (
  '基础数据模块审批配置', 
  2000,  -- 请修改为实际的父菜单ID
  6, 
  'module_approval_config', 
  'basic/module_approval_config/index', 
  1, 0, 'C', '0', '0', 
  'basic:module_approval_config:list', 
  'setting', 
  'admin', 
  NOW(), 
  '基础数据模块审批配置菜单'
);

-- 步骤3: 获取刚创建的菜单ID
SELECT LAST_INSERT_ID() as '新创建的菜单ID';

-- 步骤4: 将上面查询到的菜单ID设置为变量（请替换为实际的ID）
SET @menu_id = 0;  -- 请替换为步骤3查询到的实际ID

-- 步骤5: 创建查询按钮
INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, 
  is_frame, is_cache, menu_type, visible, status, 
  perms, icon, create_by, create_time
) VALUES (
  '基础数据模块审批配置查询', @menu_id, 1, '#', '', 
  1, 0, 'F', '0', '0', 
  'basic:module_approval_config:query', '#', 'admin', NOW()
);

-- 步骤6: 创建新增按钮
INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, 
  is_frame, is_cache, menu_type, visible, status, 
  perms, icon, create_by, create_time
) VALUES (
  '基础数据模块审批配置新增', @menu_id, 2, '#', '', 
  1, 0, 'F', '0', '0', 
  'basic:module_approval_config:add', '#', 'admin', NOW()
);

-- 步骤7: 创建修改按钮
INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, 
  is_frame, is_cache, menu_type, visible, status, 
  perms, icon, create_by, create_time
) VALUES (
  '基础数据模块审批配置修改', @menu_id, 3, '#', '', 
  1, 0, 'F', '0', '0', 
  'basic:module_approval_config:edit', '#', 'admin', NOW()
);

-- 步骤8: 创建删除按钮
INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, 
  is_frame, is_cache, menu_type, visible, status, 
  perms, icon, create_by, create_time
) VALUES (
  '基础数据模块审批配置删除', @menu_id, 4, '#', '', 
  1, 0, 'F', '0', '0', 
  'basic:module_approval_config:remove', '#', 'admin', NOW()
);

-- 步骤9: 创建导出按钮
INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, 
  is_frame, is_cache, menu_type, visible, status, 
  perms, icon, create_by, create_time
) VALUES (
  '基础数据模块审批配置导出', @menu_id, 5, '#', '', 
  1, 0, 'F', '0', '0', 
  'basic:module_approval_config:export', '#', 'admin', NOW()
);

-- 步骤10: 为管理员角色分配权限（可选）
-- 先查看管理员角色ID
SELECT role_id, role_name FROM sys_role WHERE role_key = 'admin' OR role_name LIKE '%管理员%';

-- 设置管理员角色ID（请替换为实际的角色ID）
SET @admin_role_id = 1;  -- 请替换为实际的管理员角色ID

-- 分配主菜单权限
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (@admin_role_id, @menu_id);

-- 分配按钮权限
INSERT INTO sys_role_menu (role_id, menu_id) 
SELECT @admin_role_id, menu_id FROM sys_menu WHERE parent_id = @menu_id;

-- 步骤11: 验证创建结果
SELECT 
    menu_id,
    menu_name,
    parent_id,
    order_num,
    path,
    perms,
    menu_type
FROM sys_menu 
WHERE menu_id = @menu_id OR parent_id = @menu_id
ORDER BY parent_id, order_num;

-- 验证权限分配
SELECT 
    r.role_name,
    m.menu_name,
    m.perms
FROM sys_role r
JOIN sys_role_menu rm ON r.role_id = rm.role_id
JOIN sys_menu m ON rm.menu_id = m.menu_id
WHERE (m.menu_id = @menu_id OR m.parent_id = @menu_id)
ORDER BY m.order_num;
