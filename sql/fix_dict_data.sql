-- =============================================
-- 修复字典数据 - FQC不良和派工审批
-- 创建时间: 2025-09-30
-- 说明: 添加FQC不良到审批类型字典，修正派工审批的拼写，添加通用审批状态字典
-- =============================================

-- ----------------------------
-- 1. 添加FQC不良到租户审批类型字典
-- ----------------------------
-- 检查是否已存在
INSERT INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark)
SELECT 7, 'FQC不良', 'fqc_record', 'tenant_approval_type', '', 'danger', 'N', '0', 'admin', NOW(), 'FQC不良记录审批'
WHERE NOT EXISTS (SELECT 1 FROM sys_dict_data WHERE dict_type = 'tenant_approval_type' AND dict_value = 'fqc_record');

-- ----------------------------
-- 2. 检查并修正派工审批的拼写（如果存在 dispatch_repaire 则更新为 dispatch_repair）
-- ----------------------------
-- 更新错误的拼写
UPDATE sys_dict_data
SET dict_value = 'dispatch_repair',
    update_time = NOW(),
    update_by = 'admin'
WHERE dict_type = 'tenant_approval_type'
  AND dict_value = 'dispatch_repaire';

-- 如果不存在正确的派工审批，则添加
INSERT INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark)
SELECT 6, '派工审批', 'dispatch_repair', 'tenant_approval_type', '', 'warning', 'N', '0', 'admin', NOW(), '派工单审批'
WHERE NOT EXISTS (SELECT 1 FROM sys_dict_data WHERE dict_type = 'tenant_approval_type' AND dict_value = 'dispatch_repair');

-- ----------------------------
-- 3. 添加通用审批状态字典类型（如果不存在）
-- ----------------------------
INSERT INTO sys_dict_type (dict_name, dict_type, status, create_by, create_time, remark)
SELECT '通用审批状态', 'beta_common_approval_status', '0', 'admin', NOW(), '通用审批状态字典'
WHERE NOT EXISTS (SELECT 1 FROM sys_dict_type WHERE dict_type = 'beta_common_approval_status');

-- ----------------------------
-- 4. 添加通用审批状态字典数据
-- ----------------------------
-- 待审批
INSERT INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark)
SELECT 1, '待审批', 'pending', 'beta_common_approval_status', '', 'warning', 'N', '0', 'admin', NOW(), '待审批状态'
WHERE NOT EXISTS (SELECT 1 FROM sys_dict_data WHERE dict_type = 'beta_common_approval_status' AND dict_value = 'pending');

-- 审批中
INSERT INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark)
SELECT 2, '审批中', 'processing', 'beta_common_approval_status', '', 'primary', 'N', '0', 'admin', NOW(), '审批中状态'
WHERE NOT EXISTS (SELECT 1 FROM sys_dict_data WHERE dict_type = 'beta_common_approval_status' AND dict_value = 'processing');

-- 已通过
INSERT INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark)
SELECT 3, '已通过', 'approved', 'beta_common_approval_status', '', 'success', 'N', '0', 'admin', NOW(), '审批通过状态'
WHERE NOT EXISTS (SELECT 1 FROM sys_dict_data WHERE dict_type = 'beta_common_approval_status' AND dict_value = 'approved');

-- 已驳回
INSERT INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark)
SELECT 4, '已驳回', 'rejected', 'beta_common_approval_status', '', 'danger', 'N', '0', 'admin', NOW(), '审批驳回状态'
WHERE NOT EXISTS (SELECT 1 FROM sys_dict_data WHERE dict_type = 'beta_common_approval_status' AND dict_value = 'rejected');

-- 已撤销
INSERT INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark)
SELECT 5, '已撤销', 'cancelled', 'beta_common_approval_status', '', 'info', 'N', '0', 'admin', NOW(), '审批撤销状态'
WHERE NOT EXISTS (SELECT 1 FROM sys_dict_data WHERE dict_type = 'beta_common_approval_status' AND dict_value = 'cancelled');

-- ----------------------------
-- 5. 验证租户审批类型字典数据
-- ----------------------------
SELECT
    dict_sort,
    dict_label,
    dict_value,
    dict_type,
    status,
    remark
FROM sys_dict_data
WHERE dict_type = 'tenant_approval_type'
ORDER BY dict_sort;

-- ----------------------------
-- 6. 验证通用审批状态字典数据
-- ----------------------------
SELECT
    dict_sort,
    dict_label,
    dict_value,
    dict_type,
    css_class,
    list_class,
    status
FROM sys_dict_data
WHERE dict_type = 'beta_common_approval_status'
ORDER BY dict_sort;

-- ----------------------------
-- 预期结果：
--
-- 租户审批类型应该包含：
-- 1. production_record - 产值记录
-- 2. material_cost - 物料损耗
-- 3. device_stop - 设备停机记录
-- 4. electricity_cost - 电耗
-- 5. water_cost - 水耗
-- 6. dispatch_repair - 派工审批
-- 7. fqc_record - FQC不良
--
-- 通用审批状态应该包含：
-- 1. pending - 待审批 (warning)
-- 2. processing - 审批中 (primary)
-- 3. approved - 已通过 (success)
-- 4. rejected - 已驳回 (danger)
-- 5. cancelled - 已撤销 (info)
-- ----------------------------

