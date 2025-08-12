-- 测试网关设备归属同步功能的SQL脚本
-- 用于验证修改网关归属时，关联设备的归属是否正确同步

-- 1. 查看测试前的数据状态
-- 查询网关信息
SELECT 
    id, code, name, customer_id, customer_name, agent_id, agent_name
FROM bs_gateway 
WHERE code = 'TEST_GATEWAY_001'
LIMIT 1;

-- 查询该网关下的设备信息
SELECT 
    id, code, name, gateway_id, customer_id, customer_name, agent_id, agent_name
FROM bs_device 
WHERE gateway_id = (SELECT id FROM bs_gateway WHERE code = 'TEST_GATEWAY_001' LIMIT 1);

-- 2. 创建测试数据（如果不存在）
-- 插入测试网关
INSERT IGNORE INTO bs_gateway (
    id, code, name, customer_id, customer_name, agent_id, agent_name,
    create_by, create_time, update_by, update_time
) VALUES (
    999999, 'TEST_GATEWAY_001', '测试网关001', 1, '测试客户A', 1, '测试代理商A',
    'admin', NOW(), 'admin', NOW()
);

-- 插入测试设备
INSERT IGNORE INTO bs_device (
    id, code, name, gateway_id, customer_id, customer_name, agent_id, agent_name,
    create_by, create_time, update_by, update_time
) VALUES 
(999991, 'TEST_DEVICE_001', '测试设备001', 999999, 1, '测试客户A', 1, '测试代理商A', 'admin', NOW(), 'admin', NOW()),
(999992, 'TEST_DEVICE_002', '测试设备002', 999999, 1, '测试客户A', 1, '测试代理商A', 'admin', NOW(), 'admin', NOW()),
(999993, 'TEST_DEVICE_003', '测试设备003', 999999, 1, '测试客户A', 1, '测试代理商A', 'admin', NOW(), 'admin', NOW());

-- 3. 验证测试数据
SELECT '=== 测试数据创建后的状态 ===' as status;

SELECT 
    '网关信息' as type,
    id, code, name, customer_id, customer_name, agent_id, agent_name
FROM bs_gateway 
WHERE id = 999999;

SELECT 
    '设备信息' as type,
    id, code, name, gateway_id, customer_id, customer_name, agent_id, agent_name
FROM bs_device 
WHERE gateway_id = 999999;

-- 4. 模拟修改网关归属（这部分需要通过应用程序接口调用）
-- 注意：直接执行SQL不会触发同步逻辑，需要通过应用程序的API来测试
-- 以下SQL仅用于手动验证批量更新功能

-- 手动测试批量更新设备归属的SQL
UPDATE bs_device 
SET customer_id = 2,
    customer_name = '测试客户B',
    agent_id = 2,
    agent_name = '测试代理商B',
    update_by = 'test',
    update_time = NOW()
WHERE gateway_id = '999999';

-- 5. 验证同步结果
SELECT '=== 手动更新后的状态 ===' as status;

SELECT 
    '网关信息' as type,
    id, code, name, customer_id, customer_name, agent_id, agent_name
FROM bs_gateway 
WHERE id = 999999;

SELECT 
    '设备信息' as type,
    id, code, name, gateway_id, customer_id, customer_name, agent_id, agent_name
FROM bs_device 
WHERE gateway_id = 999999;

-- 6. 清理测试数据
-- DELETE FROM bs_device WHERE id IN (999991, 999992, 999993);
-- DELETE FROM bs_gateway WHERE id = 999999;

-- 测试说明：
-- 1. 运行此脚本创建测试数据
-- 2. 通过前端或API修改网关归属信息（customer_id从1改为2，agent_id从1改为2）
-- 3. 检查设备表中对应设备的归属信息是否自动同步更新
-- 4. 验证完成后可以取消注释最后的清理语句删除测试数据
