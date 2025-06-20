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
select * from bs_end_customer;

ALTER TABLE `beta-saas`.`bs_end_customer`
    ADD COLUMN `is_bi` varchar(16) default '0' COMMENT '是否纳入BI采集: 0-否 1-是' AFTER `coordinate`;

select * from bs_water_cost;