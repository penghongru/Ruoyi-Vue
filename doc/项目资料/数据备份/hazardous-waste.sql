/*
 Navicat Premium Data Transfer

 Source Server         : 危废-云端
 Source Server Type    : MySQL
 Source Server Version : 50744 (5.7.44-log)
 Source Host           : 47.107.230.14:3306
 Source Schema         : hazardous-waste

 Target Server Type    : MySQL
 Target Server Version : 50744 (5.7.44-log)
 File Encoding         : 65001

 Date: 13/03/2025 17:00:23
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
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'Blob类型的触发器表' ROW_FORMAT = DYNAMIC;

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
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '日历信息表' ROW_FORMAT = DYNAMIC;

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
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'Cron类型的触发器表' ROW_FORMAT = DYNAMIC;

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
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '已触发的触发器表' ROW_FORMAT = DYNAMIC;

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
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '任务详细信息表' ROW_FORMAT = DYNAMIC;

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
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '存储的悲观锁信息表' ROW_FORMAT = DYNAMIC;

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
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '暂停的触发器表' ROW_FORMAT = DYNAMIC;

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
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '调度器状态表' ROW_FORMAT = DYNAMIC;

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
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '简单触发器的信息表' ROW_FORMAT = DYNAMIC;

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
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '同步机制的行锁表' ROW_FORMAT = DYNAMIC;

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
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '触发器详细信息表' ROW_FORMAT = DYNAMIC;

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
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gen_table
-- ----------------------------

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
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表字段' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------

-- ----------------------------
-- Table structure for hw_outbound_record
-- ----------------------------
DROP TABLE IF EXISTS `hw_outbound_record`;
CREATE TABLE `hw_outbound_record`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `platform_config_id` bigint(20) NULL DEFAULT NULL COMMENT '平台id',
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
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '出库记录表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of hw_outbound_record
-- ----------------------------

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
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '平台配置表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of hw_platform_config
-- ----------------------------
INSERT INTO `hw_platform_config` VALUES (5, '1,4', '浙江', '{\"enterprise\":\"宁波弗迪电池有限公司\",\"tpOpenId\":\"gm1504c49ukaoo2a19adut0vxyspe91s\",\"tpwUserName\":\"xuyanglong\",\"bciOpenId\":\"kd1s9ve1j4igcqes2k9snt7nxmharbv9\",\"bciName\":\"宁波弗迪电池有限公司\",\"ckjbr\":\"徐洋龙\",\"ysjbr\":\"徐洋龙\",\"zcjbr\":\"徐洋龙\"}', '宁波弗迪电池有限公司', 'admin', '2025-02-20 14:10:10', 'admin', '2025-02-20 14:14:54');

-- ----------------------------
-- Table structure for hw_storage
-- ----------------------------
DROP TABLE IF EXISTS `hw_storage`;
CREATE TABLE `hw_storage`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `platform_config_id` bigint(20) NULL DEFAULT NULL COMMENT '平台id',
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
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '贮存表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of hw_storage
-- ----------------------------
INSERT INTO `hw_storage` VALUES (2, 5, '764221', '危废仓库', '1', '', '', 'TW001', '', '', '', '', '', '', '', '浙江', '{\"id\":764221,\"wpsSsbm\":\"TW001\",\"wpsSsmc\":\"危废仓库\",\"wpsZcsslx\":\"1\"}', '', NULL, '', NULL);
INSERT INTO `hw_storage` VALUES (3, 5, '764222', '危废仓库', '1', '', '', 'TW001', '', '', '', '', '', '', '', '浙江', '{\"id\":764222,\"wpsSsbm\":\"TW001\",\"wpsSsmc\":\"危废仓库\",\"wpsZcsslx\":\"1\"}', '', NULL, '', NULL);
INSERT INTO `hw_storage` VALUES (4, 5, '764223', '危废仓库', '1', '', '', 'TW001', '', '', '', '', '', '', '', '浙江', '{\"id\":764223,\"wpsSsbm\":\"TW001\",\"wpsSsmc\":\"危废仓库\",\"wpsZcsslx\":\"1\"}', '', NULL, '', NULL);
INSERT INTO `hw_storage` VALUES (5, 5, '808198', '危废仓库', '1', '', '', 'TW002', '', '', '', '', '', '', '', '浙江', '{\"id\":808198,\"wpsSsbm\":\"TW002\",\"wpsSsmc\":\"危废仓库\",\"wpsZcsslx\":\"1\"}', '', NULL, '', NULL);
INSERT INTO `hw_storage` VALUES (6, 5, '809078', '危废仓库', '1', '', '', 'TW001', '', '', '', '', '', '', '', '浙江', '{\"id\":809078,\"wpsSsbm\":\"TW001\",\"wpsSsmc\":\"危废仓库\",\"wpsZcsslx\":\"1\"}', '', NULL, '', NULL);
INSERT INTO `hw_storage` VALUES (7, 5, '809081', '危废仓库', '1', '', '', 'TW002', '', '', '', '', '', '', '', '浙江', '{\"id\":809081,\"wpsSsbm\":\"TW002\",\"wpsSsmc\":\"危废仓库\",\"wpsZcsslx\":\"1\"}', '', NULL, '', NULL);
INSERT INTO `hw_storage` VALUES (8, 5, '809082', '危废仓库', '1', '', '', 'TW001', '', '', '', '', '', '', '', '浙江', '{\"id\":809082,\"wpsSsbm\":\"TW001\",\"wpsSsmc\":\"危废仓库\",\"wpsZcsslx\":\"1\"}', '', NULL, '', NULL);
INSERT INTO `hw_storage` VALUES (9, 5, '809083', '危废仓库', '1', '', '', 'TW002', '', '', '', '', '', '', '', '浙江', '{\"id\":809083,\"wpsSsbm\":\"TW002\",\"wpsSsmc\":\"危废仓库\",\"wpsZcsslx\":\"1\"}', '', NULL, '', NULL);
INSERT INTO `hw_storage` VALUES (10, 5, '809084', '危废仓库', '1', '', '', 'TW002', '', '', '', '', '', '', '', '浙江', '{\"id\":809084,\"wpsSsbm\":\"TW002\",\"wpsSsmc\":\"危废仓库\",\"wpsZcsslx\":\"1\"}', '', NULL, '', NULL);
INSERT INTO `hw_storage` VALUES (11, 5, '809085', '危废仓库', '1', '', '', 'TW001', '', '', '', '', '', '', '', '浙江', '{\"id\":809085,\"wpsSsbm\":\"TW001\",\"wpsSsmc\":\"危废仓库\",\"wpsZcsslx\":\"1\"}', '', NULL, '', NULL);
INSERT INTO `hw_storage` VALUES (12, 5, '809086', '危废仓库', '1', '', '', 'TW002', '', '', '', '', '', '', '', '浙江', '{\"id\":809086,\"wpsSsbm\":\"TW002\",\"wpsSsmc\":\"危废仓库\",\"wpsZcsslx\":\"1\"}', '', NULL, '', NULL);
INSERT INTO `hw_storage` VALUES (13, 5, '809087', '危废仓库', '1', '', '', 'TW001', '', '', '', '', '', '', '', '浙江', '{\"id\":809087,\"wpsSsbm\":\"TW001\",\"wpsSsmc\":\"危废仓库\",\"wpsZcsslx\":\"1\"}', '', NULL, '', NULL);
INSERT INTO `hw_storage` VALUES (14, 5, '809088', '危废仓库', '1', '', '', 'TW001', '', '', '', '', '', '', '', '浙江', '{\"id\":809088,\"wpsSsbm\":\"TW001\",\"wpsSsmc\":\"危废仓库\",\"wpsZcsslx\":\"1\"}', '', NULL, '', NULL);
INSERT INTO `hw_storage` VALUES (15, 5, '809089', '危废仓库', '1', '', '', 'TW002', '', '', '', '', '', '', '', '浙江', '{\"id\":809089,\"wpsSsbm\":\"TW002\",\"wpsSsmc\":\"危废仓库\",\"wpsZcsslx\":\"1\"}', '', NULL, '', NULL);

-- ----------------------------
-- Table structure for hw_warehouse_record
-- ----------------------------
DROP TABLE IF EXISTS `hw_warehouse_record`;
CREATE TABLE `hw_warehouse_record`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `platform_config_id` bigint(20) NULL DEFAULT NULL COMMENT '平台id',
  `waste_id` bigint(20) NOT NULL COMMENT '危废编号',
  `waste_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '危废名称',
  `storage_id` bigint(20) NOT NULL COMMENT '贮存设备编号',
  `storage_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '贮存设备名称',
  `waste_source_id` bigint(20) NOT NULL DEFAULT -1 COMMENT '产废源编号',
  `waste_source_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '-' COMMENT '产废源名称',
  `generate_date` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '产生时间',
  `print_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '标签打印配置',
  `type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '入库类型: 0-立即入库;1-稍后入库',
  `status` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '状态',
  `unit` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '单位',
  `weight` double NOT NULL COMMENT '重量',
  `upload_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '上报信息',
  `dept_part_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '台账部门id-浙江平台',
  `package_count` int(11) NULL DEFAULT 0 COMMENT '包装数量',
  `remark` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 17 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '入库记录表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of hw_warehouse_record
-- ----------------------------
INSERT INTO `hw_warehouse_record` VALUES (4, 5, 37, '有机树脂类废物', 2, '危废仓库', 227, '设备日常运行维护', '2025-02-27 15:22:56', '0', '1', '1', '吨', 0.008, NULL, NULL, 0, NULL, '宁波弗迪电池有限公司', '2025-02-27 15:22:56', '宁波弗迪电池有限公司', '2025-02-27 15:22:56');
INSERT INTO `hw_warehouse_record` VALUES (10, 5, 37, '有机树脂类废物', 2, '危废仓库', 227, '设备日常运行维护', '2025-02-27 16:38:09', '3', '0', '1', '吨', 0.008, '{\"id\":6965130,\"wlpgId\":1933904,\"bciId\":68930,\"wpiId\":636638,\"wlprBatchCode\":\"HWCS02131740645489624758\",\"wlprProduce\":0.008,\"wlprJldw\":1,\"wlprBcode\":\"HW13\",\"wlprScode\":\"900-014-13\",\"wlprName\":\"有机树脂类废物\",\"wlprShape\":\"S\",\"wlprScssbm\":\"MF0006\",\"wlprRqbzbm\":\"TW001\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"徐洋龙\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-02-27 16:38:09\",\"wlprCreator\":\"宁波弗迪电池有限公司\",\"wlprCreateTime\":\"2025-02-27 16:38:09\",\"wlprNumberCode\":\"91330283MA2827NF7X9000141320250227006\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK02131740645490311168\",\"wlerEntry\":0.008000,\"wlerEntryTime\":\"2025-02-27 16:38:10\",\"wlerZcssbm\":\"TW001\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"吴文骏\",\"wlerZcjbr\":\"成丹\",\"wlerStatus\":1,\"wlerShape\":\"S\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-02-27 16:38:10\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330283MA2827NF7X9000141320250227002\",\"wlerComponents\":\"有机树脂类废物\",\"wlerHarmfulIngredient\":\"聚氨酯\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"9d4bf3fa527c4fc194eaade1a96436e3\",\"wlerBqgjsxm\":\"GF282F2A28282D2A2E29222B2A29292A2A2A2A2A2B1A\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GF282F2A28282D2A2E29222B2A29292A2A2A2A2A2B1A\\\"}\",\"wlerType\":1}', NULL, 0, NULL, '宁波弗迪电池有限公司', '2025-02-27 16:38:09', '宁波弗迪电池有限公司', '2025-02-27 16:38:09');
INSERT INTO `hw_warehouse_record` VALUES (11, 5, 37, '有机树脂类废物', 2, '危废仓库', 227, '设备日常运行维护', '2025-02-27 16:38:33', '3', '0', '1', '吨', 0.008, '{\"id\":6965139,\"wlpgId\":1933904,\"bciId\":68930,\"wpiId\":636638,\"wlprBatchCode\":\"HWCS02131740645511633074\",\"wlprProduce\":0.008,\"wlprJldw\":1,\"wlprBcode\":\"HW13\",\"wlprScode\":\"900-014-13\",\"wlprName\":\"有机树脂类废物\",\"wlprShape\":\"S\",\"wlprScssbm\":\"MF0006\",\"wlprRqbzbm\":\"TW001\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"徐洋龙\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-02-27 16:38:31\",\"wlprCreator\":\"宁波弗迪电池有限公司\",\"wlprCreateTime\":\"2025-02-27 16:38:31\",\"wlprNumberCode\":\"91330283MA2827NF7X9000141320250227007\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK02131740645512183713\",\"wlerEntry\":0.008000,\"wlerEntryTime\":\"2025-02-27 16:38:32\",\"wlerZcssbm\":\"TW001\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"吴文骏\",\"wlerZcjbr\":\"成丹\",\"wlerStatus\":1,\"wlerShape\":\"S\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-02-27 16:38:32\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330283MA2827NF7X9000141320250227003\",\"wlerComponents\":\"有机树脂类废物\",\"wlerHarmfulIngredient\":\"聚氨酯\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"91125340ba8d466e8aa3f1091e20ca24\",\"wlerBqgjsxm\":\"GF8582878585808783848F84858484878787878786B7\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GF8582878585808783848F84858484878787878786B7\\\"}\",\"wlerType\":1}', NULL, 0, NULL, '宁波弗迪电池有限公司', '2025-02-27 16:38:34', '宁波弗迪电池有限公司', '2025-02-27 16:38:34');
INSERT INTO `hw_warehouse_record` VALUES (13, 5, 34, '废冷冻机油', 2, '危废仓库', 227, '设备日常运行维护', '2025-02-27 16:59:42', '0', '0', '1', '吨', 0, '{\"id\":6965377,\"wlpgId\":1933904,\"bciId\":68930,\"wpiId\":636638,\"wlprBatchCode\":\"HWCS02131740646783750501\",\"wlprProduce\":0.0,\"wlprJldw\":1,\"wlprBcode\":\"HW13\",\"wlprScode\":\"900-014-13\",\"wlprName\":\"有机树脂类废物\",\"wlprShape\":\"L\",\"wlprScssbm\":\"MF0006\",\"wlprRqbzbm\":\"TW001\",\"wlprPackType\":1,\"wlprPackNum\":1,\"wlprJbr\":\"徐洋龙\",\"wlprStatus\":0,\"wlprQx\":1,\"wlprIsUpload\":0,\"wlprProduceTime\":\"2025-02-27 16:59:43\",\"wlprCreator\":\"admin\",\"wlprCreateTime\":\"2025-02-27 16:59:43\",\"wlprNumberCode\":\"91330283MA2827NF7X9000141320250227011\",\"wldbEndFrom\":1,\"wlerBatchCode\":\"HWRK02131740646784270993\",\"wlerEntry\":0.000000,\"wlerEntryTime\":\"2025-02-27 16:59:44\",\"wlerZcssbm\":\"TW001\",\"wlerZcsslx\":1,\"wlerYsjbr\":\"吴文骏\",\"wlerZcjbr\":\"成丹\",\"wlerStatus\":1,\"wlerShape\":\"L\",\"wlerIsUpload\":0,\"wlerCreator\":\"jhself\",\"wlerCreateTime\":\"2025-02-27 16:59:44\",\"wlerAddress\":\"\",\"wlerNumberCode\":\"91330283MA2827NF7X9000141320250227007\",\"wlerComponents\":\"废冷冻机油\",\"wlerHarmfulIngredient\":\"重金属、苯\",\"wlerMattersNeedingAttention\":\"密封保存\",\"wlerDataId\":\"61c6299113d4434985686f580190c7d8\",\"wlerBqgjsxm\":\"GF282F2A28282D2A2E2F232E2E29292A2A2A2A2A281A\",\"wlerEwmwb\":\"{\\\"ewmwb\\\":\\\"GF282F2A28282D2A2E2F232E2E29292A2A2A2A2A281A\\\"}\",\"wlerType\":1}', NULL, 0, '123', 'admin', '2025-02-27 16:59:42', 'admin', '2025-02-27 16:59:42');
INSERT INTO `hw_warehouse_record` VALUES (14, 5, 34, '废冷冻机油', 2, '危废仓库', 228, '设备日常运行维护', '2025-03-11 17:05:46', '0', '1', '1', '吨', 0, NULL, NULL, 0, '123', 'admin', '2025-03-11 17:05:47', 'admin', '2025-03-11 17:05:47');
INSERT INTO `hw_warehouse_record` VALUES (15, 5, 34, '废冷冻机油', 3, '危废仓库', 228, '设备日常运行维护', '2025-03-11 17:54:27', '0', '1', '1', '吨', 0, NULL, NULL, 0, '12', 'admin', '2025-03-11 17:54:28', 'admin', '2025-03-11 17:54:28');
INSERT INTO `hw_warehouse_record` VALUES (16, 5, 34, '废冷冻机油', 3, '危废仓库', 228, '设备日常运行维护', '2025-03-11 17:54:32', '0', '1', '1', '吨', 0, NULL, NULL, 0, '12', 'admin', '2025-03-11 17:54:33', 'admin', '2025-03-11 17:54:33');

-- ----------------------------
-- Table structure for hw_waste
-- ----------------------------
DROP TABLE IF EXISTS `hw_waste`;
CREATE TABLE `hw_waste`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `platform_config_id` bigint(20) NULL DEFAULT NULL COMMENT '平台id',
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
  `main_components` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '主要成分-江西,湖南,安徽平台',
  `danger_situation` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '危险情况-江西,湖南,安徽平台',
  `emergency_measure` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '注意事项-江西,湖南,安徽平台',
  `production_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产生设施编码',
  `production_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产生设施名称',
  `container_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '容器编码',
  `container_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '容器类型-江西,湖南,安徽平台',
  `container_material` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '容器材质-江西,湖南,安徽平台',
  `container_size` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '容器容量-江西,湖南,安徽平台',
  `flag` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '平台标识',
  `platform_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '平台数据',
  `available` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否可用',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 48 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '危废表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of hw_waste
-- ----------------------------
INSERT INTO `hw_waste` VALUES (34, 5, '', '废冷冻机油', 'HW08', '900-219-08', '重金属、苯', 'T,I', '636638', '1933902', 'L', '11', '', '冷冻机油', '', '冷冻机油', NULL, NULL, NULL, '9', '2', '9', '浙江', '{\"id\":3519952,\"wpiId\":636638,\"wlpgId\":1933902,\"wpdType\":11,\"wpdBcode\":\"HW08\",\"wpdScode\":\"900-219-08\",\"wpdName\":\"废冷冻机油\",\"wpdHarmful\":\"重金属、苯\",\"wpdFeature\":\"T,I\"}', 'Y', '', NULL, '宁波弗迪电池有限公司', '2025-02-23 11:11:22');
INSERT INTO `hw_waste` VALUES (35, 5, '', '冷水机清洗废水', 'HW09', '900-005-09', '有机磷、杀菌剂', 'T', '636638', '1933903', '', '11', '', '', '', '', NULL, NULL, NULL, '', '', '', '浙江', '{\"id\":3520145,\"wpiId\":636638,\"wlpgId\":1933903,\"wpdType\":11,\"wpdBcode\":\"HW09\",\"wpdScode\":\"900-005-09\",\"wpdName\":\"冷水机清洗废水\",\"wpdHarmful\":\"有机磷、杀菌剂\",\"wpdFeature\":\"T\"}', NULL, '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (36, 5, '', '废胶杂物', 'HW13', '900-014-13', '聚氨酯', 'T', '636638', '1903909', 'SS', '11', '', '灌封胶                    ', '', '端乙烯基聚二甲基硅氧烷、氧化铝、氢氧化铝', NULL, NULL, NULL, '1', '2', '2', '浙江', '{\"id\":3519081,\"wpiId\":636638,\"wlpgId\":1903909,\"wpdType\":11,\"wpdBcode\":\"HW13\",\"wpdScode\":\"900-014-13\",\"wpdName\":\"废胶杂物\",\"wpdHarmful\":\"聚氨酯\",\"wpdFeature\":\"T\"}', 'Y', '', NULL, '宁波弗迪电池有限公司', '2025-02-23 11:22:25');
INSERT INTO `hw_waste` VALUES (37, 5, '', '有机树脂类废物', 'HW13', '900-014-13', '聚氨酯', 'T', '636638', '1933904', '', '11', '', '灌封胶', '', '端乙烯基聚二甲基硅氧烷、氧化铝、氢氧化铝', NULL, NULL, NULL, '2', '2', '3', '浙江', '{\"id\":3475386,\"wpiId\":636638,\"wlpgId\":1933904,\"wpdType\":11,\"wpdBcode\":\"HW13\",\"wpdScode\":\"900-014-13\",\"wpdName\":\"有机树脂类废物\",\"wpdHarmful\":\"聚氨酯\",\"wpdFeature\":\"T\"}', 'Y', '', NULL, '宁波弗迪电池有限公司', '2025-02-23 11:21:06');
INSERT INTO `hw_waste` VALUES (38, 5, '', '研磨废水', 'HW17', '336-064-17', '重金属', 'T,C', '636638', '1933905', 'L', '11', '', '水、铁、陶瓷磨颗粒', '', '金属微粒', NULL, NULL, NULL, '2', '2', '4', '浙江', '{\"id\":3520276,\"wpiId\":636638,\"wlpgId\":1933905,\"wpdType\":11,\"wpdBcode\":\"HW17\",\"wpdScode\":\"336-064-17\",\"wpdName\":\"研磨废水\",\"wpdHarmful\":\"重金属\",\"wpdFeature\":\"T,C\"}', 'Y', '', NULL, '宁波弗迪电池有限公司', '2025-02-23 11:00:09');
INSERT INTO `hw_waste` VALUES (39, 5, '', '废灯管', 'HW29', '900-023-29', '汞、重金属', 'T', '636638', '1933906', '', '11', '', '', '', '', NULL, NULL, NULL, '', '', '', '浙江', '{\"id\":3520183,\"wpiId\":636638,\"wlpgId\":1933906,\"wpdType\":11,\"wpdBcode\":\"HW29\",\"wpdScode\":\"900-023-29\",\"wpdName\":\"废灯管\",\"wpdHarmful\":\"汞、重金属\",\"wpdFeature\":\"T\"}', NULL, '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (40, 5, '', '废铅蓄电池', 'HW31', '900-052-31', '重金属', 'T,C', '636638', '1933907', 'S', '11', '', '铝蓄电池', '', '铝、酸碱电解液', NULL, NULL, NULL, '9', '9', '9', '浙江', '{\"id\":3520184,\"wpiId\":636638,\"wlpgId\":1933907,\"wpdType\":11,\"wpdBcode\":\"HW31\",\"wpdScode\":\"900-052-31\",\"wpdName\":\"废铅蓄电池\",\"wpdHarmful\":\"重金属\",\"wpdFeature\":\"T,C\"}', 'Y', '', NULL, '宁波弗迪电池有限公司', '2025-02-23 11:09:36');
INSERT INTO `hw_waste` VALUES (41, 5, '', '废酸液', 'HW34', '900-304-34', '强酸，重金属离子', 'C', '636638', '1933908', '', '11', '', '', '', '', NULL, NULL, NULL, '', '', '', '浙江', '{\"id\":3475387,\"wpiId\":636638,\"wlpgId\":1933908,\"wpdType\":11,\"wpdBcode\":\"HW34\",\"wpdScode\":\"900-304-34\",\"wpdName\":\"废酸液\",\"wpdHarmful\":\"强酸，重金属离子\",\"wpdFeature\":\"C\"}', NULL, '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (42, 5, '', '废碱液', 'HW35', '900-352-35', '氢氧化钠', 'C', '636638', '1933909', '', '11', '', '', '', '', NULL, NULL, NULL, '', '', '', '浙江', '{\"id\":3520290,\"wpiId\":636638,\"wlpgId\":1933909,\"wpdType\":11,\"wpdBcode\":\"HW35\",\"wpdScode\":\"900-352-35\",\"wpdName\":\"废碱液\",\"wpdHarmful\":\"氢氧化钠\",\"wpdFeature\":\"C\"}', NULL, '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (43, 5, '', '废弃活性炭', 'HW49', '900-039-49', '重金属、有机物', 'T', '636638', '1933910', '', '11', '', '', '', '', NULL, NULL, NULL, '', '', '', '浙江', '{\"id\":3520199,\"wpiId\":636638,\"wlpgId\":1933910,\"wpdType\":11,\"wpdBcode\":\"HW49\",\"wpdScode\":\"900-039-49\",\"wpdName\":\"废弃活性炭\",\"wpdHarmful\":\"重金属、有机物\",\"wpdFeature\":\"T\"}', NULL, '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (44, 5, '', '废包装桶', 'HW49', '900-041-49', '聚氨酯', 'T,In', '636638', '1933911', '', '11', '', '灌封胶、酒精、油漆', '', '端乙烯基聚二甲基硅氧烷、氧化铝、氢氧化铝、乙醇、油漆', NULL, NULL, NULL, '9', '2', '9', '浙江', '{\"id\":3475388,\"wpiId\":636638,\"wlpgId\":1933911,\"wpdType\":11,\"wpdBcode\":\"HW49\",\"wpdScode\":\"900-041-49\",\"wpdName\":\"废包装桶\",\"wpdHarmful\":\"聚氨酯\",\"wpdFeature\":\"T,In\"}', 'Y', '', NULL, '宁波弗迪电池有限公司', '2025-02-23 11:30:46');
INSERT INTO `hw_waste` VALUES (45, 5, '', '废过滤网', 'HW49', '900-041-49', '重金属、苯', 'T,In', '636638', '1933912', '', '11', '', '', '', '', NULL, NULL, NULL, '', '', '', '浙江', '{\"id\":3520206,\"wpiId\":636638,\"wlpgId\":1933912,\"wpdType\":11,\"wpdBcode\":\"HW49\",\"wpdScode\":\"900-041-49\",\"wpdName\":\"废过滤网\",\"wpdHarmful\":\"重金属、苯\",\"wpdFeature\":\"T,In\"}', NULL, '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (46, 5, '', '废电路板', 'HW49', '900-045-49', '重金属', 'T', '636638', '1933913', '', '11', '', '', '', '', NULL, NULL, NULL, '', '', '', '浙江', '{\"id\":3520238,\"wpiId\":636638,\"wlpgId\":1933913,\"wpdType\":11,\"wpdBcode\":\"HW49\",\"wpdScode\":\"900-045-49\",\"wpdName\":\"废电路板\",\"wpdHarmful\":\"重金属\",\"wpdFeature\":\"T\"}', NULL, '', NULL, '', NULL);
INSERT INTO `hw_waste` VALUES (47, 5, '', '实验室废物(盐雾废水)', 'HW49', '900-047-49', '金属盐', 'T,C', '636638', '1933914', '', '11', '', '', '', '', NULL, NULL, NULL, '', '', '', '浙江', '{\"id\":3520256,\"wpiId\":636638,\"wlpgId\":1933914,\"wpdType\":11,\"wpdBcode\":\"HW49\",\"wpdScode\":\"900-047-49\",\"wpdName\":\"实验室废物(盐雾废水)\",\"wpdHarmful\":\"金属盐\",\"wpdFeature\":\"T,C\"}', NULL, '', NULL, '', NULL);

-- ----------------------------
-- Table structure for hw_waste_source
-- ----------------------------
DROP TABLE IF EXISTS `hw_waste_source`;
CREATE TABLE `hw_waste_source`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `platform_config_id` bigint(20) NULL DEFAULT NULL COMMENT '平台id',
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
  `status` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '状态',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 241 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '产废源表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of hw_waste_source
-- ----------------------------
INSERT INTO `hw_waste_source` VALUES (227, 5, '901159', '设备日常运行维护', 'MF0006', '', '', '冷冻机维护保养', '2.000000', '浙江', '{\"id\":901159,\"wpdfSsbm\":\"MF0006\",\"wpdfSsmc\":\"设备日常运行维护\",\"wpdfDycfhjmc\":\"冷冻机维护保养\",\"wpdfProduce\":2.000000}', '', NULL, '', NULL, NULL);
INSERT INTO `hw_waste_source` VALUES (228, 5, '901219', '设备日常运行维护', 'MF0006', '', '', '清洗冷水机', '2.000000', '浙江', '{\"id\":901219,\"wpdfSsbm\":\"MF0006\",\"wpdfSsmc\":\"设备日常运行维护\",\"wpdfDycfhjmc\":\"清洗冷水机\",\"wpdfProduce\":2.000000}', '', NULL, '', NULL, NULL);
INSERT INTO `hw_waste_source` VALUES (229, 5, '900289', '热压机,卷绕机,喷金机,赋能机,自动焊接机,灌封机,烤箱', 'MF0001', '', '', '灌封、热压', '160.000000', '浙江', '{\"id\":900289,\"wpdfSsbm\":\"MF0001\",\"wpdfSsmc\":\"热压机,卷绕机,喷金机,赋能机,自动焊接机,灌封机,烤箱\",\"wpdfDycfhjmc\":\"灌封、热压\",\"wpdfProduce\":160.000000}', '', NULL, '', NULL, NULL);
INSERT INTO `hw_waste_source` VALUES (230, 5, '900251', '热压机、组装线', 'MF0005', '', '', '灌封', '720.000000', '浙江', '{\"id\":900251,\"wpdfSsbm\":\"MF0005\",\"wpdfSsmc\":\"热压机、组装线\",\"wpdfDycfhjmc\":\"灌封\",\"wpdfProduce\":720.000000}', '', NULL, '', NULL, NULL);
INSERT INTO `hw_waste_source` VALUES (231, 5, '901359', '高温钎焊炉,自动化机械手,激光焊接机,自动氦气检漏,自动充气封口设备', 'MF0002', '', '', '继电器研磨处理排放', '10.000000', '浙江', '{\"id\":901359,\"wpdfSsbm\":\"MF0002\",\"wpdfSsmc\":\"高温钎焊炉,自动化机械手,激光焊接机,自动氦气检漏,自动充气封口设备\",\"wpdfDycfhjmc\":\"继电器研磨处理排放\",\"wpdfProduce\":10.000000}', '', NULL, '', NULL, NULL);
INSERT INTO `hw_waste_source` VALUES (232, 5, '901263', '设备日常运行维护', 'MF0006', '', '', '灯具维护', '1.000000', '浙江', '{\"id\":901263,\"wpdfSsbm\":\"MF0006\",\"wpdfSsmc\":\"设备日常运行维护\",\"wpdfDycfhjmc\":\"灯具维护\",\"wpdfProduce\":1.000000}', '', NULL, '', NULL, NULL);
INSERT INTO `hw_waste_source` VALUES (233, 5, '901285', '设备日常运行维护', 'MF0006', '', '', '叉车电池更换', '8.000000', '浙江', '{\"id\":901285,\"wpdfSsbm\":\"MF0006\",\"wpdfSsmc\":\"设备日常运行维护\",\"wpdfDycfhjmc\":\"叉车电池更换\",\"wpdfProduce\":8.000000}', '', NULL, '', NULL, NULL);
INSERT INTO `hw_waste_source` VALUES (234, 5, '900254', '拧紧设备,高低压连接器,绝缘耐压测试仪', 'MF0004', '', '', '清洗', '20.000000', '浙江', '{\"id\":900254,\"wpdfSsbm\":\"MF0004\",\"wpdfSsmc\":\"拧紧设备,高低压连接器,绝缘耐压测试仪\",\"wpdfDycfhjmc\":\"清洗\",\"wpdfProduce\":20.000000}', '', NULL, '', NULL, NULL);
INSERT INTO `hw_waste_source` VALUES (235, 5, '901379', '高温钎焊炉,自动化机械手,激光焊接机,自动氦气检漏,自动充气封口设备', 'MF0002', '', '', '氢氧化钠溶液清洗钢制夹具产生', '50.000000', '浙江', '{\"id\":901379,\"wpdfSsbm\":\"MF0002\",\"wpdfSsmc\":\"高温钎焊炉,自动化机械手,激光焊接机,自动氦气检漏,自动充气封口设备\",\"wpdfDycfhjmc\":\"氢氧化钠溶液清洗钢制夹具产生\",\"wpdfProduce\":50.000000}', '', NULL, '', NULL, NULL);
INSERT INTO `hw_waste_source` VALUES (236, 5, '901289', '设备日常运行维护', 'MF0006', '', '', '废气处理设施耗材更换', '8.000000', '浙江', '{\"id\":901289,\"wpdfSsbm\":\"MF0006\",\"wpdfSsmc\":\"设备日常运行维护\",\"wpdfDycfhjmc\":\"废气处理设施耗材更换\",\"wpdfProduce\":8.000000}', '', NULL, '', NULL, NULL);
INSERT INTO `hw_waste_source` VALUES (237, 5, '900279', '热压机、组装线', 'MF0005', '', '', '灌封', '80.000000', '浙江', '{\"id\":900279,\"wpdfSsbm\":\"MF0005\",\"wpdfSsmc\":\"热压机、组装线\",\"wpdfDycfhjmc\":\"灌封\",\"wpdfProduce\":80.000000}', '', NULL, '', NULL, NULL);
INSERT INTO `hw_waste_source` VALUES (238, 5, '901297', '设备日常运行维护', 'MF0006', '', '', '废气处理设施过滤耗材更换', '2.000000', '浙江', '{\"id\":901297,\"wpdfSsbm\":\"MF0006\",\"wpdfSsmc\":\"设备日常运行维护\",\"wpdfDycfhjmc\":\"废气处理设施过滤耗材更换\",\"wpdfProduce\":2.000000}', '', NULL, '', NULL, NULL);
INSERT INTO `hw_waste_source` VALUES (239, 5, '901344', '拧紧设备,高低压连接器,绝缘耐压测试仪', 'MF0004', '', '', '产品报废', '6.000000', '浙江', '{\"id\":901344,\"wpdfSsbm\":\"MF0004\",\"wpdfSsmc\":\"拧紧设备,高低压连接器,绝缘耐压测试仪\",\"wpdfDycfhjmc\":\"产品报废\",\"wpdfProduce\":6.000000}', '', NULL, '', NULL, NULL);
INSERT INTO `hw_waste_source` VALUES (240, 5, '901345', '品质部实验室', 'MF0007', '', '', '盐雾试验', '6.000000', '浙江', '{\"id\":901345,\"wpdfSsbm\":\"MF0007\",\"wpdfSsmc\":\"品质部实验室\",\"wpdfDycfhjmc\":\"盐雾试验\",\"wpdfProduce\":6.000000}', '', NULL, '', NULL, NULL);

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
) ENGINE = InnoDB AUTO_INCREMENT = 101 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '参数配置表' ROW_FORMAT = DYNAMIC;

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
INSERT INTO `sys_config` VALUES (100, '称重设备端口', 'sys.weight.device.port', 'COM1', 'Y', 'admin', '2024-11-07 00:31:28', '', NULL, NULL);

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
) ENGINE = InnoDB AUTO_INCREMENT = 110 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '部门表' ROW_FORMAT = DYNAMIC;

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
) ENGINE = InnoDB AUTO_INCREMENT = 105 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '字典数据表' ROW_FORMAT = DYNAMIC;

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
) ENGINE = InnoDB AUTO_INCREMENT = 101 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '字典类型表' ROW_FORMAT = DYNAMIC;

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
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '定时任务调度表' ROW_FORMAT = DYNAMIC;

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
) ENGINE = InnoDB AUTO_INCREMENT = 185 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统访问记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------
INSERT INTO `sys_logininfor` VALUES (168, 'admin', '127.0.0.1', '内网IP', 'Chrome 10', 'Windows 7', '0', '登录成功', '2025-01-21 18:50:24');
INSERT INTO `sys_logininfor` VALUES (169, 'admin', '127.0.0.1', '内网IP', 'Chrome 10', 'Windows 7', '0', '退出成功', '2025-01-21 18:53:28');
INSERT INTO `sys_logininfor` VALUES (170, '台州弗迪电池有限公司', '127.0.0.1', '内网IP', 'Chrome 10', 'Windows 7', '0', '登录成功', '2025-01-21 18:53:37');
INSERT INTO `sys_logininfor` VALUES (171, '台州弗迪电池有限公司', '127.0.0.1', '内网IP', 'Chrome 10', 'Windows 7', '0', '退出成功', '2025-01-21 18:53:47');
INSERT INTO `sys_logininfor` VALUES (172, 'admin', '127.0.0.1', '内网IP', 'Chrome 10', 'Windows 7', '0', '登录成功', '2025-01-21 18:53:59');
INSERT INTO `sys_logininfor` VALUES (173, 'admin', '127.0.0.1', '内网IP', 'Chrome 10', 'Windows 7', '0', '退出成功', '2025-01-21 19:09:01');
INSERT INTO `sys_logininfor` VALUES (174, '台州弗迪电池有限公司', '127.0.0.1', '内网IP', 'Chrome 10', 'Windows 7', '0', '登录成功', '2025-01-21 19:09:11');
INSERT INTO `sys_logininfor` VALUES (175, '台州弗迪电池有限公司', '127.0.0.1', '内网IP', 'Chrome 10', 'Windows 7', '0', '退出成功', '2025-01-22 10:17:42');
INSERT INTO `sys_logininfor` VALUES (176, 'admin', '127.0.0.1', '内网IP', 'Chrome 10', 'Windows 7', '0', '登录成功', '2025-01-22 10:19:11');
INSERT INTO `sys_logininfor` VALUES (177, 'admin', '127.0.0.1', '内网IP', 'Chrome 10', 'Windows 7', '0', '退出成功', '2025-01-22 10:26:48');
INSERT INTO `sys_logininfor` VALUES (178, '台州弗迪电池有限公司', '127.0.0.1', '内网IP', 'Chrome 10', 'Windows 7', '0', '登录成功', '2025-01-22 10:27:01');
INSERT INTO `sys_logininfor` VALUES (179, 'admin', '14.153.18.219', 'XX XX', 'Chrome 13', 'Mac OS X', '1', '用户不存在/密码错误', '2025-02-20 16:04:42');
INSERT INTO `sys_logininfor` VALUES (180, 'admin', '14.153.18.219', 'XX XX', 'Chrome 13', 'Mac OS X', '1', '用户不存在/密码错误', '2025-02-20 16:04:45');
INSERT INTO `sys_logininfor` VALUES (181, 'admin', '14.153.18.219', 'XX XX', 'Chrome 13', 'Mac OS X', '1', '用户不存在/密码错误', '2025-02-20 16:04:50');
INSERT INTO `sys_logininfor` VALUES (182, 'admin', '14.153.18.219', 'XX XX', 'Chrome 13', 'Mac OS X', '0', '登录成功', '2025-02-20 16:04:53');
INSERT INTO `sys_logininfor` VALUES (183, 'admin', '14.153.15.191', 'XX XX', 'Chrome 13', 'Mac OS X', '1', '用户不存在/密码错误', '2025-03-11 17:04:55');
INSERT INTO `sys_logininfor` VALUES (184, 'admin', '14.153.15.191', 'XX XX', 'Chrome 13', 'Mac OS X', '0', '登录成功', '2025-03-11 17:04:59');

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
) ENGINE = InnoDB AUTO_INCREMENT = 2051 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '菜单权限表' ROW_FORMAT = DYNAMIC;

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
INSERT INTO `sys_menu` VALUES (2050, '称重配置', 2039, 53, 'platform-weigh', 'terminal/platform/weigh', NULL, 1, 0, 'C', '0', '0', NULL, '#', 'admin', '2024-11-07 03:49:58', '', NULL, '');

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
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '通知公告表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_notice
-- ----------------------------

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
) ENGINE = InnoDB AUTO_INCREMENT = 378 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '操作日志记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------
INSERT INTO `sys_oper_log` VALUES (321, '用户管理', 3, 'com.ruoyi.web.controller.system.SysUserController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/user/3', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-01-21 18:50:40', 155);
INSERT INTO `sys_oper_log` VALUES (322, '用户管理', 1, 'com.ruoyi.web.controller.system.SysUserController.add()', 'POST', 1, 'admin', '研发部门', '/system/user', '127.0.0.1', '内网IP', '{\"admin\":false,\"createBy\":\"admin\",\"nickName\":\"台州弗迪电池有限公司\",\"params\":{},\"postIds\":[],\"roleIds\":[],\"status\":\"0\",\"userId\":4,\"userName\":\"台州弗迪电池有限公司\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-01-21 18:50:53', 274);
INSERT INTO `sys_oper_log` VALUES (323, '平台配置', 1, 'com.ruoyi.basic.controller.HwPlatformConfigController.add()', 'POST', 1, 'admin', '研发部门', '/basic/config', '127.0.0.1', '内网IP', '{\"content\":\"{\\\"enterprise\\\":\\\"台州弗迪电池有限公司\\\",\\\"tpOpenId\\\":\\\"gm1504c49ukaoo2a19adut0vxyspe91s\\\",\\\"tpwUserName\\\":\\\"TZfd12345678\\\",\\\"bciOpenId\\\":\\\"bsq56mh8kn8v77s1zq5k7ifyblupssvw\\\",\\\"bciName\\\":\\\"台州弗迪电池有限公司\\\"}\",\"createBy\":\"admin\",\"createTime\":\"2025-01-21 18:51:45\",\"defFlag\":\"台州弗迪电池有限公司\",\"flag\":\"浙江\",\"id\":5,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-01-21 18:51:45\",\"userId\":\"1,4\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-01-21 18:51:45', 111);
INSERT INTO `sys_oper_log` VALUES (324, '平台配置', 2, 'com.ruoyi.basic.controller.HwPlatformConfigController.edit()', 'PUT', 1, 'admin', '研发部门', '/basic/config', '127.0.0.1', '内网IP', '{\"content\":\"{\\\"enterprise\\\":\\\"台州弗迪电池有限公司\\\",\\\"tpOpenId\\\":\\\"gm1504c49ukaoo2a19adut0vxyspe91s\\\",\\\"tpwUserName\\\":\\\"TZfd12345678\\\",\\\"bciOpenId\\\":\\\"bsq56mh8kn8v77s1zq5k7ifyblupssvw\\\",\\\"bciName\\\":\\\"台州弗迪电池有限公司\\\"}\",\"createBy\":\"admin\",\"createTime\":\"2025-01-21 18:51:46\",\"defFlag\":\"台州弗迪电池有限公司\",\"flag\":\"浙江\",\"id\":5,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-01-21 18:52:55\",\"userId\":\"1,4\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-01-21 18:52:55', 33);
INSERT INTO `sys_oper_log` VALUES (325, '平台配置', 2, 'com.ruoyi.basic.controller.HwPlatformConfigController.edit()', 'PUT', 1, 'admin', '研发部门', '/basic/config', '127.0.0.1', '内网IP', '{\"content\":\"{\\\"enterprise\\\":\\\"台州弗迪电池有限公司\\\",\\\"tpOpenId\\\":\\\"gm1504c49ukaoo2a19adut0vxyspe91s\\\",\\\"tpwUserName\\\":\\\"TZfd12345678\\\",\\\"bciOpenId\\\":\\\"bsq56mh8kn8v77s1zq5k7ifyblupssvw\\\",\\\"bciName\\\":\\\"台州弗迪电池有限公司\\\"}\",\"createBy\":\"admin\",\"createTime\":\"2025-01-21 18:51:46\",\"defFlag\":\"台州弗迪电池有限公司\",\"flag\":\"浙江\",\"id\":5,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-01-21 19:08:38\",\"userId\":\"1,4\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-01-21 19:08:38', 277);
INSERT INTO `sys_oper_log` VALUES (326, '危废', 2, 'com.ruoyi.business.controller.WasteController.edit()', 'PUT', 1, '台州弗迪电池有限公司', NULL, '/business/waste', '127.0.0.1', '内网IP', '{\"available\":\"Y\",\"bigNo\":\"HW06\",\"containerMaterial\":\"9\",\"containerSize\":\"9\",\"containerType\":\"9\",\"createBy\":\"\",\"dangerFeature\":\"T,I\",\"dangerSituation\":\"\",\"dangerous\":\"废电解液\",\"emergencyMeasure\":\"有害成分\",\"flag\":\"浙江\",\"id\":34,\"ledgerId\":\"2038143\",\"littleNo\":\"900-404-06\",\"mainComponents\":\"主要成分\",\"name\":\"废电解液\",\"params\":{},\"pattern\":\"S\",\"planId\":\"654974\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3566728,\\\"wpiId\\\":654974,\\\"wlpgId\\\":2038143,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW06\\\",\\\"wpdScode\\\":\\\"900-404-06\\\",\\\"wpdName\\\":\\\"废电解液\\\",\\\"wpdHarmful\\\":\\\"废电解液\\\",\\\"wpdFeature\\\":\\\"T,I\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"台州弗迪电池有限公司\",\"updateTime\":\"2025-01-21 19:10:13\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-01-21 19:10:13', 34);
INSERT INTO `sys_oper_log` VALUES (327, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, '台州弗迪电池有限公司', NULL, '/business/warehouse_record/return', '127.0.0.1', '内网IP', '{\"createBy\":\"台州弗迪电池有限公司\",\"createTime\":\"2025-01-21 19:10:35\",\"id\":11,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"台州弗迪电池有限公司\",\"updateTime\":\"2025-01-21 19:10:35\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":227,\"weight\":0.0}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"台州弗迪电池有限公司\",\"createTime\":\"2025-01-21 19:10:35\",\"id\":11,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"台州弗迪电池有限公司\",\"updateTime\":\"2025-01-21 19:10:35\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":227,\"weight\":0.0}}', 0, NULL, '2025-01-21 19:10:35', 139);
INSERT INTO `sys_oper_log` VALUES (328, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, '台州弗迪电池有限公司', NULL, '/business/warehouse_record/return', '127.0.0.1', '内网IP', '{\"createBy\":\"台州弗迪电池有限公司\",\"createTime\":\"2025-01-22 09:25:54\",\"id\":12,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"台州弗迪电池有限公司\",\"updateTime\":\"2025-01-22 09:25:54\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":227,\"weight\":0.061}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"台州弗迪电池有限公司\",\"createTime\":\"2025-01-22 09:25:54\",\"id\":12,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"台州弗迪电池有限公司\",\"updateTime\":\"2025-01-22 09:25:54\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":227,\"weight\":0.061}}', 0, NULL, '2025-01-22 09:25:54', 42);
INSERT INTO `sys_oper_log` VALUES (329, '入库记录', 3, 'com.ruoyi.business.controller.WarehouseRecordController.remove()', 'DELETE', 1, '台州弗迪电池有限公司', NULL, '/business/warehouse_record/12', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-01-22 09:26:15', 19);
INSERT INTO `sys_oper_log` VALUES (330, '入库记录', 3, 'com.ruoyi.business.controller.WarehouseRecordController.remove()', 'DELETE', 1, '台州弗迪电池有限公司', NULL, '/business/warehouse_record/11', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-01-22 09:26:20', 13);
INSERT INTO `sys_oper_log` VALUES (331, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, '台州弗迪电池有限公司', NULL, '/business/warehouse_record/return', '127.0.0.1', '内网IP', '{\"createBy\":\"台州弗迪电池有限公司\",\"createTime\":\"2025-01-22 09:29:39\",\"id\":13,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"台州弗迪电池有限公司\",\"updateTime\":\"2025-01-22 09:29:39\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":227,\"weight\":0.073}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"台州弗迪电池有限公司\",\"createTime\":\"2025-01-22 09:29:39\",\"id\":13,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"台州弗迪电池有限公司\",\"updateTime\":\"2025-01-22 09:29:39\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":227,\"weight\":0.073}}', 0, NULL, '2025-01-22 09:29:39', 41);
INSERT INTO `sys_oper_log` VALUES (332, '入库记录', 3, 'com.ruoyi.business.controller.WarehouseRecordController.remove()', 'DELETE', 1, '台州弗迪电池有限公司', NULL, '/business/warehouse_record/13', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-01-22 09:30:44', 12);
INSERT INTO `sys_oper_log` VALUES (333, '危废', 2, 'com.ruoyi.business.controller.WasteController.edit()', 'PUT', 1, '台州弗迪电池有限公司', NULL, '/business/waste', '127.0.0.1', '内网IP', '{\"available\":\"Y\",\"bigNo\":\"HW49\",\"containerMaterial\":\"9\",\"containerSize\":\"4\",\"containerType\":\"1\",\"createBy\":\"\",\"dangerFeature\":\"T,In\",\"dangerSituation\":\"\",\"dangerous\":\"药品残留\",\"emergencyMeasure\":\"1\",\"flag\":\"浙江\",\"id\":46,\"ledgerId\":\"2038154\",\"littleNo\":\"900-041-49\",\"mainComponents\":\"2\",\"name\":\"废沾染物\",\"params\":{},\"pattern\":\"S\",\"planId\":\"654974\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3566741,\\\"wpiId\\\":654974,\\\"wlpgId\\\":2038154,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW49\\\",\\\"wpdScode\\\":\\\"900-041-49\\\",\\\"wpdName\\\":\\\"废沾染物\\\",\\\"wpdHarmful\\\":\\\"药品残留\\\",\\\"wpdFeature\\\":\\\"T,In\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"台州弗迪电池有限公司\",\"updateTime\":\"2025-01-22 09:33:42\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-01-22 09:33:42', 18);
INSERT INTO `sys_oper_log` VALUES (334, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, '台州弗迪电池有限公司', NULL, '/business/warehouse_record/return', '127.0.0.1', '内网IP', '{\"createBy\":\"台州弗迪电池有限公司\",\"createTime\":\"2025-01-22 09:38:18\",\"id\":14,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"台州弗迪电池有限公司\",\"updateTime\":\"2025-01-22 09:38:18\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":229,\"weight\":0.074}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"台州弗迪电池有限公司\",\"createTime\":\"2025-01-22 09:38:18\",\"id\":14,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"台州弗迪电池有限公司\",\"updateTime\":\"2025-01-22 09:38:18\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":229,\"weight\":0.074}}', 0, NULL, '2025-01-22 09:38:18', 37);
INSERT INTO `sys_oper_log` VALUES (335, '入库记录', 3, 'com.ruoyi.business.controller.WarehouseRecordController.remove()', 'DELETE', 1, '台州弗迪电池有限公司', NULL, '/business/warehouse_record/14', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-01-22 09:39:07', 13);
INSERT INTO `sys_oper_log` VALUES (336, '危废', 2, 'com.ruoyi.business.controller.WasteController.edit()', 'PUT', 1, '台州弗迪电池有限公司', NULL, '/business/waste', '127.0.0.1', '内网IP', '{\"available\":\"Y\",\"bigNo\":\"HW09\",\"containerMaterial\":\"3\",\"containerSize\":\"4\",\"containerType\":\"2\",\"createBy\":\"\",\"dangerFeature\":\"T\",\"dangerSituation\":\"\",\"dangerous\":\"废油\",\"emergencyMeasure\":\"q\",\"flag\":\"浙江\",\"id\":36,\"ledgerId\":\"2038144\",\"littleNo\":\"900-006-09\",\"mainComponents\":\"e\",\"name\":\"废乳化液\",\"params\":{},\"pattern\":\"L\",\"planId\":\"654974\",\"platformConfigId\":5,\"platformId\":\"\",\"platformInfo\":\"{\\\"id\\\":3566730,\\\"wpiId\\\":654974,\\\"wlpgId\\\":2038144,\\\"wpdType\\\":11,\\\"wpdBcode\\\":\\\"HW09\\\",\\\"wpdScode\\\":\\\"900-006-09\\\",\\\"wpdName\\\":\\\"废乳化液\\\",\\\"wpdHarmful\\\":\\\"废油\\\",\\\"wpdFeature\\\":\\\"T\\\"}\",\"type\":\"11\",\"unit\":\"\",\"updateBy\":\"台州弗迪电池有限公司\",\"updateTime\":\"2025-01-22 09:42:26\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-01-22 09:42:26', 19);
INSERT INTO `sys_oper_log` VALUES (337, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, '台州弗迪电池有限公司', NULL, '/business/warehouse_record/return', '127.0.0.1', '内网IP', '{\"createBy\":\"台州弗迪电池有限公司\",\"createTime\":\"2025-01-22 09:48:01\",\"id\":15,\"params\":{},\"platformConfigId\":5,\"printType\":\"3\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废暂存库\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"台州弗迪电池有限公司\",\"updateTime\":\"2025-01-22 09:48:01\",\"wasteId\":46,\"wasteName\":\"废沾染物\",\"wasteSourceId\":229,\"weight\":0.0}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"台州弗迪电池有限公司\",\"createTime\":\"2025-01-22 09:48:01\",\"id\":15,\"params\":{},\"platformConfigId\":5,\"printType\":\"3\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废暂存库\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"台州弗迪电池有限公司\",\"updateTime\":\"2025-01-22 09:48:01\",\"wasteId\":46,\"wasteName\":\"废沾染物\",\"wasteSourceId\":229,\"weight\":0.0}}', 0, NULL, '2025-01-22 09:48:03', 1421);
INSERT INTO `sys_oper_log` VALUES (338, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, '台州弗迪电池有限公司', NULL, '/business/warehouse_record/return', '127.0.0.1', '内网IP', '{\"createBy\":\"台州弗迪电池有限公司\",\"createTime\":\"2025-01-22 10:06:34\",\"id\":16,\"params\":{},\"platformConfigId\":5,\"printType\":\"3\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废暂存库\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"台州弗迪电池有限公司\",\"updateTime\":\"2025-01-22 10:06:34\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":227,\"weight\":0.0}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"台州弗迪电池有限公司\",\"createTime\":\"2025-01-22 10:06:34\",\"id\":16,\"params\":{},\"platformConfigId\":5,\"printType\":\"3\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废暂存库\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"台州弗迪电池有限公司\",\"updateTime\":\"2025-01-22 10:06:34\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":227,\"weight\":0.0}}', 0, NULL, '2025-01-22 10:06:38', 3436);
INSERT INTO `sys_oper_log` VALUES (339, '平台配置', 2, 'com.ruoyi.basic.controller.HwPlatformConfigController.edit()', 'PUT', 1, 'admin', '研发部门', '/basic/config', '127.0.0.1', '内网IP', '{\"content\":\"{\\\"enterprise\\\":\\\"台州弗迪电池有限公司\\\",\\\"tpOpenId\\\":\\\"gm1504c49ukaoo2a19adut0vxyspe91s\\\",\\\"tpwUserName\\\":\\\"TZfd12345678\\\",\\\"bciOpenId\\\":\\\"bsq56mh8kn8v77s1zq5k7ifyblupssvw\\\",\\\"bciName\\\":\\\"台州弗迪电池有限公司\\\",\\\"ckjbr\\\":\\\"吴文骏\\\",\\\"ysjbr\\\":\\\"吴文骏\\\",\\\"zcjbr\\\":\\\"吴文骏\\\"}\",\"createBy\":\"admin\",\"createTime\":\"2025-01-21 18:51:46\",\"defFlag\":\"台州弗迪电池有限公司\",\"flag\":\"浙江\",\"id\":5,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-01-22 10:21:47\",\"userId\":\"1,4\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-01-22 10:21:47', 89);
INSERT INTO `sys_oper_log` VALUES (340, '用户管理', 2, 'com.ruoyi.web.controller.system.SysUserController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/user', '127.0.0.1', '内网IP', '{\"admin\":false,\"avatar\":\"\",\"createBy\":\"admin\",\"createTime\":\"2025-01-21 18:50:53\",\"delFlag\":\"0\",\"email\":\"\",\"loginDate\":\"2025-01-21 19:09:11\",\"loginIp\":\"127.0.0.1\",\"nickName\":\"吴文骏\",\"params\":{},\"phonenumber\":\"19858114196\",\"postIds\":[],\"roleIds\":[],\"roles\":[],\"sex\":\"0\",\"status\":\"0\",\"updateBy\":\"admin\",\"userId\":4,\"userName\":\"台州弗迪电池有限公司\",\"userType\":\"00\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-01-22 10:24:51', 59);
INSERT INTO `sys_oper_log` VALUES (341, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.18.219', 'XX XX', '{\"id\":16,\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:05:04\",\"weight\":null}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:05:05', 34);
INSERT INTO `sys_oper_log` VALUES (342, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record/return', '14.153.18.219', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2025-02-20 16:29:00\",\"id\":17,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"12\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废暂存库\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:29:00\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":227,\"wasteSourceName\":\"混料车间\",\"weight\":0.0}', NULL, 1, 'java.net.MalformedURLException', '2025-02-20 16:29:02', 1782);
INSERT INTO `sys_oper_log` VALUES (343, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record/return', '14.153.18.219', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2025-02-20 16:29:12\",\"id\":18,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"222\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:29:12\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":228,\"wasteSourceName\":\"压铸车间\",\"weight\":0.0}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"admin\",\"createTime\":\"2025-02-20 16:29:12\",\"id\":18,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"222\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:29:12\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":228,\"wasteSourceName\":\"压铸车间\",\"weight\":0.0}}', 0, NULL, '2025-02-20 16:29:12', 34);
INSERT INTO `sys_oper_log` VALUES (344, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record/return', '14.153.18.219', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2025-02-20 16:29:14\",\"id\":19,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"222\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:29:14\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":228,\"wasteSourceName\":\"压铸车间\",\"weight\":0.0}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"admin\",\"createTime\":\"2025-02-20 16:29:14\",\"id\":19,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"222\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:29:14\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":228,\"wasteSourceName\":\"压铸车间\",\"weight\":0.0}}', 0, NULL, '2025-02-20 16:29:14', 36);
INSERT INTO `sys_oper_log` VALUES (345, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.18.219', 'XX XX', '{\"id\":19,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:29:23\",\"weight\":10.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:29:23', 16);
INSERT INTO `sys_oper_log` VALUES (346, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.18.219', 'XX XX', '{\"id\":18,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:29:26\",\"weight\":11.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:29:26', 16);
INSERT INTO `sys_oper_log` VALUES (347, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record/return', '14.153.18.219', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2025-02-20 16:40:16\",\"id\":20,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"2\",\"status\":\"1\",\"storageId\":4,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:40:16\",\"wasteId\":36,\"wasteName\":\"废乳化液\",\"wasteSourceId\":227,\"wasteSourceName\":\"混料车间\",\"weight\":0.0}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"admin\",\"createTime\":\"2025-02-20 16:40:16\",\"id\":20,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"2\",\"status\":\"1\",\"storageId\":4,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:40:16\",\"wasteId\":36,\"wasteName\":\"废乳化液\",\"wasteSourceId\":227,\"wasteSourceName\":\"混料车间\",\"weight\":0.0}}', 0, NULL, '2025-02-20 16:40:16', 34);
INSERT INTO `sys_oper_log` VALUES (348, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.18.219', 'XX XX', '{\"id\":18,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:48:49\",\"weight\":21.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:48:49', 16);
INSERT INTO `sys_oper_log` VALUES (349, '入库记录', 3, 'com.ruoyi.business.controller.WarehouseRecordController.remove()', 'DELETE', 1, 'admin', '研发部门', '/business/warehouse_record/18', '14.153.18.219', 'XX XX', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:48:49', 17);
INSERT INTO `sys_oper_log` VALUES (350, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record/return', '14.153.18.219', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2025-02-20 16:49:41\",\"id\":21,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"22\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:49:41\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":228,\"wasteSourceName\":\"压铸车间\",\"weight\":0.0}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"admin\",\"createTime\":\"2025-02-20 16:49:41\",\"id\":21,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"22\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:49:41\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":228,\"wasteSourceName\":\"压铸车间\",\"weight\":0.0}}', 0, NULL, '2025-02-20 16:49:41', 34);
INSERT INTO `sys_oper_log` VALUES (351, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record/return', '14.153.18.219', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2025-02-20 16:49:42\",\"id\":22,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"22\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:49:42\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":228,\"wasteSourceName\":\"压铸车间\",\"weight\":0.0}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"admin\",\"createTime\":\"2025-02-20 16:49:42\",\"id\":22,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"22\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:49:42\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":228,\"wasteSourceName\":\"压铸车间\",\"weight\":0.0}}', 0, NULL, '2025-02-20 16:49:43', 34);
INSERT INTO `sys_oper_log` VALUES (352, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record/return', '14.153.18.219', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2025-02-20 16:49:44\",\"id\":23,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"22\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:49:44\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":228,\"wasteSourceName\":\"压铸车间\",\"weight\":0.0}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"admin\",\"createTime\":\"2025-02-20 16:49:44\",\"id\":23,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"22\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:49:44\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":228,\"wasteSourceName\":\"压铸车间\",\"weight\":0.0}}', 0, NULL, '2025-02-20 16:49:44', 34);
INSERT INTO `sys_oper_log` VALUES (353, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.18.219', 'XX XX', '{\"id\":21,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:49:52\",\"weight\":1.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:49:52', 14);
INSERT INTO `sys_oper_log` VALUES (354, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.18.219', 'XX XX', '{\"id\":23,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:49:54\",\"weight\":3.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:49:54', 16);
INSERT INTO `sys_oper_log` VALUES (355, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.18.219', 'XX XX', '{\"id\":22,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:49:57\",\"weight\":4.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:49:57', 14);
INSERT INTO `sys_oper_log` VALUES (356, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.18.219', 'XX XX', '{\"id\":20,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:50:00\",\"weight\":33.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:50:00', 18);
INSERT INTO `sys_oper_log` VALUES (357, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.18.219', 'XX XX', '{\"id\":23,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:50:08\",\"weight\":7.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:50:08', 18);
INSERT INTO `sys_oper_log` VALUES (358, '入库记录', 3, 'com.ruoyi.business.controller.WarehouseRecordController.remove()', 'DELETE', 1, 'admin', '研发部门', '/business/warehouse_record/22', '14.153.18.219', 'XX XX', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:50:08', 13);
INSERT INTO `sys_oper_log` VALUES (359, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.18.219', 'XX XX', '{\"id\":23,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:50:10\",\"weight\":8.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:50:11', 15);
INSERT INTO `sys_oper_log` VALUES (360, '入库记录', 3, 'com.ruoyi.business.controller.WarehouseRecordController.remove()', 'DELETE', 1, 'admin', '研发部门', '/business/warehouse_record/21', '14.153.18.219', 'XX XX', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:50:11', 14);
INSERT INTO `sys_oper_log` VALUES (361, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.18.219', 'XX XX', '{\"id\":23,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:53:26\",\"weight\":18.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:53:26', 14);
INSERT INTO `sys_oper_log` VALUES (362, '入库记录', 3, 'com.ruoyi.business.controller.WarehouseRecordController.remove()', 'DELETE', 1, 'admin', '研发部门', '/business/warehouse_record/19', '14.153.18.219', 'XX XX', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:53:26', 15);
INSERT INTO `sys_oper_log` VALUES (363, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record/return', '14.153.18.219', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2025-02-20 16:54:00\",\"id\":24,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"2\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:54:00\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":227,\"wasteSourceName\":\"混料车间\",\"weight\":0.0}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"admin\",\"createTime\":\"2025-02-20 16:54:00\",\"id\":24,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"2\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:54:00\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":227,\"wasteSourceName\":\"混料车间\",\"weight\":0.0}}', 0, NULL, '2025-02-20 16:54:00', 34);
INSERT INTO `sys_oper_log` VALUES (364, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record/return', '14.153.18.219', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2025-02-20 16:54:02\",\"id\":25,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"2\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:54:02\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":227,\"wasteSourceName\":\"混料车间\",\"weight\":0.0}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"admin\",\"createTime\":\"2025-02-20 16:54:02\",\"id\":25,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"2\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废暂存库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:54:02\",\"wasteId\":34,\"wasteName\":\"废电解液\",\"wasteSourceId\":227,\"wasteSourceName\":\"混料车间\",\"weight\":0.0}}', 0, NULL, '2025-02-20 16:54:02', 37);
INSERT INTO `sys_oper_log` VALUES (365, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.18.219', 'XX XX', '{\"id\":24,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:54:11\",\"weight\":2.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:54:11', 14);
INSERT INTO `sys_oper_log` VALUES (366, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.18.219', 'XX XX', '{\"id\":25,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:54:13\",\"weight\":21.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:54:13', 14);
INSERT INTO `sys_oper_log` VALUES (367, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.18.219', 'XX XX', '{\"id\":24,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:54:21\",\"weight\":20.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:54:21', 16);
INSERT INTO `sys_oper_log` VALUES (368, '入库记录', 3, 'com.ruoyi.business.controller.WarehouseRecordController.remove()', 'DELETE', 1, 'admin', '研发部门', '/business/warehouse_record/23', '14.153.18.219', 'XX XX', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:54:21', 14);
INSERT INTO `sys_oper_log` VALUES (369, '入库记录', 2, 'com.ruoyi.business.controller.WarehouseRecordController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/warehouse_record', '14.153.18.219', 'XX XX', '{\"id\":24,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-02-20 16:54:25\",\"weight\":41.0}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:54:25', 14);
INSERT INTO `sys_oper_log` VALUES (370, '入库记录', 3, 'com.ruoyi.business.controller.WarehouseRecordController.remove()', 'DELETE', 1, 'admin', '研发部门', '/business/warehouse_record/25', '14.153.18.219', 'XX XX', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-20 16:54:25', 13);
INSERT INTO `sys_oper_log` VALUES (371, '平台配置', 2, 'com.ruoyi.basic.controller.HwPlatformConfigController.edit()', 'PUT', 1, 'admin', '研发部门', '/basic/config', '14.153.10.203', 'XX XX', '{\"content\":\"{\\\"token\\\":\\\"fde10c82a361fafdc9f6ee74ca77bbdb\\\",\\\"key\\\":\\\"SWZ00002\\\",\\\"ysjbr\\\":\\\"测试运输经办人\\\",\\\"zcjbr\\\":\\\"测试贮存经办人\\\",\\\"ckjbr\\\":\\\"测试出库经办人\\\"}\",\"createBy\":\"admin\",\"defFlag\":\"\",\"flag\":\"广东\",\"id\":9,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-02-27 15:04:00\",\"userId\":\"1\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-27 15:04:00', 102);
INSERT INTO `sys_oper_log` VALUES (372, '平台配置', 2, 'com.ruoyi.basic.controller.HwPlatformConfigController.edit()', 'PUT', 1, 'admin', '研发部门', '/basic/config', '14.153.10.203', 'XX XX', '{\"content\":\"{\\\"enterprise\\\":\\\"台州弗迪电池有限公司\\\",\\\"tpOpenId\\\":\\\"gm1504c49ukaoo2a19adut0vxyspe91s\\\",\\\"tpwUserName\\\":\\\"TZfd12345678\\\",\\\"bciOpenId\\\":\\\"bsq56mh8kn8v77s1zq5k7ifyblupssvw\\\",\\\"bciName\\\":\\\"台州弗迪电池有限公司\\\",\\\"ckjbr\\\":\\\"吴文骏\\\",\\\"ysjbr\\\":\\\"吴文骏\\\",\\\"zcjbr\\\":\\\"吴文骏\\\"}\",\"createBy\":\"admin\",\"createTime\":\"2025-01-21 18:51:46\",\"defFlag\":\"台州弗迪电池有限公司\",\"flag\":\"浙江\",\"id\":5,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2025-02-27 15:05:30\",\"userId\":\"4,1\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-02-27 15:05:31', 91);
INSERT INTO `sys_oper_log` VALUES (373, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record/return', '14.153.10.203', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2025-02-27 16:56:21\",\"id\":12,\"params\":{},\"platformConfigId\":5,\"printType\":\"3\",\"remark\":\"1\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废仓库\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-27 16:56:21\",\"wasteId\":34,\"wasteName\":\"废冷冻机油\",\"wasteSourceId\":227,\"wasteSourceName\":\"设备日常运行维护\",\"weight\":0.0}', NULL, 1, 'java.net.MalformedURLException', '2025-02-27 16:56:21', 170);
INSERT INTO `sys_oper_log` VALUES (374, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record/return', '14.153.10.203', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2025-02-27 16:59:42\",\"id\":13,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"123\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废仓库\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-27 16:59:42\",\"wasteId\":34,\"wasteName\":\"废冷冻机油\",\"wasteSourceId\":227,\"wasteSourceName\":\"设备日常运行维护\",\"weight\":0.0}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"admin\",\"createTime\":\"2025-02-27 16:59:42\",\"id\":13,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"123\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废仓库\",\"type\":\"0\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-02-27 16:59:42\",\"wasteId\":34,\"wasteName\":\"废冷冻机油\",\"wasteSourceId\":227,\"wasteSourceName\":\"设备日常运行维护\",\"weight\":0.0}}', 0, NULL, '2025-02-27 16:59:44', 2635);
INSERT INTO `sys_oper_log` VALUES (375, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record/return', '14.153.15.191', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2025-03-11 17:05:46\",\"id\":14,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"123\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废仓库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-11 17:05:46\",\"wasteId\":34,\"wasteName\":\"废冷冻机油\",\"wasteSourceId\":228,\"wasteSourceName\":\"设备日常运行维护\",\"weight\":0.0}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"admin\",\"createTime\":\"2025-03-11 17:05:46\",\"id\":14,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"123\",\"status\":\"1\",\"storageId\":2,\"storageName\":\"危废仓库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-11 17:05:46\",\"wasteId\":34,\"wasteName\":\"废冷冻机油\",\"wasteSourceId\":228,\"wasteSourceName\":\"设备日常运行维护\",\"weight\":0.0}}', 0, NULL, '2025-03-11 17:05:46', 96);
INSERT INTO `sys_oper_log` VALUES (376, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record/return', '14.153.15.191', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2025-03-11 17:54:27\",\"id\":15,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"12\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-11 17:54:27\",\"wasteId\":34,\"wasteName\":\"废冷冻机油\",\"wasteSourceId\":228,\"wasteSourceName\":\"设备日常运行维护\",\"weight\":0.0}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"admin\",\"createTime\":\"2025-03-11 17:54:27\",\"id\":15,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"12\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-11 17:54:27\",\"wasteId\":34,\"wasteName\":\"废冷冻机油\",\"wasteSourceId\":228,\"wasteSourceName\":\"设备日常运行维护\",\"weight\":0.0}}', 0, NULL, '2025-03-11 17:54:27', 35);
INSERT INTO `sys_oper_log` VALUES (377, '入库记录', 1, 'com.ruoyi.business.controller.WarehouseRecordController.addAndReturn()', 'POST', 1, 'admin', '研发部门', '/business/warehouse_record/return', '14.153.15.191', 'XX XX', '{\"createBy\":\"admin\",\"createTime\":\"2025-03-11 17:54:32\",\"id\":16,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"12\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-11 17:54:32\",\"wasteId\":34,\"wasteName\":\"废冷冻机油\",\"wasteSourceId\":228,\"wasteSourceName\":\"设备日常运行维护\",\"weight\":0.0}', '{\"msg\":\"操作成功\",\"code\":200,\"data\":{\"createBy\":\"admin\",\"createTime\":\"2025-03-11 17:54:32\",\"id\":16,\"params\":{},\"platformConfigId\":5,\"printType\":\"0\",\"remark\":\"12\",\"status\":\"1\",\"storageId\":3,\"storageName\":\"危废仓库\",\"type\":\"1\",\"unit\":\"吨\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-11 17:54:32\",\"wasteId\":34,\"wasteName\":\"废冷冻机油\",\"wasteSourceId\":228,\"wasteSourceName\":\"设备日常运行维护\",\"weight\":0.0}}', 0, NULL, '2025-03-11 17:54:32', 33);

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
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色信息表' ROW_FORMAT = DYNAMIC;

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
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '租户信息表' ROW_FORMAT = DYNAMIC;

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
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, NULL, 103, 'admin', '管理员', '00', 'peng_hongru@163.com', '15888888888', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '14.153.15.191', '2025-03-11 17:04:59', 'admin', '2024-09-22 12:35:15', '', '2025-03-11 17:04:59', '管理员');
INSERT INTO `sys_user` VALUES (2, NULL, 105, 'test', '测试员', '00', 'peng_hongru@163.com', '15666666666', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2024-09-22 12:35:15', 'admin', '2024-09-22 12:35:15', '', NULL, '测试员');
INSERT INTO `sys_user` VALUES (3, NULL, NULL, '无为弗迪电池有限公司', '无为弗迪电池有限公司', '00', '', '15555486112', '0', '', '$2a$10$yeH9qst25qefgnLAyOvQeODe7p19Smn0cYs8PkNozT5fFansmOfre', '0', '2', '127.0.0.1', '2025-01-07 14:20:33', 'admin', '2024-12-20 11:45:28', 'admin', '2025-01-07 14:20:32', NULL);
INSERT INTO `sys_user` VALUES (4, NULL, NULL, '台州弗迪电池有限公司', '吴文骏', '00', '', '19858114196', '0', '', '$2a$10$3yNfP35n2hUcIm6zoR8aQumoOax9HbF6tpCTbzUXKqwbojuRT6OkW', '0', '0', '127.0.0.1', '2025-01-22 10:27:01', 'admin', '2025-01-21 18:50:53', 'admin', '2025-01-22 10:27:01', NULL);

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

SET FOREIGN_KEY_CHECKS = 1;
