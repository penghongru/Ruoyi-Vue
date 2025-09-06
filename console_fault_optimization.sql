-- 设备告警和故障管理优化SQL脚本
-- 执行日期: 2025-09-06
-- 功能: 为故障管理模块添加必要的索引，提高查询性能

-- 1. 为 bs_fault_bill 表添加索引
-- 设备ID索引（用于查询设备的故障记录）
CREATE INDEX idx_bs_fault_bill_device_id ON bs_fault_bill(device_id);

-- 状态索引（用于查询进行中的故障）
CREATE INDEX idx_bs_fault_bill_status ON bs_fault_bill(status);

-- 设备ID和状态组合索引（用于查询设备的进行中故障）
CREATE INDEX idx_bs_fault_bill_device_status ON bs_fault_bill(device_id, status);

-- 开始时间索引（用于时间范围查询）
CREATE INDEX idx_bs_fault_bill_start_time ON bs_fault_bill(start_time);

-- 结束时间索引（用于时间范围查询）
CREATE INDEX idx_bs_fault_bill_end_time ON bs_fault_bill(end_time);

-- 2. 为 bs_device_alert 表添加索引（如果不存在）
-- 设备ID索引
CREATE INDEX  idx_bs_device_alert_device_id ON bs_device_alert(device_id);

-- 告警时间索引
CREATE INDEX  idx_bs_device_alert_alert_time ON bs_device_alert(alert_time);

-- 告警级别索引
CREATE INDEX  idx_bs_device_alert_level ON bs_device_alert(alert_level);

-- 3. 为 bs_device_alarm 表优化索引（如果需要）
-- 设备ID索引已存在，检查是否需要其他索引
CREATE INDEX  idx_bs_device_alarm_product_property_id ON bs_device_alarm(product_property_id);

-- 4. 为 bs_product_property 表添加索引（如果需要）
-- 产品ID索引
CREATE INDEX  idx_bs_product_property_product_id ON bs_product_property(product_id);

-- 是否告警索引
CREATE INDEX  idx_bs_product_property_is_alarm ON bs_product_property(is_alarm);

-- 5. 故障状态字典数据（如果需要）
-- 插入故障状态字典数据
INSERT IGNORE INTO sys_dict_type (dict_name, dict_type, status, create_by, create_time, remark) 
VALUES ('故障状态', 'fault_status', '0', 'admin', NOW(), '故障管理状态字典');

-- 获取字典类型ID
SET @dict_type_id = (SELECT dict_id FROM sys_dict_type WHERE dict_type = 'fault_status');

-- 插入字典数据
INSERT IGNORE INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark)
VALUES 
(1, '进行中', '进行中', 'fault_status', 'danger', 'danger', 'N', '0', 'admin', NOW(), '故障进行中'),
(2, '已解决', '已解决', 'fault_status', 'success', 'success', 'N', '0', 'admin', NOW(), '故障已解决'),
(3, '已取消', '已取消', 'fault_status', 'info', 'info', 'N', '0', 'admin', NOW(), '故障已取消');

-- 6. 故障类型字典数据
INSERT IGNORE INTO sys_dict_type (dict_name, dict_type, status, create_by, create_time, remark) 
VALUES ('故障类型', 'fault_type', '0', 'admin', NOW(), '故障类型字典');

INSERT IGNORE INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark)
VALUES 
(1, '告警故障', '告警故障', 'fault_type', '', 'default', 'Y', '0', 'admin', NOW(), '由系统告警触发的故障'),
(2, '人工故障', '人工故障', 'fault_type', '', 'default', 'N', '0', 'admin', NOW(), '人工录入的故障'),
(3, '设备故障', '设备故障', 'fault_type', '', 'default', 'N', '0', 'admin', NOW(), '设备硬件故障'),
(4, '通信故障', '通信故障', 'fault_type', '', 'default', 'N', '0', 'admin', NOW(), '设备通信故障');

-- 7. 检查表结构是否需要调整
-- 检查 bs_fault_bill 表是否有必要的字段
-- 如果需要添加字段，可以在这里添加 ALTER TABLE 语句

-- 8. 创建视图（可选）
-- 创建故障统计视图
CREATE OR REPLACE VIEW v_fault_statistics AS
SELECT 
    device_id,
    device_name,
    COUNT(*) as total_faults,
    COUNT(CASE WHEN status = '进行中' THEN 1 END) as active_faults,
    COUNT(CASE WHEN status = '已解决' THEN 1 END) as resolved_faults,
    AVG(CASE WHEN duration IS NOT NULL THEN duration END) as avg_duration,
    MAX(start_time) as last_fault_time
FROM bs_fault_bill 
WHERE del_flag = '0'
GROUP BY device_id, device_name;

-- 9. 性能优化建议
-- 建议定期清理过期的告警缓存数据
-- 建议对历史故障数据进行归档处理
-- 建议监控故障管理单的创建和更新性能

-- 执行完成提示
SELECT '故障管理优化脚本执行完成' as message;
