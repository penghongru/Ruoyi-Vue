-- 更新现有设备的关联状态
-- 当设备有关联电表或干燥机时，自动将 is_device_related 设置为 1

-- 更新有关联设备的记录
UPDATE bs_device 
SET is_device_related = '1'
WHERE (related_meter_id IS NOT NULL 
       OR related_dryer_id IS NOT NULL 
       OR (related_meter_code IS NOT NULL AND related_meter_code != '') 
       OR (related_dryer_code IS NOT NULL AND related_dryer_code != ''))
  AND (is_device_related IS NULL OR is_device_related != '1');

-- 更新没有关联设备的记录
UPDATE bs_device 
SET is_device_related = '0'
WHERE (related_meter_id IS NULL 
       AND related_dryer_id IS NULL 
       AND (related_meter_code IS NULL OR related_meter_code = '') 
       AND (related_dryer_code IS NULL OR related_dryer_code = ''))
  AND (is_device_related IS NULL OR is_device_related != '0');

-- 为有关联设备但系数为空的记录设置默认系数
UPDATE bs_device 
SET work_pressure_coefficient = 1.0000
WHERE is_device_related = '1' 
  AND work_pressure_coefficient IS NULL;

UPDATE bs_device 
SET inlet_temp_coefficient = 1.0000
WHERE is_device_related = '1' 
  AND inlet_temp_coefficient IS NULL;

UPDATE bs_device 
SET oil_temp_coefficient = 1.0000
WHERE is_device_related = '1' 
  AND oil_temp_coefficient IS NULL;

-- 清空没有关联设备的系数字段
UPDATE bs_device 
SET work_pressure_coefficient = NULL,
    inlet_temp_coefficient = NULL,
    oil_temp_coefficient = NULL
WHERE is_device_related = '0' 
  AND (work_pressure_coefficient IS NOT NULL 
       OR inlet_temp_coefficient IS NOT NULL 
       OR oil_temp_coefficient IS NOT NULL);

-- 查询更新结果统计
SELECT 
    is_device_related,
    COUNT(*) as device_count,
    COUNT(CASE WHEN related_meter_id IS NOT NULL THEN 1 END) as has_meter_count,
    COUNT(CASE WHEN related_dryer_id IS NOT NULL THEN 1 END) as has_dryer_count,
    COUNT(CASE WHEN work_pressure_coefficient IS NOT NULL THEN 1 END) as has_pressure_coeff_count,
    COUNT(CASE WHEN inlet_temp_coefficient IS NOT NULL THEN 1 END) as has_temp_coeff_count,
    COUNT(CASE WHEN oil_temp_coefficient IS NOT NULL THEN 1 END) as has_oil_coeff_count
FROM bs_device 
WHERE del_flag = '0'
GROUP BY is_device_related
ORDER BY is_device_related;
