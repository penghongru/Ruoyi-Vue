-- =============================================
-- 渠道伙伴和终端客户统计功能优化索引脚本
-- 创建时间: 2025-10-11
-- 说明: 为渠道伙伴和终端客户的统计查询添加索引,提升查询性能
-- =============================================

-- =============================================
-- 1. bs_device 表索引优化
-- =============================================

-- 检查并创建 agent_id 索引 (用于统计渠道伙伴下的设备数量)
-- 如果索引已存在,MySQL会报错但不影响后续执行
DROP INDEX IF EXISTS idx_device_agent_id ON bs_device;
CREATE INDEX idx_device_agent_id ON bs_device(agent_id);

-- 检查并创建 customer_id 索引 (用于统计终端客户下的设备数量)
DROP INDEX IF EXISTS idx_device_customer_id ON bs_device;
CREATE INDEX idx_device_customer_id ON bs_device(customer_id);

-- 检查并创建 product_id 索引 (用于关联产品表获取设备类型)
DROP INDEX IF EXISTS idx_device_product_id ON bs_device;
CREATE INDEX idx_device_product_id ON bs_device(product_id);

-- 创建复合索引 (agent_id, product_id, del_flag) - 优化渠道伙伴统计查询
DROP INDEX IF EXISTS idx_device_agent_product_del ON bs_device;
CREATE INDEX idx_device_agent_product_del ON bs_device(agent_id, product_id, del_flag);

-- 创建复合索引 (customer_id, product_id, del_flag) - 优化终端客户统计查询
DROP INDEX IF EXISTS idx_device_customer_product_del ON bs_device;
CREATE INDEX idx_device_customer_product_del ON bs_device(customer_id, product_id, del_flag);

-- =============================================
-- 2. bs_product 表索引优化
-- =============================================

-- 检查并创建 flag 索引 (用于按设备类型筛选: 空压机/干燥机/传感器)
DROP INDEX IF EXISTS idx_product_flag ON bs_product;
CREATE INDEX idx_product_flag ON bs_product(flag);

-- 创建复合索引 (id, flag, del_flag) - 覆盖索引,优化关联查询
DROP INDEX IF EXISTS idx_product_id_flag_del ON bs_product;
CREATE INDEX idx_product_id_flag_del ON bs_product(id, flag, del_flag);

-- =============================================
-- 3. bs_end_customer 表索引优化
-- =============================================

-- 检查并创建 agent_id 索引 (用于统计渠道伙伴下的终端客户数量)
DROP INDEX IF EXISTS idx_end_customer_agent_id ON bs_end_customer;
CREATE INDEX idx_end_customer_agent_id ON bs_end_customer(agent_id);

-- 创建复合索引 (agent_id, del_flag) - 优化客户数量统计查询
DROP INDEX IF EXISTS idx_end_customer_agent_del ON bs_end_customer;
CREATE INDEX idx_end_customer_agent_del ON bs_end_customer(agent_id, del_flag);

-- =============================================
-- 4. 验证索引创建结果
-- =============================================

-- 查看 bs_device 表的索引
SHOW INDEX FROM bs_device;

-- 查看 bs_product 表的索引
SHOW INDEX FROM bs_product;

-- 查看 bs_end_customer 表的索引
SHOW INDEX FROM bs_end_customer;

-- =============================================
-- 5. 索引使用说明
-- =============================================

/*
索引说明:

1. 单列索引:
   - idx_device_agent_id: 用于按渠道伙伴查询设备
   - idx_device_customer_id: 用于按终端客户查询设备
   - idx_device_product_id: 用于设备和产品的关联查询
   - idx_product_flag: 用于按设备类型筛选
   - idx_end_customer_agent_id: 用于按渠道伙伴查询终端客户

2. 复合索引 (性能更优):
   - idx_device_agent_product_del: 优化渠道伙伴设备统计查询
   - idx_device_customer_product_del: 优化终端客户设备统计查询
   - idx_product_id_flag_del: 覆盖索引,避免回表查询
   - idx_end_customer_agent_del: 优化客户数量统计查询

3. 索引选择原则:
   - MySQL查询优化器会自动选择最优索引
   - 复合索引可以覆盖单列索引的功能
   - 如果表数据量不大(<10万),单列索引已足够

4. 性能提升预期:
   - 小数据量(< 1万): 提升不明显,可能10-50ms
   - 中等数据量(1-10万): 提升明显,可能100-500ms
   - 大数据量(> 10万): 提升显著,可能500ms-数秒

5. 维护建议:
   - 定期使用 ANALYZE TABLE 更新索引统计信息
   - 监控慢查询日志,根据实际情况调整索引
   - 索引会占用额外存储空间,需要权衡
*/

-- =============================================
-- 6. 性能测试查询 (可选)
-- =============================================

-- 测试渠道伙伴统计查询性能
EXPLAIN SELECT 
    a.id,
    (SELECT COUNT(*) FROM bs_end_customer ec WHERE ec.agent_id = a.id AND ec.del_flag = '0') AS customer_count,
    (SELECT COUNT(*) FROM bs_device d 
     INNER JOIN bs_product p ON d.product_id = p.id 
     WHERE d.agent_id = a.id AND p.flag = '空压机' AND d.del_flag = '0' AND p.del_flag = '0') AS air_compress_count
FROM bs_agent a
WHERE a.del_flag = '0'
LIMIT 10;

-- 测试终端客户统计查询性能
EXPLAIN SELECT 
    ec.id,
    (SELECT COUNT(*) FROM bs_device d 
     INNER JOIN bs_product p ON d.product_id = p.id 
     WHERE d.customer_id = ec.id AND p.flag = '空压机' AND d.del_flag = '0' AND p.del_flag = '0') AS air_compress_count
FROM bs_end_customer ec
WHERE ec.del_flag = '0'
LIMIT 10;

-- =============================================
-- 执行完成
-- =============================================

