-- 设备用电类型数据字典配置
-- 执行时间：2025-08-31

-- 插入字典类型
INSERT INTO sys_dict_type (dict_name, dict_type, status, config_type, create_by, create_time, remark) VALUES (
    '设备用电类型',
    'device_electricity_type',
    '0',
    'N',
    'admin',
    NOW(),
    '设备用电类型列表'
);

-- 插入字典数据
INSERT INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark) VALUES (
    0,
    '未配置',
    '-1',
    'device_electricity_type',
    '',
    'info',
    'N',
    '0',
    'admin',
    NOW(),
    '未配置用电类型'
);

INSERT INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark) VALUES (
    1,
    '生活用电',
    '0',
    'device_electricity_type',
    '',
    'success',
    'N',
    '0',
    'admin',
    NOW(),
    '生活用电类型'
);

INSERT INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark) VALUES (
    2,
    '办公用电',
    '1',
    'device_electricity_type',
    '',
    'primary',
    'N',
    '0',
    'admin',
    NOW(),
    '办公用电类型'
);

INSERT INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark) VALUES (
    3,
    '生产用电',
    '2',
    'device_electricity_type',
    '',
    'warning',
    'N',
    '0',
    'admin',
    NOW(),
    '生产用电类型'
);
