-- =============================================
-- 为物料损耗记录表添加生产设备关联字段
-- 执行时间: 2025-10-12
-- =============================================

-- ----------------------------
-- 1. 为bs_material_cost_record表添加生产设备关联字段
-- ----------------------------
ALTER TABLE `bs_material_cost_record`
ADD COLUMN `production_device_id` bigint(20) NULL DEFAULT NULL COMMENT '关联生产设备ID' AFTER `reason`,
ADD COLUMN `production_device_name` varchar(128) NULL DEFAULT NULL COMMENT '关联生产设备名称' AFTER `production_device_id`;

-- ----------------------------
-- 2. 添加索引优化查询性能
-- ----------------------------
ALTER TABLE `bs_material_cost_record`
ADD INDEX `idx_production_device_id` (`production_device_id`);

-- ----------------------------
-- 3. 验证字段是否添加成功
-- ----------------------------
SELECT 
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS
WHERE TABLE_SCHEMA = DATABASE()
    AND TABLE_NAME = 'bs_material_cost_record'
    AND COLUMN_NAME IN ('production_device_id', 'production_device_name')
ORDER BY ORDINAL_POSITION;

