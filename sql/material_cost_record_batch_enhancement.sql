-- =============================================
-- 物料损耗批量录入功能优化 - 数据库脚本
-- 创建时间: 2025-08-22
-- 说明: 为物料损耗表添加物料ID字段，支持批量录入功能
-- =============================================

-- ----------------------------
-- 1. 为物料损耗表添加物料ID字段
-- ----------------------------
ALTER TABLE `bs_material_cost_record` 
ADD COLUMN `material_id` bigint(20) NULL DEFAULT NULL COMMENT '物料配置ID' AFTER `agent_name`;

-- ----------------------------
-- 2. 添加索引优化查询性能
-- ----------------------------
CREATE INDEX `idx_material_id` ON `bs_material_cost_record` (`material_id`);

-- ----------------------------
-- 3. 更新现有数据的物料ID（根据物料名称匹配）
-- ----------------------------
-- 注意：这个更新语句需要根据实际的物料配置数据进行调整
-- 如果物料名称在物料配置表中存在，则更新对应的material_id
UPDATE `bs_material_cost_record` mcr 
SET `material_id` = (
    SELECT mc.id 
    FROM `bs_material_config` mc 
    WHERE mc.name = mcr.name 
    AND mc.del_flag = '0'
    LIMIT 1
)
WHERE mcr.material_id IS NULL 
AND mcr.name IS NOT NULL
AND EXISTS (
    SELECT 1 
    FROM `bs_material_config` mc 
    WHERE mc.name = mcr.name 
    AND mc.del_flag = '0'
);

-- ----------------------------
-- 4. 数据完整性说明
-- ----------------------------
-- material_id字段为可空字段，兼容现有数据
-- 新增的批量录入功能将同时填充material_id和name字段
-- 单个录入功能保持原有逻辑不变

-- ----------------------------
-- 5. 验证脚本
-- ----------------------------
-- 检查字段是否添加成功
SELECT COLUMN_NAME, DATA_TYPE, IS_NULLABLE, COLUMN_DEFAULT, COLUMN_COMMENT 
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
AND TABLE_NAME = 'bs_material_cost_record' 
AND COLUMN_NAME = 'material_id';

-- 检查索引是否创建成功
SHOW INDEX FROM `bs_material_cost_record` WHERE Key_name = 'idx_material_id';

-- 统计更新的记录数
SELECT 
    COUNT(*) as total_records,
    COUNT(material_id) as records_with_material_id,
    COUNT(*) - COUNT(material_id) as records_without_material_id
FROM `bs_material_cost_record`;

-- ----------------------------
-- 6. 回滚脚本（如需要）
-- ----------------------------
/*
-- 删除索引
DROP INDEX `idx_material_id` ON `bs_material_cost_record`;

-- 删除字段
ALTER TABLE `bs_material_cost_record` DROP COLUMN `material_id`;
*/
