-- =============================================
-- 租户审批与基础数据模块集成验证脚本
-- 创建时间: 2025-01-15
-- 说明: 验证审批字段是否正确添加，数据结构是否完整
-- =============================================

-- ----------------------------
-- 1. 验证表结构 - 检查审批字段是否存在
-- ----------------------------

-- 检查物料损耗表
SELECT 
    'bs_material_cost_record' as table_name,
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME = 'bs_material_cost_record' 
    AND COLUMN_NAME IN ('approval_status', 'approval_order_id')
ORDER BY ORDINAL_POSITION;

-- 检查设备停机记录表
SELECT 
    'bs_device_stop_record' as table_name,
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME = 'bs_device_stop_record' 
    AND COLUMN_NAME IN ('approval_status', 'approval_order_id')
ORDER BY ORDINAL_POSITION;

-- 检查电耗表
SELECT 
    'bs_electricity_cost' as table_name,
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME = 'bs_electricity_cost' 
    AND COLUMN_NAME IN ('approval_status', 'approval_order_id')
ORDER BY ORDINAL_POSITION;

-- 检查水耗表
SELECT 
    'bs_water_cost' as table_name,
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME = 'bs_water_cost' 
    AND COLUMN_NAME IN ('approval_status', 'approval_order_id')
ORDER BY ORDINAL_POSITION;

-- 检查产值记录表
SELECT 
    'bs_production_record' as table_name,
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME = 'bs_production_record' 
    AND COLUMN_NAME IN ('approval_status', 'approval_order_id')
ORDER BY ORDINAL_POSITION;

-- ----------------------------
-- 2. 验证索引 - 检查审批相关索引是否创建
-- ----------------------------

-- 检查所有审批相关索引
SELECT 
    TABLE_NAME,
    INDEX_NAME,
    COLUMN_NAME,
    NON_UNIQUE
FROM INFORMATION_SCHEMA.STATISTICS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME IN (
        'bs_material_cost_record', 
        'bs_device_stop_record', 
        'bs_electricity_cost', 
        'bs_water_cost', 
        'bs_production_record'
    )
    AND (INDEX_NAME LIKE '%approval%' OR COLUMN_NAME LIKE '%approval%')
ORDER BY TABLE_NAME, INDEX_NAME;

-- ----------------------------
-- 3. 数据完整性检查
-- ----------------------------

-- 检查现有数据的审批状态分布
SELECT 
    'bs_material_cost_record' as table_name,
    approval_status,
    COUNT(*) as count
FROM bs_material_cost_record 
GROUP BY approval_status
UNION ALL
SELECT 
    'bs_device_stop_record' as table_name,
    approval_status,
    COUNT(*) as count
FROM bs_device_stop_record 
GROUP BY approval_status
UNION ALL
SELECT 
    'bs_electricity_cost' as table_name,
    approval_status,
    COUNT(*) as count
FROM bs_electricity_cost 
GROUP BY approval_status
UNION ALL
SELECT 
    'bs_water_cost' as table_name,
    approval_status,
    COUNT(*) as count
FROM bs_water_cost 
GROUP BY approval_status
UNION ALL
SELECT 
    'bs_production_record' as table_name,
    approval_status,
    COUNT(*) as count
FROM bs_production_record 
GROUP BY approval_status;

-- ----------------------------
-- 4. 审批单关联检查
-- ----------------------------

-- 检查有审批单ID的记录数量
SELECT 
    'bs_material_cost_record' as table_name,
    COUNT(*) as total_records,
    COUNT(approval_order_id) as records_with_approval_order,
    ROUND(COUNT(approval_order_id) * 100.0 / COUNT(*), 2) as percentage
FROM bs_material_cost_record
UNION ALL
SELECT 
    'bs_device_stop_record' as table_name,
    COUNT(*) as total_records,
    COUNT(approval_order_id) as records_with_approval_order,
    ROUND(COUNT(approval_order_id) * 100.0 / COUNT(*), 2) as percentage
FROM bs_device_stop_record
UNION ALL
SELECT 
    'bs_electricity_cost' as table_name,
    COUNT(*) as total_records,
    COUNT(approval_order_id) as records_with_approval_order,
    ROUND(COUNT(approval_order_id) * 100.0 / COUNT(*), 2) as percentage
FROM bs_electricity_cost
UNION ALL
SELECT 
    'bs_water_cost' as table_name,
    COUNT(*) as total_records,
    COUNT(approval_order_id) as records_with_approval_order,
    ROUND(COUNT(approval_order_id) * 100.0 / COUNT(*), 2) as percentage
FROM bs_water_cost
UNION ALL
SELECT 
    'bs_production_record' as table_name,
    COUNT(*) as total_records,
    COUNT(approval_order_id) as records_with_approval_order,
    ROUND(COUNT(approval_order_id) * 100.0 / COUNT(*), 2) as percentage
FROM bs_production_record;

-- ----------------------------
-- 5. 租户审批系统状态检查
-- ----------------------------

-- 检查租户审批配置
SELECT 
    id,
    name,
    type,
    status,
    create_time
FROM bs_tenant_approval 
ORDER BY create_time DESC 
LIMIT 10;

-- 检查最近的审批单
SELECT 
    id,
    approval_id,
    type,
    business_id,
    content,
    status,
    create_time
FROM bs_tenant_approval_order 
ORDER BY create_time DESC 
LIMIT 10;

-- ----------------------------
-- 6. 系统健康检查
-- ----------------------------

-- 检查是否有孤立的审批单（业务记录已删除但审批单还在）
SELECT 
    'material_cost_orphaned' as check_type,
    COUNT(*) as count
FROM bs_tenant_approval_order bao
LEFT JOIN bs_material_cost_record bmcr ON bao.business_id = bmcr.id
WHERE bao.type = '物料损耗' AND bmcr.id IS NULL
UNION ALL
SELECT 
    'device_stop_orphaned' as check_type,
    COUNT(*) as count
FROM bs_tenant_approval_order bao
LEFT JOIN bs_device_stop_record bdsr ON bao.business_id = bdsr.id
WHERE bao.type = '设备停机记录' AND bdsr.id IS NULL
UNION ALL
SELECT 
    'electricity_cost_orphaned' as check_type,
    COUNT(*) as count
FROM bs_tenant_approval_order bao
LEFT JOIN bs_electricity_cost bec ON bao.business_id = bec.id
WHERE bao.type = '电耗' AND bec.id IS NULL
UNION ALL
SELECT 
    'water_cost_orphaned' as check_type,
    COUNT(*) as count
FROM bs_tenant_approval_order bao
LEFT JOIN bs_water_cost bwc ON bao.business_id = bwc.id
WHERE bao.type = '水耗' AND bwc.id IS NULL
UNION ALL
SELECT 
    'production_record_orphaned' as check_type,
    COUNT(*) as count
FROM bs_tenant_approval_order bao
LEFT JOIN bs_production_record bpr ON bao.business_id = bpr.id
WHERE bao.type = '产值记录' AND bpr.id IS NULL;

-- ----------------------------
-- 7. 性能检查
-- ----------------------------

-- 检查大表的记录数量（用于性能评估）
SELECT 
    TABLE_NAME,
    TABLE_ROWS as estimated_rows,
    ROUND(DATA_LENGTH / 1024 / 1024, 2) as data_size_mb,
    ROUND(INDEX_LENGTH / 1024 / 1024, 2) as index_size_mb
FROM INFORMATION_SCHEMA.TABLES 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME IN (
        'bs_material_cost_record', 
        'bs_device_stop_record', 
        'bs_electricity_cost', 
        'bs_water_cost', 
        'bs_production_record',
        'bs_tenant_approval_order'
    )
ORDER BY TABLE_ROWS DESC;

-- ----------------------------
-- 8. 验证结果说明
-- ----------------------------

/*
验证结果说明：

1. 表结构验证：
   - 每个表都应该有 approval_status 和 approval_order_id 字段
   - approval_status 默认值应该是 'pending'
   - approval_order_id 应该允许 NULL

2. 索引验证：
   - 每个表都应该有 idx_approval_status 和 idx_approval_order_id 索引

3. 数据完整性：
   - 新创建的记录应该有 approval_status = 'pending'
   - 审批单关联比例反映了集成的完整性

4. 系统健康：
   - 孤立审批单数量应该为 0
   - 审批配置应该存在且状态正常

5. 性能指标：
   - 关注大表的大小和索引效率
   - 监控查询性能

如果发现问题，请参考测试指南进行排查和修复。
*/
