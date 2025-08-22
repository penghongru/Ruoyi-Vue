-- =============================================
-- 修复设备停机记录表时间字段类型问题
-- 创建时间: 2025-08-23
-- 说明: 将start_time和end_time字段从DATE类型修改为DATETIME类型
-- =============================================

-- ----------------------------
-- 1. 检查当前字段类型
-- ----------------------------
SELECT 
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME = 'bs_device_stop_record' 
    AND COLUMN_NAME IN ('start_time', 'end_time', 'record_time');

-- ----------------------------
-- 2. 修改字段类型为DATETIME
-- ----------------------------
-- 修改停机开始时间字段类型
ALTER TABLE `bs_device_stop_record` 
MODIFY COLUMN `start_time` DATETIME NULL DEFAULT NULL COMMENT '停机开始时间';

-- 修改停机结束时间字段类型
ALTER TABLE `bs_device_stop_record` 
MODIFY COLUMN `end_time` DATETIME NULL DEFAULT NULL COMMENT '停机结束时间';

-- 确保记录时间字段类型正确（应该是DATE类型）
ALTER TABLE `bs_device_stop_record` 
MODIFY COLUMN `record_time` DATE NULL DEFAULT NULL COMMENT '记录时间';

-- ----------------------------
-- 3. 验证修改结果
-- ----------------------------
SELECT 
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME = 'bs_device_stop_record' 
    AND COLUMN_NAME IN ('start_time', 'end_time', 'record_time');

-- ----------------------------
-- 4. 查看表结构
-- ----------------------------
DESC bs_device_stop_record;

-- ----------------------------
-- 5. 测试数据查询
-- ----------------------------
SELECT 
    id,
    device_name,
    start_time,
    end_time,
    record_time,
    create_time
FROM bs_device_stop_record 
ORDER BY create_time DESC 
LIMIT 5;

-- ----------------------------
-- 6. 说明
-- ----------------------------
/*
修改说明：
1. start_time 字段：从 DATE 修改为 DATETIME，用于存储完整的停机开始时间（包含时分秒）
2. end_time 字段：从 DATE 修改为 DATETIME，用于存储完整的停机结束时间（包含时分秒）
3. record_time 字段：保持 DATE 类型，用于存储记录日期（仅年月日）

这样修改后：
- 前端提交的 "2025-08-23 09:00:00" 格式的时间数据可以正确保存
- 后端返回的数据也会包含完整的时分秒信息
- 统计计算可以精确到秒级别
*/
