-- =============================================
-- 设备停机记录批量录入功能优化 - 数据库脚本
-- 创建时间: 2025-08-22
-- 说明: 为设备停机记录表添加设备名称字段，支持批量录入功能
-- =============================================

-- ----------------------------
-- 1. 为设备停机记录表添加设备名称字段
-- ----------------------------
ALTER TABLE `bs_device_stop_record` 
ADD COLUMN `device_name` varchar(128) NULL DEFAULT NULL COMMENT '设备名称' AFTER `device_id`;

-- ----------------------------
-- 2. 添加索引优化查询性能
-- ----------------------------
CREATE INDEX `idx_device_id` ON `bs_device_stop_record` (`device_id`);
CREATE INDEX `idx_device_name` ON `bs_device_stop_record` (`device_name`);

-- ----------------------------
-- 3. 更新现有数据的设备名称（根据设备ID关联）
-- ----------------------------
-- 注意：这个更新语句需要根据实际的设备数据进行调整
-- 如果设备ID在生产设备表中存在，则更新对应的设备名称
UPDATE `bs_device_stop_record` dsr 
SET `device_name` = (
    SELECT pd.name 
    FROM `bs_production_device` pd 
    WHERE pd.id = dsr.device_id 
    AND pd.del_flag = '0'
    LIMIT 1
)
WHERE dsr.device_name IS NULL 
AND dsr.device_id IS NOT NULL
AND EXISTS (
    SELECT 1 
    FROM `bs_production_device` pd 
    WHERE pd.id = dsr.device_id 
    AND pd.del_flag = '0'
);

-- 如果生产设备表中没有找到，尝试从设备管理表中查找
UPDATE `bs_device_stop_record` dsr 
SET `device_name` = (
    SELECT d.name 
    FROM `bs_device` d 
    WHERE d.id = dsr.device_id 
    AND d.del_flag = '0'
    LIMIT 1
)
WHERE dsr.device_name IS NULL 
AND dsr.device_id IS NOT NULL
AND EXISTS (
    SELECT 1 
    FROM `bs_device` d 
    WHERE d.id = dsr.device_id 
    AND d.del_flag = '0'
);

-- ----------------------------
-- 4. 数据完整性说明
-- ----------------------------
-- device_name字段为可空字段，兼容现有数据
-- 新增的批量录入功能将同时填充device_id和device_name字段
-- 单个录入功能保持原有逻辑不变

-- ----------------------------
-- 5. 验证脚本
-- ----------------------------
-- 检查字段是否添加成功
SELECT COLUMN_NAME, DATA_TYPE, IS_NULLABLE, COLUMN_DEFAULT, COLUMN_COMMENT 
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
AND TABLE_NAME = 'bs_device_stop_record' 
AND COLUMN_NAME = 'device_name';

-- 检查索引是否创建成功
SHOW INDEX FROM `bs_device_stop_record` WHERE Key_name IN ('idx_device_id', 'idx_device_name');

-- 统计更新的记录数
SELECT 
    COUNT(*) as total_records,
    COUNT(device_name) as records_with_device_name,
    COUNT(*) - COUNT(device_name) as records_without_device_name
FROM `bs_device_stop_record`;

-- ----------------------------
-- 6. 回滚脚本（如需要）
-- ----------------------------
/*
-- 删除索引
DROP INDEX `idx_device_id` ON `bs_device_stop_record`;
DROP INDEX `idx_device_name` ON `bs_device_stop_record`;

-- 删除字段
ALTER TABLE `bs_device_stop_record` DROP COLUMN `device_name`;
*/
