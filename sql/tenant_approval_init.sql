-- =============================================
-- 租户审批流程数据库初始化脚本
-- 创建日期: 2025-01-14
-- 说明: 基于现有审批中心，为租户创建专用的审批流程表
-- =============================================

-- ----------------------------
-- 1. 租户审批配置表 (基于bs_approval)
-- ----------------------------
DROP TABLE IF EXISTS `bs_tenant_approval`;
CREATE TABLE `bs_tenant_approval` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审批编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审批名称',
  `customer_id` bigint NULL DEFAULT NULL COMMENT '客户编号',
  `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户名称',
  `agent_id` bigint NULL DEFAULT NULL COMMENT '代理商编号',
  `agent_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '代理商名称',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '状态（0禁用 1启用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_customer_id`(`customer_id`) USING BTREE,
  INDEX `idx_agent_id`(`agent_id`) USING BTREE,
  INDEX `idx_code`(`code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '租户审批配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- 2. 租户审批配置步骤表 (基于bs_approval_step，去掉amount字段)
-- ----------------------------
DROP TABLE IF EXISTS `bs_tenant_approval_step`;
CREATE TABLE `bs_tenant_approval_step` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `approval_id` bigint NULL DEFAULT NULL COMMENT '审批配置编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '步骤名称',
  `approval_people_id` bigint NULL DEFAULT NULL COMMENT '审批人员编号',
  `approval_people_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审批人员名称',
  `sort_weight` bigint NULL DEFAULT NULL COMMENT '排序权重',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_approval_id`(`approval_id`) USING BTREE,
  INDEX `idx_approval_people_id`(`approval_people_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '租户审批配置步骤表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- 3. 租户审批单表 (基于bs_approval_order，增加approval_type和be_approval_id字段)
-- ----------------------------
DROP TABLE IF EXISTS `bs_tenant_approval_order`;
CREATE TABLE `bs_tenant_approval_order` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `approval_id` bigint NULL DEFAULT NULL COMMENT '审批配置编号',
  `approval_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审批配置名称',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审核单编号',
  `content` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审批内容',
  `data` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '审批数据',
  `approval_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审批类型（产值记录,物料损耗,设备停机记录,电耗,水耗）',
  `be_approval_id` bigint NULL DEFAULT NULL COMMENT '待审批的数据ID',
  `customer_id` bigint NULL DEFAULT NULL COMMENT '客户编号',
  `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户名称',
  `agent_id` bigint NULL DEFAULT NULL COMMENT '代理商编号',
  `agent_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '代理商名称',
  `status` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审批状态',
  `applier_id` bigint NULL DEFAULT NULL COMMENT '申请人编号',
  `applier_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '申请人名称',
  `apply_time` datetime NULL DEFAULT NULL COMMENT '申请时间',
  `current_process_id` bigint NULL DEFAULT NULL COMMENT '当前流程编号',
  `current_process_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '当前流程名称',
  `current_approval_people_id` bigint NULL DEFAULT NULL COMMENT '当前审批人编号',
  `current_approval_people_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '当前审批人名称',
  `pre_approval_count` int NULL DEFAULT NULL COMMENT '已审批数量',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_approval_id`(`approval_id`) USING BTREE,
  INDEX `idx_customer_id`(`customer_id`) USING BTREE,
  INDEX `idx_agent_id`(`agent_id`) USING BTREE,
  INDEX `idx_approval_type`(`approval_type`) USING BTREE,
  INDEX `idx_be_approval_id`(`be_approval_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_applier_id`(`applier_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '租户审批单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- 4. 租户审批单流程表 (基于bs_approval_order_process，去掉amount字段)
-- ----------------------------
DROP TABLE IF EXISTS `bs_tenant_approval_order_process`;
CREATE TABLE `bs_tenant_approval_order_process` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `approval_order_id` bigint NULL DEFAULT NULL COMMENT '审批单编号',
  `step_id` bigint NULL DEFAULT NULL COMMENT '审批步骤编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '步骤名称',
  `approval_people_id` bigint NULL DEFAULT NULL COMMENT '审批人员编号',
  `approval_people_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审批人员名称',
  `sort_weight` bigint NULL DEFAULT NULL COMMENT '排序权重',
  `status` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审批状态',
  `approval_time` datetime NULL DEFAULT NULL COMMENT '审批时间',
  `approval_opinion` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审批意见',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_approval_order_id`(`approval_order_id`) USING BTREE,
  INDEX `idx_step_id`(`step_id`) USING BTREE,
  INDEX `idx_approval_people_id`(`approval_people_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '租户审批单流程表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- 5. 审批类型字典数据
-- ----------------------------
INSERT INTO sys_dict_type (dict_name, dict_type, status, create_by, create_time, remark) 
VALUES ('租户审批类型', 'tenant_approval_type', '0', 'admin', NOW(), '租户审批流程的审批类型');

INSERT INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark) VALUES
(1, '产值记录', 'production_record', 'tenant_approval_type', '', 'primary', 'N', '0', 'admin', NOW(), '产值记录审批'),
(2, '物料损耗', 'material_cost', 'tenant_approval_type', '', 'success', 'N', '0', 'admin', NOW(), '物料损耗审批'),
(3, '设备停机记录', 'device_downtime', 'tenant_approval_type', '', 'warning', 'N', '0', 'admin', NOW(), '设备停机记录审批'),
(4, '电耗', 'power_consumption', 'tenant_approval_type', '', 'info', 'N', '0', 'admin', NOW(), '电耗审批'),
(5, '水耗', 'water_consumption', 'tenant_approval_type', '', 'default', 'N', '0', 'admin', NOW(), '水耗审批');

-- ----------------------------
-- 6. 审批状态字典数据
-- ----------------------------
INSERT INTO sys_dict_type (dict_name, dict_type, status, create_by, create_time, remark) 
VALUES ('租户审批状态', 'tenant_approval_status', '0', 'admin', NOW(), '租户审批流程的审批状态');

INSERT INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, css_class, list_class, is_default, status, create_by, create_time, remark) VALUES
(1, '待审批', 'pending', 'tenant_approval_status', '', 'warning', 'Y', '0', 'admin', NOW(), '待审批状态'),
(2, '审批中', 'processing', 'tenant_approval_status', '', 'primary', 'N', '0', 'admin', NOW(), '审批中状态'),
(3, '已通过', 'approved', 'tenant_approval_status', '', 'success', 'N', '0', 'admin', NOW(), '审批通过状态'),
(4, '已驳回', 'rejected', 'tenant_approval_status', '', 'danger', 'N', '0', 'admin', NOW(), '审批驳回状态'),
(5, '已撤销', 'cancelled', 'tenant_approval_status', '', 'info', 'N', '0', 'admin', NOW(), '审批撤销状态');
