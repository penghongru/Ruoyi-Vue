-- 修复终端客户和渠道伙伴主管理员用户的user_type字段
-- 解决员工管理列表中不显示主管理员用户的问题

-- 查看当前问题数据
-- 查询user_type为空或不是'00'的用户
SELECT 
    u.user_id,
    u.user_name,
    u.nick_name,
    u.user_type,
    u.dept_id,
    d.dept_name,
    '终端客户主管理员' as user_role
FROM sys_user u
LEFT JOIN sys_dept d ON u.dept_id = d.dept_id
LEFT JOIN bs_end_customer ec ON ec.user_id = u.user_id
WHERE ec.user_id IS NOT NULL 
AND (u.user_type IS NULL OR u.user_type != '00')
AND u.del_flag = '0'

UNION ALL

SELECT 
    u.user_id,
    u.user_name,
    u.nick_name,
    u.user_type,
    u.dept_id,
    d.dept_name,
    '渠道伙伴主管理员' as user_role
FROM sys_user u
LEFT JOIN sys_dept d ON u.dept_id = d.dept_id
LEFT JOIN bs_agent a ON a.user_id = u.user_id
WHERE a.user_id IS NOT NULL 
AND (u.user_type IS NULL OR u.user_type != '00')
AND u.del_flag = '0';

-- 修复终端客户主管理员用户的user_type
UPDATE sys_user u
INNER JOIN bs_end_customer ec ON ec.user_id = u.user_id
SET u.user_type = '00'
WHERE (u.user_type IS NULL OR u.user_type != '00')
AND u.del_flag = '0';

-- 修复渠道伙伴主管理员用户的user_type
UPDATE sys_user u
INNER JOIN bs_agent a ON a.user_id = u.user_id
SET u.user_type = '00'
WHERE (u.user_type IS NULL OR u.user_type != '00')
AND u.del_flag = '0';

-- 验证修复结果
-- 查询修复后的数据
SELECT 
    u.user_id,
    u.user_name,
    u.nick_name,
    u.user_type,
    u.dept_id,
    d.dept_name,
    '终端客户主管理员' as user_role
FROM sys_user u
LEFT JOIN sys_dept d ON u.dept_id = d.dept_id
LEFT JOIN bs_end_customer ec ON ec.user_id = u.user_id
WHERE ec.user_id IS NOT NULL 
AND u.del_flag = '0'

UNION ALL

SELECT 
    u.user_id,
    u.user_name,
    u.nick_name,
    u.user_type,
    u.dept_id,
    d.dept_name,
    '渠道伙伴主管理员' as user_role
FROM sys_user u
LEFT JOIN sys_dept d ON u.dept_id = d.dept_id
LEFT JOIN bs_agent a ON a.user_id = u.user_id
WHERE a.user_id IS NOT NULL 
AND u.del_flag = '0';

-- 验证员工列表查询
-- 测试查询某个终端客户部门下的所有用户（应该包含主管理员）
-- 请将 YOUR_DEPT_ID 替换为实际的部门ID
/*
SELECT 
    u.user_id,
    u.user_name,
    u.nick_name,
    u.user_type,
    u.dept_id,
    d.dept_name
FROM sys_user u
LEFT JOIN sys_dept d ON u.dept_id = d.dept_id
WHERE u.dept_id = YOUR_DEPT_ID 
AND u.del_flag = '0' 
AND u.user_type = '00'
ORDER BY u.user_id;
*/
