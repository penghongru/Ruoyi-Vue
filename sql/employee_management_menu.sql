-- 员工管理功能菜单权限SQL脚本
-- 为终端客户和渠道伙伴模块的员工管理功能添加专门的权限

-- 查询现有菜单的最大ID（执行前先运行此查询）
-- SELECT MAX(menu_id) FROM sys_menu;

-- 查询业务模块的父菜单ID（执行前先运行此查询确认父菜单存在）
-- SELECT menu_id, menu_name, perms FROM sys_menu WHERE perms LIKE 'business:%:list' ORDER BY menu_id;

-- 1. 渠道伙伴模块 - 员工管理按钮权限
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
SELECT 
    '员工管理',
    m.menu_id,  -- 渠道伙伴菜单的ID
    5,
    '',
    '',
    '',
    1,
    0,
    'F',
    '0',
    '0',
    'business:agent:employee:manage',
    '#',
    'admin',
    NOW(),
    '',
    NULL,
    '渠道伙伴-员工管理'
FROM sys_menu m 
WHERE m.perms = 'business:agent:list' 
AND NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'business:agent:employee:manage');

-- 2. 终端客户模块 - 员工管理按钮权限
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, query, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
SELECT 
    '员工管理',
    m.menu_id,  -- 终端客户菜单的ID
    5,
    '',
    '',
    '',
    1,
    0,
    'F',
    '0',
    '0',
    'business:customer:employee:manage',
    '#',
    'admin',
    NOW(),
    '',
    NULL,
    '终端客户-员工管理'
FROM sys_menu m 
WHERE m.perms = 'business:end_customer:list' 
AND NOT EXISTS (SELECT 1 FROM sys_menu WHERE perms = 'business:customer:employee:manage');

-- 3. 为超级管理员角色分配这些权限
-- 为渠道伙伴-员工管理权限分配给超级管理员
INSERT INTO sys_role_menu (role_id, menu_id)
SELECT 1, m.menu_id 
FROM sys_menu m 
WHERE m.perms = 'business:agent:employee:manage' 
AND NOT EXISTS (SELECT 1 FROM sys_role_menu rm WHERE rm.role_id = 1 AND rm.menu_id = m.menu_id);

-- 为终端客户-员工管理权限分配给超级管理员
INSERT INTO sys_role_menu (role_id, menu_id)
SELECT 1, m.menu_id 
FROM sys_menu m 
WHERE m.perms = 'business:customer:employee:manage' 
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
WHERE m.perms IN ('business:agent:employee:manage', 'business:customer:employee:manage')
ORDER BY m.menu_id;

-- 查看角色权限分配情况
SELECT 
    r.role_name,
    m.menu_name,
    m.perms
FROM sys_role r
JOIN sys_role_menu rm ON r.role_id = rm.role_id
JOIN sys_menu m ON rm.menu_id = m.menu_id
WHERE m.perms IN ('business:agent:employee:manage', 'business:customer:employee:manage')
ORDER BY r.role_id, m.menu_id;
