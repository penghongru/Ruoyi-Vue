-- =============================================
-- 客户信息配置表字段修改SQL脚本
-- 执行日期: 2025-01-15
-- 说明: 新增设备利用率标准字段，为后续字段名称修改做准备
-- =============================================

-- 1. 新增设备利用率标准字段
ALTER TABLE `bs_customer_info_config` 
ADD COLUMN `equipment_utilization_stand` DECIMAL(10,2) NULL DEFAULT NULL COMMENT '设备利用率标准' AFTER `metrial_cost_stand`;

-- 2. 验证字段添加成功
SELECT 
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME = 'bs_customer_info_config' 
    AND COLUMN_NAME = 'equipment_utilization_stand';

-- 3. 查看表结构
DESC bs_customer_info_config;

-- 4. 测试数据查询（验证新字段）
SELECT 
    id, 
    code, 
    customer_name, 
    energy_use_stand, 
    metrial_cost_stand, 
    equipment_utilization_stand,
    create_time 
FROM bs_customer_info_config 
LIMIT 5;

-- 5. 可选：为新字段设置一些测试数据（根据实际需要执行）
-- UPDATE bs_customer_info_config SET equipment_utilization_stand = 85.00 WHERE id = 1;

-- =============================================
-- 注意事项：
-- 1. 此脚本只新增字段，不修改现有字段名称和显示标签
-- 2. 字段名称和显示标签的修改将在后续阶段进行
-- 3. 新增字段使用DECIMAL(10,2)类型，与现有标准字段保持一致
-- 4. 字段位置放在metrial_cost_stand之后，保持逻辑顺序
-- =============================================
