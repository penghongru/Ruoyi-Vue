-- 为设备表添加关联设备字段
ALTER TABLE bs_device ADD COLUMN related_meter_id BIGINT(20) COMMENT '关联电表id';
ALTER TABLE bs_device ADD COLUMN related_meter_code VARCHAR(64) COMMENT '关联电表编号';
ALTER TABLE bs_device ADD COLUMN related_dryer_id BIGINT(20) COMMENT '关联干燥机id';
ALTER TABLE bs_device ADD COLUMN related_dryer_code VARCHAR(64) COMMENT '关联干燥机编号';
ALTER TABLE bs_device ADD COLUMN work_pressure_coefficient DECIMAL(10,4) DEFAULT 1.0000 COMMENT '关联工作压力系数';
ALTER TABLE bs_device ADD COLUMN inlet_temp_coefficient DECIMAL(10,4) DEFAULT 1.0000 COMMENT '关联进气温度系数';
ALTER TABLE bs_device ADD COLUMN oil_temp_coefficient DECIMAL(10,4) DEFAULT 1.0000 COMMENT '关联油温系数';
ALTER TABLE bs_device ADD COLUMN is_device_related CHAR(1) DEFAULT '0' COMMENT '是否关联设备(0否 1是)';

-- 添加索引以提高查询性能
CREATE INDEX idx_device_related_meter ON bs_device(related_meter_id);
CREATE INDEX idx_device_related_dryer ON bs_device(related_dryer_id);
CREATE INDEX idx_device_is_related ON bs_device(is_device_related);
