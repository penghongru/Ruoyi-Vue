-- 租户审批类型字典配置
-- 添加字典类型
INSERT INTO `sys_dict_type` VALUES (200, '租户审批类型', 'tenant_approval_type', '0', 'admin', NOW(), '', NULL, '租户审批类型列表');

-- 添加字典数据
INSERT INTO `sys_dict_data` VALUES (200, 1, '产值记录', 'production_record', 'tenant_approval_type', NULL, 'primary', 'N', '0', 'admin', NOW(), '', NULL, '产值记录审批');
INSERT INTO `sys_dict_data` VALUES (201, 2, '物料损耗', 'material_loss', 'tenant_approval_type', NULL, 'warning', 'N', '0', 'admin', NOW(), '', NULL, '物料损耗审批');
INSERT INTO `sys_dict_data` VALUES (202, 3, '设备停机', 'device_downtime', 'tenant_approval_type', NULL, 'danger', 'N', '0', 'admin', NOW(), '', NULL, '设备停机记录审批');
INSERT INTO `sys_dict_data` VALUES (203, 4, '电耗记录', 'power_consumption', 'tenant_approval_type', NULL, 'info', 'N', '0', 'admin', NOW(), '', NULL, '电耗记录审批');
INSERT INTO `sys_dict_data` VALUES (204, 5, '水耗记录', 'water_consumption', 'tenant_approval_type', NULL, 'success', 'N', '0', 'admin', NOW(), '', NULL, '水耗记录审批');

-- 添加租户审批状态字典类型
INSERT INTO `sys_dict_type` VALUES (201, '租户审批状态', 'tenant_approval_status', '0', 'admin', NOW(), '', NULL, '租户审批状态列表');

-- 添加租户审批状态字典数据
INSERT INTO `sys_dict_data` VALUES (205, 1, '待审批', 'pending', 'tenant_approval_status', NULL, 'warning', 'N', '0', 'admin', NOW(), '', NULL, '待审批状态');
INSERT INTO `sys_dict_data` VALUES (206, 2, '审批中', 'approving', 'tenant_approval_status', NULL, 'primary', 'N', '0', 'admin', NOW(), '', NULL, '审批中状态');
INSERT INTO `sys_dict_data` VALUES (207, 3, '已通过', 'approved', 'tenant_approval_status', NULL, 'success', 'N', '0', 'admin', NOW(), '', NULL, '审批通过状态');
INSERT INTO `sys_dict_data` VALUES (208, 4, '已拒绝', 'rejected', 'tenant_approval_status', NULL, 'danger', 'N', '0', 'admin', NOW(), '', NULL, '审批拒绝状态');
INSERT INTO `sys_dict_data` VALUES (209, 5, '已撤回', 'withdrawn', 'tenant_approval_status', NULL, 'info', 'N', '0', 'admin', NOW(), '', NULL, '审批撤回状态');
