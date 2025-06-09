UPDATE bs_gateway
SET
    province = SUBSTRING_INDEX(area_data, '/', 1),
    city = SUBSTRING_INDEX(SUBSTRING_INDEX(area_data, '/', 2), '/', -1),
    area = SUBSTRING_INDEX(area_data, '/', -1)
WHERE area_data IS NOT NULL;

select * from bs_device_alert;

select * from bs_device;
select * from bs_gateway;

select * from bs_agent;

select * from bs_material_config;