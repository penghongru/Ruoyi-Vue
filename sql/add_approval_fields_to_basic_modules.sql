-- =============================================
-- 为基础数据模块添加审批相关字段
-- 创建时间: 2025-01-15
-- 说明: 为物料损耗、设备停机记录、电耗、水耗表添加审批状态和审批单ID字段
-- 执行前请先备份数据库！
-- =============================================

-- ----------------------------
-- 1. 为物料损耗表添加审批字段
-- ----------------------------
ALTER TABLE `bs_material_cost_record` 
ADD COLUMN `approval_status` varchar(32) DEFAULT 'pending' COMMENT '审批状态（pending-待审批,processing-审批中,approved-审批通过,rejected-审批拒绝）' AFTER `day`,
ADD COLUMN `approval_order_id` bigint(20) DEFAULT NULL COMMENT '关联的审批单ID' AFTER `approval_status`;

-- 为物料损耗表添加索引
ALTER TABLE `bs_material_cost_record` 
ADD INDEX `idx_approval_status` (`approval_status`),
ADD INDEX `idx_approval_order_id` (`approval_order_id`);

-- ----------------------------
-- 2. 为设备停机记录表添加审批字段
-- ----------------------------
ALTER TABLE `bs_device_stop_record` 
ADD COLUMN `approval_status` varchar(32) DEFAULT 'pending' COMMENT '审批状态（pending-待审批,processing-审批中,approved-审批通过,rejected-审批拒绝）' AFTER `record_time`,
ADD COLUMN `approval_order_id` bigint(20) DEFAULT NULL COMMENT '关联的审批单ID' AFTER `approval_status`;

-- 为设备停机记录表添加索引
ALTER TABLE `bs_device_stop_record` 
ADD INDEX `idx_approval_status` (`approval_status`),
ADD INDEX `idx_approval_order_id` (`approval_order_id`);

-- ----------------------------
-- 3. 为电耗表添加审批字段
-- ----------------------------
ALTER TABLE `bs_electricity_cost` 
ADD COLUMN `approval_status` varchar(32) DEFAULT 'pending' COMMENT '审批状态（pending-待审批,processing-审批中,approved-审批通过,rejected-审批拒绝）' AFTER `record_day`,
ADD COLUMN `approval_order_id` bigint(20) DEFAULT NULL COMMENT '关联的审批单ID' AFTER `approval_status`;

-- 为电耗表添加索引
ALTER TABLE `bs_electricity_cost` 
ADD INDEX `idx_approval_status` (`approval_status`),
ADD INDEX `idx_approval_order_id` (`approval_order_id`);

-- ----------------------------
-- 4. 为水耗表添加审批字段
-- ----------------------------
ALTER TABLE `bs_water_cost` 
ADD COLUMN `approval_status` varchar(32) DEFAULT 'pending' COMMENT '审批状态（pending-待审批,processing-审批中,approved-审批通过,rejected-审批拒绝）' AFTER `record_day`,
ADD COLUMN `approval_order_id` bigint(20) DEFAULT NULL COMMENT '关联的审批单ID' AFTER `approval_status`;

-- 为水耗表添加索引
ALTER TABLE `bs_water_cost` 
ADD INDEX `idx_approval_status` (`approval_status`),
ADD INDEX `idx_approval_order_id` (`approval_order_id`);

-- ----------------------------
-- 5. 为产值记录表添加审批单ID字段（已有approval_status字段）
-- ----------------------------
ALTER TABLE `bs_production_record` 
ADD COLUMN `approval_order_id` bigint(20) DEFAULT NULL COMMENT '关联的审批单ID' AFTER `approval_status`;

-- 为产值记录表添加索引
ALTER TABLE `bs_production_record` 
ADD INDEX `idx_approval_order_id` (`approval_order_id`);

-- ----------------------------
-- 6. 验证字段添加结果
-- ----------------------------

-- 检查物料损耗表字段
SELECT 
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME = 'bs_material_cost_record' 
    AND COLUMN_NAME IN ('approval_status', 'approval_order_id');

-- 检查设备停机记录表字段
SELECT 
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME = 'bs_device_stop_record' 
    AND COLUMN_NAME IN ('approval_status', 'approval_order_id');

-- 检查电耗表字段
SELECT 
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME = 'bs_electricity_cost' 
    AND COLUMN_NAME IN ('approval_status', 'approval_order_id');

-- 检查水耗表字段
SELECT 
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME = 'bs_water_cost' 
    AND COLUMN_NAME IN ('approval_status', 'approval_order_id');

-- 检查产值记录表字段
SELECT 
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME = 'bs_production_record' 
    AND COLUMN_NAME IN ('approval_status', 'approval_order_id');

-- ----------------------------
-- 7. 说明
-- ----------------------------
/*
字段说明：
1. approval_status: 审批状态字段
   - pending: 待审批（默认状态）
   - processing: 审批中
   - approved: 审批通过
   - rejected: 审批拒绝

2. approval_order_id: 关联的审批单ID
   - 指向 bs_tenant_approval_order 表的主键
   - 用于关联具体的审批单记录

索引说明：
- 为审批状态字段添加索引，提高查询性能
- 为审批单ID字段添加索引，便于关联查询

注意事项：
1. 所有现有数据的 approval_status 将默认设置为 'pending'
2. approval_order_id 默认为 NULL，在创建审批单后会更新
3. 这些字段将在后续的Service层集成中使用
*/
