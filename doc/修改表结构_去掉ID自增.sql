-- 修改表结构，去掉ID字段的自增属性
-- 执行日期: 2025-08-16
-- 说明: 为了支持手动分配ID，需要去掉bs_agent和bs_end_customer表的ID自增属性

-- 1. 修改渠道伙伴表，去掉ID自增
-- 注意：执行前请备份数据
ALTER TABLE bs_agent MODIFY COLUMN id BIGINT(20) NOT NULL COMMENT '编号';

-- 2. 修改终端客户表，去掉ID自增  
-- 注意：执行前请备份数据
ALTER TABLE bs_end_customer MODIFY COLUMN id BIGINT(20) NOT NULL COMMENT '编号';

-- 3. 验证修改结果
-- 查看渠道伙伴表结构
SHOW CREATE TABLE bs_agent;

-- 查看终端客户表结构  
SHOW CREATE TABLE bs_end_customer;

-- 4. 测试数据查询，确保现有数据不受影响
SELECT id, name, dept_id, user_id FROM bs_agent LIMIT 5;
SELECT id, name, dept_id, user_id FROM bs_end_customer LIMIT 5;

-- 5. 查看当前ID范围分布
SELECT 
    'bs_agent' as table_name,
    MIN(id) as min_id, 
    MAX(id) as max_id,
    COUNT(*) as total_count
FROM bs_agent
WHERE id IS NOT NULL

UNION ALL

SELECT 
    'bs_end_customer' as table_name,
    MIN(id) as min_id, 
    MAX(id) as max_id,
    COUNT(*) as total_count  
FROM bs_end_customer
WHERE id IS NOT NULL;

-- 6. 说明
-- 修改后的ID分配规则：
-- 渠道伙伴新增：ID范围 1000000000-1999999999
-- 终端客户新增：ID范围 2000000000-2999999999
-- 老系统数据：保持原有ID不变
