-- 检查角色数据权限配置
-- 用于排查员工列表查询为空的问题

-- 1. 查看所有角色的数据权限配置
SELECT 
    r.role_id,
    r.role_name,
    r.role_key,
    r.data_scope,
    CASE r.data_scope
        WHEN '1' THEN '全部数据权限'
        WHEN '2' THEN '自定数据权限'
        WHEN '3' THEN '本部门数据权限'
        WHEN '4' THEN '本部门及以下数据权限'
        WHEN '5' THEN '仅本人数据权限'
        ELSE '未知权限范围'
    END as data_scope_desc,
    r.status,
    r.create_time
FROM sys_role r
ORDER BY r.role_id;

-- 2. 查看自定数据权限的角色关联的部门
SELECT 
    r.role_id,
    r.role_name,
    r.data_scope,
    rd.dept_id,
    d.dept_name,
    d.ancestors
FROM sys_role r
LEFT JOIN sys_role_dept rd ON r.role_id = rd.role_id
LEFT JOIN sys_dept d ON rd.dept_id = d.dept_id
WHERE r.data_scope = '2'  -- 自定数据权限
ORDER BY r.role_id, rd.dept_id;

-- 3. 查看用户的角色分配情况
-- 请将 YOUR_USER_ID 替换为实际的用户ID
/*
SELECT 
    u.user_id,
    u.user_name,
    u.nick_name,
    u.dept_id,
    ud.dept_name as user_dept_name,
    ur.role_id,
    r.role_name,
    r.data_scope,
    CASE r.data_scope
        WHEN '1' THEN '全部数据权限'
        WHEN '2' THEN '自定数据权限'
        WHEN '3' THEN '本部门数据权限'
        WHEN '4' THEN '本部门及以下数据权限'
        WHEN '5' THEN '仅本人数据权限'
        ELSE '未知权限范围'
    END as data_scope_desc
FROM sys_user u
LEFT JOIN sys_dept ud ON u.dept_id = ud.dept_id
LEFT JOIN sys_user_role ur ON u.user_id = ur.user_id
LEFT JOIN sys_role r ON ur.role_id = r.role_id
WHERE u.user_id = YOUR_USER_ID;
*/

-- 4. 查看特定部门的层级结构
-- 请将 YOUR_DEPT_ID 替换为实际的部门ID (如 530032197369925)
/*
SELECT 
    d.dept_id,
    d.dept_name,
    d.parent_id,
    d.ancestors,
    pd.dept_name as parent_dept_name
FROM sys_dept d
LEFT JOIN sys_dept pd ON d.parent_id = pd.dept_id
WHERE d.dept_id = YOUR_DEPT_ID 
   OR find_in_set(YOUR_DEPT_ID, d.ancestors)
   OR find_in_set(d.dept_id, (SELECT ancestors FROM sys_dept WHERE dept_id = YOUR_DEPT_ID))
ORDER BY d.dept_id;
*/

-- 5. 模拟数据权限过滤逻辑
-- 检查不同数据权限范围下的查询结果
-- 请将 YOUR_USER_ID 和 YOUR_DEPT_ID 替换为实际值

-- 5.1 全部数据权限 (data_scope = '1')
/*
SELECT COUNT(*) as total_users, '全部数据权限' as scope_type
FROM sys_user u
LEFT JOIN sys_dept d ON u.dept_id = d.dept_id
WHERE u.del_flag = '0' AND u.user_type = '00'
AND (u.dept_id = YOUR_DEPT_ID OR u.dept_id IN (
    SELECT t.dept_id FROM sys_dept t WHERE find_in_set(YOUR_DEPT_ID, ancestors)
));
*/

-- 5.2 本部门数据权限 (data_scope = '3')
/*
SELECT COUNT(*) as total_users, '本部门数据权限' as scope_type
FROM sys_user u
LEFT JOIN sys_dept d ON u.dept_id = d.dept_id
WHERE u.del_flag = '0' AND u.user_type = '00'
AND (u.dept_id = YOUR_DEPT_ID OR u.dept_id IN (
    SELECT t.dept_id FROM sys_dept t WHERE find_in_set(YOUR_DEPT_ID, ancestors)
))
AND d.dept_id = (SELECT dept_id FROM sys_user WHERE user_id = YOUR_USER_ID);
*/

-- 5.3 本部门及以下数据权限 (data_scope = '4')
/*
SELECT COUNT(*) as total_users, '本部门及以下数据权限' as scope_type
FROM sys_user u
LEFT JOIN sys_dept d ON u.dept_id = d.dept_id
WHERE u.del_flag = '0' AND u.user_type = '00'
AND (u.dept_id = YOUR_DEPT_ID OR u.dept_id IN (
    SELECT t.dept_id FROM sys_dept t WHERE find_in_set(YOUR_DEPT_ID, ancestors)
))
AND (d.dept_id = (SELECT dept_id FROM sys_user WHERE user_id = YOUR_USER_ID) 
     OR d.dept_id IN (
         SELECT dept_id FROM sys_dept 
         WHERE dept_id = (SELECT dept_id FROM sys_user WHERE user_id = YOUR_USER_ID) 
         OR find_in_set((SELECT dept_id FROM sys_user WHERE user_id = YOUR_USER_ID), ancestors)
     ));
*/

-- 5.4 仅本人数据权限 (data_scope = '5')
/*
SELECT COUNT(*) as total_users, '仅本人数据权限' as scope_type
FROM sys_user u
LEFT JOIN sys_dept d ON u.dept_id = d.dept_id
WHERE u.del_flag = '0' AND u.user_type = '00'
AND (u.dept_id = YOUR_DEPT_ID OR u.dept_id IN (
    SELECT t.dept_id FROM sys_dept t WHERE find_in_set(YOUR_DEPT_ID, ancestors)
))
AND u.user_id = YOUR_USER_ID;
*/

-- 6. 检查问题用户的具体情况
-- 请将 YOUR_USER_ID 替换为出现问题的用户ID
/*
SELECT 
    u.user_id,
    u.user_name,
    u.dept_id as user_dept_id,
    ud.dept_name as user_dept_name,
    ud.ancestors as user_dept_ancestors,
    GROUP_CONCAT(r.role_name) as roles,
    GROUP_CONCAT(r.data_scope) as data_scopes,
    GROUP_CONCAT(
        CASE r.data_scope
            WHEN '1' THEN '全部数据权限'
            WHEN '2' THEN '自定数据权限'
            WHEN '3' THEN '本部门数据权限'
            WHEN '4' THEN '本部门及以下数据权限'
            WHEN '5' THEN '仅本人数据权限'
            ELSE '未知权限范围'
        END
    ) as data_scope_descs
FROM sys_user u
LEFT JOIN sys_dept ud ON u.dept_id = ud.dept_id
LEFT JOIN sys_user_role ur ON u.user_id = ur.user_id
LEFT JOIN sys_role r ON ur.role_id = r.role_id
WHERE u.user_id = YOUR_USER_ID
GROUP BY u.user_id;
*/
