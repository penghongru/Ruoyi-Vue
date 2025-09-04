-- 修复租户审批配置步骤重复问题的SQL脚本
-- 执行前请先备份数据库！

-- 1. 查看当前所有步骤数据（包括已删除的）
SELECT
    id,
    approval_id,
    name,
    approval_people_id,
    approval_people_name,
    sort_weight,
    create_time,
    del_flag
FROM bs_tenant_approval_step
ORDER BY approval_id, sort_weight, create_time;

-- 2. 查看当前有效的步骤数据
SELECT
    approval_id,
    name,
    approval_people_id,
    sort_weight,
    COUNT(*) as count
FROM bs_tenant_approval_step
WHERE del_flag = '0'
GROUP BY approval_id, name, approval_people_id, sort_weight
ORDER BY approval_id, sort_weight;

-- 3. 查看重复的步骤数据
SELECT
    approval_id,
    name,
    approval_people_id,
    sort_weight,
    COUNT(*) as duplicate_count
FROM bs_tenant_approval_step
WHERE del_flag = '0'
GROUP BY approval_id, name, approval_people_id, sort_weight
HAVING COUNT(*) > 1;

-- 4. 清理重复数据 - 删除已标记为删除的步骤
DELETE FROM bs_tenant_approval_step WHERE del_flag = '2';

-- 5. 对于仍然重复的有效步骤，保留最新的，删除旧的
DELETE t1 FROM bs_tenant_approval_step t1
INNER JOIN bs_tenant_approval_step t2
WHERE t1.approval_id = t2.approval_id
  AND t1.name = t2.name
  AND t1.approval_people_id = t2.approval_people_id
  AND t1.sort_weight = t2.sort_weight
  AND t1.del_flag = '0'
  AND t2.del_flag = '0'
  AND t1.create_time < t2.create_time;

-- 6. 验证清理结果
SELECT
    approval_id,
    COUNT(*) as step_count
FROM bs_tenant_approval_step
GROUP BY approval_id
ORDER BY approval_id;

-- 7. 检查是否还有重复
SELECT
    approval_id,
    name,
    approval_people_id,
    sort_weight,
    COUNT(*) as duplicate_count
FROM bs_tenant_approval_step
GROUP BY approval_id, name, approval_people_id, sort_weight
HAVING COUNT(*) > 1;

-- 如果上面的查询返回空结果，说明重复问题已解决
