-- 设备授权功能菜单权限SQL脚本
-- 执行前请确认菜单ID不冲突，根据实际情况调整menu_id
-- 建议先查询现有菜单的最大ID，然后使用合适的ID值

-- 查询现有菜单的最大ID（执行前先运行此查询）
-- SELECT MAX(menu_id) FROM sys_menu;

-- 查询业务模块的父菜单ID（执行前先运行此查询确认父菜单存在）
-- SELECT menu_id, menu_name, perms FROM sys_menu WHERE perms LIKE 'business:%:list' ORDER BY menu_id;

-- 1. 设备管理模块 - 设备授权按钮权限
-- 请根据实际的设备管理菜单ID替换parent_id值
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
SELECT
    '设备授权',
    m.menu_id,  -- 设备管理菜单的ID
    6,
    '',
    '',
    '',
    1,
    0,
    'F',
    '0',
    '0',
    'business:device:auth',
    '#',
    'admin',
    NOW(),
    '',
    NULL,
    '设备管理-设备授权'
FROM sys_menu m
WHERE m.perms = 'business:device:list'
AND NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'business:device:auth');

-- 2. 渠道伙伴模块 - 设备授权按钮权限
-- 请根据实际的渠道伙伴菜单ID替换parent_id值
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
SELECT
    '设备授权',
    m.menu_id,  -- 渠道伙伴菜单的ID
    6,
    '',
    '',
    '',
    1,
    0,
    'F',
    '0',
    '0',
    'business:agent:device:auth',
    '#',
    'admin',
    NOW(),
    '',
    NULL,
    '渠道伙伴-设备授权'
FROM sys_menu m
WHERE m.perms = 'business:agent:list'
AND NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'business:agent:device:auth');

-- 3. 终端客户模块 - 设备授权按钮权限
-- 请根据实际的终端客户菜单ID替换parent_id值
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
SELECT
    '设备授权',
    m.menu_id,  -- 终端客户菜单的ID
    6,
    '',
    '',
    '',
    1,
    0,
    'F',
    '0',
    '0',
    'business:customer:device:auth',
    '#',
    'admin',
    NOW(),
    '',
    NULL,
    '终端客户-设备授权'
FROM sys_menu m
WHERE m.perms = 'business:end_customer:list'
AND NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'business:customer:device:auth');

-- 4. 为超级管理员角色分配这些权限
-- 为设备管理-设备授权权限分配给超级管理员
INSERT INTO sys_role_menu (role_id, menu_id)
SELECT 1, m.menu_id
FROM sys_menu m
WHERE m.perms = 'business:device:auth'
AND NOT EXISTS (SELECT 1 FROM sys_role_menu rm WHERE rm.role_id = 1 AND rm.menu_id = m.menu_id);

-- 为渠道伙伴-设备授权权限分配给超级管理员
INSERT INTO sys_role_menu (role_id, menu_id)
SELECT 1, m.menu_id
FROM sys_menu m
WHERE m.perms = 'business:agent:device:auth'
AND NOT EXISTS (SELECT 1 FROM sys_role_menu rm WHERE rm.role_id = 1 AND rm.menu_id = m.menu_id);

-- 为终端客户-设备授权权限分配给超级管理员
INSERT INTO sys_role_menu (role_id, menu_id)
SELECT 1, m.menu_id
FROM sys_menu m
WHERE m.perms = 'business:customer:device:auth'
AND NOT EXISTS (SELECT 1 FROM sys_role_menu rm WHERE rm.role_id = 1 AND rm.menu_id = m.menu_id);

-- 查询验证SQL
-- 查看新增的菜单权限
SELECT 
    m.menu_id,
    m.menu_name,
    m.perms,
    p.menu_name as parent_menu_name,
    m.remark
FROM sys_menu m
LEFT JOIN sys_menu p ON m.parent_id = p.menu_id
WHERE m.perms IN ('business:device:auth', 'business:agent:device:auth', 'business:customer:device:auth')
ORDER BY m.menu_id;

-- 查看角色权限分配情况
SELECT 
    r.role_name,
    m.menu_name,
    m.perms
FROM sys_role r
JOIN sys_role_menu rm ON r.role_id = rm.role_id
JOIN sys_menu m ON rm.menu_id = m.menu_id
WHERE m.perms IN ('business:device:auth', 'business:agent:device:auth', 'business:customer:device:auth')
ORDER BY r.role_id, m.menu_id;
