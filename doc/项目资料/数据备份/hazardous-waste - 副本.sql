/*
 Navicat Premium Data Transfer

 Source Server         : 危废管理-测试
 Source Server Type    : MySQL
 Source Server Version : 50744
 Source Host           : 42.194.139.206:3306
 Source Schema         : hazardous-waste

 Target Server Type    : MySQL
 Target Server Version : 50744
 File Encoding         : 65001

 Date: 28/10/2024 08:56:42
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
) ENGINE = InnoDB AUTO_INCREMENT = 13 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of gen_table
-- ----------------------------
INSERT INTO `gen_table` VALUES (1, 'hw_platform_config', '平台配置表', NULL, NULL, 'HwPlatformConfig', 'crud', 'element-ui', 'com.ruoyi.business.basic', 'basic', 'config', '平台配置', 'hongru', '0', '/', '{}', 'admin', '2024-09-23 18:06:18', '', '2024-09-23 18:06:51', NULL);
INSERT INTO `gen_table` VALUES (7, 'hw_outbound_record', '出库记录表', NULL, NULL, 'OutboundRecord', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'outbound_record', '出库记录', 'hongru', '0', '/', '{}', 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:12', NULL);
INSERT INTO `gen_table` VALUES (8, 'hw_storage', '贮存表', NULL, NULL, 'Storage', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'storage', '贮存', 'hongru', '0', '/', '{}', 'admin', '2024-10-01 05:11:47', '', '2024-10-01 05:14:50', NULL);
INSERT INTO `gen_table` VALUES (9, 'hw_warehouse_record', '入库记录表', NULL, NULL, 'WarehouseRecord', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'warehouse_record', '入库记录', 'hongru', '0', '/', '{}', 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:02', NULL);
INSERT INTO `gen_table` VALUES (11, 'hw_waste_source', '产废源表', NULL, NULL, 'WasteSource', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'waste_source', '产废源', 'hongru', '0', '/', '{}', 'admin', '2024-10-01 05:11:49', '', '2024-10-01 05:15:39', NULL);
INSERT INTO `gen_table` VALUES (12, 'hw_waste', '危废表', NULL, NULL, 'Waste', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'waste', '危废', 'hongru', '0', '/', '{}', 'admin', '2024-10-08 03:01:31', '', '2024-10-08 03:02:12', NULL);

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
) ENGINE = InnoDB AUTO_INCREMENT = 181 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表字段' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------
INSERT INTO `gen_table_column` VALUES (1, 1, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-09-23 18:06:18', '', '2024-10-20 20:56:11');
INSERT INTO `gen_table_column` VALUES (2, 1, 'flag', '平台标识', 'varchar(64)', 'String', 'flag', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-09-23 18:06:18', '', '2024-10-20 20:56:11');
INSERT INTO `gen_table_column` VALUES (3, 1, 'content', '平台配置信息', 'varchar(2048)', 'String', 'content', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'editor', '', 4, 'admin', '2024-09-23 18:06:18', '', '2024-10-20 20:56:11');
INSERT INTO `gen_table_column` VALUES (4, 1, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 6, 'admin', '2024-09-23 18:06:18', '', '2024-10-20 20:56:11');
INSERT INTO `gen_table_column` VALUES (5, 1, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 7, 'admin', '2024-09-23 18:06:18', '', '2024-10-20 20:56:11');
INSERT INTO `gen_table_column` VALUES (6, 1, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 8, 'admin', '2024-09-23 18:06:18', '', '2024-10-20 20:56:11');
INSERT INTO `gen_table_column` VALUES (7, 1, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 9, 'admin', '2024-09-23 18:06:18', '', '2024-10-20 20:56:11');
INSERT INTO `gen_table_column` VALUES (69, 7, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:12');
INSERT INTO `gen_table_column` VALUES (70, 7, 'waste_id', '危废编号', 'bigint(20)', 'Long', 'wasteId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:12');
INSERT INTO `gen_table_column` VALUES (71, 7, 'waste_name', '危废名称', 'varchar(64)', 'String', 'wasteName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:12');
INSERT INTO `gen_table_column` VALUES (72, 7, 'storage_id', '贮存设备编号', 'bigint(20)', 'Long', 'storageId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:12');
INSERT INTO `gen_table_column` VALUES (73, 7, 'storage_name', '贮存设备名称', 'varchar(64)', 'String', 'storageName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:12');
INSERT INTO `gen_table_column` VALUES (74, 7, 'waste_source_id', '产废源编号', 'bigint(20)', 'Long', 'wasteSourceId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:12');
INSERT INTO `gen_table_column` VALUES (75, 7, 'waste_source_name', '产废源名称', 'varchar(64)', 'String', 'wasteSourceName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 8, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:12');
INSERT INTO `gen_table_column` VALUES (76, 7, 'generate_date', '产生时间', 'datetime', 'Date', 'generateDate', '0', '0', '1', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 9, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:13');
INSERT INTO `gen_table_column` VALUES (77, 7, 'print_type', '标签打印配置', 'varchar(64)', 'String', 'printType', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', '', 10, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:13');
INSERT INTO `gen_table_column` VALUES (78, 7, 'type', '入库类型: 0-立即入库;1-稍后入库', 'varchar(64)', 'String', 'type', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', '', 11, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:13');
INSERT INTO `gen_table_column` VALUES (79, 7, 'unit', '单位', 'varchar(64)', 'String', 'unit', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 12, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:13');
INSERT INTO `gen_table_column` VALUES (80, 7, 'weight', '重量', 'double', 'Double', 'weight', '0', '0', '1', '1', '1', '1', '1', 'EQ', NULL, '', 13, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:13');
INSERT INTO `gen_table_column` VALUES (81, 7, 'deal_method', '处置方式', 'varchar(64)', 'String', 'dealMethod', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 14, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:13');
INSERT INTO `gen_table_column` VALUES (82, 7, 'outbound_target', '出库去向信息', 'varchar(2048)', 'String', 'outboundTarget', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 15, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:13');
INSERT INTO `gen_table_column` VALUES (83, 7, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 16, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:13');
INSERT INTO `gen_table_column` VALUES (84, 7, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 17, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:13');
INSERT INTO `gen_table_column` VALUES (85, 7, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 18, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:13');
INSERT INTO `gen_table_column` VALUES (86, 7, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 19, 'admin', '2024-10-01 05:11:47', '', '2024-10-20 10:23:13');
INSERT INTO `gen_table_column` VALUES (87, 8, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-10-01 05:11:48', '', '2024-10-08 13:56:31');
INSERT INTO `gen_table_column` VALUES (89, 8, 'flag', '平台标识', 'varchar(64)', 'String', 'flag', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 15, 'admin', '2024-10-01 05:11:48', '', '2024-10-08 13:56:32');
INSERT INTO `gen_table_column` VALUES (90, 8, 'platform_info', '平台数据', 'varchar(512)', 'String', 'platformInfo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 16, 'admin', '2024-10-01 05:11:48', '', '2024-10-08 13:56:32');
INSERT INTO `gen_table_column` VALUES (91, 8, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 17, 'admin', '2024-10-01 05:11:48', '', '2024-10-08 13:56:32');
INSERT INTO `gen_table_column` VALUES (92, 8, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 18, 'admin', '2024-10-01 05:11:48', '', '2024-10-08 13:56:32');
INSERT INTO `gen_table_column` VALUES (93, 8, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 19, 'admin', '2024-10-01 05:11:48', '', '2024-10-08 13:56:32');
INSERT INTO `gen_table_column` VALUES (94, 8, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 20, 'admin', '2024-10-01 05:11:48', '', '2024-10-08 13:56:32');
INSERT INTO `gen_table_column` VALUES (95, 9, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (96, 9, 'waste_id', '危废编号', 'bigint(20)', 'Long', 'wasteId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (97, 9, 'waste_name', '危废名称', 'varchar(64)', 'String', 'wasteName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (98, 9, 'storage_id', '贮存设备编号', 'bigint(20)', 'Long', 'storageId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (99, 9, 'storage_name', '贮存设备名称', 'varchar(64)', 'String', 'storageName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (100, 9, 'waste_source_id', '产废源编号', 'bigint(20)', 'Long', 'wasteSourceId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (101, 9, 'waste_source_name', '产废源名称', 'varchar(64)', 'String', 'wasteSourceName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (102, 9, 'generate_date', '产生时间', 'datetime', 'Date', 'generateDate', '0', '0', '1', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 8, 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (103, 9, 'print_type', '标签打印配置', 'varchar(64)', 'String', 'printType', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', '', 9, 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (104, 9, 'type', '入库类型: 0-立即入库;1-稍后入库', 'varchar(64)', 'String', 'type', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'select', '', 10, 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (105, 9, 'status', '状态', 'varchar(64)', 'String', 'status', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'radio', '', 11, 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (106, 9, 'unit', '单位', 'varchar(64)', 'String', 'unit', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 12, 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (107, 9, 'weight', '重量', 'double', 'Double', 'weight', '0', '0', '1', '1', '1', '1', '1', 'EQ', NULL, '', 13, 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (108, 9, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 17, 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (109, 9, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 18, 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (110, 9, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 19, 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:03');
INSERT INTO `gen_table_column` VALUES (111, 9, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 20, 'admin', '2024-10-01 05:11:48', '', '2024-10-20 10:23:03');
INSERT INTO `gen_table_column` VALUES (122, 11, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-10-01 05:11:49', '', '2024-10-08 14:14:18');
INSERT INTO `gen_table_column` VALUES (124, 11, 'flag', '平台标识', 'varchar(64)', 'String', 'flag', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 9, 'admin', '2024-10-01 05:11:49', '', '2024-10-08 14:14:19');
INSERT INTO `gen_table_column` VALUES (125, 11, 'platform_info', '平台数据', 'varchar(512)', 'String', 'platformInfo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 10, 'admin', '2024-10-01 05:11:49', '', '2024-10-08 14:14:19');
INSERT INTO `gen_table_column` VALUES (126, 11, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 11, 'admin', '2024-10-01 05:11:49', '', '2024-10-08 14:14:19');
INSERT INTO `gen_table_column` VALUES (127, 11, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 12, 'admin', '2024-10-01 05:11:49', '', '2024-10-08 14:14:19');
INSERT INTO `gen_table_column` VALUES (128, 11, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 13, 'admin', '2024-10-01 05:11:49', '', '2024-10-08 14:14:19');
INSERT INTO `gen_table_column` VALUES (129, 11, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 14, 'admin', '2024-10-01 05:11:49', '', '2024-10-08 14:14:19');
INSERT INTO `gen_table_column` VALUES (130, 1, 'def_flag', '当前使用平台', 'varchar(64)', 'String', 'defFlag', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, '', '2024-10-01 05:18:58', '', '2024-10-20 20:56:11');
INSERT INTO `gen_table_column` VALUES (131, 12, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:26');
INSERT INTO `gen_table_column` VALUES (132, 12, 'name', '名称', 'varchar(128)', 'String', 'name', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:26');
INSERT INTO `gen_table_column` VALUES (133, 12, 'big_no', '大类编码', 'varchar(128)', 'String', 'bigNo', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:26');
INSERT INTO `gen_table_column` VALUES (134, 12, 'little_no', '小类编码', 'varchar(128)', 'String', 'littleNo', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:26');
INSERT INTO `gen_table_column` VALUES (135, 12, 'dangerous', '有害物质名称', 'varchar(128)', 'String', 'dangerous', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:26');
INSERT INTO `gen_table_column` VALUES (136, 12, 'danger_feature', '危险特性', 'varchar(128)', 'String', 'dangerFeature', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:26');
INSERT INTO `gen_table_column` VALUES (137, 12, 'plan_id', '计划id-浙江平台', 'varchar(128)', 'String', 'planId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:26');
INSERT INTO `gen_table_column` VALUES (138, 12, 'ledger_id', '台账汇总id-浙江平台', 'varchar(128)', 'String', 'ledgerId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 9, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:26');
INSERT INTO `gen_table_column` VALUES (139, 12, 'pattern', '物理形态-广东,江西,湖南,安徽平台', 'varchar(128)', 'String', 'pattern', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 10, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:26');
INSERT INTO `gen_table_column` VALUES (140, 12, 'type', '危废类型-江西,湖南,安徽平台', 'varchar(64)', 'String', 'type', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', '', 11, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:26');
INSERT INTO `gen_table_column` VALUES (141, 12, 'unit', '计量单位-江西,湖南,安徽平台', 'varchar(64)', 'String', 'unit', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 12, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:26');
INSERT INTO `gen_table_column` VALUES (142, 12, 'main_components', '主要成分-江西,湖南,安徽平台', 'varchar(64)', 'String', 'mainComponents', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 13, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:26');
INSERT INTO `gen_table_column` VALUES (143, 12, 'danger_situation', '危险情况-江西,湖南,安徽平台', 'varchar(64)', 'String', 'dangerSituation', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 14, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:26');
INSERT INTO `gen_table_column` VALUES (144, 12, 'emergency_measure', '注意事项-江西,湖南,安徽平台', 'varchar(64)', 'String', 'emergencyMeasure', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 15, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:26');
INSERT INTO `gen_table_column` VALUES (145, 12, 'container_type', '容器类型-江西,湖南,安徽平台', 'varchar(64)', 'String', 'containerType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', '', 16, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:26');
INSERT INTO `gen_table_column` VALUES (146, 12, 'container_material', '容器材质-江西,湖南,安徽平台', 'varchar(64)', 'String', 'containerMaterial', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 17, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:26');
INSERT INTO `gen_table_column` VALUES (147, 12, 'container_size', '容器容量-江西,湖南,安徽平台', 'varchar(64)', 'String', 'containerSize', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 18, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:26');
INSERT INTO `gen_table_column` VALUES (148, 12, 'flag', '平台标识', 'varchar(64)', 'String', 'flag', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 19, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:27');
INSERT INTO `gen_table_column` VALUES (149, 12, 'platform_info', '平台数据', 'varchar(2048)', 'String', 'platformInfo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 20, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:27');
INSERT INTO `gen_table_column` VALUES (150, 12, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 21, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:27');
INSERT INTO `gen_table_column` VALUES (151, 12, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 22, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:27');
INSERT INTO `gen_table_column` VALUES (152, 12, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 23, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:27');
INSERT INTO `gen_table_column` VALUES (153, 12, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 24, 'admin', '2024-10-08 03:01:31', '', '2024-10-11 18:47:27');
INSERT INTO `gen_table_column` VALUES (154, 8, 'platform_id', '贮存标识-浙江,江西,湖南,安徽平台', 'varchar(64)', 'String', 'platformId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, '', '2024-10-08 13:56:31', '', NULL);
INSERT INTO `gen_table_column` VALUES (155, 8, 'storageName', '设施名称-广东,浙江,江西,湖南,安徽平台', 'varchar(64)', 'String', 'storageName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, '', '2024-10-08 13:56:31', '', NULL);
INSERT INTO `gen_table_column` VALUES (156, 8, 'storageType', '设施类型-浙江,江西,湖南,安徽平台', 'varchar(64)', 'String', 'storageType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', '', 4, '', '2024-10-08 13:56:31', '', NULL);
INSERT INTO `gen_table_column` VALUES (157, 8, 'personLiable', '负责人-江西,湖南,安徽平台', 'varchar(64)', 'String', 'personLiable', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, '', '2024-10-08 13:56:31', '', NULL);
INSERT INTO `gen_table_column` VALUES (158, 8, 'telephone', '负责人电话-江西,湖南,安徽平台', 'varchar(64)', 'String', 'telephone', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, '', '2024-10-08 13:56:31', '', NULL);
INSERT INTO `gen_table_column` VALUES (159, 8, 'facilityCode', '设施编码-广东,浙江,江西,湖南,安徽平台', 'varchar(64)', 'String', 'facilityCode', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, '', '2024-10-08 13:56:31', '', NULL);
INSERT INTO `gen_table_column` VALUES (160, 8, 'capacity', '贮存能力-江西,湖南,安徽平台', 'varchar(64)', 'String', 'capacity', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, '', '2024-10-08 13:56:31', '', NULL);
INSERT INTO `gen_table_column` VALUES (161, 8, 'capacityUnit', '贮存能力单位-江西,湖南,安徽平台', 'varchar(64)', 'String', 'capacityUnit', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 9, '', '2024-10-08 13:56:31', '', NULL);
INSERT INTO `gen_table_column` VALUES (162, 8, 'size', '设施大小-江西,湖南,安徽平台', 'varchar(64)', 'String', 'size', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 10, '', '2024-10-08 13:56:31', '', NULL);
INSERT INTO `gen_table_column` VALUES (163, 8, 'sizeUnit', '设施大小单位-江西,湖南,安徽平台', 'varchar(64)', 'String', 'sizeUnit', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 11, '', '2024-10-08 13:56:31', '', NULL);
INSERT INTO `gen_table_column` VALUES (164, 8, 'ability', '能力-广东平台', 'varchar(64)', 'String', 'ability', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 12, '', '2024-10-08 13:56:31', '', NULL);
INSERT INTO `gen_table_column` VALUES (165, 8, 'big_deal_method', '处置方式大类-广东平台', 'varchar(64)', 'String', 'bigDealMethod', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 13, '', '2024-10-08 13:56:31', '', NULL);
INSERT INTO `gen_table_column` VALUES (166, 8, 'little_deal_method', '处置方式小类-广东平台', 'varchar(64)', 'String', 'littleDealMethod', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 14, '', '2024-10-08 13:56:32', '', NULL);
INSERT INTO `gen_table_column` VALUES (167, 11, 'platform_id', '产废设施id-浙江,江西,湖南,安徽平台', 'varchar(64)', 'String', 'platformId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, '', '2024-10-08 14:14:18', '', NULL);
INSERT INTO `gen_table_column` VALUES (168, 11, 'facility_name', '产废设施名称-浙江,江西,湖南,安徽平台', 'varchar(64)', 'String', 'facilityName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, '', '2024-10-08 14:14:19', '', NULL);
INSERT INTO `gen_table_column` VALUES (169, 11, 'facility_code', '产废设施编码-浙江,江西,湖南,安徽平台', 'varchar(64)', 'String', 'facilityCode', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, '', '2024-10-08 14:14:19', '', NULL);
INSERT INTO `gen_table_column` VALUES (170, 11, 'capacity', '生产能力-江西,湖南,安徽平台', 'varchar(64)', 'String', 'capacity', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, '', '2024-10-08 14:14:19', '', NULL);
INSERT INTO `gen_table_column` VALUES (171, 11, 'capacity_unit', '计量单位-江西,湖南,安徽平台', 'varchar(64)', 'String', 'capacityUnit', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, '', '2024-10-08 14:14:19', '', NULL);
INSERT INTO `gen_table_column` VALUES (172, 11, 'production', '对应产废环节名称-浙江平台', 'varchar(64)', 'String', 'production', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, '', '2024-10-08 14:14:19', '', NULL);
INSERT INTO `gen_table_column` VALUES (173, 11, 'produce_count', '本年度预计产量-浙江平台', 'varchar(64)', 'String', 'produceCount', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, '', '2024-10-08 14:14:19', '', NULL);
INSERT INTO `gen_table_column` VALUES (174, 9, 'upload_info', '上报信息', 'varchar(512)', 'String', 'uploadInfo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 14, '', '2024-10-11 17:47:51', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (175, 9, 'dept_part_id', '台账部门id-浙江平台', 'varchar(64)', 'String', 'deptPartId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 15, '', '2024-10-11 18:10:59', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (176, 9, 'package_count', '包装数量', 'int(11)', 'Long', 'packageCount', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 16, '', '2024-10-11 18:34:10', '', '2024-10-20 10:23:02');
INSERT INTO `gen_table_column` VALUES (177, 12, 'platform_id', '产废设施id-江西,湖南,安徽平台', 'varchar(64)', 'String', 'platformId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, '', '2024-10-11 18:47:26', '', NULL);
INSERT INTO `gen_table_column` VALUES (178, 7, 'record_id', '入库记录id', 'bigint(20)', 'Long', 'recordId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, '', '2024-10-19 22:06:49', '', '2024-10-20 10:23:12');
INSERT INTO `gen_table_column` VALUES (180, 1, 'user_id', '用户id,逗号分隔', 'varchar(1024)', 'String', 'userId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 2, '', '2024-10-20 20:56:11', '', NULL);

-- ----------------------------
-- Table structure for hw_outbound_record
-- ----------------------------
DROP TABLE IF EXISTS `hw_outbound_record`;
CREATE TABLE `hw_outbound_record`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `record_id` bigint(20) NOT NULL COMMENT '入库记录id',
  `waste_id` bigint(20) NOT NULL COMMENT '危废编号',
  `waste_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '危废名称',
  `storage_id` bigint(20) NOT NULL COMMENT '贮存设备编号',
  `storage_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '贮存设备名称',
  `waste_source_id` bigint(20) NULL DEFAULT NULL COMMENT '产废源编号',
  `waste_source_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产废源名称',
  `generate_date` datetime NOT NULL COMMENT '产生时间',
  `print_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标签打印配置',
  `type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '入库类型: 0-立即入库;1-稍后入库',
  `unit` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '单位',
  `weight` double NOT NULL COMMENT '重量',
  `deal_method` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '处置方式',
  `outbound_target` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '出库去向信息',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '出库记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of hw_outbound_record
-- ----------------------------
INSERT INTO `hw_outbound_record` VALUES (1, 1, 8, '含油污泥', 3, '危废仓', 1, '-', '2024-10-19 00:00:00', NULL, NULL, 'KG', 10, NULL, '', 'admin', '2024-10-19 23:54:55', 'admin', '2024-10-19 23:54:55');
INSERT INTO `hw_outbound_record` VALUES (2, 2, 8, '含油污泥', 3, '危废仓', 1, '-', '2024-10-19 00:00:00', NULL, NULL, 'KG', 10, NULL, '', 'admin', '2024-10-19 23:54:55', 'admin', '2024-10-19 23:54:55');
INSERT INTO `hw_outbound_record` VALUES (3, 1, 8, '含油污泥', 3, '危废仓', 1, '-', '2024-10-19 00:00:00', NULL, NULL, 'KG', 10, NULL, '', 'admin', '2024-10-19 23:55:32', 'admin', '2024-10-19 23:55:32');

-- ----------------------------
-- Table structure for hw_platform_config
-- ----------------------------
DROP TABLE IF EXISTS `hw_platform_config`;
CREATE TABLE `hw_platform_config`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `user_id` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户id,逗号分隔',
  `flag` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '平台标识',
  `content` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '平台配置信息',
  `def_flag` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '当前使用平台',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '平台配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of hw_platform_config
-- ----------------------------
INSERT INTO `hw_platform_config` VALUES (1, NULL, '浙江', '{\"tpOpenId\":\"gm1504c49ukaoo2a19adut0vxyspe91s\",\"tpwUserName\":\"BYDYZB\",\"bciOpenId\":\"7lg6ibjwe7c7omvjk1aytab8fkg6gyzg\",\"bciName\":\"绍兴弗迪电池有限公司\"}', '0', '', NULL, 'admin', '2024-10-12 18:51:38');
INSERT INTO `hw_platform_config` VALUES (2, NULL, '江西', '{\r\n  \"token\": \"f6f704ca81ec49ecb776c789b0ed7b3d\",\r\n  \"entId\": \"bafac35184b140a28acbf5a518c71d0c\"\r\n}', '0', '', NULL, '', NULL);
INSERT INTO `hw_platform_config` VALUES (3, NULL, '湖南', '{\r\n  \"token\": \"0d953368b19b43388a49d4951db38427\",\r\n  \"entId\": \"7046e29d2f1549129a9328fef3b70f6a\"\r\n}', '0', '', NULL, '', NULL);
INSERT INTO `hw_platform_config` VALUES (4, NULL, '安徽', '{\r\n  \"token\": \"cfaaa4c2dda347f4868d4f755b493e75\",\r\n  \"entId\": \"ff17c08183c64895a6a0e61f143e91d5\"\r\n}\r\n', '0', '', NULL, '', NULL);
INSERT INTO `hw_platform_config` VALUES (5, NULL, '广东', '{\r\n  \"token\": \"fde10c82a361fafdc9f6ee74ca77bbdb\",\r\n  \"key\": \"SWZ00002\"\r\n}', '1', '', NULL, '', NULL);

-- ----------------------------
-- Table structure for hw_storage
-- ----------------------------
DROP TABLE IF EXISTS `hw_storage`;
CREATE TABLE `hw_storage`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `platform_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '贮存标识-浙江,江西,湖南,安徽平台',
  `storageName` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设施名称-广东,浙江,江西,湖南,安徽平台',
  `storageType` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设施类型-浙江,江西,湖南,安徽平台',
  `personLiable` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '负责人-江西,湖南,安徽平台',
  `telephone` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '负责人电话-江西,湖南,安徽平台',
  `facilityCode` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设施编码-广东,浙江,江西,湖南,安徽平台',
  `capacity` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '贮存能力-江西,湖南,安徽平台',
  `capacityUnit` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '贮存能力单位-江西,湖南,安徽平台',
  `size` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设施大小-江西,湖南,安徽平台',
  `sizeUnit` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设施大小单位-江西,湖南,安徽平台',
  `ability` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '能力-广东平台',
  `big_deal_method` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '处置方式大类-广东平台',
  `little_deal_method` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '处置方式小类-广东平台',
  `flag` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '平台标识',
  `platform_info` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '平台数据',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '贮存表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of hw_storage
-- ----------------------------
INSERT INTO `hw_storage` VALUES (3, '', '危废仓', '', '', '', 'TS001', '', '', '', '', '700', '', '', '广东', '{\"scssmc\":\"危废仓\",\"scssbh\":\"TS001\",\"scnl\":\"700\"}', '', NULL, '', NULL);

-- ----------------------------
-- Table structure for hw_warehouse_record
-- ----------------------------
DROP TABLE IF EXISTS `hw_warehouse_record`;
CREATE TABLE `hw_warehouse_record`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `waste_id` bigint(20) NOT NULL COMMENT '危废编号',
  `waste_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '危废名称',
  `storage_id` bigint(20) NOT NULL COMMENT '贮存设备编号',
  `storage_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '贮存设备名称',
  `waste_source_id` bigint(20) NOT NULL COMMENT '产废源编号',
  `waste_source_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产废源名称',
  `generate_date` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '产生时间',
  `print_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '标签打印配置',
  `type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '入库类型: 0-立即入库;1-稍后入库',
  `status` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '状态',
  `unit` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '单位',
  `weight` double NOT NULL COMMENT '重量',
  `upload_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '上报信息',
  `dept_part_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '台账部门id-浙江平台',
  `package_count` int(11) NULL DEFAULT 0 COMMENT '包装数量',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '入库记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of hw_warehouse_record
-- ----------------------------
INSERT INTO `hw_warehouse_record` VALUES (1, 8, '含油污泥', 3, '危废仓', 1, '-', '2024-10-19 00:00:00', '1', '0', '1', 'KG', 10, NULL, NULL, 0, 'admin', '2024-10-19 14:08:46', 'admin', '2024-10-19 14:08:46');
INSERT INTO `hw_warehouse_record` VALUES (2, 8, '含油污泥', 3, '危废仓', 1, '-', '2024-10-19 00:00:00', '1', '0', '1', 'KG', 10, NULL, NULL, 0, 'admin', '2024-10-19 14:09:28', 'admin', '2024-10-19 14:09:28');
INSERT INTO `hw_warehouse_record` VALUES (3, 8, '含油污泥', 3, '危废仓', 1, '-', '2024-10-19 00:00:00', '1', '0', '1', 'KG', 10, NULL, NULL, 0, 'admin', '2024-10-19 14:09:43', 'admin', '2024-10-19 14:09:43');
INSERT INTO `hw_warehouse_record` VALUES (4, 8, '含油污泥', 3, '危废仓', 1, '-', '2024-10-19 00:00:00', '1', '0', '1', 'KG', 10, NULL, NULL, 0, 'admin', '2024-10-19 14:09:58', 'admin', '2024-10-19 14:09:58');
INSERT INTO `hw_warehouse_record` VALUES (5, 8, '含油污泥', 3, '危废仓', 1, '-', '2024-10-19 00:00:00', '1', '0', '1', 'KG', 10, NULL, NULL, 0, 'admin', '2024-10-19 14:12:29', 'admin', '2024-10-19 14:12:29');
INSERT INTO `hw_warehouse_record` VALUES (6, 8, '含油污泥', 3, '危废仓', 1, '-', '2024-10-19 00:00:00', '1', '0', '1', 'KG', 10, NULL, NULL, 0, 'admin', '2024-10-19 14:21:30', 'admin', '2024-10-19 14:21:30');
INSERT INTO `hw_warehouse_record` VALUES (7, 8, '含油污泥', 3, '危废仓', 1, '-', '2024-10-19 00:00:00', '1', '0', '1', 'KG', 10, NULL, NULL, 0, 'admin', '2024-10-19 14:21:35', 'admin', '2024-10-19 19:27:32');
INSERT INTO `hw_warehouse_record` VALUES (8, 8, '含油污泥', 3, '危废仓', 1, '-', '2024-10-19 16:26:14', '1', '0', '1', 'KG', 10, NULL, NULL, 0, 'admin', '2024-10-19 16:26:14', 'admin', '2024-10-19 16:26:14');
INSERT INTO `hw_warehouse_record` VALUES (9, 8, '含油污泥', 3, '危废仓', 1, '-', '2024-10-19 16:26:16', '1', '0', '1', 'KG', 10, NULL, NULL, 0, 'admin', '2024-10-19 16:26:17', 'admin', '2024-10-19 19:27:32');
INSERT INTO `hw_warehouse_record` VALUES (10, 9, '含油废液', 3, '危废仓', 1, '-', '2024-10-19 00:00:00', '1', '0', '0', 'KG', 12, NULL, NULL, 0, 'admin', '2024-10-19 16:26:36', 'admin', '2024-10-19 21:05:10');
INSERT INTO `hw_warehouse_record` VALUES (11, 10, '废矿物油', 3, '危废仓', 1, '-', '2024-10-19 18:08:55', '0', '0', '0', 'KG', 10, NULL, NULL, 0, 'admin', '2024-10-19 18:08:55', 'admin', '2024-10-19 21:05:00');
INSERT INTO `hw_warehouse_record` VALUES (12, 17, '废有机溶剂', 3, '危废仓', 1, '-', '2024-10-20 09:53:46', '0', '0', '1', 'KG', 10, NULL, NULL, 0, 'admin', '2024-10-20 09:53:47', 'admin', '2024-10-20 09:53:47');
INSERT INTO `hw_warehouse_record` VALUES (13, 9, '含油废液', 3, '危废仓', 1, '-', '2024-10-20 10:09:40', '0', '0', '1', 'KG', 10, NULL, NULL, 0, 'admin', '2024-10-20 10:09:40', 'admin', '2024-10-20 10:14:38');
INSERT INTO `hw_warehouse_record` VALUES (14, 8, '含油污泥', 3, '危废仓', 1, '-', '2024-10-20 10:15:33', '0', '0', '1', 'KG', 10, NULL, NULL, 0, 'admin', '2024-10-20 10:15:34', 'admin', '2024-10-20 10:16:46');
INSERT INTO `hw_warehouse_record` VALUES (15, 13, '清池污泥', 3, '危废仓', 1, '-', '2024-10-20 10:15:50', '0', '0', '0', 'KG', 12, NULL, NULL, 0, 'admin', '2024-10-20 10:15:51', 'admin', '2024-10-20 10:17:30');

-- ----------------------------
-- Table structure for hw_waste
-- ----------------------------
DROP TABLE IF EXISTS `hw_waste`;
CREATE TABLE `hw_waste`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `platform_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '产废设施id-江西,湖南,安徽平台',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '名称',
  `big_no` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '大类编码',
  `little_no` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '小类编码',
  `dangerous` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '有害物质名称',
  `danger_feature` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '危险特性',
  `plan_id` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '计划id-浙江平台',
  `ledger_id` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '台账汇总id-浙江平台',
  `pattern` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '物理形态-广东,江西,湖南,安徽平台',
  `type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '危废类型-江西,湖南,安徽平台',
  `unit` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '计量单位-江西,湖南,安徽平台',
  `main_components` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '主要成分-江西,湖南,安徽平台',
  `danger_situation` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '危险情况-江西,湖南,安徽平台',
  `emergency_measure` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '注意事项-江西,湖南,安徽平台',
  `container_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '容器类型-江西,湖南,安徽平台',
  `container_material` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '容器材质-江西,湖南,安徽平台',
  `container_size` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '容器容量-江西,湖南,安徽平台',
  `flag` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '平台标识',
  `platform_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '平台数据',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 122 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '危废表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of hw_waste
-- ----------------------------
INSERT INTO `hw_waste` VALUES (8, '', '含油污泥', 'HW08', '251-003-08', '石油炼制过程中含油废水隔油、气浮、沉淀等处理过程中产生的浮油、浮渣和污泥（不包括废水生化处理污泥）', '毒性', '', '', '半固态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"半固态\",\"fwxxmc\":\"含油污泥\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"石油炼制过程中含油废水隔油、气浮、沉淀等处理过程中产生的浮油、浮渣和污泥（不包括废水生化处理污泥）\",\"fwxldm\":\"251-003-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (9, '', '含油废液', 'HW08', '900-249-08', '其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物', '毒性,易燃性', '', '', '液态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"含油废液\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物\",\"fwxldm\":\"900-249-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (10, '', '废矿物油', 'HW08', '900-249-08', '其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物', '毒性,易燃性', '', '', '液态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废矿物油\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物\",\"fwxldm\":\"900-249-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (11, '', '废切削液', 'HW09', '900-006-09', '使用切削油或切削液进行机械加工过程中产生的油/水、烃/水混合物或乳化液', '毒性', '', '', '液态', '油/水、烃/水混合物或乳化液', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废切削液\",\"year\":\"2024\",\"fwdlmc\":\"油/水、烃/水混合物或乳化液\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW09\",\"fwxlmc\":\"使用切削油或切削液进行机械加工过程中产生的油/水、烃/水混合物或乳化液\",\"fwxldm\":\"900-006-09\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (12, '', '废水处理污泥', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '固态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废水处理污泥\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (13, '', '清池污泥', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '固态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"清池污泥\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (14, '', '酸洗废水', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '液态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"酸洗废水\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (15, '', '废灯管', 'HW29', '900-023-29', '生产、销售及使用过程中产生的废含汞荧光灯管及其他废含汞电光源，及废弃含汞电光源处理处置过程中产生的废荧光粉、废活性炭和废水处理污泥', '毒性', '', '', '固态', '含汞废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废灯管\",\"year\":\"2024\",\"fwdlmc\":\"含汞废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW29\",\"fwxlmc\":\"生产、销售及使用过程中产生的废含汞荧光灯管及其他废含汞电光源，及废弃含汞电光源处理处置过程中产生的废荧光粉、废活性炭和废水处理污泥\",\"fwxldm\":\"900-023-29\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (16, '', '废含油杂物', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废含油杂物\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (17, '', '废有机溶剂', 'HW06', '900-404-06', '工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的其他列入《危险化学品目录》的有机溶剂，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂', '毒性,易燃性,反应性', '', '', '液态', '废有机溶剂与含有机溶剂废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废有机溶剂\",\"year\":\"2024\",\"fwdlmc\":\"废有机溶剂与含有机溶剂废物\",\"fwtx\":\"毒性,易燃性,反应性\",\"fwdldm\":\"HW06\",\"fwxlmc\":\"工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的其他列入《危险化学品目录》的有机溶剂，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂\",\"fwxldm\":\"900-404-06\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (18, '', '废油漆渣', 'HW12', '900-252-12', '使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物', '毒性,易燃性', '', '', '固态', '染料、涂料废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废油漆渣\",\"year\":\"2024\",\"fwdlmc\":\"染料、涂料废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW12\",\"fwxlmc\":\"使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物\",\"fwxldm\":\"900-252-12\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (19, '', '报废油漆', 'HW12', '900-252-12', '使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物', '毒性,易燃性', '', '', '半固态', '染料、涂料废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"半固态\",\"fwxxmc\":\"报废油漆\",\"year\":\"2024\",\"fwdlmc\":\"染料、涂料废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW12\",\"fwxlmc\":\"使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物\",\"fwxldm\":\"900-252-12\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (20, '', '废过滤棉', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废过滤棉\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (21, '', '废包装桶', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废包装桶\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (22, '', '废活性炭', 'HW49', '900-039-49', '烟气、VOCs治理过程（不包括餐饮行业油烟治理过程）产生的废活性炭，化学原料和化学制品脱色（不包括有机合成食品添加剂脱色）、除杂、净化过程产生的废活性炭（不包括900-405-06、772-005-18、261-053-29、265-002-29、384-003-29、387-001-29类废物）', '毒性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废活性炭\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"烟气、VOCs治理过程（不包括餐饮行业油烟治理过程）产生的废活性炭，化学原料和化学制品脱色（不包括有机合成食品添加剂脱色）、除杂、净化过程产生的废活性炭（不包括900-405-06、772-005-18、261-053-29、265-002-29、384-003-29、387-001-29类废物）\",\"fwxldm\":\"900-039-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (23, '', '废油漆空桶', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废油漆空桶\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (24, '', '废沾染物', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废沾染物\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (25, '', '废有机溶剂（废洗枪水）', 'HW06', '900-402-06', '工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的有机溶剂，包括苯、苯乙烯、丁醇、丙酮、正己烷、甲苯、邻二甲苯、间二甲苯、对二甲苯、1,2,4-三甲苯、乙苯、乙醇、异丙醇、乙醚、丙醚、乙酸甲酯、乙酸乙酯、乙酸丁酯、丙酸丁酯、苯酚，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂', '毒性,易燃性,反应性', '', '', '液态', '废有机溶剂与含有机溶剂废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废有机溶剂（废洗枪水）\",\"year\":\"2024\",\"fwdlmc\":\"废有机溶剂与含有机溶剂废物\",\"fwtx\":\"毒性,易燃性,反应性\",\"fwdldm\":\"HW06\",\"fwxlmc\":\"工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的有机溶剂，包括苯、苯乙烯、丁醇、丙酮、正己烷、甲苯、邻二甲苯、间二甲苯、对二甲苯、1,2,4-三甲苯、乙苯、乙醇、异丙醇、乙醚、丙醚、乙酸甲酯、乙酸乙酯、乙酸丁酯、丙酸丁酯、苯酚，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂\",\"fwxldm\":\"900-402-06\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (26, '', '报废化学品', 'HW49', '900-047-49', '生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等', '毒性,腐蚀性,易燃性,反应性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"报废化学品\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,腐蚀性,易燃性,反应性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等\",\"fwxldm\":\"900-047-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (27, '', '含油污泥', 'HW08', '251-003-08', '石油炼制过程中含油废水隔油、气浮、沉淀等处理过程中产生的浮油、浮渣和污泥（不包括废水生化处理污泥）', '毒性', '', '', '半固态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"半固态\",\"fwxxmc\":\"含油污泥\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"石油炼制过程中含油废水隔油、气浮、沉淀等处理过程中产生的浮油、浮渣和污泥（不包括废水生化处理污泥）\",\"fwxldm\":\"251-003-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (28, '', '含油废液', 'HW08', '900-249-08', '其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物', '毒性,易燃性', '', '', '液态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"含油废液\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物\",\"fwxldm\":\"900-249-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (29, '', '废矿物油', 'HW08', '900-249-08', '其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物', '毒性,易燃性', '', '', '液态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废矿物油\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物\",\"fwxldm\":\"900-249-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (30, '', '废切削液', 'HW09', '900-006-09', '使用切削油或切削液进行机械加工过程中产生的油/水、烃/水混合物或乳化液', '毒性', '', '', '液态', '油/水、烃/水混合物或乳化液', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废切削液\",\"year\":\"2024\",\"fwdlmc\":\"油/水、烃/水混合物或乳化液\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW09\",\"fwxlmc\":\"使用切削油或切削液进行机械加工过程中产生的油/水、烃/水混合物或乳化液\",\"fwxldm\":\"900-006-09\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (31, '', '废水处理污泥', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '固态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废水处理污泥\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (32, '', '清池污泥', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '固态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"清池污泥\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (33, '', '酸洗废水', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '液态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"酸洗废水\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (34, '', '废灯管', 'HW29', '900-023-29', '生产、销售及使用过程中产生的废含汞荧光灯管及其他废含汞电光源，及废弃含汞电光源处理处置过程中产生的废荧光粉、废活性炭和废水处理污泥', '毒性', '', '', '固态', '含汞废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废灯管\",\"year\":\"2024\",\"fwdlmc\":\"含汞废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW29\",\"fwxlmc\":\"生产、销售及使用过程中产生的废含汞荧光灯管及其他废含汞电光源，及废弃含汞电光源处理处置过程中产生的废荧光粉、废活性炭和废水处理污泥\",\"fwxldm\":\"900-023-29\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (35, '', '废含油杂物', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废含油杂物\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (36, '', '废有机溶剂', 'HW06', '900-404-06', '工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的其他列入《危险化学品目录》的有机溶剂，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂', '毒性,易燃性,反应性', '', '', '液态', '废有机溶剂与含有机溶剂废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废有机溶剂\",\"year\":\"2024\",\"fwdlmc\":\"废有机溶剂与含有机溶剂废物\",\"fwtx\":\"毒性,易燃性,反应性\",\"fwdldm\":\"HW06\",\"fwxlmc\":\"工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的其他列入《危险化学品目录》的有机溶剂，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂\",\"fwxldm\":\"900-404-06\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (37, '', '废油漆渣', 'HW12', '900-252-12', '使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物', '毒性,易燃性', '', '', '固态', '染料、涂料废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废油漆渣\",\"year\":\"2024\",\"fwdlmc\":\"染料、涂料废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW12\",\"fwxlmc\":\"使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物\",\"fwxldm\":\"900-252-12\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (38, '', '报废油漆', 'HW12', '900-252-12', '使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物', '毒性,易燃性', '', '', '半固态', '染料、涂料废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"半固态\",\"fwxxmc\":\"报废油漆\",\"year\":\"2024\",\"fwdlmc\":\"染料、涂料废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW12\",\"fwxlmc\":\"使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物\",\"fwxldm\":\"900-252-12\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (39, '', '废过滤棉', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废过滤棉\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (40, '', '废包装桶', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废包装桶\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (41, '', '废活性炭', 'HW49', '900-039-49', '烟气、VOCs治理过程（不包括餐饮行业油烟治理过程）产生的废活性炭，化学原料和化学制品脱色（不包括有机合成食品添加剂脱色）、除杂、净化过程产生的废活性炭（不包括900-405-06、772-005-18、261-053-29、265-002-29、384-003-29、387-001-29类废物）', '毒性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废活性炭\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"烟气、VOCs治理过程（不包括餐饮行业油烟治理过程）产生的废活性炭，化学原料和化学制品脱色（不包括有机合成食品添加剂脱色）、除杂、净化过程产生的废活性炭（不包括900-405-06、772-005-18、261-053-29、265-002-29、384-003-29、387-001-29类废物）\",\"fwxldm\":\"900-039-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (42, '', '废油漆空桶', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废油漆空桶\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (43, '', '废沾染物', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废沾染物\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (44, '', '废有机溶剂（废洗枪水）', 'HW06', '900-402-06', '工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的有机溶剂，包括苯、苯乙烯、丁醇、丙酮、正己烷、甲苯、邻二甲苯、间二甲苯、对二甲苯、1,2,4-三甲苯、乙苯、乙醇、异丙醇、乙醚、丙醚、乙酸甲酯、乙酸乙酯、乙酸丁酯、丙酸丁酯、苯酚，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂', '毒性,易燃性,反应性', '', '', '液态', '废有机溶剂与含有机溶剂废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废有机溶剂（废洗枪水）\",\"year\":\"2024\",\"fwdlmc\":\"废有机溶剂与含有机溶剂废物\",\"fwtx\":\"毒性,易燃性,反应性\",\"fwdldm\":\"HW06\",\"fwxlmc\":\"工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的有机溶剂，包括苯、苯乙烯、丁醇、丙酮、正己烷、甲苯、邻二甲苯、间二甲苯、对二甲苯、1,2,4-三甲苯、乙苯、乙醇、异丙醇、乙醚、丙醚、乙酸甲酯、乙酸乙酯、乙酸丁酯、丙酸丁酯、苯酚，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂\",\"fwxldm\":\"900-402-06\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (45, '', '报废化学品', 'HW49', '900-047-49', '生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等', '毒性,腐蚀性,易燃性,反应性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"报废化学品\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,腐蚀性,易燃性,反应性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等\",\"fwxldm\":\"900-047-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (46, '', '含油污泥', 'HW08', '251-003-08', '石油炼制过程中含油废水隔油、气浮、沉淀等处理过程中产生的浮油、浮渣和污泥（不包括废水生化处理污泥）', '毒性', '', '', '半固态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"半固态\",\"fwxxmc\":\"含油污泥\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"石油炼制过程中含油废水隔油、气浮、沉淀等处理过程中产生的浮油、浮渣和污泥（不包括废水生化处理污泥）\",\"fwxldm\":\"251-003-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (47, '', '含油废液', 'HW08', '900-249-08', '其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物', '毒性,易燃性', '', '', '液态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"含油废液\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物\",\"fwxldm\":\"900-249-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (48, '', '废矿物油', 'HW08', '900-249-08', '其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物', '毒性,易燃性', '', '', '液态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废矿物油\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物\",\"fwxldm\":\"900-249-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (49, '', '废切削液', 'HW09', '900-006-09', '使用切削油或切削液进行机械加工过程中产生的油/水、烃/水混合物或乳化液', '毒性', '', '', '液态', '油/水、烃/水混合物或乳化液', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废切削液\",\"year\":\"2024\",\"fwdlmc\":\"油/水、烃/水混合物或乳化液\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW09\",\"fwxlmc\":\"使用切削油或切削液进行机械加工过程中产生的油/水、烃/水混合物或乳化液\",\"fwxldm\":\"900-006-09\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (50, '', '废水处理污泥', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '固态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废水处理污泥\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (51, '', '清池污泥', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '固态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"清池污泥\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (52, '', '酸洗废水', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '液态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"酸洗废水\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (53, '', '废灯管', 'HW29', '900-023-29', '生产、销售及使用过程中产生的废含汞荧光灯管及其他废含汞电光源，及废弃含汞电光源处理处置过程中产生的废荧光粉、废活性炭和废水处理污泥', '毒性', '', '', '固态', '含汞废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废灯管\",\"year\":\"2024\",\"fwdlmc\":\"含汞废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW29\",\"fwxlmc\":\"生产、销售及使用过程中产生的废含汞荧光灯管及其他废含汞电光源，及废弃含汞电光源处理处置过程中产生的废荧光粉、废活性炭和废水处理污泥\",\"fwxldm\":\"900-023-29\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (54, '', '废含油杂物', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废含油杂物\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (55, '', '废有机溶剂', 'HW06', '900-404-06', '工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的其他列入《危险化学品目录》的有机溶剂，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂', '毒性,易燃性,反应性', '', '', '液态', '废有机溶剂与含有机溶剂废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废有机溶剂\",\"year\":\"2024\",\"fwdlmc\":\"废有机溶剂与含有机溶剂废物\",\"fwtx\":\"毒性,易燃性,反应性\",\"fwdldm\":\"HW06\",\"fwxlmc\":\"工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的其他列入《危险化学品目录》的有机溶剂，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂\",\"fwxldm\":\"900-404-06\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (56, '', '废油漆渣', 'HW12', '900-252-12', '使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物', '毒性,易燃性', '', '', '固态', '染料、涂料废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废油漆渣\",\"year\":\"2024\",\"fwdlmc\":\"染料、涂料废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW12\",\"fwxlmc\":\"使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物\",\"fwxldm\":\"900-252-12\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (57, '', '报废油漆', 'HW12', '900-252-12', '使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物', '毒性,易燃性', '', '', '半固态', '染料、涂料废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"半固态\",\"fwxxmc\":\"报废油漆\",\"year\":\"2024\",\"fwdlmc\":\"染料、涂料废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW12\",\"fwxlmc\":\"使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物\",\"fwxldm\":\"900-252-12\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (58, '', '废过滤棉', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废过滤棉\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (59, '', '废包装桶', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废包装桶\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (60, '', '废活性炭', 'HW49', '900-039-49', '烟气、VOCs治理过程（不包括餐饮行业油烟治理过程）产生的废活性炭，化学原料和化学制品脱色（不包括有机合成食品添加剂脱色）、除杂、净化过程产生的废活性炭（不包括900-405-06、772-005-18、261-053-29、265-002-29、384-003-29、387-001-29类废物）', '毒性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废活性炭\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"烟气、VOCs治理过程（不包括餐饮行业油烟治理过程）产生的废活性炭，化学原料和化学制品脱色（不包括有机合成食品添加剂脱色）、除杂、净化过程产生的废活性炭（不包括900-405-06、772-005-18、261-053-29、265-002-29、384-003-29、387-001-29类废物）\",\"fwxldm\":\"900-039-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (61, '', '废油漆空桶', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废油漆空桶\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (62, '', '废沾染物', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废沾染物\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (63, '', '废有机溶剂（废洗枪水）', 'HW06', '900-402-06', '工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的有机溶剂，包括苯、苯乙烯、丁醇、丙酮、正己烷、甲苯、邻二甲苯、间二甲苯、对二甲苯、1,2,4-三甲苯、乙苯、乙醇、异丙醇、乙醚、丙醚、乙酸甲酯、乙酸乙酯、乙酸丁酯、丙酸丁酯、苯酚，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂', '毒性,易燃性,反应性', '', '', '液态', '废有机溶剂与含有机溶剂废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废有机溶剂（废洗枪水）\",\"year\":\"2024\",\"fwdlmc\":\"废有机溶剂与含有机溶剂废物\",\"fwtx\":\"毒性,易燃性,反应性\",\"fwdldm\":\"HW06\",\"fwxlmc\":\"工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的有机溶剂，包括苯、苯乙烯、丁醇、丙酮、正己烷、甲苯、邻二甲苯、间二甲苯、对二甲苯、1,2,4-三甲苯、乙苯、乙醇、异丙醇、乙醚、丙醚、乙酸甲酯、乙酸乙酯、乙酸丁酯、丙酸丁酯、苯酚，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂\",\"fwxldm\":\"900-402-06\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (64, '', '报废化学品', 'HW49', '900-047-49', '生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等', '毒性,腐蚀性,易燃性,反应性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"报废化学品\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,腐蚀性,易燃性,反应性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等\",\"fwxldm\":\"900-047-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (65, '', '含油污泥', 'HW08', '251-003-08', '石油炼制过程中含油废水隔油、气浮、沉淀等处理过程中产生的浮油、浮渣和污泥（不包括废水生化处理污泥）', '毒性', '', '', '半固态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"半固态\",\"fwxxmc\":\"含油污泥\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"石油炼制过程中含油废水隔油、气浮、沉淀等处理过程中产生的浮油、浮渣和污泥（不包括废水生化处理污泥）\",\"fwxldm\":\"251-003-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (66, '', '含油废液', 'HW08', '900-249-08', '其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物', '毒性,易燃性', '', '', '液态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"含油废液\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物\",\"fwxldm\":\"900-249-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (67, '', '废矿物油', 'HW08', '900-249-08', '其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物', '毒性,易燃性', '', '', '液态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废矿物油\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物\",\"fwxldm\":\"900-249-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (68, '', '废切削液', 'HW09', '900-006-09', '使用切削油或切削液进行机械加工过程中产生的油/水、烃/水混合物或乳化液', '毒性', '', '', '液态', '油/水、烃/水混合物或乳化液', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废切削液\",\"year\":\"2024\",\"fwdlmc\":\"油/水、烃/水混合物或乳化液\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW09\",\"fwxlmc\":\"使用切削油或切削液进行机械加工过程中产生的油/水、烃/水混合物或乳化液\",\"fwxldm\":\"900-006-09\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (69, '', '废水处理污泥', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '固态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废水处理污泥\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (70, '', '清池污泥', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '固态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"清池污泥\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (71, '', '酸洗废水', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '液态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"酸洗废水\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (72, '', '废灯管', 'HW29', '900-023-29', '生产、销售及使用过程中产生的废含汞荧光灯管及其他废含汞电光源，及废弃含汞电光源处理处置过程中产生的废荧光粉、废活性炭和废水处理污泥', '毒性', '', '', '固态', '含汞废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废灯管\",\"year\":\"2024\",\"fwdlmc\":\"含汞废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW29\",\"fwxlmc\":\"生产、销售及使用过程中产生的废含汞荧光灯管及其他废含汞电光源，及废弃含汞电光源处理处置过程中产生的废荧光粉、废活性炭和废水处理污泥\",\"fwxldm\":\"900-023-29\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (73, '', '废含油杂物', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废含油杂物\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (74, '', '废有机溶剂', 'HW06', '900-404-06', '工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的其他列入《危险化学品目录》的有机溶剂，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂', '毒性,易燃性,反应性', '', '', '液态', '废有机溶剂与含有机溶剂废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废有机溶剂\",\"year\":\"2024\",\"fwdlmc\":\"废有机溶剂与含有机溶剂废物\",\"fwtx\":\"毒性,易燃性,反应性\",\"fwdldm\":\"HW06\",\"fwxlmc\":\"工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的其他列入《危险化学品目录》的有机溶剂，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂\",\"fwxldm\":\"900-404-06\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (75, '', '废油漆渣', 'HW12', '900-252-12', '使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物', '毒性,易燃性', '', '', '固态', '染料、涂料废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废油漆渣\",\"year\":\"2024\",\"fwdlmc\":\"染料、涂料废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW12\",\"fwxlmc\":\"使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物\",\"fwxldm\":\"900-252-12\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (76, '', '报废油漆', 'HW12', '900-252-12', '使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物', '毒性,易燃性', '', '', '半固态', '染料、涂料废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"半固态\",\"fwxxmc\":\"报废油漆\",\"year\":\"2024\",\"fwdlmc\":\"染料、涂料废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW12\",\"fwxlmc\":\"使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物\",\"fwxldm\":\"900-252-12\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (77, '', '废过滤棉', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废过滤棉\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (78, '', '废包装桶', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废包装桶\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (79, '', '废活性炭', 'HW49', '900-039-49', '烟气、VOCs治理过程（不包括餐饮行业油烟治理过程）产生的废活性炭，化学原料和化学制品脱色（不包括有机合成食品添加剂脱色）、除杂、净化过程产生的废活性炭（不包括900-405-06、772-005-18、261-053-29、265-002-29、384-003-29、387-001-29类废物）', '毒性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废活性炭\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"烟气、VOCs治理过程（不包括餐饮行业油烟治理过程）产生的废活性炭，化学原料和化学制品脱色（不包括有机合成食品添加剂脱色）、除杂、净化过程产生的废活性炭（不包括900-405-06、772-005-18、261-053-29、265-002-29、384-003-29、387-001-29类废物）\",\"fwxldm\":\"900-039-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (80, '', '废油漆空桶', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废油漆空桶\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (81, '', '废沾染物', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废沾染物\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (82, '', '废有机溶剂（废洗枪水）', 'HW06', '900-402-06', '工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的有机溶剂，包括苯、苯乙烯、丁醇、丙酮、正己烷、甲苯、邻二甲苯、间二甲苯、对二甲苯、1,2,4-三甲苯、乙苯、乙醇、异丙醇、乙醚、丙醚、乙酸甲酯、乙酸乙酯、乙酸丁酯、丙酸丁酯、苯酚，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂', '毒性,易燃性,反应性', '', '', '液态', '废有机溶剂与含有机溶剂废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废有机溶剂（废洗枪水）\",\"year\":\"2024\",\"fwdlmc\":\"废有机溶剂与含有机溶剂废物\",\"fwtx\":\"毒性,易燃性,反应性\",\"fwdldm\":\"HW06\",\"fwxlmc\":\"工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的有机溶剂，包括苯、苯乙烯、丁醇、丙酮、正己烷、甲苯、邻二甲苯、间二甲苯、对二甲苯、1,2,4-三甲苯、乙苯、乙醇、异丙醇、乙醚、丙醚、乙酸甲酯、乙酸乙酯、乙酸丁酯、丙酸丁酯、苯酚，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂\",\"fwxldm\":\"900-402-06\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (83, '', '报废化学品', 'HW49', '900-047-49', '生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等', '毒性,腐蚀性,易燃性,反应性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"报废化学品\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,腐蚀性,易燃性,反应性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等\",\"fwxldm\":\"900-047-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (84, '', '含油污泥', 'HW08', '251-003-08', '石油炼制过程中含油废水隔油、气浮、沉淀等处理过程中产生的浮油、浮渣和污泥（不包括废水生化处理污泥）', '毒性', '', '', '半固态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"半固态\",\"fwxxmc\":\"含油污泥\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"石油炼制过程中含油废水隔油、气浮、沉淀等处理过程中产生的浮油、浮渣和污泥（不包括废水生化处理污泥）\",\"fwxldm\":\"251-003-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (85, '', '含油废液', 'HW08', '900-249-08', '其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物', '毒性,易燃性', '', '', '液态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"含油废液\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物\",\"fwxldm\":\"900-249-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (86, '', '废矿物油', 'HW08', '900-249-08', '其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物', '毒性,易燃性', '', '', '液态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废矿物油\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物\",\"fwxldm\":\"900-249-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (87, '', '废切削液', 'HW09', '900-006-09', '使用切削油或切削液进行机械加工过程中产生的油/水、烃/水混合物或乳化液', '毒性', '', '', '液态', '油/水、烃/水混合物或乳化液', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废切削液\",\"year\":\"2024\",\"fwdlmc\":\"油/水、烃/水混合物或乳化液\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW09\",\"fwxlmc\":\"使用切削油或切削液进行机械加工过程中产生的油/水、烃/水混合物或乳化液\",\"fwxldm\":\"900-006-09\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (88, '', '废水处理污泥', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '固态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废水处理污泥\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (89, '', '清池污泥', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '固态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"清池污泥\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (90, '', '酸洗废水', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '液态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"酸洗废水\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (91, '', '废灯管', 'HW29', '900-023-29', '生产、销售及使用过程中产生的废含汞荧光灯管及其他废含汞电光源，及废弃含汞电光源处理处置过程中产生的废荧光粉、废活性炭和废水处理污泥', '毒性', '', '', '固态', '含汞废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废灯管\",\"year\":\"2024\",\"fwdlmc\":\"含汞废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW29\",\"fwxlmc\":\"生产、销售及使用过程中产生的废含汞荧光灯管及其他废含汞电光源，及废弃含汞电光源处理处置过程中产生的废荧光粉、废活性炭和废水处理污泥\",\"fwxldm\":\"900-023-29\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (92, '', '废含油杂物', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废含油杂物\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (93, '', '废有机溶剂', 'HW06', '900-404-06', '工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的其他列入《危险化学品目录》的有机溶剂，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂', '毒性,易燃性,反应性', '', '', '液态', '废有机溶剂与含有机溶剂废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废有机溶剂\",\"year\":\"2024\",\"fwdlmc\":\"废有机溶剂与含有机溶剂废物\",\"fwtx\":\"毒性,易燃性,反应性\",\"fwdldm\":\"HW06\",\"fwxlmc\":\"工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的其他列入《危险化学品目录》的有机溶剂，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂\",\"fwxldm\":\"900-404-06\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (94, '', '废油漆渣', 'HW12', '900-252-12', '使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物', '毒性,易燃性', '', '', '固态', '染料、涂料废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废油漆渣\",\"year\":\"2024\",\"fwdlmc\":\"染料、涂料废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW12\",\"fwxlmc\":\"使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物\",\"fwxldm\":\"900-252-12\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (95, '', '报废油漆', 'HW12', '900-252-12', '使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物', '毒性,易燃性', '', '', '半固态', '染料、涂料废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"半固态\",\"fwxxmc\":\"报废油漆\",\"year\":\"2024\",\"fwdlmc\":\"染料、涂料废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW12\",\"fwxlmc\":\"使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物\",\"fwxldm\":\"900-252-12\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (96, '', '废过滤棉', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废过滤棉\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (97, '', '废包装桶', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废包装桶\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (98, '', '废活性炭', 'HW49', '900-039-49', '烟气、VOCs治理过程（不包括餐饮行业油烟治理过程）产生的废活性炭，化学原料和化学制品脱色（不包括有机合成食品添加剂脱色）、除杂、净化过程产生的废活性炭（不包括900-405-06、772-005-18、261-053-29、265-002-29、384-003-29、387-001-29类废物）', '毒性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废活性炭\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"烟气、VOCs治理过程（不包括餐饮行业油烟治理过程）产生的废活性炭，化学原料和化学制品脱色（不包括有机合成食品添加剂脱色）、除杂、净化过程产生的废活性炭（不包括900-405-06、772-005-18、261-053-29、265-002-29、384-003-29、387-001-29类废物）\",\"fwxldm\":\"900-039-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (99, '', '废油漆空桶', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废油漆空桶\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (100, '', '废沾染物', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废沾染物\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (101, '', '废有机溶剂（废洗枪水）', 'HW06', '900-402-06', '工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的有机溶剂，包括苯、苯乙烯、丁醇、丙酮、正己烷、甲苯、邻二甲苯、间二甲苯、对二甲苯、1,2,4-三甲苯、乙苯、乙醇、异丙醇、乙醚、丙醚、乙酸甲酯、乙酸乙酯、乙酸丁酯、丙酸丁酯、苯酚，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂', '毒性,易燃性,反应性', '', '', '液态', '废有机溶剂与含有机溶剂废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废有机溶剂（废洗枪水）\",\"year\":\"2024\",\"fwdlmc\":\"废有机溶剂与含有机溶剂废物\",\"fwtx\":\"毒性,易燃性,反应性\",\"fwdldm\":\"HW06\",\"fwxlmc\":\"工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的有机溶剂，包括苯、苯乙烯、丁醇、丙酮、正己烷、甲苯、邻二甲苯、间二甲苯、对二甲苯、1,2,4-三甲苯、乙苯、乙醇、异丙醇、乙醚、丙醚、乙酸甲酯、乙酸乙酯、乙酸丁酯、丙酸丁酯、苯酚，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂\",\"fwxldm\":\"900-402-06\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (102, '', '报废化学品', 'HW49', '900-047-49', '生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等', '毒性,腐蚀性,易燃性,反应性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"报废化学品\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,腐蚀性,易燃性,反应性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等\",\"fwxldm\":\"900-047-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (103, '', '含油污泥', 'HW08', '251-003-08', '石油炼制过程中含油废水隔油、气浮、沉淀等处理过程中产生的浮油、浮渣和污泥（不包括废水生化处理污泥）', '毒性', '', '', '半固态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"半固态\",\"fwxxmc\":\"含油污泥\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"石油炼制过程中含油废水隔油、气浮、沉淀等处理过程中产生的浮油、浮渣和污泥（不包括废水生化处理污泥）\",\"fwxldm\":\"251-003-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (104, '', '含油废液', 'HW08', '900-249-08', '其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物', '毒性,易燃性', '', '', '液态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"含油废液\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物\",\"fwxldm\":\"900-249-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (105, '', '废矿物油', 'HW08', '900-249-08', '其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物', '毒性,易燃性', '', '', '液态', '废矿物油与含矿物油废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废矿物油\",\"year\":\"2024\",\"fwdlmc\":\"废矿物油与含矿物油废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW08\",\"fwxlmc\":\"其他生产、销售、使用过程中产生的废矿物油及沾染矿物油的废弃包装物\",\"fwxldm\":\"900-249-08\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (106, '', '废切削液', 'HW09', '900-006-09', '使用切削油或切削液进行机械加工过程中产生的油/水、烃/水混合物或乳化液', '毒性', '', '', '液态', '油/水、烃/水混合物或乳化液', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废切削液\",\"year\":\"2024\",\"fwdlmc\":\"油/水、烃/水混合物或乳化液\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW09\",\"fwxlmc\":\"使用切削油或切削液进行机械加工过程中产生的油/水、烃/水混合物或乳化液\",\"fwxldm\":\"900-006-09\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (107, '', '废水处理污泥', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '固态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废水处理污泥\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (108, '', '清池污泥', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '固态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"清池污泥\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (109, '', '酸洗废水', 'HW17', '336-064-17', '金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）', '毒性,腐蚀性', '', '', '液态', '表面处理废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"酸洗废水\",\"year\":\"2024\",\"fwdlmc\":\"表面处理废物\",\"fwtx\":\"毒性,腐蚀性\",\"fwdldm\":\"HW17\",\"fwxlmc\":\"金属或塑料表面酸（碱）洗、除油、除锈、洗涤、磷化、出光、化抛工艺产生的废腐蚀液、废洗涤液、废槽液、槽渣和废水处理污泥（不包括：铝、镁材（板）表面酸（碱）洗、粗化、硫酸阳极处理、磷酸化学抛光废水处理污泥，铝电解电容器用铝电极箔化学腐蚀、非硼酸系化成液化成废水处理污泥，铝材挤压加工模具碱洗（煲模）废水处理污泥，碳钢酸洗除锈废水处理污泥）\",\"fwxldm\":\"336-064-17\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (110, '', '废灯管', 'HW29', '900-023-29', '生产、销售及使用过程中产生的废含汞荧光灯管及其他废含汞电光源，及废弃含汞电光源处理处置过程中产生的废荧光粉、废活性炭和废水处理污泥', '毒性', '', '', '固态', '含汞废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废灯管\",\"year\":\"2024\",\"fwdlmc\":\"含汞废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW29\",\"fwxlmc\":\"生产、销售及使用过程中产生的废含汞荧光灯管及其他废含汞电光源，及废弃含汞电光源处理处置过程中产生的废荧光粉、废活性炭和废水处理污泥\",\"fwxldm\":\"900-023-29\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (111, '', '废含油杂物', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废含油杂物\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (112, '', '废有机溶剂', 'HW06', '900-404-06', '工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的其他列入《危险化学品目录》的有机溶剂，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂', '毒性,易燃性,反应性', '', '', '液态', '废有机溶剂与含有机溶剂废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废有机溶剂\",\"year\":\"2024\",\"fwdlmc\":\"废有机溶剂与含有机溶剂废物\",\"fwtx\":\"毒性,易燃性,反应性\",\"fwdldm\":\"HW06\",\"fwxlmc\":\"工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的其他列入《危险化学品目录》的有机溶剂，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂\",\"fwxldm\":\"900-404-06\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (113, '', '废油漆渣', 'HW12', '900-252-12', '使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物', '毒性,易燃性', '', '', '固态', '染料、涂料废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废油漆渣\",\"year\":\"2024\",\"fwdlmc\":\"染料、涂料废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW12\",\"fwxlmc\":\"使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物\",\"fwxldm\":\"900-252-12\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (114, '', '报废油漆', 'HW12', '900-252-12', '使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物', '毒性,易燃性', '', '', '半固态', '染料、涂料废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"半固态\",\"fwxxmc\":\"报废油漆\",\"year\":\"2024\",\"fwdlmc\":\"染料、涂料废物\",\"fwtx\":\"毒性,易燃性\",\"fwdldm\":\"HW12\",\"fwxlmc\":\"使用油漆（不包括水性漆）、有机溶剂进行喷漆、上漆过程中产生的废物\",\"fwxldm\":\"900-252-12\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (115, '', '废过滤棉', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废过滤棉\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (116, '', '废包装桶', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废包装桶\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (117, '', '废活性炭', 'HW49', '900-039-49', '烟气、VOCs治理过程（不包括餐饮行业油烟治理过程）产生的废活性炭，化学原料和化学制品脱色（不包括有机合成食品添加剂脱色）、除杂、净化过程产生的废活性炭（不包括900-405-06、772-005-18、261-053-29、265-002-29、384-003-29、387-001-29类废物）', '毒性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废活性炭\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"烟气、VOCs治理过程（不包括餐饮行业油烟治理过程）产生的废活性炭，化学原料和化学制品脱色（不包括有机合成食品添加剂脱色）、除杂、净化过程产生的废活性炭（不包括900-405-06、772-005-18、261-053-29、265-002-29、384-003-29、387-001-29类废物）\",\"fwxldm\":\"900-039-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (118, '', '废油漆空桶', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废油漆空桶\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (119, '', '废沾染物', 'HW49', '900-041-49', '含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质', '毒性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"废沾染物\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"含有或沾染毒性、感染性危险废物的废弃包装物、容器、过滤吸附介质\",\"fwxldm\":\"900-041-49\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (120, '', '废有机溶剂（废洗枪水）', 'HW06', '900-402-06', '工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的有机溶剂，包括苯、苯乙烯、丁醇、丙酮、正己烷、甲苯、邻二甲苯、间二甲苯、对二甲苯、1,2,4-三甲苯、乙苯、乙醇、异丙醇、乙醚、丙醚、乙酸甲酯、乙酸乙酯、乙酸丁酯、丙酸丁酯、苯酚，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂', '毒性,易燃性,反应性', '', '', '液态', '废有机溶剂与含有机溶剂废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"液态\",\"fwxxmc\":\"废有机溶剂（废洗枪水）\",\"year\":\"2024\",\"fwdlmc\":\"废有机溶剂与含有机溶剂废物\",\"fwtx\":\"毒性,易燃性,反应性\",\"fwdldm\":\"HW06\",\"fwxlmc\":\"工业生产中作为清洗剂、萃取剂、溶剂或反应介质使用后废弃的有机溶剂，包括苯、苯乙烯、丁醇、丙酮、正己烷、甲苯、邻二甲苯、间二甲苯、对二甲苯、1,2,4-三甲苯、乙苯、乙醇、异丙醇、乙醚、丙醚、乙酸甲酯、乙酸乙酯、乙酸丁酯、丙酸丁酯、苯酚，以及在使用前混合的含有一种或多种上述溶剂的混合/调和溶剂\",\"fwxldm\":\"900-402-06\"}', '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (121, '', '报废化学品', 'HW49', '900-047-49', '生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等', '毒性,腐蚀性,易燃性,反应性,感染性', '', '', '固态', '其他废物', '', '', '', '', '', '', '', '广东', '{\"fwxz\":\"固态\",\"fwxxmc\":\"报废化学品\",\"year\":\"2024\",\"fwdlmc\":\"其他废物\",\"fwtx\":\"毒性,腐蚀性,易燃性,反应性,感染性\",\"fwdldm\":\"HW49\",\"fwxlmc\":\"生产、研究、开发、教学、环境检测（监测）活动中，化学和生物实验室（不包含感染性医学实验室及医疗机构化验室）产生的含氰、氟、重金属无机废液及无机废液处理产生的残渣、残液，含矿物油、有机溶剂、甲醛有机废液，废酸、废碱，具有危险特性的残留样品，以及沾染上述物质的一次性实验用品（不包括按实验室管理要求进行清洗后的废弃的烧杯、量器、漏斗等实验室用品）、包装物（不包括按实验室管理要求进行清洗后的试剂包装物、容器）、过滤吸附介质等\",\"fwxldm\":\"900-047-49\"}', '', NULL, '', NULL);

-- ----------------------------
-- Table structure for hw_waste_source
-- ----------------------------
DROP TABLE IF EXISTS `hw_waste_source`;
CREATE TABLE `hw_waste_source`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `platform_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '产废设施id-浙江,江西,湖南,安徽平台',
  `facility_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '产废设施名称-浙江,江西,湖南,安徽平台',
  `facility_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '产废设施编码-浙江,江西,湖南,安徽平台',
  `capacity` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '生产能力-江西,湖南,安徽平台',
  `capacity_unit` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '计量单位-江西,湖南,安徽平台',
  `production` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '对应产废环节名称-浙江平台',
  `produce_count` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '本年度预计产量-浙江平台',
  `flag` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '平台标识',
  `platform_info` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '平台数据',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '产废源表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of hw_waste_source
-- ----------------------------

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
INSERT INTO `sys_config` VALUES (1, '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-blue', 'Y', 'admin', '2024-09-22 12:35:16', '', NULL, '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO `sys_config` VALUES (2, '用户管理-账号初始密码', 'sys.user.initPassword', '123456', 'Y', 'admin', '2024-09-22 12:35:16', '', NULL, '初始化密码 123456');
INSERT INTO `sys_config` VALUES (3, '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-light', 'Y', 'admin', '2024-09-22 12:35:16', '', NULL, '深色主题theme-dark，浅色主题theme-light');
INSERT INTO `sys_config` VALUES (4, '账号自助-验证码开关', 'sys.account.captchaEnabled', 'false', 'Y', 'admin', '2024-09-22 12:35:16', '', NULL, '是否开启验证码功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (5, '账号自助-是否开启用户注册功能', 'sys.account.registerUser', 'false', 'Y', 'admin', '2024-09-22 12:35:16', '', NULL, '是否开启注册用户功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (6, '用户登录-黑名单列表', 'sys.login.blackIPList', '', 'Y', 'admin', '2024-09-22 12:35:16', '', NULL, '设置登录IP黑名单限制，多个匹配项以;分隔，支持匹配（*通配、网段）');
INSERT INTO `sys_config` VALUES (7, '多租户功能', 'sys.tenant.enable', 'false', 'Y', 'admin', '2024-09-22 12:35:16', '', NULL, '是否开启多租户功能（true开启，false关闭）');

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
INSERT INTO `sys_dept` VALUES (100, 0, '0', '谷雨科技', 0, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2024-09-22 12:35:15', '', NULL);
INSERT INTO `sys_dept` VALUES (101, 100, '0,100', '深圳总公司', 1, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2024-09-22 12:35:15', '', NULL);
INSERT INTO `sys_dept` VALUES (102, 100, '0,100', '长沙分公司', 2, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2024-09-22 12:35:15', '', NULL);
INSERT INTO `sys_dept` VALUES (103, 101, '0,100,101', '研发部门', 1, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2024-09-22 12:35:15', '', NULL);
INSERT INTO `sys_dept` VALUES (104, 101, '0,100,101', '市场部门', 2, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2024-09-22 12:35:15', '', NULL);
INSERT INTO `sys_dept` VALUES (105, 101, '0,100,101', '测试部门', 3, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2024-09-22 12:35:15', '', NULL);
INSERT INTO `sys_dept` VALUES (106, 101, '0,100,101', '财务部门', 4, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2024-09-22 12:35:15', '', NULL);
INSERT INTO `sys_dept` VALUES (107, 101, '0,100,101', '运维部门', 5, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2024-09-22 12:35:15', '', NULL);
INSERT INTO `sys_dept` VALUES (108, 102, '0,100,102', '市场部门', 1, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2024-09-22 12:35:15', '', NULL);
INSERT INTO `sys_dept` VALUES (109, 102, '0,100,102', '财务部门', 2, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin', '2024-09-22 12:35:15', '', NULL);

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
) ENGINE = InnoDB AUTO_INCREMENT = 105 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '字典数据表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
INSERT INTO `sys_dict_data` VALUES (1, 1, '男', '0', 'sys_user_sex', '', '', 'Y', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '性别男');
INSERT INTO `sys_dict_data` VALUES (2, 2, '女', '1', 'sys_user_sex', '', '', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '性别女');
INSERT INTO `sys_dict_data` VALUES (3, 3, '未知', '2', 'sys_user_sex', '', '', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '性别未知');
INSERT INTO `sys_dict_data` VALUES (4, 1, '显示', '0', 'sys_show_hide', '', 'primary', 'Y', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '显示菜单');
INSERT INTO `sys_dict_data` VALUES (5, 2, '隐藏', '1', 'sys_show_hide', '', 'danger', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '隐藏菜单');
INSERT INTO `sys_dict_data` VALUES (6, 1, '正常', '0', 'sys_normal_disable', '', 'primary', 'Y', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (7, 2, '停用', '1', 'sys_normal_disable', '', 'danger', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (8, 1, '正常', '0', 'sys_job_status', '', 'primary', 'Y', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (9, 2, '暂停', '1', 'sys_job_status', '', 'danger', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (10, 1, '默认', 'DEFAULT', 'sys_job_group', '', '', 'Y', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '默认分组');
INSERT INTO `sys_dict_data` VALUES (11, 2, '系统', 'SYSTEM', 'sys_job_group', '', '', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '系统分组');
INSERT INTO `sys_dict_data` VALUES (12, 1, '是', 'Y', 'sys_yes_no', '', 'primary', 'Y', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '系统默认是');
INSERT INTO `sys_dict_data` VALUES (13, 2, '否', 'N', 'sys_yes_no', '', 'danger', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '系统默认否');
INSERT INTO `sys_dict_data` VALUES (14, 1, '通知', '1', 'sys_notice_type', '', 'warning', 'Y', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '通知');
INSERT INTO `sys_dict_data` VALUES (15, 2, '公告', '2', 'sys_notice_type', '', 'success', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '公告');
INSERT INTO `sys_dict_data` VALUES (16, 1, '正常', '0', 'sys_notice_status', '', 'primary', 'Y', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (17, 2, '关闭', '1', 'sys_notice_status', '', 'danger', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '关闭状态');
INSERT INTO `sys_dict_data` VALUES (18, 99, '其他', '0', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '其他操作');
INSERT INTO `sys_dict_data` VALUES (19, 1, '新增', '1', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '新增操作');
INSERT INTO `sys_dict_data` VALUES (20, 2, '修改', '2', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '修改操作');
INSERT INTO `sys_dict_data` VALUES (21, 3, '删除', '3', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '删除操作');
INSERT INTO `sys_dict_data` VALUES (22, 4, '授权', '4', 'sys_oper_type', '', 'primary', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '授权操作');
INSERT INTO `sys_dict_data` VALUES (23, 5, '导出', '5', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '导出操作');
INSERT INTO `sys_dict_data` VALUES (24, 6, '导入', '6', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '导入操作');
INSERT INTO `sys_dict_data` VALUES (25, 7, '强退', '7', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '强退操作');
INSERT INTO `sys_dict_data` VALUES (26, 8, '生成代码', '8', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '生成操作');
INSERT INTO `sys_dict_data` VALUES (27, 9, '清空数据', '9', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '清空操作');
INSERT INTO `sys_dict_data` VALUES (28, 1, '成功', '0', 'sys_common_status', '', 'primary', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (29, 2, '失败', '1', 'sys_common_status', '', 'danger', 'N', '0', 'admin', '2024-09-22 12:35:16', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (100, 0, '桶', '桶', 'packaging_type', NULL, 'default', 'N', '0', 'admin', '2024-10-13 15:52:21', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (101, 0, '编织袋', '编织袋', 'packaging_type', NULL, 'default', 'N', '0', 'admin', '2024-10-13 15:52:29', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (102, 0, '箱', '箱', 'packaging_type', NULL, 'default', 'N', '0', 'admin', '2024-10-13 15:52:42', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (103, 0, '散装', '散装', 'packaging_type', NULL, 'default', 'N', '0', 'admin', '2024-10-13 15:52:52', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (104, 0, '其他', '其他', 'packaging_type', NULL, 'default', 'N', '0', 'admin', '2024-10-13 15:53:04', '', NULL, NULL);

-- ----------------------------
-- Table structure for sys_dict_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_type`;
CREATE TABLE `sys_dict_type`  (
  `dict_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '字典主键',
  `dict_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典名称',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典类型',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `config_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'N' COMMENT '系统内置（Y是 N否）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_id`) USING BTREE,
  UNIQUE INDEX `dict_type`(`dict_type`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 101 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '字典类型表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
INSERT INTO `sys_dict_type` VALUES (1, '用户性别', 'sys_user_sex', '0', 'Y', 'admin', '2024-09-22 12:35:16', '', NULL, '用户性别列表');
INSERT INTO `sys_dict_type` VALUES (2, '菜单状态', 'sys_show_hide', '0', 'Y', 'admin', '2024-09-22 12:35:16', '', NULL, '菜单状态列表');
INSERT INTO `sys_dict_type` VALUES (3, '系统开关', 'sys_normal_disable', '0', 'Y', 'admin', '2024-09-22 12:35:16', '', NULL, '系统开关列表');
INSERT INTO `sys_dict_type` VALUES (4, '任务状态', 'sys_job_status', '0', 'Y', 'admin', '2024-09-22 12:35:16', '', NULL, '任务状态列表');
INSERT INTO `sys_dict_type` VALUES (5, '任务分组', 'sys_job_group', '0', 'Y', 'admin', '2024-09-22 12:35:16', '', NULL, '任务分组列表');
INSERT INTO `sys_dict_type` VALUES (6, '系统是否', 'sys_yes_no', '0', 'Y', 'admin', '2024-09-22 12:35:16', '', NULL, '系统是否列表');
INSERT INTO `sys_dict_type` VALUES (7, '通知类型', 'sys_notice_type', '0', 'Y', 'admin', '2024-09-22 12:35:16', '', NULL, '通知类型列表');
INSERT INTO `sys_dict_type` VALUES (8, '通知状态', 'sys_notice_status', '0', 'Y', 'admin', '2024-09-22 12:35:16', '', NULL, '通知状态列表');
INSERT INTO `sys_dict_type` VALUES (9, '操作类型', 'sys_oper_type', '0', 'Y', 'admin', '2024-09-22 12:35:16', '', NULL, '操作类型列表');
INSERT INTO `sys_dict_type` VALUES (10, '系统状态', 'sys_common_status', '0', 'Y', 'admin', '2024-09-22 12:35:16', '', NULL, '登录状态列表');
INSERT INTO `sys_dict_type` VALUES (100, '包装类型', 'packaging_type', '0', 'N', 'admin', '2024-10-13 15:51:40', '', NULL, NULL);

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
INSERT INTO `sys_job` VALUES (1, '系统默认（无参）', 'DEFAULT', 'ryTask.ryNoParams', '0/10 * * * * ?', '3', '1', '1', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_job` VALUES (2, '系统默认（有参）', 'DEFAULT', 'ryTask.ryParams(\'ry\')', '0/15 * * * * ?', '3', '1', '1', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_job` VALUES (3, '系统默认（多参）', 'DEFAULT', 'ryTask.ryMultipleParams(\'ry\', true, 2000L, 316.50D, 100)', '0/20 * * * * ?', '3', '1', '1', 'admin', '2024-09-22 12:35:16', '', NULL, '');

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
) ENGINE = InnoDB AUTO_INCREMENT = 127 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统访问记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------
INSERT INTO `sys_logininfor` VALUES (100, 'admin', '113.90.83.75', 'XX XX', 'Chrome 12', 'Mac OS X', '1', '用户不存在/密码错误', '2024-09-22 14:47:17');
INSERT INTO `sys_logininfor` VALUES (101, 'admin', '113.90.83.75', 'XX XX', 'Chrome 12', 'Mac OS X', '1', '用户不存在/密码错误', '2024-09-22 14:47:21');
INSERT INTO `sys_logininfor` VALUES (102, 'admin', '113.90.83.75', 'XX XX', 'Chrome 12', 'Mac OS X', '0', '登录成功', '2024-09-22 14:52:31');
INSERT INTO `sys_logininfor` VALUES (103, 'admin', '14.154.94.12', 'XX XX', 'Chrome 12', 'Mac OS X', '0', '登录成功', '2024-09-28 09:55:51');
INSERT INTO `sys_logininfor` VALUES (104, 'admin', '14.154.94.12', 'XX XX', 'Chrome 12', 'Mac OS X', '0', '登录成功', '2024-09-28 11:22:26');
INSERT INTO `sys_logininfor` VALUES (105, 'admin', '14.154.94.12', 'XX XX', 'Chrome 12', 'Mac OS X', '0', '退出成功', '2024-09-28 11:22:38');
INSERT INTO `sys_logininfor` VALUES (106, 'admin', '14.154.94.12', 'XX XX', 'Chrome 12', 'Mac OS X', '0', '登录成功', '2024-09-28 11:29:59');
INSERT INTO `sys_logininfor` VALUES (107, 'admin', '14.154.94.12', 'XX XX', 'Chrome 12', 'Mac OS X', '0', '退出成功', '2024-09-28 11:30:02');
INSERT INTO `sys_logininfor` VALUES (108, 'admin', '14.154.94.12', 'XX XX', 'Chrome 12', 'Mac OS X', '0', '登录成功', '2024-09-28 11:30:04');
INSERT INTO `sys_logininfor` VALUES (109, 'admin', '14.154.94.12', 'XX XX', 'Chrome 12', 'Mac OS X', '0', '登录成功', '2024-09-29 04:13:05');
INSERT INTO `sys_logininfor` VALUES (110, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-10-08 03:00:12');
INSERT INTO `sys_logininfor` VALUES (111, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-10-08 03:00:20');
INSERT INTO `sys_logininfor` VALUES (112, 'admin', '120.229.159.141', 'XX XX', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-10-11 17:47:01');
INSERT INTO `sys_logininfor` VALUES (113, 'admin', '192.168.1.3', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-10-11 18:47:17');
INSERT INTO `sys_logininfor` VALUES (114, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-10-12 19:49:18');
INSERT INTO `sys_logininfor` VALUES (115, 'admin', '120.229.159.141', 'XX XX', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-10-12 19:52:28');
INSERT INTO `sys_logininfor` VALUES (116, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-10-12 20:02:59');
INSERT INTO `sys_logininfor` VALUES (117, 'admin', '14.154.94.255', 'XX XX', 'Chrome 12', 'Mac OS X', '0', '退出成功', '2024-10-13 15:43:57');
INSERT INTO `sys_logininfor` VALUES (118, 'admin', '14.154.94.255', 'XX XX', 'Chrome 12', 'Mac OS X', '0', '登录成功', '2024-10-13 15:44:07');
INSERT INTO `sys_logininfor` VALUES (119, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-10-19 22:05:07');
INSERT INTO `sys_logininfor` VALUES (120, 'admin', '223.74.194.206', 'XX XX', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-10-20 00:21:27');
INSERT INTO `sys_logininfor` VALUES (121, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-10-20 00:22:29');
INSERT INTO `sys_logininfor` VALUES (122, 'admin', '14.153.7.85', 'XX XX', 'Chrome 13', 'Mac OS X', '0', '退出成功', '2024-10-20 10:05:50');
INSERT INTO `sys_logininfor` VALUES (123, 'admin', '14.153.7.85', 'XX XX', 'Chrome 13', 'Mac OS X', '0', '登录成功', '2024-10-20 10:05:58');
INSERT INTO `sys_logininfor` VALUES (124, 'admin', '14.153.7.85', 'XX XX', 'Chrome 13', 'Mac OS X', '0', '退出成功', '2024-10-20 10:06:02');
INSERT INTO `sys_logininfor` VALUES (125, 'admin', '14.153.7.85', 'XX XX', 'Chrome 13', 'Mac OS X', '0', '登录成功', '2024-10-20 10:07:16');
INSERT INTO `sys_logininfor` VALUES (126, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-10-20 10:57:19');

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
) ENGINE = InnoDB AUTO_INCREMENT = 2050 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '菜单权限表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, '系统管理', 0, 1, 'system', NULL, '', 1, 0, 'M', '0', '0', '', 'system', 'admin', '2024-09-22 12:35:15', '', NULL, '系统管理目录');
INSERT INTO `sys_menu` VALUES (2, '系统监控', 0, 2, 'monitor', NULL, '', 1, 0, 'M', '0', '0', '', 'monitor', 'admin', '2024-09-22 12:35:15', '', NULL, '系统监控目录');
INSERT INTO `sys_menu` VALUES (3, '系统工具', 0, 3, 'tool', NULL, '', 1, 0, 'M', '0', '0', '', 'tool', 'admin', '2024-09-22 12:35:15', '', NULL, '系统工具目录');
INSERT INTO `sys_menu` VALUES (100, '用户管理', 1, 1, 'user', 'system/user/index', '', 1, 0, 'C', '0', '0', 'system:user:list', 'user', 'admin', '2024-09-22 12:35:15', '', NULL, '用户管理菜单');
INSERT INTO `sys_menu` VALUES (101, '角色管理', 1, 2, 'role', 'system/role/index', '', 1, 0, 'C', '0', '0', 'system:role:list', 'peoples', 'admin', '2024-09-22 12:35:15', '', NULL, '角色管理菜单');
INSERT INTO `sys_menu` VALUES (102, '菜单管理', 1, 3, 'menu', 'system/menu/index', '', 1, 0, 'C', '0', '0', 'system:menu:list', 'tree-table', 'admin', '2024-09-22 12:35:15', '', NULL, '菜单管理菜单');
INSERT INTO `sys_menu` VALUES (103, '部门管理', 1, 4, 'dept', 'system/dept/index', '', 1, 0, 'C', '0', '0', 'system:dept:list', 'tree', 'admin', '2024-09-22 12:35:15', '', NULL, '部门管理菜单');
INSERT INTO `sys_menu` VALUES (104, '岗位管理', 1, 5, 'post', 'system/post/index', '', 1, 0, 'C', '0', '0', 'system:post:list', 'post', 'admin', '2024-09-22 12:35:15', '', NULL, '岗位管理菜单');
INSERT INTO `sys_menu` VALUES (105, '字典管理', 1, 6, 'dict', 'system/dict/index', '', 1, 0, 'C', '0', '0', 'system:dict:list', 'dict', 'admin', '2024-09-22 12:35:15', '', NULL, '字典管理菜单');
INSERT INTO `sys_menu` VALUES (106, '参数设置', 1, 7, 'config', 'system/config/index', '', 1, 0, 'C', '0', '0', 'system:config:list', 'edit', 'admin', '2024-09-22 12:35:15', '', NULL, '参数设置菜单');
INSERT INTO `sys_menu` VALUES (107, '通知公告', 1, 8, 'notice', 'system/notice/index', '', 1, 0, 'C', '0', '0', 'system:notice:list', 'message', 'admin', '2024-09-22 12:35:15', '', NULL, '通知公告菜单');
INSERT INTO `sys_menu` VALUES (108, '日志管理', 1, 9, 'log', '', '', 1, 0, 'M', '0', '0', '', 'log', 'admin', '2024-09-22 12:35:15', '', NULL, '日志管理菜单');
INSERT INTO `sys_menu` VALUES (109, '在线用户', 2, 1, 'online', 'monitor/online/index', '', 1, 0, 'C', '0', '0', 'monitor:online:list', 'online', 'admin', '2024-09-22 12:35:15', '', NULL, '在线用户菜单');
INSERT INTO `sys_menu` VALUES (110, '定时任务', 2, 2, 'job', 'monitor/job/index', '', 1, 0, 'C', '0', '0', 'monitor:job:list', 'job', 'admin', '2024-09-22 12:35:15', '', NULL, '定时任务菜单');
INSERT INTO `sys_menu` VALUES (111, '数据监控', 2, 3, 'druid', 'monitor/druid/index', '', 1, 0, 'C', '0', '0', 'monitor:druid:list', 'druid', 'admin', '2024-09-22 12:35:15', '', NULL, '数据监控菜单');
INSERT INTO `sys_menu` VALUES (112, '服务监控', 2, 4, 'server', 'monitor/server/index', '', 1, 0, 'C', '0', '0', 'monitor:server:list', 'server', 'admin', '2024-09-22 12:35:15', '', NULL, '服务监控菜单');
INSERT INTO `sys_menu` VALUES (113, '缓存监控', 2, 5, 'cache', 'monitor/cache/index', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis', 'admin', '2024-09-22 12:35:16', '', NULL, '缓存监控菜单');
INSERT INTO `sys_menu` VALUES (114, '缓存列表', 2, 6, 'cacheList', 'monitor/cache/list', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis-list', 'admin', '2024-09-22 12:35:16', '', NULL, '缓存列表菜单');
INSERT INTO `sys_menu` VALUES (115, '表单构建', 3, 1, 'build', 'tool/build/index', '', 1, 0, 'C', '0', '0', 'tool:build:list', 'build', 'admin', '2024-09-22 12:35:16', '', NULL, '表单构建菜单');
INSERT INTO `sys_menu` VALUES (116, '代码生成', 3, 2, 'gen', 'tool/gen/index', '', 1, 0, 'C', '0', '0', 'tool:gen:list', 'code', 'admin', '2024-09-22 12:35:16', '', NULL, '代码生成菜单');
INSERT INTO `sys_menu` VALUES (117, '系统接口', 3, 3, 'swagger', 'tool/swagger/index', '', 1, 0, 'C', '0', '0', 'tool:swagger:list', 'swagger', 'admin', '2024-09-22 12:35:16', '', NULL, '系统接口菜单');
INSERT INTO `sys_menu` VALUES (500, '操作日志', 108, 1, 'operlog', 'monitor/operlog/index', '', 1, 0, 'C', '0', '0', 'monitor:operlog:list', 'form', 'admin', '2024-09-22 12:35:16', '', NULL, '操作日志菜单');
INSERT INTO `sys_menu` VALUES (501, '登录日志', 108, 2, 'logininfor', 'monitor/logininfor/index', '', 1, 0, 'C', '0', '0', 'monitor:logininfor:list', 'logininfor', 'admin', '2024-09-22 12:35:16', '', NULL, '登录日志菜单');
INSERT INTO `sys_menu` VALUES (1000, '用户查询', 100, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:user:query', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1001, '用户新增', 100, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:user:add', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1002, '用户修改', 100, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:user:edit', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1003, '用户删除', 100, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:user:remove', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1004, '用户导出', 100, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:user:export', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1005, '用户导入', 100, 6, '', '', '', 1, 0, 'F', '0', '0', 'system:user:import', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1006, '重置密码', 100, 7, '', '', '', 1, 0, 'F', '0', '0', 'system:user:resetPwd', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1007, '角色查询', 101, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:role:query', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1008, '角色新增', 101, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:role:add', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1009, '角色修改', 101, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:role:edit', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1010, '角色删除', 101, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:role:remove', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1011, '角色导出', 101, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:role:export', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1012, '菜单查询', 102, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:query', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1013, '菜单新增', 102, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:add', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1014, '菜单修改', 102, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:edit', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1015, '菜单删除', 102, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:remove', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1016, '部门查询', 103, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:query', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1017, '部门新增', 103, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:add', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1018, '部门修改', 103, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:edit', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1019, '部门删除', 103, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:remove', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1020, '岗位查询', 104, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:post:query', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1021, '岗位新增', 104, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:post:add', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1022, '岗位修改', 104, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:post:edit', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1023, '岗位删除', 104, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:post:remove', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1024, '岗位导出', 104, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:post:export', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1025, '字典查询', 105, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:query', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1026, '字典新增', 105, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:add', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1027, '字典修改', 105, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:edit', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1028, '字典删除', 105, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:remove', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1029, '字典导出', 105, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:export', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1030, '参数查询', 106, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:query', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1031, '参数新增', 106, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:add', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1032, '参数修改', 106, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1033, '参数删除', 106, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:remove', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1034, '参数导出', 106, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:export', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1035, '公告查询', 107, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:query', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1036, '公告新增', 107, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:add', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1037, '公告修改', 107, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:edit', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1038, '公告删除', 107, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:remove', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1039, '操作查询', 500, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:query', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1040, '操作删除', 500, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:remove', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1041, '日志导出', 500, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:export', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1042, '登录查询', 501, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:query', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1043, '登录删除', 501, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:remove', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1044, '日志导出', 501, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:export', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1045, '账户解锁', 501, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:unlock', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1046, '在线查询', 109, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:query', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1047, '批量强退', 109, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:batchLogout', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1048, '单条强退', 109, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:forceLogout', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1049, '任务查询', 110, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:query', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1050, '任务新增', 110, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:add', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1051, '任务修改', 110, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:edit', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1052, '任务删除', 110, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:remove', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1053, '状态修改', 110, 5, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:changeStatus', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1054, '任务导出', 110, 6, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:export', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1055, '生成查询', 116, 1, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:query', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1056, '生成修改', 116, 2, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:edit', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1057, '生成删除', 116, 3, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:remove', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1058, '导入代码', 116, 4, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:import', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1059, '预览代码', 116, 5, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:preview', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1060, '生成代码', 116, 6, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:code', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1061, '错误日志', 108, 3, 'errorlog', 'monitor/errorlog/index', '', 1, 0, 'C', '0', '0', 'monitor:errorlog:list', 'bug', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2000, '租户管理', 1, 0, 'tenant', 'system/tenant/index', '', 1, 0, 'C', '0', '0', 'system:tenant:list', 'international', 'admin', '2024-09-22 12:35:16', '', NULL, '租户管理菜单');
INSERT INTO `sys_menu` VALUES (2001, '租户管理查询', 2000, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenant:query', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2002, '租户管理新增', 2000, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenant:add', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2003, '租户管理修改', 2000, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenant:edit', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2004, '租户管理删除', 2000, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenant:remove', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2005, '租户管理导出', 2000, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenant:export', '#', 'admin', '2024-09-22 12:35:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2039, '终端', 0, 0, 'terminal', NULL, NULL, 1, 0, 'M', '0', '0', NULL, '#', 'admin', '2024-10-12 06:16:29', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2040, '平台配置', 2039, 52, 'platform', 'terminal/platform/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-10-12 06:18:03', 'admin', '2024-10-13 16:11:03', '');
INSERT INTO `sys_menu` VALUES (2041, '用户管理', 2039, 51, 'user', 'terminal/user/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-10-12 08:29:32', 'admin', '2024-10-13 16:10:56', '');
INSERT INTO `sys_menu` VALUES (2042, '称重上报', 2039, 11, 'weigh', 'terminal/weigh/index', NULL, 1, 0, 'C', '0', '0', NULL, '#', 'admin', '2024-10-12 19:17:45', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2043, '数据暂存', 2039, 21, 'storage', 'terminal/storage/index', NULL, 1, 0, 'C', '0', '0', NULL, '#', 'admin', '2024-10-13 14:26:42', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2044, '电子台账', 2039, 31, 'ledger', 'terminal/ledger/index', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-10-13 15:04:53', 'admin', '2024-10-13 15:11:13', '');
INSERT INTO `sys_menu` VALUES (2045, '出库台账', 2039, 32, 'ledger-t2', 'terminal/ledger/t2', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-10-13 15:58:03', 'admin', '2024-10-13 15:58:49', '');
INSERT INTO `sys_menu` VALUES (2046, '取消称重台账', 2039, 33, 'ledger-t3', 'terminal/ledger/t3', NULL, 1, 0, 'C', '0', '0', '', '#', 'admin', '2024-10-13 15:58:31', 'admin', '2024-10-13 15:58:55', '');
INSERT INTO `sys_menu` VALUES (2047, '出库', 2039, 41, 'outbound', 'terminal/outbound/index', NULL, 1, 0, 'C', '0', '0', NULL, '#', 'admin', '2024-10-13 16:11:22', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2048, '危废查询', 2039, 42, 'waste', 'terminal/waste/index', NULL, 1, 0, 'C', '0', '0', NULL, '#', 'admin', '2024-10-13 16:19:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2049, '库存统计', 2039, 34, 'databoard', 'terminal/databoard/index', NULL, 1, 0, 'C', '0', '0', NULL, '#', 'admin', '2024-10-20 00:10:39', '', NULL, '');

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
INSERT INTO `sys_notice` VALUES (1, '温馨提醒：2018-07-01 谷雨新版本发布啦', '2', 0xE696B0E78988E69CACE58685E5AEB9, '0', 'admin', '2024-09-22 12:35:17', '', NULL, '管理员');
INSERT INTO `sys_notice` VALUES (2, '维护通知：2018-07-01 谷雨系统凌晨维护', '1', 0xE7BBB4E68AA4E58685E5AEB9, '0', 'admin', '2024-09-22 12:35:17', '', NULL, '管理员');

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
) ENGINE = InnoDB AUTO_INCREMENT = 216 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '操作日志记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------
INSERT INTO `sys_oper_log` VALUES (100, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"hw_platform_config\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-23 18:06:18', 296);
INSERT INTO `sys_oper_log` VALUES (101, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"config\",\"className\":\"HwPlatformConfig\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-23 18:06:18\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Flag\",\"columnComment\":\"平台标识\",\"columnId\":2,\"columnName\":\"flag\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-23 18:06:18\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"flag\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Content\",\"columnComment\":\"平台配置信息\",\"columnId\":3,\"columnName\":\"content\",\"columnType\":\"varchar(2048)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-23 18:06:18\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"editor\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"content\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CreateBy\",\"columnComment\":\"创建者\",\"columnId\":4,\"columnName\":\"create_by\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-23 18:06:18\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"createBy\",\"javaType\":\"String\",\"list\":fals', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-23 18:06:51', 217);
INSERT INTO `sys_oper_log` VALUES (102, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"hw_platform_config\"}', NULL, 0, NULL, '2024-09-23 18:06:54', 135);
INSERT INTO `sys_oper_log` VALUES (103, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"hw_outbound_record,hw_waste_source,hw_waste,hw_warehouse_record,hw_storage\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-01 05:10:50', 1780);
INSERT INTO `sys_oper_log` VALUES (104, '代码生成', 3, 'com.ruoyi.generator.controller.GenController.remove()', 'DELETE', 1, 'admin', '研发部门', '/tool/gen/5,6,2,3,4', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-01 05:11:41', 124);
INSERT INTO `sys_oper_log` VALUES (105, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"hw_waste_source,hw_waste,hw_warehouse_record,hw_storage,hw_outbound_record\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-01 05:11:49', 1879);
INSERT INTO `sys_oper_log` VALUES (106, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"hw_waste_source,hw_warehouse_record,hw_waste,hw_outbound_record,hw_storage\"}', NULL, 0, NULL, '2024-10-01 05:12:35', 336);
INSERT INTO `sys_oper_log` VALUES (107, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"storage\",\"className\":\"Storage\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":87,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:48\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":88,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:48\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Flag\",\"columnComment\":\"平台标识\",\"columnId\":89,\"columnName\":\"flag\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:48\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"flag\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PlatformInfo\",\"columnComment\":\"平台数据\",\"columnId\":90,\"columnName\":\"platform_info\",\"columnType\":\"varchar(512)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:48\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"textarea\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"platfor', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-01 05:14:50', 211);
INSERT INTO `sys_oper_log` VALUES (108, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"outbound_record\",\"className\":\"OutboundRecord\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":69,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:47\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"WasteId\",\"columnComment\":\"危废编号\",\"columnId\":70,\"columnName\":\"waste_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:47\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"wasteId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"WasteName\",\"columnComment\":\"危废名称\",\"columnId\":71,\"columnName\":\"waste_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:47\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"wasteName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StorageId\",\"columnComment\":\"贮存设备编号\",\"columnId\":72,\"columnName\":\"storage_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:47\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequi', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-01 05:15:08', 646);
INSERT INTO `sys_oper_log` VALUES (109, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"waste\",\"className\":\"Waste\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":112,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:48\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":113,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:48\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"No\",\"columnComment\":\"编码\",\"columnId\":114,\"columnName\":\"no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:48\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"no\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Tag\",\"columnComment\":\"标签\",\"columnId\":115,\"columnName\":\"tag\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:48\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"tag\",\"javaType\":\"String\",\"list\":true,', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-01 05:15:14', 322);
INSERT INTO `sys_oper_log` VALUES (110, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"warehouse_record\",\"className\":\"WarehouseRecord\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":95,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:48\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"WasteId\",\"columnComment\":\"危废编号\",\"columnId\":96,\"columnName\":\"waste_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:48\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"wasteId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"WasteName\",\"columnComment\":\"危废名称\",\"columnId\":97,\"columnName\":\"waste_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:48\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"wasteName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StorageId\",\"columnComment\":\"贮存设备编号\",\"columnId\":98,\"columnName\":\"storage_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:48\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isReq', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-01 05:15:25', 583);
INSERT INTO `sys_oper_log` VALUES (111, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"waste_source\",\"className\":\"WasteSource\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":122,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:49\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":11,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":123,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:49\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":11,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Flag\",\"columnComment\":\"平台标识\",\"columnId\":124,\"columnName\":\"flag\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:49\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"flag\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":11,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PlatformInfo\",\"columnComment\":\"平台数据\",\"columnId\":125,\"columnName\":\"platform_info\",\"columnType\":\"varchar(512)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:49\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"textarea\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"jav', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-01 05:15:39', 270);
INSERT INTO `sys_oper_log` VALUES (112, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"hw_waste_source,hw_warehouse_record,hw_waste,hw_outbound_record,hw_storage\"}', NULL, 0, NULL, '2024-10-01 05:15:46', 323);
INSERT INTO `sys_oper_log` VALUES (113, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/hw_platform_config', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-01 05:18:58', 341);
INSERT INTO `sys_oper_log` VALUES (114, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/hw_waste', '127.0.0.1', '内网IP', '{}', NULL, 1, '同步数据失败，原表结构不存在', '2024-10-08 03:00:30', 67);
INSERT INTO `sys_oper_log` VALUES (115, '代码生成', 3, 'com.ruoyi.generator.controller.GenController.remove()', 'DELETE', 1, 'admin', '研发部门', '/tool/gen/10', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-08 03:00:41', 75);
INSERT INTO `sys_oper_log` VALUES (116, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"hw_waste\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-08 03:01:31', 579);
INSERT INTO `sys_oper_log` VALUES (117, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"waste\",\"className\":\"Waste\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":131,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-08 03:01:31\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":132,\"columnName\":\"name\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-08 03:01:31\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"BigNo\",\"columnComment\":\"大类编码\",\"columnId\":133,\"columnName\":\"big_no\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-08 03:01:31\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"bigNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"LittleNo\",\"columnComment\":\"小类编码\",\"columnId\":134,\"columnName\":\"little_no\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-08 03:01:31\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"littleN', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-08 03:02:13', 726);
INSERT INTO `sys_oper_log` VALUES (118, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/hw_storage', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-08 13:55:55', 249);
INSERT INTO `sys_oper_log` VALUES (119, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/hw_storage', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-08 13:56:12', 270);
INSERT INTO `sys_oper_log` VALUES (120, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/hw_storage', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-08 13:56:32', 604);
INSERT INTO `sys_oper_log` VALUES (121, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/hw_waste_source', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-08 14:14:19', 10503);
INSERT INTO `sys_oper_log` VALUES (122, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/hw_warehouse_record', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-11 17:47:51', 458);
INSERT INTO `sys_oper_log` VALUES (123, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/hw_warehouse_record', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-11 18:10:59', 547);
INSERT INTO `sys_oper_log` VALUES (124, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/hw_warehouse_record', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-11 18:11:04', 529);
INSERT INTO `sys_oper_log` VALUES (125, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/hw_warehouse_record', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-11 18:34:11', 10557);
INSERT INTO `sys_oper_log` VALUES (126, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/hw_warehouse_record', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-11 18:34:12', 526);
INSERT INTO `sys_oper_log` VALUES (127, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/hw_warehouse_record', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-11 18:34:18', 10525);
INSERT INTO `sys_oper_log` VALUES (128, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/hw_waste', '192.168.1.3', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-11 18:47:27', 725);
INSERT INTO `sys_oper_log` VALUES (129, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '14.154.94.255', 'XX XX', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"终端\",\"menuType\":\"M\",\"orderNum\":0,\"params\":{},\"parentId\":0,\"path\":\"terminal\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-12 06:16:30', 67);
INSERT INTO `sys_oper_log` VALUES (130, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '14.154.94.255', 'XX XX', '{\"children\":[],\"component\":\"terminal/setting/index\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"设置\",\"menuType\":\"C\",\"orderNum\":40,\"params\":{},\"parentId\":2039,\"path\":\"setting\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-12 06:18:03', 19);
INSERT INTO `sys_oper_log` VALUES (131, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '14.154.94.255', 'XX XX', '{\"children\":[],\"component\":\"terminal/user/index\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"用户管理\",\"menuType\":\"C\",\"orderNum\":41,\"params\":{},\"parentId\":2039,\"path\":\"user\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-12 08:29:32', 13);
INSERT INTO `sys_oper_log` VALUES (132, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '14.154.94.255', 'XX XX', '{\"children\":[],\"component\":\"terminal/platform/index\",\"createTime\":\"2024-10-12 06:18:03\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2040,\"menuName\":\"平台配置\",\"menuType\":\"C\",\"orderNum\":42,\"params\":{},\"parentId\":2039,\"path\":\"platform\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-12 18:02:13', 58);
INSERT INTO `sys_oper_log` VALUES (133, '平台配置', 2, 'com.ruoyi.business.basic.controller.HwPlatformConfigController.edit()', 'PUT', 1, 'admin', '研发部门', '/basic/config', '14.154.94.255', 'XX XX', '{\"content\":\"{\\\"tpOpenId\\\":\\\"gm1504c49ukaoo2a19adut0vxyspe91s\\\",\\\"tpwUserName\\\":\\\"BYDYZB\\\",\\\"bciOpenId\\\":\\\"7lg6ibjwe7c7omvjk1aytab8fkg6gyzg\\\",\\\"bciName\\\":\\\"绍兴弗迪电池有限公司1\\\"}\",\"createBy\":\"\",\"defFlag\":\"1\",\"flag\":\"浙江\",\"id\":1,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-10-12 18:51:33\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-12 18:51:33', 47);
INSERT INTO `sys_oper_log` VALUES (134, '平台配置', 2, 'com.ruoyi.business.basic.controller.HwPlatformConfigController.edit()', 'PUT', 1, 'admin', '研发部门', '/basic/config', '14.154.94.255', 'XX XX', '{\"content\":\"{\\\"tpOpenId\\\":\\\"gm1504c49ukaoo2a19adut0vxyspe91s\\\",\\\"tpwUserName\\\":\\\"BYDYZB\\\",\\\"bciOpenId\\\":\\\"7lg6ibjwe7c7omvjk1aytab8fkg6gyzg\\\",\\\"bciName\\\":\\\"绍兴弗迪电池有限公司\\\"}\",\"createBy\":\"\",\"defFlag\":\"1\",\"flag\":\"浙江\",\"id\":1,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-10-12 18:51:37\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-12 18:51:37', 13);
INSERT INTO `sys_oper_log` VALUES (135, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '14.154.94.255', 'XX XX', '{\"children\":[],\"component\":\"terminal/weigh/index\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"称重上报\",\"menuType\":\"C\",\"orderNum\":11,\"params\":{},\"parentId\":2039,\"path\":\"weigh\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-12 19:17:45', 20);
INSERT INTO `sys_oper_log` VALUES (136, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '14.154.94.255', 'XX XX', '{\"children\":[],\"component\":\"terminal/storage/index\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"数据暂存\",\"menuType\":\"C\",\"orderNum\":21,\"params\":{},\"parentId\":2039,\"path\":\"storage\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 14:26:42', 38);
INSERT INTO `sys_oper_log` VALUES (137, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '14.154.94.255', 'XX XX', '{\"children\":[],\"component\":\"terminal/ledger/index\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"电子台账\",\"menuType\":\"C\",\"orderNum\":31,\"params\":{},\"parentId\":0,\"path\":\"ledger\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 15:04:53', 15);
INSERT INTO `sys_oper_log` VALUES (138, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '14.154.94.255', 'XX XX', '{\"children\":[],\"component\":\"terminal/ledger/index\",\"createTime\":\"2024-10-13 15:04:53\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2044,\"menuName\":\"电子台账\",\"menuType\":\"C\",\"orderNum\":31,\"params\":{},\"parentId\":2039,\"path\":\"ledger\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 15:11:13', 14);
INSERT INTO `sys_oper_log` VALUES (139, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '14.154.94.255', 'XX XX', '{\"createBy\":\"admin\",\"dictName\":\"包装类型\",\"dictType\":\"packaging_type\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 15:51:40', 65);
INSERT INTO `sys_oper_log` VALUES (140, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '14.154.94.255', 'XX XX', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"桶\",\"dictSort\":0,\"dictType\":\"packaging_type\",\"dictValue\":\"桶\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 15:52:21', 26);
INSERT INTO `sys_oper_log` VALUES (141, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '14.154.94.255', 'XX XX', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"编织袋\",\"dictSort\":0,\"dictType\":\"packaging_type\",\"dictValue\":\"编织袋\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 15:52:29', 17);
INSERT INTO `sys_oper_log` VALUES (142, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '14.154.94.255', 'XX XX', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"箱\",\"dictSort\":0,\"dictType\":\"packaging_type\",\"dictValue\":\"箱\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 15:52:42', 26);
INSERT INTO `sys_oper_log` VALUES (143, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '14.154.94.255', 'XX XX', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"散装\",\"dictSort\":0,\"dictType\":\"packaging_type\",\"dictValue\":\"散装\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 15:52:52', 19);
INSERT INTO `sys_oper_log` VALUES (144, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '14.154.94.255', 'XX XX', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"其他\",\"dictSort\":0,\"dictType\":\"packaging_type\",\"dictValue\":\"其他\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 15:53:04', 19);
INSERT INTO `sys_oper_log` VALUES (145, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '14.154.94.255', 'XX XX', '{\"children\":[],\"component\":\"terminal/ledger/t2\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"出库台账\",\"menuType\":\"C\",\"orderNum\":32,\"params\":{},\"parentId\":0,\"path\":\"ledger2\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 15:58:03', 22);
INSERT INTO `sys_oper_log` VALUES (146, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '14.154.94.255', 'XX XX', '{\"children\":[],\"component\":\"terminal/ledger/t2\",\"createTime\":\"2024-10-13 15:58:03\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2045,\"menuName\":\"出库台账\",\"menuType\":\"C\",\"orderNum\":32,\"params\":{},\"parentId\":2039,\"path\":\"ledger2\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 15:58:15', 17);
INSERT INTO `sys_oper_log` VALUES (147, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '14.154.94.255', 'XX XX', '{\"children\":[],\"component\":\"terminal/ledger/t3\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"取消称重台账\",\"menuType\":\"C\",\"orderNum\":33,\"params\":{},\"parentId\":2039,\"path\":\"ledger3\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 15:58:31', 11);
INSERT INTO `sys_oper_log` VALUES (148, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '14.154.94.255', 'XX XX', '{\"children\":[],\"component\":\"terminal/ledger/t2\",\"createTime\":\"2024-10-13 15:58:03\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2045,\"menuName\":\"出库台账\",\"menuType\":\"C\",\"orderNum\":32,\"params\":{},\"parentId\":2039,\"path\":\"ledger-t2\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 15:58:49', 13);
INSERT INTO `sys_oper_log` VALUES (149, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '14.154.94.255', 'XX XX', '{\"children\":[],\"component\":\"terminal/ledger/t3\",\"createTime\":\"2024-10-13 15:58:31\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2046,\"menuName\":\"取消称重台账\",\"menuType\":\"C\",\"orderNum\":33,\"params\":{},\"parentId\":2039,\"path\":\"ledger-t3\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 15:58:55', 12);
INSERT INTO `sys_oper_log` VALUES (150, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '14.154.94.255', 'XX XX', '{\"children\":[],\"component\":\"terminal/user/index\",\"createTime\":\"2024-10-12 08:29:32\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2041,\"menuName\":\"用户管理\",\"menuType\":\"C\",\"orderNum\":51,\"params\":{},\"parentId\":2039,\"path\":\"user\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 16:10:56', 12);
INSERT INTO `sys_oper_log` VALUES (151, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '14.154.94.255', 'XX XX', '{\"children\":[],\"component\":\"terminal/platform/index\",\"createTime\":\"2024-10-12 06:18:03\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2040,\"menuName\":\"平台配置\",\"menuType\":\"C\",\"orderNum\":52,\"params\":{},\"parentId\":2039,\"path\":\"platform\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 16:11:03', 15);
INSERT INTO `sys_oper_log` VALUES (152, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '14.154.94.255', 'XX XX', '{\"children\":[],\"component\":\"terminal/outbound/index\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"出库\",\"menuType\":\"C\",\"orderNum\":41,\"params\":{},\"parentId\":2039,\"path\":\"outbound\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 16:11:22', 14);
INSERT INTO `sys_oper_log` VALUES (153, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '14.154.94.255', 'XX XX', '{\"children\":[],\"component\":\"terminal/waste/index\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"危废查询\",\"menuType\":\"C\",\"orderNum\":42,\"params\":{},\"parentId\":2039,\"path\":\"waste\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-13 16:19:52', 13);
INSERT INTO `sys_oper_log` VALUES (154, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 12:48:07\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 12:48:07\",\"weight\":null}', NULL, 1, '\n### Error updating database.  Cause: java.sql.SQLException: Field \'waste_id\' doesn\'t have a default value\n### The error may exist in URL [jar:file:/www/wwwroot/workspace/service/ruoyi-admin.jar!/BOOT-INF/classes!/mapper/business/WarehouseRecordMapper.xml]\n### The error may involve com.ruoyi.business.mapper.WarehouseRecordMapper.insertWarehouseRecord-Inline\n### The error occurred while setting parameters\n### SQL: insert into hw_warehouse_record          ( create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,             ? )\n### Cause: java.sql.SQLException: Field \'waste_id\' doesn\'t have a default value\n; Field \'waste_id\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'waste_id\' doesn\'t have a default value', '2024-10-19 12:48:07', 296);
INSERT INTO `sys_oper_log` VALUES (155, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 12:56:28\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 12:56:28\",\"weight\":null}', NULL, 1, '\n### Error updating database.  Cause: java.sql.SQLException: Field \'waste_id\' doesn\'t have a default value\n### The error may exist in URL [jar:file:/www/wwwroot/workspace/service/ruoyi-admin.jar!/BOOT-INF/classes!/mapper/business/WarehouseRecordMapper.xml]\n### The error may involve com.ruoyi.business.mapper.WarehouseRecordMapper.insertWarehouseRecord-Inline\n### The error occurred while setting parameters\n### SQL: insert into hw_warehouse_record          ( create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,             ? )\n### Cause: java.sql.SQLException: Field \'waste_id\' doesn\'t have a default value\n; Field \'waste_id\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'waste_id\' doesn\'t have a default value', '2024-10-19 12:56:28', 29);
INSERT INTO `sys_oper_log` VALUES (156, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 13:11:41\",\"params\":{},\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 13:11:41\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"weight\":10.0}', NULL, 1, '\n### Error updating database.  Cause: java.sql.SQLException: Field \'waste_source_id\' doesn\'t have a default value\n### The error may exist in URL [jar:file:/www/wwwroot/workspace/service/ruoyi-admin.jar!/BOOT-INF/classes!/mapper/business/WarehouseRecordMapper.xml]\n### The error may involve com.ruoyi.business.mapper.WarehouseRecordMapper.insertWarehouseRecord-Inline\n### The error occurred while setting parameters\n### SQL: insert into hw_warehouse_record          ( waste_id,             waste_name,             storage_id,             storage_name,                                                                 type,             status,             unit,             weight,                                                    create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,             ?,                                                                 ?,             ?,             ?,             ?,                                                    ?,             ?,             ?,             ? )\n### Cause: java.sql.SQLException: Field \'waste_source_id\' doesn\'t have a default value\n; Field \'waste_source_id\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'waste_source_id\' doesn\'t have a default value', '2024-10-19 13:11:41', 28);
INSERT INTO `sys_oper_log` VALUES (157, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 13:12:18\",\"params\":{},\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 13:12:18\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":0,\"wasteSourceName\":\"\",\"weight\":10.0}', NULL, 1, '\n### Error updating database.  Cause: java.sql.SQLException: Field \'waste_source_name\' doesn\'t have a default value\n### The error may exist in URL [jar:file:/www/wwwroot/workspace/service/ruoyi-admin.jar!/BOOT-INF/classes!/mapper/business/WarehouseRecordMapper.xml]\n### The error may involve com.ruoyi.business.mapper.WarehouseRecordMapper.insertWarehouseRecord-Inline\n### The error occurred while setting parameters\n### SQL: insert into hw_warehouse_record          ( waste_id,             waste_name,             storage_id,             storage_name,             waste_source_id,                                                    type,             status,             unit,             weight,                                                    create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,             ?,             ?,                                                    ?,             ?,             ?,             ?,                                                    ?,             ?,             ?,             ? )\n### Cause: java.sql.SQLException: Field \'waste_source_name\' doesn\'t have a default value\n; Field \'waste_source_name\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'waste_source_name\' doesn\'t have a default value', '2024-10-19 13:12:18', 6);
INSERT INTO `sys_oper_log` VALUES (158, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 13:12:32\",\"params\":{},\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 13:12:32\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', NULL, 1, '\n### Error updating database.  Cause: java.sql.SQLException: Field \'generate_date\' doesn\'t have a default value\n### The error may exist in URL [jar:file:/www/wwwroot/workspace/service/ruoyi-admin.jar!/BOOT-INF/classes!/mapper/business/WarehouseRecordMapper.xml]\n### The error may involve com.ruoyi.business.mapper.WarehouseRecordMapper.insertWarehouseRecord-Inline\n### The error occurred while setting parameters\n### SQL: insert into hw_warehouse_record          ( waste_id,             waste_name,             storage_id,             storage_name,             waste_source_id,             waste_source_name,                                       type,             status,             unit,             weight,                                                    create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,             ?,             ?,             ?,                                       ?,             ?,             ?,             ?,                                                    ?,             ?,             ?,             ? )\n### Cause: java.sql.SQLException: Field \'generate_date\' doesn\'t have a default value\n; Field \'generate_date\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'generate_date\' doesn\'t have a default value', '2024-10-19 13:12:32', 31);
INSERT INTO `sys_oper_log` VALUES (159, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 13:13:04\",\"params\":{},\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 13:13:04\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', NULL, 1, '\n### Error updating database.  Cause: java.sql.SQLException: Field \'generate_date\' doesn\'t have a default value\n### The error may exist in URL [jar:file:/www/wwwroot/workspace/service/ruoyi-admin.jar!/BOOT-INF/classes!/mapper/business/WarehouseRecordMapper.xml]\n### The error may involve com.ruoyi.business.mapper.WarehouseRecordMapper.insertWarehouseRecord-Inline\n### The error occurred while setting parameters\n### SQL: insert into hw_warehouse_record          ( waste_id,             waste_name,             storage_id,             storage_name,             waste_source_id,             waste_source_name,                                       type,             status,             unit,             weight,                                                    create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,             ?,             ?,             ?,                                       ?,             ?,             ?,             ?,                                                    ?,             ?,             ?,             ? )\n### Cause: java.sql.SQLException: Field \'generate_date\' doesn\'t have a default value\n; Field \'generate_date\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'generate_date\' doesn\'t have a default value', '2024-10-19 13:13:04', 9);
INSERT INTO `sys_oper_log` VALUES (160, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 14:08:06\",\"params\":{},\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 14:08:06\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', NULL, 1, '\n### Error updating database.  Cause: java.sql.SQLException: Field \'generate_date\' doesn\'t have a default value\n### The error may exist in URL [jar:file:/www/wwwroot/workspace/service/ruoyi-admin.jar!/BOOT-INF/classes!/mapper/business/WarehouseRecordMapper.xml]\n### The error may involve com.ruoyi.business.mapper.WarehouseRecordMapper.insertWarehouseRecord-Inline\n### The error occurred while setting parameters\n### SQL: insert into hw_warehouse_record          ( waste_id,             waste_name,             storage_id,             storage_name,             waste_source_id,             waste_source_name,                                       type,             status,             unit,             weight,                                                    create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,             ?,             ?,             ?,                                       ?,             ?,             ?,             ?,                                                    ?,             ?,             ?,             ? )\n### Cause: java.sql.SQLException: Field \'generate_date\' doesn\'t have a default value\n; Field \'generate_date\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'generate_date\' doesn\'t have a default value', '2024-10-19 14:08:06', 55);
INSERT INTO `sys_oper_log` VALUES (161, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 14:08:21\",\"generateDate\":\"2024-10-19\",\"params\":{},\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 14:08:21\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', NULL, 1, '\n### Error updating database.  Cause: java.sql.SQLException: Field \'print_type\' doesn\'t have a default value\n### The error may exist in URL [jar:file:/www/wwwroot/workspace/service/ruoyi-admin.jar!/BOOT-INF/classes!/mapper/business/WarehouseRecordMapper.xml]\n### The error may involve com.ruoyi.business.mapper.WarehouseRecordMapper.insertWarehouseRecord-Inline\n### The error occurred while setting parameters\n### SQL: insert into hw_warehouse_record          ( waste_id,             waste_name,             storage_id,             storage_name,             waste_source_id,             waste_source_name,             generate_date,                          type,             status,             unit,             weight,                                                    create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,             ?,             ?,             ?,             ?,                          ?,             ?,             ?,             ?,                                                    ?,             ?,             ?,             ? )\n### Cause: java.sql.SQLException: Field \'print_type\' doesn\'t have a default value\n; Field \'print_type\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'print_type\' doesn\'t have a default value', '2024-10-19 14:08:21', 11);
INSERT INTO `sys_oper_log` VALUES (162, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 14:08:46\",\"generateDate\":\"2024-10-19\",\"id\":1,\"params\":{},\"printType\":\"1\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 14:08:46\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 14:08:46', 11);
INSERT INTO `sys_oper_log` VALUES (163, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 14:09:27\",\"generateDate\":\"2024-10-19\",\"id\":2,\"params\":{},\"printType\":\"1\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 14:09:27\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 14:09:27', 13);
INSERT INTO `sys_oper_log` VALUES (164, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 14:09:42\",\"generateDate\":\"2024-10-19\",\"id\":3,\"params\":{},\"printType\":\"1\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 14:09:42\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 14:09:42', 12);
INSERT INTO `sys_oper_log` VALUES (165, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 14:09:58\",\"generateDate\":\"2024-10-19\",\"id\":4,\"params\":{},\"printType\":\"1\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 14:09:58\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 14:09:58', 17);
INSERT INTO `sys_oper_log` VALUES (166, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 14:12:28\",\"generateDate\":\"2024-10-19\",\"id\":5,\"params\":{},\"printType\":\"1\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 14:12:28\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 14:12:28', 37);
INSERT INTO `sys_oper_log` VALUES (167, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 14:21:30\",\"generateDate\":\"2024-10-19\",\"id\":6,\"params\":{},\"printType\":\"1\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 14:21:30\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 14:21:30', 12);
INSERT INTO `sys_oper_log` VALUES (168, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 14:21:35\",\"generateDate\":\"2024-10-19\",\"id\":7,\"params\":{},\"printType\":\"1\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"1\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 14:21:35\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 14:21:35', 9);
INSERT INTO `sys_oper_log` VALUES (169, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 16:25:34\",\"params\":{},\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 16:25:34\",\"wasteId\":9,\"wasteName\":\"含油废液\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', NULL, 1, '\n### Error updating database.  Cause: java.sql.SQLException: Field \'print_type\' doesn\'t have a default value\n### The error may exist in URL [jar:file:/www/wwwroot/workspace/service/ruoyi-admin.jar!/BOOT-INF/classes!/mapper/business/WarehouseRecordMapper.xml]\n### The error may involve com.ruoyi.business.mapper.WarehouseRecordMapper.insertWarehouseRecord-Inline\n### The error occurred while setting parameters\n### SQL: insert into hw_warehouse_record          ( waste_id,             waste_name,             storage_id,             storage_name,             waste_source_id,             waste_source_name,                                       type,             status,             unit,             weight,                                                    create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,             ?,             ?,             ?,                                       ?,             ?,             ?,             ?,                                                    ?,             ?,             ?,             ? )\n### Cause: java.sql.SQLException: Field \'print_type\' doesn\'t have a default value\n; Field \'print_type\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'print_type\' doesn\'t have a default value', '2024-10-19 16:25:35', 186);
INSERT INTO `sys_oper_log` VALUES (170, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 16:26:14\",\"id\":8,\"params\":{},\"printType\":\"1\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 16:26:14\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 16:26:14', 30);
INSERT INTO `sys_oper_log` VALUES (171, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 16:26:16\",\"id\":9,\"params\":{},\"printType\":\"1\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"1\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 16:26:16\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 16:26:16', 14);
INSERT INTO `sys_oper_log` VALUES (172, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 16:26:36\",\"id\":10,\"params\":{},\"printType\":\"1\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 16:26:36\",\"wasteId\":9,\"wasteName\":\"含油废液\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 16:26:36', 20);
INSERT INTO `sys_oper_log` VALUES (173, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 16:26:36\",\"generateDate\":\"2024-10-19\",\"id\":10,\"packageCount\":0,\"params\":{},\"printType\":\"1\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 17:56:25\",\"wasteId\":9,\"wasteName\":\"含油废液\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 17:56:26', 38);
INSERT INTO `sys_oper_log` VALUES (174, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"id\":10,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 17:57:15\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 17:57:15', 10);
INSERT INTO `sys_oper_log` VALUES (175, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"id\":10,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 17:57:47\",\"weight\":12.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 17:57:47', 10);
INSERT INTO `sys_oper_log` VALUES (176, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 18:08:55\",\"id\":11,\"params\":{},\"printType\":\"0\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 18:08:55\",\"wasteId\":10,\"wasteName\":\"废矿物油\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 18:08:55', 9);
INSERT INTO `sys_oper_log` VALUES (177, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.editBatch()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record/batch', '14.153.7.85', 'XX XX', '[]', '{\"msg\":\"操作失败\",\"code\":500}', 0, NULL, '2024-10-19 19:27:06', 21);
INSERT INTO `sys_oper_log` VALUES (178, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.editBatch()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record/batch', '14.153.7.85', 'XX XX', '[{\"id\":9,\"params\":{},\"type\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 19:27:32\",\"weight\":null},{\"id\":7,\"params\":{},\"type\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 19:27:32\",\"weight\":null}]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 19:27:32', 25);
INSERT INTO `sys_oper_log` VALUES (179, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"id\":11,\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 21:04:59\",\"weight\":null}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 21:04:59', 10);
INSERT INTO `sys_oper_log` VALUES (180, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"id\":10,\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 21:05:10\",\"weight\":null}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 21:05:10', 12);
INSERT INTO `sys_oper_log` VALUES (181, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/hw_outbound_record', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 22:06:50', 542);
INSERT INTO `sys_oper_log` VALUES (182, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"hw_outbound_record\"}', NULL, 0, NULL, '2024-10-19 22:07:00', 153);
INSERT INTO `sys_oper_log` VALUES (183, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:48:42\",\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:48:42\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0},{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:48:42\",\"params\":{},\"recordId\":2,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:48:42\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', NULL, 1, '\n### Error updating database.  Cause: java.sql.SQLException: Field \'generate_date\' doesn\'t have a default value\n### The error may exist in URL [jar:file:/www/wwwroot/workspace/service/ruoyi-admin.jar!/BOOT-INF/classes!/mapper/business/OutboundRecordMapper.xml]\n### The error may involve com.ruoyi.business.mapper.OutboundRecordMapper.insertOutboundRecord-Inline\n### The error occurred while setting parameters\n### SQL: insert into hw_outbound_record          ( record_id,             waste_id,             waste_name,             storage_id,             storage_name,             waste_source_id,             waste_source_name,                                                    unit,             weight,                                       create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,             ?,             ?,             ?,             ?,                                                    ?,             ?,                                       ?,             ?,             ?,             ? )\n### Cause: java.sql.SQLException: Field \'generate_date\' doesn\'t have a default value\n; Field \'generate_date\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'generate_date\' doesn\'t have a default value', '2024-10-19 23:48:42', 164);
INSERT INTO `sys_oper_log` VALUES (184, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:50:25\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:50:25\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0},{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:50:25\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":2,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:50:25\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', NULL, 1, '\n### Error updating database.  Cause: java.sql.SQLException: Field \'print_type\' doesn\'t have a default value\n### The error may exist in URL [jar:file:/www/wwwroot/workspace/service/ruoyi-admin.jar!/BOOT-INF/classes!/mapper/business/OutboundRecordMapper.xml]\n### The error may involve com.ruoyi.business.mapper.OutboundRecordMapper.insertOutboundRecord-Inline\n### The error occurred while setting parameters\n### SQL: insert into hw_outbound_record          ( record_id,             waste_id,             waste_name,             storage_id,             storage_name,             waste_source_id,             waste_source_name,             generate_date,                                       unit,             weight,                                       create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,                                       ?,             ?,                                       ?,             ?,             ?,             ? )\n### Cause: java.sql.SQLException: Field \'print_type\' doesn\'t have a default value\n; Field \'print_type\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'print_type\' doesn\'t have a default value', '2024-10-19 23:50:25', 9);
INSERT INTO `sys_oper_log` VALUES (185, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:51:08\",\"generateDate\":\"2024-10-19\",\"params\":{},\"printType\":\"1\",\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:51:08\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0},{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:51:08\",\"generateDate\":\"2024-10-19\",\"params\":{},\"printType\":\"1\",\"recordId\":2,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:51:08\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', NULL, 1, '\n### Error updating database.  Cause: java.sql.SQLException: Field \'type\' doesn\'t have a default value\n### The error may exist in URL [jar:file:/www/wwwroot/workspace/service/ruoyi-admin.jar!/BOOT-INF/classes!/mapper/business/OutboundRecordMapper.xml]\n### The error may involve com.ruoyi.business.mapper.OutboundRecordMapper.insertOutboundRecord-Inline\n### The error occurred while setting parameters\n### SQL: insert into hw_outbound_record          ( record_id,             waste_id,             waste_name,             storage_id,             storage_name,             waste_source_id,             waste_source_name,             generate_date,             print_type,                          unit,             weight,                                       create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,                          ?,             ?,                                       ?,             ?,             ?,             ? )\n### Cause: java.sql.SQLException: Field \'type\' doesn\'t have a default value\n; Field \'type\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'type\' doesn\'t have a default value', '2024-10-19 23:51:08', 11);
INSERT INTO `sys_oper_log` VALUES (186, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:51:45\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:51:45\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0},{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:51:45\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":2,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:51:45\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', NULL, 1, '\n### Error updating database.  Cause: java.sql.SQLException: Field \'deal_method\' doesn\'t have a default value\n### The error may exist in URL [jar:file:/www/wwwroot/workspace/service/ruoyi-admin.jar!/BOOT-INF/classes!/mapper/business/OutboundRecordMapper.xml]\n### The error may involve com.ruoyi.business.mapper.OutboundRecordMapper.insertOutboundRecord-Inline\n### The error occurred while setting parameters\n### SQL: insert into hw_outbound_record          ( record_id,             waste_id,             waste_name,             storage_id,             storage_name,             waste_source_id,             waste_source_name,             generate_date,                                       unit,             weight,                                       create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,                                       ?,             ?,                                       ?,             ?,             ?,             ? )\n### Cause: java.sql.SQLException: Field \'deal_method\' doesn\'t have a default value\n; Field \'deal_method\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'deal_method\' doesn\'t have a default value', '2024-10-19 23:51:45', 8);
INSERT INTO `sys_oper_log` VALUES (187, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:53:47\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:53:47\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0},{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:53:47\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":2,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:53:47\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', NULL, 1, '\n### Error updating database.  Cause: java.sql.SQLException: Field \'deal_method\' doesn\'t have a default value\n### The error may exist in URL [jar:file:/www/wwwroot/workspace/service/ruoyi-admin.jar!/BOOT-INF/classes!/mapper/business/OutboundRecordMapper.xml]\n### The error may involve com.ruoyi.business.mapper.OutboundRecordMapper.insertOutboundRecord-Inline\n### The error occurred while setting parameters\n### SQL: insert into hw_outbound_record          ( record_id,             waste_id,             waste_name,             storage_id,             storage_name,             waste_source_id,             waste_source_name,             generate_date,                                       unit,             weight,                                       create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,                                       ?,             ?,                                       ?,             ?,             ?,             ? )\n### Cause: java.sql.SQLException: Field \'deal_method\' doesn\'t have a default value\n; Field \'deal_method\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'deal_method\' doesn\'t have a default value', '2024-10-19 23:53:47', 8);
INSERT INTO `sys_oper_log` VALUES (188, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:53:53\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:53:53\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0},{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:53:53\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":2,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:53:53\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', NULL, 1, '\n### Error updating database.  Cause: java.sql.SQLException: Field \'deal_method\' doesn\'t have a default value\n### The error may exist in URL [jar:file:/www/wwwroot/workspace/service/ruoyi-admin.jar!/BOOT-INF/classes!/mapper/business/OutboundRecordMapper.xml]\n### The error may involve com.ruoyi.business.mapper.OutboundRecordMapper.insertOutboundRecord-Inline\n### The error occurred while setting parameters\n### SQL: insert into hw_outbound_record          ( record_id,             waste_id,             waste_name,             storage_id,             storage_name,             waste_source_id,             waste_source_name,             generate_date,                                       unit,             weight,                                       create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,                                       ?,             ?,                                       ?,             ?,             ?,             ? )\n### Cause: java.sql.SQLException: Field \'deal_method\' doesn\'t have a default value\n; Field \'deal_method\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'deal_method\' doesn\'t have a default value', '2024-10-19 23:53:53', 9);
INSERT INTO `sys_oper_log` VALUES (189, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:54:05\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:54:05\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0},{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:54:05\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":2,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:54:05\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', NULL, 1, '\n### Error updating database.  Cause: java.sql.SQLException: Field \'deal_method\' doesn\'t have a default value\n### The error may exist in URL [jar:file:/www/wwwroot/workspace/service/ruoyi-admin.jar!/BOOT-INF/classes!/mapper/business/OutboundRecordMapper.xml]\n### The error may involve com.ruoyi.business.mapper.OutboundRecordMapper.insertOutboundRecord-Inline\n### The error occurred while setting parameters\n### SQL: insert into hw_outbound_record          ( record_id,             waste_id,             waste_name,             storage_id,             storage_name,             waste_source_id,             waste_source_name,             generate_date,                                       unit,             weight,                                       create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,                                       ?,             ?,                                       ?,             ?,             ?,             ? )\n### Cause: java.sql.SQLException: Field \'deal_method\' doesn\'t have a default value\n; Field \'deal_method\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'deal_method\' doesn\'t have a default value', '2024-10-19 23:54:05', 16);
INSERT INTO `sys_oper_log` VALUES (190, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:54:07\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:54:07\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0},{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:54:07\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":2,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:54:07\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', NULL, 1, '\n### Error updating database.  Cause: java.sql.SQLException: Field \'deal_method\' doesn\'t have a default value\n### The error may exist in URL [jar:file:/www/wwwroot/workspace/service/ruoyi-admin.jar!/BOOT-INF/classes!/mapper/business/OutboundRecordMapper.xml]\n### The error may involve com.ruoyi.business.mapper.OutboundRecordMapper.insertOutboundRecord-Inline\n### The error occurred while setting parameters\n### SQL: insert into hw_outbound_record          ( record_id,             waste_id,             waste_name,             storage_id,             storage_name,             waste_source_id,             waste_source_name,             generate_date,                                       unit,             weight,                                       create_by,             create_time,             update_by,             update_time )           values ( ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,                                       ?,             ?,                                       ?,             ?,             ?,             ? )\n### Cause: java.sql.SQLException: Field \'deal_method\' doesn\'t have a default value\n; Field \'deal_method\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'deal_method\' doesn\'t have a default value', '2024-10-19 23:54:07', 15);
INSERT INTO `sys_oper_log` VALUES (191, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:54:54\",\"generateDate\":\"2024-10-19\",\"id\":1,\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:54:54\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0},{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:54:54\",\"generateDate\":\"2024-10-19\",\"id\":2,\"params\":{},\"recordId\":2,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:54:54\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 23:54:54', 60);
INSERT INTO `sys_oper_log` VALUES (192, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-19 23:55:32\",\"generateDate\":\"2024-10-19\",\"id\":3,\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-19 23:55:32\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-19 23:55:32', 14);
INSERT INTO `sys_oper_log` VALUES (193, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-20 00:02:07\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 00:02:07\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', NULL, 1, '该入库记录已出库', '2024-10-20 00:02:08', 98);
INSERT INTO `sys_oper_log` VALUES (194, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-20 00:02:32\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 00:02:32\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', NULL, 1, '该入库记录已出库', '2024-10-20 00:02:32', 25);
INSERT INTO `sys_oper_log` VALUES (195, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-20 00:03:46\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 00:03:46\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', NULL, 1, '该入库记录已出库', '2024-10-20 00:03:46', 12);
INSERT INTO `sys_oper_log` VALUES (196, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-20 00:04:15\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 00:04:15\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', NULL, 1, '该入库记录已出库', '2024-10-20 00:04:15', 27);
INSERT INTO `sys_oper_log` VALUES (197, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-20 00:04:37\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 00:04:37\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', NULL, 1, '该入库记录已出库', '2024-10-20 00:04:37', 17);
INSERT INTO `sys_oper_log` VALUES (198, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-20 00:04:54\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 00:04:54\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', NULL, 1, '该入库记录已出库', '2024-10-20 00:04:54', 11);
INSERT INTO `sys_oper_log` VALUES (199, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-20 00:05:47\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 00:05:47\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', NULL, 1, '该入库记录已出库', '2024-10-20 00:05:47', 76);
INSERT INTO `sys_oper_log` VALUES (200, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-20 00:06:13\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 00:06:13\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', NULL, 1, '该入库记录已出库', '2024-10-20 00:06:13', 45);
INSERT INTO `sys_oper_log` VALUES (201, '出库记录', 1, 'com.ruoyi.business.controller.OutboundRecordController.addBatch()', 'POST', 1, 'admin', '研发部门', '/business/outbound_record/batch', '14.153.7.85', 'XX XX', '[{\"createBy\":\"admin\",\"createTime\":\"2024-10-20 00:06:20\",\"generateDate\":\"2024-10-19\",\"params\":{},\"recordId\":1,\"storageId\":3,\"storageName\":\"危废仓\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 00:06:20\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}]', NULL, 1, '该入库记录已出库', '2024-10-20 00:06:20', 13);
INSERT INTO `sys_oper_log` VALUES (202, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '14.153.7.85', 'XX XX', '{\"children\":[],\"component\":\"terminal/databoard/index\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"库存统计\",\"menuType\":\"C\",\"orderNum\":34,\"params\":{},\"parentId\":2039,\"path\":\"databoard\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-20 00:10:39', 119);
INSERT INTO `sys_oper_log` VALUES (203, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-20 09:53:47\",\"id\":12,\"params\":{},\"printType\":\"0\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"0\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 09:53:47\",\"wasteId\":17,\"wasteName\":\"废有机溶剂\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-20 09:53:46', 52);
INSERT INTO `sys_oper_log` VALUES (204, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-20 10:09:40\",\"id\":13,\"params\":{},\"printType\":\"0\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"1\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 10:09:40\",\"wasteId\":9,\"wasteName\":\"含油废液\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-20 10:09:40', 119);
INSERT INTO `sys_oper_log` VALUES (205, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.editBatch()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record/batch', '14.153.7.85', 'XX XX', '[{\"id\":13,\"params\":{},\"type\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 10:14:38\",\"weight\":null}]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-20 10:14:38', 162);
INSERT INTO `sys_oper_log` VALUES (206, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-20 10:15:33\",\"id\":14,\"params\":{},\"printType\":\"0\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"1\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 10:15:33\",\"wasteId\":8,\"wasteName\":\"含油污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-20 10:15:33', 10);
INSERT INTO `sys_oper_log` VALUES (207, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.add()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2024-10-20 10:15:50\",\"id\":15,\"params\":{},\"printType\":\"0\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓\",\"type\":\"1\",\"unit\":\"KG\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 10:15:50\",\"wasteId\":13,\"wasteName\":\"清池污泥\",\"wasteSourceId\":1,\"wasteSourceName\":\"-\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-20 10:15:50', 13);
INSERT INTO `sys_oper_log` VALUES (208, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"id\":15,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 10:16:10\",\"weight\":12.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-20 10:16:10', 9);
INSERT INTO `sys_oper_log` VALUES (209, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.editBatch()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record/batch', '14.153.7.85', 'XX XX', '[{\"id\":15,\"params\":{},\"type\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 10:16:45\",\"weight\":null},{\"id\":14,\"params\":{},\"type\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 10:16:45\",\"weight\":null}]', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-20 10:16:45', 14);
INSERT INTO `sys_oper_log` VALUES (210, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.7.85', 'XX XX', '{\"id\":15,\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-10-20 10:17:29\",\"weight\":null}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-20 10:17:29', 23);
INSERT INTO `sys_oper_log` VALUES (211, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"warehouse_record\",\"className\":\"WarehouseRecord\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":95,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:48\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2024-10-11 18:34:18\",\"usableColumn\":false},{\"capJavaField\":\"WasteId\",\"columnComment\":\"危废编号\",\"columnId\":96,\"columnName\":\"waste_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:48\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"wasteId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2024-10-11 18:34:18\",\"usableColumn\":false},{\"capJavaField\":\"WasteName\",\"columnComment\":\"危废名称\",\"columnId\":97,\"columnName\":\"waste_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:48\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"wasteName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2024-10-11 18:34:18\",\"usableColumn\":false},{\"capJavaField\":\"StorageId\",\"columnComment\":\"贮存设备编号\",\"columnId\":98,\"columnName\":\"storage_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:48\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-20 10:23:03', 663);
INSERT INTO `sys_oper_log` VALUES (212, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"outbound_record\",\"className\":\"OutboundRecord\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":69,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:47\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"updateTime\":\"2024-10-19 22:06:49\",\"usableColumn\":false},{\"capJavaField\":\"RecordId\",\"columnComment\":\"入库记录id\",\"columnId\":178,\"columnName\":\"record_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"\",\"createTime\":\"2024-10-19 22:06:49\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"recordId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"WasteId\",\"columnComment\":\"危废编号\",\"columnId\":70,\"columnName\":\"waste_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:47\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"wasteId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"updateTime\":\"2024-10-19 22:06:49\",\"usableColumn\":false},{\"capJavaField\":\"WasteName\",\"columnComment\":\"危废名称\",\"columnId\":71,\"columnName\":\"waste_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-10-01 05:11:47\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"i', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-20 10:23:13', 591);
INSERT INTO `sys_oper_log` VALUES (213, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/hw_platform_config', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-20 10:42:57', 10404);
INSERT INTO `sys_oper_log` VALUES (214, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/hw_platform_config', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-20 10:43:07', 235);
INSERT INTO `sys_oper_log` VALUES (215, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/hw_platform_config', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-10-20 20:56:11', 264);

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
INSERT INTO `sys_post` VALUES (1, 'ceo', '董事长', 1, '0', 'admin', '2024-09-22 12:35:15', '', NULL, '');
INSERT INTO `sys_post` VALUES (2, 'se', '项目经理', 2, '0', 'admin', '2024-09-22 12:35:15', '', NULL, '');
INSERT INTO `sys_post` VALUES (3, 'hr', '人力资源', 3, '0', 'admin', '2024-09-22 12:35:15', '', NULL, '');
INSERT INTO `sys_post` VALUES (4, 'user', '普通员工', 4, '0', 'admin', '2024-09-22 12:35:15', '', NULL, '');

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
INSERT INTO `sys_role` VALUES (1, '超级管理员', 'admin', 1, '1', 1, 1, '0', '0', 'admin', '2024-09-22 12:35:15', '', NULL, '超级管理员');
INSERT INTO `sys_role` VALUES (2, '普通角色', 'common', 2, '2', 1, 1, '0', '0', 'admin', '2024-09-22 12:35:15', '', NULL, '普通角色');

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
-- Table structure for sys_tenant
-- ----------------------------
DROP TABLE IF EXISTS `sys_tenant`;
CREATE TABLE `sys_tenant`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '租户编号',
  `tenant_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户名称',
  `jdbc_url` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '数据库链接',
  `jdbc_username` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '数据库用户名',
  `jdbc_password` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '数据库密码',
  `expire_date` datetime NOT NULL COMMENT '过期时间',
  `status` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '状态',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `tenant_name`(`tenant_name`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '租户信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_tenant
-- ----------------------------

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
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, NULL, 103, 'admin', '管理员', '00', 'peng_hongru@163.com', '15888888888', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2024-10-20 10:57:20', 'admin', '2024-09-22 12:35:15', '', '2024-10-20 10:57:19', '管理员');
INSERT INTO `sys_user` VALUES (2, NULL, 105, 'test', '测试员', '00', 'peng_hongru@163.com', '15666666666', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2024-09-22 12:35:15', 'admin', '2024-09-22 12:35:15', '', NULL, '测试员');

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
