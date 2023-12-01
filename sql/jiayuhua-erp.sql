/*
 Navicat Premium Data Transfer

 Source Server         : jiayuhua-erp
 Source Server Type    : MySQL
 Source Server Version : 50740
 Source Host           : 139.9.85.218:3306
 Source Schema         : jiayuhua-erp

 Target Server Type    : MySQL
 Target Server Version : 50740
 File Encoding         : 65001

 Date: 01/12/2023 17:38:11
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for QRTZ_BLOB_TRIGGERS
-- ----------------------------
DROP TABLE IF EXISTS `QRTZ_BLOB_TRIGGERS`;
CREATE TABLE `QRTZ_BLOB_TRIGGERS`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `blob_data` blob NULL COMMENT '存放持久化Trigger对象',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `QRTZ_BLOB_TRIGGERS_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `QRTZ_TRIGGERS` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'Blob类型的触发器表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of QRTZ_BLOB_TRIGGERS
-- ----------------------------

-- ----------------------------
-- Table structure for QRTZ_CALENDARS
-- ----------------------------
DROP TABLE IF EXISTS `QRTZ_CALENDARS`;
CREATE TABLE `QRTZ_CALENDARS`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `calendar_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '日历名称',
  `calendar` blob NOT NULL COMMENT '存放持久化calendar对象',
  PRIMARY KEY (`sched_name`, `calendar_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '日历信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of QRTZ_CALENDARS
-- ----------------------------

-- ----------------------------
-- Table structure for QRTZ_CRON_TRIGGERS
-- ----------------------------
DROP TABLE IF EXISTS `QRTZ_CRON_TRIGGERS`;
CREATE TABLE `QRTZ_CRON_TRIGGERS`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `cron_expression` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'cron表达式',
  `time_zone_id` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '时区',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `QRTZ_CRON_TRIGGERS_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `QRTZ_TRIGGERS` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'Cron类型的触发器表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of QRTZ_CRON_TRIGGERS
-- ----------------------------

-- ----------------------------
-- Table structure for QRTZ_FIRED_TRIGGERS
-- ----------------------------
DROP TABLE IF EXISTS `QRTZ_FIRED_TRIGGERS`;
CREATE TABLE `QRTZ_FIRED_TRIGGERS`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `entry_id` varchar(95) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度器实例id',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `instance_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度器实例名',
  `fired_time` bigint(13) NOT NULL COMMENT '触发的时间',
  `sched_time` bigint(13) NOT NULL COMMENT '定时器制定的时间',
  `priority` int(11) NOT NULL COMMENT '优先级',
  `state` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '状态',
  `job_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '任务名称',
  `job_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '任务组名',
  `is_nonconcurrent` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否并发',
  `requests_recovery` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否接受恢复执行',
  PRIMARY KEY (`sched_name`, `entry_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '已触发的触发器表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of QRTZ_FIRED_TRIGGERS
-- ----------------------------

-- ----------------------------
-- Table structure for QRTZ_JOB_DETAILS
-- ----------------------------
DROP TABLE IF EXISTS `QRTZ_JOB_DETAILS`;
CREATE TABLE `QRTZ_JOB_DETAILS`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `job_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '任务名称',
  `job_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '任务组名',
  `description` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '相关介绍',
  `job_class_name` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '执行任务类名称',
  `is_durable` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '是否持久化',
  `is_nonconcurrent` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '是否并发',
  `is_update_data` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '是否更新数据',
  `requests_recovery` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '是否接受恢复执行',
  `job_data` blob NULL COMMENT '存放持久化job对象',
  PRIMARY KEY (`sched_name`, `job_name`, `job_group`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '任务详细信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of QRTZ_JOB_DETAILS
-- ----------------------------

-- ----------------------------
-- Table structure for QRTZ_LOCKS
-- ----------------------------
DROP TABLE IF EXISTS `QRTZ_LOCKS`;
CREATE TABLE `QRTZ_LOCKS`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `lock_name` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '悲观锁名称',
  PRIMARY KEY (`sched_name`, `lock_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '存储的悲观锁信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of QRTZ_LOCKS
-- ----------------------------

-- ----------------------------
-- Table structure for QRTZ_PAUSED_TRIGGER_GRPS
-- ----------------------------
DROP TABLE IF EXISTS `QRTZ_PAUSED_TRIGGER_GRPS`;
CREATE TABLE `QRTZ_PAUSED_TRIGGER_GRPS`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  PRIMARY KEY (`sched_name`, `trigger_group`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '暂停的触发器表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of QRTZ_PAUSED_TRIGGER_GRPS
-- ----------------------------

-- ----------------------------
-- Table structure for QRTZ_SCHEDULER_STATE
-- ----------------------------
DROP TABLE IF EXISTS `QRTZ_SCHEDULER_STATE`;
CREATE TABLE `QRTZ_SCHEDULER_STATE`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `instance_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '实例名称',
  `last_checkin_time` bigint(13) NOT NULL COMMENT '上次检查时间',
  `checkin_interval` bigint(13) NOT NULL COMMENT '检查间隔时间',
  PRIMARY KEY (`sched_name`, `instance_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '调度器状态表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of QRTZ_SCHEDULER_STATE
-- ----------------------------

-- ----------------------------
-- Table structure for QRTZ_SIMPLE_TRIGGERS
-- ----------------------------
DROP TABLE IF EXISTS `QRTZ_SIMPLE_TRIGGERS`;
CREATE TABLE `QRTZ_SIMPLE_TRIGGERS`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `repeat_count` bigint(7) NOT NULL COMMENT '重复的次数统计',
  `repeat_interval` bigint(12) NOT NULL COMMENT '重复的间隔时间',
  `times_triggered` bigint(10) NOT NULL COMMENT '已经触发的次数',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `QRTZ_SIMPLE_TRIGGERS_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `QRTZ_TRIGGERS` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '简单触发器的信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of QRTZ_SIMPLE_TRIGGERS
-- ----------------------------

-- ----------------------------
-- Table structure for QRTZ_SIMPROP_TRIGGERS
-- ----------------------------
DROP TABLE IF EXISTS `QRTZ_SIMPROP_TRIGGERS`;
CREATE TABLE `QRTZ_SIMPROP_TRIGGERS`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `str_prop_1` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'String类型的trigger的第一个参数',
  `str_prop_2` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'String类型的trigger的第二个参数',
  `str_prop_3` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'String类型的trigger的第三个参数',
  `int_prop_1` int(11) NULL DEFAULT NULL COMMENT 'int类型的trigger的第一个参数',
  `int_prop_2` int(11) NULL DEFAULT NULL COMMENT 'int类型的trigger的第二个参数',
  `long_prop_1` bigint(20) NULL DEFAULT NULL COMMENT 'long类型的trigger的第一个参数',
  `long_prop_2` bigint(20) NULL DEFAULT NULL COMMENT 'long类型的trigger的第二个参数',
  `dec_prop_1` decimal(13, 4) NULL DEFAULT NULL COMMENT 'decimal类型的trigger的第一个参数',
  `dec_prop_2` decimal(13, 4) NULL DEFAULT NULL COMMENT 'decimal类型的trigger的第二个参数',
  `bool_prop_1` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'Boolean类型的trigger的第一个参数',
  `bool_prop_2` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'Boolean类型的trigger的第二个参数',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `QRTZ_SIMPROP_TRIGGERS_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `QRTZ_TRIGGERS` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '同步机制的行锁表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of QRTZ_SIMPROP_TRIGGERS
-- ----------------------------

-- ----------------------------
-- Table structure for QRTZ_TRIGGERS
-- ----------------------------
DROP TABLE IF EXISTS `QRTZ_TRIGGERS`;
CREATE TABLE `QRTZ_TRIGGERS`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '触发器的名字',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '触发器所属组的名字',
  `job_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_job_details表job_name的外键',
  `job_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_job_details表job_group的外键',
  `description` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '相关介绍',
  `next_fire_time` bigint(13) NULL DEFAULT NULL COMMENT '上一次触发时间（毫秒）',
  `prev_fire_time` bigint(13) NULL DEFAULT NULL COMMENT '下一次触发时间（默认为-1表示不触发）',
  `priority` int(11) NULL DEFAULT NULL COMMENT '优先级',
  `trigger_state` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '触发器状态',
  `trigger_type` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '触发器的类型',
  `start_time` bigint(13) NOT NULL COMMENT '开始时间',
  `end_time` bigint(13) NULL DEFAULT NULL COMMENT '结束时间',
  `calendar_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '日程表名称',
  `misfire_instr` smallint(2) NULL DEFAULT NULL COMMENT '补偿执行的策略',
  `job_data` blob NULL COMMENT '存放持久化job对象',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  INDEX `sched_name`(`sched_name`, `job_name`, `job_group`) USING BTREE,
  CONSTRAINT `QRTZ_TRIGGERS_ibfk_1` FOREIGN KEY (`sched_name`, `job_name`, `job_group`) REFERENCES `QRTZ_JOB_DETAILS` (`sched_name`, `job_name`, `job_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '触发器详细信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of QRTZ_TRIGGERS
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
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of gen_table
-- ----------------------------
INSERT INTO `gen_table` VALUES (1, 'jiayuhua_delivery_area', '送货区域表', NULL, NULL, 'DeliveryArea', 'crud', 'com.ruoyi.basic', 'basic', 'delivery_area', '送货区域', 'hongru', '0', '/', '{\"parentMenuId\":2000}', 'admin', '2023-11-30 16:13:35', '', '2023-11-30 16:14:18', NULL);
INSERT INTO `gen_table` VALUES (2, 'jiayuhua_product_name', '品名表', NULL, NULL, 'ProductName', 'crud', 'com.ruoyi.basic', 'basic', 'product_name', '品名', 'hongru', '0', '/', '{\"parentMenuId\":\"2000\"}', 'admin', '2023-11-30 16:52:30', '', '2023-11-30 16:53:26', NULL);
INSERT INTO `gen_table` VALUES (3, 'jiayuhua_sales_area', '销售区域表', NULL, NULL, 'SalesArea', 'crud', 'com.ruoyi.basic', 'basic', 'sales_area', '销售区域', 'hongru', '0', '/', '{\"parentMenuId\":\"2000\"}', 'admin', '2023-11-30 17:38:21', '', '2023-11-30 17:47:22', NULL);
INSERT INTO `gen_table` VALUES (4, 'jiayuhua_transport_fleet', '运输车队表', NULL, NULL, 'TransportFleet', 'crud', 'com.ruoyi.basic', 'basic', 'transport_fleet', '运输车队', 'hongru', '0', '/', '{\"parentMenuId\":\"2000\"}', 'admin', '2023-11-30 19:32:51', '', '2023-12-01 16:23:48', NULL);
INSERT INTO `gen_table` VALUES (5, 'jiayuhua_port', '港口表', NULL, NULL, 'Port', 'crud', 'com.ruoyi.basic', 'basic', 'port', '港口', 'hongru', '0', '/', '{\"parentMenuId\":\"2000\"}', 'admin', '2023-12-01 08:02:42', '', '2023-12-01 16:24:10', NULL);
INSERT INTO `gen_table` VALUES (6, 'jiayuhua_shipping_company', '船务公司表', NULL, NULL, 'ShippingCompany', 'crud', 'com.ruoyi.basic', 'basic', 'shipping_company', '船务公司', 'hongru', '0', '/', '{\"parentMenuId\":\"2000\"}', 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28', NULL);
INSERT INTO `gen_table` VALUES (7, 'jiayuhua_supplier', '供应商表', NULL, NULL, 'Supplier', 'crud', 'com.ruoyi.relation', 'relation', 'supplier', '供应商', 'hongru', '0', '/', '{\"parentMenuId\":\"2001\"}', 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46', NULL);
INSERT INTO `gen_table` VALUES (8, 'jiayuhua_supplier_visit_record', '供应商拜访记录表', NULL, NULL, 'SupplierVisitRecord', 'crud', 'com.ruoyi.relation', 'relation', 'supplier_viist_record', '供应商拜访记录', 'hongru', '0', '/', '{\"parentMenuId\":\"2001\"}', 'admin', '2023-12-01 09:51:04', '', '2023-12-01 09:55:20', NULL);
INSERT INTO `gen_table` VALUES (9, 'jiayuhua_sales_customer', '销售客户表', NULL, NULL, 'SalesCustomer', 'crud', 'com.ruoyi.relation', 'relation', 'sales_customer', '销售客户', 'hongru', '0', '/', '{\"parentMenuId\":\"2001\"}', 'admin', '2023-12-01 12:15:13', '', '2023-12-01 16:25:12', NULL);
INSERT INTO `gen_table` VALUES (10, 'jiayuhua_sales_customer_visit_record', '销售客户拜访记录表', NULL, NULL, 'SalesCustomerVisitRecord', 'crud', 'com.ruoyi.relation', 'relation', 'sales_customer_record', '销售客户拜访记录', 'hongru', '0', '/', '{\"parentMenuId\":\"2001\"}', 'admin', '2023-12-01 12:52:13', '', '2023-12-01 12:57:02', NULL);
INSERT INTO `gen_table` VALUES (11, 'jiayuhua_financing_company', '融资公司表', NULL, NULL, 'FinancingCompany', 'crud', 'com.ruoyi.relation', 'relation', 'financing_company', '融资公司', 'hongru', '0', '/', '{\"parentMenuId\":2001}', 'admin', '2023-12-01 15:15:19', '', '2023-12-01 15:17:10', NULL);
INSERT INTO `gen_table` VALUES (12, 'jiayuhua_storage_unit', '仓储单位表', NULL, NULL, 'StorageUnit', 'crud', 'com.ruoyi.relation', 'relation', 'storage_unit', '仓储单位', 'hongru', '0', '/', '{\"parentMenuId\":\"2001\"}', 'admin', '2023-12-01 15:30:11', '', '2023-12-01 16:26:21', NULL);
INSERT INTO `gen_table` VALUES (13, 'jiayuhua_port_related_unit', '港口相关单位表', NULL, NULL, 'PortRelatedUnit', 'crud', 'com.ruoyi.relation', 'relation', 'port_related_unit', '港口相关单位', 'hongru', '0', '/', '{\"parentMenuId\":\"2001\"}', 'admin', '2023-12-01 15:47:48', '', '2023-12-01 16:26:37', NULL);
INSERT INTO `gen_table` VALUES (14, 'jiayuhua_purchase_financing_agreement', '采购融资协议表', NULL, NULL, 'PurchaseFinancingAgreement', 'crud', 'com.ruoyi.purchase', 'purchase', 'purchase_financing_agreement', '采购融资协议', 'hongru', '0', '/', '{\"parentMenuId\":2002}', 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05', NULL);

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
) ENGINE = InnoDB AUTO_INCREMENT = 284 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表字段' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------
INSERT INTO `gen_table_column` VALUES (1, 1, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', NULL, '0', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2023-11-30 16:13:35', '', '2023-11-30 16:14:18');
INSERT INTO `gen_table_column` VALUES (2, 1, 'name', '名称', 'varchar(128)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2023-11-30 16:13:36', '', '2023-11-30 16:14:18');
INSERT INTO `gen_table_column` VALUES (3, 1, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '1', '0', NULL, '1', NULL, 'EQ', 'input', '', 3, 'admin', '2023-11-30 16:13:36', '', '2023-11-30 16:14:18');
INSERT INTO `gen_table_column` VALUES (4, 1, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '1', '0', NULL, '1', NULL, 'EQ', 'datetime', '', 4, 'admin', '2023-11-30 16:13:36', '', '2023-11-30 16:14:18');
INSERT INTO `gen_table_column` VALUES (5, 1, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '1', '0', '0', '1', NULL, 'EQ', 'input', '', 5, 'admin', '2023-11-30 16:13:36', '', '2023-11-30 16:14:18');
INSERT INTO `gen_table_column` VALUES (6, 1, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '1', '0', '0', '1', NULL, 'EQ', 'datetime', '', 6, 'admin', '2023-11-30 16:13:36', '', '2023-11-30 16:14:18');
INSERT INTO `gen_table_column` VALUES (7, 2, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', NULL, '0', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2023-11-30 16:52:30', '', '2023-11-30 16:53:26');
INSERT INTO `gen_table_column` VALUES (8, 2, 'name', '品名', 'varchar(128)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2023-11-30 16:52:30', '', '2023-11-30 16:53:26');
INSERT INTO `gen_table_column` VALUES (9, 2, 'unit', '单位', 'varchar(128)', 'String', 'unit', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2023-11-30 16:52:30', '', '2023-11-30 16:53:26');
INSERT INTO `gen_table_column` VALUES (10, 2, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '1', '0', NULL, NULL, NULL, 'EQ', 'input', '', 4, 'admin', '2023-11-30 16:52:30', '', '2023-11-30 16:53:26');
INSERT INTO `gen_table_column` VALUES (11, 2, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '1', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 5, 'admin', '2023-11-30 16:52:30', '', '2023-11-30 16:53:26');
INSERT INTO `gen_table_column` VALUES (12, 2, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '1', '0', '0', NULL, NULL, 'EQ', 'input', '', 6, 'admin', '2023-11-30 16:52:30', '', '2023-11-30 16:53:26');
INSERT INTO `gen_table_column` VALUES (13, 2, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '1', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 7, 'admin', '2023-11-30 16:52:30', '', '2023-11-30 16:53:27');
INSERT INTO `gen_table_column` VALUES (14, 3, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', NULL, '0', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2023-11-30 17:38:21', '', '2023-11-30 17:47:22');
INSERT INTO `gen_table_column` VALUES (15, 3, 'port_name', '港口名称', 'varchar(128)', 'String', 'portName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2023-11-30 17:38:21', '', '2023-11-30 17:47:22');
INSERT INTO `gen_table_column` VALUES (16, 3, 'address', '地址', 'varchar(255)', 'String', 'address', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2023-11-30 17:38:21', '', '2023-11-30 17:47:22');
INSERT INTO `gen_table_column` VALUES (17, 3, 'principal', '负责人ID', 'bigint(20)', 'Long', 'principal', '0', '0', '1', '0', '0', '0', '0', 'EQ', 'input', '', 4, 'admin', '2023-11-30 17:38:21', '', '2023-11-30 17:47:22');
INSERT INTO `gen_table_column` VALUES (18, 3, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '1', '0', NULL, NULL, NULL, 'EQ', 'input', '', 6, 'admin', '2023-11-30 17:38:21', '', '2023-11-30 17:47:22');
INSERT INTO `gen_table_column` VALUES (19, 3, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '1', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 7, 'admin', '2023-11-30 17:38:21', '', '2023-11-30 17:47:22');
INSERT INTO `gen_table_column` VALUES (20, 3, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '1', '0', '0', NULL, NULL, 'EQ', 'input', '', 8, 'admin', '2023-11-30 17:38:21', '', '2023-11-30 17:47:22');
INSERT INTO `gen_table_column` VALUES (21, 3, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '1', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 9, 'admin', '2023-11-30 17:38:21', '', '2023-11-30 17:47:22');
INSERT INTO `gen_table_column` VALUES (22, 3, 'principal_name', '负责人名称', 'varchar(255)', 'String', 'principalName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 5, '', '2023-11-30 17:40:40', '', '2023-11-30 17:47:22');
INSERT INTO `gen_table_column` VALUES (23, 4, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', NULL, '0', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2023-11-30 19:32:51', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (24, 4, 'unit_name', '单位名称', 'varchar(255)', 'String', 'unitName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2023-11-30 19:32:51', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (25, 4, 'tax_id', '税号', 'varchar(128)', 'String', 'taxId', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2023-11-30 19:32:51', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (26, 4, 'unified_social_credit_code', '统一社会信用代码', 'varchar(128)', 'String', 'unifiedSocialCreditCode', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2023-11-30 19:32:51', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (27, 4, 'registered_address', '注册地址', 'varchar(255)', 'String', 'registeredAddress', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2023-11-30 19:32:51', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (28, 4, 'registered_capital', '注册资金', 'varchar(32)', 'String', 'registeredCapital', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2023-11-30 19:32:51', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (29, 4, 'payee_name', '收款人', 'varchar(64)', 'String', 'payeeName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2023-11-30 19:32:51', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (30, 4, 'payment_account', '收款账号', 'varchar(128)', 'String', 'paymentAccount', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 8, 'admin', '2023-11-30 19:32:51', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (31, 4, 'bank_name', '开户行', 'varchar(255)', 'String', 'bankName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2023-11-30 19:32:52', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (32, 4, 'contact_person', '联系人', 'varchar(64)', 'String', 'contactPerson', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 10, 'admin', '2023-11-30 19:32:52', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (33, 4, 'contact_number', '联电话', 'varchar(32)', 'String', 'contactNumber', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 11, 'admin', '2023-11-30 19:32:52', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (34, 4, 'responsible', '责任人ID', 'bigint(20)', 'Long', 'responsible', '0', '0', '0', '0', '0', '0', '0', 'EQ', 'input', '', 12, 'admin', '2023-11-30 19:32:52', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (35, 4, 'responsible_name', '责任人', 'varchar(255)', 'String', 'responsibleName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 13, 'admin', '2023-11-30 19:32:52', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (36, 4, 'reconciliation_contact', '对账联系人', 'varchar(64)', 'String', 'reconciliationContact', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 14, 'admin', '2023-11-30 19:32:52', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (37, 4, 'reconciliation_contact_number', '对账联系电话', 'varchar(32)', 'String', 'reconciliationContactNumber', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 15, 'admin', '2023-11-30 19:32:52', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (38, 4, 'receiving_email', '收件邮箱', 'varchar(128)', 'String', 'receivingEmail', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 16, 'admin', '2023-11-30 19:32:52', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (39, 4, 'billing_address', '开票地址', 'varchar(255)', 'String', 'billingAddress', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 20, 'admin', '2023-11-30 19:32:52', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (40, 4, 'billing_phone', '开票电话', 'varchar(32)', 'String', 'billingPhone', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 21, 'admin', '2023-11-30 19:32:52', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (41, 4, 'fax', '传真', 'varchar(64)', 'String', 'fax', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 22, 'admin', '2023-11-30 19:32:52', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (42, 4, 'area', '区域', 'varchar(8)', 'String', 'area', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', 'jiayuhua_area', 23, 'admin', '2023-11-30 19:32:52', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (43, 4, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, '0', NULL, 'EQ', 'input', '', 24, 'admin', '2023-11-30 19:32:52', '', '2023-12-01 16:23:49');
INSERT INTO `gen_table_column` VALUES (44, 4, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, '0', NULL, 'EQ', 'datetime', '', 25, 'admin', '2023-11-30 19:32:52', '', '2023-12-01 16:23:49');
INSERT INTO `gen_table_column` VALUES (45, 4, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', '0', NULL, 'EQ', 'input', '', 26, 'admin', '2023-11-30 19:32:52', '', '2023-12-01 16:23:49');
INSERT INTO `gen_table_column` VALUES (46, 4, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', '0', NULL, 'EQ', 'datetime', '', 27, 'admin', '2023-11-30 19:32:52', '', '2023-12-01 16:23:49');
INSERT INTO `gen_table_column` VALUES (47, 4, 'appendix_1', '附件1', 'varchar(255)', 'String', 'appendix1', '0', '0', NULL, '1', '1', '1', '0', 'EQ', 'fileUpload', '', 17, '', '2023-11-30 19:43:41', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (48, 4, 'appendix_2', '附件2', 'varchar(255)', 'String', 'appendix2', '0', '0', NULL, '1', '1', '1', '0', 'EQ', 'fileUpload', '', 18, '', '2023-11-30 19:43:41', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (49, 4, 'appendix_3', '附件3', 'varchar(255)', 'String', 'appendix3', '0', '0', NULL, '1', '1', '1', '0', 'EQ', 'fileUpload', '', 19, '', '2023-11-30 19:43:41', '', '2023-12-01 16:23:48');
INSERT INTO `gen_table_column` VALUES (50, 5, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', NULL, '0', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2023-12-01 08:02:42', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (51, 5, 'port_name', '港口名称', 'varchar(255)', 'String', 'portName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2023-12-01 08:02:42', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (52, 5, 'tax_id', '税号', 'varchar(128)', 'String', 'taxId', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2023-12-01 08:02:42', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (53, 5, 'unified_social_credit_code', '统一社会信用代码', 'varchar(128)', 'String', 'unifiedSocialCreditCode', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2023-12-01 08:02:42', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (54, 5, 'registered_address', '注册地址', 'varchar(255)', 'String', 'registeredAddress', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2023-12-01 08:02:42', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (55, 5, 'registered_capital', '注册资金', 'varchar(32)', 'String', 'registeredCapital', '0', '0', NULL, '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2023-12-01 08:02:42', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (56, 5, 'payee_name', '收款人', 'varchar(64)', 'String', 'payeeName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2023-12-01 08:02:42', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (57, 5, 'payment_account', '收款账号', 'varchar(128)', 'String', 'paymentAccount', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 8, 'admin', '2023-12-01 08:02:42', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (58, 5, 'bank_name', '开户行', 'varchar(255)', 'String', 'bankName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2023-12-01 08:02:42', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (59, 5, 'contact_person', '联系人', 'varchar(64)', 'String', 'contactPerson', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 10, 'admin', '2023-12-01 08:02:42', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (60, 5, 'contact_number', '联电话', 'varchar(32)', 'String', 'contactNumber', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 11, 'admin', '2023-12-01 08:02:42', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (61, 5, 'responsible', '责任人ID', 'bigint(20)', 'Long', 'responsible', '0', '0', '1', '0', '0', '0', '0', 'EQ', 'input', '', 12, 'admin', '2023-12-01 08:02:43', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (62, 5, 'responsible_name', '责任人', 'varchar(255)', 'String', 'responsibleName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 13, 'admin', '2023-12-01 08:02:43', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (63, 5, 'reconciliation_contact', '对账联系人', 'varchar(64)', 'String', 'reconciliationContact', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 14, 'admin', '2023-12-01 08:02:43', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (64, 5, 'reconciliation_contact_number', '对账联系电话', 'varchar(32)', 'String', 'reconciliationContactNumber', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 15, 'admin', '2023-12-01 08:02:43', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (65, 5, 'receiving_email', '收件邮箱', 'varchar(128)', 'String', 'receivingEmail', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 16, 'admin', '2023-12-01 08:02:43', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (66, 5, 'appendix_1', '附件1', 'varchar(255)', 'String', 'appendix1', '0', '0', NULL, '1', '1', '1', '0', 'EQ', 'fileUpload', '', 17, 'admin', '2023-12-01 08:02:43', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (67, 5, 'appendix_2', '附件2', 'varchar(255)', 'String', 'appendix2', '0', '0', NULL, '1', '1', '1', '0', 'EQ', 'fileUpload', '', 18, 'admin', '2023-12-01 08:02:43', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (68, 5, 'appendix_3', '附件3', 'varchar(255)', 'String', 'appendix3', '0', '0', NULL, '1', '1', '1', '0', 'EQ', 'fileUpload', '', 19, 'admin', '2023-12-01 08:02:43', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (69, 5, 'billing_address', '开票地址', 'varchar(255)', 'String', 'billingAddress', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 20, 'admin', '2023-12-01 08:02:43', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (70, 5, 'billing_phone', '开票电话', 'varchar(32)', 'String', 'billingPhone', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 21, 'admin', '2023-12-01 08:02:43', '', '2023-12-01 16:24:10');
INSERT INTO `gen_table_column` VALUES (71, 5, 'fax', '传真', 'varchar(64)', 'String', 'fax', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 22, 'admin', '2023-12-01 08:02:43', '', '2023-12-01 16:24:11');
INSERT INTO `gen_table_column` VALUES (72, 5, 'port_type', '港口类型', 'varchar(16)', 'String', 'portType', '0', '0', NULL, '1', '1', '1', '1', 'EQ', 'select', 'jiayuhua_port_type', 23, 'admin', '2023-12-01 08:02:43', '', '2023-12-01 16:24:11');
INSERT INTO `gen_table_column` VALUES (73, 5, 'remark', '备注', 'varchar(255)', 'String', 'remark', '0', '0', NULL, '1', '1', '1', NULL, 'EQ', 'textarea', '', 24, 'admin', '2023-12-01 08:02:43', '', '2023-12-01 16:24:11');
INSERT INTO `gen_table_column` VALUES (74, 5, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 25, 'admin', '2023-12-01 08:02:43', '', '2023-12-01 16:24:11');
INSERT INTO `gen_table_column` VALUES (75, 5, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 26, 'admin', '2023-12-01 08:02:43', '', '2023-12-01 16:24:11');
INSERT INTO `gen_table_column` VALUES (76, 5, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 27, 'admin', '2023-12-01 08:02:43', '', '2023-12-01 16:24:11');
INSERT INTO `gen_table_column` VALUES (77, 5, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 28, 'admin', '2023-12-01 08:02:43', '', '2023-12-01 16:24:11');
INSERT INTO `gen_table_column` VALUES (78, 6, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', NULL, '0', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (79, 6, 'unit_name', '公司名称', 'varchar(255)', 'String', 'unitName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (80, 6, 'start_port', '起始港口id', 'bigint(20)', 'Long', 'startPort', '0', '0', '1', '0', '0', '0', '0', 'EQ', 'input', '', 3, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (81, 6, 'start_port_name', '起始港口', 'varchar(255)', 'String', 'startPortName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (82, 6, 'registered_address', '注册地址', 'varchar(255)', 'String', 'registeredAddress', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (83, 6, 'registered_capital', '注册资金', 'varchar(32)', 'String', 'registeredCapital', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (84, 6, 'payee_name', '收款人', 'varchar(64)', 'String', 'payeeName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (85, 6, 'payment_account', '收款账号', 'varchar(128)', 'String', 'paymentAccount', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 8, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (86, 6, 'bank_name', '开户行', 'varchar(255)', 'String', 'bankName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (87, 6, 'contact_person', '联系人', 'varchar(64)', 'String', 'contactPerson', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 10, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (88, 6, 'contact_number', '联电话', 'varchar(32)', 'String', 'contactNumber', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 11, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (89, 6, 'billing_information', '开票信息', 'varchar(32)', 'String', 'billingInformation', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 12, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (90, 6, 'responsible', '责任人ID', 'bigint(20)', 'Long', 'responsible', '0', '0', '1', '0', '0', '0', '0', 'EQ', 'input', '', 13, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (91, 6, 'responsible_name', '责任人', 'varchar(255)', 'String', 'responsibleName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 14, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (92, 6, 'reconciliation_contact', '对账联系人', 'varchar(64)', 'String', 'reconciliationContact', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 15, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (93, 6, 'reconciliation_contact_number', '对账联系电话', 'varchar(32)', 'String', 'reconciliationContactNumber', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 16, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (94, 6, 'receiving_email', '收件邮箱', 'varchar(128)', 'String', 'receivingEmail', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 17, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (95, 6, 'appendix_1', '附件1', 'varchar(255)', 'String', 'appendix1', '0', '0', NULL, '1', '1', '1', '0', 'EQ', 'fileUpload', '', 18, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (96, 6, 'appendix_2', '附件2', 'varchar(255)', 'String', 'appendix2', '0', '0', NULL, '1', '1', '1', '0', 'EQ', 'fileUpload', '', 19, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (97, 6, 'appendix_3', '附件3', 'varchar(255)', 'String', 'appendix3', '0', '0', NULL, '1', '1', '1', '0', 'EQ', 'fileUpload', '', 20, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (98, 6, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 21, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (99, 6, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 22, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (100, 6, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 23, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (101, 6, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 24, 'admin', '2023-12-01 08:30:17', '', '2023-12-01 16:24:28');
INSERT INTO `gen_table_column` VALUES (102, 7, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', NULL, '0', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (103, 7, 'unit_name', '单位名称', 'varchar(255)', 'String', 'unitName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (104, 7, 'tax_id', '税号', 'varchar(128)', 'String', 'taxId', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (105, 7, 'unified_social_credit_code', '统一社会信用代码', 'varchar(128)', 'String', 'unifiedSocialCreditCode', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (106, 7, 'registered_address', '注册地址', 'varchar(255)', 'String', 'registeredAddress', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (107, 7, 'registered_capital', '注册资金', 'varchar(32)', 'String', 'registeredCapital', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (108, 7, 'payee_name', '收款人', 'varchar(64)', 'String', 'payeeName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (109, 7, 'payment_account', '收款账号', 'varchar(128)', 'String', 'paymentAccount', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 8, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (110, 7, 'bank_name', '开户行', 'varchar(255)', 'String', 'bankName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (111, 7, 'contact_person', '业务联系人', 'varchar(64)', 'String', 'contactPerson', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 10, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (112, 7, 'contact_number', '业务联电话', 'varchar(32)', 'String', 'contactNumber', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 11, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (113, 7, 'responsible', '责任人ID', 'bigint(20)', 'Long', 'responsible', '0', '0', '1', '0', '0', '0', '0', 'EQ', 'input', '', 12, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (114, 7, 'responsible_name', '我司责任人', 'varchar(255)', 'String', 'responsibleName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 13, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (115, 7, 'reconciliation_contact', '对账联系人', 'varchar(64)', 'String', 'reconciliationContact', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 14, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (116, 7, 'reconciliation_contact_number', '对账联系电话', 'varchar(32)', 'String', 'reconciliationContactNumber', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 15, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (117, 7, 'receiving_email', '电子邮箱', 'varchar(128)', 'String', 'receivingEmail', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 16, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (118, 7, 'fax', '传真电话', 'varchar(64)', 'String', 'fax', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 17, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (119, 7, 'billing_info', '开票信息', 'varchar(255)', 'String', 'billingInfo', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 18, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (120, 7, 'billing_phone', '开票电话', 'varchar(32)', 'String', 'billingPhone', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 19, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (121, 7, 'business_license_expiration_date', '营业执照到期时间', 'timestamp', 'Date', 'businessLicenseExpirationDate', '0', '0', NULL, '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 20, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (122, 7, 'power_of_attorney_expires', '委托书到期时间', 'timestamp', 'Date', 'powerOfAttorneyExpires', '0', '0', NULL, '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 21, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (123, 7, 'appendix_1', '附件1', 'varchar(255)', 'String', 'appendix1', '0', '0', NULL, '1', '1', '1', '0', 'EQ', 'fileUpload', '', 22, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (124, 7, 'appendix_2', '附件2', 'varchar(255)', 'String', 'appendix2', '0', '0', NULL, '1', '1', '1', '0', 'EQ', 'fileUpload', '', 23, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (125, 7, 'appendix_3', '附件3', 'varchar(255)', 'String', 'appendix3', '0', '0', NULL, '1', '1', '1', '0', 'EQ', 'fileUpload', '', 24, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (126, 7, 'remark', '备注', 'varchar(255)', 'String', 'remark', '0', '0', NULL, '1', '1', '0', NULL, 'EQ', 'input', '', 25, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (127, 7, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 26, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (128, 7, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 27, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (129, 7, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 28, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (130, 7, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 29, 'admin', '2023-12-01 09:36:06', '', '2023-12-01 16:24:46');
INSERT INTO `gen_table_column` VALUES (131, 8, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', NULL, '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2023-12-01 09:51:05', '', '2023-12-01 09:55:20');
INSERT INTO `gen_table_column` VALUES (132, 8, 'supplier_id', '供应商ID', 'bigint(20)', 'Long', 'supplierId', '0', '0', '0', '0', '0', '0', '0', 'EQ', 'input', '', 2, 'admin', '2023-12-01 09:51:05', '', '2023-12-01 09:55:20');
INSERT INTO `gen_table_column` VALUES (133, 8, 'supplier_name', '供应商名称', 'varchar(255)', 'String', 'supplierName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2023-12-01 09:51:05', '', '2023-12-01 09:55:20');
INSERT INTO `gen_table_column` VALUES (134, 8, 'visit_date', '拜访日期', 'timestamp', 'Date', 'visitDate', '0', '0', NULL, '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 4, 'admin', '2023-12-01 09:51:05', '', '2023-12-01 09:55:20');
INSERT INTO `gen_table_column` VALUES (135, 8, 'status', '状态', 'varchar(16)', 'String', 'status', '0', '0', NULL, '1', '1', '1', '1', 'EQ', 'select', 'jiayuhua_visit_status', 5, 'admin', '2023-12-01 09:51:05', '', '2023-12-01 09:55:20');
INSERT INTO `gen_table_column` VALUES (136, 8, 'content', '内容', 'blob', 'String', 'content', '0', '0', NULL, '1', '1', '1', '0', 'EQ', 'editor', '', 6, 'admin', '2023-12-01 09:51:05', '', '2023-12-01 09:55:20');
INSERT INTO `gen_table_column` VALUES (137, 8, 'remark', '备注', 'varchar(255)', 'String', 'remark', '0', '0', NULL, '1', '1', '1', NULL, 'EQ', 'input', '', 7, 'admin', '2023-12-01 09:51:05', '', '2023-12-01 09:55:20');
INSERT INTO `gen_table_column` VALUES (138, 8, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, '1', NULL, 'EQ', 'input', '', 8, 'admin', '2023-12-01 09:51:05', '', '2023-12-01 09:55:21');
INSERT INTO `gen_table_column` VALUES (139, 8, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, '1', NULL, 'EQ', 'datetime', '', 9, 'admin', '2023-12-01 09:51:05', '', '2023-12-01 09:55:21');
INSERT INTO `gen_table_column` VALUES (140, 8, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', '1', NULL, 'EQ', 'input', '', 10, 'admin', '2023-12-01 09:51:05', '', '2023-12-01 09:55:21');
INSERT INTO `gen_table_column` VALUES (141, 8, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', '1', NULL, 'EQ', 'datetime', '', 11, 'admin', '2023-12-01 09:51:05', '', '2023-12-01 09:55:21');
INSERT INTO `gen_table_column` VALUES (142, 9, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', NULL, '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (143, 9, 'unit_name', '单位名称', 'varchar(255)', 'String', 'unitName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (144, 9, 'tax_id', '税号', 'varchar(128)', 'String', 'taxId', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (145, 9, 'unified_social_credit_code', '统一社会信用代码', 'varchar(128)', 'String', 'unifiedSocialCreditCode', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (146, 9, 'registered_address', '注册地址', 'varchar(255)', 'String', 'registeredAddress', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (147, 9, 'registered_capital', '注册资金', 'varchar(32)', 'String', 'registeredCapital', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (148, 9, 'payee_name', '收款人', 'varchar(64)', 'String', 'payeeName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (149, 9, 'payment_account', '收款账号', 'varchar(128)', 'String', 'paymentAccount', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 8, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (150, 9, 'bank_name', '开户行', 'varchar(255)', 'String', 'bankName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (151, 9, 'contact_person', '业务联系人', 'varchar(64)', 'String', 'contactPerson', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 10, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (152, 9, 'contact_number', '业务联电话', 'varchar(32)', 'String', 'contactNumber', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 11, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (153, 9, 'shipping_address', '客户收货地址', 'varchar(255)', 'String', 'shippingAddress', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 12, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (154, 9, 'responsible', '责任人ID', 'bigint(20)', 'Long', 'responsible', '0', '0', '0', '0', '0', '0', '0', 'EQ', 'input', '', 13, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (155, 9, 'responsible_name', '我司责任人', 'varchar(255)', 'String', 'responsibleName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 14, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (156, 9, 'reconciliation_contact', '对账联系人', 'varchar(64)', 'String', 'reconciliationContact', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 15, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (157, 9, 'reconciliation_contact_number', '对账联系电话', 'varchar(32)', 'String', 'reconciliationContactNumber', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 16, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (158, 9, 'receiving_email', '电子邮箱', 'varchar(128)', 'String', 'receivingEmail', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 17, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (159, 9, 'billing_info', '开票信息', 'varchar(255)', 'String', 'billingInfo', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 18, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:12');
INSERT INTO `gen_table_column` VALUES (160, 9, 'fax', '传真电话', 'varchar(64)', 'String', 'fax', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 19, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (161, 9, 'sales_area', '销售区域ID', 'bigint(20)', 'Long', 'salesArea', '0', '0', NULL, '0', '0', '0', '0', 'EQ', 'input', '', 20, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (162, 9, 'sales_area_name', '销售区域', 'varchar(128)', 'String', 'salesAreaName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 21, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (163, 9, 'delivery_area', '送货区域ID', 'bigint(20)', 'Long', 'deliveryArea', '0', '0', NULL, '0', '0', '0', '0', 'EQ', 'input', '', 22, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (164, 9, 'delivery_area_name', '送货区域', 'varchar(128)', 'String', 'deliveryAreaName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 23, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (165, 9, 'port_to_door_freight_rate', '港口到门运价', 'varchar(64)', 'String', 'portToDoorFreightRate', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 24, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (166, 9, 'account_period', '账期', 'varchar(128)', 'String', 'accountPeriod', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 25, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (167, 9, 'business_license_expiration_date', '营业执照到期时间', 'timestamp', 'Date', 'businessLicenseExpirationDate', '0', '0', NULL, '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 26, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (168, 9, 'power_of_attorney_expires', '委托书到期时间', 'timestamp', 'Date', 'powerOfAttorneyExpires', '0', '0', NULL, '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 27, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (169, 9, 'line_of_credit', '授信额度', 'varchar(64)', 'String', 'lineOfCredit', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 28, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (170, 9, 'appendix_1', '附件1', 'varchar(255)', 'String', 'appendix1', '0', '0', NULL, '1', '1', '1', '0', 'EQ', 'fileUpload', '', 29, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (171, 9, 'appendix_2', '附件2', 'varchar(255)', 'String', 'appendix2', '0', '0', NULL, '1', '1', '1', '0', 'EQ', 'fileUpload', '', 30, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (172, 9, 'appendix_3', '附件3', 'varchar(255)', 'String', 'appendix3', '0', '0', NULL, '1', '1', '1', '0', 'EQ', 'fileUpload', '', 31, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (173, 9, 'remark', '备注', 'varchar(255)', 'String', 'remark', '0', '0', NULL, '1', '1', '0', NULL, 'EQ', 'input', '', 32, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (174, 9, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 33, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (175, 9, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 34, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (176, 9, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 35, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (177, 9, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 36, 'admin', '2023-12-01 12:15:14', '', '2023-12-01 16:25:13');
INSERT INTO `gen_table_column` VALUES (178, 10, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', NULL, '0', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2023-12-01 12:52:13', '', '2023-12-01 12:57:02');
INSERT INTO `gen_table_column` VALUES (181, 10, 'visit_date', '拜访日期', 'timestamp', 'Date', 'visitDate', '0', '0', NULL, '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 4, 'admin', '2023-12-01 12:52:13', '', '2023-12-01 12:57:02');
INSERT INTO `gen_table_column` VALUES (182, 10, 'status', '状态', 'varchar(16)', 'String', 'status', '0', '0', NULL, '1', '1', '1', '1', 'EQ', 'radio', 'jiayuhua_visit_status', 5, 'admin', '2023-12-01 12:52:13', '', '2023-12-01 12:57:02');
INSERT INTO `gen_table_column` VALUES (183, 10, 'content', '内容', 'blob', 'String', 'content', '0', '0', NULL, '1', '1', '1', '0', 'EQ', 'editor', '', 6, 'admin', '2023-12-01 12:52:13', '', '2023-12-01 12:57:02');
INSERT INTO `gen_table_column` VALUES (184, 10, 'remark', '备注', 'varchar(255)', 'String', 'remark', '0', '0', NULL, '1', '1', '1', NULL, 'EQ', 'input', '', 7, 'admin', '2023-12-01 12:52:13', '', '2023-12-01 12:57:02');
INSERT INTO `gen_table_column` VALUES (185, 10, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, '1', NULL, 'EQ', 'input', '', 8, 'admin', '2023-12-01 12:52:13', '', '2023-12-01 12:57:02');
INSERT INTO `gen_table_column` VALUES (186, 10, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, '1', NULL, 'EQ', 'datetime', '', 9, 'admin', '2023-12-01 12:52:13', '', '2023-12-01 12:57:02');
INSERT INTO `gen_table_column` VALUES (187, 10, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', '1', NULL, 'EQ', 'input', '', 10, 'admin', '2023-12-01 12:52:13', '', '2023-12-01 12:57:02');
INSERT INTO `gen_table_column` VALUES (188, 10, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', '1', NULL, 'EQ', 'datetime', '', 11, 'admin', '2023-12-01 12:52:13', '', '2023-12-01 12:57:02');
INSERT INTO `gen_table_column` VALUES (189, 10, 'sales_customer_id', '销售客户ID', 'bigint(20)', 'Long', 'salesCustomerId', '0', '0', '0', '0', '0', '0', '0', 'EQ', 'input', '', 2, '', '2023-12-01 12:56:29', '', '2023-12-01 12:57:02');
INSERT INTO `gen_table_column` VALUES (190, 10, 'sales_customer_name', '销售客户名称', 'varchar(255)', 'String', 'salesCustomerName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, '', '2023-12-01 12:56:29', '', '2023-12-01 12:57:02');
INSERT INTO `gen_table_column` VALUES (191, 11, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', NULL, '0', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2023-12-01 15:15:19', '', '2023-12-01 15:17:10');
INSERT INTO `gen_table_column` VALUES (192, 11, 'unit_name', '单位名称', 'varchar(255)', 'String', 'unitName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2023-12-01 15:15:19', '', '2023-12-01 15:17:10');
INSERT INTO `gen_table_column` VALUES (193, 11, 'tax_id', '税号', 'varchar(128)', 'String', 'taxId', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2023-12-01 15:15:19', '', '2023-12-01 15:17:10');
INSERT INTO `gen_table_column` VALUES (194, 11, 'unified_social_credit_code', '统一社会信用代码', 'varchar(128)', 'String', 'unifiedSocialCreditCode', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2023-12-01 15:15:19', '', '2023-12-01 15:17:10');
INSERT INTO `gen_table_column` VALUES (195, 11, 'registered_address', '注册地址', 'varchar(255)', 'String', 'registeredAddress', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2023-12-01 15:15:19', '', '2023-12-01 15:17:10');
INSERT INTO `gen_table_column` VALUES (196, 11, 'registered_capital', '注册资金', 'varchar(32)', 'String', 'registeredCapital', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2023-12-01 15:15:19', '', '2023-12-01 15:17:10');
INSERT INTO `gen_table_column` VALUES (197, 11, 'payee_name', '收款人', 'varchar(64)', 'String', 'payeeName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2023-12-01 15:15:19', '', '2023-12-01 15:17:10');
INSERT INTO `gen_table_column` VALUES (198, 11, 'payment_account', '收款账号', 'varchar(128)', 'String', 'paymentAccount', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 8, 'admin', '2023-12-01 15:15:19', '', '2023-12-01 15:17:10');
INSERT INTO `gen_table_column` VALUES (199, 11, 'bank_name', '开户行', 'varchar(255)', 'String', 'bankName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2023-12-01 15:15:19', '', '2023-12-01 15:17:10');
INSERT INTO `gen_table_column` VALUES (200, 11, 'contact_person', '业务联系人', 'varchar(64)', 'String', 'contactPerson', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 10, 'admin', '2023-12-01 15:15:19', '', '2023-12-01 15:17:10');
INSERT INTO `gen_table_column` VALUES (201, 11, 'contact_number', '业务联系电话', 'varchar(32)', 'String', 'contactNumber', '0', '0', NULL, '1', '1', '1', '1', 'EQ', 'input', '', 11, 'admin', '2023-12-01 15:15:19', '', '2023-12-01 15:17:10');
INSERT INTO `gen_table_column` VALUES (202, 11, 'responsible', '对接负责人ID', 'bigint(20)', 'Long', 'responsible', '0', '0', '0', '0', '0', '0', '0', 'EQ', 'input', '', 12, 'admin', '2023-12-01 15:15:19', '', '2023-12-01 15:17:10');
INSERT INTO `gen_table_column` VALUES (203, 11, 'responsible_name', '对接负责人', 'varchar(255)', 'String', 'responsibleName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 13, 'admin', '2023-12-01 15:15:19', '', '2023-12-01 15:17:10');
INSERT INTO `gen_table_column` VALUES (204, 11, 'reconciliation_contact', '对账联系人', 'varchar(64)', 'String', 'reconciliationContact', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 14, 'admin', '2023-12-01 15:15:19', '', '2023-12-01 15:17:10');
INSERT INTO `gen_table_column` VALUES (205, 11, 'reconciliation_contact_number', '对账联系电话', 'varchar(32)', 'String', 'reconciliationContactNumber', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 15, 'admin', '2023-12-01 15:15:19', '', '2023-12-01 15:17:10');
INSERT INTO `gen_table_column` VALUES (206, 11, 'receiving_email', '邮箱', 'varchar(128)', 'String', 'receivingEmail', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 16, 'admin', '2023-12-01 15:15:19', '', '2023-12-01 15:17:10');
INSERT INTO `gen_table_column` VALUES (207, 11, 'fax', '传真', 'varchar(64)', 'String', 'fax', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 17, 'admin', '2023-12-01 15:15:20', '', '2023-12-01 15:17:11');
INSERT INTO `gen_table_column` VALUES (208, 11, 'billing_info', '开票信息', 'varchar(255)', 'String', 'billingInfo', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 18, 'admin', '2023-12-01 15:15:20', '', '2023-12-01 15:17:11');
INSERT INTO `gen_table_column` VALUES (209, 11, 'business_license_expiration_date', '营业执照到期时间', 'timestamp', 'Date', 'businessLicenseExpirationDate', '0', '0', NULL, '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 19, 'admin', '2023-12-01 15:15:20', '', '2023-12-01 15:17:11');
INSERT INTO `gen_table_column` VALUES (210, 11, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 20, 'admin', '2023-12-01 15:15:20', '', '2023-12-01 15:17:11');
INSERT INTO `gen_table_column` VALUES (211, 11, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 21, 'admin', '2023-12-01 15:15:20', '', '2023-12-01 15:17:11');
INSERT INTO `gen_table_column` VALUES (212, 11, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 22, 'admin', '2023-12-01 15:15:20', '', '2023-12-01 15:17:11');
INSERT INTO `gen_table_column` VALUES (213, 11, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 23, 'admin', '2023-12-01 15:15:20', '', '2023-12-01 15:17:11');
INSERT INTO `gen_table_column` VALUES (214, 12, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', NULL, '0', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (215, 12, 'unit_name', '单位名称', 'varchar(255)', 'String', 'unitName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (216, 12, 'tax_id', '税号', 'varchar(128)', 'String', 'taxId', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (217, 12, 'unified_social_credit_code', '统一社会信用代码', 'varchar(128)', 'String', 'unifiedSocialCreditCode', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (218, 12, 'registered_address', '注册地址', 'varchar(255)', 'String', 'registeredAddress', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (219, 12, 'registered_capital', '注册资金', 'varchar(32)', 'String', 'registeredCapital', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (220, 12, 'payee_name', '收款人', 'varchar(64)', 'String', 'payeeName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (221, 12, 'payment_account', '收款账号', 'varchar(128)', 'String', 'paymentAccount', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 8, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (222, 12, 'bank_name', '开户行', 'varchar(255)', 'String', 'bankName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (223, 12, 'contact_person', '业务联系人', 'varchar(64)', 'String', 'contactPerson', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 10, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (224, 12, 'contact_number', '业务联系电话', 'varchar(32)', 'String', 'contactNumber', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 11, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (225, 12, 'responsible', '对接负责人ID', 'bigint(20)', 'Long', 'responsible', '0', '0', '0', '0', '0', '0', '0', 'EQ', 'input', '', 12, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (226, 12, 'responsible_name', '对接负责人', 'varchar(255)', 'String', 'responsibleName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 13, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (227, 12, 'receiving_email', '邮箱', 'varchar(128)', 'String', 'receivingEmail', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 14, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (228, 12, 'address', '地址', 'varchar(255)', 'String', 'address', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 15, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (229, 12, 'billing_info', '开票信息', 'varchar(255)', 'String', 'billingInfo', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'textarea', '', 16, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (230, 12, 'fax', '传真', 'varchar(64)', 'String', 'fax', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 17, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (231, 12, 'status', '仓储单位状态', 'varchar(32)', 'String', 'status', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'select', 'jiayuhua_storage_status', 21, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (232, 12, 'remark', '备注', 'varchar(255)', 'String', 'remark', '0', '0', NULL, '1', '1', '1', NULL, 'EQ', 'input', '', 22, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (233, 12, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 23, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (234, 12, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 24, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (235, 12, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 25, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:22');
INSERT INTO `gen_table_column` VALUES (236, 12, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 26, 'admin', '2023-12-01 15:30:12', '', '2023-12-01 16:26:22');
INSERT INTO `gen_table_column` VALUES (237, 12, 'appendix_1', '附件1', 'varchar(255)', 'String', 'appendix1', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'fileUpload', '', 18, '', '2023-12-01 15:31:31', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (238, 12, 'appendix_2', '附件2', 'varchar(255)', 'String', 'appendix2', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'fileUpload', '', 19, '', '2023-12-01 15:31:31', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (239, 12, 'appendix_3', '附件3', 'varchar(255)', 'String', 'appendix3', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'fileUpload', '', 20, '', '2023-12-01 15:31:31', '', '2023-12-01 16:26:21');
INSERT INTO `gen_table_column` VALUES (240, 13, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', NULL, '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (241, 13, 'unit_name', '单位名称', 'varchar(255)', 'String', 'unitName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (242, 13, 'tax_id', '税号', 'varchar(128)', 'String', 'taxId', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (243, 13, 'unified_social_credit_code', '统一社会信用代码', 'varchar(128)', 'String', 'unifiedSocialCreditCode', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (244, 13, 'registered_address', '注册地址', 'varchar(255)', 'String', 'registeredAddress', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (245, 13, 'registered_capital', '注册资金', 'varchar(32)', 'String', 'registeredCapital', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (246, 13, 'payee_name', '收款人', 'varchar(64)', 'String', 'payeeName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (247, 13, 'payment_account', '收款账号', 'varchar(128)', 'String', 'paymentAccount', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 8, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (248, 13, 'bank_name', '开户行', 'varchar(255)', 'String', 'bankName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (249, 13, 'contact_person', '业务联系人', 'varchar(64)', 'String', 'contactPerson', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 10, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (250, 13, 'contact_number', '业务联系电话', 'varchar(32)', 'String', 'contactNumber', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 11, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (251, 13, 'responsible', '对接负责人ID', 'bigint(20)', 'Long', 'responsible', '0', '0', '0', '0', '0', '0', '0', 'EQ', 'input', '', 12, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (252, 13, 'responsible_name', '对接负责人', 'varchar(255)', 'String', 'responsibleName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 13, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (253, 13, 'receiving_email', '邮箱', 'varchar(128)', 'String', 'receivingEmail', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 14, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (254, 13, 'address', '地址', 'varchar(255)', 'String', 'address', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 15, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (255, 13, 'billing_address', '开票地址', 'varchar(255)', 'String', 'billingAddress', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 16, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (256, 13, 'billing_phone', '开票电话', 'varchar(255)', 'String', 'billingPhone', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 17, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (257, 13, 'fax', '传真', 'varchar(64)', 'String', 'fax', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 18, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (258, 13, 'appendix_1', '附件1', 'varchar(255)', 'String', 'appendix1', '0', '0', NULL, '1', '1', '1', '1', 'EQ', 'fileUpload', '', 19, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (259, 13, 'appendix_2', '附件2', 'varchar(255)', 'String', 'appendix2', '0', '0', NULL, '1', '1', '1', '1', 'EQ', 'fileUpload', '', 20, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (260, 13, 'appendix_3', '附件3', 'varchar(255)', 'String', 'appendix3', '0', '0', NULL, '1', '1', '1', '1', 'EQ', 'fileUpload', '', 21, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (261, 13, 'charges', '收费标准', 'varchar(255)', 'String', 'charges', '0', '0', NULL, '1', '1', '0', '0', 'EQ', 'textarea', '', 22, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (262, 13, 'remark', '备注', 'varchar(255)', 'String', 'remark', '0', '0', NULL, '1', '1', '1', NULL, 'EQ', 'input', '', 23, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (263, 13, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 24, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (264, 13, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 25, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (265, 13, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 26, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (266, 13, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 27, 'admin', '2023-12-01 15:47:49', '', '2023-12-01 16:26:37');
INSERT INTO `gen_table_column` VALUES (267, 14, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', NULL, '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05');
INSERT INTO `gen_table_column` VALUES (268, 14, 'from_no', '协议号', 'varchar(255)', 'String', 'fromNo', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05');
INSERT INTO `gen_table_column` VALUES (269, 14, 'related_financiers', '关联融资方ID', 'bigint(20)', 'Long', 'relatedFinanciers', '0', '0', '0', '0', '0', '0', '0', 'LIKE', 'input', '', 3, 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05');
INSERT INTO `gen_table_column` VALUES (270, 14, 'related_financiers_name', '关联融资方', 'varchar(128)', 'String', 'relatedFinanciersName', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05');
INSERT INTO `gen_table_column` VALUES (271, 14, 'order_expiration_time', '融资方付款委托书到期时间', 'timestamp', 'Date', 'orderExpirationTime', '0', '0', NULL, '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 5, 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05');
INSERT INTO `gen_table_column` VALUES (272, 14, 'agreement_start_date', '协议开始日期', 'timestamp', 'Date', 'agreementStartDate', '0', '0', NULL, '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 6, 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05');
INSERT INTO `gen_table_column` VALUES (273, 14, 'agreement_end_date', '协议截止日期', 'timestamp', 'Date', 'agreementEndDate', '0', '0', NULL, '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 7, 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05');
INSERT INTO `gen_table_column` VALUES (274, 14, 'interest', '利息', 'varchar(16)', 'String', 'interest', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 8, 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05');
INSERT INTO `gen_table_column` VALUES (275, 14, 'profit', '利润', 'varchar(32)', 'String', 'profit', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05');
INSERT INTO `gen_table_column` VALUES (276, 14, 'rent', '租金', 'varchar(32)', 'String', 'rent', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 10, 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05');
INSERT INTO `gen_table_column` VALUES (277, 14, 'storage_fee', '仓储费', 'varchar(32)', 'String', 'storageFee', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 11, 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05');
INSERT INTO `gen_table_column` VALUES (278, 14, 'fee_1', '费用1', 'varchar(32)', 'String', 'fee1', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 12, 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05');
INSERT INTO `gen_table_column` VALUES (279, 14, 'fee_2', '费用2', 'varchar(32)', 'String', 'fee2', '0', '0', NULL, '1', '1', '1', '1', 'LIKE', 'input', '', 13, 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05');
INSERT INTO `gen_table_column` VALUES (280, 14, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 14, 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05');
INSERT INTO `gen_table_column` VALUES (281, 14, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 15, 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05');
INSERT INTO `gen_table_column` VALUES (282, 14, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 16, 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05');
INSERT INTO `gen_table_column` VALUES (283, 14, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 17, 'admin', '2023-12-01 16:08:36', '', '2023-12-01 16:11:05');

-- ----------------------------
-- Table structure for jiayuhua_delivery_area
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_delivery_area`;
CREATE TABLE `jiayuhua_delivery_area`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '名称',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000001 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '送货区域表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_delivery_area
-- ----------------------------
INSERT INTO `jiayuhua_delivery_area` VALUES (1000000, '广东东莞', 'admin', '2023-11-30 19:43:31', 'admin', '2023-11-30 19:43:31');

-- ----------------------------
-- Table structure for jiayuhua_financing_company
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_financing_company`;
CREATE TABLE `jiayuhua_financing_company`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `unit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '单位名称',
  `tax_id` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '税号',
  `unified_social_credit_code` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '统一社会信用代码',
  `registered_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册地址',
  `registered_capital` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册资金',
  `payee_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款人',
  `payment_account` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款账号',
  `bank_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开户行',
  `contact_person` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '业务联系人',
  `contact_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '业务联系电话',
  `responsible` bigint(20) NOT NULL COMMENT '对接负责人ID',
  `responsible_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '对接负责人',
  `reconciliation_contact` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对账联系人',
  `reconciliation_contact_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对账联系电话',
  `receiving_email` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `fax` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '传真',
  `billing_info` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开票信息',
  `business_license_expiration_date` timestamp NULL DEFAULT NULL COMMENT '营业执照到期时间',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000001 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '融资公司表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_financing_company
-- ----------------------------
INSERT INTO `jiayuhua_financing_company` VALUES (1000000, '融资公司-测试', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, '管理员', NULL, NULL, NULL, NULL, NULL, NULL, 'admin', '2023-12-01 15:43:00', 'admin', '2023-12-01 15:43:00');

-- ----------------------------
-- Table structure for jiayuhua_port
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_port`;
CREATE TABLE `jiayuhua_port`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `port_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '港口名称',
  `tax_id` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '税号',
  `unified_social_credit_code` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '统一社会信用代码',
  `registered_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册地址',
  `registered_capital` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册资金',
  `payee_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款人',
  `payment_account` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款账号',
  `bank_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开户行',
  `contact_person` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系人',
  `contact_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联电话',
  `responsible` bigint(20) NOT NULL COMMENT '责任人ID',
  `responsible_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '责任人',
  `reconciliation_contact` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对账联系人',
  `reconciliation_contact_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对账联系电话',
  `receiving_email` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收件邮箱',
  `appendix_1` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件1',
  `appendix_2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件2',
  `appendix_3` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件3',
  `billing_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开票地址',
  `billing_phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开票电话',
  `fax` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '传真',
  `port_type` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '港口类型',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000002 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '港口表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_port
-- ----------------------------
INSERT INTO `jiayuhua_port` VALUES (1000000, '锦州港', '', '', '', '', '', '', '', '', '', 1, '管理员', '', '', '', '/profile/upload/2023/12/01/工作日志_20231201171111A002.txt', NULL, NULL, '', '', '', '启运港', NULL, '管理员', '2023-12-01 08:28:52', 'admin', '2023-12-01 17:11:15');
INSERT INTO `jiayuhua_port` VALUES (1000001, '花都巴江', '', '', '', '', '', '', '', '', '', 1, '管理员', '', '', '', NULL, NULL, NULL, '', '', '', '目的港', NULL, '管理员', '2023-12-01 08:28:52', '管理员', '2023-12-01 08:28:52');

-- ----------------------------
-- Table structure for jiayuhua_port_related_unit
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_port_related_unit`;
CREATE TABLE `jiayuhua_port_related_unit`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `unit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '单位名称',
  `tax_id` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '税号',
  `unified_social_credit_code` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '统一社会信用代码',
  `registered_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册地址',
  `registered_capital` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册资金',
  `payee_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款人',
  `payment_account` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款账号',
  `bank_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开户行',
  `contact_person` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '业务联系人',
  `contact_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '业务联系电话',
  `responsible` bigint(20) NOT NULL COMMENT '对接负责人ID',
  `responsible_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '对接负责人',
  `receiving_email` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '地址',
  `billing_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开票地址',
  `billing_phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开票电话',
  `fax` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '传真',
  `appendix_1` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件1',
  `appendix_2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件2',
  `appendix_3` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件3',
  `charges` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收费标准',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000001 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '港口相关单位表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_port_related_unit
-- ----------------------------
INSERT INTO `jiayuhua_port_related_unit` VALUES (1000000, '港口相关单位-测试', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, '管理员', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'admin', '2023-12-01 15:54:17', 'admin', '2023-12-01 15:54:17');

-- ----------------------------
-- Table structure for jiayuhua_product_name
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_product_name`;
CREATE TABLE `jiayuhua_product_name`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '品名',
  `unit` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '单位',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000003 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '品名表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_product_name
-- ----------------------------
INSERT INTO `jiayuhua_product_name` VALUES (1000000, '花生', '斤', 'admin', '2023-11-30 19:43:31', 'admin', '2023-11-30 19:43:31');
INSERT INTO `jiayuhua_product_name` VALUES (1000001, '玉米', '个', 'admin', '2023-11-30 19:43:31', 'admin', '2023-11-30 19:43:31');
INSERT INTO `jiayuhua_product_name` VALUES (1000002, '葵花籽', '吨', 'admin', '2023-11-30 19:43:31', 'admin', '2023-11-30 19:43:31');

-- ----------------------------
-- Table structure for jiayuhua_purchase_financing_agreement
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_purchase_financing_agreement`;
CREATE TABLE `jiayuhua_purchase_financing_agreement`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `from_no` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '协议号',
  `related_financiers` bigint(20) NOT NULL COMMENT '关联融资方ID',
  `related_financiers_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '关联融资方',
  `order_expiration_time` timestamp NULL DEFAULT NULL COMMENT '融资方付款委托书到期时间',
  `agreement_start_date` timestamp NULL DEFAULT NULL COMMENT '协议开始日期',
  `agreement_end_date` timestamp NULL DEFAULT NULL COMMENT '协议截止日期',
  `interest` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '利息',
  `profit` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '利润',
  `rent` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租金',
  `storage_fee` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '仓储费',
  `fee_1` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '费用1',
  `fee_2` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '费用2',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000001 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '采购融资协议表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_purchase_financing_agreement
-- ----------------------------
INSERT INTO `jiayuhua_purchase_financing_agreement` VALUES (1000000, '456715657646546', 1000000, '融资公司-测试', '2024-01-04 00:00:00', '2023-12-06 00:00:00', '2023-12-22 00:00:00', '3%', '30%', '6000', '30000', '2000', '4000', 'admin', '2023-12-01 17:12:54', 'admin', '2023-12-01 17:12:54');

-- ----------------------------
-- Table structure for jiayuhua_sales_area
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_sales_area`;
CREATE TABLE `jiayuhua_sales_area`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `port_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '港口名称',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '地址',
  `principal` bigint(20) NOT NULL COMMENT '负责人ID',
  `principal_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '负责人名称',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000003 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '销售区域表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_sales_area
-- ----------------------------
INSERT INTO `jiayuhua_sales_area` VALUES (1000000, '天津港', '天津市北辰区', 1, 'admin', 'admin', '2023-11-30 19:43:31', 'admin', '2023-11-30 19:43:31');
INSERT INTO `jiayuhua_sales_area` VALUES (1000001, '惠州港', '惠州市大亚湾', 1, 'admin', 'admin', '2023-11-30 19:43:31', 'admin', '2023-11-30 19:43:31');
INSERT INTO `jiayuhua_sales_area` VALUES (1000002, '上海港', '上海市普陀区', 1, 'admin', 'admin', '2023-11-30 19:43:31', 'admin', '2023-11-30 19:43:31');

-- ----------------------------
-- Table structure for jiayuhua_sales_customer
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_sales_customer`;
CREATE TABLE `jiayuhua_sales_customer`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `unit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '单位名称',
  `tax_id` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '税号',
  `unified_social_credit_code` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '统一社会信用代码',
  `registered_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册地址',
  `registered_capital` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册资金',
  `payee_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款人',
  `payment_account` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款账号',
  `bank_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开户行',
  `contact_person` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '业务联系人',
  `contact_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '业务联电话',
  `shipping_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户收货地址',
  `responsible` bigint(20) NOT NULL COMMENT '责任人ID',
  `responsible_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '我司责任人',
  `reconciliation_contact` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对账联系人',
  `reconciliation_contact_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对账联系电话',
  `receiving_email` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '电子邮箱',
  `billing_info` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开票信息',
  `fax` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '传真电话',
  `sales_area` bigint(20) NULL DEFAULT NULL COMMENT '销售区域ID',
  `sales_area_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '销售区域',
  `delivery_area` bigint(20) NULL DEFAULT NULL COMMENT '送货区域ID',
  `delivery_area_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '送货区域',
  `port_to_door_freight_rate` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '港口到门运价',
  `account_period` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账期',
  `business_license_expiration_date` timestamp NULL DEFAULT NULL COMMENT '营业执照到期时间',
  `power_of_attorney_expires` timestamp NULL DEFAULT NULL COMMENT '委托书到期时间',
  `line_of_credit` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '授信额度',
  `appendix_1` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件1',
  `appendix_2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件2',
  `appendix_3` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件3',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000001 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '销售客户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_sales_customer
-- ----------------------------
INSERT INTO `jiayuhua_sales_customer` VALUES (1000000, '销售客户-测试', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, '管理员', NULL, NULL, NULL, NULL, NULL, 1000000, '天津港', 1000000, '广东东莞', NULL, NULL, '2023-12-28 00:00:00', '2024-02-21 00:00:00', '100万', '/profile/upload/2023/12/01/护国神蛙_20231201124518A003.png', NULL, NULL, NULL, 'admin', '2023-12-01 12:45:29', 'admin', '2023-12-01 12:45:29');

-- ----------------------------
-- Table structure for jiayuhua_sales_customer_visit_record
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_sales_customer_visit_record`;
CREATE TABLE `jiayuhua_sales_customer_visit_record`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `sales_customer_id` bigint(20) NOT NULL COMMENT '销售客户ID',
  `sales_customer_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '销售客户名称',
  `visit_date` timestamp NULL DEFAULT NULL COMMENT '拜访日期',
  `status` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '状态',
  `content` blob NULL COMMENT '内容',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000001 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '销售客户拜访记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_sales_customer_visit_record
-- ----------------------------
INSERT INTO `jiayuhua_sales_customer_visit_record` VALUES (1000000, 1000000, '销售客户-测试', '2023-12-20 00:00:00', '未拜访', NULL, NULL, 'admin', '2023-12-01 13:10:41', 'admin', '2023-12-01 13:10:41');

-- ----------------------------
-- Table structure for jiayuhua_shipping_company
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_shipping_company`;
CREATE TABLE `jiayuhua_shipping_company`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `unit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '公司名称',
  `start_port` bigint(20) NOT NULL COMMENT '起始港口id',
  `start_port_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '起始港口',
  `registered_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册地址',
  `registered_capital` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册资金',
  `payee_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款人',
  `payment_account` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款账号',
  `bank_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开户行',
  `contact_person` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系人',
  `contact_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联电话',
  `billing_information` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开票信息',
  `responsible` bigint(20) NOT NULL COMMENT '责任人ID',
  `responsible_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '责任人',
  `reconciliation_contact` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对账联系人',
  `reconciliation_contact_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对账联系电话',
  `receiving_email` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收件邮箱',
  `appendix_1` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件1',
  `appendix_2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件2',
  `appendix_3` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件3',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000002 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '船务公司表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_shipping_company
-- ----------------------------
INSERT INTO `jiayuhua_shipping_company` VALUES (1000000, '广州侨益嘉华供应链服务有限公司', 1000000, '锦州港', '', '', '', '', '', 'aa', '13060695000', '', 1, '管理员', '', '', '', NULL, NULL, NULL, '管理员', '2023-12-01 08:28:52', '管理员', '2023-12-01 08:28:52');
INSERT INTO `jiayuhua_shipping_company` VALUES (1000001, '锦州安通', 1000000, '锦州港', '', '', '', '', '', 'bb', '13060695000', '', 1, '管理员', '', '', '', NULL, NULL, NULL, '管理员', '2023-12-01 08:28:52', '管理员', '2023-12-01 08:28:52');

-- ----------------------------
-- Table structure for jiayuhua_storage_unit
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_storage_unit`;
CREATE TABLE `jiayuhua_storage_unit`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `unit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '单位名称',
  `tax_id` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '税号',
  `unified_social_credit_code` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '统一社会信用代码',
  `registered_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册地址',
  `registered_capital` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册资金',
  `payee_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款人',
  `payment_account` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款账号',
  `bank_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开户行',
  `contact_person` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '业务联系人',
  `contact_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '业务联系电话',
  `responsible` bigint(20) NOT NULL COMMENT '对接负责人ID',
  `responsible_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '对接负责人',
  `receiving_email` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '地址',
  `billing_info` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开票信息',
  `fax` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '传真',
  `appendix_1` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件1',
  `appendix_2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件2',
  `appendix_3` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件3',
  `status` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '仓储单位状态',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000001 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '仓储单位表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_storage_unit
-- ----------------------------
INSERT INTO `jiayuhua_storage_unit` VALUES (1000000, '仓储单位-测试', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, '管理员', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '租赁', NULL, 'admin', '2023-12-01 15:43:14', 'admin', '2023-12-01 15:43:14');

-- ----------------------------
-- Table structure for jiayuhua_supplier
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_supplier`;
CREATE TABLE `jiayuhua_supplier`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `unit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '单位名称',
  `tax_id` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '税号',
  `unified_social_credit_code` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '统一社会信用代码',
  `registered_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册地址',
  `registered_capital` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册资金',
  `payee_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款人',
  `payment_account` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款账号',
  `bank_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开户行',
  `contact_person` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '业务联系人',
  `contact_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '业务联电话',
  `responsible` bigint(20) NOT NULL COMMENT '责任人ID',
  `responsible_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '我司责任人',
  `reconciliation_contact` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对账联系人',
  `reconciliation_contact_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对账联系电话',
  `receiving_email` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '电子邮箱',
  `fax` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '传真电话',
  `billing_info` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开票信息',
  `billing_phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开票电话',
  `business_license_expiration_date` timestamp NULL DEFAULT NULL COMMENT '营业执照到期时间',
  `power_of_attorney_expires` timestamp NULL DEFAULT NULL COMMENT '委托书到期时间',
  `appendix_1` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件1',
  `appendix_2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件2',
  `appendix_3` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件3',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000002 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '供应商表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_supplier
-- ----------------------------
INSERT INTO `jiayuhua_supplier` VALUES (1000000, '黑山县志楠粮贸商行', '912107260762859704', '912107260762859704', '黑山县新立屯镇二街第0002959号', '50万', '黑山县志楠粮贸商行', '0708009109248056835', '中国工商银行黑山县支行', '黄光明', '13841882073', 1, '管理员', '朱研', '15940652380', '', '', '', '', NULL, NULL, NULL, NULL, NULL, '', '管理员', '2023-12-01 09:35:42', '管理员', '2023-12-01 09:35:42');
INSERT INTO `jiayuhua_supplier` VALUES (1000001, '黑山县汇昌粮食贸易有限公司', '91210726318654944B', '91210726318654944B', '黑山县镇安乡马屯村', '500万', '黑山县汇昌粮食贸易有限公司', '06557901040026052', '中国农业银行股份有限公司黑山县支行', '张洪博', '13941632626', 1, '管理员', '刘娜', '13188117915', '', '', '', '', NULL, NULL, NULL, NULL, NULL, '', '管理员', '2023-12-01 09:35:42', '管理员', '2023-12-01 09:35:42');

-- ----------------------------
-- Table structure for jiayuhua_supplier_visit_record
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_supplier_visit_record`;
CREATE TABLE `jiayuhua_supplier_visit_record`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `supplier_id` bigint(20) NOT NULL COMMENT '供应商ID',
  `supplier_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '供应商名称',
  `visit_date` timestamp NULL DEFAULT NULL COMMENT '拜访日期',
  `status` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '状态',
  `content` blob NULL COMMENT '内容',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000002 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '供应商拜访记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_supplier_visit_record
-- ----------------------------
INSERT INTO `jiayuhua_supplier_visit_record` VALUES (1000000, 1000000, '黑山县志楠粮贸商行', '2023-12-13 00:00:00', '未拜访', NULL, NULL, 'admin', '2023-12-01 10:25:31', 'admin', '2023-12-01 10:25:31');
INSERT INTO `jiayuhua_supplier_visit_record` VALUES (1000001, 1000001, '黑山县汇昌粮食贸易有限公司', '2023-12-18 00:00:00', '未拜访', NULL, NULL, 'admin', '2023-12-01 10:25:39', 'admin', '2023-12-01 10:25:39');

-- ----------------------------
-- Table structure for jiayuhua_transport_fleet
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_transport_fleet`;
CREATE TABLE `jiayuhua_transport_fleet`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `unit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '单位名称',
  `tax_id` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '税号',
  `unified_social_credit_code` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '统一社会信用代码',
  `registered_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册地址',
  `registered_capital` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册资金',
  `payee_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款人',
  `payment_account` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款账号',
  `bank_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开户行',
  `contact_person` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系人',
  `contact_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联电话',
  `responsible` bigint(20) NOT NULL COMMENT '责任人ID',
  `responsible_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '责任人',
  `reconciliation_contact` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对账联系人',
  `reconciliation_contact_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对账联系电话',
  `receiving_email` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收件邮箱',
  `appendix_1` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件1',
  `appendix_2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件2',
  `appendix_3` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '附件3',
  `billing_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开票地址',
  `billing_phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开票电话',
  `fax` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '传真',
  `area` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区域',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000001 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '运输车队表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_transport_fleet
-- ----------------------------
INSERT INTO `jiayuhua_transport_fleet` VALUES (1000000, '锦州嘉鑫华货物代理有限公司', '91210700MA0TTGTXXP', '91210700MA0TTGTXXP', '辽宁省锦州经济技术开发区滨海花园17-31号', '100万', '锦州嘉鑫华货物代理有限公司', '410100645305262', '锦州银行股份有限公司天桥支行', '张文凯', '15204150995', 1, '管理员', '张文凯', '15204150995', '', '/profile/upload/2023/12/01/项目信息_20231201164434A001.txt', NULL, NULL, '', '', '', '北方', '管理员', '2023-12-01 08:28:52', 'admin', '2023-12-01 16:44:37');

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
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '参数配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-blue', 'Y', 'admin', '2023-11-30 15:52:23', '', NULL, '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO `sys_config` VALUES (2, '用户管理-账号初始密码', 'sys.user.initPassword', '123456', 'Y', 'admin', '2023-11-30 15:52:23', '', NULL, '初始化密码 123456');
INSERT INTO `sys_config` VALUES (3, '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-dark', 'Y', 'admin', '2023-11-30 15:52:23', '', NULL, '深色主题theme-dark，浅色主题theme-light');
INSERT INTO `sys_config` VALUES (4, '账号自助-验证码开关', 'sys.account.captchaEnabled', 'false', 'Y', 'admin', '2023-11-30 15:52:23', 'admin', '2023-11-30 15:53:55', '是否开启验证码功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (5, '账号自助-是否开启用户注册功能', 'sys.account.registerUser', 'false', 'Y', 'admin', '2023-11-30 15:52:23', '', NULL, '是否开启注册用户功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (6, '用户登录-黑名单列表', 'sys.login.blackIPList', '', 'Y', 'admin', '2023-11-30 15:52:23', '', NULL, '设置登录IP黑名单限制，多个匹配项以;分隔，支持匹配（*通配、网段）');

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
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '部门表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
INSERT INTO `sys_dept` VALUES (100, 0, '0', '若依科技', 0, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2023-11-30 15:52:19', '', NULL);
INSERT INTO `sys_dept` VALUES (101, 100, '0,100', '深圳总公司', 1, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2023-11-30 15:52:19', '', NULL);
INSERT INTO `sys_dept` VALUES (102, 100, '0,100', '长沙分公司', 2, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2023-11-30 15:52:19', '', NULL);
INSERT INTO `sys_dept` VALUES (103, 101, '0,100,101', '研发部门', 1, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2023-11-30 15:52:19', '', NULL);
INSERT INTO `sys_dept` VALUES (104, 101, '0,100,101', '市场部门', 2, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2023-11-30 15:52:19', '', NULL);
INSERT INTO `sys_dept` VALUES (105, 101, '0,100,101', '测试部门', 3, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2023-11-30 15:52:19', '', NULL);
INSERT INTO `sys_dept` VALUES (106, 101, '0,100,101', '财务部门', 4, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2023-11-30 15:52:19', '', NULL);
INSERT INTO `sys_dept` VALUES (107, 101, '0,100,101', '运维部门', 5, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2023-11-30 15:52:19', '', NULL);
INSERT INTO `sys_dept` VALUES (108, 102, '0,100,102', '市场部门', 1, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2023-11-30 15:52:19', '', NULL);
INSERT INTO `sys_dept` VALUES (109, 102, '0,100,102', '财务部门', 2, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2023-11-30 15:52:19', '', NULL);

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
) ENGINE = InnoDB AUTO_INCREMENT = 108 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '字典数据表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
INSERT INTO `sys_dict_data` VALUES (1, 1, '男', '0', 'sys_user_sex', '', '', 'Y', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '性别男');
INSERT INTO `sys_dict_data` VALUES (2, 2, '女', '1', 'sys_user_sex', '', '', 'N', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '性别女');
INSERT INTO `sys_dict_data` VALUES (3, 3, '未知', '2', 'sys_user_sex', '', '', 'N', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '性别未知');
INSERT INTO `sys_dict_data` VALUES (4, 1, '显示', '0', 'sys_show_hide', '', 'primary', 'Y', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '显示菜单');
INSERT INTO `sys_dict_data` VALUES (5, 2, '隐藏', '1', 'sys_show_hide', '', 'danger', 'N', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '隐藏菜单');
INSERT INTO `sys_dict_data` VALUES (6, 1, '正常', '0', 'sys_normal_disable', '', 'primary', 'Y', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (7, 2, '停用', '1', 'sys_normal_disable', '', 'danger', 'N', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (8, 1, '正常', '0', 'sys_job_status', '', 'primary', 'Y', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (9, 2, '暂停', '1', 'sys_job_status', '', 'danger', 'N', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (10, 1, '默认', 'DEFAULT', 'sys_job_group', '', '', 'Y', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '默认分组');
INSERT INTO `sys_dict_data` VALUES (11, 2, '系统', 'SYSTEM', 'sys_job_group', '', '', 'N', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '系统分组');
INSERT INTO `sys_dict_data` VALUES (12, 1, '是', 'Y', 'sys_yes_no', '', 'primary', 'Y', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '系统默认是');
INSERT INTO `sys_dict_data` VALUES (13, 2, '否', 'N', 'sys_yes_no', '', 'danger', 'N', '0', 'admin', '2023-11-30 15:52:23', '', NULL, '系统默认否');
INSERT INTO `sys_dict_data` VALUES (14, 1, '通知', '1', 'sys_notice_type', '', 'warning', 'Y', '0', 'admin', '2023-11-30 15:52:23', '', NULL, '通知');
INSERT INTO `sys_dict_data` VALUES (15, 2, '公告', '2', 'sys_notice_type', '', 'success', 'N', '0', 'admin', '2023-11-30 15:52:23', '', NULL, '公告');
INSERT INTO `sys_dict_data` VALUES (16, 1, '正常', '0', 'sys_notice_status', '', 'primary', 'Y', '0', 'admin', '2023-11-30 15:52:23', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (17, 2, '关闭', '1', 'sys_notice_status', '', 'danger', 'N', '0', 'admin', '2023-11-30 15:52:23', '', NULL, '关闭状态');
INSERT INTO `sys_dict_data` VALUES (18, 99, '其他', '0', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2023-11-30 15:52:23', '', NULL, '其他操作');
INSERT INTO `sys_dict_data` VALUES (19, 1, '新增', '1', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2023-11-30 15:52:23', '', NULL, '新增操作');
INSERT INTO `sys_dict_data` VALUES (20, 2, '修改', '2', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2023-11-30 15:52:23', '', NULL, '修改操作');
INSERT INTO `sys_dict_data` VALUES (21, 3, '删除', '3', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2023-11-30 15:52:23', '', NULL, '删除操作');
INSERT INTO `sys_dict_data` VALUES (22, 4, '授权', '4', 'sys_oper_type', '', 'primary', 'N', '0', 'admin', '2023-11-30 15:52:23', '', NULL, '授权操作');
INSERT INTO `sys_dict_data` VALUES (23, 5, '导出', '5', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2023-11-30 15:52:23', '', NULL, '导出操作');
INSERT INTO `sys_dict_data` VALUES (24, 6, '导入', '6', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2023-11-30 15:52:23', '', NULL, '导入操作');
INSERT INTO `sys_dict_data` VALUES (25, 7, '强退', '7', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2023-11-30 15:52:23', '', NULL, '强退操作');
INSERT INTO `sys_dict_data` VALUES (26, 8, '生成代码', '8', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2023-11-30 15:52:23', '', NULL, '生成操作');
INSERT INTO `sys_dict_data` VALUES (27, 9, '清空数据', '9', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2023-11-30 15:52:23', '', NULL, '清空操作');
INSERT INTO `sys_dict_data` VALUES (28, 1, '成功', '0', 'sys_common_status', '', 'primary', 'N', '0', 'admin', '2023-11-30 15:52:23', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (29, 2, '失败', '1', 'sys_common_status', '', 'danger', 'N', '0', 'admin', '2023-11-30 15:52:23', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (100, 1, '北方', '北方', 'jiayuhua_area', NULL, 'default', 'N', '0', 'admin', '2023-11-30 19:01:56', 'admin', '2023-11-30 19:39:59', NULL);
INSERT INTO `sys_dict_data` VALUES (101, 2, '南方', '南方', 'jiayuhua_area', NULL, 'default', 'N', '0', 'admin', '2023-11-30 19:02:13', 'admin', '2023-11-30 19:40:08', NULL);
INSERT INTO `sys_dict_data` VALUES (102, 1, '启运港', '启运港', 'jiayuhua_port_type', NULL, 'default', 'N', '0', 'admin', '2023-12-01 08:00:01', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (103, 2, '目的港', '目的港', 'jiayuhua_port_type', NULL, 'default', 'N', '0', 'admin', '2023-12-01 08:00:12', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (104, 1, '未拜访', '未拜访', 'jiayuhua_visit_status', NULL, 'default', 'N', '0', 'admin', '2023-12-01 09:53:06', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (105, 2, '已拜访', '已拜访', 'jiayuhua_visit_status', NULL, 'default', 'N', '0', 'admin', '2023-12-01 09:53:15', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (106, 1, '协议方自有', '协议方自有', 'jiayuhua_storage_status', NULL, 'default', 'N', '0', 'admin', '2023-12-01 15:24:55', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (107, 2, '租赁', '租赁', 'jiayuhua_storage_status', NULL, 'default', 'N', '0', 'admin', '2023-12-01 15:25:03', '', NULL, NULL);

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
) ENGINE = InnoDB AUTO_INCREMENT = 104 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '字典类型表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
INSERT INTO `sys_dict_type` VALUES (1, '用户性别', 'sys_user_sex', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '用户性别列表');
INSERT INTO `sys_dict_type` VALUES (2, '菜单状态', 'sys_show_hide', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '菜单状态列表');
INSERT INTO `sys_dict_type` VALUES (3, '系统开关', 'sys_normal_disable', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '系统开关列表');
INSERT INTO `sys_dict_type` VALUES (4, '任务状态', 'sys_job_status', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '任务状态列表');
INSERT INTO `sys_dict_type` VALUES (5, '任务分组', 'sys_job_group', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '任务分组列表');
INSERT INTO `sys_dict_type` VALUES (6, '系统是否', 'sys_yes_no', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '系统是否列表');
INSERT INTO `sys_dict_type` VALUES (7, '通知类型', 'sys_notice_type', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '通知类型列表');
INSERT INTO `sys_dict_type` VALUES (8, '通知状态', 'sys_notice_status', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '通知状态列表');
INSERT INTO `sys_dict_type` VALUES (9, '操作类型', 'sys_oper_type', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '操作类型列表');
INSERT INTO `sys_dict_type` VALUES (10, '系统状态', 'sys_common_status', '0', 'admin', '2023-11-30 15:52:22', '', NULL, '登录状态列表');
INSERT INTO `sys_dict_type` VALUES (100, '区域', 'jiayuhua_area', '0', 'admin', '2023-11-30 18:43:46', 'admin', '2023-11-30 18:43:50', '区域字典, 只有\'北方\'和\'南方\'');
INSERT INTO `sys_dict_type` VALUES (101, '港口类型', 'jiayuhua_port_type', '0', 'admin', '2023-12-01 07:59:15', '', NULL, '港口类型');
INSERT INTO `sys_dict_type` VALUES (102, '拜访状态', 'jiayuhua_visit_status', '0', 'admin', '2023-12-01 09:52:44', '', NULL, '客户拜访状态');
INSERT INTO `sys_dict_type` VALUES (103, '仓储单位状态', 'jiayuhua_storage_status', '0', 'admin', '2023-12-01 15:24:13', 'admin', '2023-12-01 15:24:24', '仓储单位状态');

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
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '定时任务调度表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_job
-- ----------------------------
INSERT INTO `sys_job` VALUES (1, '系统默认（无参）', 'DEFAULT', 'ryTask.ryNoParams', '0/10 * * * * ?', '3', '1', '1', 'admin', '2023-11-30 15:52:23', '', NULL, '');
INSERT INTO `sys_job` VALUES (2, '系统默认（有参）', 'DEFAULT', 'ryTask.ryParams(\'ry\')', '0/15 * * * * ?', '3', '1', '1', 'admin', '2023-11-30 15:52:23', '', NULL, '');
INSERT INTO `sys_job` VALUES (3, '系统默认（多参）', 'DEFAULT', 'ryTask.ryMultipleParams(\'ry\', true, 2000L, 316.50D, 100)', '0/20 * * * * ?', '3', '1', '1', 'admin', '2023-11-30 15:52:23', '', NULL, '');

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
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '定时任务调度日志表' ROW_FORMAT = Dynamic;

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
) ENGINE = InnoDB AUTO_INCREMENT = 107 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统访问记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------
INSERT INTO `sys_logininfor` VALUES (100, 'admin', '127.0.0.1', '内网IP', 'Chrome 11', 'Windows 10', '0', '登录成功', '2023-11-30 15:53:40');
INSERT INTO `sys_logininfor` VALUES (101, 'admin', '127.0.0.1', '内网IP', 'Chrome 11', 'Windows 10', '0', '登录成功', '2023-11-30 17:30:59');
INSERT INTO `sys_logininfor` VALUES (102, 'admin', '127.0.0.1', '内网IP', 'Chrome 11', 'Windows 10', '0', '登录成功', '2023-11-30 19:32:43');
INSERT INTO `sys_logininfor` VALUES (103, 'admin', '127.0.0.1', '内网IP', 'Chrome 11', 'Windows 10', '0', '登录成功', '2023-12-01 07:48:36');
INSERT INTO `sys_logininfor` VALUES (104, 'admin', '127.0.0.1', '内网IP', 'Chrome 11', 'Windows 10', '0', '登录成功', '2023-12-01 09:35:54');
INSERT INTO `sys_logininfor` VALUES (105, 'admin', '192.168.1.5', '内网IP', 'Chrome 11', 'Windows 10', '0', '登录成功', '2023-12-01 10:59:31');
INSERT INTO `sys_logininfor` VALUES (106, 'admin', '127.0.0.1', '内网IP', 'Chrome 11', 'Windows 10', '0', '登录成功', '2023-12-01 15:15:11');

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
) ENGINE = InnoDB AUTO_INCREMENT = 2097 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '菜单权限表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, '系统管理', 0, 1, 'system', NULL, '', 1, 0, 'M', '0', '0', '', 'system', 'admin', '2023-11-30 15:52:20', '', NULL, '系统管理目录');
INSERT INTO `sys_menu` VALUES (2, '系统监控', 0, 2, 'monitor', NULL, '', 1, 0, 'M', '0', '0', '', 'monitor', 'admin', '2023-11-30 15:52:20', '', NULL, '系统监控目录');
INSERT INTO `sys_menu` VALUES (3, '系统工具', 0, 3, 'tool', NULL, '', 1, 0, 'M', '0', '0', '', 'tool', 'admin', '2023-11-30 15:52:20', '', NULL, '系统工具目录');
INSERT INTO `sys_menu` VALUES (100, '用户管理', 1, 1, 'user', 'system/user/index', '', 1, 0, 'C', '0', '0', 'system:user:list', 'user', 'admin', '2023-11-30 15:52:20', '', NULL, '用户管理菜单');
INSERT INTO `sys_menu` VALUES (101, '角色管理', 1, 2, 'role', 'system/role/index', '', 1, 0, 'C', '0', '0', 'system:role:list', 'peoples', 'admin', '2023-11-30 15:52:20', '', NULL, '角色管理菜单');
INSERT INTO `sys_menu` VALUES (102, '菜单管理', 1, 3, 'menu', 'system/menu/index', '', 1, 0, 'C', '0', '0', 'system:menu:list', 'tree-table', 'admin', '2023-11-30 15:52:20', '', NULL, '菜单管理菜单');
INSERT INTO `sys_menu` VALUES (103, '部门管理', 1, 4, 'dept', 'system/dept/index', '', 1, 0, 'C', '0', '0', 'system:dept:list', 'tree', 'admin', '2023-11-30 15:52:20', '', NULL, '部门管理菜单');
INSERT INTO `sys_menu` VALUES (104, '岗位管理', 1, 5, 'post', 'system/post/index', '', 1, 0, 'C', '0', '0', 'system:post:list', 'post', 'admin', '2023-11-30 15:52:20', '', NULL, '岗位管理菜单');
INSERT INTO `sys_menu` VALUES (105, '字典管理', 1, 6, 'dict', 'system/dict/index', '', 1, 0, 'C', '0', '0', 'system:dict:list', 'dict', 'admin', '2023-11-30 15:52:20', '', NULL, '字典管理菜单');
INSERT INTO `sys_menu` VALUES (106, '参数设置', 1, 7, 'config', 'system/config/index', '', 1, 0, 'C', '0', '0', 'system:config:list', 'edit', 'admin', '2023-11-30 15:52:20', '', NULL, '参数设置菜单');
INSERT INTO `sys_menu` VALUES (107, '通知公告', 1, 8, 'notice', 'system/notice/index', '', 1, 0, 'C', '0', '0', 'system:notice:list', 'message', 'admin', '2023-11-30 15:52:20', '', NULL, '通知公告菜单');
INSERT INTO `sys_menu` VALUES (108, '日志管理', 1, 9, 'log', '', '', 1, 0, 'M', '0', '0', '', 'log', 'admin', '2023-11-30 15:52:20', '', NULL, '日志管理菜单');
INSERT INTO `sys_menu` VALUES (109, '在线用户', 2, 1, 'online', 'monitor/online/index', '', 1, 0, 'C', '0', '0', 'monitor:online:list', 'online', 'admin', '2023-11-30 15:52:20', '', NULL, '在线用户菜单');
INSERT INTO `sys_menu` VALUES (110, '定时任务', 2, 2, 'job', 'monitor/job/index', '', 1, 0, 'C', '0', '0', 'monitor:job:list', 'job', 'admin', '2023-11-30 15:52:20', '', NULL, '定时任务菜单');
INSERT INTO `sys_menu` VALUES (111, '数据监控', 2, 3, 'druid', 'monitor/druid/index', '', 1, 0, 'C', '0', '0', 'monitor:druid:list', 'druid', 'admin', '2023-11-30 15:52:20', '', NULL, '数据监控菜单');
INSERT INTO `sys_menu` VALUES (112, '服务监控', 2, 4, 'server', 'monitor/server/index', '', 1, 0, 'C', '0', '0', 'monitor:server:list', 'server', 'admin', '2023-11-30 15:52:20', '', NULL, '服务监控菜单');
INSERT INTO `sys_menu` VALUES (113, '缓存监控', 2, 5, 'cache', 'monitor/cache/index', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis', 'admin', '2023-11-30 15:52:20', '', NULL, '缓存监控菜单');
INSERT INTO `sys_menu` VALUES (114, '缓存列表', 2, 6, 'cacheList', 'monitor/cache/list', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis-list', 'admin', '2023-11-30 15:52:20', '', NULL, '缓存列表菜单');
INSERT INTO `sys_menu` VALUES (115, '表单构建', 3, 1, 'build', 'tool/build/index', '', 1, 0, 'C', '0', '0', 'tool:build:list', 'build', 'admin', '2023-11-30 15:52:20', '', NULL, '表单构建菜单');
INSERT INTO `sys_menu` VALUES (116, '代码生成', 3, 2, 'gen', 'tool/gen/index', '', 1, 0, 'C', '0', '0', 'tool:gen:list', 'code', 'admin', '2023-11-30 15:52:20', '', NULL, '代码生成菜单');
INSERT INTO `sys_menu` VALUES (117, '系统接口', 3, 3, 'swagger', 'tool/swagger/index', '', 1, 0, 'C', '0', '0', 'tool:swagger:list', 'swagger', 'admin', '2023-11-30 15:52:20', '', NULL, '系统接口菜单');
INSERT INTO `sys_menu` VALUES (500, '操作日志', 108, 1, 'operlog', 'monitor/operlog/index', '', 1, 0, 'C', '0', '0', 'monitor:operlog:list', 'form', 'admin', '2023-11-30 15:52:20', '', NULL, '操作日志菜单');
INSERT INTO `sys_menu` VALUES (501, '登录日志', 108, 2, 'logininfor', 'monitor/logininfor/index', '', 1, 0, 'C', '0', '0', 'monitor:logininfor:list', 'logininfor', 'admin', '2023-11-30 15:52:20', '', NULL, '登录日志菜单');
INSERT INTO `sys_menu` VALUES (1000, '用户查询', 100, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:user:query', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1001, '用户新增', 100, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:user:add', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1002, '用户修改', 100, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:user:edit', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1003, '用户删除', 100, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:user:remove', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1004, '用户导出', 100, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:user:export', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1005, '用户导入', 100, 6, '', '', '', 1, 0, 'F', '0', '0', 'system:user:import', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1006, '重置密码', 100, 7, '', '', '', 1, 0, 'F', '0', '0', 'system:user:resetPwd', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1007, '角色查询', 101, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:role:query', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1008, '角色新增', 101, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:role:add', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1009, '角色修改', 101, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:role:edit', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1010, '角色删除', 101, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:role:remove', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1011, '角色导出', 101, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:role:export', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1012, '菜单查询', 102, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:query', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1013, '菜单新增', 102, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:add', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1014, '菜单修改', 102, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:edit', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1015, '菜单删除', 102, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:remove', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1016, '部门查询', 103, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:query', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1017, '部门新增', 103, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:add', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1018, '部门修改', 103, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:edit', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1019, '部门删除', 103, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:remove', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1020, '岗位查询', 104, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:post:query', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1021, '岗位新增', 104, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:post:add', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1022, '岗位修改', 104, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:post:edit', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1023, '岗位删除', 104, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:post:remove', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1024, '岗位导出', 104, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:post:export', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1025, '字典查询', 105, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:query', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1026, '字典新增', 105, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:add', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1027, '字典修改', 105, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:edit', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1028, '字典删除', 105, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:remove', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1029, '字典导出', 105, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:export', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1030, '参数查询', 106, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:query', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1031, '参数新增', 106, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:add', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1032, '参数修改', 106, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1033, '参数删除', 106, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:remove', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1034, '参数导出', 106, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:export', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1035, '公告查询', 107, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:query', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1036, '公告新增', 107, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:add', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1037, '公告修改', 107, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:edit', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1038, '公告删除', 107, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:remove', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1039, '操作查询', 500, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:query', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1040, '操作删除', 500, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:remove', '#', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1041, '日志导出', 500, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:export', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1042, '登录查询', 501, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:query', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1043, '登录删除', 501, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:remove', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1044, '日志导出', 501, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:export', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1045, '账户解锁', 501, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:unlock', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1046, '在线查询', 109, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:query', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1047, '批量强退', 109, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:batchLogout', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1048, '单条强退', 109, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:forceLogout', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1049, '任务查询', 110, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:query', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1050, '任务新增', 110, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:add', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1051, '任务修改', 110, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:edit', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1052, '任务删除', 110, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:remove', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1053, '状态修改', 110, 5, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:changeStatus', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1054, '任务导出', 110, 6, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:export', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1055, '生成查询', 116, 1, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:query', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1056, '生成修改', 116, 2, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:edit', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1057, '生成删除', 116, 3, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:remove', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1058, '导入代码', 116, 4, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:import', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1059, '预览代码', 116, 5, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:preview', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1060, '生成代码', 116, 6, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:code', '#', 'admin', '2023-11-30 15:52:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2000, '基础信息管理', 0, 4, 'basic', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'build', 'admin', '2023-11-30 16:04:28', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2001, '客户关系管理', 0, 5, 'rel', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'people', 'admin', '2023-11-30 16:05:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2002, '采购管理', 0, 6, 'buy', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'shopping', 'admin', '2023-11-30 16:05:54', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2003, '销售管理', 0, 7, 'sell', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'button', 'admin', '2023-11-30 16:06:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2004, '仓储管理', 0, 8, 'storage', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'nested', 'admin', '2023-11-30 16:07:10', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2005, '财务管理', 0, 9, 'money', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'money', 'admin', '2023-11-30 16:07:40', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2006, '信息统计', 0, 10, 'info', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'druid', 'admin', '2023-11-30 16:08:10', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2007, '送货区域', 2000, 1, 'delivery_area', 'basic/delivery_area/index', NULL, 1, 0, 'C', '0', '0', 'basic:delivery_area:list', '#', 'admin', '2023-11-30 16:42:48', '', NULL, '送货区域菜单');
INSERT INTO `sys_menu` VALUES (2008, '送货区域查询', 2007, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:delivery_area:query', '#', 'admin', '2023-11-30 16:42:48', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2009, '送货区域新增', 2007, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:delivery_area:add', '#', 'admin', '2023-11-30 16:42:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2010, '送货区域修改', 2007, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:delivery_area:edit', '#', 'admin', '2023-11-30 16:42:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2011, '送货区域删除', 2007, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:delivery_area:remove', '#', 'admin', '2023-11-30 16:42:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2012, '送货区域导出', 2007, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:delivery_area:export', '#', 'admin', '2023-11-30 16:42:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2013, '品名', 2000, 2, 'product_name', 'basic/product_name/index', NULL, 1, 0, 'C', '0', '0', 'basic:product_name:list', '#', 'admin', '2023-11-30 16:53:55', 'admin', '2023-12-01 10:03:03', '品名菜单');
INSERT INTO `sys_menu` VALUES (2014, '品名查询', 2013, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:product_name:query', '#', 'admin', '2023-11-30 16:53:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2015, '品名新增', 2013, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:product_name:add', '#', 'admin', '2023-11-30 16:53:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2016, '品名修改', 2013, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:product_name:edit', '#', 'admin', '2023-11-30 16:53:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2017, '品名删除', 2013, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:product_name:remove', '#', 'admin', '2023-11-30 16:53:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2018, '品名导出', 2013, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:product_name:export', '#', 'admin', '2023-11-30 16:53:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2019, '销售区域', 2000, 3, 'sales_area', 'basic/sales_area/index', NULL, 1, 0, 'C', '0', '0', 'basic:sales_area:list', '#', 'admin', '2023-11-30 17:44:14', 'admin', '2023-12-01 10:03:10', '销售区域菜单');
INSERT INTO `sys_menu` VALUES (2020, '销售区域查询', 2019, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:sales_area:query', '#', 'admin', '2023-11-30 17:44:14', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2021, '销售区域新增', 2019, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:sales_area:add', '#', 'admin', '2023-11-30 17:44:14', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2022, '销售区域修改', 2019, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:sales_area:edit', '#', 'admin', '2023-11-30 17:44:14', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2023, '销售区域删除', 2019, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:sales_area:remove', '#', 'admin', '2023-11-30 17:44:14', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2024, '销售区域导出', 2019, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:sales_area:export', '#', 'admin', '2023-11-30 17:44:14', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2025, '运输车队', 2000, 4, 'transport_fleet', 'basic/transport_fleet/index', NULL, 1, 0, 'C', '0', '0', 'basic:transport_fleet:list', '#', 'admin', '2023-11-30 19:36:19', 'admin', '2023-12-01 10:03:17', '运输车队菜单');
INSERT INTO `sys_menu` VALUES (2026, '运输车队查询', 2025, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:transport_fleet:query', '#', 'admin', '2023-11-30 19:36:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2027, '运输车队新增', 2025, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:transport_fleet:add', '#', 'admin', '2023-11-30 19:36:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2028, '运输车队修改', 2025, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:transport_fleet:edit', '#', 'admin', '2023-11-30 19:36:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2029, '运输车队删除', 2025, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:transport_fleet:remove', '#', 'admin', '2023-11-30 19:36:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2030, '运输车队导出', 2025, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:transport_fleet:export', '#', 'admin', '2023-11-30 19:36:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2031, '港口', 2000, 5, 'port', 'basic/port/index', NULL, 1, 0, 'C', '0', '0', 'basic:port:list', '#', 'admin', '2023-12-01 08:07:19', 'admin', '2023-12-01 10:03:23', '港口菜单');
INSERT INTO `sys_menu` VALUES (2032, '港口查询', 2031, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:port:query', '#', 'admin', '2023-12-01 08:07:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2033, '港口新增', 2031, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:port:add', '#', 'admin', '2023-12-01 08:07:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2034, '港口修改', 2031, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:port:edit', '#', 'admin', '2023-12-01 08:07:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2035, '港口删除', 2031, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:port:remove', '#', 'admin', '2023-12-01 08:07:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2036, '港口导出', 2031, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:port:export', '#', 'admin', '2023-12-01 08:07:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2037, '船务公司', 2000, 6, 'shipping_company', 'basic/shipping_company/index', NULL, 1, 0, 'C', '0', '0', 'basic:shipping_company:list', '#', 'admin', '2023-12-01 08:32:37', 'admin', '2023-12-01 10:03:29', '船务公司菜单');
INSERT INTO `sys_menu` VALUES (2038, '船务公司查询', 2037, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:shipping_company:query', '#', 'admin', '2023-12-01 08:32:37', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2039, '船务公司新增', 2037, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:shipping_company:add', '#', 'admin', '2023-12-01 08:32:37', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2040, '船务公司修改', 2037, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:shipping_company:edit', '#', 'admin', '2023-12-01 08:32:37', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2041, '船务公司删除', 2037, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:shipping_company:remove', '#', 'admin', '2023-12-01 08:32:37', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2042, '船务公司导出', 2037, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'basic:shipping_company:export', '#', 'admin', '2023-12-01 08:32:38', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2043, '供应商', 2001, 1, 'supplier', 'relation/supplier/index', NULL, 1, 0, 'C', '0', '0', 'relation:supplier:list', '#', 'admin', '2023-12-01 09:38:59', 'admin', '2023-12-01 15:18:33', '供应商菜单');
INSERT INTO `sys_menu` VALUES (2044, '供应商查询', 2043, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:supplier:query', '#', 'admin', '2023-12-01 09:38:59', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2045, '供应商新增', 2043, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:supplier:add', '#', 'admin', '2023-12-01 09:38:59', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2046, '供应商修改', 2043, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:supplier:edit', '#', 'admin', '2023-12-01 09:38:59', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2047, '供应商删除', 2043, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:supplier:remove', '#', 'admin', '2023-12-01 09:38:59', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2048, '供应商导出', 2043, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:supplier:export', '#', 'admin', '2023-12-01 09:38:59', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2055, '供应商拜访记录', 2001, 2, 'supplier_viist_record', 'relation/supplier_viist_record/index', NULL, 1, 0, 'C', '0', '0', 'relation:supplier_viist_record:list', '#', 'admin', '2023-12-01 09:57:48', 'admin', '2023-12-01 10:02:50', '供应商拜访记录菜单');
INSERT INTO `sys_menu` VALUES (2056, '供应商拜访记录查询', 2055, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:supplier_viist_record:query', '#', 'admin', '2023-12-01 09:57:48', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2057, '供应商拜访记录新增', 2055, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:supplier_viist_record:add', '#', 'admin', '2023-12-01 09:57:48', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2058, '供应商拜访记录修改', 2055, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:supplier_viist_record:edit', '#', 'admin', '2023-12-01 09:57:48', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2059, '供应商拜访记录删除', 2055, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:supplier_viist_record:remove', '#', 'admin', '2023-12-01 09:57:48', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2060, '供应商拜访记录导出', 2055, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:supplier_viist_record:export', '#', 'admin', '2023-12-01 09:57:48', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2061, '销售客户', 2001, 3, 'sales_customer', 'relation/sales_customer/index', NULL, 1, 0, 'C', '0', '0', 'relation:sales_customer:list', '#', 'admin', '2023-12-01 12:19:34', 'admin', '2023-12-01 12:43:46', '销售客户菜单');
INSERT INTO `sys_menu` VALUES (2062, '销售客户查询', 2061, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:sales_customer:query', '#', 'admin', '2023-12-01 12:19:34', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2063, '销售客户新增', 2061, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:sales_customer:add', '#', 'admin', '2023-12-01 12:19:34', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2064, '销售客户修改', 2061, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:sales_customer:edit', '#', 'admin', '2023-12-01 12:19:34', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2065, '销售客户删除', 2061, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:sales_customer:remove', '#', 'admin', '2023-12-01 12:19:34', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2066, '销售客户导出', 2061, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:sales_customer:export', '#', 'admin', '2023-12-01 12:19:34', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2067, '销售客户拜访记录', 2001, 4, 'sales_customer_record', 'relation/sales_customer_record/index', NULL, 1, 0, 'C', '0', '0', 'relation:sales_customer_record:list', '#', 'admin', '2023-12-01 12:54:04', 'admin', '2023-12-01 12:58:41', '销售客户拜访记录菜单');
INSERT INTO `sys_menu` VALUES (2068, '销售客户拜访记录查询', 2067, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:sales_customer_record:query', '#', 'admin', '2023-12-01 12:54:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2069, '销售客户拜访记录新增', 2067, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:sales_customer_record:add', '#', 'admin', '2023-12-01 12:54:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2070, '销售客户拜访记录修改', 2067, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:sales_customer_record:edit', '#', 'admin', '2023-12-01 12:54:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2071, '销售客户拜访记录删除', 2067, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:sales_customer_record:remove', '#', 'admin', '2023-12-01 12:54:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2072, '销售客户拜访记录导出', 2067, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:sales_customer_record:export', '#', 'admin', '2023-12-01 12:54:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2073, '融资公司', 2001, 5, 'financing_company', 'relation/financing_company/index', NULL, 1, 0, 'C', '0', '0', 'relation:financing_company:list', '#', 'admin', '2023-12-01 15:17:42', 'admin', '2023-12-01 15:18:39', '融资公司菜单');
INSERT INTO `sys_menu` VALUES (2074, '融资公司查询', 2073, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:financing_company:query', '#', 'admin', '2023-12-01 15:17:42', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2075, '融资公司新增', 2073, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:financing_company:add', '#', 'admin', '2023-12-01 15:17:42', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2076, '融资公司修改', 2073, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:financing_company:edit', '#', 'admin', '2023-12-01 15:17:42', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2077, '融资公司删除', 2073, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:financing_company:remove', '#', 'admin', '2023-12-01 15:17:42', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2078, '融资公司导出', 2073, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:financing_company:export', '#', 'admin', '2023-12-01 15:17:42', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2079, '仓储单位', 2001, 6, 'storage_unit', 'relation/storage_unit/index', NULL, 1, 0, 'C', '0', '0', 'relation:storage_unit:list', '#', 'admin', '2023-12-01 15:36:39', 'admin', '2023-12-01 15:41:09', '仓储单位菜单');
INSERT INTO `sys_menu` VALUES (2080, '仓储单位查询', 2079, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:storage_unit:query', '#', 'admin', '2023-12-01 15:36:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2081, '仓储单位新增', 2079, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:storage_unit:add', '#', 'admin', '2023-12-01 15:36:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2082, '仓储单位修改', 2079, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:storage_unit:edit', '#', 'admin', '2023-12-01 15:36:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2083, '仓储单位删除', 2079, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:storage_unit:remove', '#', 'admin', '2023-12-01 15:36:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2084, '仓储单位导出', 2079, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:storage_unit:export', '#', 'admin', '2023-12-01 15:36:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2085, '港口相关单位', 2001, 7, 'port_related_unit', 'relation/port_related_unit/index', NULL, 1, 0, 'C', '0', '0', 'relation:port_related_unit:list', '#', 'admin', '2023-12-01 15:49:48', 'admin', '2023-12-01 16:12:01', '港口相关单位菜单');
INSERT INTO `sys_menu` VALUES (2086, '港口相关单位查询', 2085, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:port_related_unit:query', '#', 'admin', '2023-12-01 15:49:48', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2087, '港口相关单位新增', 2085, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:port_related_unit:add', '#', 'admin', '2023-12-01 15:49:48', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2088, '港口相关单位修改', 2085, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:port_related_unit:edit', '#', 'admin', '2023-12-01 15:49:48', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2089, '港口相关单位删除', 2085, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:port_related_unit:remove', '#', 'admin', '2023-12-01 15:49:48', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2090, '港口相关单位导出', 2085, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'relation:port_related_unit:export', '#', 'admin', '2023-12-01 15:49:48', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2091, '采购融资协议', 2002, 1, 'purchase_financing_agreement', 'purchase/purchase_financing_agreement/index', NULL, 1, 0, 'C', '0', '0', 'purchase:purchase_financing_agreement:list', '#', 'admin', '2023-12-01 16:12:01', '', NULL, '采购融资协议菜单');
INSERT INTO `sys_menu` VALUES (2092, '采购融资协议查询', 2091, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'purchase:purchase_financing_agreement:query', '#', 'admin', '2023-12-01 16:12:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2093, '采购融资协议新增', 2091, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'purchase:purchase_financing_agreement:add', '#', 'admin', '2023-12-01 16:12:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2094, '采购融资协议修改', 2091, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'purchase:purchase_financing_agreement:edit', '#', 'admin', '2023-12-01 16:12:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2095, '采购融资协议删除', 2091, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'purchase:purchase_financing_agreement:remove', '#', 'admin', '2023-12-01 16:12:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2096, '采购融资协议导出', 2091, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'purchase:purchase_financing_agreement:export', '#', 'admin', '2023-12-01 16:12:01', '', NULL, '');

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
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '通知公告表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_notice
-- ----------------------------
INSERT INTO `sys_notice` VALUES (1, '温馨提醒：2018-07-01 若依新版本发布啦', '2', 0xE696B0E78988E69CACE58685E5AEB9, '0', 'admin', '2023-11-30 15:52:23', '', NULL, '管理员');
INSERT INTO `sys_notice` VALUES (2, '维护通知：2018-07-01 若依系统凌晨维护', '1', 0xE7BBB4E68AA4E58685E5AEB9, '0', 'admin', '2023-11-30 15:52:23', '', NULL, '管理员');

-- ----------------------------
-- Table structure for sys_oper_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_oper_log`;
CREATE TABLE `sys_oper_log`  (
  `oper_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '日志主键',
  `title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '模块标题',
  `business_type` int(2) NULL DEFAULT 0 COMMENT '业务类型（0其它 1新增 2修改 3删除）',
  `method` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '方法名称',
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
) ENGINE = InnoDB AUTO_INCREMENT = 241 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '操作日志记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------
INSERT INTO `sys_oper_log` VALUES (100, '参数管理', 2, 'com.ruoyi.web.controller.system.SysConfigController.edit()', 'PUT', 1, 'admin', NULL, '/system/config', '127.0.0.1', '内网IP', '{\"configId\":4,\"configKey\":\"sys.account.captchaEnabled\",\"configName\":\"账号自助-验证码开关\",\"configType\":\"Y\",\"configValue\":\"false\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 15:52:23\",\"params\":{},\"remark\":\"是否开启验证码功能（true开启，false关闭）\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 15:53:55', 72);
INSERT INTO `sys_oper_log` VALUES (101, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2023-11-30 15:52:20\",\"icon\":\"guide\",\"isCache\":\"0\",\"isFrame\":\"0\",\"menuId\":4,\"menuName\":\"若依官网\",\"menuType\":\"M\",\"orderNum\":4,\"params\":{},\"parentId\":0,\"path\":\"http://ruoyi.vip\",\"perms\":\"\",\"query\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"1\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 16:03:26', 67);
INSERT INTO `sys_oper_log` VALUES (102, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin', NULL, '/system/menu/4', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"菜单已分配,不允许删除\",\"code\":601}', 0, NULL, '2023-11-30 16:03:35', 37);
INSERT INTO `sys_oper_log` VALUES (103, '角色管理', 2, 'com.ruoyi.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', NULL, '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createTime\":\"2023-11-30 15:52:20\",\"dataScope\":\"2\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[1,100,1000,1001,1002,1003,1004,1005,1006,101,1007,1008,1009,1010,1011,102,1012,1013,1014,1015,103,1016,1017,1018,1019,104,1020,1021,1022,1023,1024,105,1025,1026,1027,1028,1029,106,1030,1031,1032,1033,1034,107,1035,1036,1037,1038,108,500,1039,1040,1041,501,1042,1043,1044,1045,2,109,1046,1047,1048,110,1049,1050,1051,1052,1053,1054,111,112,113,114,3,115,116,1055,1056,1057,1058,1059,1060,117],\"params\":{},\"remark\":\"普通角色\",\"roleId\":2,\"roleKey\":\"common\",\"roleName\":\"普通角色\",\"roleSort\":2,\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 16:03:52', 185);
INSERT INTO `sys_oper_log` VALUES (104, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin', NULL, '/system/menu/4', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 16:03:59', 62);
INSERT INTO `sys_oper_log` VALUES (105, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"build\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"基础信息管理\",\"menuType\":\"M\",\"orderNum\":4,\"params\":{},\"parentId\":0,\"path\":\"basic\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 16:04:28', 50);
INSERT INTO `sys_oper_log` VALUES (106, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"people\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"客户关系管理\",\"menuType\":\"M\",\"orderNum\":5,\"params\":{},\"parentId\":0,\"path\":\"rel\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 16:05:01', 50);
INSERT INTO `sys_oper_log` VALUES (107, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"shopping\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"采购管理\",\"menuType\":\"M\",\"orderNum\":6,\"params\":{},\"parentId\":0,\"path\":\"buy\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 16:05:54', 50);
INSERT INTO `sys_oper_log` VALUES (108, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"button\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"销售管理\",\"menuType\":\"M\",\"orderNum\":7,\"params\":{},\"parentId\":0,\"path\":\"sell\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 16:06:19', 54);
INSERT INTO `sys_oper_log` VALUES (109, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"nested\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"仓储管理\",\"menuType\":\"M\",\"orderNum\":8,\"params\":{},\"parentId\":0,\"path\":\"storage\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 16:07:10', 48);
INSERT INTO `sys_oper_log` VALUES (110, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"money\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"财务管理\",\"menuType\":\"M\",\"orderNum\":9,\"params\":{},\"parentId\":0,\"path\":\"money\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 16:07:40', 50);
INSERT INTO `sys_oper_log` VALUES (111, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"druid\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"信息统计\",\"menuType\":\"M\",\"orderNum\":10,\"params\":{},\"parentId\":0,\"path\":\"info\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 16:08:10', 47);
INSERT INTO `sys_oper_log` VALUES (112, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', NULL, '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_delivery_area\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 16:13:36', 320);
INSERT INTO `sys_oper_log` VALUES (113, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"delivery_area\",\"className\":\"DeliveryArea\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 16:13:35\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":2,\"columnName\":\"name\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 16:13:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CreateBy\",\"columnComment\":\"创建者\",\"columnId\":3,\"columnName\":\"create_by\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 16:13:36\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isIncrement\":\"0\",\"isInsert\":\"0\",\"isList\":\"1\",\"isPk\":\"0\",\"isRequired\":\"1\",\"javaField\":\"createBy\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":true,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CreateTime\",\"columnComment\":\"创建时间\",\"columnId\":4,\"columnName\":\"create_time\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 16:13:36\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":false,\"isIncrement\":\"0\",\"isInsert\":\"0\",\"isList\":\"1\",\"isPk\":\"0\",\"isRequired\":\"1\",\"javaField\":\"createTime\",\"javaType\":\"Date\",\"list\":true,\"params\":{},\"pk\":fa', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 16:14:18', 209);
INSERT INTO `sys_oper_log` VALUES (114, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_delivery_area\"}', NULL, 0, NULL, '2023-11-30 16:41:26', 52);
INSERT INTO `sys_oper_log` VALUES (115, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', NULL, '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_product_name\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 16:52:30', 341);
INSERT INTO `sys_oper_log` VALUES (116, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"product_name\",\"className\":\"ProductName\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":7,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 16:52:30\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"品名\",\"columnId\":8,\"columnName\":\"name\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 16:52:30\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Unit\",\"columnComment\":\"单位\",\"columnId\":9,\"columnName\":\"unit\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 16:52:30\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unit\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CreateBy\",\"columnComment\":\"创建者\",\"columnId\":10,\"columnName\":\"create_by\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 16:52:30\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isIncrement\":\"0\",\"isInsert\":\"0\",\"isPk\":\"0\",\"isRequired\":\"1\",\"javaField\":\"createBy\",\"javaType\":\"String\",\"list\":false,\"params\":{},\"pk\":false,', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 16:53:06', 365);
INSERT INTO `sys_oper_log` VALUES (117, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"product_name\",\"className\":\"ProductName\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":7,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 16:52:30\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 16:53:05\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"品名\",\"columnId\":8,\"columnName\":\"name\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 16:52:30\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 16:53:05\",\"usableColumn\":false},{\"capJavaField\":\"Unit\",\"columnComment\":\"单位\",\"columnId\":9,\"columnName\":\"unit\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 16:52:30\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unit\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 16:53:05\",\"usableColumn\":false},{\"capJavaField\":\"CreateBy\",\"columnComment\":\"创建者\",\"columnId\":10,\"columnName\":\"create_by\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 16:52:30\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isIncrement\":\"0\",\"isInsert\":\"0\",\"i', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 16:53:27', 177);
INSERT INTO `sys_oper_log` VALUES (118, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_product_name\"}', NULL, 0, NULL, '2023-11-30 16:53:28', 128);
INSERT INTO `sys_oper_log` VALUES (119, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', NULL, '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_sales_area\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 17:38:21', 347);
INSERT INTO `sys_oper_log` VALUES (120, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"sales_area\",\"className\":\"SalesArea\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":14,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:38:21\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PortName\",\"columnComment\":\"港口名称\",\"columnId\":15,\"columnName\":\"port_name\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:38:21\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"portName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"地址\",\"columnId\":16,\"columnName\":\"address\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:38:21\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"address\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Principal\",\"columnComment\":\"负责人ID\",\"columnId\":17,\"columnName\":\"principal\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:38:21\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"pri', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 17:39:37', 345);
INSERT INTO `sys_oper_log` VALUES (121, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', NULL, '/tool/gen/synchDb/jiayuhua_sales_area', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 17:40:40', 351);
INSERT INTO `sys_oper_log` VALUES (122, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"sales_area\",\"className\":\"SalesArea\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":14,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:38:21\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 17:40:40\",\"usableColumn\":false},{\"capJavaField\":\"PortName\",\"columnComment\":\"港口名称\",\"columnId\":15,\"columnName\":\"port_name\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:38:21\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"portName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 17:40:40\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"地址\",\"columnId\":16,\"columnName\":\"address\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:38:21\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"address\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 17:40:40\",\"usableColumn\":false},{\"capJavaField\":\"Principal\",\"columnComment\":\"负责人ID\",\"columnId\":17,\"columnName\":\"principal\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:38:21\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isEdit\":\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 17:41:44', 293);
INSERT INTO `sys_oper_log` VALUES (123, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"sales_area\",\"className\":\"SalesArea\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":14,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:38:21\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 17:41:44\",\"usableColumn\":false},{\"capJavaField\":\"PortName\",\"columnComment\":\"港口名称\",\"columnId\":15,\"columnName\":\"port_name\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:38:21\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"portName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 17:41:44\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"地址\",\"columnId\":16,\"columnName\":\"address\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:38:21\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"address\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 17:41:44\",\"usableColumn\":false},{\"capJavaField\":\"Principal\",\"columnComment\":\"负责人ID\",\"columnId\":17,\"columnName\":\"principal\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:38:21\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isEdit\":\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 17:43:40', 252);
INSERT INTO `sys_oper_log` VALUES (124, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_sales_area\"}', NULL, 0, NULL, '2023-11-30 17:43:43', 123);
INSERT INTO `sys_oper_log` VALUES (125, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"sales_area\",\"className\":\"SalesArea\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":14,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:38:21\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 17:43:40\",\"usableColumn\":false},{\"capJavaField\":\"PortName\",\"columnComment\":\"港口名称\",\"columnId\":15,\"columnName\":\"port_name\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:38:21\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"portName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 17:43:40\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"地址\",\"columnId\":16,\"columnName\":\"address\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:38:21\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"address\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 17:43:40\",\"usableColumn\":false},{\"capJavaField\":\"Principal\",\"columnComment\":\"负责人ID\",\"columnId\":17,\"columnName\":\"principal\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:38:21\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isEdit\":\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 17:47:22', 315);
INSERT INTO `sys_oper_log` VALUES (126, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_sales_area\"}', NULL, 0, NULL, '2023-11-30 17:47:28', 128);
INSERT INTO `sys_oper_log` VALUES (127, '销售区域', 2, 'com.ruoyi.basic.controller.SalesAreaController.edit()', 'PUT', 1, 'admin', NULL, '/basic/sales_area', '127.0.0.1', '内网IP', '{\"address\":\"天津市北辰区\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:40:35\",\"id\":1000000,\"params\":{},\"portName\":\"天津港\",\"principal\":2,\"principalName\":\"测试\",\"updateBy\":\"admin\",\"updateTime\":\"2023-11-30 18:40:57\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 18:38:39', 48);
INSERT INTO `sys_oper_log` VALUES (128, '销售区域', 1, 'com.ruoyi.basic.controller.SalesAreaController.add()', 'POST', 1, 'admin', NULL, '/basic/sales_area', '127.0.0.1', '内网IP', '{\"address\":\"广西防城港\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 18:41:25\",\"id\":1000003,\"params\":{},\"portName\":\"防城港\",\"principal\":1,\"principalName\":\"管理员\",\"updateBy\":\"admin\",\"updateTime\":\"2023-11-30 18:41:25\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 18:39:08', 40);
INSERT INTO `sys_oper_log` VALUES (129, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', NULL, '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"区域\",\"dictType\":\"jiayuhua_area\",\"params\":{},\"remark\":\"区域字典, 只有\'北方\'和\'南方\'\",\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 18:43:46', 56);
INSERT INTO `sys_oper_log` VALUES (130, '字典类型', 2, 'com.ruoyi.web.controller.system.SysDictTypeController.edit()', 'PUT', 1, 'admin', NULL, '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2023-11-30 18:43:46\",\"dictId\":100,\"dictName\":\"区域\",\"dictType\":\"jiayuhua_area\",\"params\":{},\"remark\":\"区域字典, 只有\'北方\'和\'南方\'\",\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 18:43:50', 175);
INSERT INTO `sys_oper_log` VALUES (131, '销售区域', 2, 'com.ruoyi.basic.controller.SalesAreaController.edit()', 'PUT', 1, 'admin', NULL, '/basic/sales_area', '127.0.0.1', '内网IP', '{\"address\":\"惠州市大亚湾\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 17:40:35\",\"id\":1000001,\"params\":{},\"portName\":\"惠州港\",\"principal\":1,\"principalName\":\"管理员\",\"updateBy\":\"admin\",\"updateTime\":\"2023-11-30 19:03:33\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 19:01:15', 31);
INSERT INTO `sys_oper_log` VALUES (132, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', NULL, '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"1\",\"dictSort\":1,\"dictType\":\"jiayuhua_area\",\"dictValue\":\"北方\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 19:01:56', 44);
INSERT INTO `sys_oper_log` VALUES (133, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', NULL, '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"2\",\"dictSort\":2,\"dictType\":\"jiayuhua_area\",\"dictValue\":\"南方\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 19:02:13', 44);
INSERT INTO `sys_oper_log` VALUES (134, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', NULL, '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_transport_fleet\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 19:32:52', 736);
INSERT INTO `sys_oper_log` VALUES (135, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"transport_fleet\",\"className\":\"TransportFleet\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":23,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:32:51\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UnitName\",\"columnComment\":\"单位名称\",\"columnId\":24,\"columnName\":\"unit_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:32:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unitName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":25,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:32:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":26,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:32:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQue', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 19:35:10', 810);
INSERT INTO `sys_oper_log` VALUES (136, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_transport_fleet\"}', NULL, 0, NULL, '2023-11-30 19:35:53', 158);
INSERT INTO `sys_oper_log` VALUES (137, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', NULL, '/tool/gen/synchDb/jiayuhua_transport_fleet', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 19:38:05', 595);
INSERT INTO `sys_oper_log` VALUES (138, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"transport_fleet\",\"className\":\"TransportFleet\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":23,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:32:51\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 19:38:04\",\"usableColumn\":false},{\"capJavaField\":\"UnitName\",\"columnComment\":\"单位名称\",\"columnId\":24,\"columnName\":\"unit_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:32:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unitName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 19:38:04\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":25,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:32:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 19:38:04\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":26,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:32:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"inc', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 19:38:51', 622);
INSERT INTO `sys_oper_log` VALUES (139, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_transport_fleet\"}', NULL, 0, NULL, '2023-11-30 19:38:54', 154);
INSERT INTO `sys_oper_log` VALUES (140, '字典数据', 2, 'com.ruoyi.web.controller.system.SysDictDataController.edit()', 'PUT', 1, 'admin', NULL, '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:01:56\",\"default\":false,\"dictCode\":100,\"dictLabel\":\"北方\",\"dictSort\":1,\"dictType\":\"jiayuhua_area\",\"dictValue\":\"北方\",\"isDefault\":\"N\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 19:39:59', 54);
INSERT INTO `sys_oper_log` VALUES (141, '字典数据', 2, 'com.ruoyi.web.controller.system.SysDictDataController.edit()', 'PUT', 1, 'admin', NULL, '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:02:13\",\"default\":false,\"dictCode\":101,\"dictLabel\":\"南方\",\"dictSort\":2,\"dictType\":\"jiayuhua_area\",\"dictValue\":\"南方\",\"isDefault\":\"N\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 19:40:08', 45);
INSERT INTO `sys_oper_log` VALUES (142, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', NULL, '/tool/gen/synchDb/jiayuhua_transport_fleet', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 19:43:41', 793);
INSERT INTO `sys_oper_log` VALUES (143, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"transport_fleet\",\"className\":\"TransportFleet\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":23,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:32:51\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 19:43:40\",\"usableColumn\":false},{\"capJavaField\":\"UnitName\",\"columnComment\":\"单位名称\",\"columnId\":24,\"columnName\":\"unit_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:32:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unitName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 19:43:40\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":25,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:32:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 19:43:41\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":26,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:32:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"in', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 19:45:10', 745);
INSERT INTO `sys_oper_log` VALUES (144, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_transport_fleet\"}', NULL, 0, NULL, '2023-11-30 19:45:17', 150);
INSERT INTO `sys_oper_log` VALUES (145, '运输车队', 2, 'com.ruoyi.basic.controller.TransportFleetController.edit()', 'PUT', 1, 'admin', NULL, '/basic/transport_fleet', '127.0.0.1', '内网IP', '{\"appendix1\":\"/profile/upload/2023/11/30/护国神蛙_20231130194906A001.png\",\"area\":\"北方\",\"bankName\":\"锦州银行股份有限公司天桥支行\",\"billingAddress\":\"\",\"billingPhone\":\"\",\"contactNumber\":\"15204150995\",\"contactPerson\":\"张文凯\",\"createBy\":\"管理员\",\"createTime\":\"2023-11-30 19:43:31\",\"fax\":\"\",\"id\":1000000,\"params\":{},\"payeeName\":\"锦州嘉鑫华货物代理有限公司\",\"paymentAccount\":\"410100645305262\",\"receivingEmail\":\"\",\"reconciliationContact\":\"张文凯\",\"reconciliationContactNumber\":\"15204150995\",\"registeredAddress\":\"辽宁省锦州经济技术开发区滨海花园17-31号\",\"registeredCapital\":\"100万\",\"responsible\":1,\"responsibleName\":\"管理员\",\"taxId\":\"91210700MA0TTGTXXP\",\"unifiedSocialCreditCode\":\"91210700MA0TTGTXXP\",\"unitName\":\"锦州嘉鑫华货物代理有限公司\",\"updateBy\":\"admin\",\"updateTime\":\"2023-11-30 19:49:08\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 19:46:50', 49);
INSERT INTO `sys_oper_log` VALUES (146, '运输车队', 2, 'com.ruoyi.basic.controller.TransportFleetController.edit()', 'PUT', 1, 'admin', NULL, '/basic/transport_fleet', '127.0.0.1', '内网IP', '{\"appendix1\":\"/profile/upload/2023/11/30/护国神蛙_20231130194906A001.png\",\"appendix2\":\"/profile/upload/2023/11/30/微信图片_20230428171927_20231130195812A002.jpg\",\"appendix3\":\"/profile/upload/2023/11/30/微信图片_20230428171932_20231130195817A003.jpg\",\"area\":\"北方\",\"bankName\":\"锦州银行股份有限公司天桥支行\",\"billingAddress\":\"\",\"billingPhone\":\"\",\"contactNumber\":\"15204150995\",\"contactPerson\":\"张文凯\",\"createBy\":\"管理员\",\"createTime\":\"2023-11-30 19:43:31\",\"fax\":\"\",\"id\":1000000,\"params\":{},\"payeeName\":\"锦州嘉鑫华货物代理有限公司\",\"paymentAccount\":\"410100645305262\",\"receivingEmail\":\"\",\"reconciliationContact\":\"张文凯\",\"reconciliationContactNumber\":\"15204150995\",\"registeredAddress\":\"辽宁省锦州经济技术开发区滨海花园17-31号\",\"registeredCapital\":\"100万\",\"responsible\":1,\"responsibleName\":\"测试\",\"taxId\":\"91210700MA0TTGTXXP\",\"unifiedSocialCreditCode\":\"91210700MA0TTGTXXP\",\"unitName\":\"锦州嘉鑫华货物代理有限公司\",\"updateBy\":\"admin\",\"updateTime\":\"2023-11-30 19:58:19\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-11-30 19:56:01', 36);
INSERT INTO `sys_oper_log` VALUES (147, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', NULL, '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"港口类型\",\"dictType\":\"jiayuhua_port_type\",\"params\":{},\"remark\":\"港口类型\",\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 07:59:15', 54);
INSERT INTO `sys_oper_log` VALUES (148, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', NULL, '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"启运港\",\"dictSort\":1,\"dictType\":\"jiayuhua_port_type\",\"dictValue\":\"启运港\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 08:00:01', 53);
INSERT INTO `sys_oper_log` VALUES (149, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', NULL, '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"目的港\",\"dictSort\":2,\"dictType\":\"jiayuhua_port_type\",\"dictValue\":\"目的港\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 08:00:12', 47);
INSERT INTO `sys_oper_log` VALUES (150, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', NULL, '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_port\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 08:02:43', 830);
INSERT INTO `sys_oper_log` VALUES (151, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"port\",\"className\":\"Port\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":50,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:02:42\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PortName\",\"columnComment\":\"港口名称\",\"columnId\":51,\"columnName\":\"port_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:02:42\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"portName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":52,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:02:42\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":53,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:02:42\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 08:06:07', 620);
INSERT INTO `sys_oper_log` VALUES (152, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"port\",\"className\":\"Port\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":50,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:02:42\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 08:06:07\",\"usableColumn\":false},{\"capJavaField\":\"PortName\",\"columnComment\":\"港口名称\",\"columnId\":51,\"columnName\":\"port_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:02:42\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"portName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 08:06:07\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":52,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:02:42\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 08:06:07\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":53,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:02:42\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"inse', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 08:06:17', 745);
INSERT INTO `sys_oper_log` VALUES (153, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_port\"}', NULL, 0, NULL, '2023-12-01 08:06:21', 165);
INSERT INTO `sys_oper_log` VALUES (154, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"port\",\"className\":\"Port\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":50,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:02:42\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 08:06:16\",\"usableColumn\":false},{\"capJavaField\":\"PortName\",\"columnComment\":\"港口名称\",\"columnId\":51,\"columnName\":\"port_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:02:42\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"portName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 08:06:16\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":52,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:02:42\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 08:06:16\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":53,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:02:42\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"inse', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 08:12:28', 734);
INSERT INTO `sys_oper_log` VALUES (155, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_port\"}', NULL, 0, NULL, '2023-12-01 08:12:30', 145);
INSERT INTO `sys_oper_log` VALUES (156, '运输车队', 2, 'com.ruoyi.basic.controller.TransportFleetController.edit()', 'PUT', 1, 'admin', NULL, '/basic/transport_fleet', '127.0.0.1', '内网IP', '{\"appendix1\":\"/profile/upload/2023/12/01/护国神蛙_20231201081627A001.png\",\"area\":\"北方\",\"bankName\":\"锦州银行股份有限公司天桥支行\",\"billingAddress\":\"\",\"billingPhone\":\"\",\"contactNumber\":\"15204150995\",\"contactPerson\":\"张文凯\",\"createBy\":\"管理员\",\"createTime\":\"2023-12-01 08:03:58\",\"fax\":\"\",\"id\":1000000,\"params\":{},\"payeeName\":\"锦州嘉鑫华货物代理有限公司\",\"paymentAccount\":\"410100645305262\",\"receivingEmail\":\"\",\"reconciliationContact\":\"张文凯\",\"reconciliationContactNumber\":\"15204150995\",\"registeredAddress\":\"辽宁省锦州经济技术开发区滨海花园17-31号\",\"registeredCapital\":\"100万\",\"responsible\":1,\"responsibleName\":\"管理员\",\"taxId\":\"91210700MA0TTGTXXP\",\"unifiedSocialCreditCode\":\"91210700MA0TTGTXXP\",\"unitName\":\"锦州嘉鑫华货物代理有限公司\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 08:16:29\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 08:14:10', 42);
INSERT INTO `sys_oper_log` VALUES (157, '港口', 2, 'com.ruoyi.basic.controller.PortController.edit()', 'PUT', 1, 'admin', NULL, '/basic/port', '127.0.0.1', '内网IP', '{\"bankName\":\"\",\"billingAddress\":\"\",\"billingPhone\":\"\",\"contactNumber\":\"\",\"contactPerson\":\"\",\"createBy\":\"管理员\",\"createTime\":\"2023-12-01 08:03:58\",\"fax\":\"\",\"id\":1000001,\"params\":{},\"payeeName\":\"\",\"paymentAccount\":\"\",\"portName\":\"花都巴江\",\"portType\":\"启运港\",\"receivingEmail\":\"\",\"reconciliationContact\":\"\",\"reconciliationContactNumber\":\"\",\"registeredAddress\":\"\",\"registeredCapital\":\"\",\"responsible\":1,\"responsibleName\":\"测试\",\"taxId\":\"\",\"unifiedSocialCreditCode\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 08:19:37\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 08:17:18', 37);
INSERT INTO `sys_oper_log` VALUES (158, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', NULL, '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_shipping_company\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 08:30:17', 674);
INSERT INTO `sys_oper_log` VALUES (159, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"shipping_company\",\"className\":\"ShippingCompany\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":78,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:30:17\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UnitName\",\"columnComment\":\"公司名称\",\"columnId\":79,\"columnName\":\"unit_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:30:17\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unitName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StartPort\",\"columnComment\":\"起始港口id\",\"columnId\":80,\"columnName\":\"start_port\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:30:17\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isEdit\":\"0\",\"isIncrement\":\"0\",\"isInsert\":\"0\",\"isList\":\"0\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"startPort\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StartPortName\",\"columnComment\":\"起始港口\",\"columnId\":81,\"columnName\":\"start_port_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:30:17\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 08:32:01', 757);
INSERT INTO `sys_oper_log` VALUES (160, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_shipping_company\"}', NULL, 0, NULL, '2023-12-01 08:32:06', 52);
INSERT INTO `sys_oper_log` VALUES (161, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', NULL, '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_supplier\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 09:36:07', 775);
INSERT INTO `sys_oper_log` VALUES (162, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"supplier\",\"className\":\"Supplier\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":102,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:36:06\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UnitName\",\"columnComment\":\"单位名称\",\"columnId\":103,\"columnName\":\"unit_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:36:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unitName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":104,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:36:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":105,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:36:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"javaField\":\"unif', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 09:38:17', 680);
INSERT INTO `sys_oper_log` VALUES (163, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_supplier\"}', NULL, 0, NULL, '2023-12-01 09:38:27', 141);
INSERT INTO `sys_oper_log` VALUES (164, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', NULL, '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_supplier_visit_record\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 09:51:05', 488);
INSERT INTO `sys_oper_log` VALUES (165, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"record\",\"className\":\"SupplierVisitRecord\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":131,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:51:05\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"SupplierId\",\"columnComment\":\"供应商ID\",\"columnId\":132,\"columnName\":\"supplier_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:51:05\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isEdit\":\"0\",\"isIncrement\":\"0\",\"isInsert\":\"0\",\"isList\":\"0\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"supplierId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"SupplierName\",\"columnComment\":\"供应商名称\",\"columnId\":133,\"columnName\":\"supplier_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:51:05\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"supplierName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"VisitDate\",\"columnComment\":\"拜访日期\",\"columnId\":134,\"columnName\":\"visit_date\",\"columnType\":\"timestamp\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:51:05\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 09:52:05', 334);
INSERT INTO `sys_oper_log` VALUES (166, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', NULL, '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"拜访状态\",\"dictType\":\"jiayuhua_visit_status\",\"params\":{},\"remark\":\"客户拜访状态\",\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 09:52:44', 40);
INSERT INTO `sys_oper_log` VALUES (167, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', NULL, '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"未拜访\",\"dictSort\":1,\"dictType\":\"jiayuhua_visit_status\",\"dictValue\":\"未拜访\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 09:53:06', 40);
INSERT INTO `sys_oper_log` VALUES (168, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', NULL, '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"已拜访\",\"dictSort\":2,\"dictType\":\"jiayuhua_visit_status\",\"dictValue\":\"已拜访\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 09:53:15', 39);
INSERT INTO `sys_oper_log` VALUES (169, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"record\",\"className\":\"SupplierVisitRecord\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":131,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:51:05\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 09:52:05\",\"usableColumn\":false},{\"capJavaField\":\"SupplierId\",\"columnComment\":\"供应商ID\",\"columnId\":132,\"columnName\":\"supplier_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:51:05\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isEdit\":\"0\",\"isIncrement\":\"0\",\"isInsert\":\"0\",\"isList\":\"0\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"supplierId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 09:52:05\",\"usableColumn\":false},{\"capJavaField\":\"SupplierName\",\"columnComment\":\"供应商名称\",\"columnId\":133,\"columnName\":\"supplier_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:51:05\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"supplierName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 09:52:05\",\"usableColumn\":false},{\"capJavaField\":\"VisitDate\",\"columnComment\":\"拜访日期\",\"columnId\":134,\"columnName\":\"visit_date\",\"columnType\":\"timestamp\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:51:05\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increme', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 09:53:45', 356);
INSERT INTO `sys_oper_log` VALUES (170, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_supplier_visit_record\"}', NULL, 0, NULL, '2023-12-01 09:53:52', 124);
INSERT INTO `sys_oper_log` VALUES (171, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"supplier_viist_record\",\"className\":\"SupplierVisitRecord\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":131,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:51:05\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 09:53:45\",\"usableColumn\":false},{\"capJavaField\":\"SupplierId\",\"columnComment\":\"供应商ID\",\"columnId\":132,\"columnName\":\"supplier_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:51:05\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isEdit\":\"0\",\"isIncrement\":\"0\",\"isInsert\":\"0\",\"isList\":\"0\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"supplierId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 09:53:45\",\"usableColumn\":false},{\"capJavaField\":\"SupplierName\",\"columnComment\":\"供应商名称\",\"columnId\":133,\"columnName\":\"supplier_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:51:05\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"supplierName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 09:53:45\",\"usableColumn\":false},{\"capJavaField\":\"VisitDate\",\"columnComment\":\"拜访日期\",\"columnId\":134,\"columnName\":\"visit_date\",\"columnType\":\"timestamp\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:51:05\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"dat', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 09:55:21', 366);
INSERT INTO `sys_oper_log` VALUES (172, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_supplier_visit_record\"}', NULL, 0, NULL, '2023-12-01 09:56:39', 167);
INSERT INTO `sys_oper_log` VALUES (173, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"relation/supplier_viist_record/index\",\"createTime\":\"2023-12-01 09:57:48\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2055,\"menuName\":\"供应商拜访记录\",\"menuType\":\"C\",\"orderNum\":2,\"params\":{},\"parentId\":2001,\"path\":\"supplier_viist_record\",\"perms\":\"relation:supplier_viist_record:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 10:02:50', 60);
INSERT INTO `sys_oper_log` VALUES (174, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"basic/product_name/index\",\"createTime\":\"2023-11-30 16:53:55\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2013,\"menuName\":\"品名\",\"menuType\":\"C\",\"orderNum\":2,\"params\":{},\"parentId\":2000,\"path\":\"product_name\",\"perms\":\"basic:product_name:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 10:03:03', 48);
INSERT INTO `sys_oper_log` VALUES (175, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"basic/sales_area/index\",\"createTime\":\"2023-11-30 17:44:14\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2019,\"menuName\":\"销售区域\",\"menuType\":\"C\",\"orderNum\":3,\"params\":{},\"parentId\":2000,\"path\":\"sales_area\",\"perms\":\"basic:sales_area:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 10:03:10', 48);
INSERT INTO `sys_oper_log` VALUES (176, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"basic/transport_fleet/index\",\"createTime\":\"2023-11-30 19:36:19\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2025,\"menuName\":\"运输车队\",\"menuType\":\"C\",\"orderNum\":4,\"params\":{},\"parentId\":2000,\"path\":\"transport_fleet\",\"perms\":\"basic:transport_fleet:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 10:03:17', 47);
INSERT INTO `sys_oper_log` VALUES (177, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"basic/port/index\",\"createTime\":\"2023-12-01 08:07:19\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2031,\"menuName\":\"港口\",\"menuType\":\"C\",\"orderNum\":5,\"params\":{},\"parentId\":2000,\"path\":\"port\",\"perms\":\"basic:port:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 10:03:23', 47);
INSERT INTO `sys_oper_log` VALUES (178, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"basic/shipping_company/index\",\"createTime\":\"2023-12-01 08:32:37\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2037,\"menuName\":\"船务公司\",\"menuType\":\"C\",\"orderNum\":6,\"params\":{},\"parentId\":2000,\"path\":\"shipping_company\",\"perms\":\"basic:shipping_company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 10:03:29', 46);
INSERT INTO `sys_oper_log` VALUES (179, '供应商拜访记录', 1, 'com.ruoyi.relation.controller.SupplierVisitRecordController.add()', 'POST', 1, 'admin', NULL, '/relation/supplier_viist_record', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2023-12-01 10:24:57\",\"params\":{},\"status\":\"未拜访\",\"supplierName\":\"黑山县志楠粮贸商行\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 10:24:57\",\"visitDate\":\"2023-12-12\"}', NULL, 1, '\r\n### Error updating database.  Cause: java.sql.SQLException: Field \'supplier_id\' doesn\'t have a default value\r\n### The error may exist in file [E:\\WorkSpace\\jiayuhua-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\relation\\SupplierVisitRecordMapper.xml]\r\n### The error may involve com.ruoyi.relation.mapper.SupplierVisitRecordMapper.insertSupplierVisitRecord-Inline\r\n### The error occurred while setting parameters\r\n### SQL: insert into jiayuhua_supplier_visit_record          ( supplier_name,             visit_date,             status,                                       create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,                                       ?,             ?,             ?,             ? )\r\n### Cause: java.sql.SQLException: Field \'supplier_id\' doesn\'t have a default value\n; Field \'supplier_id\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'supplier_id\' doesn\'t have a default value', '2023-12-01 10:22:37', 60);
INSERT INTO `sys_oper_log` VALUES (180, '供应商拜访记录', 1, 'com.ruoyi.relation.controller.SupplierVisitRecordController.add()', 'POST', 1, 'admin', NULL, '/relation/supplier_viist_record', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2023-12-01 10:25:03\",\"params\":{},\"status\":\"未拜访\",\"supplierName\":\"黑山县志楠粮贸商行\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 10:25:03\",\"visitDate\":\"2023-12-12\"}', NULL, 1, '\r\n### Error updating database.  Cause: java.sql.SQLException: Field \'supplier_id\' doesn\'t have a default value\r\n### The error may exist in file [E:\\WorkSpace\\jiayuhua-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\relation\\SupplierVisitRecordMapper.xml]\r\n### The error may involve com.ruoyi.relation.mapper.SupplierVisitRecordMapper.insertSupplierVisitRecord-Inline\r\n### The error occurred while setting parameters\r\n### SQL: insert into jiayuhua_supplier_visit_record          ( supplier_name,             visit_date,             status,                                       create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,                                       ?,             ?,             ?,             ? )\r\n### Cause: java.sql.SQLException: Field \'supplier_id\' doesn\'t have a default value\n; Field \'supplier_id\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'supplier_id\' doesn\'t have a default value', '2023-12-01 10:22:44', 22);
INSERT INTO `sys_oper_log` VALUES (181, '供应商拜访记录', 1, 'com.ruoyi.relation.controller.SupplierVisitRecordController.add()', 'POST', 1, 'admin', NULL, '/relation/supplier_viist_record', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2023-12-01 10:25:30\",\"id\":1000000,\"params\":{},\"status\":\"未拜访\",\"supplierId\":1000000,\"supplierName\":\"黑山县志楠粮贸商行\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 10:25:30\",\"visitDate\":\"2023-12-13\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 10:23:11', 35);
INSERT INTO `sys_oper_log` VALUES (182, '供应商拜访记录', 1, 'com.ruoyi.relation.controller.SupplierVisitRecordController.add()', 'POST', 1, 'admin', NULL, '/relation/supplier_viist_record', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2023-12-01 10:25:38\",\"id\":1000001,\"params\":{},\"status\":\"未拜访\",\"supplierId\":1000001,\"supplierName\":\"黑山县汇昌粮食贸易有限公司\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 10:25:38\",\"visitDate\":\"2023-12-18\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 10:23:19', 30);
INSERT INTO `sys_oper_log` VALUES (183, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', NULL, '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_sales_customer\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 12:15:14', 790);
INSERT INTO `sys_oper_log` VALUES (184, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"sales_customer\",\"className\":\"SalesCustomer\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":142,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:15:14\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UnitName\",\"columnComment\":\"单位名称\",\"columnId\":143,\"columnName\":\"unit_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:15:14\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unitName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":144,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:15:14\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":145,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:15:14\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"javaFi', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 12:18:28', 993);
INSERT INTO `sys_oper_log` VALUES (185, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_sales_customer\"}', NULL, 0, NULL, '2023-12-01 12:18:53', 162);
INSERT INTO `sys_oper_log` VALUES (186, '销售客户', 1, 'com.ruoyi.relation.controller.SalesCustomerController.add()', 'POST', 1, 'admin', NULL, '/relation/sales_customer', '127.0.0.1', '内网IP', '{\"appendix1\":\"/profile/upload/2023/12/01/护国神蛙_20231201124115A001.png\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:41:25\",\"lineOfCredit\":\"100万\",\"params\":{},\"responsibleName\":\"管理员\",\"unitName\":\"销售客户-测试\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 12:41:25\"}', NULL, 1, '\r\n### Error updating database.  Cause: java.sql.SQLException: Field \'responsible\' doesn\'t have a default value\r\n### The error may exist in file [E:\\WorkSpace\\jiayuhua-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\relation\\SalesCustomerMapper.xml]\r\n### The error may involve com.ruoyi.relation.mapper.SalesCustomerMapper.insertSalesCustomer-Inline\r\n### The error occurred while setting parameters\r\n### SQL: insert into jiayuhua_sales_customer          ( unit_name,                                                                                                                                                            responsible_name,                                                                                                                                                                                      line_of_credit,             appendix_1,                                                    create_by,             create_time,             update_by,             update_time )           values ( ?,                                                                                                                                                            ?,                                                                                                                                                                                      ?,             ?,                                                    ?,             ?,             ?,             ? )\r\n### Cause: java.sql.SQLException: Field \'responsible\' doesn\'t have a default value\n; Field \'responsible\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'responsible\' doesn\'t have a default value', '2023-12-01 12:39:06', 83);
INSERT INTO `sys_oper_log` VALUES (187, '销售客户', 1, 'com.ruoyi.relation.controller.SalesCustomerController.add()', 'POST', 1, 'admin', NULL, '/relation/sales_customer', '127.0.0.1', '内网IP', '{\"appendix1\":\"/profile/upload/2023/12/01/护国神蛙_20231201124115A001.png\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:41:30\",\"lineOfCredit\":\"100万\",\"params\":{},\"responsibleName\":\"管理员\",\"unitName\":\"销售客户-测试\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 12:41:30\"}', NULL, 1, '\r\n### Error updating database.  Cause: java.sql.SQLException: Field \'responsible\' doesn\'t have a default value\r\n### The error may exist in file [E:\\WorkSpace\\jiayuhua-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\relation\\SalesCustomerMapper.xml]\r\n### The error may involve com.ruoyi.relation.mapper.SalesCustomerMapper.insertSalesCustomer-Inline\r\n### The error occurred while setting parameters\r\n### SQL: insert into jiayuhua_sales_customer          ( unit_name,                                                                                                                                                            responsible_name,                                                                                                                                                                                      line_of_credit,             appendix_1,                                                    create_by,             create_time,             update_by,             update_time )           values ( ?,                                                                                                                                                            ?,                                                                                                                                                                                      ?,             ?,                                                    ?,             ?,             ?,             ? )\r\n### Cause: java.sql.SQLException: Field \'responsible\' doesn\'t have a default value\n; Field \'responsible\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'responsible\' doesn\'t have a default value', '2023-12-01 12:39:10', 32);
INSERT INTO `sys_oper_log` VALUES (188, '销售客户', 1, 'com.ruoyi.relation.controller.SalesCustomerController.add()', 'POST', 1, 'admin', NULL, '/relation/sales_customer', '127.0.0.1', '内网IP', '{\"appendix1\":\"/profile/upload/2023/12/01/护国神蛙_20231201124115A001.png\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:41:42\",\"lineOfCredit\":\"100万\",\"params\":{},\"responsibleName\":\"管理员\",\"unitName\":\"销售客户-测试\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 12:41:42\"}', NULL, 1, '\r\n### Error updating database.  Cause: java.sql.SQLException: Field \'responsible\' doesn\'t have a default value\r\n### The error may exist in file [E:\\WorkSpace\\jiayuhua-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\relation\\SalesCustomerMapper.xml]\r\n### The error may involve com.ruoyi.relation.mapper.SalesCustomerMapper.insertSalesCustomer-Inline\r\n### The error occurred while setting parameters\r\n### SQL: insert into jiayuhua_sales_customer          ( unit_name,                                                                                                                                                            responsible_name,                                                                                                                                                                                      line_of_credit,             appendix_1,                                                    create_by,             create_time,             update_by,             update_time )           values ( ?,                                                                                                                                                            ?,                                                                                                                                                                                      ?,             ?,                                                    ?,             ?,             ?,             ? )\r\n### Cause: java.sql.SQLException: Field \'responsible\' doesn\'t have a default value\n; Field \'responsible\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'responsible\' doesn\'t have a default value', '2023-12-01 12:39:22', 32);
INSERT INTO `sys_oper_log` VALUES (189, '销售客户', 1, 'com.ruoyi.relation.controller.SalesCustomerController.add()', 'POST', 1, 'admin', NULL, '/relation/sales_customer', '127.0.0.1', '内网IP', '{\"appendix1\":\"/profile/upload/2023/12/01/护国神蛙_20231201124115A001.png\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:42:29\",\"lineOfCredit\":\"100万\",\"params\":{},\"responsibleName\":\"管理员\",\"unitName\":\"销售客户-测试\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 12:42:29\"}', NULL, 1, '\r\n### Error updating database.  Cause: java.sql.SQLException: Field \'responsible\' doesn\'t have a default value\r\n### The error may exist in file [E:\\WorkSpace\\jiayuhua-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\relation\\SalesCustomerMapper.xml]\r\n### The error may involve com.ruoyi.relation.mapper.SalesCustomerMapper.insertSalesCustomer-Inline\r\n### The error occurred while setting parameters\r\n### SQL: insert into jiayuhua_sales_customer          ( unit_name,                                                                                                                                                            responsible_name,                                                                                                                                                                                      line_of_credit,             appendix_1,                                                    create_by,             create_time,             update_by,             update_time )           values ( ?,                                                                                                                                                            ?,                                                                                                                                                                                      ?,             ?,                                                    ?,             ?,             ?,             ? )\r\n### Cause: java.sql.SQLException: Field \'responsible\' doesn\'t have a default value\n; Field \'responsible\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'responsible\' doesn\'t have a default value', '2023-12-01 12:40:09', 32);
INSERT INTO `sys_oper_log` VALUES (190, '销售客户', 1, 'com.ruoyi.relation.controller.SalesCustomerController.add()', 'POST', 1, 'admin', NULL, '/relation/sales_customer', '127.0.0.1', '内网IP', '{\"appendix1\":\"/profile/upload/2023/12/01/护国神蛙_20231201124354A002.png\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:44:05\",\"deliveryArea\":1000000,\"deliveryAreaName\":\"广东东莞\",\"lineOfCredit\":\"100万\",\"params\":{},\"responsibleName\":\"管理员\",\"salesArea\":1000000,\"salesAreaName\":\"天津港\",\"unitName\":\"销售客户-测试\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 12:44:05\"}', NULL, 1, '\r\n### Error updating database.  Cause: java.sql.SQLException: Field \'responsible\' doesn\'t have a default value\r\n### The error may exist in file [E:\\WorkSpace\\jiayuhua-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\relation\\SalesCustomerMapper.xml]\r\n### The error may involve com.ruoyi.relation.mapper.SalesCustomerMapper.insertSalesCustomer-Inline\r\n### The error occurred while setting parameters\r\n### SQL: insert into jiayuhua_sales_customer          ( unit_name,                                                                                                                                                            responsible_name,                                                                              sales_area,             sales_area_name,             delivery_area,             delivery_area_name,                                                                 line_of_credit,             appendix_1,                                                    create_by,             create_time,             update_by,             update_time )           values ( ?,                                                                                                                                                            ?,                                                                              ?,             ?,             ?,             ?,                                                                 ?,             ?,                                                    ?,             ?,             ?,             ? )\r\n### Cause: java.sql.SQLException: Field \'responsible\' doesn\'t have a default value\n; Field \'responsible\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'responsible\' doesn\'t have a default value', '2023-12-01 12:41:45', 32);
INSERT INTO `sys_oper_log` VALUES (191, '销售客户', 1, 'com.ruoyi.relation.controller.SalesCustomerController.add()', 'POST', 1, 'admin', NULL, '/relation/sales_customer', '127.0.0.1', '内网IP', '{\"appendix1\":\"/profile/upload/2023/12/01/护国神蛙_20231201124518A003.png\",\"businessLicenseExpirationDate\":\"2023-12-28\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:45:28\",\"deliveryArea\":1000000,\"deliveryAreaName\":\"广东东莞\",\"id\":1000000,\"lineOfCredit\":\"100万\",\"params\":{},\"powerOfAttorneyExpires\":\"2024-02-21\",\"responsible\":1,\"responsibleName\":\"管理员\",\"salesArea\":1000000,\"salesAreaName\":\"天津港\",\"unitName\":\"销售客户-测试\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 12:45:28\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 12:43:08', 42);
INSERT INTO `sys_oper_log` VALUES (192, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"relation/sales_customer/index\",\"createTime\":\"2023-12-01 12:19:34\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2061,\"menuName\":\"销售客户\",\"menuType\":\"C\",\"orderNum\":3,\"params\":{},\"parentId\":2001,\"path\":\"sales_customer\",\"perms\":\"relation:sales_customer:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 12:43:46', 59);
INSERT INTO `sys_oper_log` VALUES (193, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', NULL, '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_sales_customer_visit_record\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 12:52:13', 491);
INSERT INTO `sys_oper_log` VALUES (194, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"sales_customer_record\",\"className\":\"SalesCustomerVisitRecord\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":178,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:52:13\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"AlesCustomerId\",\"columnComment\":\"销售客户ID\",\"columnId\":179,\"columnName\":\"ales_customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:52:13\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isEdit\":\"0\",\"isIncrement\":\"0\",\"isInsert\":\"0\",\"isList\":\"0\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"alesCustomerId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"AlesCustomerName\",\"columnComment\":\"销售客户名称\",\"columnId\":180,\"columnName\":\"ales_customer_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:52:13\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"alesCustomerName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"VisitDate\",\"columnComment\":\"拜访日期\",\"columnId\":181,\"columnName\":\"visit_date\",\"columnType\":\"timestamp\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:52:13\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 12:53:38', 327);
INSERT INTO `sys_oper_log` VALUES (195, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_sales_customer_visit_record\"}', NULL, 0, NULL, '2023-12-01 12:53:42', 127);
INSERT INTO `sys_oper_log` VALUES (196, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', NULL, '/tool/gen/synchDb/jiayuhua_sales_customer_visit_record', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 12:56:29', 414);
INSERT INTO `sys_oper_log` VALUES (197, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"sales_customer_record\",\"className\":\"SalesCustomerVisitRecord\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":178,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:52:13\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 12:56:29\",\"usableColumn\":false},{\"capJavaField\":\"SalesCustomerId\",\"columnComment\":\"销售客户ID\",\"columnId\":189,\"columnName\":\"sales_customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"\",\"createTime\":\"2023-12-01 12:56:29\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isEdit\":\"0\",\"isIncrement\":\"0\",\"isInsert\":\"0\",\"isList\":\"0\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"salesCustomerId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"SalesCustomerName\",\"columnComment\":\"销售客户名称\",\"columnId\":190,\"columnName\":\"sales_customer_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"\",\"createTime\":\"2023-12-01 12:56:29\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"salesCustomerName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"VisitDate\",\"columnComment\":\"拜访日期\",\"columnId\":181,\"columnName\":\"visit_date\",\"columnType\":\"timestamp\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:52:13\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":tru', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 12:57:02', 304);
INSERT INTO `sys_oper_log` VALUES (198, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_sales_customer_visit_record\"}', NULL, 0, NULL, '2023-12-01 12:57:05', 130);
INSERT INTO `sys_oper_log` VALUES (199, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"relation/sales_customer_record/index\",\"createTime\":\"2023-12-01 12:54:04\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2067,\"menuName\":\"销售客户拜访记录\",\"menuType\":\"C\",\"orderNum\":4,\"params\":{},\"parentId\":2001,\"path\":\"sales_customer_record\",\"perms\":\"relation:sales_customer_record:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 12:58:41', 51);
INSERT INTO `sys_oper_log` VALUES (200, '销售客户拜访记录', 1, 'com.ruoyi.relation.controller.SalesCustomerVisitRecordController.add()', 'POST', 1, 'admin', NULL, '/relation/sales_customer_record', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2023-12-01 13:10:41\",\"id\":1000000,\"params\":{},\"salesCustomerId\":1000000,\"salesCustomerName\":\"销售客户-测试\",\"status\":\"未拜访\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 13:10:41\",\"visitDate\":\"2023-12-20\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 13:08:21', 39);
INSERT INTO `sys_oper_log` VALUES (201, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', NULL, '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_financing_company\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:15:20', 581);
INSERT INTO `sys_oper_log` VALUES (202, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"financing_company\",\"className\":\"FinancingCompany\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":191,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:15:19\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":11,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UnitName\",\"columnComment\":\"单位名称\",\"columnId\":192,\"columnName\":\"unit_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:15:19\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unitName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":11,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":193,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:15:19\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":11,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":194,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:15:19\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:17:11', 580);
INSERT INTO `sys_oper_log` VALUES (203, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_financing_company\"}', NULL, 0, NULL, '2023-12-01 15:17:14', 142);
INSERT INTO `sys_oper_log` VALUES (204, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"relation/supplier/index\",\"createTime\":\"2023-12-01 09:38:59\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2043,\"menuName\":\"供应商\",\"menuType\":\"C\",\"orderNum\":5,\"params\":{},\"parentId\":2001,\"path\":\"supplier\",\"perms\":\"relation:supplier:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:17:59', 51);
INSERT INTO `sys_oper_log` VALUES (205, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"relation/supplier/index\",\"createTime\":\"2023-12-01 09:38:59\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2043,\"menuName\":\"供应商\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2001,\"path\":\"supplier\",\"perms\":\"relation:supplier:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:18:33', 55);
INSERT INTO `sys_oper_log` VALUES (206, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"relation/financing_company/index\",\"createTime\":\"2023-12-01 15:17:42\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2073,\"menuName\":\"融资公司\",\"menuType\":\"C\",\"orderNum\":5,\"params\":{},\"parentId\":2001,\"path\":\"financing_company\",\"perms\":\"relation:financing_company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:18:39', 44);
INSERT INTO `sys_oper_log` VALUES (207, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', NULL, '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"仓储单位状态\",\"dictType\":\"jiayuhua_storage_status\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:24:13', 53);
INSERT INTO `sys_oper_log` VALUES (208, '字典类型', 2, 'com.ruoyi.web.controller.system.SysDictTypeController.edit()', 'PUT', 1, 'admin', NULL, '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:24:13\",\"dictId\":103,\"dictName\":\"仓储单位状态\",\"dictType\":\"jiayuhua_storage_status\",\"params\":{},\"remark\":\"仓储单位状态\",\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:24:24', 146);
INSERT INTO `sys_oper_log` VALUES (209, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', NULL, '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"协议方自有\",\"dictSort\":1,\"dictType\":\"jiayuhua_storage_status\",\"dictValue\":\"协议方自有\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:24:55', 47);
INSERT INTO `sys_oper_log` VALUES (210, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', NULL, '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"租赁\",\"dictSort\":2,\"dictType\":\"jiayuhua_storage_status\",\"dictValue\":\"租赁\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:25:03', 47);
INSERT INTO `sys_oper_log` VALUES (211, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', NULL, '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_storage_unit\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:30:12', 691);
INSERT INTO `sys_oper_log` VALUES (212, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"storage_unit\",\"className\":\"StorageUnit\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":214,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:30:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UnitName\",\"columnComment\":\"单位名称\",\"columnId\":215,\"columnName\":\"unit_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:30:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unitName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":216,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:30:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":217,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:30:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"javaField', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:31:19', 518);
INSERT INTO `sys_oper_log` VALUES (213, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', NULL, '/tool/gen/synchDb/jiayuhua_storage_unit', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:31:31', 527);
INSERT INTO `sys_oper_log` VALUES (214, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"storage_unit\",\"className\":\"StorageUnit\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":214,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:30:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 15:31:31\",\"usableColumn\":false},{\"capJavaField\":\"UnitName\",\"columnComment\":\"单位名称\",\"columnId\":215,\"columnName\":\"unit_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:30:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unitName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 15:31:31\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":216,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:30:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 15:31:31\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":217,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:30:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:34:01', 723);
INSERT INTO `sys_oper_log` VALUES (215, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"storage_unit\",\"className\":\"StorageUnit\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":214,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:30:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 15:34:00\",\"usableColumn\":false},{\"capJavaField\":\"UnitName\",\"columnComment\":\"单位名称\",\"columnId\":215,\"columnName\":\"unit_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:30:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unitName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 15:34:00\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":216,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:30:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 15:34:00\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":217,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:30:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:35:49', 747);
INSERT INTO `sys_oper_log` VALUES (216, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_storage_unit\"}', NULL, 0, NULL, '2023-12-01 15:35:53', 150);
INSERT INTO `sys_oper_log` VALUES (217, '仓储单位', 1, 'com.ruoyi.relation.controller.StorageUnitController.add()', 'POST', 1, 'admin', NULL, '/relation/storage_unit', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:41:45\",\"params\":{},\"responsibleName\":\"管理员\",\"status\":\"协议方自有\",\"unitName\":\"仓储单位-测试\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 15:41:45\"}', NULL, 1, '\r\n### Error updating database.  Cause: java.sql.SQLException: Field \'responsible\' doesn\'t have a default value\r\n### The error may exist in file [E:\\WorkSpace\\jiayuhua-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\relation\\StorageUnitMapper.xml]\r\n### The error may involve com.ruoyi.relation.mapper.StorageUnitMapper.insertStorageUnit-Inline\r\n### The error occurred while setting parameters\r\n### SQL: insert into jiayuhua_storage_unit          ( unit_name,                                                                                                                                               responsible_name,                                                                                                        status,                          create_by,             create_time,             update_by,             update_time )           values ( ?,                                                                                                                                               ?,                                                                                                        ?,                          ?,             ?,             ?,             ? )\r\n### Cause: java.sql.SQLException: Field \'responsible\' doesn\'t have a default value\n; Field \'responsible\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'responsible\' doesn\'t have a default value', '2023-12-01 15:39:25', 116);
INSERT INTO `sys_oper_log` VALUES (218, '融资公司', 1, 'com.ruoyi.relation.controller.FinancingCompanyController.add()', 'POST', 1, 'admin', NULL, '/relation/financing_company', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:42:32\",\"params\":{},\"responsibleName\":\"管理员\",\"unitName\":\"融资公司-测试\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 15:42:32\"}', NULL, 1, '\r\n### Error updating database.  Cause: java.sql.SQLException: Field \'responsible\' doesn\'t have a default value\r\n### The error may exist in file [E:\\WorkSpace\\jiayuhua-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\relation\\FinancingCompanyMapper.xml]\r\n### The error may involve com.ruoyi.relation.mapper.FinancingCompanyMapper.insertFinancingCompany-Inline\r\n### The error occurred while setting parameters\r\n### SQL: insert into jiayuhua_financing_company          ( unit_name,                                                                                                                                               responsible_name,                                                                                           create_by,             create_time,             update_by,             update_time )           values ( ?,                                                                                                                                               ?,                                                                                           ?,             ?,             ?,             ? )\r\n### Cause: java.sql.SQLException: Field \'responsible\' doesn\'t have a default value\n; Field \'responsible\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'responsible\' doesn\'t have a default value', '2023-12-01 15:40:12', 34);
INSERT INTO `sys_oper_log` VALUES (219, '融资公司', 1, 'com.ruoyi.relation.controller.FinancingCompanyController.add()', 'POST', 1, 'admin', NULL, '/relation/financing_company', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:42:59\",\"id\":1000000,\"params\":{},\"responsible\":1,\"responsibleName\":\"管理员\",\"unitName\":\"融资公司-测试\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 15:42:59\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:40:39', 34);
INSERT INTO `sys_oper_log` VALUES (220, '仓储单位', 1, 'com.ruoyi.relation.controller.StorageUnitController.add()', 'POST', 1, 'admin', NULL, '/relation/storage_unit', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:43:14\",\"id\":1000000,\"params\":{},\"responsible\":1,\"responsibleName\":\"管理员\",\"status\":\"租赁\",\"unitName\":\"仓储单位-测试\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 15:43:14\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:40:54', 36);
INSERT INTO `sys_oper_log` VALUES (221, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"relation/storage_unit/index\",\"createTime\":\"2023-12-01 15:36:39\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2079,\"menuName\":\"仓储单位\",\"menuType\":\"C\",\"orderNum\":6,\"params\":{},\"parentId\":2001,\"path\":\"storage_unit\",\"perms\":\"relation:storage_unit:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:41:09', 50);
INSERT INTO `sys_oper_log` VALUES (222, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', NULL, '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_port_related_unit\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:47:49', 658);
INSERT INTO `sys_oper_log` VALUES (223, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"port_related_unit\",\"className\":\"PortRelatedUnit\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":240,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:47:49\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UnitName\",\"columnComment\":\"单位名称\",\"columnId\":241,\"columnName\":\"unit_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:47:49\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unitName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":242,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:47:49\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":243,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:47:49\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:49:18', 753);
INSERT INTO `sys_oper_log` VALUES (224, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_port_related_unit\"}', NULL, 0, NULL, '2023-12-01 15:49:24', 164);
INSERT INTO `sys_oper_log` VALUES (225, '港口相关单位', 1, 'com.ruoyi.relation.controller.PortRelatedUnitController.add()', 'POST', 1, 'admin', NULL, '/relation/port_related_unit', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:54:17\",\"id\":1000000,\"params\":{},\"responsible\":1,\"responsibleName\":\"管理员\",\"unitName\":\"港口相关单位-测试\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 15:54:17\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 15:51:57', 51);
INSERT INTO `sys_oper_log` VALUES (226, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', NULL, '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_purchase_financing_agreement\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 16:08:37', 526);
INSERT INTO `sys_oper_log` VALUES (227, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"purchase_financing_agreement\",\"className\":\"PurchaseFinancingAgreement\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":267,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 16:08:36\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"FromNo\",\"columnComment\":\"协议号\",\"columnId\":268,\"columnName\":\"from_no\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 16:08:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"fromNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"RelatedFinanciers\",\"columnComment\":\"关联融资方ID\",\"columnId\":269,\"columnName\":\"related_financiers\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 16:08:36\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isEdit\":\"0\",\"isIncrement\":\"0\",\"isInsert\":\"0\",\"isList\":\"0\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"0\",\"javaField\":\"relatedFinanciers\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"RelatedFinanciersName\",\"columnComment\":\"关联融资方\",\"columnId\":270,\"columnName\":\"related_financiers_name\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 16:08:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncr', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 16:11:05', 469);
INSERT INTO `sys_oper_log` VALUES (228, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_purchase_financing_agreement\"}', NULL, 0, NULL, '2023-12-01 16:11:08', 143);
INSERT INTO `sys_oper_log` VALUES (229, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', NULL, '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"relation/port_related_unit/index\",\"createTime\":\"2023-12-01 15:49:48\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2085,\"menuName\":\"港口相关单位\",\"menuType\":\"C\",\"orderNum\":7,\"params\":{},\"parentId\":2001,\"path\":\"port_related_unit\",\"perms\":\"relation:port_related_unit:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 16:12:01', 58);
INSERT INTO `sys_oper_log` VALUES (230, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"transport_fleet\",\"className\":\"TransportFleet\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":23,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:32:51\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 19:45:09\",\"usableColumn\":false},{\"capJavaField\":\"UnitName\",\"columnComment\":\"单位名称\",\"columnId\":24,\"columnName\":\"unit_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:32:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unitName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 19:45:09\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":25,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:32:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2023-11-30 19:45:09\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":26,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-11-30 19:32:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"in', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 16:23:49', 795);
INSERT INTO `sys_oper_log` VALUES (231, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"port\",\"className\":\"Port\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":50,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:02:42\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 08:12:27\",\"usableColumn\":false},{\"capJavaField\":\"PortName\",\"columnComment\":\"港口名称\",\"columnId\":51,\"columnName\":\"port_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:02:42\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"portName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 08:12:27\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":52,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:02:42\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 08:12:27\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":53,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:02:42\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"inse', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 16:24:11', 783);
INSERT INTO `sys_oper_log` VALUES (232, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"shipping_company\",\"className\":\"ShippingCompany\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":78,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:30:17\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 08:32:00\",\"usableColumn\":false},{\"capJavaField\":\"UnitName\",\"columnComment\":\"公司名称\",\"columnId\":79,\"columnName\":\"unit_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:30:17\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unitName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 08:32:00\",\"usableColumn\":false},{\"capJavaField\":\"StartPort\",\"columnComment\":\"起始港口id\",\"columnId\":80,\"columnName\":\"start_port\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:30:17\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isEdit\":\"0\",\"isIncrement\":\"0\",\"isInsert\":\"0\",\"isList\":\"0\",\"isPk\":\"0\",\"isQuery\":\"0\",\"isRequired\":\"1\",\"javaField\":\"startPort\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 08:32:00\",\"usableColumn\":false},{\"capJavaField\":\"StartPortName\",\"columnComment\":\"起始港口\",\"columnId\":81,\"columnName\":\"start_port_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 08:30:17\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 16:24:28', 583);
INSERT INTO `sys_oper_log` VALUES (233, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"supplier\",\"className\":\"Supplier\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":102,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:36:06\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 09:38:17\",\"usableColumn\":false},{\"capJavaField\":\"UnitName\",\"columnComment\":\"单位名称\",\"columnId\":103,\"columnName\":\"unit_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:36:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unitName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 09:38:17\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":104,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:36:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 09:38:17\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":105,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 09:36:06\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":t', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 16:24:46', 750);
INSERT INTO `sys_oper_log` VALUES (234, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"sales_customer\",\"className\":\"SalesCustomer\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":142,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:15:14\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 12:18:27\",\"usableColumn\":false},{\"capJavaField\":\"UnitName\",\"columnComment\":\"单位名称\",\"columnId\":143,\"columnName\":\"unit_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:15:14\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unitName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 12:18:27\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":144,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:15:14\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 12:18:27\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":145,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 12:15:14\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 16:25:13', 991);
INSERT INTO `sys_oper_log` VALUES (235, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"storage_unit\",\"className\":\"StorageUnit\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":214,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:30:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 15:35:48\",\"usableColumn\":false},{\"capJavaField\":\"UnitName\",\"columnComment\":\"单位名称\",\"columnId\":215,\"columnName\":\"unit_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:30:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unitName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 15:35:48\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":216,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:30:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 15:35:48\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":217,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:30:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 16:26:22', 663);
INSERT INTO `sys_oper_log` VALUES (236, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', NULL, '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"port_related_unit\",\"className\":\"PortRelatedUnit\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":240,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:47:49\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 15:49:17\",\"usableColumn\":false},{\"capJavaField\":\"UnitName\",\"columnComment\":\"单位名称\",\"columnId\":241,\"columnName\":\"unit_name\",\"columnType\":\"varchar(255)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:47:49\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"unitName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 15:49:17\",\"usableColumn\":false},{\"capJavaField\":\"TaxId\",\"columnComment\":\"税号\",\"columnId\":242,\"columnName\":\"tax_id\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:47:49\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"javaField\":\"taxId\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"updateTime\":\"2023-12-01 15:49:17\",\"usableColumn\":false},{\"capJavaField\":\"UnifiedSocialCreditCode\",\"columnComment\":\"统一社会信用代码\",\"columnId\":243,\"columnName\":\"unified_social_credit_code\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 15:47:49\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 16:26:38', 640);
INSERT INTO `sys_oper_log` VALUES (237, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', NULL, '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_delivery_area,jiayuhua_product_name,jiayuhua_sales_area,jiayuhua_transport_fleet,jiayuhua_port,jiayuhua_shipping_company,jiayuhua_supplier,jiayuhua_supplier_visit_record,jiayuhua_sales_customer,jiayuhua_sales_customer_visit_record,jiayuhua_financing_company,jiayuhua_storage_unit,jiayuhua_port_related_unit,jiayuhua_purchase_financing_agreement\"}', NULL, 0, NULL, '2023-12-01 16:26:52', 720);
INSERT INTO `sys_oper_log` VALUES (238, '运输车队', 2, 'com.ruoyi.basic.controller.TransportFleetController.edit()', 'PUT', 1, 'admin', NULL, '/basic/transport_fleet', '127.0.0.1', '内网IP', '{\"appendix1\":\"/profile/upload/2023/12/01/项目信息_20231201164434A001.txt\",\"area\":\"北方\",\"bankName\":\"锦州银行股份有限公司天桥支行\",\"billingAddress\":\"\",\"billingPhone\":\"\",\"contactNumber\":\"15204150995\",\"contactPerson\":\"张文凯\",\"createBy\":\"管理员\",\"createTime\":\"2023-12-01 08:28:52\",\"fax\":\"\",\"id\":1000000,\"params\":{},\"payeeName\":\"锦州嘉鑫华货物代理有限公司\",\"paymentAccount\":\"410100645305262\",\"receivingEmail\":\"\",\"reconciliationContact\":\"张文凯\",\"reconciliationContactNumber\":\"15204150995\",\"registeredAddress\":\"辽宁省锦州经济技术开发区滨海花园17-31号\",\"registeredCapital\":\"100万\",\"responsible\":1,\"responsibleName\":\"管理员\",\"taxId\":\"91210700MA0TTGTXXP\",\"unifiedSocialCreditCode\":\"91210700MA0TTGTXXP\",\"unitName\":\"锦州嘉鑫华货物代理有限公司\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 16:44:36\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 16:42:16', 48);
INSERT INTO `sys_oper_log` VALUES (239, '港口', 2, 'com.ruoyi.basic.controller.PortController.edit()', 'PUT', 1, 'admin', NULL, '/basic/port', '127.0.0.1', '内网IP', '{\"appendix1\":\"/profile/upload/2023/12/01/工作日志_20231201171111A002.txt\",\"bankName\":\"\",\"billingAddress\":\"\",\"billingPhone\":\"\",\"contactNumber\":\"\",\"contactPerson\":\"\",\"createBy\":\"管理员\",\"createTime\":\"2023-12-01 08:28:52\",\"fax\":\"\",\"id\":1000000,\"params\":{},\"payeeName\":\"\",\"paymentAccount\":\"\",\"portName\":\"锦州港\",\"portType\":\"启运港\",\"receivingEmail\":\"\",\"reconciliationContact\":\"\",\"reconciliationContactNumber\":\"\",\"registeredAddress\":\"\",\"registeredCapital\":\"\",\"responsible\":1,\"responsibleName\":\"管理员\",\"taxId\":\"\",\"unifiedSocialCreditCode\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 17:11:14\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 17:08:54', 35);
INSERT INTO `sys_oper_log` VALUES (240, '采购融资协议', 1, 'com.ruoyi.purchase.controller.PurchaseFinancingAgreementController.add()', 'POST', 1, 'admin', NULL, '/purchase/purchase_financing_agreement', '127.0.0.1', '内网IP', '{\"agreementEndDate\":\"2023-12-22\",\"agreementStartDate\":\"2023-12-06\",\"createBy\":\"admin\",\"createTime\":\"2023-12-01 17:12:53\",\"fee1\":\"2000\",\"fee2\":\"4000\",\"fromNo\":\"456715657646546\",\"id\":1000000,\"interest\":\"3%\",\"orderExpirationTime\":\"2024-01-04\",\"params\":{},\"profit\":\"30%\",\"relatedFinanciers\":1000000,\"relatedFinanciersName\":\"融资公司-测试\",\"rent\":\"6000\",\"storageFee\":\"30000\",\"updateBy\":\"admin\",\"updateTime\":\"2023-12-01 17:12:53\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2023-12-01 17:10:33', 40);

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
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '岗位信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_post
-- ----------------------------
INSERT INTO `sys_post` VALUES (1, 'ceo', '董事长', 1, '0', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_post` VALUES (2, 'se', '项目经理', 2, '0', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_post` VALUES (3, 'hr', '人力资源', 3, '0', 'admin', '2023-11-30 15:52:20', '', NULL, '');
INSERT INTO `sys_post` VALUES (4, 'user', '普通员工', 4, '0', 'admin', '2023-11-30 15:52:20', '', NULL, '');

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
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '超级管理员', 'admin', 1, '1', 1, 1, '0', '0', 'admin', '2023-11-30 15:52:20', '', NULL, '超级管理员');
INSERT INTO `sys_role` VALUES (2, '普通角色', 'common', 2, '2', 1, 1, '0', '0', 'admin', '2023-11-30 15:52:20', 'admin', '2023-11-30 16:03:52', '普通角色');

-- ----------------------------
-- Table structure for sys_role_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_dept`;
CREATE TABLE `sys_role_dept`  (
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  `dept_id` bigint(20) NOT NULL COMMENT '部门ID',
  PRIMARY KEY (`role_id`, `dept_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色和部门关联表' ROW_FORMAT = Dynamic;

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
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色和菜单关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (2, 1);
INSERT INTO `sys_role_menu` VALUES (2, 2);
INSERT INTO `sys_role_menu` VALUES (2, 3);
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
  `dept_id` bigint(20) NULL DEFAULT NULL COMMENT '部门ID',
  `user_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户账号',
  `nick_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户昵称',
  `user_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '00' COMMENT '用户类型（00系统用户）',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户邮箱',
  `phonenumber` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '手机号码',
  `sex` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '用户性别（0男 1女 2未知）',
  `avatar` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '头像地址',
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
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 103, 'admin', '管理员', '00', 'ry@163.com', '15888888888', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2023-12-01 15:17:31', 'admin', '2023-11-30 15:52:19', '', '2023-12-01 15:15:11', '管理员');
INSERT INTO `sys_user` VALUES (2, 105, 'test', '测试', '00', 'ry@qq.com', '15666666666', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2023-11-30 15:52:19', 'admin', '2023-11-30 15:52:19', '', NULL, '测试员');

-- ----------------------------
-- Table structure for sys_user_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_post`;
CREATE TABLE `sys_user_post`  (
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `post_id` bigint(20) NOT NULL COMMENT '岗位ID',
  PRIMARY KEY (`user_id`, `post_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户与岗位关联表' ROW_FORMAT = Dynamic;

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
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户和角色关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1);
INSERT INTO `sys_user_role` VALUES (2, 2);

SET FOREIGN_KEY_CHECKS = 1;
