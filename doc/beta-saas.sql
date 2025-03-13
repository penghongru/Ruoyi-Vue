/*
 Navicat Premium Data Transfer

 Source Server         : 贝腾saas-测试
 Source Server Type    : MySQL
 Source Server Version : 50744 (5.7.44-log)
 Source Host           : 47.107.230.14:3306
 Source Schema         : beta-saas

 Target Server Type    : MySQL
 Target Server Version : 50744 (5.7.44-log)
 File Encoding         : 65001

 Date: 19/02/2025 14:58:46
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for bs_agent
-- ----------------------------
DROP TABLE IF EXISTS `bs_agent`;
CREATE TABLE `bs_agent`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户编号',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '代理商编码',
  `phone` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '联系电话',
  `address` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '联系地址',
  `description` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '描述',
  `sales_id` bigint(20) NULL DEFAULT NULL COMMENT '销售人员编号',
  `sales_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '销售人员名称',
  `area_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '运行数据省市区',
  `air_compress_ratio` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '压缩空气名称',
  `coordinate` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '坐标',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代理商表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_agent
-- ----------------------------

-- ----------------------------
-- Table structure for bs_approval
-- ----------------------------
DROP TABLE IF EXISTS `bs_approval`;
CREATE TABLE `bs_approval`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '审批编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '审批名称',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '审批配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_approval
-- ----------------------------

-- ----------------------------
-- Table structure for bs_approval_order
-- ----------------------------
DROP TABLE IF EXISTS `bs_approval_order`;
CREATE TABLE `bs_approval_order`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `approval_id` bigint(20) NOT NULL COMMENT '审批单编号',
  `approval_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '审批单名称',
  `approval_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '审批类型',
  `content` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '审批内容',
  `data` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '审批数据',
  `status` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '审批状态',
  `applier_id` bigint(20) NOT NULL COMMENT '申请人编号',
  `applier_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '申请人名称',
  `current_process_id` bigint(20) NOT NULL COMMENT '当前审批流程编号',
  `current_approval_people_id` bigint(20) NOT NULL COMMENT '当前审批人员编号',
  `current_approval_people_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '当前审批人员名称',
  `pre_approval_count` int(11) NULL DEFAULT 0 COMMENT '待审批人数',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '审批单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_approval_order
-- ----------------------------

-- ----------------------------
-- Table structure for bs_approval_order_process
-- ----------------------------
DROP TABLE IF EXISTS `bs_approval_order_process`;
CREATE TABLE `bs_approval_order_process`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `approval_order_id` bigint(20) NOT NULL COMMENT '审批单编号',
  `step_id` bigint(20) NOT NULL COMMENT '审批步骤编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '步骤名称',
  `amount` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '审批金额',
  `approval_people_id` bigint(20) NOT NULL COMMENT '审批人员编号',
  `approval_people_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '审批人员名称',
  `status` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '审批状态',
  `approval_date` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '审批时间',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '审批单流程表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_approval_order_process
-- ----------------------------

-- ----------------------------
-- Table structure for bs_approval_step
-- ----------------------------
DROP TABLE IF EXISTS `bs_approval_step`;
CREATE TABLE `bs_approval_step`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `approval_id` bigint(20) NOT NULL COMMENT '审批配置编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '步骤名称',
  `amount` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '审批金额',
  `approval_people_id` bigint(20) NOT NULL COMMENT '审批人员编号',
  `approval_people_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '审批人员名称',
  `sort_weight` int(11) NULL DEFAULT 0 COMMENT '排序',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '审批配置步骤表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_approval_step
-- ----------------------------

-- ----------------------------
-- Table structure for bs_device
-- ----------------------------
DROP TABLE IF EXISTS `bs_device`;
CREATE TABLE `bs_device`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备名称',
  `display_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '显示名称',
  `nameplate` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '铭牌型号',
  `root_company_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '总公司名称',
  `model` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备型号',
  `hardware_id` bigint(20) NOT NULL COMMENT '硬件编号',
  `hardware_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '硬件名称',
  `gateway_id` bigint(20) NOT NULL COMMENT '网关编号',
  `gateway_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '网关名称',
  `customer_id` bigint(20) NOT NULL COMMENT '客户编号',
  `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户名称',
  `industry` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '行业',
  `agent_id` bigint(20) NOT NULL COMMENT '代理商编号',
  `agent_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '代理商名称',
  `project_id` bigint(20) NOT NULL COMMENT '项目编号',
  `project_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '项目名称',
  `charger_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '负责人名称',
  `charger_phone` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '负责人电话',
  `description` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备描述',
  `cmd_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '485编号',
  `replace_date` datetime NOT NULL COMMENT '更换日期',
  `replace_company` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '更换单位',
  `replacer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '更换人',
  `replacer_phone` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '更换人电话',
  `device_img` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备图片',
  `rate_flow` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '额定流量',
  `area_data` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '省市区',
  `coordinate` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '坐标',
  `detail_address` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '详细地址',
  `sales_id` bigint(20) NOT NULL COMMENT '销售员编号',
  `sales_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '销售员名称',
  `sales_phone` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '销售员电话',
  `sales_order_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '销售订单编号',
  `sales_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '销售类型',
  `read_date` datetime NULL DEFAULT NULL COMMENT '读取日期',
  `active_date` datetime NULL DEFAULT NULL COMMENT '激活日期',
  `sales_date` datetime NULL DEFAULT NULL COMMENT '销售日期',
  `status` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '状态',
  `is_test` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否测试',
  `is_alarm` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否报警',
  `is_maintain` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否保养中',
  `is_fix` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否维修中',
  `is_pressure_point` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否显示压力露点',
  `is_pressure_diff` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否显示压差',
  `is_gas_regenerate` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否显示再生气耗',
  `is_total_power_cost` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否总耗统计',
  `is_total_flow` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否总流量统计',
  `is_air_power_cost` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否空压机电耗统计',
  `is_dryer_flow` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否干燥机电耗统计',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '设备表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_device
-- ----------------------------

-- ----------------------------
-- Table structure for bs_employee
-- ----------------------------
DROP TABLE IF EXISTS `bs_employee`;
CREATE TABLE `bs_employee`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户编号',
  `parent_id` bigint(20) NULL DEFAULT NULL COMMENT '上级编号',
  `description` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '描述',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '员工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_employee
-- ----------------------------

-- ----------------------------
-- Table structure for bs_end_customer
-- ----------------------------
DROP TABLE IF EXISTS `bs_end_customer`;
CREATE TABLE `bs_end_customer`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户编号',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '客户编码',
  `address` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '联系地址',
  `description` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '描述',
  `sales_id` bigint(20) NULL DEFAULT NULL COMMENT '销售人员编号',
  `sales_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '销售人员名称',
  `agent_id` bigint(20) NULL DEFAULT NULL COMMENT '代理商编号',
  `agent_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '代理商名称',
  `level` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '客户级别',
  `flag` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '客户标识',
  `config_img` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '组态图片',
  `config_link` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '组态链接',
  `industry_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '行业类型',
  `coordinate` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '坐标',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '终端客户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_end_customer
-- ----------------------------

-- ----------------------------
-- Table structure for bs_engineer_after_sale
-- ----------------------------
DROP TABLE IF EXISTS `bs_engineer_after_sale`;
CREATE TABLE `bs_engineer_after_sale`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户编号',
  `wx_public_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '公众号id',
  `address` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '居住地址',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '售后工程师表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_engineer_after_sale
-- ----------------------------

-- ----------------------------
-- Table structure for bs_engineer_repair
-- ----------------------------
DROP TABLE IF EXISTS `bs_engineer_repair`;
CREATE TABLE `bs_engineer_repair`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户编号',
  `wx_public_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '公众号id',
  `address` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '居住地址',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '维修工程师表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_engineer_repair
-- ----------------------------

-- ----------------------------
-- Table structure for bs_fault_bill
-- ----------------------------
DROP TABLE IF EXISTS `bs_fault_bill`;
CREATE TABLE `bs_fault_bill`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `device_id` bigint(20) NOT NULL COMMENT '设备编号',
  `device_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备名称',
  `agent_id` bigint(20) NOT NULL COMMENT '代理商编号',
  `agent_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '代理商名称',
  `customer_id` bigint(20) NOT NULL COMMENT '客户编号',
  `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户名称',
  `project_id` bigint(20) NOT NULL COMMENT '项目编号',
  `project_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '项目名称',
  `description` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '故障描述',
  `status` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '故障状态',
  `start_time` datetime NOT NULL COMMENT '故障开始时间',
  `end_time` datetime NOT NULL COMMENT '故障结束时间',
  `duration` bigint(20) NOT NULL COMMENT '故障持续时间',
  `type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '故障类型',
  `fault_img` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '故障图片',
  `fix_id` bigint(20) NOT NULL COMMENT '维修单编号',
  `fix_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '维修单号',
  `fix_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '维修类型',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '故障表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_fault_bill
-- ----------------------------

-- ----------------------------
-- Table structure for bs_feedback
-- ----------------------------
DROP TABLE IF EXISTS `bs_feedback`;
CREATE TABLE `bs_feedback`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `customer_id` bigint(20) NOT NULL COMMENT '客户编号',
  `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户名称',
  `type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '反馈类型',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '反馈内容',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '反馈表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_feedback
-- ----------------------------

-- ----------------------------
-- Table structure for bs_gateway
-- ----------------------------
DROP TABLE IF EXISTS `bs_gateway`;
CREATE TABLE `bs_gateway`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '网关编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '网关名称',
  `customer_id` bigint(20) NOT NULL COMMENT '客户编号',
  `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户名称',
  `agent_id` bigint(20) NOT NULL COMMENT '代理商编号',
  `agent_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '代理商名称',
  `project_id` bigint(20) NOT NULL COMMENT '项目编号',
  `project_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '项目名称',
  `is_test` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否测试',
  `read_interval` int(11) NOT NULL COMMENT '读取间隔(s)',
  `description` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '网关描述',
  `gateway_img` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '网关图片',
  `area_data` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '省市区',
  `coordinate` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '坐标',
  `street` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '街道',
  `community` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '社区',
  `end_community` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '小区',
  `detail_address` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '详细地址',
  `ccid` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'CCID',
  `card_number` int(11) NOT NULL COMMENT '物联网卡号',
  `combo` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物联网卡套餐',
  `used_traffic` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '已用流量',
  `card_open_date` datetime NOT NULL COMMENT '物联网卡开卡时间',
  `card_expire_date` datetime NOT NULL COMMENT '物联网卡到期时间',
  `card_status` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物联网卡状态',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '网关表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_gateway
-- ----------------------------

-- ----------------------------
-- Table structure for bs_gateway_device
-- ----------------------------
DROP TABLE IF EXISTS `bs_gateway_device`;
CREATE TABLE `bs_gateway_device`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `gateway_id` bigint(20) NOT NULL COMMENT '网关编号',
  `subnet_coed` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '子网关编号',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备名称',
  `hardware_id` bigint(20) NOT NULL COMMENT '硬件编号',
  `hardware_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '硬件名称',
  `model_id` bigint(20) NOT NULL COMMENT '型号编号',
  `model_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '型号名称',
  `is_test` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否测试',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '网关设备表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_gateway_device
-- ----------------------------

-- ----------------------------
-- Table structure for bs_hardware
-- ----------------------------
DROP TABLE IF EXISTS `bs_hardware`;
CREATE TABLE `bs_hardware`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '硬件编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '硬件名称',
  `product_id` bigint(20) NOT NULL COMMENT '产品编号',
  `product_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品名称',
  `factory_id` bigint(20) NOT NULL COMMENT '厂商编号',
  `factory_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '厂商名称',
  `description` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '硬件描述',
  `hardware_img` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '硬件图片',
  `online_img` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '在线图片',
  `offline_img` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '离线图片',
  `alarm_img` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报警图片',
  `running_img` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '运行图片',
  `read_command` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '读取命令',
  `check_method` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '校验方式',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '硬件表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_hardware
-- ----------------------------

-- ----------------------------
-- Table structure for bs_hardware_property
-- ----------------------------
DROP TABLE IF EXISTS `bs_hardware_property`;
CREATE TABLE `bs_hardware_property`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `hardware_id` bigint(20) NOT NULL COMMENT '硬件编号',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '属性编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '属性名称',
  `unit` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '属性单位',
  `instruct_num` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '指令序号',
  `read_location` int(11) NOT NULL COMMENT '读取位置',
  `read_length` int(11) NOT NULL COMMENT '读取长度',
  `expand_factor` double NOT NULL COMMENT '扩大系数',
  `is_little_end` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否小端',
  `type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '数据类型',
  `serial_number` int(11) NOT NULL COMMENT '数据序号',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '硬件属性表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_hardware_property
-- ----------------------------

-- ----------------------------
-- Table structure for bs_knowledge
-- ----------------------------
DROP TABLE IF EXISTS `bs_knowledge`;
CREATE TABLE `bs_knowledge`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '文件名称',
  `type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '文件类型',
  `file_path` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '文件路径',
  `description` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '描述',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '知识库表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_knowledge
-- ----------------------------

-- ----------------------------
-- Table structure for bs_product
-- ----------------------------
DROP TABLE IF EXISTS `bs_product`;
CREATE TABLE `bs_product`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品名称',
  `flag` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品标识',
  `description` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品描述',
  `product_img` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品图片',
  `online_img` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '在线图片',
  `offline_img` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '离线图片',
  `alarm_img` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报警图片',
  `running_img` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '运行图片',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '产品表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_product
-- ----------------------------

-- ----------------------------
-- Table structure for bs_product_alarm
-- ----------------------------
DROP TABLE IF EXISTS `bs_product_alarm`;
CREATE TABLE `bs_product_alarm`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `product_id` bigint(20) NOT NULL COMMENT '产品编号',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报警编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报警名称',
  `alarm_1` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '1级报警值',
  `alarm_2` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '2级报警值',
  `alarm_3` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '3级报警值',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '产品报警表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_product_alarm
-- ----------------------------

-- ----------------------------
-- Table structure for bs_product_fit
-- ----------------------------
DROP TABLE IF EXISTS `bs_product_fit`;
CREATE TABLE `bs_product_fit`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `product_id` bigint(20) NOT NULL COMMENT '产品编号',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '配件编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '配件名称',
  `price` decimal(10, 2) NOT NULL COMMENT '配件价格',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '产品配件表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_product_fit
-- ----------------------------

-- ----------------------------
-- Table structure for bs_product_model
-- ----------------------------
DROP TABLE IF EXISTS `bs_product_model`;
CREATE TABLE `bs_product_model`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `product_id` bigint(20) NOT NULL COMMENT '产品编号',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备型号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '型号名称',
  `description` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '型号描述',
  `type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '型号类型',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '产品型号表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_product_model
-- ----------------------------

-- ----------------------------
-- Table structure for bs_product_monitor
-- ----------------------------
DROP TABLE IF EXISTS `bs_product_monitor`;
CREATE TABLE `bs_product_monitor`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `customer_id` bigint(20) NOT NULL COMMENT '客户编号',
  `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户名称',
  `production_date` datetime NOT NULL COMMENT '生产日期',
  `product_id` bigint(20) NOT NULL COMMENT '产品编号',
  `product_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品名称',
  `product_unit` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品单位',
  `qualified_count` int(11) NOT NULL COMMENT '合格数量',
  `unqualified_count` int(11) NOT NULL COMMENT '不合格数量',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '生产管理表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_product_monitor
-- ----------------------------

-- ----------------------------
-- Table structure for bs_product_property
-- ----------------------------
DROP TABLE IF EXISTS `bs_product_property`;
CREATE TABLE `bs_product_property`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `product_id` bigint(20) NOT NULL COMMENT '产品编号',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '属性编号',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '属性名称',
  `unit` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '属性单位',
  `max` int(11) NOT NULL COMMENT '最大值',
  `min` int(11) NOT NULL COMMENT '最小值',
  `icon` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '属性图标',
  `gro` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '属性分组',
  `type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '属性类型',
  `is_accumulate` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否累计',
  `is_show` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否显示',
  `is_chart` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否图表',
  `is_setter` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否设置值',
  `is_group` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否组态显示',
  `is_alarm` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否报警',
  `alarm_1` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '1级报警值',
  `alarm_2` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '2级报警值',
  `alarm_3` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '3级报警值',
  `error_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '报警标识',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '产品属性表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_product_property
-- ----------------------------

-- ----------------------------
-- Table structure for bs_revisit_bill
-- ----------------------------
DROP TABLE IF EXISTS `bs_revisit_bill`;
CREATE TABLE `bs_revisit_bill`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `customer_id` bigint(20) NOT NULL COMMENT '客户编号',
  `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户名称',
  `visitor_id` bigint(20) NOT NULL COMMENT '回访人编号',
  `visitor_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '回访人名称',
  `contact` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '联系方式',
  `type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '回访巡检',
  `visit_method` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '回访方式',
  `description` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '回访描述',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '回访巡检保养表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_revisit_bill
-- ----------------------------

-- ----------------------------
-- Table structure for bs_sales
-- ----------------------------
DROP TABLE IF EXISTS `bs_sales`;
CREATE TABLE `bs_sales`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户编号',
  `wx_public_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '公众号id',
  `address` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '居住地址',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '销售人员表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_sales
-- ----------------------------

-- ----------------------------
-- Table structure for bs_sequence_apply
-- ----------------------------
DROP TABLE IF EXISTS `bs_sequence_apply`;
CREATE TABLE `bs_sequence_apply`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '申请单号',
  `customer_id` bigint(20) NOT NULL COMMENT '客户编号',
  `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户名称',
  `device_id` bigint(20) NOT NULL COMMENT '设备编号',
  `device_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备名称',
  `identify_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '识别号',
  `sequence_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '序列号',
  `status` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '状态',
  `reply_date` datetime NULL DEFAULT NULL COMMENT '回复时间',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '序列申请表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_sequence_apply
-- ----------------------------

-- ----------------------------
-- Table structure for bs_statistic_air_compress
-- ----------------------------
DROP TABLE IF EXISTS `bs_statistic_air_compress`;
CREATE TABLE `bs_statistic_air_compress`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `statistic_date` datetime NOT NULL COMMENT '统计日期',
  `agent_id` bigint(20) NOT NULL COMMENT '代理商编号',
  `agent_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '代理商名称',
  `customer_id` bigint(20) NOT NULL COMMENT '客户编号',
  `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户名称',
  `device_id` bigint(20) NOT NULL COMMENT '设备编号',
  `device_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备名称',
  `pdp_max` decimal(10, 2) NOT NULL COMMENT 'PDP露点峰值',
  `pdp_min` decimal(10, 2) NOT NULL COMMENT 'PDP露点低值',
  `pdp_avg` decimal(10, 2) NOT NULL COMMENT 'PDP露点平均值',
  `flow_max` decimal(10, 2) NOT NULL COMMENT '流量峰值',
  `flow_min` decimal(10, 2) NOT NULL COMMENT '最小流量低值',
  `flow_avg` decimal(10, 2) NOT NULL COMMENT '流量平均值',
  `flow_total` decimal(10, 2) NOT NULL COMMENT '流量总量',
  `power_max` decimal(10, 2) NOT NULL COMMENT '用电量峰值',
  `power_min` decimal(10, 2) NOT NULL COMMENT '用电量低值',
  `power_avg` decimal(10, 2) NOT NULL COMMENT '用电量平均值',
  `power_total` decimal(10, 2) NOT NULL COMMENT '用电总量',
  `in_air_temp_max` decimal(10, 2) NOT NULL COMMENT '进气温度峰值',
  `in_air_temp_min` decimal(10, 2) NOT NULL COMMENT '进气温度低值',
  `in_air_temp_avg` decimal(10, 2) NOT NULL COMMENT '进气温度平均值',
  `work_pressure` decimal(10, 2) NOT NULL COMMENT '工作压力',
  `work_pressure_max` decimal(10, 2) NOT NULL COMMENT '工作压力峰值',
  `work_pressure_min` decimal(10, 2) NOT NULL COMMENT '工作压力低值',
  `work_pressure_avg` decimal(10, 2) NOT NULL COMMENT '工作压力平均值',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '压缩空气能耗及质量统计表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_statistic_air_compress
-- ----------------------------

-- ----------------------------
-- Table structure for bs_statistic_device_status
-- ----------------------------
DROP TABLE IF EXISTS `bs_statistic_device_status`;
CREATE TABLE `bs_statistic_device_status`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `statistic_date` datetime NOT NULL COMMENT '统计日期',
  `agent_id` bigint(20) NOT NULL COMMENT '代理商编号',
  `agent_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '代理商名称',
  `customer_id` bigint(20) NOT NULL COMMENT '客户编号',
  `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户名称',
  `device_id` bigint(20) NOT NULL COMMENT '设备编号',
  `device_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备名称',
  `gas_use` decimal(10, 2) NOT NULL COMMENT '用气量',
  `power_use` decimal(10, 2) NOT NULL COMMENT '用电量',
  `running_time` decimal(10, 2) NOT NULL COMMENT '运行时长',
  `idle_time` decimal(10, 2) NOT NULL COMMENT '空闲时长',
  `fault_time` decimal(10, 2) NOT NULL COMMENT '故障时长',
  `offline_time` decimal(10, 2) NOT NULL COMMENT '离线时长',
  `temp_1_time` decimal(10, 2) NOT NULL COMMENT '温度-80℃到-70℃时长',
  `temp_2_time` decimal(10, 2) NOT NULL COMMENT '温度-70℃到-40℃时长',
  `temp_3_time` decimal(10, 2) NOT NULL COMMENT '温度-40℃到-20℃时长',
  `temp_4_time` decimal(10, 2) NOT NULL COMMENT '温度-20℃到0℃时长',
  `temp_5_time` decimal(10, 2) NOT NULL COMMENT '温度0℃到10℃时长',
  `temp_6_time` decimal(10, 2) NOT NULL COMMENT '温度大于10℃时长',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '设备状态统计表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_statistic_device_status
-- ----------------------------

-- ----------------------------
-- Table structure for bs_statistic_sales_trend
-- ----------------------------
DROP TABLE IF EXISTS `bs_statistic_sales_trend`;
CREATE TABLE `bs_statistic_sales_trend`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '销售单号',
  `device_id` bigint(20) NOT NULL COMMENT '设备编号',
  `device_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备名称',
  `device_model` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备型号',
  `device_address` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备地址',
  `sales_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '销售类型',
  `sales_id` bigint(20) NOT NULL COMMENT '销售人员编号',
  `sales_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '销售人员名称',
  `sales_amount` decimal(10, 2) NOT NULL COMMENT '销售金额',
  `device_charger` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备负责人',
  `sales_date` datetime NULL DEFAULT NULL COMMENT '销售时间',
  `agent_id` bigint(20) NOT NULL COMMENT '代理商编号',
  `agent_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '代理商名称',
  `customer_id` bigint(20) NOT NULL COMMENT '客户编号',
  `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户名称',
  `root_company_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '总公司名称',
  `industry_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '行业类型',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '销售趋势统计表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bs_statistic_sales_trend
-- ----------------------------

-- ----------------------------
-- Table structure for gen_table
-- ----------------------------
DROP TABLE IF EXISTS `gen_table`;
CREATE TABLE `gen_table`  (
  `table_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '表名称',
  `table_comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '表描述',
  `sub_table_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '关联子表的表名',
  `sub_table_fk_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '子表关联的外键名',
  `class_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '实体类名称',
  `tpl_category` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'crud' COMMENT '使用的模板（crud单表操作 tree树表操作）',
  `tpl_web_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '前端模板类型（element-ui模版 element-plus模版）',
  `package_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生成包路径',
  `module_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生成模块名',
  `business_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生成业务名',
  `function_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生成功能名',
  `function_author` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生成功能作者',
  `gen_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '生成代码方式（0zip压缩包 1自定义路径）',
  `gen_path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '/' COMMENT '生成路径（不填默认项目路径）',
  `options` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '其它生成选项',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`table_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 31 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gen_table
-- ----------------------------
INSERT INTO `gen_table` VALUES (1, 'bs_agent', '代理商表', NULL, NULL, 'BsAgent', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'agent', '代理商', 'hongru', '0', '/', '{\"parentMenuId\":\"2005\"}', 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:20:45', NULL);
INSERT INTO `gen_table` VALUES (2, 'bs_employee', '员工表', NULL, NULL, 'BsEmployee', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'employee', '员工', 'hongru', '0', '/', '{\"parentMenuId\":2005}', 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:37:18', NULL);
INSERT INTO `gen_table` VALUES (3, 'bs_end_customer', '终端客户表', NULL, NULL, 'BsEndCustomer', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'end_customer', '终端客户', 'hongru', '0', '/', '{\"parentMenuId\":2005}', 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06', NULL);
INSERT INTO `gen_table` VALUES (4, 'bs_engineer_after_sale', '售后工程师表', NULL, NULL, 'BsEngineerAfterSale', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'after_sale', '售后工程师', 'hongru', '0', '/', '{\"parentMenuId\":2005}', 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:45', NULL);
INSERT INTO `gen_table` VALUES (5, 'bs_engineer_repair', '维修工程师表', NULL, NULL, 'BsEngineerRepair', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'engineer_repair', '维修工程师', 'hongru', '0', '/', '{\"parentMenuId\":2005}', 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:28', NULL);
INSERT INTO `gen_table` VALUES (6, 'bs_sales', '销售人员表', NULL, NULL, 'BsSales', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'sales', '销售人员', 'hongru', '0', '/', '{\"parentMenuId\":2005}', 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:41', NULL);
INSERT INTO `gen_table` VALUES (8, 'bs_knowledge', '知识库表', NULL, NULL, 'BsKnowledge', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'knowledge', '知识库', 'hongru', '0', '/', '{\"parentMenuId\":3}', 'admin', '2025-02-18 05:06:47', '', '2025-02-18 05:07:54', NULL);
INSERT INTO `gen_table` VALUES (9, 'bs_approval', '审批配置表', 'bs_approval_step', 'approval_id', 'BsApproval', 'sub', 'element-ui', 'com.ruoyi.business', 'business', 'approval', '审批配置', 'hongru', '0', '/', '{\"parentMenuId\":\"2000\"}', 'admin', '2025-02-18 05:17:03', '', '2025-02-18 05:17:59', NULL);
INSERT INTO `gen_table` VALUES (10, 'bs_approval_step', '审批配置步骤表', NULL, NULL, 'BsApprovalStep', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'approval_step', '审批配置步骤', 'hongru', '0', '/', '{}', 'admin', '2025-02-18 05:17:03', '', '2025-02-18 05:17:23', NULL);
INSERT INTO `gen_table` VALUES (11, 'bs_approval_order', '审批单表', NULL, NULL, 'BsApprovalOrder', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'approval_order', '审批单', 'hongru', '0', '/', '{\"parentMenuId\":2000}', 'admin', '2025-02-18 05:33:02', '', '2025-02-18 05:34:13', NULL);
INSERT INTO `gen_table` VALUES (12, 'bs_approval_order_process', '审批单流程表', NULL, NULL, 'BsApprovalOrderProcess', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'approval_order_process', '审批单流程', 'hongru', '0', '/', '{}', 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:33:18', NULL);
INSERT INTO `gen_table` VALUES (13, 'bs_revisit_bill', '回访巡检保养表', NULL, NULL, 'BsRevisitBill', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'revisit', '回访巡检保养', 'hongru', '0', '/', '{\"parentMenuId\":2003}', 'admin', '2025-02-18 05:50:27', '', '2025-02-18 05:51:12', NULL);
INSERT INTO `gen_table` VALUES (14, 'bs_product_monitor', '生产管理表', NULL, NULL, 'BsProductMonitor', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'product_monitor', '生产管理', 'hongru', '0', '/', '{\"parentMenuId\":2066}', 'admin', '2025-02-18 08:29:00', '', '2025-02-18 08:32:45', NULL);
INSERT INTO `gen_table` VALUES (15, 'bs_product', '产品表', NULL, NULL, 'BsProduct', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'product', '产品', 'hongru', '0', '/', '{\"parentMenuId\":\"2001\"}', 'admin', '2025-02-18 08:53:06', '', '2025-02-18 09:17:22', NULL);
INSERT INTO `gen_table` VALUES (16, 'bs_product_alarm', '产品报警表', NULL, NULL, 'BsProductAlarm', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'product_alarm', '产品报警', 'hongru', '0', '/', '{}', 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:21', NULL);
INSERT INTO `gen_table` VALUES (17, 'bs_product_fit', '产品配件表', NULL, NULL, 'BsProductFit', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'product_fit', '产品配件', 'hongru', '0', '/', '{}', 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:11', NULL);
INSERT INTO `gen_table` VALUES (18, 'bs_product_model', '产品型号表', NULL, NULL, 'BsProductModel', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'product_model', '产品型号', 'hongru', '0', '/', '{}', 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:55:58', NULL);
INSERT INTO `gen_table` VALUES (19, 'bs_product_property', '产品属性表', NULL, NULL, 'BsProductProperty', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'product_property', '产品属性', 'hongru', '0', '/', '{}', 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33', NULL);
INSERT INTO `gen_table` VALUES (20, 'bs_hardware', '硬件表', 'bs_hardware_property', 'hardware_id', 'BsHardware', 'sub', 'element-ui', 'com.ruoyi.business', 'business', 'hardware', '硬件管理', 'hongru', '0', '/', '{\"parentMenuId\":2001}', 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14', NULL);
INSERT INTO `gen_table` VALUES (21, 'bs_hardware_property', '硬件属性表', NULL, NULL, 'BsHardwareProperty', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'hardware_property', '硬件属性', 'hongru', '0', '/', '{}', 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:36:01', NULL);
INSERT INTO `gen_table` VALUES (22, 'bs_gateway', '网关表', 'bs_gateway_device', 'gateway_id', 'BsGateway', 'sub', 'element-ui', 'com.ruoyi.business', 'business', 'gateway', '网关管理', 'hongru', '0', '/', '{\"parentMenuId\":\"2001\"}', 'admin', '2025-02-18 09:51:34', '', '2025-02-18 09:55:18', NULL);
INSERT INTO `gen_table` VALUES (23, 'bs_gateway_device', '网关设备表', NULL, NULL, 'BsGatewayDevice', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'gateway_device', '网关设备', 'hongru', '0', '/', '{}', 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:51:57', NULL);
INSERT INTO `gen_table` VALUES (24, 'bs_device', '设备表', NULL, NULL, 'BsDevice', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'device', '设备管理', 'hongru', '0', '/', '{\"parentMenuId\":\"2001\"}', 'admin', '2025-02-19 05:26:12', '', '2025-02-19 05:36:56', NULL);
INSERT INTO `gen_table` VALUES (25, 'bs_fault_bill', '故障表', NULL, NULL, 'BsFaultBill', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'fault_bill', '故障管理', 'hongru', '0', '/', '{\"parentMenuId\":\"2003\"}', 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:04', NULL);
INSERT INTO `gen_table` VALUES (26, 'bs_feedback', '反馈表', NULL, NULL, 'BsFeedback', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'feedback', '反馈评价管理', 'hongru', '0', '/', '{\"parentMenuId\":2003}', 'admin', '2025-02-19 07:29:55', '', '2025-02-19 07:31:09', NULL);
INSERT INTO `gen_table` VALUES (27, 'bs_sequence_apply', '序列申请表', NULL, NULL, 'BsSequenceApply', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'sequence_apply', '序列号申请', 'hongru', '0', '/', '{\"parentMenuId\":\"2003\"}', 'admin', '2025-02-19 07:39:37', '', '2025-02-19 07:41:59', NULL);
INSERT INTO `gen_table` VALUES (28, 'bs_statistic_sales_trend', '销售趋势统计表', NULL, NULL, 'BsStatisticSalesTrend', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'statistic_sales_trend', '销售趋势统计报表', 'hongru', '0', '/', '{\"parentMenuId\":\"2004\"}', 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:33', NULL);
INSERT INTO `gen_table` VALUES (29, 'bs_statistic_device_status', '设备状态统计表', NULL, NULL, 'BsStatisticDeviceStatus', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'statistic_device_status', '设备状态统计报表', 'hongru', '0', '/', '{\"parentMenuId\":2004}', 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:39', NULL);
INSERT INTO `gen_table` VALUES (30, 'bs_statistic_air_compress', '压缩空气能耗及质量统计表', NULL, NULL, 'BsStatisticAirCompress', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'statistic_air_compress', '压缩空气能耗及质量统计报表', 'hongru', '0', '/', '{\"parentMenuId\":2004}', 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11', NULL);

-- ----------------------------
-- Table structure for gen_table_column
-- ----------------------------
DROP TABLE IF EXISTS `gen_table_column`;
CREATE TABLE `gen_table_column`  (
  `column_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_id` bigint(20) NULL DEFAULT NULL COMMENT '归属表编号',
  `column_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '列名称',
  `column_comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '列描述',
  `column_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '列类型',
  `java_type` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'JAVA类型',
  `java_field` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'JAVA字段名',
  `is_pk` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否主键（1是）',
  `is_increment` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否自增（1是）',
  `is_required` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否必填（1是）',
  `is_insert` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否为插入字段（1是）',
  `is_edit` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否编辑字段（1是）',
  `is_list` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否列表字段（1是）',
  `is_query` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否查询字段（1是）',
  `query_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'EQ' COMMENT '查询方式（等于、不等于、大于、小于、范围）',
  `html_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）',
  `dict_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典类型',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`column_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 524 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表字段' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------
INSERT INTO `gen_table_column` VALUES (1, 1, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:20:45');
INSERT INTO `gen_table_column` VALUES (2, 1, 'user_id', '用户编号', 'bigint(20)', 'Long', 'userId', '0', '0', '0', '1', '1', '0', '0', 'EQ', 'input', '', 2, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:20:45');
INSERT INTO `gen_table_column` VALUES (3, 1, 'code', '代理商编码', 'varchar(64)', 'String', 'code', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:20:45');
INSERT INTO `gen_table_column` VALUES (4, 1, 'phone', '联系电话', 'varchar(64)', 'String', 'phone', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:20:45');
INSERT INTO `gen_table_column` VALUES (5, 1, 'address', '联系地址', 'varchar(64)', 'String', 'address', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 5, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:20:45');
INSERT INTO `gen_table_column` VALUES (6, 1, 'description', '描述', 'varchar(64)', 'String', 'description', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 6, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:20:45');
INSERT INTO `gen_table_column` VALUES (7, 1, 'sales_id', '销售人员编号', 'bigint(20)', 'Long', 'salesId', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 7, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:20:45');
INSERT INTO `gen_table_column` VALUES (8, 1, 'sales_name', '销售人员名称', 'varchar(64)', 'String', 'salesName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 8, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:20:45');
INSERT INTO `gen_table_column` VALUES (9, 1, 'area_type', '运行数据省市区', 'varchar(64)', 'String', 'areaType', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'select', '', 9, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:20:45');
INSERT INTO `gen_table_column` VALUES (10, 1, 'air_compress_ratio', '压缩空气名称', 'varchar(64)', 'String', 'airCompressRatio', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 10, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:20:45');
INSERT INTO `gen_table_column` VALUES (11, 1, 'coordinate', '坐标', 'varchar(64)', 'String', 'coordinate', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 11, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:20:45');
INSERT INTO `gen_table_column` VALUES (12, 1, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 12, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:20:45');
INSERT INTO `gen_table_column` VALUES (13, 1, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 13, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:20:45');
INSERT INTO `gen_table_column` VALUES (14, 1, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 14, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:20:45');
INSERT INTO `gen_table_column` VALUES (15, 1, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 15, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:20:45');
INSERT INTO `gen_table_column` VALUES (16, 1, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 16, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:20:45');
INSERT INTO `gen_table_column` VALUES (17, 2, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:37:18');
INSERT INTO `gen_table_column` VALUES (18, 2, 'user_id', '用户编号', 'bigint(20)', 'Long', 'userId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:37:18');
INSERT INTO `gen_table_column` VALUES (19, 2, 'parent_id', '上级编号', 'bigint(20)', 'Long', 'parentId', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 3, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:37:18');
INSERT INTO `gen_table_column` VALUES (20, 2, 'description', '描述', 'varchar(64)', 'String', 'description', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 4, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:37:18');
INSERT INTO `gen_table_column` VALUES (21, 2, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 5, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:37:18');
INSERT INTO `gen_table_column` VALUES (22, 2, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 6, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:37:18');
INSERT INTO `gen_table_column` VALUES (23, 2, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 7, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:37:18');
INSERT INTO `gen_table_column` VALUES (24, 2, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 8, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:37:18');
INSERT INTO `gen_table_column` VALUES (25, 2, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 9, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:37:18');
INSERT INTO `gen_table_column` VALUES (26, 3, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (27, 3, 'user_id', '用户编号', 'bigint(20)', 'Long', 'userId', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 2, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (28, 3, 'code', '客户编码', 'varchar(64)', 'String', 'code', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (29, 3, 'address', '联系地址', 'varchar(64)', 'String', 'address', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 4, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (30, 3, 'description', '描述', 'varchar(64)', 'String', 'description', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 5, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (31, 3, 'sales_id', '销售人员编号', 'bigint(20)', 'Long', 'salesId', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 6, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (32, 3, 'sales_name', '销售人员名称', 'varchar(64)', 'String', 'salesName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (33, 3, 'agent_id', '代理商编号', 'bigint(20)', 'Long', 'agentId', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 8, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (34, 3, 'agent_name', '代理商名称', 'varchar(64)', 'String', 'agentName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (35, 3, 'level', '客户级别', 'varchar(64)', 'String', 'level', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 10, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (36, 3, 'flag', '客户标识', 'varchar(64)', 'String', 'flag', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 11, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (37, 3, 'config_img', '组态图片', 'varchar(1024)', 'String', 'configImg', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'textarea', '', 12, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (38, 3, 'config_link', '组态链接', 'varchar(1024)', 'String', 'configLink', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'textarea', '', 13, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (39, 3, 'industry_type', '行业类型', 'varchar(64)', 'String', 'industryType', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'select', '', 14, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (40, 3, 'coordinate', '坐标', 'varchar(64)', 'String', 'coordinate', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 15, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (41, 3, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 16, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (42, 3, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 17, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (43, 3, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 18, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (44, 3, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 19, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (45, 3, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 20, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:06');
INSERT INTO `gen_table_column` VALUES (46, 4, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:45');
INSERT INTO `gen_table_column` VALUES (47, 4, 'user_id', '用户编号', 'bigint(20)', 'Long', 'userId', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 2, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:45');
INSERT INTO `gen_table_column` VALUES (48, 4, 'wx_public_id', '公众号id', 'varchar(64)', 'String', 'wxPublicId', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 3, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:45');
INSERT INTO `gen_table_column` VALUES (49, 4, 'address', '居住地址', 'varchar(64)', 'String', 'address', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 4, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:45');
INSERT INTO `gen_table_column` VALUES (50, 4, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 5, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:45');
INSERT INTO `gen_table_column` VALUES (51, 4, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 6, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:45');
INSERT INTO `gen_table_column` VALUES (52, 4, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 7, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:45');
INSERT INTO `gen_table_column` VALUES (53, 4, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 8, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:45');
INSERT INTO `gen_table_column` VALUES (54, 4, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 9, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:38:45');
INSERT INTO `gen_table_column` VALUES (55, 5, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:28');
INSERT INTO `gen_table_column` VALUES (56, 5, 'user_id', '用户编号', 'bigint(20)', 'Long', 'userId', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:28');
INSERT INTO `gen_table_column` VALUES (57, 5, 'wx_public_id', '公众号id', 'varchar(64)', 'String', 'wxPublicId', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 3, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:28');
INSERT INTO `gen_table_column` VALUES (58, 5, 'address', '居住地址', 'varchar(64)', 'String', 'address', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 4, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:28');
INSERT INTO `gen_table_column` VALUES (59, 5, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 5, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:28');
INSERT INTO `gen_table_column` VALUES (60, 5, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 6, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:28');
INSERT INTO `gen_table_column` VALUES (61, 5, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 7, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:28');
INSERT INTO `gen_table_column` VALUES (62, 5, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 8, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:28');
INSERT INTO `gen_table_column` VALUES (63, 5, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 9, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:28');
INSERT INTO `gen_table_column` VALUES (64, 6, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:41');
INSERT INTO `gen_table_column` VALUES (65, 6, 'user_id', '用户编号', 'bigint(20)', 'Long', 'userId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:41');
INSERT INTO `gen_table_column` VALUES (66, 6, 'wx_public_id', '公众号id', 'varchar(64)', 'String', 'wxPublicId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:41');
INSERT INTO `gen_table_column` VALUES (67, 6, 'address', '居住地址', 'varchar(64)', 'String', 'address', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:41');
INSERT INTO `gen_table_column` VALUES (68, 6, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 5, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:41');
INSERT INTO `gen_table_column` VALUES (69, 6, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 6, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:41');
INSERT INTO `gen_table_column` VALUES (70, 6, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 7, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:41');
INSERT INTO `gen_table_column` VALUES (71, 6, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 8, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:41');
INSERT INTO `gen_table_column` VALUES (72, 6, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 9, 'admin', '2025-02-14 23:15:16', '', '2025-02-14 23:39:41');
INSERT INTO `gen_table_column` VALUES (93, 8, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-18 05:06:47', '', '2025-02-18 05:07:54');
INSERT INTO `gen_table_column` VALUES (94, 8, 'name', '文件名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2025-02-18 05:06:47', '', '2025-02-18 05:07:54');
INSERT INTO `gen_table_column` VALUES (95, 8, 'type', '文件类型', 'varchar(64)', 'String', 'type', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2025-02-18 05:06:47', '', '2025-02-18 05:07:54');
INSERT INTO `gen_table_column` VALUES (96, 8, 'file_path', '文件路径', 'varchar(64)', 'String', 'filePath', '0', '0', '1', '1', '1', '0', '0', 'EQ', 'fileUpload', '', 4, 'admin', '2025-02-18 05:06:47', '', '2025-02-18 05:07:54');
INSERT INTO `gen_table_column` VALUES (97, 8, 'description', '描述', 'varchar(64)', 'String', 'description', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 5, 'admin', '2025-02-18 05:06:47', '', '2025-02-18 05:07:54');
INSERT INTO `gen_table_column` VALUES (98, 8, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 6, 'admin', '2025-02-18 05:06:47', '', '2025-02-18 05:07:54');
INSERT INTO `gen_table_column` VALUES (99, 8, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 7, 'admin', '2025-02-18 05:06:47', '', '2025-02-18 05:07:54');
INSERT INTO `gen_table_column` VALUES (100, 8, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 8, 'admin', '2025-02-18 05:06:47', '', '2025-02-18 05:07:54');
INSERT INTO `gen_table_column` VALUES (101, 8, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 9, 'admin', '2025-02-18 05:06:47', '', '2025-02-18 05:07:54');
INSERT INTO `gen_table_column` VALUES (102, 8, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 10, 'admin', '2025-02-18 05:06:47', '', '2025-02-18 05:07:54');
INSERT INTO `gen_table_column` VALUES (103, 9, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-18 05:17:03', '', '2025-02-18 05:17:59');
INSERT INTO `gen_table_column` VALUES (104, 9, 'code', '审批编号', 'varchar(64)', 'String', 'code', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2025-02-18 05:17:03', '', '2025-02-18 05:17:59');
INSERT INTO `gen_table_column` VALUES (105, 9, 'name', '审批名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2025-02-18 05:17:03', '', '2025-02-18 05:17:59');
INSERT INTO `gen_table_column` VALUES (106, 9, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 4, 'admin', '2025-02-18 05:17:03', '', '2025-02-18 05:17:59');
INSERT INTO `gen_table_column` VALUES (107, 9, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 5, 'admin', '2025-02-18 05:17:03', '', '2025-02-18 05:17:59');
INSERT INTO `gen_table_column` VALUES (108, 9, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 6, 'admin', '2025-02-18 05:17:03', '', '2025-02-18 05:17:59');
INSERT INTO `gen_table_column` VALUES (109, 9, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 7, 'admin', '2025-02-18 05:17:03', '', '2025-02-18 05:17:59');
INSERT INTO `gen_table_column` VALUES (110, 9, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 8, 'admin', '2025-02-18 05:17:03', '', '2025-02-18 05:17:59');
INSERT INTO `gen_table_column` VALUES (111, 10, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-18 05:17:03', '', '2025-02-18 05:17:23');
INSERT INTO `gen_table_column` VALUES (112, 10, 'approval_id', '审批配置编号', 'bigint(20)', 'Long', 'approvalId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2025-02-18 05:17:03', '', '2025-02-18 05:17:23');
INSERT INTO `gen_table_column` VALUES (113, 10, 'name', '步骤名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2025-02-18 05:17:03', '', '2025-02-18 05:17:23');
INSERT INTO `gen_table_column` VALUES (114, 10, 'amount', '审批金额', 'varchar(64)', 'String', 'amount', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2025-02-18 05:17:03', '', '2025-02-18 05:17:23');
INSERT INTO `gen_table_column` VALUES (115, 10, 'approval_people_id', '审批人员编号', 'bigint(20)', 'Long', 'approvalPeopleId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2025-02-18 05:17:03', '', '2025-02-18 05:17:23');
INSERT INTO `gen_table_column` VALUES (116, 10, 'approval_people_name', '审批人员名称', 'varchar(64)', 'String', 'approvalPeopleName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2025-02-18 05:17:04', '', '2025-02-18 05:17:23');
INSERT INTO `gen_table_column` VALUES (117, 10, 'sort_weight', '排序', 'int(11)', 'Long', 'sortWeight', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2025-02-18 05:17:04', '', '2025-02-18 05:17:23');
INSERT INTO `gen_table_column` VALUES (118, 10, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 8, 'admin', '2025-02-18 05:17:04', '', '2025-02-18 05:17:23');
INSERT INTO `gen_table_column` VALUES (119, 10, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 9, 'admin', '2025-02-18 05:17:04', '', '2025-02-18 05:17:23');
INSERT INTO `gen_table_column` VALUES (120, 10, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 10, 'admin', '2025-02-18 05:17:04', '', '2025-02-18 05:17:23');
INSERT INTO `gen_table_column` VALUES (121, 10, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 11, 'admin', '2025-02-18 05:17:04', '', '2025-02-18 05:17:23');
INSERT INTO `gen_table_column` VALUES (122, 10, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 12, 'admin', '2025-02-18 05:17:04', '', '2025-02-18 05:17:23');
INSERT INTO `gen_table_column` VALUES (123, 11, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-18 05:33:02', '', '2025-02-18 05:34:13');
INSERT INTO `gen_table_column` VALUES (124, 11, 'approval_id', '审批单编号', 'bigint(20)', 'Long', 'approvalId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2025-02-18 05:33:02', '', '2025-02-18 05:34:13');
INSERT INTO `gen_table_column` VALUES (125, 11, 'approval_name', '审批单名称', 'varchar(64)', 'String', 'approvalName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2025-02-18 05:33:02', '', '2025-02-18 05:34:13');
INSERT INTO `gen_table_column` VALUES (126, 11, 'approval_type', '审批类型', 'varchar(64)', 'String', 'approvalType', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2025-02-18 05:33:02', '', '2025-02-18 05:34:13');
INSERT INTO `gen_table_column` VALUES (127, 11, 'content', '审批内容', 'varchar(256)', 'String', 'content', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'editor', '', 5, 'admin', '2025-02-18 05:33:02', '', '2025-02-18 05:34:13');
INSERT INTO `gen_table_column` VALUES (128, 11, 'data', '审批数据', 'varchar(512)', 'String', 'data', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'textarea', '', 6, 'admin', '2025-02-18 05:33:02', '', '2025-02-18 05:34:13');
INSERT INTO `gen_table_column` VALUES (129, 11, 'status', '审批状态', 'varchar(64)', 'String', 'status', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', 'beta_approval_status', 7, 'admin', '2025-02-18 05:33:02', '', '2025-02-18 05:34:13');
INSERT INTO `gen_table_column` VALUES (130, 11, 'applier_id', '申请人编号', 'bigint(20)', 'Long', 'applierId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 8, 'admin', '2025-02-18 05:33:02', '', '2025-02-18 05:34:13');
INSERT INTO `gen_table_column` VALUES (131, 11, 'applier_name', '申请人名称', 'varchar(64)', 'String', 'applierName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:34:13');
INSERT INTO `gen_table_column` VALUES (132, 11, 'current_process_id', '当前审批流程编号', 'bigint(20)', 'Long', 'currentProcessId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 10, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:34:14');
INSERT INTO `gen_table_column` VALUES (133, 11, 'current_approval_people_id', '当前审批人员编号', 'bigint(20)', 'Long', 'currentApprovalPeopleId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 11, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:34:14');
INSERT INTO `gen_table_column` VALUES (134, 11, 'current_approval_people_name', '当前审批人员名称', 'varchar(64)', 'String', 'currentApprovalPeopleName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 12, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:34:14');
INSERT INTO `gen_table_column` VALUES (135, 11, 'pre_approval_count', '待审批人数', 'int(11)', 'Long', 'preApprovalCount', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 13, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:34:14');
INSERT INTO `gen_table_column` VALUES (136, 11, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 14, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:34:14');
INSERT INTO `gen_table_column` VALUES (137, 11, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 15, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:34:14');
INSERT INTO `gen_table_column` VALUES (138, 11, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 16, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:34:14');
INSERT INTO `gen_table_column` VALUES (139, 11, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 17, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:34:14');
INSERT INTO `gen_table_column` VALUES (140, 11, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 18, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:34:14');
INSERT INTO `gen_table_column` VALUES (141, 12, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:33:18');
INSERT INTO `gen_table_column` VALUES (142, 12, 'approval_order_id', '审批单编号', 'bigint(20)', 'Long', 'approvalOrderId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:33:18');
INSERT INTO `gen_table_column` VALUES (143, 12, 'step_id', '审批步骤编号', 'bigint(20)', 'Long', 'stepId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:33:18');
INSERT INTO `gen_table_column` VALUES (144, 12, 'name', '步骤名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:33:18');
INSERT INTO `gen_table_column` VALUES (145, 12, 'amount', '审批金额', 'varchar(64)', 'String', 'amount', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:33:19');
INSERT INTO `gen_table_column` VALUES (146, 12, 'approval_people_id', '审批人员编号', 'bigint(20)', 'Long', 'approvalPeopleId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:33:19');
INSERT INTO `gen_table_column` VALUES (147, 12, 'approval_people_name', '审批人员名称', 'varchar(64)', 'String', 'approvalPeopleName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:33:19');
INSERT INTO `gen_table_column` VALUES (148, 12, 'status', '审批状态', 'varchar(64)', 'String', 'status', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'radio', '', 8, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:33:19');
INSERT INTO `gen_table_column` VALUES (149, 12, 'approval_date', '审批时间', 'datetime', 'Date', 'approvalDate', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 9, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:33:19');
INSERT INTO `gen_table_column` VALUES (150, 12, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 10, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:33:19');
INSERT INTO `gen_table_column` VALUES (151, 12, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 11, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:33:19');
INSERT INTO `gen_table_column` VALUES (152, 12, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 12, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:33:19');
INSERT INTO `gen_table_column` VALUES (153, 12, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 13, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:33:19');
INSERT INTO `gen_table_column` VALUES (154, 12, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 14, 'admin', '2025-02-18 05:33:03', '', '2025-02-18 05:33:19');
INSERT INTO `gen_table_column` VALUES (155, 13, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-18 05:50:28', '', '2025-02-18 05:51:12');
INSERT INTO `gen_table_column` VALUES (156, 13, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 2, 'admin', '2025-02-18 05:50:28', '', '2025-02-18 05:51:12');
INSERT INTO `gen_table_column` VALUES (157, 13, 'customer_name', '客户名称', 'varchar(64)', 'String', 'customerName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2025-02-18 05:50:28', '', '2025-02-18 05:51:13');
INSERT INTO `gen_table_column` VALUES (158, 13, 'visitor_id', '回访人编号', 'bigint(20)', 'Long', 'visitorId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 4, 'admin', '2025-02-18 05:50:28', '', '2025-02-18 05:51:13');
INSERT INTO `gen_table_column` VALUES (159, 13, 'visitor_name', '回访人名称', 'varchar(64)', 'String', 'visitorName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2025-02-18 05:50:28', '', '2025-02-18 05:51:13');
INSERT INTO `gen_table_column` VALUES (160, 13, 'contact', '联系方式', 'varchar(64)', 'String', 'contact', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2025-02-18 05:50:28', '', '2025-02-18 05:51:13');
INSERT INTO `gen_table_column` VALUES (161, 13, 'type', '回访巡检', 'varchar(64)', 'String', 'type', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', 'beta_revisit_type', 7, 'admin', '2025-02-18 05:50:28', '', '2025-02-18 05:51:13');
INSERT INTO `gen_table_column` VALUES (162, 13, 'visit_method', '回访方式', 'varchar(64)', 'String', 'visitMethod', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', 'beta_revisit_method', 8, 'admin', '2025-02-18 05:50:28', '', '2025-02-18 05:51:13');
INSERT INTO `gen_table_column` VALUES (163, 13, 'description', '回访描述', 'varchar(256)', 'String', 'description', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'textarea', '', 9, 'admin', '2025-02-18 05:50:28', '', '2025-02-18 05:51:13');
INSERT INTO `gen_table_column` VALUES (164, 13, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 10, 'admin', '2025-02-18 05:50:28', '', '2025-02-18 05:51:13');
INSERT INTO `gen_table_column` VALUES (165, 13, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 11, 'admin', '2025-02-18 05:50:28', '', '2025-02-18 05:51:13');
INSERT INTO `gen_table_column` VALUES (166, 13, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 12, 'admin', '2025-02-18 05:50:28', '', '2025-02-18 05:51:13');
INSERT INTO `gen_table_column` VALUES (167, 13, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 13, 'admin', '2025-02-18 05:50:28', '', '2025-02-18 05:51:13');
INSERT INTO `gen_table_column` VALUES (168, 13, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 14, 'admin', '2025-02-18 05:50:28', '', '2025-02-18 05:51:13');
INSERT INTO `gen_table_column` VALUES (169, 14, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-18 08:29:00', '', '2025-02-18 08:32:46');
INSERT INTO `gen_table_column` VALUES (170, 14, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 2, 'admin', '2025-02-18 08:29:00', '', '2025-02-18 08:32:46');
INSERT INTO `gen_table_column` VALUES (171, 14, 'customer_name', '客户名称', 'varchar(64)', 'String', 'customerName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2025-02-18 08:29:00', '', '2025-02-18 08:32:46');
INSERT INTO `gen_table_column` VALUES (172, 14, 'production_date', '生产日期', 'datetime', 'Date', 'productionDate', '0', '0', '1', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 4, 'admin', '2025-02-18 08:29:00', '', '2025-02-18 08:32:46');
INSERT INTO `gen_table_column` VALUES (173, 14, 'product_id', '产品编号', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 5, 'admin', '2025-02-18 08:29:00', '', '2025-02-18 08:32:46');
INSERT INTO `gen_table_column` VALUES (174, 14, 'product_name', '产品名称', 'varchar(64)', 'String', 'productName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2025-02-18 08:29:00', '', '2025-02-18 08:32:46');
INSERT INTO `gen_table_column` VALUES (175, 14, 'product_unit', '产品单位', 'varchar(64)', 'String', 'productUnit', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2025-02-18 08:29:00', '', '2025-02-18 08:32:46');
INSERT INTO `gen_table_column` VALUES (176, 14, 'qualified_count', '合格数量', 'int(11)', 'Long', 'qualifiedCount', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2025-02-18 08:29:00', '', '2025-02-18 08:32:46');
INSERT INTO `gen_table_column` VALUES (177, 14, 'unqualified_count', '不合格数量', 'int(11)', 'Long', 'unqualifiedCount', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 9, 'admin', '2025-02-18 08:29:00', '', '2025-02-18 08:32:46');
INSERT INTO `gen_table_column` VALUES (178, 14, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 10, 'admin', '2025-02-18 08:29:00', '', '2025-02-18 08:32:46');
INSERT INTO `gen_table_column` VALUES (179, 14, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 11, 'admin', '2025-02-18 08:29:00', '', '2025-02-18 08:32:46');
INSERT INTO `gen_table_column` VALUES (180, 14, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 12, 'admin', '2025-02-18 08:29:00', '', '2025-02-18 08:32:46');
INSERT INTO `gen_table_column` VALUES (181, 14, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 13, 'admin', '2025-02-18 08:29:01', '', '2025-02-18 08:32:46');
INSERT INTO `gen_table_column` VALUES (182, 14, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 14, 'admin', '2025-02-18 08:29:01', '', '2025-02-18 08:32:46');
INSERT INTO `gen_table_column` VALUES (183, 15, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-18 08:53:06', '', '2025-02-18 09:17:22');
INSERT INTO `gen_table_column` VALUES (184, 15, 'code', '产品编号', 'varchar(64)', 'String', 'code', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2025-02-18 08:53:06', '', '2025-02-18 09:17:22');
INSERT INTO `gen_table_column` VALUES (185, 15, 'name', '产品名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2025-02-18 08:53:06', '', '2025-02-18 09:17:22');
INSERT INTO `gen_table_column` VALUES (186, 15, 'flag', '产品标识', 'varchar(64)', 'String', 'flag', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'radio', 'beta_product_flag', 4, 'admin', '2025-02-18 08:53:06', '', '2025-02-18 09:17:22');
INSERT INTO `gen_table_column` VALUES (187, 15, 'description', '产品描述', 'varchar(256)', 'String', 'description', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'textarea', '', 5, 'admin', '2025-02-18 08:53:06', '', '2025-02-18 09:17:22');
INSERT INTO `gen_table_column` VALUES (188, 15, 'product_img', '产品图片', 'varchar(256)', 'String', 'productImg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'imageUpload', '', 6, 'admin', '2025-02-18 08:53:06', '', '2025-02-18 09:17:22');
INSERT INTO `gen_table_column` VALUES (189, 15, 'online_img', '在线图片', 'varchar(256)', 'String', 'onlineImg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'imageUpload', '', 7, 'admin', '2025-02-18 08:53:06', '', '2025-02-18 09:17:22');
INSERT INTO `gen_table_column` VALUES (190, 15, 'offline_img', '离线图片', 'varchar(256)', 'String', 'offlineImg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'imageUpload', '', 8, 'admin', '2025-02-18 08:53:06', '', '2025-02-18 09:17:22');
INSERT INTO `gen_table_column` VALUES (191, 15, 'alarm_img', '报警图片', 'varchar(256)', 'String', 'alarmImg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'imageUpload', '', 9, 'admin', '2025-02-18 08:53:06', '', '2025-02-18 09:17:22');
INSERT INTO `gen_table_column` VALUES (192, 15, 'running_img', '运行图片', 'varchar(256)', 'String', 'runningImg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'imageUpload', '', 10, 'admin', '2025-02-18 08:53:06', '', '2025-02-18 09:17:22');
INSERT INTO `gen_table_column` VALUES (193, 15, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 11, 'admin', '2025-02-18 08:53:06', '', '2025-02-18 09:17:22');
INSERT INTO `gen_table_column` VALUES (194, 15, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 12, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 09:17:22');
INSERT INTO `gen_table_column` VALUES (195, 15, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 13, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 09:17:22');
INSERT INTO `gen_table_column` VALUES (196, 15, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 14, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 09:17:22');
INSERT INTO `gen_table_column` VALUES (197, 15, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 15, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 09:17:22');
INSERT INTO `gen_table_column` VALUES (198, 16, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:21');
INSERT INTO `gen_table_column` VALUES (199, 16, 'product_id', '产品编号', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:21');
INSERT INTO `gen_table_column` VALUES (200, 16, 'code', '报警编号', 'varchar(64)', 'String', 'code', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:21');
INSERT INTO `gen_table_column` VALUES (201, 16, 'name', '报警名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:21');
INSERT INTO `gen_table_column` VALUES (202, 16, 'alarm_1', '1级报警值', 'varchar(64)', 'String', 'alarm1', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:21');
INSERT INTO `gen_table_column` VALUES (203, 16, 'alarm_2', '2级报警值', 'varchar(64)', 'String', 'alarm2', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:21');
INSERT INTO `gen_table_column` VALUES (204, 16, 'alarm_3', '3级报警值', 'varchar(64)', 'String', 'alarm3', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:21');
INSERT INTO `gen_table_column` VALUES (205, 16, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 8, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:21');
INSERT INTO `gen_table_column` VALUES (206, 16, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 9, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:21');
INSERT INTO `gen_table_column` VALUES (207, 16, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 10, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:21');
INSERT INTO `gen_table_column` VALUES (208, 16, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 11, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:21');
INSERT INTO `gen_table_column` VALUES (209, 16, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 12, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:21');
INSERT INTO `gen_table_column` VALUES (210, 17, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:11');
INSERT INTO `gen_table_column` VALUES (211, 17, 'product_id', '产品编号', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:11');
INSERT INTO `gen_table_column` VALUES (212, 17, 'code', '配件编号', 'varchar(64)', 'String', 'code', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:12');
INSERT INTO `gen_table_column` VALUES (213, 17, 'name', '配件名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:12');
INSERT INTO `gen_table_column` VALUES (214, 17, 'price', '配件价格', 'decimal(10,2)', 'BigDecimal', 'price', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:12');
INSERT INTO `gen_table_column` VALUES (215, 17, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 6, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:12');
INSERT INTO `gen_table_column` VALUES (216, 17, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 7, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:12');
INSERT INTO `gen_table_column` VALUES (217, 17, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 8, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:12');
INSERT INTO `gen_table_column` VALUES (218, 17, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 9, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:12');
INSERT INTO `gen_table_column` VALUES (219, 17, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 10, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:56:12');
INSERT INTO `gen_table_column` VALUES (220, 18, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:55:58');
INSERT INTO `gen_table_column` VALUES (221, 18, 'product_id', '产品编号', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2025-02-18 08:53:07', '', '2025-02-18 08:55:58');
INSERT INTO `gen_table_column` VALUES (222, 18, 'code', '设备型号', 'varchar(64)', 'String', 'code', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:55:58');
INSERT INTO `gen_table_column` VALUES (223, 18, 'name', '型号名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:55:58');
INSERT INTO `gen_table_column` VALUES (224, 18, 'description', '型号描述', 'varchar(256)', 'String', 'description', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:55:58');
INSERT INTO `gen_table_column` VALUES (225, 18, 'type', '型号类型', 'varchar(64)', 'String', 'type', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', '', 6, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:55:58');
INSERT INTO `gen_table_column` VALUES (226, 18, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 7, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:55:58');
INSERT INTO `gen_table_column` VALUES (227, 18, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 8, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:55:58');
INSERT INTO `gen_table_column` VALUES (228, 18, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 9, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:55:58');
INSERT INTO `gen_table_column` VALUES (229, 18, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 10, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:55:58');
INSERT INTO `gen_table_column` VALUES (230, 18, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 11, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:55:59');
INSERT INTO `gen_table_column` VALUES (231, 19, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (232, 19, 'product_id', '产品编号', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (233, 19, 'code', '属性编号', 'varchar(64)', 'String', 'code', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (234, 19, 'name', '属性名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (235, 19, 'unit', '属性单位', 'varchar(64)', 'String', 'unit', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (236, 19, 'max', '最大值', 'int(11)', 'Long', 'max', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (237, 19, 'min', '最小值', 'int(11)', 'Long', 'min', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (238, 19, 'icon', '属性图标', 'varchar(256)', 'String', 'icon', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (239, 19, 'gro', '属性分组', 'varchar(64)', 'String', 'gro', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 9, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (240, 19, 'type', '属性类型', 'varchar(64)', 'String', 'type', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', '', 10, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (241, 19, 'is_accumulate', '是否累计', 'char(1)', 'String', 'isAccumulate', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 11, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (242, 19, 'is_show', '是否显示', 'char(1)', 'String', 'isShow', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 12, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (243, 19, 'is_chart', '是否图表', 'char(1)', 'String', 'isChart', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 13, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (244, 19, 'is_setter', '是否设置值', 'char(1)', 'String', 'isSetter', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 14, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (245, 19, 'is_group', '是否组态显示', 'char(1)', 'String', 'isGroup', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 15, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (246, 19, 'is_alarm', '是否报警', 'char(1)', 'String', 'isAlarm', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 16, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (247, 19, 'alarm_1', '1级报警值', 'varchar(64)', 'String', 'alarm1', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 17, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (248, 19, 'alarm_2', '2级报警值', 'varchar(64)', 'String', 'alarm2', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 18, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (249, 19, 'alarm_3', '3级报警值', 'varchar(64)', 'String', 'alarm3', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 19, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (250, 19, 'error_flag', '报警标识', 'char(1)', 'String', 'errorFlag', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 20, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (251, 19, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 21, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (252, 19, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 22, 'admin', '2025-02-18 08:53:08', '', '2025-02-18 08:56:33');
INSERT INTO `gen_table_column` VALUES (253, 19, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 23, 'admin', '2025-02-18 08:53:09', '', '2025-02-18 08:56:34');
INSERT INTO `gen_table_column` VALUES (254, 19, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 24, 'admin', '2025-02-18 08:53:09', '', '2025-02-18 08:56:34');
INSERT INTO `gen_table_column` VALUES (255, 19, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 25, 'admin', '2025-02-18 08:53:09', '', '2025-02-18 08:56:34');
INSERT INTO `gen_table_column` VALUES (256, 20, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (257, 20, 'code', '硬件编号', 'varchar(64)', 'String', 'code', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (258, 20, 'name', '硬件名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (259, 20, 'product_id', '产品编号', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 4, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (260, 20, 'product_name', '产品名称', 'varchar(64)', 'String', 'productName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (261, 20, 'factory_id', '厂商编号', 'bigint(20)', 'Long', 'factoryId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (262, 20, 'factory_name', '厂商名称', 'varchar(64)', 'String', 'factoryName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (263, 20, 'description', '硬件描述', 'varchar(256)', 'String', 'description', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 8, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (264, 20, 'hardware_img', '硬件图片', 'varchar(256)', 'String', 'hardwareImg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'imageUpload', '', 9, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (265, 20, 'online_img', '在线图片', 'varchar(256)', 'String', 'onlineImg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'imageUpload', '', 10, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (266, 20, 'offline_img', '离线图片', 'varchar(256)', 'String', 'offlineImg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'imageUpload', '', 11, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (267, 20, 'alarm_img', '报警图片', 'varchar(256)', 'String', 'alarmImg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'imageUpload', '', 12, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (268, 20, 'running_img', '运行图片', 'varchar(256)', 'String', 'runningImg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'imageUpload', '', 13, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (269, 20, 'read_command', '读取命令', 'varchar(256)', 'String', 'readCommand', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 14, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (270, 20, 'check_method', '校验方式', 'varchar(256)', 'String', 'checkMethod', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 15, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (271, 20, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 16, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (272, 20, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 17, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (273, 20, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 18, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (274, 20, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 19, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (275, 20, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 20, 'admin', '2025-02-18 09:31:44', '', '2025-02-18 09:33:14');
INSERT INTO `gen_table_column` VALUES (276, 21, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-18 09:31:45', '', '2025-02-18 09:36:01');
INSERT INTO `gen_table_column` VALUES (277, 21, 'hardware_id', '硬件编号', 'bigint(20)', 'Long', 'hardwareId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2025-02-18 09:31:45', '', '2025-02-18 09:36:01');
INSERT INTO `gen_table_column` VALUES (278, 21, 'code', '属性编号', 'varchar(64)', 'String', 'code', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2025-02-18 09:31:45', '', '2025-02-18 09:36:01');
INSERT INTO `gen_table_column` VALUES (279, 21, 'name', '属性名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2025-02-18 09:31:45', '', '2025-02-18 09:36:01');
INSERT INTO `gen_table_column` VALUES (280, 21, 'unit', '属性单位', 'varchar(64)', 'String', 'unit', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2025-02-18 09:31:45', '', '2025-02-18 09:36:01');
INSERT INTO `gen_table_column` VALUES (281, 21, 'instruct_num', '指令序号', 'varchar(64)', 'String', 'instructNum', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2025-02-18 09:31:45', '', '2025-02-18 09:36:01');
INSERT INTO `gen_table_column` VALUES (282, 21, 'read_location', '读取位置', 'int(11)', 'Long', 'readLocation', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2025-02-18 09:31:45', '', '2025-02-18 09:36:01');
INSERT INTO `gen_table_column` VALUES (283, 21, 'read_length', '读取长度', 'int(11)', 'Long', 'readLength', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2025-02-18 09:31:45', '', '2025-02-18 09:36:01');
INSERT INTO `gen_table_column` VALUES (284, 21, 'expand_factor', '扩大系数', 'double', 'Double', 'expandFactor', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'textarea', '', 9, 'admin', '2025-02-18 09:31:45', '', '2025-02-18 09:36:01');
INSERT INTO `gen_table_column` VALUES (285, 21, 'is_little_end', '是否小端', 'char(1)', 'String', 'isLittleEnd', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 10, 'admin', '2025-02-18 09:31:45', '', '2025-02-18 09:36:01');
INSERT INTO `gen_table_column` VALUES (286, 21, 'type', '数据类型', 'varchar(64)', 'String', 'type', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', 'beta_hardware_data_type', 11, 'admin', '2025-02-18 09:31:45', '', '2025-02-18 09:36:01');
INSERT INTO `gen_table_column` VALUES (287, 21, 'serial_number', '数据序号', 'int(11)', 'Long', 'serialNumber', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 12, 'admin', '2025-02-18 09:31:45', '', '2025-02-18 09:36:01');
INSERT INTO `gen_table_column` VALUES (288, 21, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 13, 'admin', '2025-02-18 09:31:45', '', '2025-02-18 09:36:01');
INSERT INTO `gen_table_column` VALUES (289, 21, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 14, 'admin', '2025-02-18 09:31:45', '', '2025-02-18 09:36:01');
INSERT INTO `gen_table_column` VALUES (290, 21, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 15, 'admin', '2025-02-18 09:31:45', '', '2025-02-18 09:36:01');
INSERT INTO `gen_table_column` VALUES (291, 21, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 16, 'admin', '2025-02-18 09:31:45', '', '2025-02-18 09:36:01');
INSERT INTO `gen_table_column` VALUES (292, 21, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 17, 'admin', '2025-02-18 09:31:45', '', '2025-02-18 09:36:01');
INSERT INTO `gen_table_column` VALUES (293, 22, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-18 09:51:34', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (294, 22, 'code', '网关编号', 'varchar(64)', 'String', 'code', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2025-02-18 09:51:34', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (295, 22, 'name', '网关名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2025-02-18 09:51:34', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (296, 22, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 4, 'admin', '2025-02-18 09:51:34', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (297, 22, 'customer_name', '客户名称', 'varchar(64)', 'String', 'customerName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2025-02-18 09:51:34', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (298, 22, 'agent_id', '代理商编号', 'bigint(20)', 'Long', 'agentId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 6, 'admin', '2025-02-18 09:51:34', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (299, 22, 'agent_name', '代理商名称', 'varchar(64)', 'String', 'agentName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (300, 22, 'project_id', '项目编号', 'bigint(20)', 'Long', 'projectId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 8, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (301, 22, 'project_name', '项目名称', 'varchar(64)', 'String', 'projectName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (302, 22, 'is_test', '是否测试', 'char(1)', 'String', 'isTest', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 10, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (303, 22, 'read_interval', '读取间隔(s)', 'int(11)', 'Long', 'readInterval', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 11, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (304, 22, 'description', '网关描述', 'varchar(256)', 'String', 'description', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 12, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (305, 22, 'gateway_img', '网关图片', 'varchar(256)', 'String', 'gatewayImg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'imageUpload', '', 13, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (306, 22, 'area_data', '省市区', 'varchar(256)', 'String', 'areaData', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 14, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (307, 22, 'coordinate', '坐标', 'varchar(256)', 'String', 'coordinate', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 15, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (308, 22, 'street', '街道', 'varchar(256)', 'String', 'street', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 16, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (309, 22, 'community', '社区', 'varchar(256)', 'String', 'community', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 17, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (310, 22, 'end_community', '小区', 'varchar(256)', 'String', 'endCommunity', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 18, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (311, 22, 'detail_address', '详细地址', 'varchar(256)', 'String', 'detailAddress', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 19, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (312, 22, 'ccid', 'CCID', 'varchar(64)', 'String', 'ccid', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 20, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (313, 22, 'card_number', '物联网卡号', 'int(11)', 'Long', 'cardNumber', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 21, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (314, 22, 'combo', '物联网卡套餐', 'varchar(64)', 'String', 'combo', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 22, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (315, 22, 'used_traffic', '已用流量', 'varchar(64)', 'String', 'usedTraffic', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 23, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (316, 22, 'card_open_date', '物联网卡开卡时间', 'datetime', 'Date', 'cardOpenDate', '0', '0', '1', '1', '1', '1', '0', 'BETWEEN', 'datetime', '', 24, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (317, 22, 'card_expire_date', '物联网卡到期时间', 'datetime', 'Date', 'cardExpireDate', '0', '0', '1', '1', '1', '1', '0', 'BETWEEN', 'datetime', '', 25, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (318, 22, 'card_status', '物联网卡状态', 'varchar(64)', 'String', 'cardStatus', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 26, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (319, 22, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 27, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:18');
INSERT INTO `gen_table_column` VALUES (320, 22, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 28, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:19');
INSERT INTO `gen_table_column` VALUES (321, 22, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 29, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:19');
INSERT INTO `gen_table_column` VALUES (322, 22, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 30, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:19');
INSERT INTO `gen_table_column` VALUES (323, 22, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 31, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:55:19');
INSERT INTO `gen_table_column` VALUES (324, 23, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:51:57');
INSERT INTO `gen_table_column` VALUES (325, 23, 'gateway_id', '网关编号', 'bigint(20)', 'Long', 'gatewayId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:51:58');
INSERT INTO `gen_table_column` VALUES (326, 23, 'subnet_coed', '子网关编号', 'varchar(64)', 'String', 'subnetCoed', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:51:58');
INSERT INTO `gen_table_column` VALUES (327, 23, 'code', '设备编号', 'varchar(64)', 'String', 'code', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:51:58');
INSERT INTO `gen_table_column` VALUES (328, 23, 'name', '设备名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:51:58');
INSERT INTO `gen_table_column` VALUES (329, 23, 'hardware_id', '硬件编号', 'bigint(20)', 'Long', 'hardwareId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:51:58');
INSERT INTO `gen_table_column` VALUES (330, 23, 'hardware_name', '硬件名称', 'varchar(64)', 'String', 'hardwareName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:51:58');
INSERT INTO `gen_table_column` VALUES (331, 23, 'model_id', '型号编号', 'bigint(20)', 'Long', 'modelId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2025-02-18 09:51:35', '', '2025-02-18 09:51:58');
INSERT INTO `gen_table_column` VALUES (332, 23, 'model_name', '型号名称', 'varchar(64)', 'String', 'modelName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2025-02-18 09:51:36', '', '2025-02-18 09:51:58');
INSERT INTO `gen_table_column` VALUES (333, 23, 'is_test', '是否测试', 'char(1)', 'String', 'isTest', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 10, 'admin', '2025-02-18 09:51:36', '', '2025-02-18 09:51:58');
INSERT INTO `gen_table_column` VALUES (334, 23, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 11, 'admin', '2025-02-18 09:51:36', '', '2025-02-18 09:51:58');
INSERT INTO `gen_table_column` VALUES (335, 23, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 12, 'admin', '2025-02-18 09:51:36', '', '2025-02-18 09:51:58');
INSERT INTO `gen_table_column` VALUES (336, 23, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 13, 'admin', '2025-02-18 09:51:36', '', '2025-02-18 09:51:58');
INSERT INTO `gen_table_column` VALUES (337, 23, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 14, 'admin', '2025-02-18 09:51:36', '', '2025-02-18 09:51:58');
INSERT INTO `gen_table_column` VALUES (338, 23, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 15, 'admin', '2025-02-18 09:51:36', '', '2025-02-18 09:51:58');
INSERT INTO `gen_table_column` VALUES (339, 24, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-19 05:26:12', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (340, 24, 'code', '设备编号', 'varchar(64)', 'String', 'code', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2025-02-19 05:26:12', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (341, 24, 'name', '设备名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2025-02-19 05:26:12', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (342, 24, 'display_name', '显示名称', 'varchar(64)', 'String', 'displayName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2025-02-19 05:26:12', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (343, 24, 'nameplate', '铭牌型号', 'varchar(64)', 'String', 'nameplate', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2025-02-19 05:26:12', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (344, 24, 'root_company_name', '总公司名称', 'varchar(64)', 'String', 'rootCompanyName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2025-02-19 05:26:12', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (345, 24, 'model', '设备型号', 'varchar(64)', 'String', 'model', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2025-02-19 05:26:12', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (346, 24, 'hardware_id', '硬件编号', 'bigint(20)', 'Long', 'hardwareId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 8, 'admin', '2025-02-19 05:26:12', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (347, 24, 'hardware_name', '硬件名称', 'varchar(64)', 'String', 'hardwareName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2025-02-19 05:26:12', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (348, 24, 'gateway_id', '网关编号', 'bigint(20)', 'Long', 'gatewayId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 10, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (349, 24, 'gateway_name', '网关名称', 'varchar(64)', 'String', 'gatewayName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 11, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (350, 24, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 12, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (351, 24, 'customer_name', '客户名称', 'varchar(64)', 'String', 'customerName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 13, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (352, 24, 'industry', '行业', 'varchar(64)', 'String', 'industry', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'select', 'beta_custoemr_industry', 14, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (353, 24, 'agent_id', '代理商编号', 'bigint(20)', 'Long', 'agentId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 15, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (354, 24, 'agent_name', '代理商名称', 'varchar(64)', 'String', 'agentName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 16, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (355, 24, 'project_id', '项目编号', 'bigint(20)', 'Long', 'projectId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 17, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (356, 24, 'project_name', '项目名称', 'varchar(64)', 'String', 'projectName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 18, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (357, 24, 'charger_name', '负责人名称', 'varchar(64)', 'String', 'chargerName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 19, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (358, 24, 'charger_phone', '负责人电话', 'varchar(64)', 'String', 'chargerPhone', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 20, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (359, 24, 'description', '设备描述', 'varchar(256)', 'String', 'description', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 21, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (361, 24, 'replace_date', '更换日期', 'datetime', 'Date', 'replaceDate', '0', '0', '1', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 23, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (362, 24, 'replace_company', '更换单位', 'varchar(64)', 'String', 'replaceCompany', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 24, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (363, 24, 'replacer_name', '更换人', 'varchar(64)', 'String', 'replacerName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 25, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (364, 24, 'replacer_phone', '更换人电话', 'varchar(64)', 'String', 'replacerPhone', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 26, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (365, 24, 'device_img', '设备图片', 'varchar(256)', 'String', 'deviceImg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'imageUpload', '', 27, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (366, 24, 'rate_flow', '额定流量', 'varchar(64)', 'String', 'rateFlow', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 28, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (367, 24, 'area_data', '省市区', 'varchar(256)', 'String', 'areaData', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 29, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (368, 24, 'coordinate', '坐标', 'varchar(256)', 'String', 'coordinate', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 30, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (369, 24, 'detail_address', '详细地址', 'varchar(256)', 'String', 'detailAddress', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 31, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (370, 24, 'sales_id', '销售员编号', 'bigint(20)', 'Long', 'salesId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 32, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (371, 24, 'sales_name', '销售员名称', 'varchar(64)', 'String', 'salesName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 33, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (372, 24, 'sales_phone', '销售员电话', 'varchar(64)', 'String', 'salesPhone', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 34, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (373, 24, 'sales_order_code', '销售订单编号', 'varchar(64)', 'String', 'salesOrderCode', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 35, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (374, 24, 'sales_type', '销售类型', 'varchar(64)', 'String', 'salesType', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'radio', 'beta_device_sales_type', 36, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (375, 24, 'read_date', '读取日期', 'datetime', 'Date', 'readDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 37, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (376, 24, 'active_date', '激活日期', 'datetime', 'Date', 'activeDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 38, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (377, 24, 'sales_date', '销售日期', 'datetime', 'Date', 'salesDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 39, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (378, 24, 'status', '状态', 'varchar(64)', 'String', 'status', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', 'beta_device_status', 40, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (379, 24, 'is_test', '是否测试', 'char(1)', 'String', 'isTest', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', 'sys_int_yes_no', 41, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:57');
INSERT INTO `gen_table_column` VALUES (380, 24, 'is_alarm', '是否报警', 'char(1)', 'String', 'isAlarm', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', 'sys_int_yes_no', 42, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:57');
INSERT INTO `gen_table_column` VALUES (381, 24, 'is_maintain', '是否保养中', 'char(1)', 'String', 'isMaintain', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', 'sys_int_yes_no', 43, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:57');
INSERT INTO `gen_table_column` VALUES (382, 24, 'is_fix', '是否维修中', 'char(1)', 'String', 'isFix', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', 'sys_int_yes_no', 44, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:57');
INSERT INTO `gen_table_column` VALUES (383, 24, 'is_pressure_point', '是否显示压力露点', 'char(1)', 'String', 'isPressurePoint', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', 'sys_int_yes_no', 45, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:57');
INSERT INTO `gen_table_column` VALUES (384, 24, 'is_pressure_diff', '是否显示压差', 'char(1)', 'String', 'isPressureDiff', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', 'sys_int_yes_no', 46, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:57');
INSERT INTO `gen_table_column` VALUES (385, 24, 'is_gas_regenerate', '是否显示再生气耗', 'char(1)', 'String', 'isGasRegenerate', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', 'sys_int_yes_no', 47, 'admin', '2025-02-19 05:26:13', '', '2025-02-19 05:36:57');
INSERT INTO `gen_table_column` VALUES (386, 24, 'is_total_power_cost', '是否总耗统计', 'char(1)', 'String', 'isTotalPowerCost', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', 'sys_int_yes_no', 48, 'admin', '2025-02-19 05:26:14', '', '2025-02-19 05:36:57');
INSERT INTO `gen_table_column` VALUES (387, 24, 'is_total_flow', '是否总流量统计', 'char(1)', 'String', 'isTotalFlow', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', 'sys_int_yes_no', 49, 'admin', '2025-02-19 05:26:14', '', '2025-02-19 05:36:57');
INSERT INTO `gen_table_column` VALUES (388, 24, 'is_air_power_cost', '是否空压机电耗统计', 'char(1)', 'String', 'isAirPowerCost', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', 'sys_int_yes_no', 50, 'admin', '2025-02-19 05:26:14', '', '2025-02-19 05:36:57');
INSERT INTO `gen_table_column` VALUES (389, 24, 'is_dryer_flow', '是否干燥机电耗统计', 'char(1)', 'String', 'isDryerFlow', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', 'sys_int_yes_no', 51, 'admin', '2025-02-19 05:26:14', '', '2025-02-19 05:36:57');
INSERT INTO `gen_table_column` VALUES (390, 24, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 52, 'admin', '2025-02-19 05:26:14', '', '2025-02-19 05:36:57');
INSERT INTO `gen_table_column` VALUES (391, 24, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 53, 'admin', '2025-02-19 05:26:14', '', '2025-02-19 05:36:57');
INSERT INTO `gen_table_column` VALUES (392, 24, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 54, 'admin', '2025-02-19 05:26:14', '', '2025-02-19 05:36:57');
INSERT INTO `gen_table_column` VALUES (393, 24, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 55, 'admin', '2025-02-19 05:26:14', '', '2025-02-19 05:36:57');
INSERT INTO `gen_table_column` VALUES (394, 24, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 56, 'admin', '2025-02-19 05:26:14', '', '2025-02-19 05:36:57');
INSERT INTO `gen_table_column` VALUES (395, 24, 'cmd_code', '485编号', 'varchar(64)', 'String', 'cmdCode', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 22, '', '2025-02-19 05:35:28', '', '2025-02-19 05:36:56');
INSERT INTO `gen_table_column` VALUES (396, 25, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:04');
INSERT INTO `gen_table_column` VALUES (397, 25, 'device_id', '设备编号', 'bigint(20)', 'Long', 'deviceId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 2, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:04');
INSERT INTO `gen_table_column` VALUES (398, 25, 'device_name', '设备名称', 'varchar(64)', 'String', 'deviceName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:04');
INSERT INTO `gen_table_column` VALUES (399, 25, 'agent_id', '代理商编号', 'bigint(20)', 'Long', 'agentId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 4, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (400, 25, 'agent_name', '代理商名称', 'varchar(64)', 'String', 'agentName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (401, 25, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 6, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (402, 25, 'customer_name', '客户名称', 'varchar(64)', 'String', 'customerName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (403, 25, 'project_id', '项目编号', 'bigint(20)', 'Long', 'projectId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 8, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (404, 25, 'project_name', '项目名称', 'varchar(64)', 'String', 'projectName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (405, 25, 'description', '故障描述', 'varchar(256)', 'String', 'description', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'textarea', '', 10, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (406, 25, 'status', '故障状态', 'varchar(64)', 'String', 'status', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', 'beta_fault_status', 11, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (407, 25, 'start_time', '故障开始时间', 'datetime', 'Date', 'startTime', '0', '0', '1', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 12, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (408, 25, 'end_time', '故障结束时间', 'datetime', 'Date', 'endTime', '0', '0', '1', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 13, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (409, 25, 'duration', '故障持续时间', 'bigint(20)', 'Long', 'duration', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 14, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (410, 25, 'type', '故障类型', 'varchar(64)', 'String', 'type', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', '', 15, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (411, 25, 'fault_img', '故障图片', 'varchar(256)', 'String', 'faultImg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'imageUpload', '', 16, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (412, 25, 'fix_id', '维修单编号', 'bigint(20)', 'Long', 'fixId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 17, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (413, 25, 'fix_code', '维修单号', 'varchar(64)', 'String', 'fixCode', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 18, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (414, 25, 'fix_type', '维修类型', 'varchar(64)', 'String', 'fixType', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'radio', 'beta_fix_type', 19, 'admin', '2025-02-19 07:18:31', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (415, 25, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 20, 'admin', '2025-02-19 07:18:32', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (416, 25, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 21, 'admin', '2025-02-19 07:18:32', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (417, 25, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 22, 'admin', '2025-02-19 07:18:32', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (418, 25, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 23, 'admin', '2025-02-19 07:18:32', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (419, 25, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 24, 'admin', '2025-02-19 07:18:32', '', '2025-02-19 07:23:05');
INSERT INTO `gen_table_column` VALUES (420, 26, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-19 07:29:55', '', '2025-02-19 07:31:09');
INSERT INTO `gen_table_column` VALUES (421, 26, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 2, 'admin', '2025-02-19 07:29:55', '', '2025-02-19 07:31:09');
INSERT INTO `gen_table_column` VALUES (422, 26, 'customer_name', '客户名称', 'varchar(64)', 'String', 'customerName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2025-02-19 07:29:55', '', '2025-02-19 07:31:09');
INSERT INTO `gen_table_column` VALUES (423, 26, 'type', '反馈类型', 'varchar(64)', 'String', 'type', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', '', 4, 'admin', '2025-02-19 07:29:55', '', '2025-02-19 07:31:09');
INSERT INTO `gen_table_column` VALUES (424, 26, 'content', '反馈内容', 'varchar(256)', 'String', 'content', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'editor', '', 5, 'admin', '2025-02-19 07:29:55', '', '2025-02-19 07:31:09');
INSERT INTO `gen_table_column` VALUES (425, 26, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 6, 'admin', '2025-02-19 07:29:55', '', '2025-02-19 07:31:09');
INSERT INTO `gen_table_column` VALUES (426, 26, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 7, 'admin', '2025-02-19 07:29:55', '', '2025-02-19 07:31:09');
INSERT INTO `gen_table_column` VALUES (427, 26, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 8, 'admin', '2025-02-19 07:29:55', '', '2025-02-19 07:31:09');
INSERT INTO `gen_table_column` VALUES (428, 26, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 9, 'admin', '2025-02-19 07:29:55', '', '2025-02-19 07:31:09');
INSERT INTO `gen_table_column` VALUES (429, 26, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 10, 'admin', '2025-02-19 07:29:55', '', '2025-02-19 07:31:09');
INSERT INTO `gen_table_column` VALUES (430, 27, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-19 07:39:37', '', '2025-02-19 07:41:59');
INSERT INTO `gen_table_column` VALUES (431, 27, 'code', '申请单号', 'varchar(64)', 'String', 'code', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2025-02-19 07:39:37', '', '2025-02-19 07:41:59');
INSERT INTO `gen_table_column` VALUES (432, 27, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 3, 'admin', '2025-02-19 07:39:37', '', '2025-02-19 07:41:59');
INSERT INTO `gen_table_column` VALUES (433, 27, 'customer_name', '客户名称', 'varchar(64)', 'String', 'customerName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2025-02-19 07:39:37', '', '2025-02-19 07:41:59');
INSERT INTO `gen_table_column` VALUES (434, 27, 'device_id', '设备编号', 'bigint(20)', 'Long', 'deviceId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 5, 'admin', '2025-02-19 07:39:37', '', '2025-02-19 07:41:59');
INSERT INTO `gen_table_column` VALUES (435, 27, 'device_name', '设备名称', 'varchar(64)', 'String', 'deviceName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2025-02-19 07:39:37', '', '2025-02-19 07:41:59');
INSERT INTO `gen_table_column` VALUES (436, 27, 'identify_code', '识别号', 'varchar(64)', 'String', 'identifyCode', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2025-02-19 07:39:37', '', '2025-02-19 07:41:59');
INSERT INTO `gen_table_column` VALUES (437, 27, 'sequence_code', '序列号', 'varchar(64)', 'String', 'sequenceCode', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 8, 'admin', '2025-02-19 07:39:37', '', '2025-02-19 07:41:59');
INSERT INTO `gen_table_column` VALUES (438, 27, 'status', '状态', 'varchar(64)', 'String', 'status', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', 'beta_sequence_apply_status', 9, 'admin', '2025-02-19 07:39:37', '', '2025-02-19 07:41:59');
INSERT INTO `gen_table_column` VALUES (439, 27, 'reply_date', '回复时间', 'datetime', 'Date', 'replyDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 10, 'admin', '2025-02-19 07:39:37', '', '2025-02-19 07:42:00');
INSERT INTO `gen_table_column` VALUES (440, 27, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 11, 'admin', '2025-02-19 07:39:37', '', '2025-02-19 07:42:00');
INSERT INTO `gen_table_column` VALUES (441, 27, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 12, 'admin', '2025-02-19 07:39:37', '', '2025-02-19 07:42:00');
INSERT INTO `gen_table_column` VALUES (442, 27, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 13, 'admin', '2025-02-19 07:39:37', '', '2025-02-19 07:42:00');
INSERT INTO `gen_table_column` VALUES (443, 27, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 14, 'admin', '2025-02-19 07:39:37', '', '2025-02-19 07:42:00');
INSERT INTO `gen_table_column` VALUES (444, 27, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 15, 'admin', '2025-02-19 07:39:37', '', '2025-02-19 07:42:00');
INSERT INTO `gen_table_column` VALUES (445, 28, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:33');
INSERT INTO `gen_table_column` VALUES (446, 28, 'code', '销售单号', 'varchar(64)', 'String', 'code', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:33');
INSERT INTO `gen_table_column` VALUES (447, 28, 'device_id', '设备编号', 'bigint(20)', 'Long', 'deviceId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 3, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:33');
INSERT INTO `gen_table_column` VALUES (448, 28, 'device_name', '设备名称', 'varchar(64)', 'String', 'deviceName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:33');
INSERT INTO `gen_table_column` VALUES (449, 28, 'device_model', '设备型号', 'varchar(64)', 'String', 'deviceModel', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:33');
INSERT INTO `gen_table_column` VALUES (450, 28, 'device_address', '设备地址', 'varchar(64)', 'String', 'deviceAddress', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 6, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:33');
INSERT INTO `gen_table_column` VALUES (451, 28, 'sales_type', '销售类型', 'varchar(64)', 'String', 'salesType', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', 'beta_device_sales_type', 7, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:33');
INSERT INTO `gen_table_column` VALUES (452, 28, 'sales_id', '销售人员编号', 'bigint(20)', 'Long', 'salesId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 8, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:33');
INSERT INTO `gen_table_column` VALUES (453, 28, 'sales_name', '销售人员名称', 'varchar(64)', 'String', 'salesName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:33');
INSERT INTO `gen_table_column` VALUES (454, 28, 'sales_amount', '销售金额', 'decimal(10,2)', 'BigDecimal', 'salesAmount', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 10, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:33');
INSERT INTO `gen_table_column` VALUES (455, 28, 'device_charger', '设备负责人', 'varchar(64)', 'String', 'deviceCharger', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 11, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:33');
INSERT INTO `gen_table_column` VALUES (456, 28, 'sales_date', '销售时间', 'datetime', 'Date', 'salesDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 12, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:33');
INSERT INTO `gen_table_column` VALUES (457, 28, 'agent_id', '代理商编号', 'bigint(20)', 'Long', 'agentId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 13, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:33');
INSERT INTO `gen_table_column` VALUES (458, 28, 'agent_name', '代理商名称', 'varchar(64)', 'String', 'agentName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 14, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:33');
INSERT INTO `gen_table_column` VALUES (459, 28, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 15, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:34');
INSERT INTO `gen_table_column` VALUES (460, 28, 'customer_name', '客户名称', 'varchar(64)', 'String', 'customerName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 16, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:34');
INSERT INTO `gen_table_column` VALUES (461, 28, 'root_company_name', '总公司名称', 'varchar(64)', 'String', 'rootCompanyName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 17, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:34');
INSERT INTO `gen_table_column` VALUES (462, 28, 'industry_type', '行业类型', 'varchar(64)', 'String', 'industryType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', 'beta_custoemr_industry', 18, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:34');
INSERT INTO `gen_table_column` VALUES (463, 28, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 19, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:34');
INSERT INTO `gen_table_column` VALUES (464, 28, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 20, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:34');
INSERT INTO `gen_table_column` VALUES (465, 28, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 21, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:34');
INSERT INTO `gen_table_column` VALUES (466, 28, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 22, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:34');
INSERT INTO `gen_table_column` VALUES (467, 28, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 23, 'admin', '2025-02-19 07:50:06', '', '2025-02-19 07:51:34');
INSERT INTO `gen_table_column` VALUES (468, 29, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:39');
INSERT INTO `gen_table_column` VALUES (469, 29, 'statistic_date', '统计日期', 'datetime', 'Date', 'statisticDate', '0', '0', '1', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 2, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:39');
INSERT INTO `gen_table_column` VALUES (470, 29, 'agent_id', '代理商编号', 'bigint(20)', 'Long', 'agentId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 3, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:39');
INSERT INTO `gen_table_column` VALUES (471, 29, 'agent_name', '代理商名称', 'varchar(64)', 'String', 'agentName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:39');
INSERT INTO `gen_table_column` VALUES (472, 29, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 5, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:39');
INSERT INTO `gen_table_column` VALUES (473, 29, 'customer_name', '客户名称', 'varchar(64)', 'String', 'customerName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:39');
INSERT INTO `gen_table_column` VALUES (474, 29, 'device_id', '设备编号', 'bigint(20)', 'Long', 'deviceId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 7, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:39');
INSERT INTO `gen_table_column` VALUES (475, 29, 'device_name', '设备名称', 'varchar(64)', 'String', 'deviceName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 8, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:39');
INSERT INTO `gen_table_column` VALUES (476, 29, 'gas_use', '用气量', 'decimal(10,2)', 'BigDecimal', 'gasUse', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 9, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:40');
INSERT INTO `gen_table_column` VALUES (477, 29, 'power_use', '用电量', 'decimal(10,2)', 'BigDecimal', 'powerUse', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 10, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:40');
INSERT INTO `gen_table_column` VALUES (478, 29, 'running_time', '运行时长', 'decimal(10,2)', 'BigDecimal', 'runningTime', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 11, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:40');
INSERT INTO `gen_table_column` VALUES (479, 29, 'idle_time', '空闲时长', 'decimal(10,2)', 'BigDecimal', 'idleTime', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 12, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:40');
INSERT INTO `gen_table_column` VALUES (480, 29, 'fault_time', '故障时长', 'decimal(10,2)', 'BigDecimal', 'faultTime', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 13, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:40');
INSERT INTO `gen_table_column` VALUES (481, 29, 'offline_time', '离线时长', 'decimal(10,2)', 'BigDecimal', 'offlineTime', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 14, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:40');
INSERT INTO `gen_table_column` VALUES (482, 29, 'temp_1_time', '温度-80℃到-70℃时长', 'decimal(10,2)', 'BigDecimal', 'temp1Time', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 15, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:40');
INSERT INTO `gen_table_column` VALUES (483, 29, 'temp_2_time', '温度-70℃到-40℃时长', 'decimal(10,2)', 'BigDecimal', 'temp2Time', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 16, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:40');
INSERT INTO `gen_table_column` VALUES (484, 29, 'temp_3_time', '温度-40℃到-20℃时长', 'decimal(10,2)', 'BigDecimal', 'temp3Time', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 17, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:40');
INSERT INTO `gen_table_column` VALUES (485, 29, 'temp_4_time', '温度-20℃到0℃时长', 'decimal(10,2)', 'BigDecimal', 'temp4Time', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 18, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:40');
INSERT INTO `gen_table_column` VALUES (486, 29, 'temp_5_time', '温度0℃到10℃时长', 'decimal(10,2)', 'BigDecimal', 'temp5Time', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 19, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:40');
INSERT INTO `gen_table_column` VALUES (487, 29, 'temp_6_time', '温度大于10℃时长', 'decimal(10,2)', 'BigDecimal', 'temp6Time', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 20, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:40');
INSERT INTO `gen_table_column` VALUES (488, 29, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 21, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:40');
INSERT INTO `gen_table_column` VALUES (489, 29, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 22, 'admin', '2025-02-19 08:02:44', '', '2025-02-19 08:03:40');
INSERT INTO `gen_table_column` VALUES (490, 29, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 23, 'admin', '2025-02-19 08:02:45', '', '2025-02-19 08:03:40');
INSERT INTO `gen_table_column` VALUES (491, 29, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 24, 'admin', '2025-02-19 08:02:45', '', '2025-02-19 08:03:40');
INSERT INTO `gen_table_column` VALUES (492, 29, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 25, 'admin', '2025-02-19 08:02:45', '', '2025-02-19 08:03:40');
INSERT INTO `gen_table_column` VALUES (493, 30, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (494, 30, 'statistic_date', '统计日期', 'datetime', 'Date', 'statisticDate', '0', '0', '1', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 2, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (495, 30, 'agent_id', '代理商编号', 'bigint(20)', 'Long', 'agentId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 3, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (496, 30, 'agent_name', '代理商名称', 'varchar(64)', 'String', 'agentName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (497, 30, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 5, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (498, 30, 'customer_name', '客户名称', 'varchar(64)', 'String', 'customerName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (499, 30, 'device_id', '设备编号', 'bigint(20)', 'Long', 'deviceId', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 7, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (500, 30, 'device_name', '设备名称', 'varchar(64)', 'String', 'deviceName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 8, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (501, 30, 'pdp_max', 'PDP露点峰值', 'decimal(10,2)', 'BigDecimal', 'pdpMax', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 9, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (502, 30, 'pdp_min', 'PDP露点低值', 'decimal(10,2)', 'BigDecimal', 'pdpMin', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 10, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (503, 30, 'pdp_avg', 'PDP露点平均值', 'decimal(10,2)', 'BigDecimal', 'pdpAvg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 11, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (504, 30, 'flow_max', '流量峰值', 'decimal(10,2)', 'BigDecimal', 'flowMax', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 12, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (505, 30, 'flow_min', '最小流量低值', 'decimal(10,2)', 'BigDecimal', 'flowMin', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 13, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (506, 30, 'flow_avg', '流量平均值', 'decimal(10,2)', 'BigDecimal', 'flowAvg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 14, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (507, 30, 'flow_total', '流量总量', 'decimal(10,2)', 'BigDecimal', 'flowTotal', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 15, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (508, 30, 'power_max', '用电量峰值', 'decimal(10,2)', 'BigDecimal', 'powerMax', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 16, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (509, 30, 'power_min', '用电量低值', 'decimal(10,2)', 'BigDecimal', 'powerMin', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 17, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (510, 30, 'power_avg', '用电量平均值', 'decimal(10,2)', 'BigDecimal', 'powerAvg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 18, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (511, 30, 'power_total', '用电总量', 'decimal(10,2)', 'BigDecimal', 'powerTotal', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 19, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (512, 30, 'in_air_temp_max', '进气温度峰值', 'decimal(10,2)', 'BigDecimal', 'inAirTempMax', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 20, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (513, 30, 'in_air_temp_min', '进气温度低值', 'decimal(10,2)', 'BigDecimal', 'inAirTempMin', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 21, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (514, 30, 'in_air_temp_avg', '进气温度平均值', 'decimal(10,2)', 'BigDecimal', 'inAirTempAvg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 22, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (515, 30, 'work_pressure', '工作压力', 'decimal(10,2)', 'BigDecimal', 'workPressure', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 23, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (516, 30, 'work_pressure_max', '工作压力峰值', 'decimal(10,2)', 'BigDecimal', 'workPressureMax', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 24, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:11');
INSERT INTO `gen_table_column` VALUES (517, 30, 'work_pressure_min', '工作压力低值', 'decimal(10,2)', 'BigDecimal', 'workPressureMin', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 25, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:12');
INSERT INTO `gen_table_column` VALUES (518, 30, 'work_pressure_avg', '工作压力平均值', 'decimal(10,2)', 'BigDecimal', 'workPressureAvg', '0', '0', '1', '1', '1', '1', '0', 'EQ', 'input', '', 26, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:12');
INSERT INTO `gen_table_column` VALUES (519, 30, 'del_flag', '删除标志（0代表存在 2代表删除）', 'char(1)', 'String', 'delFlag', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 27, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:12');
INSERT INTO `gen_table_column` VALUES (520, 30, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 28, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:12');
INSERT INTO `gen_table_column` VALUES (521, 30, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 29, 'admin', '2025-02-19 08:12:26', '', '2025-02-19 08:13:12');
INSERT INTO `gen_table_column` VALUES (522, 30, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 30, 'admin', '2025-02-19 08:12:27', '', '2025-02-19 08:13:12');
INSERT INTO `gen_table_column` VALUES (523, 30, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 31, 'admin', '2025-02-19 08:12:27', '', '2025-02-19 08:13:12');

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
  `config_id` int(5) NOT NULL AUTO_INCREMENT COMMENT '参数主键',
  `config_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '参数名称',
  `config_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '参数键名',
  `config_value` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '参数键值',
  `config_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'N' COMMENT '系统内置（Y是 N否）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`config_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '参数配置表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-blue', 'Y', 'admin', '2025-02-14 22:36:21', '', NULL, '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO `sys_config` VALUES (2, '用户管理-账号初始密码', 'sys.user.initPassword', '123456', 'Y', 'admin', '2025-02-14 22:36:21', '', NULL, '初始化密码 123456');
INSERT INTO `sys_config` VALUES (3, '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-light', 'Y', 'admin', '2025-02-14 22:36:21', '', NULL, '深色主题theme-dark，浅色主题theme-light');
INSERT INTO `sys_config` VALUES (4, '账号自助-验证码开关', 'sys.account.captchaEnabled', 'false', 'Y', 'admin', '2025-02-14 22:36:21', '', NULL, '是否开启验证码功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (5, '账号自助-是否开启用户注册功能', 'sys.account.registerUser', 'false', 'Y', 'admin', '2025-02-14 22:36:21', '', NULL, '是否开启注册用户功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (6, '用户登录-黑名单列表', 'sys.login.blackIPList', '', 'Y', 'admin', '2025-02-14 22:36:21', '', NULL, '设置登录IP黑名单限制，多个匹配项以;分隔，支持匹配（*通配、网段）');

-- ----------------------------
-- Table structure for sys_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_dept`;
CREATE TABLE `sys_dept`  (
  `dept_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '部门id',
  `parent_id` bigint(20) NULL DEFAULT 0 COMMENT '父部门id',
  `ancestors` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '祖级列表',
  `dept_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '部门名称',
  `order_num` int(4) NULL DEFAULT 0 COMMENT '显示顺序',
  `leader` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '负责人',
  `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系电话',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '部门状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`dept_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '部门表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
INSERT INTO `sys_dept` VALUES (100, 0, '0', '谷雨科技', 0, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2025-02-14 22:36:21', '', NULL);
INSERT INTO `sys_dept` VALUES (101, 100, '0,100', '深圳总公司', 1, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2025-02-14 22:36:21', '', NULL);
INSERT INTO `sys_dept` VALUES (102, 100, '0,100', '长沙分公司', 2, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2025-02-14 22:36:21', '', NULL);
INSERT INTO `sys_dept` VALUES (103, 101, '0,100,101', '研发部门', 1, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2025-02-14 22:36:21', '', NULL);
INSERT INTO `sys_dept` VALUES (104, 101, '0,100,101', '市场部门', 2, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2025-02-14 22:36:21', '', NULL);
INSERT INTO `sys_dept` VALUES (105, 101, '0,100,101', '测试部门', 3, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2025-02-14 22:36:21', '', NULL);
INSERT INTO `sys_dept` VALUES (106, 101, '0,100,101', '财务部门', 4, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2025-02-14 22:36:21', '', NULL);
INSERT INTO `sys_dept` VALUES (107, 101, '0,100,101', '运维部门', 5, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2025-02-14 22:36:21', '', NULL);
INSERT INTO `sys_dept` VALUES (108, 102, '0,100,102', '市场部门', 1, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2025-02-14 22:36:21', '', NULL);
INSERT INTO `sys_dept` VALUES (109, 102, '0,100,102', '财务部门', 2, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2025-02-14 22:36:21', '', NULL);

-- ----------------------------
-- Table structure for sys_dict_data
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_data`;
CREATE TABLE `sys_dict_data`  (
  `dict_code` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '字典编码',
  `dict_sort` int(4) NULL DEFAULT 0 COMMENT '字典排序',
  `dict_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典标签',
  `dict_value` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典键值',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典类型',
  `css_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '样式属性（其他样式扩展）',
  `list_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '表格回显样式',
  `is_default` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'N' COMMENT '是否默认（Y是 N否）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 154 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '字典数据表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
INSERT INTO `sys_dict_data` VALUES (1, 1, '男', '0', 'sys_user_sex', '', '', 'Y', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '性别男');
INSERT INTO `sys_dict_data` VALUES (2, 2, '女', '1', 'sys_user_sex', '', '', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '性别女');
INSERT INTO `sys_dict_data` VALUES (3, 3, '未知', '2', 'sys_user_sex', '', '', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '性别未知');
INSERT INTO `sys_dict_data` VALUES (4, 1, '显示', '0', 'sys_show_hide', '', 'primary', 'Y', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '显示菜单');
INSERT INTO `sys_dict_data` VALUES (5, 2, '隐藏', '1', 'sys_show_hide', '', 'danger', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '隐藏菜单');
INSERT INTO `sys_dict_data` VALUES (6, 1, '正常', '0', 'sys_normal_disable', '', 'primary', 'Y', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (7, 2, '停用', '1', 'sys_normal_disable', '', 'danger', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (8, 1, '正常', '0', 'sys_job_status', '', 'primary', 'Y', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (9, 2, '暂停', '1', 'sys_job_status', '', 'danger', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (10, 1, '默认', 'DEFAULT', 'sys_job_group', '', '', 'Y', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '默认分组');
INSERT INTO `sys_dict_data` VALUES (11, 2, '系统', 'SYSTEM', 'sys_job_group', '', '', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '系统分组');
INSERT INTO `sys_dict_data` VALUES (12, 1, '是', 'Y', 'sys_yes_no', '', 'primary', 'Y', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '系统默认是');
INSERT INTO `sys_dict_data` VALUES (13, 2, '否', 'N', 'sys_yes_no', '', 'danger', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '系统默认否');
INSERT INTO `sys_dict_data` VALUES (14, 1, '通知', '1', 'sys_notice_type', '', 'warning', 'Y', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '通知');
INSERT INTO `sys_dict_data` VALUES (15, 2, '公告', '2', 'sys_notice_type', '', 'success', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '公告');
INSERT INTO `sys_dict_data` VALUES (16, 1, '正常', '0', 'sys_notice_status', '', 'primary', 'Y', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (17, 2, '关闭', '1', 'sys_notice_status', '', 'danger', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '关闭状态');
INSERT INTO `sys_dict_data` VALUES (18, 99, '其他', '0', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '其他操作');
INSERT INTO `sys_dict_data` VALUES (19, 1, '新增', '1', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '新增操作');
INSERT INTO `sys_dict_data` VALUES (20, 2, '修改', '2', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '修改操作');
INSERT INTO `sys_dict_data` VALUES (21, 3, '删除', '3', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '删除操作');
INSERT INTO `sys_dict_data` VALUES (22, 4, '授权', '4', 'sys_oper_type', '', 'primary', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '授权操作');
INSERT INTO `sys_dict_data` VALUES (23, 5, '导出', '5', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '导出操作');
INSERT INTO `sys_dict_data` VALUES (24, 6, '导入', '6', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '导入操作');
INSERT INTO `sys_dict_data` VALUES (25, 7, '强退', '7', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '强退操作');
INSERT INTO `sys_dict_data` VALUES (26, 8, '生成代码', '8', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '生成操作');
INSERT INTO `sys_dict_data` VALUES (27, 9, '清空数据', '9', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '清空操作');
INSERT INTO `sys_dict_data` VALUES (28, 1, '成功', '0', 'sys_common_status', '', 'primary', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (29, 2, '失败', '1', 'sys_common_status', '', 'danger', 'N', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (100, 0, '已拒绝', '已拒绝', 'beta_approval_status', NULL, 'danger', 'N', '0', 'admin', '2025-02-18 05:32:24', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (101, 0, '已通过', '已通过', 'beta_approval_status', NULL, 'success', 'N', '0', 'admin', '2025-02-18 05:32:36', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (102, 0, '审批中', '审批中', 'beta_approval_status', NULL, 'primary', 'N', '0', 'admin', '2025-02-18 05:32:46', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (103, 0, '回访', '回访', 'beta_revisit_type', NULL, 'default', 'N', '0', 'admin', '2025-02-18 05:49:24', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (104, 0, '巡检', '巡检', 'beta_revisit_type', NULL, 'default', 'N', '0', 'admin', '2025-02-18 05:49:31', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (105, 0, '电话回访', '电话回访', 'beta_revisit_method', NULL, 'default', 'N', '0', 'admin', '2025-02-18 05:50:10', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (106, 0, '上门回访', '上门回访', 'beta_revisit_method', NULL, 'default', 'N', '0', 'admin', '2025-02-18 05:50:17', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (107, 0, '空压机', '空压机', 'beta_product_flag', NULL, 'default', 'N', '0', 'admin', '2025-02-18 08:54:01', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (108, 0, '干燥机', '干燥机', 'beta_product_flag', NULL, 'default', 'N', '0', 'admin', '2025-02-18 08:54:08', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (109, 0, '传感器', '传感器', 'beta_product_flag', NULL, 'default', 'N', '0', 'admin', '2025-02-18 08:54:49', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (110, 0, 'BCD码', 'BCD码', 'beta_hardware_data_type', NULL, 'default', 'N', '0', 'admin', '2025-02-18 09:34:40', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (111, 0, '时间12位', '时间12位', 'beta_hardware_data_type', NULL, 'default', 'N', '0', 'admin', '2025-02-18 09:34:53', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (112, 0, '时间戳', '时间戳', 'beta_hardware_data_type', NULL, 'default', 'N', '0', 'admin', '2025-02-18 09:35:07', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (113, 0, '无符号整数', '无符号整数', 'beta_hardware_data_type', NULL, 'default', 'N', '0', 'admin', '2025-02-18 09:35:18', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (114, 0, '有符号整数', '有符号整数', 'beta_hardware_data_type', NULL, 'default', 'N', '0', 'admin', '2025-02-18 09:35:27', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (115, 0, '浮点值', '浮点值', 'beta_hardware_data_type', NULL, 'default', 'N', '0', 'admin', '2025-02-18 09:35:38', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (116, 0, '位序值', '位序值', 'beta_hardware_data_type', NULL, 'default', 'N', '0', 'admin', '2025-02-18 09:35:48', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (117, 0, '直销', '直销', 'beta_device_sales_type', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:16:35', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (118, 0, '渠道', '渠道', 'beta_device_sales_type', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:16:43', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (119, 0, '国际', '国际', 'beta_device_sales_type', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:16:50', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (120, 0, '正常', '正常', 'beta_device_status', NULL, 'success', 'N', '0', 'admin', '2025-02-19 05:23:52', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (121, 0, '离线', '离线', 'beta_device_status', NULL, 'warning', 'N', '0', 'admin', '2025-02-19 05:24:10', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (122, 0, '故障', '故障', 'beta_device_status', NULL, 'danger', 'N', '0', 'admin', '2025-02-19 05:24:18', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (123, 0, '否', '0', 'sys_int_yes_no', NULL, 'info', 'N', '0', 'admin', '2025-02-19 05:25:21', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (124, 0, '是', '1', 'sys_int_yes_no', NULL, 'success', 'N', '0', 'admin', '2025-02-19 05:25:29', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (125, 0, '电厂', '电厂', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:27:53', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (126, 0, '汽车制造', '汽车制造', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:28:00', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (127, 0, '电子', '电子', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:28:05', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (128, 0, '电池', '电池', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:28:12', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (129, 0, '制药', '制药', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:28:19', 'admin', '2025-02-19 05:28:26', NULL);
INSERT INTO `sys_dict_data` VALUES (130, 0, '食品', '食品', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:28:32', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (131, 0, '包装纸业', '包装纸业', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:28:38', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (132, 0, '橡胶', '橡胶', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:28:44', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (133, 0, '化工', '化工', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:28:50', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (134, 0, '医疗', '医疗', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:28:56', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (135, 0, '铝业', '铝业', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:29:02', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (136, 0, '玻璃', '玻璃', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:29:07', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (137, 0, '烟草', '烟草', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:29:16', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (139, 0, '纺织', '纺织', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:29:38', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (140, 0, '钢铁', '钢铁', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:29:44', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (141, 0, '水泥', '水泥', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:29:50', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (143, 0, '机械', '机械', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:30:09', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (144, 0, '其他', '其他', 'beta_custoemr_industry', NULL, 'default', 'N', '0', 'admin', '2025-02-19 05:30:15', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (145, 0, '故障中', '故障中', 'beta_fault_status', NULL, 'danger', 'N', '0', 'admin', '2025-02-19 07:20:27', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (146, 0, '维修中', '维修中', 'beta_fault_status', NULL, 'info', 'N', '0', 'admin', '2025-02-19 07:20:43', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (147, 0, '已维修', '已维修', 'beta_fault_status', NULL, 'warning', 'N', '0', 'admin', '2025-02-19 07:20:54', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (148, 0, '已结束', '已结束', 'beta_fault_status', NULL, 'success', 'N', '0', 'admin', '2025-02-19 07:21:05', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (149, 0, '调试', '调试', 'beta_fix_type', NULL, 'default', 'N', '0', 'admin', '2025-02-19 07:21:38', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (150, 0, '维修', '维修', 'beta_fix_type', NULL, 'default', 'N', '0', 'admin', '2025-02-19 07:21:45', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (151, 0, '保养', '保养', 'beta_fix_type', NULL, 'default', 'N', '0', 'admin', '2025-02-19 07:21:52', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (152, 0, '待回复', '待回复', 'beta_sequence_apply_status', NULL, 'primary', 'N', '0', 'admin', '2025-02-19 07:41:25', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (153, 0, '已通过', '已通过', 'beta_sequence_apply_status', NULL, 'success', 'N', '0', 'admin', '2025-02-19 07:41:36', '', NULL, NULL);

-- ----------------------------
-- Table structure for sys_dict_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_type`;
CREATE TABLE `sys_dict_type`  (
  `dict_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '字典主键',
  `dict_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典名称',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典类型',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_id`) USING BTREE,
  UNIQUE INDEX `dict_type`(`dict_type`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 112 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '字典类型表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
INSERT INTO `sys_dict_type` VALUES (1, '用户性别', 'sys_user_sex', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '用户性别列表');
INSERT INTO `sys_dict_type` VALUES (2, '菜单状态', 'sys_show_hide', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '菜单状态列表');
INSERT INTO `sys_dict_type` VALUES (3, '系统开关', 'sys_normal_disable', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '系统开关列表');
INSERT INTO `sys_dict_type` VALUES (4, '任务状态', 'sys_job_status', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '任务状态列表');
INSERT INTO `sys_dict_type` VALUES (5, '任务分组', 'sys_job_group', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '任务分组列表');
INSERT INTO `sys_dict_type` VALUES (6, '系统是否', 'sys_yes_no', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '系统是否列表');
INSERT INTO `sys_dict_type` VALUES (7, '通知类型', 'sys_notice_type', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '通知类型列表');
INSERT INTO `sys_dict_type` VALUES (8, '通知状态', 'sys_notice_status', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '通知状态列表');
INSERT INTO `sys_dict_type` VALUES (9, '操作类型', 'sys_oper_type', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '操作类型列表');
INSERT INTO `sys_dict_type` VALUES (10, '系统状态', 'sys_common_status', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '登录状态列表');
INSERT INTO `sys_dict_type` VALUES (100, '贝腾审批状态', 'beta_approval_status', '0', 'admin', '2025-02-18 05:32:02', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (101, '贝腾回访巡检', 'beta_revisit_type', '0', 'admin', '2025-02-18 05:49:09', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (102, '贝腾回访方式', 'beta_revisit_method', '0', 'admin', '2025-02-18 05:49:55', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (103, '贝腾产品标识', 'beta_product_flag', '0', 'admin', '2025-02-18 08:53:50', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (104, '贝腾硬件数据类型', 'beta_hardware_data_type', '0', 'admin', '2025-02-18 09:34:25', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (105, '贝腾设备销售类型', 'beta_device_sales_type', '0', 'admin', '2025-02-19 05:16:18', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (106, '贝腾设备状态', 'beta_device_status', '0', 'admin', '2025-02-19 05:23:22', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (107, '01是否', 'sys_int_yes_no', '0', 'admin', '2025-02-19 05:25:04', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (108, '贝腾客户行业', 'beta_custoemr_industry', '0', 'admin', '2025-02-19 05:27:36', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (109, '贝腾故障状态', 'beta_fault_status', '0', 'admin', '2025-02-19 07:19:53', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (110, '贝腾维修类型', 'beta_fix_type', '0', 'admin', '2025-02-19 07:21:28', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (111, '贝腾序列号申请状态', 'beta_sequence_apply_status', '0', 'admin', '2025-02-19 07:41:03', '', NULL, NULL);

-- ----------------------------
-- Table structure for sys_job
-- ----------------------------
DROP TABLE IF EXISTS `sys_job`;
CREATE TABLE `sys_job`  (
  `job_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '任务ID',
  `job_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '任务名称',
  `job_group` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT 'DEFAULT' COMMENT '任务组名',
  `invoke_target` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调用目标字符串',
  `cron_expression` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'cron执行表达式',
  `misfire_policy` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '3' COMMENT '计划执行错误策略（1立即执行 2执行一次 3放弃执行）',
  `concurrent` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '是否并发执行（0允许 1禁止）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '状态（0正常 1暂停）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '备注信息',
  PRIMARY KEY (`job_id`, `job_name`, `job_group`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '定时任务调度表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_job
-- ----------------------------
INSERT INTO `sys_job` VALUES (1, '系统默认（无参）', 'DEFAULT', 'ryTask.ryNoParams', '0/10 * * * * ?', '3', '1', '1', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_job` VALUES (2, '系统默认（有参）', 'DEFAULT', 'ryTask.ryParams(\'ry\')', '0/15 * * * * ?', '3', '1', '1', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_job` VALUES (3, '系统默认（多参）', 'DEFAULT', 'ryTask.ryMultipleParams(\'ry\', true, 2000L, 316.50D, 100)', '0/20 * * * * ?', '3', '1', '1', 'admin', '2025-02-14 22:36:21', '', NULL, '');

-- ----------------------------
-- Table structure for sys_job_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_job_log`;
CREATE TABLE `sys_job_log`  (
  `job_log_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '任务日志ID',
  `job_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '任务名称',
  `job_group` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '任务组名',
  `invoke_target` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调用目标字符串',
  `job_message` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '日志信息',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '执行状态（0正常 1失败）',
  `exception_info` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '异常信息',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`job_log_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '定时任务调度日志表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_job_log
-- ----------------------------

-- ----------------------------
-- Table structure for sys_logininfor
-- ----------------------------
DROP TABLE IF EXISTS `sys_logininfor`;
CREATE TABLE `sys_logininfor`  (
  `info_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '访问ID',
  `user_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户账号',
  `ipaddr` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '登录IP地址',
  `login_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '登录地点',
  `browser` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '浏览器类型',
  `os` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '操作系统',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '登录状态（0成功 1失败）',
  `msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '提示消息',
  `login_time` datetime NULL DEFAULT NULL COMMENT '访问时间',
  PRIMARY KEY (`info_id`) USING BTREE,
  INDEX `idx_sys_logininfor_s`(`status`) USING BTREE,
  INDEX `idx_sys_logininfor_lt`(`login_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 107 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统访问记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------
INSERT INTO `sys_logininfor` VALUES (100, 'admin', '120.86.33.121', 'XX XX', 'Chrome 13', 'Windows 10', '0', '登录成功', '2025-02-15 00:34:02');
INSERT INTO `sys_logininfor` VALUES (101, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '1', '用户不存在/密码错误', '2025-02-18 05:02:50');
INSERT INTO `sys_logininfor` VALUES (102, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '1', '用户不存在/密码错误', '2025-02-18 05:02:52');
INSERT INTO `sys_logininfor` VALUES (103, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2025-02-18 05:02:56');
INSERT INTO `sys_logininfor` VALUES (104, 'admin', '119.123.133.56', 'XX XX', 'Chrome 12', 'Windows 10', '0', '登录成功', '2025-02-18 10:17:01');
INSERT INTO `sys_logininfor` VALUES (105, 'admin', '119.123.133.56', 'XX XX', 'Chrome 12', 'Windows 10', '0', '登录成功', '2025-02-18 10:18:44');
INSERT INTO `sys_logininfor` VALUES (106, 'admin', '119.123.133.56', 'XX XX', 'Chrome 12', 'Windows 10', '0', '登录成功', '2025-02-18 11:22:15');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `menu_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
  `menu_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '菜单名称',
  `parent_id` bigint(20) NULL DEFAULT 0 COMMENT '父菜单ID',
  `order_num` int(4) NULL DEFAULT 0 COMMENT '显示顺序',
  `path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '路由地址',
  `component` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '组件路径',
  `query` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '路由参数',
  `is_frame` int(1) NULL DEFAULT 1 COMMENT '是否为外链（0是 1否）',
  `is_cache` int(1) NULL DEFAULT 0 COMMENT '是否缓存（0缓存 1不缓存）',
  `menu_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '菜单类型（M目录 C菜单 F按钮）',
  `visible` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '菜单状态（0显示 1隐藏）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '菜单状态（0正常 1停用）',
  `perms` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '权限标识',
  `icon` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '#' COMMENT '菜单图标',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '备注',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2133 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '菜单权限表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, '系统管理', 0, 1000, 'system', NULL, '', 1, 0, 'M', '0', '0', '', 'system', 'admin', '2025-02-14 22:36:21', 'admin', '2025-02-18 08:30:42', '系统管理目录');
INSERT INTO `sys_menu` VALUES (2, '系统监控', 0, 1002, 'monitor', NULL, '', 1, 0, 'M', '0', '0', '', 'monitor', 'admin', '2025-02-14 22:36:21', 'admin', '2025-02-18 08:30:48', '系统监控目录');
INSERT INTO `sys_menu` VALUES (3, '系统工具', 0, 1003, 'tool', NULL, '', 1, 0, 'M', '0', '0', '', 'tool', 'admin', '2025-02-14 22:36:21', 'admin', '2025-02-18 08:30:53', '系统工具目录');
INSERT INTO `sys_menu` VALUES (100, '用户管理', 1, 1, 'user', 'system/user/index', '', 1, 0, 'C', '0', '0', 'system:user:list', 'user', 'admin', '2025-02-14 22:36:21', '', NULL, '用户管理菜单');
INSERT INTO `sys_menu` VALUES (101, '角色管理', 1, 2, 'role', 'system/role/index', '', 1, 0, 'C', '0', '0', 'system:role:list', 'peoples', 'admin', '2025-02-14 22:36:21', '', NULL, '角色管理菜单');
INSERT INTO `sys_menu` VALUES (102, '菜单管理', 1, 3, 'menu', 'system/menu/index', '', 1, 0, 'C', '0', '0', 'system:menu:list', 'tree-table', 'admin', '2025-02-14 22:36:21', '', NULL, '菜单管理菜单');
INSERT INTO `sys_menu` VALUES (103, '部门管理', 1, 4, 'dept', 'system/dept/index', '', 1, 0, 'C', '0', '0', 'system:dept:list', 'tree', 'admin', '2025-02-14 22:36:21', '', NULL, '部门管理菜单');
INSERT INTO `sys_menu` VALUES (104, '岗位管理', 1, 5, 'post', 'system/post/index', '', 1, 0, 'C', '0', '0', 'system:post:list', 'post', 'admin', '2025-02-14 22:36:21', '', NULL, '岗位管理菜单');
INSERT INTO `sys_menu` VALUES (105, '字典管理', 1, 6, 'dict', 'system/dict/index', '', 1, 0, 'C', '0', '0', 'system:dict:list', 'dict', 'admin', '2025-02-14 22:36:21', '', NULL, '字典管理菜单');
INSERT INTO `sys_menu` VALUES (106, '参数设置', 1, 7, 'config', 'system/config/index', '', 1, 0, 'C', '0', '0', 'system:config:list', 'edit', 'admin', '2025-02-14 22:36:21', '', NULL, '参数设置菜单');
INSERT INTO `sys_menu` VALUES (107, '通知公告', 1, 8, 'notice', 'system/notice/index', '', 1, 0, 'C', '0', '0', 'system:notice:list', 'message', 'admin', '2025-02-14 22:36:21', '', NULL, '通知公告菜单');
INSERT INTO `sys_menu` VALUES (108, '日志管理', 1, 9, 'log', '', '', 1, 0, 'M', '0', '0', '', 'log', 'admin', '2025-02-14 22:36:21', '', NULL, '日志管理菜单');
INSERT INTO `sys_menu` VALUES (109, '在线用户', 2, 1, 'online', 'monitor/online/index', '', 1, 0, 'C', '0', '0', 'monitor:online:list', 'online', 'admin', '2025-02-14 22:36:21', '', NULL, '在线用户菜单');
INSERT INTO `sys_menu` VALUES (110, '定时任务', 2, 2, 'job', 'monitor/job/index', '', 1, 0, 'C', '0', '0', 'monitor:job:list', 'job', 'admin', '2025-02-14 22:36:21', '', NULL, '定时任务菜单');
INSERT INTO `sys_menu` VALUES (111, '数据监控', 2, 3, 'druid', 'monitor/druid/index', '', 1, 0, 'C', '0', '0', 'monitor:druid:list', 'druid', 'admin', '2025-02-14 22:36:21', '', NULL, '数据监控菜单');
INSERT INTO `sys_menu` VALUES (112, '服务监控', 2, 4, 'server', 'monitor/server/index', '', 1, 0, 'C', '0', '0', 'monitor:server:list', 'server', 'admin', '2025-02-14 22:36:21', '', NULL, '服务监控菜单');
INSERT INTO `sys_menu` VALUES (113, '缓存监控', 2, 5, 'cache', 'monitor/cache/index', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis', 'admin', '2025-02-14 22:36:21', '', NULL, '缓存监控菜单');
INSERT INTO `sys_menu` VALUES (114, '缓存列表', 2, 6, 'cacheList', 'monitor/cache/list', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis-list', 'admin', '2025-02-14 22:36:21', '', NULL, '缓存列表菜单');
INSERT INTO `sys_menu` VALUES (115, '表单构建', 3, 1, 'build', 'tool/build/index', '', 1, 0, 'C', '0', '0', 'tool:build:list', 'build', 'admin', '2025-02-14 22:36:21', '', NULL, '表单构建菜单');
INSERT INTO `sys_menu` VALUES (116, '代码生成', 3, 2, 'gen', 'tool/gen/index', '', 1, 0, 'C', '0', '0', 'tool:gen:list', 'code', 'admin', '2025-02-14 22:36:21', '', NULL, '代码生成菜单');
INSERT INTO `sys_menu` VALUES (117, '系统接口', 3, 3, 'swagger', 'tool/swagger/index', '', 1, 0, 'C', '0', '0', 'tool:swagger:list', 'swagger', 'admin', '2025-02-14 22:36:21', '', NULL, '系统接口菜单');
INSERT INTO `sys_menu` VALUES (500, '操作日志', 108, 1, 'operlog', 'monitor/operlog/index', '', 1, 0, 'C', '0', '0', 'monitor:operlog:list', 'form', 'admin', '2025-02-14 22:36:21', '', NULL, '操作日志菜单');
INSERT INTO `sys_menu` VALUES (501, '登录日志', 108, 2, 'logininfor', 'monitor/logininfor/index', '', 1, 0, 'C', '0', '0', 'monitor:logininfor:list', 'logininfor', 'admin', '2025-02-14 22:36:21', '', NULL, '登录日志菜单');
INSERT INTO `sys_menu` VALUES (1000, '用户查询', 100, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:user:query', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1001, '用户新增', 100, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:user:add', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1002, '用户修改', 100, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:user:edit', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1003, '用户删除', 100, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:user:remove', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1004, '用户导出', 100, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:user:export', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1005, '用户导入', 100, 6, '', '', '', 1, 0, 'F', '0', '0', 'system:user:import', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1006, '重置密码', 100, 7, '', '', '', 1, 0, 'F', '0', '0', 'system:user:resetPwd', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1007, '角色查询', 101, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:role:query', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1008, '角色新增', 101, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:role:add', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1009, '角色修改', 101, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:role:edit', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1010, '角色删除', 101, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:role:remove', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1011, '角色导出', 101, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:role:export', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1012, '菜单查询', 102, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:query', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1013, '菜单新增', 102, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:add', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1014, '菜单修改', 102, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:edit', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1015, '菜单删除', 102, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:remove', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1016, '部门查询', 103, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:query', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1017, '部门新增', 103, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:add', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1018, '部门修改', 103, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:edit', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1019, '部门删除', 103, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:remove', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1020, '岗位查询', 104, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:post:query', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1021, '岗位新增', 104, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:post:add', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1022, '岗位修改', 104, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:post:edit', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1023, '岗位删除', 104, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:post:remove', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1024, '岗位导出', 104, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:post:export', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1025, '字典查询', 105, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:query', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1026, '字典新增', 105, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:add', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1027, '字典修改', 105, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:edit', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1028, '字典删除', 105, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:remove', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1029, '字典导出', 105, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:export', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1030, '参数查询', 106, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:query', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1031, '参数新增', 106, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:add', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1032, '参数修改', 106, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1033, '参数删除', 106, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:remove', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1034, '参数导出', 106, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:export', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1035, '公告查询', 107, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:query', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1036, '公告新增', 107, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:add', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1037, '公告修改', 107, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:edit', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1038, '公告删除', 107, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:remove', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1039, '操作查询', 500, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:query', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1040, '操作删除', 500, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:remove', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1041, '日志导出', 500, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:export', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1042, '登录查询', 501, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:query', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1043, '登录删除', 501, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:remove', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1044, '日志导出', 501, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:export', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1045, '账户解锁', 501, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:unlock', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1046, '在线查询', 109, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:query', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1047, '批量强退', 109, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:batchLogout', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1048, '单条强退', 109, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:forceLogout', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1049, '任务查询', 110, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:query', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1050, '任务新增', 110, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:add', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1051, '任务修改', 110, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:edit', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1052, '任务删除', 110, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:remove', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1053, '状态修改', 110, 5, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:changeStatus', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1054, '任务导出', 110, 6, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:export', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1055, '生成查询', 116, 1, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:query', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1056, '生成修改', 116, 2, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:edit', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1057, '生成删除', 116, 3, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:remove', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1058, '导入代码', 116, 4, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:import', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1059, '预览代码', 116, 5, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:preview', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1060, '生成代码', 116, 6, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:code', '#', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1061, '错误日志', 108, 3, 'errorlog', 'monitor/errorlog/index', '', 1, 0, 'C', '0', '0', 'errorlog', 'bug', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2000, '审批中心', 0, 100, '/approval_center', NULL, NULL, 1, 0, 'M', '0', '0', '', '#', 'admin', '2025-02-14 22:38:45', 'admin', '2025-02-18 08:31:02', '');
INSERT INTO `sys_menu` VALUES (2001, '设备管理', 0, 200, '/device_manage', NULL, NULL, 1, 0, 'M', '0', '0', '', '#', 'admin', '2025-02-14 22:39:05', 'admin', '2025-02-18 08:31:18', '');
INSERT INTO `sys_menu` VALUES (2002, '设备监控', 0, 300, '/device_monitor', NULL, NULL, 1, 0, 'M', '0', '0', '', '#', 'admin', '2025-02-14 22:41:11', 'admin', '2025-02-18 08:31:27', '');
INSERT INTO `sys_menu` VALUES (2003, '售后服务', 0, 500, '/after_sale', NULL, NULL, 1, 0, 'M', '0', '0', '', '#', 'admin', '2025-02-14 22:42:25', 'admin', '2025-02-18 08:31:52', '');
INSERT INTO `sys_menu` VALUES (2004, '统计报表', 0, 600, '/statistic_report', NULL, NULL, 1, 0, 'M', '0', '0', '', '#', 'admin', '2025-02-14 22:44:21', 'admin', '2025-02-18 08:32:06', '');
INSERT INTO `sys_menu` VALUES (2005, '基础数据', 0, 700, '/basic', NULL, NULL, 1, 0, 'M', '0', '0', '', '#', 'admin', '2025-02-14 23:19:15', 'admin', '2025-02-18 08:32:16', '');
INSERT INTO `sys_menu` VALUES (2006, '代理商', 2005, 1, 'agent', 'business/agent/index', NULL, 1, 0, 'C', '0', '0', 'business:agent:list', '#', 'admin', '2025-02-14 23:22:02', '', NULL, '代理商菜单');
INSERT INTO `sys_menu` VALUES (2007, '代理商查询', 2006, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:agent:query', '#', 'admin', '2025-02-14 23:22:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2008, '代理商新增', 2006, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:agent:add', '#', 'admin', '2025-02-14 23:22:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2009, '代理商修改', 2006, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:agent:edit', '#', 'admin', '2025-02-14 23:22:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2010, '代理商删除', 2006, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:agent:remove', '#', 'admin', '2025-02-14 23:22:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2011, '代理商导出', 2006, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:agent:export', '#', 'admin', '2025-02-14 23:22:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2012, '售后工程师', 2005, 1, 'after_sale', 'business/after_sale/index', NULL, 1, 0, 'C', '0', '0', 'business:after_sale:list', '#', 'admin', '2025-02-14 23:40:27', '', NULL, '售后工程师菜单');
INSERT INTO `sys_menu` VALUES (2013, '售后工程师查询', 2012, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:after_sale:query', '#', 'admin', '2025-02-14 23:40:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2014, '售后工程师新增', 2012, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:after_sale:add', '#', 'admin', '2025-02-14 23:40:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2015, '售后工程师修改', 2012, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:after_sale:edit', '#', 'admin', '2025-02-14 23:40:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2016, '售后工程师删除', 2012, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:after_sale:remove', '#', 'admin', '2025-02-14 23:40:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2017, '售后工程师导出', 2012, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:after_sale:export', '#', 'admin', '2025-02-14 23:40:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2018, '员工', 2005, 1, 'employee', 'business/employee/index', NULL, 1, 0, 'C', '0', '0', 'business:employee:list', '#', 'admin', '2025-02-14 23:40:39', '', NULL, '员工菜单');
INSERT INTO `sys_menu` VALUES (2019, '员工查询', 2018, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:employee:query', '#', 'admin', '2025-02-14 23:40:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2020, '员工新增', 2018, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:employee:add', '#', 'admin', '2025-02-14 23:40:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2021, '员工修改', 2018, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:employee:edit', '#', 'admin', '2025-02-14 23:40:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2022, '员工删除', 2018, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:employee:remove', '#', 'admin', '2025-02-14 23:40:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2023, '员工导出', 2018, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:employee:export', '#', 'admin', '2025-02-14 23:40:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2024, '终端客户', 2005, 1, 'end_customer', 'business/end_customer/index', NULL, 1, 0, 'C', '0', '0', 'business:end_customer:list', '#', 'admin', '2025-02-14 23:40:47', '', NULL, '终端客户菜单');
INSERT INTO `sys_menu` VALUES (2025, '终端客户查询', 2024, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:end_customer:query', '#', 'admin', '2025-02-14 23:40:47', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2026, '终端客户新增', 2024, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:end_customer:add', '#', 'admin', '2025-02-14 23:40:47', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2027, '终端客户修改', 2024, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:end_customer:edit', '#', 'admin', '2025-02-14 23:40:47', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2028, '终端客户删除', 2024, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:end_customer:remove', '#', 'admin', '2025-02-14 23:40:47', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2029, '终端客户导出', 2024, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:end_customer:export', '#', 'admin', '2025-02-14 23:40:47', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2030, '维修工程师', 2005, 1, 'engineer_repair', 'business/engineer_repair/index', NULL, 1, 0, 'C', '0', '0', 'business:engineer_repair:list', '#', 'admin', '2025-02-14 23:40:55', '', NULL, '维修工程师菜单');
INSERT INTO `sys_menu` VALUES (2031, '维修工程师查询', 2030, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:engineer_repair:query', '#', 'admin', '2025-02-14 23:40:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2032, '维修工程师新增', 2030, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:engineer_repair:add', '#', 'admin', '2025-02-14 23:40:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2033, '维修工程师修改', 2030, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:engineer_repair:edit', '#', 'admin', '2025-02-14 23:40:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2034, '维修工程师删除', 2030, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:engineer_repair:remove', '#', 'admin', '2025-02-14 23:40:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2035, '维修工程师导出', 2030, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:engineer_repair:export', '#', 'admin', '2025-02-14 23:40:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2036, '销售人员', 2005, 1, 'sales', 'business/sales/index', NULL, 1, 0, 'C', '0', '0', 'business:sales:list', '#', 'admin', '2025-02-14 23:41:04', '', NULL, '销售人员菜单');
INSERT INTO `sys_menu` VALUES (2037, '销售人员查询', 2036, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sales:query', '#', 'admin', '2025-02-14 23:41:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2038, '销售人员新增', 2036, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sales:add', '#', 'admin', '2025-02-14 23:41:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2039, '销售人员修改', 2036, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sales:edit', '#', 'admin', '2025-02-14 23:41:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2040, '销售人员删除', 2036, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sales:remove', '#', 'admin', '2025-02-14 23:41:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2041, '销售人员导出', 2036, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sales:export', '#', 'admin', '2025-02-14 23:41:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2042, '知识库', 0, 800, 'knowledge', 'business/knowledge/index', NULL, 1, 0, 'C', '0', '0', 'business:knowledge:list', '#', 'admin', '2025-02-18 05:08:44', 'admin', '2025-02-18 08:32:23', '知识库菜单');
INSERT INTO `sys_menu` VALUES (2043, '知识库查询', 2042, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:knowledge:query', '#', 'admin', '2025-02-18 05:08:44', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2044, '知识库新增', 2042, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:knowledge:add', '#', 'admin', '2025-02-18 05:08:44', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2045, '知识库修改', 2042, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:knowledge:edit', '#', 'admin', '2025-02-18 05:08:44', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2046, '知识库删除', 2042, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:knowledge:remove', '#', 'admin', '2025-02-18 05:08:44', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2047, '知识库导出', 2042, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:knowledge:export', '#', 'admin', '2025-02-18 05:08:44', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2048, '审批配置', 2000, 1, 'approval', 'business/approval/index', NULL, 1, 0, 'C', '0', '0', 'business:approval:list', '#', 'admin', '2025-02-18 05:18:31', '', NULL, '审批配置菜单');
INSERT INTO `sys_menu` VALUES (2049, '审批配置查询', 2048, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:approval:query', '#', 'admin', '2025-02-18 05:18:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2050, '审批配置新增', 2048, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:approval:add', '#', 'admin', '2025-02-18 05:18:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2051, '审批配置修改', 2048, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:approval:edit', '#', 'admin', '2025-02-18 05:18:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2052, '审批配置删除', 2048, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:approval:remove', '#', 'admin', '2025-02-18 05:18:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2053, '审批配置导出', 2048, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:approval:export', '#', 'admin', '2025-02-18 05:18:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2054, '审批单流程', 2000, 1, 'approval_order_process', 'business/approval_order_process/index', NULL, 1, 0, 'C', '0', '0', 'business:approval_order_process:list', '#', 'admin', '2025-02-18 05:34:59', 'admin', '2025-02-18 05:36:51', '审批单流程菜单');
INSERT INTO `sys_menu` VALUES (2055, '审批单流程查询', 2054, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:approval_order_process:query', '#', 'admin', '2025-02-18 05:34:59', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2056, '审批单流程新增', 2054, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:approval_order_process:add', '#', 'admin', '2025-02-18 05:34:59', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2057, '审批单流程修改', 2054, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:approval_order_process:edit', '#', 'admin', '2025-02-18 05:34:59', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2058, '审批单流程删除', 2054, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:approval_order_process:remove', '#', 'admin', '2025-02-18 05:34:59', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2059, '审批单流程导出', 2054, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:approval_order_process:export', '#', 'admin', '2025-02-18 05:34:59', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2060, '回访巡检保养', 2003, 1, 'revisit', 'business/revisit/index', NULL, 1, 0, 'C', '0', '0', 'business:revisit:list', '#', 'admin', '2025-02-18 05:51:44', '', NULL, '回访巡检保养菜单');
INSERT INTO `sys_menu` VALUES (2061, '回访巡检保养查询', 2060, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:revisit:query', '#', 'admin', '2025-02-18 05:51:44', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2062, '回访巡检保养新增', 2060, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:revisit:add', '#', 'admin', '2025-02-18 05:51:44', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2063, '回访巡检保养修改', 2060, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:revisit:edit', '#', 'admin', '2025-02-18 05:51:44', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2064, '回访巡检保养删除', 2060, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:revisit:remove', '#', 'admin', '2025-02-18 05:51:44', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2065, '回访巡检保养导出', 2060, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:revisit:export', '#', 'admin', '2025-02-18 05:51:44', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2066, '项目监控', 0, 400, '/project_monitor', NULL, NULL, 1, 0, 'M', '0', '0', '', '#', 'admin', '2025-02-18 08:30:28', 'admin', '2025-02-18 08:31:39', '');
INSERT INTO `sys_menu` VALUES (2067, '生产管理', 2066, 1, 'product_monitor', 'business/product_monitor/index', NULL, 1, 0, 'C', '0', '0', 'business:product_monitor:list', '#', 'admin', '2025-02-18 08:33:29', '', NULL, '生产管理菜单');
INSERT INTO `sys_menu` VALUES (2068, '生产管理查询', 2067, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:product_monitor:query', '#', 'admin', '2025-02-18 08:33:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2069, '生产管理新增', 2067, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:product_monitor:add', '#', 'admin', '2025-02-18 08:33:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2070, '生产管理修改', 2067, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:product_monitor:edit', '#', 'admin', '2025-02-18 08:33:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2071, '生产管理删除', 2067, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:product_monitor:remove', '#', 'admin', '2025-02-18 08:33:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2072, '生产管理导出', 2067, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:product_monitor:export', '#', 'admin', '2025-02-18 08:33:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2073, '产品管理', 2001, 1, 'product', 'business/product/index', NULL, 1, 0, 'C', '0', '0', 'business:product:list', '#', 'admin', '2025-02-18 08:57:37', 'admin', '2025-02-18 09:31:29', '产品菜单');
INSERT INTO `sys_menu` VALUES (2074, '产品查询', 2073, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:product:query', '#', 'admin', '2025-02-18 08:57:37', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2075, '产品新增', 2073, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:product:add', '#', 'admin', '2025-02-18 08:57:37', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2076, '产品修改', 2073, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:product:edit', '#', 'admin', '2025-02-18 08:57:37', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2077, '产品删除', 2073, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:product:remove', '#', 'admin', '2025-02-18 08:57:37', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2078, '产品导出', 2073, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:product:export', '#', 'admin', '2025-02-18 08:57:37', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2079, '硬件管理', 2001, 1, 'hardware', 'business/hardware/index', NULL, 1, 0, 'C', '0', '0', 'business:hardware:list', '#', 'admin', '2025-02-18 09:37:29', '', NULL, '硬件管理菜单');
INSERT INTO `sys_menu` VALUES (2080, '硬件管理查询', 2079, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:hardware:query', '#', 'admin', '2025-02-18 09:37:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2081, '硬件管理新增', 2079, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:hardware:add', '#', 'admin', '2025-02-18 09:37:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2082, '硬件管理修改', 2079, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:hardware:edit', '#', 'admin', '2025-02-18 09:37:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2083, '硬件管理删除', 2079, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:hardware:remove', '#', 'admin', '2025-02-18 09:37:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2084, '硬件管理导出', 2079, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:hardware:export', '#', 'admin', '2025-02-18 09:37:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2085, '网关管理', 2001, 1, 'gateway', 'business/gateway/index', NULL, 1, 0, 'C', '0', '0', 'business:gateway:list', '#', 'admin', '2025-02-18 09:54:03', '', NULL, '网关管理菜单');
INSERT INTO `sys_menu` VALUES (2086, '网关管理查询', 2085, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:gateway:query', '#', 'admin', '2025-02-18 09:54:03', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2087, '网关管理新增', 2085, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:gateway:add', '#', 'admin', '2025-02-18 09:54:03', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2088, '网关管理修改', 2085, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:gateway:edit', '#', 'admin', '2025-02-18 09:54:03', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2089, '网关管理删除', 2085, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:gateway:remove', '#', 'admin', '2025-02-18 09:54:03', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2090, '网关管理导出', 2085, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:gateway:export', '#', 'admin', '2025-02-18 09:54:03', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2091, '设备管理', 2001, 1, 'device', 'business/device/index', NULL, 1, 0, 'C', '0', '0', 'business:device:list', '#', 'admin', '2025-02-19 05:37:35', '', NULL, '设备管理菜单');
INSERT INTO `sys_menu` VALUES (2092, '设备管理查询', 2091, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:device:query', '#', 'admin', '2025-02-19 05:37:35', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2093, '设备管理新增', 2091, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:device:add', '#', 'admin', '2025-02-19 05:37:35', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2094, '设备管理修改', 2091, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:device:edit', '#', 'admin', '2025-02-19 05:37:35', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2095, '设备管理删除', 2091, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:device:remove', '#', 'admin', '2025-02-19 05:37:35', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2096, '设备管理导出', 2091, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:device:export', '#', 'admin', '2025-02-19 05:37:35', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2097, '故障管理', 2003, 1, 'fault_bill', 'business/fault_bill/index', NULL, 1, 0, 'C', '0', '0', 'business:fault_bill:list', '#', 'admin', '2025-02-19 07:24:00', '', NULL, '故障管理菜单');
INSERT INTO `sys_menu` VALUES (2098, '故障管理查询', 2097, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:fault_bill:query', '#', 'admin', '2025-02-19 07:24:00', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2099, '故障管理新增', 2097, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:fault_bill:add', '#', 'admin', '2025-02-19 07:24:00', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2100, '故障管理修改', 2097, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:fault_bill:edit', '#', 'admin', '2025-02-19 07:24:00', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2101, '故障管理删除', 2097, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:fault_bill:remove', '#', 'admin', '2025-02-19 07:24:00', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2102, '故障管理导出', 2097, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:fault_bill:export', '#', 'admin', '2025-02-19 07:24:00', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2103, '反馈评价管理', 2003, 1, 'feedback', 'business/feedback/index', NULL, 1, 0, 'C', '0', '0', 'business:feedback:list', '#', 'admin', '2025-02-19 07:32:01', '', NULL, '反馈评价管理菜单');
INSERT INTO `sys_menu` VALUES (2104, '反馈评价管理查询', 2103, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:feedback:query', '#', 'admin', '2025-02-19 07:32:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2105, '反馈评价管理新增', 2103, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:feedback:add', '#', 'admin', '2025-02-19 07:32:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2106, '反馈评价管理修改', 2103, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:feedback:edit', '#', 'admin', '2025-02-19 07:32:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2107, '反馈评价管理删除', 2103, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:feedback:remove', '#', 'admin', '2025-02-19 07:32:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2108, '反馈评价管理导出', 2103, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:feedback:export', '#', 'admin', '2025-02-19 07:32:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2109, '序列号申请', 2003, 1, 'sequence_apply', 'business/sequence_apply/index', NULL, 1, 0, 'C', '0', '0', 'business:sequence_apply:list', '#', 'admin', '2025-02-19 07:43:01', '', NULL, '序列号申请菜单');
INSERT INTO `sys_menu` VALUES (2110, '序列号申请查询', 2109, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sequence_apply:query', '#', 'admin', '2025-02-19 07:43:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2111, '序列号申请新增', 2109, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sequence_apply:add', '#', 'admin', '2025-02-19 07:43:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2112, '序列号申请修改', 2109, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sequence_apply:edit', '#', 'admin', '2025-02-19 07:43:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2113, '序列号申请删除', 2109, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sequence_apply:remove', '#', 'admin', '2025-02-19 07:43:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2114, '序列号申请导出', 2109, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sequence_apply:export', '#', 'admin', '2025-02-19 07:43:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2115, '销售趋势统计报表', 2004, 1, 'statistic_sales_trend', 'business/statistic_sales_trend/index', NULL, 1, 0, 'C', '0', '0', 'business:statistic_sales_trend:list', '#', 'admin', '2025-02-19 07:52:57', '', NULL, '销售趋势统计报表菜单');
INSERT INTO `sys_menu` VALUES (2116, '销售趋势统计报表查询', 2115, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:statistic_sales_trend:query', '#', 'admin', '2025-02-19 07:52:57', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2117, '销售趋势统计报表新增', 2115, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:statistic_sales_trend:add', '#', 'admin', '2025-02-19 07:52:57', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2118, '销售趋势统计报表修改', 2115, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:statistic_sales_trend:edit', '#', 'admin', '2025-02-19 07:52:57', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2119, '销售趋势统计报表删除', 2115, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:statistic_sales_trend:remove', '#', 'admin', '2025-02-19 07:52:57', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2120, '销售趋势统计报表导出', 2115, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:statistic_sales_trend:export', '#', 'admin', '2025-02-19 07:52:57', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2121, '设备状态统计报表', 2004, 1, 'statistic_device_status', 'business/statistic_device_status/index', NULL, 1, 0, 'C', '0', '0', 'business:statistic_device_status:list', '#', 'admin', '2025-02-19 08:04:06', '', NULL, '设备状态统计报表菜单');
INSERT INTO `sys_menu` VALUES (2122, '设备状态统计报表查询', 2121, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:statistic_device_status:query', '#', 'admin', '2025-02-19 08:04:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2123, '设备状态统计报表新增', 2121, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:statistic_device_status:add', '#', 'admin', '2025-02-19 08:04:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2124, '设备状态统计报表修改', 2121, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:statistic_device_status:edit', '#', 'admin', '2025-02-19 08:04:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2125, '设备状态统计报表删除', 2121, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:statistic_device_status:remove', '#', 'admin', '2025-02-19 08:04:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2126, '设备状态统计报表导出', 2121, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:statistic_device_status:export', '#', 'admin', '2025-02-19 08:04:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2127, '压缩空气能耗及质量统计报表', 2004, 1, 'statistic_air_compress', 'business/statistic_air_compress/index', NULL, 1, 0, 'C', '0', '0', 'business:statistic_air_compress:list', '#', 'admin', '2025-02-19 08:13:42', '', NULL, '压缩空气能耗及质量统计报表菜单');
INSERT INTO `sys_menu` VALUES (2128, '压缩空气能耗及质量统计报表查询', 2127, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:statistic_air_compress:query', '#', 'admin', '2025-02-19 08:13:42', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2129, '压缩空气能耗及质量统计报表新增', 2127, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:statistic_air_compress:add', '#', 'admin', '2025-02-19 08:13:42', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2130, '压缩空气能耗及质量统计报表修改', 2127, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:statistic_air_compress:edit', '#', 'admin', '2025-02-19 08:13:42', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2131, '压缩空气能耗及质量统计报表删除', 2127, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:statistic_air_compress:remove', '#', 'admin', '2025-02-19 08:13:42', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2132, '压缩空气能耗及质量统计报表导出', 2127, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:statistic_air_compress:export', '#', 'admin', '2025-02-19 08:13:42', '', NULL, '');

-- ----------------------------
-- Table structure for sys_notice
-- ----------------------------
DROP TABLE IF EXISTS `sys_notice`;
CREATE TABLE `sys_notice`  (
  `notice_id` int(4) NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `notice_title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '公告标题',
  `notice_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '公告类型（1通知 2公告）',
  `notice_content` longblob NULL COMMENT '公告内容',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '公告状态（0正常 1关闭）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`notice_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '通知公告表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_notice
-- ----------------------------
INSERT INTO `sys_notice` VALUES (1, '温馨提醒：2018-07-01 谷雨新版本发布啦', '2', 0xE696B0E78988E69CACE58685E5AEB9, '0', 'admin', '2025-02-14 22:36:21', '', NULL, '管理员');
INSERT INTO `sys_notice` VALUES (2, '维护通知：2018-07-01 谷雨系统凌晨维护', '1', 0xE7BBB4E68AA4E58685E5AEB9, '0', 'admin', '2025-02-14 22:36:21', '', NULL, '管理员');

-- ----------------------------
-- Table structure for sys_oper_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_oper_log`;
CREATE TABLE `sys_oper_log`  (
  `oper_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '日志主键',
  `title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '模块标题',
  `business_type` int(2) NULL DEFAULT 0 COMMENT '业务类型（0其它 1新增 2修改 3删除）',
  `method` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '方法名称',
  `request_method` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '请求方式',
  `operator_type` int(1) NULL DEFAULT 0 COMMENT '操作类别（0其它 1后台用户 2手机端用户）',
  `oper_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '操作人员',
  `dept_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '部门名称',
  `oper_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '请求URL',
  `oper_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '主机地址',
  `oper_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '操作地点',
  `oper_param` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '请求参数',
  `json_result` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '返回参数',
  `status` int(1) NULL DEFAULT 0 COMMENT '操作状态（0正常 1异常）',
  `error_msg` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '错误消息',
  `oper_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `cost_time` bigint(20) NULL DEFAULT 0 COMMENT '消耗时间',
  PRIMARY KEY (`oper_id`) USING BTREE,
  INDEX `idx_sys_oper_log_bt`(`business_type`) USING BTREE,
  INDEX `idx_sys_oper_log_s`(`status`) USING BTREE,
  INDEX `idx_sys_oper_log_ot`(`oper_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 292 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '操作日志记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------
INSERT INTO `sys_oper_log` VALUES (100, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"审批中心\",\"menuType\":\"M\",\"orderNum\":0,\"params\":{},\"parentId\":0,\"path\":\"/approval\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 22:38:45', 19);
INSERT INTO `sys_oper_log` VALUES (101, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"设备管理\",\"menuType\":\"M\",\"orderNum\":0,\"params\":{},\"parentId\":0,\"path\":\"/device_manage\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 22:39:05', 6);
INSERT INTO `sys_oper_log` VALUES (102, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"设备监控\",\"menuType\":\"M\",\"orderNum\":0,\"params\":{},\"parentId\":0,\"path\":\"/device_monitor\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 22:41:11', 8);
INSERT INTO `sys_oper_log` VALUES (103, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"售后服务\",\"menuType\":\"M\",\"orderNum\":0,\"params\":{},\"parentId\":0,\"path\":\"/after_sale\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 22:42:25', 5);
INSERT INTO `sys_oper_log` VALUES (104, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2025-02-14 22:38:45\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2000,\"menuName\":\"审批中心\",\"menuType\":\"M\",\"orderNum\":0,\"params\":{},\"parentId\":0,\"path\":\"/approval_center\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 22:43:04', 10);
INSERT INTO `sys_oper_log` VALUES (105, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"统计报表\",\"menuType\":\"M\",\"orderNum\":0,\"params\":{},\"parentId\":0,\"path\":\"/statistic_report\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 22:44:21', 4);
INSERT INTO `sys_oper_log` VALUES (106, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"bs_employee,bs_end_customer,bs_engineer_after_sale,bs_engineer_repair,bs_sales,bs_agent\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 23:15:16', 134);
INSERT INTO `sys_oper_log` VALUES (107, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"sys_user\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 23:16:06', 28);
INSERT INTO `sys_oper_log` VALUES (108, '代码生成', 3, 'com.ruoyi.generator.controller.GenController.remove()', 'DELETE', 1, 'admin', '研发部门', '/tool/gen/7', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 23:18:20', 7);
INSERT INTO `sys_oper_log` VALUES (109, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"agent\",\"className\":\"BsAgent\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UserId\",\"columnComment\":\"用户编号\",\"columnId\":2,\"columnName\":\"user_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"0\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"userId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"代理商编码\",\"columnId\":3,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Phone\",\"columnComment\":\"联系电话\",\"columnId\":4,\"columnName\":\"phone\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"phone\",\"javaType\":\"Stri', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 23:18:58', 39);
INSERT INTO `sys_oper_log` VALUES (110, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"基础数据\",\"menuType\":\"M\",\"orderNum\":0,\"params\":{},\"parentId\":0,\"path\":\"/basic\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 23:19:15', 4);
INSERT INTO `sys_oper_log` VALUES (111, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"agent\",\"className\":\"BsAgent\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2025-02-14 23:18:58\",\"usableColumn\":false},{\"capJavaField\":\"UserId\",\"columnComment\":\"用户编号\",\"columnId\":2,\"columnName\":\"user_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"0\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"userId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2025-02-14 23:18:58\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"代理商编码\",\"columnId\":3,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2025-02-14 23:18:58\",\"usableColumn\":false},{\"capJavaField\":\"Phone\",\"columnComment\":\"联系电话\",\"columnId\":4,\"columnName\":\"phone\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 23:20:06', 20);
INSERT INTO `sys_oper_log` VALUES (112, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"agent\",\"className\":\"BsAgent\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2025-02-14 23:20:06\",\"usableColumn\":false},{\"capJavaField\":\"UserId\",\"columnComment\":\"用户编号\",\"columnId\":2,\"columnName\":\"user_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"0\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"userId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2025-02-14 23:20:06\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"代理商编码\",\"columnId\":3,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2025-02-14 23:20:06\",\"usableColumn\":false},{\"capJavaField\":\"Phone\",\"columnComment\":\"联系电话\",\"columnId\":4,\"columnName\":\"phone\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 23:20:45', 35);
INSERT INTO `sys_oper_log` VALUES (113, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_agent\"}', NULL, 0, NULL, '2025-02-14 23:20:51', 129);
INSERT INTO `sys_oper_log` VALUES (114, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"employee\",\"className\":\"BsEmployee\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":17,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UserId\",\"columnComment\":\"用户编号\",\"columnId\":18,\"columnName\":\"user_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"userId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ParentId\",\"columnComment\":\"上级编号\",\"columnId\":19,\"columnName\":\"parent_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"parentId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":true,\"tableId\":2,\"updateBy\":\"\",\"usableColumn\":true},{\"capJavaField\":\"Description\",\"columnComment\":\"描述\",\"columnId\":20,\"columnName\":\"description\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 23:37:18', 48);
INSERT INTO `sys_oper_log` VALUES (115, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"end_customer\",\"className\":\"BsEndCustomer\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":26,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UserId\",\"columnComment\":\"用户编号\",\"columnId\":27,\"columnName\":\"user_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"userId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"客户编码\",\"columnId\":28,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"联系地址\",\"columnId\":29,\"columnName\":\"address\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"addr', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 23:38:06', 34);
INSERT INTO `sys_oper_log` VALUES (116, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"after_sale\",\"className\":\"BsEngineerAfterSale\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":46,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UserId\",\"columnComment\":\"用户编号\",\"columnId\":47,\"columnName\":\"user_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"userId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"WxPublicId\",\"columnComment\":\"公众号id\",\"columnId\":48,\"columnName\":\"wx_public_id\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"wxPublicId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"居住地址\",\"columnId\":49,\"columnName\":\"address\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequire', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 23:38:45', 14);
INSERT INTO `sys_oper_log` VALUES (117, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"engineer_repair\",\"className\":\"BsEngineerRepair\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":55,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UserId\",\"columnComment\":\"用户编号\",\"columnId\":56,\"columnName\":\"user_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"userId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"WxPublicId\",\"columnComment\":\"公众号id\",\"columnId\":57,\"columnName\":\"wx_public_id\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"wxPublicId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"居住地址\",\"columnId\":58,\"columnName\":\"address\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 23:39:28', 26);
INSERT INTO `sys_oper_log` VALUES (118, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"sales\",\"className\":\"BsSales\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":64,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UserId\",\"columnComment\":\"用户编号\",\"columnId\":65,\"columnName\":\"user_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"userId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"WxPublicId\",\"columnComment\":\"公众号id\",\"columnId\":66,\"columnName\":\"wx_public_id\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"wxPublicId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"居住地址\",\"columnId\":67,\"columnName\":\"address\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-14 23:15:16\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-14 23:39:41', 14);
INSERT INTO `sys_oper_log` VALUES (119, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_employee,bs_end_customer,bs_engineer_after_sale,bs_engineer_repair,bs_sales\"}', NULL, 0, NULL, '2025-02-14 23:39:51', 284);
INSERT INTO `sys_oper_log` VALUES (120, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"bs_knowledge\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:06:47', 470);
INSERT INTO `sys_oper_log` VALUES (121, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"knowledge\",\"className\":\"BsKnowledge\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":93,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:06:47\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"文件名称\",\"columnId\":94,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:06:47\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Type\",\"columnComment\":\"文件类型\",\"columnId\":95,\"columnName\":\"type\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:06:47\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"type\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"FilePath\",\"columnComment\":\"文件路径\",\"columnId\":96,\"columnName\":\"file_path\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:06:47\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"fileUpload\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"0\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"filePa', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:07:34', 429);
INSERT INTO `sys_oper_log` VALUES (122, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"knowledge\",\"className\":\"BsKnowledge\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":93,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:06:47\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 05:07:34\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"文件名称\",\"columnId\":94,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:06:47\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 05:07:34\",\"usableColumn\":false},{\"capJavaField\":\"Type\",\"columnComment\":\"文件类型\",\"columnId\":95,\"columnName\":\"type\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:06:47\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"type\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 05:07:34\",\"usableColumn\":false},{\"capJavaField\":\"FilePath\",\"columnComment\":\"文件路径\",\"columnId\":96,\"columnName\":\"file_path\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:06:47\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"fileUpload\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"i', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:07:54', 374);
INSERT INTO `sys_oper_log` VALUES (123, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_knowledge\"}', NULL, 0, NULL, '2025-02-18 05:07:56', 130);
INSERT INTO `sys_oper_log` VALUES (124, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"business/knowledge/index\",\"createTime\":\"2025-02-18 05:08:44\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2042,\"menuName\":\"知识库\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":0,\"path\":\"knowledge\",\"perms\":\"business:knowledge:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:09:11', 60);
INSERT INTO `sys_oper_log` VALUES (125, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"business/knowledge/index\",\"createTime\":\"2025-02-18 05:08:44\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2042,\"menuName\":\"知识库\",\"menuType\":\"C\",\"orderNum\":0,\"params\":{},\"parentId\":0,\"path\":\"knowledge\",\"perms\":\"business:knowledge:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:09:26', 49);
INSERT INTO `sys_oper_log` VALUES (126, '知识库', 1, 'com.ruoyi.business.root.controller.BsKnowledgeController.add()', 'POST', 1, 'admin', '研发部门', '/business/knowledge', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:15:57\",\"delFlag\":\"\",\"description\":\"1231\",\"filePath\":\"/profile/upload/2025/02/18/robots_20250218051553A001.txt\",\"id\":200,\"name\":\"111\",\"params\":{},\"type\":\"111\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-18 05:15:57\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:16:16', 19229);
INSERT INTO `sys_oper_log` VALUES (127, '知识库', 1, 'com.ruoyi.business.root.controller.BsKnowledgeController.add()', 'POST', 1, 'admin', '研发部门', '/business/knowledge', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:15:58\",\"delFlag\":\"\",\"description\":\"1231\",\"filePath\":\"/profile/upload/2025/02/18/robots_20250218051553A001.txt\",\"id\":201,\"name\":\"111\",\"params\":{},\"type\":\"111\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-18 05:15:58\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:16:17', 19246);
INSERT INTO `sys_oper_log` VALUES (128, '知识库', 3, 'com.ruoyi.business.root.controller.BsKnowledgeController.remove()', 'DELETE', 1, 'admin', '研发部门', '/business/knowledge/200', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:16:42', 39);
INSERT INTO `sys_oper_log` VALUES (129, '知识库', 3, 'com.ruoyi.business.root.controller.BsKnowledgeController.remove()', 'DELETE', 1, 'admin', '研发部门', '/business/knowledge/201', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:16:44', 35);
INSERT INTO `sys_oper_log` VALUES (130, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"bs_approval_step,bs_approval\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:17:04', 738);
INSERT INTO `sys_oper_log` VALUES (131, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"approval_step\",\"className\":\"BsApprovalStep\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":111,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:17:03\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ApprovalId\",\"columnComment\":\"审批配置编号\",\"columnId\":112,\"columnName\":\"approval_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:17:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"approvalId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"步骤名称\",\"columnId\":113,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:17:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Amount\",\"columnComment\":\"审批金额\",\"columnId\":114,\"columnName\":\"amount\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:17:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:17:23', 404);
INSERT INTO `sys_oper_log` VALUES (132, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"approval\",\"className\":\"BsApproval\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":103,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:17:03\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"审批编号\",\"columnId\":104,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:17:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"审批名称\",\"columnId\":105,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:17:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"DelFlag\",\"columnComment\":\"删除标志（0代表存在 2代表删除）\",\"columnId\":106,\"columnName\":\"del_flag\",\"columnType\":\"char(1)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:17:03\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"delFlag\",\"javaType\":\"String\",\"list\":false,\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:17:46', 320);
INSERT INTO `sys_oper_log` VALUES (133, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"approval\",\"className\":\"BsApproval\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":103,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:17:03\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 05:17:45\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"审批编号\",\"columnId\":104,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:17:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 05:17:45\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"审批名称\",\"columnId\":105,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:17:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 05:17:46\",\"usableColumn\":false},{\"capJavaField\":\"DelFlag\",\"columnComment\":\"删除标志（0代表存在 2代表删除）\",\"columnId\":106,\"columnName\":\"del_flag\",\"columnType\":\"char(1)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:17:03\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncreme', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:17:59', 304);
INSERT INTO `sys_oper_log` VALUES (134, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_approval\"}', NULL, 0, NULL, '2025-02-18 05:18:03', 140);
INSERT INTO `sys_oper_log` VALUES (135, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"贝腾审批状态\",\"dictType\":\"beta_approval_status\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:32:02', 66);
INSERT INTO `sys_oper_log` VALUES (136, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"已拒绝\",\"dictSort\":0,\"dictType\":\"beta_approval_status\",\"dictValue\":\"已拒绝\",\"listClass\":\"danger\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:32:25', 71);
INSERT INTO `sys_oper_log` VALUES (137, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"已通过\",\"dictSort\":0,\"dictType\":\"beta_approval_status\",\"dictValue\":\"已通过\",\"listClass\":\"success\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:32:36', 55);
INSERT INTO `sys_oper_log` VALUES (138, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"审批中\",\"dictSort\":0,\"dictType\":\"beta_approval_status\",\"dictValue\":\"审批中\",\"listClass\":\"primary\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:32:46', 52);
INSERT INTO `sys_oper_log` VALUES (139, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"bs_approval_order_process,bs_approval_order\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:33:03', 1100);
INSERT INTO `sys_oper_log` VALUES (140, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"approval_order_process\",\"className\":\"BsApprovalOrderProcess\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":141,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:33:03\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ApprovalOrderId\",\"columnComment\":\"审批单编号\",\"columnId\":142,\"columnName\":\"approval_order_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:33:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"approvalOrderId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StepId\",\"columnComment\":\"审批步骤编号\",\"columnId\":143,\"columnName\":\"step_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:33:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"stepId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"步骤名称\",\"columnId\":144,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:33:03\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:33:19', 457);
INSERT INTO `sys_oper_log` VALUES (141, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"approval_order\",\"className\":\"BsApprovalOrder\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":123,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:33:02\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":11,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ApprovalId\",\"columnComment\":\"审批单编号\",\"columnId\":124,\"columnName\":\"approval_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:33:02\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"approvalId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":11,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ApprovalName\",\"columnComment\":\"审批单名称\",\"columnId\":125,\"columnName\":\"approval_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:33:02\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"approvalName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":11,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ApprovalType\",\"columnComment\":\"审批类型\",\"columnId\":126,\"columnName\":\"approval_type\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:33:02\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:34:14', 701);
INSERT INTO `sys_oper_log` VALUES (142, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_approval_order_process\"}', NULL, 0, NULL, '2025-02-18 05:34:17', 126);
INSERT INTO `sys_oper_log` VALUES (143, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"business/approval_order_process/index\",\"createTime\":\"2025-02-18 05:34:59\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2054,\"menuName\":\"审批单流程\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2000,\"path\":\"approval_order_process\",\"perms\":\"business:approval_order_process:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:36:51', 69);
INSERT INTO `sys_oper_log` VALUES (144, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"贝腾回访巡检\",\"dictType\":\"beta_revisit_type\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:49:09', 63);
INSERT INTO `sys_oper_log` VALUES (145, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"回访\",\"dictSort\":0,\"dictType\":\"beta_revisit_type\",\"dictValue\":\"回访\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:49:24', 52);
INSERT INTO `sys_oper_log` VALUES (146, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"巡检\",\"dictSort\":0,\"dictType\":\"beta_revisit_type\",\"dictValue\":\"巡检\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:49:31', 55);
INSERT INTO `sys_oper_log` VALUES (147, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"贝腾回访方式\",\"dictType\":\"beta_revisit_method\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:49:55', 49);
INSERT INTO `sys_oper_log` VALUES (148, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"电话回访\",\"dictSort\":0,\"dictType\":\"beta_revisit_method\",\"dictValue\":\"电话回访\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:50:10', 49);
INSERT INTO `sys_oper_log` VALUES (149, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"上门回访\",\"dictSort\":0,\"dictType\":\"beta_revisit_method\",\"dictValue\":\"上门回访\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:50:17', 49);
INSERT INTO `sys_oper_log` VALUES (150, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"bs_revisit_bill\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:50:28', 559);
INSERT INTO `sys_oper_log` VALUES (151, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"revisit\",\"className\":\"BsRevisitBill\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":155,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:50:28\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":156,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:50:28\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"customerId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerName\",\"columnComment\":\"客户名称\",\"columnId\":157,\"columnName\":\"customer_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:50:28\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"customerName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"VisitorId\",\"columnComment\":\"回访人编号\",\"columnId\":158,\"columnName\":\"visitor_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 05:50:28\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQue', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 05:51:13', 559);
INSERT INTO `sys_oper_log` VALUES (152, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_revisit_bill\"}', NULL, 0, NULL, '2025-02-18 05:51:18', 128);
INSERT INTO `sys_oper_log` VALUES (153, '角色管理', 1, 'com.ruoyi.web.controller.system.SysRoleController.add()', 'POST', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createBy\":\"admin\",\"deptCheckStrictly\":true,\"deptIds\":[],\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[],\"params\":{},\"roleId\":100,\"roleKey\":\"渠道伙伴\",\"roleName\":\"渠道伙伴\",\"roleSort\":0,\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:20:25', 148);
INSERT INTO `sys_oper_log` VALUES (154, '角色管理', 1, 'com.ruoyi.web.controller.system.SysRoleController.add()', 'POST', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createBy\":\"admin\",\"deptCheckStrictly\":true,\"deptIds\":[],\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[],\"params\":{},\"roleId\":101,\"roleKey\":\"终端客户\",\"roleName\":\"终端客户\",\"roleSort\":0,\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:20:35', 127);
INSERT INTO `sys_oper_log` VALUES (155, '角色管理', 1, 'com.ruoyi.web.controller.system.SysRoleController.add()', 'POST', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createBy\":\"admin\",\"deptCheckStrictly\":true,\"deptIds\":[],\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[],\"params\":{},\"roleId\":102,\"roleKey\":\"维修工程师\",\"roleName\":\"维修工程师\",\"roleSort\":0,\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:20:45', 120);
INSERT INTO `sys_oper_log` VALUES (156, '角色管理', 1, 'com.ruoyi.web.controller.system.SysRoleController.add()', 'POST', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createBy\":\"admin\",\"deptCheckStrictly\":true,\"deptIds\":[],\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[],\"params\":{},\"roleId\":103,\"roleKey\":\"销售人员\",\"roleName\":\"销售人员\",\"roleSort\":0,\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:20:56', 111);
INSERT INTO `sys_oper_log` VALUES (157, '角色管理', 1, 'com.ruoyi.web.controller.system.SysRoleController.add()', 'POST', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createBy\":\"admin\",\"deptCheckStrictly\":true,\"deptIds\":[],\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[],\"params\":{},\"roleId\":104,\"roleKey\":\"售后工程师\",\"roleName\":\"售后工程师\",\"roleSort\":0,\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:21:08', 119);
INSERT INTO `sys_oper_log` VALUES (158, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"bs_product_monitor\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:29:01', 561);
INSERT INTO `sys_oper_log` VALUES (159, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"product_monitor\",\"className\":\"BsProductMonitor\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":169,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:29:00\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":170,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:29:00\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"customerId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerName\",\"columnComment\":\"客户名称\",\"columnId\":171,\"columnName\":\"customer_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:29:00\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"customerName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductionDate\",\"columnComment\":\"生产日期\",\"columnId\":172,\"columnName\":\"production_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:29:00\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:29:49', 521);
INSERT INTO `sys_oper_log` VALUES (160, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"项目监控\",\"menuType\":\"M\",\"orderNum\":0,\"params\":{},\"parentId\":0,\"path\":\"/project_monitor\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:30:28', 53);
INSERT INTO `sys_oper_log` VALUES (161, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2025-02-14 22:36:21\",\"icon\":\"system\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1,\"menuName\":\"系统管理\",\"menuType\":\"M\",\"orderNum\":1000,\"params\":{},\"parentId\":0,\"path\":\"system\",\"perms\":\"\",\"query\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:30:42', 47);
INSERT INTO `sys_oper_log` VALUES (162, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2025-02-14 22:36:21\",\"icon\":\"monitor\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2,\"menuName\":\"系统监控\",\"menuType\":\"M\",\"orderNum\":1002,\"params\":{},\"parentId\":0,\"path\":\"monitor\",\"perms\":\"\",\"query\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:30:48', 46);
INSERT INTO `sys_oper_log` VALUES (163, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2025-02-14 22:36:21\",\"icon\":\"tool\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":3,\"menuName\":\"系统工具\",\"menuType\":\"M\",\"orderNum\":1003,\"params\":{},\"parentId\":0,\"path\":\"tool\",\"perms\":\"\",\"query\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:30:53', 47);
INSERT INTO `sys_oper_log` VALUES (164, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2025-02-14 22:38:45\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2000,\"menuName\":\"审批中心\",\"menuType\":\"M\",\"orderNum\":100,\"params\":{},\"parentId\":0,\"path\":\"/approval_center\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:31:02', 49);
INSERT INTO `sys_oper_log` VALUES (165, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2025-02-14 22:39:05\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2001,\"menuName\":\"设备管理\",\"menuType\":\"M\",\"orderNum\":200,\"params\":{},\"parentId\":0,\"path\":\"/device_manage\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:31:18', 49);
INSERT INTO `sys_oper_log` VALUES (166, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2025-02-14 22:41:11\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2002,\"menuName\":\"设备监控\",\"menuType\":\"M\",\"orderNum\":300,\"params\":{},\"parentId\":0,\"path\":\"/device_monitor\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:31:27', 51);
INSERT INTO `sys_oper_log` VALUES (167, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2025-02-18 08:30:28\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2066,\"menuName\":\"项目监控\",\"menuType\":\"M\",\"orderNum\":400,\"params\":{},\"parentId\":0,\"path\":\"/project_monitor\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:31:39', 47);
INSERT INTO `sys_oper_log` VALUES (168, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2025-02-14 22:42:25\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2003,\"menuName\":\"售后服务\",\"menuType\":\"M\",\"orderNum\":500,\"params\":{},\"parentId\":0,\"path\":\"/after_sale\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:31:52', 48);
INSERT INTO `sys_oper_log` VALUES (169, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2025-02-14 22:44:21\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2004,\"menuName\":\"统计报表\",\"menuType\":\"M\",\"orderNum\":600,\"params\":{},\"parentId\":0,\"path\":\"/statistic_report\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:32:06', 50);
INSERT INTO `sys_oper_log` VALUES (170, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2025-02-14 23:19:15\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2005,\"menuName\":\"基础数据\",\"menuType\":\"M\",\"orderNum\":700,\"params\":{},\"parentId\":0,\"path\":\"/basic\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:32:16', 50);
INSERT INTO `sys_oper_log` VALUES (171, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"business/knowledge/index\",\"createTime\":\"2025-02-18 05:08:44\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2042,\"menuName\":\"知识库\",\"menuType\":\"C\",\"orderNum\":800,\"params\":{},\"parentId\":0,\"path\":\"knowledge\",\"perms\":\"business:knowledge:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:32:23', 51);
INSERT INTO `sys_oper_log` VALUES (172, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"product_monitor\",\"className\":\"BsProductMonitor\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":169,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:29:00\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 08:29:49\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":170,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:29:00\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"customerId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 08:29:49\",\"usableColumn\":false},{\"capJavaField\":\"CustomerName\",\"columnComment\":\"客户名称\",\"columnId\":171,\"columnName\":\"customer_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:29:00\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"customerName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 08:29:49\",\"usableColumn\":false},{\"capJavaField\":\"ProductionDate\",\"columnComment\":\"生产日期\",\"columnId\":172,\"columnName\":\"production_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:29:00\",\"dictType\":\"\",\"edit\":true,\"htm', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:32:46', 542);
INSERT INTO `sys_oper_log` VALUES (173, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_product_monitor\"}', NULL, 0, NULL, '2025-02-18 08:32:48', 128);
INSERT INTO `sys_oper_log` VALUES (174, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"bs_product_property,bs_product_model,bs_product_fit,bs_product_alarm,bs_product\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:53:09', 2649);
INSERT INTO `sys_oper_log` VALUES (175, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"贝腾产品标识\",\"dictType\":\"beta_product_flag\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:53:51', 60);
INSERT INTO `sys_oper_log` VALUES (176, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"空压机\",\"dictSort\":0,\"dictType\":\"beta_product_flag\",\"dictValue\":\"空压机\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:54:01', 59);
INSERT INTO `sys_oper_log` VALUES (177, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"干燥机\",\"dictSort\":0,\"dictType\":\"beta_product_flag\",\"dictValue\":\"干燥机\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:54:08', 69);
INSERT INTO `sys_oper_log` VALUES (178, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"传感器\",\"dictSort\":0,\"dictType\":\"beta_product_flag\",\"dictValue\":\"传感器\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:54:49', 57);
INSERT INTO `sys_oper_log` VALUES (179, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"product\",\"className\":\"BsProduct\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":183,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:06\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":15,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"产品编号\",\"columnId\":184,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":15,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"产品名称\",\"columnId\":185,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":15,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Flag\",\"columnComment\":\"产品标识\",\"columnId\":186,\"columnName\":\"flag\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"flag\",\"javaType\":', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:55:02', 629);
INSERT INTO `sys_oper_log` VALUES (180, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"product\",\"className\":\"BsProduct\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":183,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:06\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":15,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 08:55:02\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"产品编号\",\"columnId\":184,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":15,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 08:55:02\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"产品名称\",\"columnId\":185,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":15,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 08:55:02\",\"usableColumn\":false},{\"capJavaField\":\"Flag\",\"columnComment\":\"产品标识\",\"columnId\":186,\"columnName\":\"flag\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:06\",\"dictType\":\"beta_product_flag\",\"edit\":true,\"htmlType\":\"radio\",\"increment\":false,\"insert\":true,\"isEdit\":', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:55:43', 582);
INSERT INTO `sys_oper_log` VALUES (181, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"product_model\",\"className\":\"BsProductModel\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":220,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:07\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":18,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"产品编号\",\"columnId\":221,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:07\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":18,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"设备型号\",\"columnId\":222,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:08\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":18,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"型号名称\",\"columnId\":223,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:08\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:55:59', 498);
INSERT INTO `sys_oper_log` VALUES (182, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"product_fit\",\"className\":\"BsProductFit\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":210,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:07\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":17,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"产品编号\",\"columnId\":211,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:07\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":17,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"配件编号\",\"columnId\":212,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:07\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":17,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"配件名称\",\"columnId\":213,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:07\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"n', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:56:12', 378);
INSERT INTO `sys_oper_log` VALUES (183, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"product_alarm\",\"className\":\"BsProductAlarm\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":198,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:07\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":16,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"产品编号\",\"columnId\":199,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:07\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":16,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"报警编号\",\"columnId\":200,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:07\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":16,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"报警名称\",\"columnId\":201,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:07\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:56:21', 466);
INSERT INTO `sys_oper_log` VALUES (184, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"product_property\",\"className\":\"BsProductProperty\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":231,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:08\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":19,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"产品编号\",\"columnId\":232,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:08\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":19,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"属性编号\",\"columnId\":233,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:08\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":19,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"属性名称\",\"columnId\":234,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:08\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"jav', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 08:56:34', 891);
INSERT INTO `sys_oper_log` VALUES (185, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_product\"}', NULL, 0, NULL, '2025-02-18 08:56:44', 128);
INSERT INTO `sys_oper_log` VALUES (186, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_product_model,bs_product_fit,bs_product_alarm,bs_product_property\"}', NULL, 0, NULL, '2025-02-18 08:57:51', 246);
INSERT INTO `sys_oper_log` VALUES (187, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"product\",\"className\":\"BsProduct\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":183,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:06\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":15,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 08:55:43\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"产品编号\",\"columnId\":184,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":15,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 08:55:43\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"产品名称\",\"columnId\":185,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":15,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 08:55:43\",\"usableColumn\":false},{\"capJavaField\":\"Flag\",\"columnComment\":\"产品标识\",\"columnId\":186,\"columnName\":\"flag\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 08:53:06\",\"dictType\":\"beta_product_flag\",\"edit\":true,\"htmlType\":\"radio\",\"increment\":false,\"insert\":true,\"isEdit\":', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:17:22', 459);
INSERT INTO `sys_oper_log` VALUES (188, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"business/product/index\",\"createTime\":\"2025-02-18 08:57:37\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2073,\"menuName\":\"产品管理\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2001,\"path\":\"product\",\"perms\":\"business:product:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:31:29', 66);
INSERT INTO `sys_oper_log` VALUES (189, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"bs_hardware_property,bs_hardware\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:31:45', 1322);
INSERT INTO `sys_oper_log` VALUES (190, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"hardware_property\",\"className\":\"BsHardwareProperty\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":276,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:31:45\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":21,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"HardwareId\",\"columnComment\":\"硬件编号\",\"columnId\":277,\"columnName\":\"hardware_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:31:45\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"hardwareId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":21,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"属性编号\",\"columnId\":278,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:31:45\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":21,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"属性名称\",\"columnId\":279,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:31:45\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:32:17', 590);
INSERT INTO `sys_oper_log` VALUES (191, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"hardware\",\"className\":\"BsHardware\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":256,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:31:44\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":20,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"硬件编号\",\"columnId\":257,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:31:44\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":20,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"硬件名称\",\"columnId\":258,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:31:44\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":20,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"产品编号\",\"columnId\":259,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:31:44\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"produ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:33:15', 667);
INSERT INTO `sys_oper_log` VALUES (192, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"贝腾硬件数据类型\",\"dictType\":\"beta_hardware_data_type\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:34:25', 54);
INSERT INTO `sys_oper_log` VALUES (193, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"BCD码\",\"dictSort\":0,\"dictType\":\"beta_hardware_data_type\",\"dictValue\":\"BCD码\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:34:40', 54);
INSERT INTO `sys_oper_log` VALUES (194, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"时间12位\",\"dictSort\":0,\"dictType\":\"beta_hardware_data_type\",\"dictValue\":\"时间12位\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:34:53', 56);
INSERT INTO `sys_oper_log` VALUES (195, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"时间戳\",\"dictSort\":0,\"dictType\":\"beta_hardware_data_type\",\"dictValue\":\"时间戳\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:35:07', 51);
INSERT INTO `sys_oper_log` VALUES (196, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"无符号整数\",\"dictSort\":0,\"dictType\":\"beta_hardware_data_type\",\"dictValue\":\"无符号整数\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:35:19', 61);
INSERT INTO `sys_oper_log` VALUES (197, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"有符号整数\",\"dictSort\":0,\"dictType\":\"beta_hardware_data_type\",\"dictValue\":\"有符号整数\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:35:27', 50);
INSERT INTO `sys_oper_log` VALUES (198, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"浮点值\",\"dictSort\":0,\"dictType\":\"beta_hardware_data_type\",\"dictValue\":\"浮点值\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:35:38', 59);
INSERT INTO `sys_oper_log` VALUES (199, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"位序值\",\"dictSort\":0,\"dictType\":\"beta_hardware_data_type\",\"dictValue\":\"位序值\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:35:49', 58);
INSERT INTO `sys_oper_log` VALUES (200, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"hardware_property\",\"className\":\"BsHardwareProperty\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":276,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:31:45\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":21,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 09:32:16\",\"usableColumn\":false},{\"capJavaField\":\"HardwareId\",\"columnComment\":\"硬件编号\",\"columnId\":277,\"columnName\":\"hardware_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:31:45\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"hardwareId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":21,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 09:32:16\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"属性编号\",\"columnId\":278,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:31:45\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":21,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 09:32:16\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"属性名称\",\"columnId\":279,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:31:45\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:36:02', 580);
INSERT INTO `sys_oper_log` VALUES (201, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_hardware\"}', NULL, 0, NULL, '2025-02-18 09:36:31', 84);
INSERT INTO `sys_oper_log` VALUES (202, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"bs_gateway_device,bs_gateway\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:51:36', 1537);
INSERT INTO `sys_oper_log` VALUES (203, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"gateway_device\",\"className\":\"BsGatewayDevice\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":324,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:51:35\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":23,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"GatewayId\",\"columnComment\":\"网关编号\",\"columnId\":325,\"columnName\":\"gateway_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:51:35\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"gatewayId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":23,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"SubnetCoed\",\"columnComment\":\"子网关编号\",\"columnId\":326,\"columnName\":\"subnet_coed\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:51:35\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"subnetCoed\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":23,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"设备编号\",\"columnId\":327,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:51:35\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRe', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:51:58', 563);
INSERT INTO `sys_oper_log` VALUES (204, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"gateway\",\"className\":\"BsGateway\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":293,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:51:34\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":22,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"网关编号\",\"columnId\":294,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:51:34\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":22,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"网关名称\",\"columnId\":295,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:51:34\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":22,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":296,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:51:34\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"custo', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:53:30', 1029);
INSERT INTO `sys_oper_log` VALUES (205, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_gateway\"}', NULL, 0, NULL, '2025-02-18 09:53:33', 139);
INSERT INTO `sys_oper_log` VALUES (206, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"gateway\",\"className\":\"BsGateway\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":293,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:51:34\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":22,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 09:53:29\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"网关编号\",\"columnId\":294,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:51:34\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":22,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 09:53:29\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"网关名称\",\"columnId\":295,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:51:34\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":22,\"updateBy\":\"\",\"updateTime\":\"2025-02-18 09:53:29\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":296,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-18 09:51:34\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-18 09:55:19', 939);
INSERT INTO `sys_oper_log` VALUES (207, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_gateway\"}', NULL, 0, NULL, '2025-02-18 09:55:23', 160);
INSERT INTO `sys_oper_log` VALUES (208, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"贝腾设备销售类型\",\"dictType\":\"beta_device_sales_type\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:16:18', 65);
INSERT INTO `sys_oper_log` VALUES (209, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"直销\",\"dictSort\":0,\"dictType\":\"beta_device_sales_type\",\"dictValue\":\"直销\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:16:35', 55);
INSERT INTO `sys_oper_log` VALUES (210, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"渠道\",\"dictSort\":0,\"dictType\":\"beta_device_sales_type\",\"dictValue\":\"渠道\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:16:43', 54);
INSERT INTO `sys_oper_log` VALUES (211, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"国际\",\"dictSort\":0,\"dictType\":\"beta_device_sales_type\",\"dictValue\":\"国际\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:16:50', 57);
INSERT INTO `sys_oper_log` VALUES (212, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"贝腾设备状态\",\"dictType\":\"beta_device_status\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:23:22', 19236);
INSERT INTO `sys_oper_log` VALUES (213, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"dictName\":\"贝腾设备状态\",\"dictType\":\"beta_device_status\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"新增字典\'贝腾设备状态\'失败，字典类型已存在\",\"code\":500}', 0, NULL, '2025-02-19 05:23:22', 15);
INSERT INTO `sys_oper_log` VALUES (214, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"dictName\":\"贝腾设备状态\",\"dictType\":\"beta_device_status\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"新增字典\'贝腾设备状态\'失败，字典类型已存在\",\"code\":500}', 0, NULL, '2025-02-19 05:23:25', 19191);
INSERT INTO `sys_oper_log` VALUES (215, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"正常\",\"dictSort\":0,\"dictType\":\"beta_device_status\",\"dictValue\":\"正常\",\"listClass\":\"success\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:23:52', 50);
INSERT INTO `sys_oper_log` VALUES (216, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"离线\",\"dictSort\":0,\"dictType\":\"beta_device_status\",\"dictValue\":\"离线\",\"listClass\":\"warning\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:24:10', 50);
INSERT INTO `sys_oper_log` VALUES (217, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"故障\",\"dictSort\":0,\"dictType\":\"beta_device_status\",\"dictValue\":\"故障\",\"listClass\":\"danger\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:24:18', 52);
INSERT INTO `sys_oper_log` VALUES (218, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"01是否\",\"dictType\":\"sys_int_yes_no\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:25:04', 58);
INSERT INTO `sys_oper_log` VALUES (219, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"否\",\"dictSort\":0,\"dictType\":\"sys_int_yes_no\",\"dictValue\":\"0\",\"listClass\":\"info\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:25:21', 59);
INSERT INTO `sys_oper_log` VALUES (220, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"是\",\"dictSort\":0,\"dictType\":\"sys_int_yes_no\",\"dictValue\":\"1\",\"listClass\":\"success\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:25:29', 52);
INSERT INTO `sys_oper_log` VALUES (221, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"bs_device\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:26:14', 1616);
INSERT INTO `sys_oper_log` VALUES (222, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"贝腾客户行业\",\"dictType\":\"beta_custoemr_industry\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:27:36', 51);
INSERT INTO `sys_oper_log` VALUES (223, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"电厂\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"电厂\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:27:53', 54);
INSERT INTO `sys_oper_log` VALUES (224, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"汽车制造\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"汽车制造\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:28:00', 48);
INSERT INTO `sys_oper_log` VALUES (225, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"电子\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"电子\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:28:05', 54);
INSERT INTO `sys_oper_log` VALUES (226, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"电池\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"电池\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:28:12', 49);
INSERT INTO `sys_oper_log` VALUES (227, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"5 制药\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"5 制药\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:28:19', 48);
INSERT INTO `sys_oper_log` VALUES (228, '字典数据', 2, 'com.ruoyi.web.controller.system.SysDictDataController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:28:19\",\"default\":false,\"dictCode\":129,\"dictLabel\":\"制药\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"制药\",\"isDefault\":\"N\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:28:26', 50);
INSERT INTO `sys_oper_log` VALUES (229, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"食品\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"食品\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:28:32', 55);
INSERT INTO `sys_oper_log` VALUES (230, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"包装纸业\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"包装纸业\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:28:38', 47);
INSERT INTO `sys_oper_log` VALUES (231, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"橡胶\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"橡胶\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:28:44', 48);
INSERT INTO `sys_oper_log` VALUES (232, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"化工\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"化工\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:28:51', 47);
INSERT INTO `sys_oper_log` VALUES (233, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"医疗\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"医疗\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:28:57', 45);
INSERT INTO `sys_oper_log` VALUES (234, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"铝业\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"铝业\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:29:02', 56);
INSERT INTO `sys_oper_log` VALUES (235, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"玻璃\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"玻璃\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:29:07', 46);
INSERT INTO `sys_oper_log` VALUES (236, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"烟草\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"烟草\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:29:16', 59);
INSERT INTO `sys_oper_log` VALUES (237, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"烟草\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"烟草\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:29:21', 47);
INSERT INTO `sys_oper_log` VALUES (238, '字典类型', 3, 'com.ruoyi.web.controller.system.SysDictDataController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/dict/data/138', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:29:26', 60);
INSERT INTO `sys_oper_log` VALUES (239, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"纺织\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"纺织\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:29:38', 47);
INSERT INTO `sys_oper_log` VALUES (240, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"钢铁\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"钢铁\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:29:44', 46);
INSERT INTO `sys_oper_log` VALUES (241, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"水泥\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"水泥\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:29:50', 61);
INSERT INTO `sys_oper_log` VALUES (242, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"水泥\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"水泥\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:29:56', 49);
INSERT INTO `sys_oper_log` VALUES (243, '字典类型', 3, 'com.ruoyi.web.controller.system.SysDictDataController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/dict/data/142', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:30:01', 59);
INSERT INTO `sys_oper_log` VALUES (244, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"机械\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"机械\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:30:09', 44);
INSERT INTO `sys_oper_log` VALUES (245, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"其他\",\"dictSort\":0,\"dictType\":\"beta_custoemr_industry\",\"dictValue\":\"其他\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:30:15', 55);
INSERT INTO `sys_oper_log` VALUES (246, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"device\",\"className\":\"BsDevice\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":339,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"设备编号\",\"columnId\":340,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"设备名称\",\"columnId\":341,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"DisplayName\",\"columnComment\":\"显示名称\",\"columnId\":342,\"columnName\":\"display_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"disp', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:30:21', 1523);
INSERT INTO `sys_oper_log` VALUES (247, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"device\",\"className\":\"BsDevice\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":339,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 05:30:20\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"设备编号\",\"columnId\":340,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 05:30:20\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"设备名称\",\"columnId\":341,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 05:30:20\",\"usableColumn\":false},{\"capJavaField\":\"DisplayName\",\"columnComment\":\"显示名称\",\"columnId\":342,\"columnName\":\"display_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:33:14', 1715);
INSERT INTO `sys_oper_log` VALUES (248, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"device\",\"className\":\"BsDevice\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":339,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 05:33:12\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"设备编号\",\"columnId\":340,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 05:33:12\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"设备名称\",\"columnId\":341,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 05:33:12\",\"usableColumn\":false},{\"capJavaField\":\"DisplayName\",\"columnComment\":\"显示名称\",\"columnId\":342,\"columnName\":\"display_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:33:35', 1428);
INSERT INTO `sys_oper_log` VALUES (249, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_device\"}', NULL, 0, NULL, '2025-02-19 05:33:37', 209);
INSERT INTO `sys_oper_log` VALUES (250, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/bs_device', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:34:57', 1393);
INSERT INTO `sys_oper_log` VALUES (251, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/bs_device', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:35:29', 1574);
INSERT INTO `sys_oper_log` VALUES (252, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"device\",\"className\":\"BsDevice\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":339,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 05:35:27\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"设备编号\",\"columnId\":340,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 05:35:27\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"设备名称\",\"columnId\":341,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 05:35:27\",\"usableColumn\":false},{\"capJavaField\":\"DisplayName\",\"columnComment\":\"显示名称\",\"columnId\":342,\"columnName\":\"display_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:36:50', 1460);
INSERT INTO `sys_oper_log` VALUES (253, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"device\",\"className\":\"BsDevice\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":339,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 05:36:48\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"设备编号\",\"columnId\":340,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 05:36:48\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"设备名称\",\"columnId\":341,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 05:36:48\",\"usableColumn\":false},{\"capJavaField\":\"DisplayName\",\"columnComment\":\"显示名称\",\"columnId\":342,\"columnName\":\"display_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 05:26:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 05:36:57', 1411);
INSERT INTO `sys_oper_log` VALUES (254, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_device\"}', NULL, 0, NULL, '2025-02-19 05:36:59', 111);
INSERT INTO `sys_oper_log` VALUES (255, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"bs_fault_bill\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:18:32', 800);
INSERT INTO `sys_oper_log` VALUES (256, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"fault_bill\",\"className\":\"BsFaultBill\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":396,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:18:31\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"DeviceId\",\"columnComment\":\"设备编号\",\"columnId\":397,\"columnName\":\"device_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:18:31\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"deviceId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"DeviceName\",\"columnComment\":\"设备名称\",\"columnId\":398,\"columnName\":\"device_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:18:31\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"deviceName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"AgentId\",\"columnComment\":\"代理商编号\",\"columnId\":399,\"columnName\":\"agent_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:18:31\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:19:14', 688);
INSERT INTO `sys_oper_log` VALUES (257, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"贝腾故障状态\",\"dictType\":\"beta_fault_status\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:19:53', 44);
INSERT INTO `sys_oper_log` VALUES (258, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"故障中\",\"dictSort\":0,\"dictType\":\"beta_fault_status\",\"dictValue\":\"故障中\",\"listClass\":\"danger\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:20:27', 42);
INSERT INTO `sys_oper_log` VALUES (259, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"维修中\",\"dictSort\":0,\"dictType\":\"beta_fault_status\",\"dictValue\":\"维修中\",\"listClass\":\"info\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:20:43', 42);
INSERT INTO `sys_oper_log` VALUES (260, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"已维修\",\"dictSort\":0,\"dictType\":\"beta_fault_status\",\"dictValue\":\"已维修\",\"listClass\":\"warning\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:20:54', 42);
INSERT INTO `sys_oper_log` VALUES (261, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"已结束\",\"dictSort\":0,\"dictType\":\"beta_fault_status\",\"dictValue\":\"已结束\",\"listClass\":\"success\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:21:05', 42);
INSERT INTO `sys_oper_log` VALUES (262, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"贝腾维修类型\",\"dictType\":\"beta_fix_type\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:21:28', 42);
INSERT INTO `sys_oper_log` VALUES (263, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"调试\",\"dictSort\":0,\"dictType\":\"beta_fix_type\",\"dictValue\":\"调试\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:21:38', 44);
INSERT INTO `sys_oper_log` VALUES (264, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"维修\",\"dictSort\":0,\"dictType\":\"beta_fix_type\",\"dictValue\":\"维修\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:21:45', 42);
INSERT INTO `sys_oper_log` VALUES (265, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"保养\",\"dictSort\":0,\"dictType\":\"beta_fix_type\",\"dictValue\":\"保养\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:21:52', 42);
INSERT INTO `sys_oper_log` VALUES (266, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"fault_bill\",\"className\":\"BsFaultBill\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":396,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:18:31\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:19:14\",\"usableColumn\":false},{\"capJavaField\":\"DeviceId\",\"columnComment\":\"设备编号\",\"columnId\":397,\"columnName\":\"device_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:18:31\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"deviceId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:19:14\",\"usableColumn\":false},{\"capJavaField\":\"DeviceName\",\"columnComment\":\"设备名称\",\"columnId\":398,\"columnName\":\"device_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:18:31\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"deviceName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:19:14\",\"usableColumn\":false},{\"capJavaField\":\"AgentId\",\"columnComment\":\"代理商编号\",\"columnId\":399,\"columnName\":\"agent_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:18:31\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:22:38', 743);
INSERT INTO `sys_oper_log` VALUES (267, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"fault_bill\",\"className\":\"BsFaultBill\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":396,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:18:31\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:22:38\",\"usableColumn\":false},{\"capJavaField\":\"DeviceId\",\"columnComment\":\"设备编号\",\"columnId\":397,\"columnName\":\"device_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:18:31\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"deviceId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:22:38\",\"usableColumn\":false},{\"capJavaField\":\"DeviceName\",\"columnComment\":\"设备名称\",\"columnId\":398,\"columnName\":\"device_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:18:31\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"deviceName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:22:38\",\"usableColumn\":false},{\"capJavaField\":\"AgentId\",\"columnComment\":\"代理商编号\",\"columnId\":399,\"columnName\":\"agent_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:18:31\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:23:05', 770);
INSERT INTO `sys_oper_log` VALUES (268, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_fault_bill\"}', NULL, 0, NULL, '2025-02-19 07:23:07', 161);
INSERT INTO `sys_oper_log` VALUES (269, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"bs_feedback\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:29:55', 466);
INSERT INTO `sys_oper_log` VALUES (270, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/bs_feedback', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:30:29', 362);
INSERT INTO `sys_oper_log` VALUES (271, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/bs_feedback', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:30:43', 315);
INSERT INTO `sys_oper_log` VALUES (272, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"feedback\",\"className\":\"BsFeedback\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":420,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:29:55\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:30:43\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":421,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:29:55\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"customerId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:30:43\",\"usableColumn\":false},{\"capJavaField\":\"CustomerName\",\"columnComment\":\"客户名称\",\"columnId\":422,\"columnName\":\"customer_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:29:55\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"customerName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:30:43\",\"usableColumn\":false},{\"capJavaField\":\"Type\",\"columnComment\":\"反馈类型\",\"columnId\":423,\"columnName\":\"type\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:29:55\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"select\",\"increment\":fal', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:31:09', 427);
INSERT INTO `sys_oper_log` VALUES (273, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_feedback\"}', NULL, 0, NULL, '2025-02-19 07:31:12', 123);
INSERT INTO `sys_oper_log` VALUES (274, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"bs_sequence_apply\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:39:37', 532);
INSERT INTO `sys_oper_log` VALUES (275, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"sequence_apply\",\"className\":\"BsSequenceApply\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":430,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:39:37\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":27,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"申请单号\",\"columnId\":431,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:39:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":27,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":432,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:39:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"customerId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":27,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerName\",\"columnComment\":\"客户名称\",\"columnId\":433,\"columnName\":\"customer_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:39:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isR', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:40:27', 597);
INSERT INTO `sys_oper_log` VALUES (276, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"贝腾序列号申请状态\",\"dictType\":\"beta_sequence_apply_status\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:41:03', 58);
INSERT INTO `sys_oper_log` VALUES (277, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"待回复\",\"dictSort\":0,\"dictType\":\"beta_sequence_apply_status\",\"dictValue\":\"待回复\",\"listClass\":\"primary\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:41:25', 54);
INSERT INTO `sys_oper_log` VALUES (278, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"已通过\",\"dictSort\":0,\"dictType\":\"beta_sequence_apply_status\",\"dictValue\":\"已通过\",\"listClass\":\"success\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:41:36', 51);
INSERT INTO `sys_oper_log` VALUES (279, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"sequence_apply\",\"className\":\"BsSequenceApply\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":430,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:39:37\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":27,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:40:27\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"申请单号\",\"columnId\":431,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:39:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":27,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:40:27\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":432,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:39:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"customerId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":27,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:40:27\",\"usableColumn\":false},{\"capJavaField\":\"CustomerName\",\"columnComment\":\"客户名称\",\"columnId\":433,\"columnName\":\"customer_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:39:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":fal', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:41:48', 517);
INSERT INTO `sys_oper_log` VALUES (280, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"sequence_apply\",\"className\":\"BsSequenceApply\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":430,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:39:37\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":27,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:41:47\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"申请单号\",\"columnId\":431,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:39:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":27,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:41:47\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":432,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:39:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"customerId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":27,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:41:47\",\"usableColumn\":false},{\"capJavaField\":\"CustomerName\",\"columnComment\":\"客户名称\",\"columnId\":433,\"columnName\":\"customer_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:39:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":fal', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:42:00', 441);
INSERT INTO `sys_oper_log` VALUES (281, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_sequence_apply\"}', NULL, 0, NULL, '2025-02-19 07:42:02', 122);
INSERT INTO `sys_oper_log` VALUES (282, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"bs_statistic_sales_trend\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:50:06', 780);
INSERT INTO `sys_oper_log` VALUES (283, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"statistic_sales_trend\",\"className\":\"BsStatisticSalesTrend\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":445,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:50:06\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":28,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"销售单号\",\"columnId\":446,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:50:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":28,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"DeviceId\",\"columnComment\":\"设备编号\",\"columnId\":447,\"columnName\":\"device_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:50:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"deviceId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":28,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"DeviceName\",\"columnComment\":\"设备名称\",\"columnId\":448,\"columnName\":\"device_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:50:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"i', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:50:44', 655);
INSERT INTO `sys_oper_log` VALUES (284, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"statistic_sales_trend\",\"className\":\"BsStatisticSalesTrend\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":445,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:50:06\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":28,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:50:43\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"销售单号\",\"columnId\":446,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:50:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":28,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:50:43\",\"usableColumn\":false},{\"capJavaField\":\"DeviceId\",\"columnComment\":\"设备编号\",\"columnId\":447,\"columnName\":\"device_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:50:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"deviceId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":28,\"updateBy\":\"\",\"updateTime\":\"2025-02-19 07:50:43\",\"usableColumn\":false},{\"capJavaField\":\"DeviceName\",\"columnComment\":\"设备名称\",\"columnId\":448,\"columnName\":\"device_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 07:50:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 07:51:34', 751);
INSERT INTO `sys_oper_log` VALUES (285, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_statistic_sales_trend\"}', NULL, 0, NULL, '2025-02-19 07:51:37', 153);
INSERT INTO `sys_oper_log` VALUES (286, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"bs_statistic_device_status\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 08:02:45', 923);
INSERT INTO `sys_oper_log` VALUES (287, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"statistic_device_status\",\"className\":\"BsStatisticDeviceStatus\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":468,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 08:02:44\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":29,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StatisticDate\",\"columnComment\":\"统计日期\",\"columnId\":469,\"columnName\":\"statistic_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 08:02:44\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"statisticDate\",\"javaType\":\"Date\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"BETWEEN\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":29,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"AgentId\",\"columnComment\":\"代理商编号\",\"columnId\":470,\"columnName\":\"agent_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 08:02:44\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"agentId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":29,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"AgentName\",\"columnComment\":\"代理商名称\",\"columnId\":471,\"columnName\":\"agent_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 08:02:44\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 08:03:40', 885);
INSERT INTO `sys_oper_log` VALUES (288, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_statistic_device_status\"}', NULL, 0, NULL, '2025-02-19 08:03:45', 137);
INSERT INTO `sys_oper_log` VALUES (289, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"bs_statistic_air_compress\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 08:12:27', 1004);
INSERT INTO `sys_oper_log` VALUES (290, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"statistic_air_compress\",\"className\":\"BsStatisticAirCompress\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":493,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 08:12:26\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":30,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StatisticDate\",\"columnComment\":\"统计日期\",\"columnId\":494,\"columnName\":\"statistic_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 08:12:26\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"statisticDate\",\"javaType\":\"Date\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"BETWEEN\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":30,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"AgentId\",\"columnComment\":\"代理商编号\",\"columnId\":495,\"columnName\":\"agent_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 08:12:26\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"agentId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":30,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"AgentName\",\"columnComment\":\"代理商名称\",\"columnId\":496,\"columnName\":\"agent_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-02-19 08:12:26\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-19 08:13:12', 1081);
INSERT INTO `sys_oper_log` VALUES (291, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"bs_statistic_air_compress\"}', NULL, 0, NULL, '2025-02-19 08:13:22', 163);

-- ----------------------------
-- Table structure for sys_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_post`;
CREATE TABLE `sys_post`  (
  `post_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '岗位ID',
  `post_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '岗位编码',
  `post_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '岗位名称',
  `post_sort` int(4) NOT NULL COMMENT '显示顺序',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`post_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '岗位信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_post
-- ----------------------------
INSERT INTO `sys_post` VALUES (1, 'ceo', '董事长', 1, '0', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_post` VALUES (2, 'se', '项目经理', 2, '0', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_post` VALUES (3, 'hr', '人力资源', 3, '0', 'admin', '2025-02-14 22:36:21', '', NULL, '');
INSERT INTO `sys_post` VALUES (4, 'user', '普通员工', 4, '0', 'admin', '2025-02-14 22:36:21', '', NULL, '');

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `role_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '角色名称',
  `role_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '角色权限字符串',
  `role_sort` int(4) NOT NULL COMMENT '显示顺序',
  `data_scope` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限）',
  `menu_check_strictly` tinyint(1) NULL DEFAULT 1 COMMENT '菜单树选择项是否关联显示',
  `dept_check_strictly` tinyint(1) NULL DEFAULT 1 COMMENT '部门树选择项是否关联显示',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '角色状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 105 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '超级管理员', 'admin', 1, '1', 1, 1, '0', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '超级管理员');
INSERT INTO `sys_role` VALUES (2, '普通角色', 'common', 2, '2', 1, 1, '0', '0', 'admin', '2025-02-14 22:36:21', '', NULL, '普通角色');
INSERT INTO `sys_role` VALUES (100, '渠道伙伴', '渠道伙伴', 0, '1', 1, 1, '0', '0', 'admin', '2025-02-18 08:20:25', '', NULL, NULL);
INSERT INTO `sys_role` VALUES (101, '终端客户', '终端客户', 0, '1', 1, 1, '0', '0', 'admin', '2025-02-18 08:20:35', '', NULL, NULL);
INSERT INTO `sys_role` VALUES (102, '维修工程师', '维修工程师', 0, '1', 1, 1, '0', '0', 'admin', '2025-02-18 08:20:45', '', NULL, NULL);
INSERT INTO `sys_role` VALUES (103, '销售人员', '销售人员', 0, '1', 1, 1, '0', '0', 'admin', '2025-02-18 08:20:56', '', NULL, NULL);
INSERT INTO `sys_role` VALUES (104, '售后工程师', '售后工程师', 0, '1', 1, 1, '0', '0', 'admin', '2025-02-18 08:21:08', '', NULL, NULL);

-- ----------------------------
-- Table structure for sys_role_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_dept`;
CREATE TABLE `sys_role_dept`  (
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  `dept_id` bigint(20) NOT NULL COMMENT '部门ID',
  PRIMARY KEY (`role_id`, `dept_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色和部门关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role_dept
-- ----------------------------
INSERT INTO `sys_role_dept` VALUES (2, 100);
INSERT INTO `sys_role_dept` VALUES (2, 101);
INSERT INTO `sys_role_dept` VALUES (2, 105);

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  `menu_id` bigint(20) NOT NULL COMMENT '菜单ID',
  PRIMARY KEY (`role_id`, `menu_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色和菜单关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (2, 1);
INSERT INTO `sys_role_menu` VALUES (2, 2);
INSERT INTO `sys_role_menu` VALUES (2, 3);
INSERT INTO `sys_role_menu` VALUES (2, 4);
INSERT INTO `sys_role_menu` VALUES (2, 100);
INSERT INTO `sys_role_menu` VALUES (2, 101);
INSERT INTO `sys_role_menu` VALUES (2, 102);
INSERT INTO `sys_role_menu` VALUES (2, 103);
INSERT INTO `sys_role_menu` VALUES (2, 104);
INSERT INTO `sys_role_menu` VALUES (2, 105);
INSERT INTO `sys_role_menu` VALUES (2, 106);
INSERT INTO `sys_role_menu` VALUES (2, 107);
INSERT INTO `sys_role_menu` VALUES (2, 108);
INSERT INTO `sys_role_menu` VALUES (2, 109);
INSERT INTO `sys_role_menu` VALUES (2, 110);
INSERT INTO `sys_role_menu` VALUES (2, 111);
INSERT INTO `sys_role_menu` VALUES (2, 112);
INSERT INTO `sys_role_menu` VALUES (2, 113);
INSERT INTO `sys_role_menu` VALUES (2, 114);
INSERT INTO `sys_role_menu` VALUES (2, 115);
INSERT INTO `sys_role_menu` VALUES (2, 116);
INSERT INTO `sys_role_menu` VALUES (2, 117);
INSERT INTO `sys_role_menu` VALUES (2, 500);
INSERT INTO `sys_role_menu` VALUES (2, 501);
INSERT INTO `sys_role_menu` VALUES (2, 1000);
INSERT INTO `sys_role_menu` VALUES (2, 1001);
INSERT INTO `sys_role_menu` VALUES (2, 1002);
INSERT INTO `sys_role_menu` VALUES (2, 1003);
INSERT INTO `sys_role_menu` VALUES (2, 1004);
INSERT INTO `sys_role_menu` VALUES (2, 1005);
INSERT INTO `sys_role_menu` VALUES (2, 1006);
INSERT INTO `sys_role_menu` VALUES (2, 1007);
INSERT INTO `sys_role_menu` VALUES (2, 1008);
INSERT INTO `sys_role_menu` VALUES (2, 1009);
INSERT INTO `sys_role_menu` VALUES (2, 1010);
INSERT INTO `sys_role_menu` VALUES (2, 1011);
INSERT INTO `sys_role_menu` VALUES (2, 1012);
INSERT INTO `sys_role_menu` VALUES (2, 1013);
INSERT INTO `sys_role_menu` VALUES (2, 1014);
INSERT INTO `sys_role_menu` VALUES (2, 1015);
INSERT INTO `sys_role_menu` VALUES (2, 1016);
INSERT INTO `sys_role_menu` VALUES (2, 1017);
INSERT INTO `sys_role_menu` VALUES (2, 1018);
INSERT INTO `sys_role_menu` VALUES (2, 1019);
INSERT INTO `sys_role_menu` VALUES (2, 1020);
INSERT INTO `sys_role_menu` VALUES (2, 1021);
INSERT INTO `sys_role_menu` VALUES (2, 1022);
INSERT INTO `sys_role_menu` VALUES (2, 1023);
INSERT INTO `sys_role_menu` VALUES (2, 1024);
INSERT INTO `sys_role_menu` VALUES (2, 1025);
INSERT INTO `sys_role_menu` VALUES (2, 1026);
INSERT INTO `sys_role_menu` VALUES (2, 1027);
INSERT INTO `sys_role_menu` VALUES (2, 1028);
INSERT INTO `sys_role_menu` VALUES (2, 1029);
INSERT INTO `sys_role_menu` VALUES (2, 1030);
INSERT INTO `sys_role_menu` VALUES (2, 1031);
INSERT INTO `sys_role_menu` VALUES (2, 1032);
INSERT INTO `sys_role_menu` VALUES (2, 1033);
INSERT INTO `sys_role_menu` VALUES (2, 1034);
INSERT INTO `sys_role_menu` VALUES (2, 1035);
INSERT INTO `sys_role_menu` VALUES (2, 1036);
INSERT INTO `sys_role_menu` VALUES (2, 1037);
INSERT INTO `sys_role_menu` VALUES (2, 1038);
INSERT INTO `sys_role_menu` VALUES (2, 1039);
INSERT INTO `sys_role_menu` VALUES (2, 1040);
INSERT INTO `sys_role_menu` VALUES (2, 1041);
INSERT INTO `sys_role_menu` VALUES (2, 1042);
INSERT INTO `sys_role_menu` VALUES (2, 1043);
INSERT INTO `sys_role_menu` VALUES (2, 1044);
INSERT INTO `sys_role_menu` VALUES (2, 1045);
INSERT INTO `sys_role_menu` VALUES (2, 1046);
INSERT INTO `sys_role_menu` VALUES (2, 1047);
INSERT INTO `sys_role_menu` VALUES (2, 1048);
INSERT INTO `sys_role_menu` VALUES (2, 1049);
INSERT INTO `sys_role_menu` VALUES (2, 1050);
INSERT INTO `sys_role_menu` VALUES (2, 1051);
INSERT INTO `sys_role_menu` VALUES (2, 1052);
INSERT INTO `sys_role_menu` VALUES (2, 1053);
INSERT INTO `sys_role_menu` VALUES (2, 1054);
INSERT INTO `sys_role_menu` VALUES (2, 1055);
INSERT INTO `sys_role_menu` VALUES (2, 1056);
INSERT INTO `sys_role_menu` VALUES (2, 1057);
INSERT INTO `sys_role_menu` VALUES (2, 1058);
INSERT INTO `sys_role_menu` VALUES (2, 1059);
INSERT INTO `sys_role_menu` VALUES (2, 1060);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `user_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `wx_open_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '微信公众平台唯一标识',
  `dept_id` bigint(20) NULL DEFAULT NULL COMMENT '部门ID',
  `user_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户账号',
  `nick_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户昵称',
  `user_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '00' COMMENT '用户类型（00系统用户）',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户邮箱',
  `phonenumber` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '手机号码',
  `sex` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '用户性别（0男 1女 2未知）',
  `avatar` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '头像地址',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '密码',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '帐号状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `login_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '最后登录IP',
  `login_date` datetime NULL DEFAULT NULL COMMENT '最后登录时间',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, NULL, 103, 'admin', '管理员', '00', 'peng_hongru@163.com', '15888888888', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '119.123.133.56', '2025-02-18 11:22:15', 'admin', '2025-02-14 22:36:21', '', '2025-02-18 11:22:15', '管理员');
INSERT INTO `sys_user` VALUES (2, NULL, 105, 'test', '测试员', '00', 'peng_hongru@163.com', '15666666666', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2025-02-14 22:36:21', 'admin', '2025-02-14 22:36:21', '', NULL, '测试员');

-- ----------------------------
-- Table structure for sys_user_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_post`;
CREATE TABLE `sys_user_post`  (
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `post_id` bigint(20) NOT NULL COMMENT '岗位ID',
  PRIMARY KEY (`user_id`, `post_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户与岗位关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_post
-- ----------------------------
INSERT INTO `sys_user_post` VALUES (1, 1);
INSERT INTO `sys_user_post` VALUES (2, 2);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`user_id`, `role_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户和角色关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1);
INSERT INTO `sys_user_role` VALUES (2, 2);

-- ----------------------------
-- Procedure structure for proc_jmdemo
-- ----------------------------
DROP PROCEDURE IF EXISTS `proc_jmdemo`;
delimiter ;;
CREATE PROCEDURE `proc_jmdemo`(IN pageNo INT,IN pageSize INT)
BEGIN
		DECLARE begin_no INT;
		SET begin_no = (pageNo-1)*pageSize;
 
		-- 分页查询列表
		SELECT * FROM rep_demo_dxtj
		WHERE id >= (
			SELECT id FROM rep_demo_dxtj
			ORDER BY id ASC
			LIMIT begin_no,1
		)
		ORDER BY id ASC
		LIMIT pageSize;
 
END
;;
delimiter ;

SET FOREIGN_KEY_CHECKS = 1;
