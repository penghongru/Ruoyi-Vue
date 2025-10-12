-- =============================================
-- 为 bs_material_cost_record 表添加损耗原因补充说明字段
-- 执行日期: 2025-10-12
-- =============================================

-- 添加损耗原因补充说明字段
ALTER TABLE `bs_material_cost_record`
ADD COLUMN `reason_remark` varchar(500) NULL DEFAULT NULL COMMENT '损耗原因补充说明' AFTER `reason`;

-- 验证字段是否添加成功
SELECT 
    COLUMN_NAME AS '字段名',
    COLUMN_TYPE AS '字段类型',
    IS_NULLABLE AS '是否可空',
    COLUMN_DEFAULT AS '默认值',
    COLUMN_COMMENT AS '字段注释'
FROM 
    INFORMATION_SCHEMA.COLUMNS
WHERE 
    TABLE_SCHEMA = DATABASE()
    AND TABLE_NAME = 'bs_material_cost_record'
    AND COLUMN_NAME = 'reason_remark';

