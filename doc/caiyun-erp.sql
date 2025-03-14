/*
 Navicat Premium Data Transfer

 Source Server         : 本地MySQL
 Source Server Type    : MySQL
 Source Server Version : 50744
 Source Host           : 127.0.0.1:3306
 Source Schema         : caiyun-erp

 Target Server Type    : MySQL
 Target Server Version : 50744
 File Encoding         : 65001

 Date: 27/09/2024 06:32:47
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for cy_customer
-- ----------------------------
DROP TABLE IF EXISTS `cy_customer`;
CREATE TABLE `cy_customer`
(
    `id`            bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '编号',
    `name`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '名称',
    `phone`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '电话',
    `address`       varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '地址',
    `product_id`    bigint(20)                                                    NULL DEFAULT NULL COMMENT '咨询产品编号',
    `product_name`  varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '咨询产品',
    `store_name`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '店铺',
    `wang_name`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '旺旺',
    `order_no`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '单号',
    `deal_status`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '交易状态',
    `status_remark` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '备注',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '创建者',
    `create_time`   datetime                                                      NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '更新者',
    `update_time`   datetime                                                      NULL DEFAULT NULL COMMENT '更新时间',
    `remark`        varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 2
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '客户表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cy_customer
-- ----------------------------
INSERT INTO `cy_customer`
VALUES (1, '测试用户', '18888888888', '东莞市松山湖', 1, '测试产品', '测试店铺', '测试旺旺', '4124128971412', '未成交',
        '', 'admin', '2024-09-09 02:07:26', 'admin', '2024-09-09 02:07:26', NULL);

-- ----------------------------
-- Table structure for cy_customer_after
-- ----------------------------
DROP TABLE IF EXISTS `cy_customer_after`;
CREATE TABLE `cy_customer_after`
(
    `id`            bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '编号',
    `customer_id`   bigint(20)                                                    NULL DEFAULT NULL COMMENT '客户编号',
    `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '客户名称',
    `after_date`    datetime                                                      NULL DEFAULT NULL COMMENT '售后时间',
    `title`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '标题',
    `content`       longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL COMMENT '售后内容',
    `charge_id`     bigint(20)                                                    NULL DEFAULT NULL COMMENT '负责人编号',
    `charge_name`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '负责人',
    `status`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '状态',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '创建者',
    `create_time`   datetime                                                      NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '更新者',
    `update_time`   datetime                                                      NULL DEFAULT NULL COMMENT '更新时间',
    `remark`        varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 2
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '客户售后表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cy_customer_after
-- ----------------------------
INSERT INTO `cy_customer_after`
VALUES (1, 1, '', '2024-09-11 00:00:00', '测试售后', NULL, 2, '测试员', '待回复', 'admin', '2024-09-09 02:28:52',
        'admin', '2024-09-09 02:28:52', NULL);

-- ----------------------------
-- Table structure for cy_customer_follow
-- ----------------------------
DROP TABLE IF EXISTS `cy_customer_follow`;
CREATE TABLE `cy_customer_follow`
(
    `id`            bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '编号',
    `customer_id`   bigint(20)                                                    NULL DEFAULT NULL COMMENT '客户编号',
    `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '客户名称',
    `follow_date`   datetime                                                      NULL DEFAULT NULL COMMENT '跟进时间',
    `title`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '标题',
    `content`       longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL COMMENT '跟进内容',
    `charge_id`     bigint(20)                                                    NULL DEFAULT NULL COMMENT '负责人编号',
    `charge_name`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '负责人',
    `status`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '状态',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '创建者',
    `create_time`   datetime                                                      NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '更新者',
    `update_time`   datetime                                                      NULL DEFAULT NULL COMMENT '更新时间',
    `remark`        varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 2
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '客户跟进表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cy_customer_follow
-- ----------------------------
INSERT INTO `cy_customer_follow`
VALUES (1, 1, '', '2024-09-11 00:00:00', '测试跟进', NULL, 2, '测试员', '待跟进', 'admin', '2024-09-09 02:40:58',
        'admin', '2024-09-09 02:40:58', NULL);

-- ----------------------------
-- Table structure for cy_customer_refund
-- ----------------------------
DROP TABLE IF EXISTS `cy_customer_refund`;
CREATE TABLE `cy_customer_refund`
(
    `id`            bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '编号',
    `customer_id`   bigint(20)                                                    NULL DEFAULT NULL COMMENT '客户编号',
    `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '客户名称',
    `refund_date`   datetime                                                      NULL DEFAULT NULL COMMENT '售后时间',
    `title`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '标题',
    `content`       longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL COMMENT '售后内容',
    `charge_id`     bigint(20)                                                    NULL DEFAULT NULL COMMENT '负责人编号',
    `charge_name`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '负责人',
    `status`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '状态',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '创建者',
    `create_time`   datetime                                                      NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '更新者',
    `update_time`   datetime                                                      NULL DEFAULT NULL COMMENT '更新时间',
    `remark`        varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 2
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '客户回访表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cy_customer_refund
-- ----------------------------
INSERT INTO `cy_customer_refund`
VALUES (1, 1, '', '2024-09-11 00:00:00', '测试回访', NULL, 1, '管理员', '待预约', 'admin', '2024-09-09 02:51:29',
        'admin', '2024-09-09 02:51:29', NULL);

-- ----------------------------
-- Table structure for cy_order
-- ----------------------------
DROP TABLE IF EXISTS `cy_order`;
CREATE TABLE `cy_order`
(
    `id`                  bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '编号',
    `type`                varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '订单类型',
    `serial_number`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '单号',
    `customer_id`         bigint(20)                                                    NULL DEFAULT NULL COMMENT '客户编号',
    `customer_name`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '客户',
    `phone`               varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '电话',
    `address`             varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '地址',
    `business_id`         bigint(20)                                                    NULL DEFAULT NULL COMMENT '业务员编号',
    `business_name`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '业务员',
    `order_people`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '下单人',
    `order_date`          datetime                                                      NULL DEFAULT NULL COMMENT '下单日期',
    `delivery_date`       datetime                                                      NULL DEFAULT NULL COMMENT '出货日期',
    `install_date`        datetime                                                      NULL DEFAULT NULL COMMENT '安装日期',
    `payment_certificate` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL COMMENT '付款凭证',
    `trans_fee`           double                                                        NULL DEFAULT 0 COMMENT '运费',
    `install_fee`         double                                                        NULL DEFAULT 0 COMMENT '安装费',
    `tax`                 double                                                        NULL DEFAULT 0 COMMENT '税金',
    `extra_fee`           double                                                        NULL DEFAULT 0 COMMENT '其他费用',
    `profit`              double                                                        NULL DEFAULT 0 COMMENT '利润',
    `total_amount`        double                                                        NULL DEFAULT 0 COMMENT '合同总价',
    `refund`              varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '回单',
    `delivery_method`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '出货方式',
    `weight`              double                                                        NULL DEFAULT 0 COMMENT '重量',
    `volume`              double                                                        NULL DEFAULT 0 COMMENT '体积',
    `shelves_type`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '货架类型',
    `status`              varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '订单状态',
    `remark`              longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL COMMENT '备注',
    `create_by`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '创建者',
    `create_time`         datetime                                                      NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '更新者',
    `update_time`         datetime                                                      NULL DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 8
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '订单表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cy_order
-- ----------------------------
INSERT INTO `cy_order`
VALUES (7, '', '', 1, '测试用户', '17369677769', '测试地址', 1, '管理员', '测试下单人', '2024-09-04 00:00:00',
        '2024-09-03 00:00:00', '2024-09-11 00:00:00', NULL, 300, 600, 220, 100, 7868.94, 12000, '', '装柜', 826.86,
        0.58, '', '', NULL, 'admin', '2024-09-13 02:45:04', 'admin', '2024-09-13 14:39:27');

-- ----------------------------
-- Table structure for cy_order_product
-- ----------------------------
DROP TABLE IF EXISTS `cy_order_product`;
CREATE TABLE `cy_order_product`
(
    `id`           bigint(20)                                                     NOT NULL AUTO_INCREMENT COMMENT '编号',
    `order_id`     bigint(20)                                                     NOT NULL COMMENT '订单编号',
    `product_id`   bigint(20)                                                     NOT NULL COMMENT '产品编号',
    `product_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL DEFAULT '' COMMENT '产品名称',
    `spec_modal`   varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '产品规格模版',
    `name`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL DEFAULT '' COMMENT '名称',
    `settle`       varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '配置',
    `price`        double                                                         NULL     DEFAULT 0 COMMENT '价格',
    `unit_weight`  double                                                         NULL     DEFAULT 0 COMMENT '单重',
    `count`        double                                                         NULL     DEFAULT 0 COMMENT '数量',
    `weight`       double                                                         NULL     DEFAULT 0 COMMENT '重量',
    `volume`       double                                                         NULL     DEFAULT 0 COMMENT '体积',
    `total_amount` double                                                         NULL     DEFAULT 0 COMMENT '总价',
    `create_by`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '创建者',
    `create_time`  datetime                                                       NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '更新者',
    `update_time`  datetime                                                       NULL     DEFAULT NULL COMMENT '更新时间',
    `remark`       varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 5
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '订单产品表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cy_order_product
-- ----------------------------
INSERT INTO `cy_order_product`
VALUES (3, 7, 1, '单立柱  合抱立柱',
        '[\"钢材比重\",\"开料尺寸\",\"底脚价格 (元)\",\"材料厚度 (mm)\",\"立柱高度 (mm)\",\"价位(元)\"]', '100*70',
        '{\"钢材比重\":\"7.85\",\"开料尺寸\":\"255\",\"底脚价格 (元)\":\"3.5\",\"材料厚度 (mm)\":\"1.5\",\"立柱高度 (mm)\":\"2400\",\"价位(元)\":\"5200\"}',
        40.97, 7.61, 18, 429.38, 0.18, 737.46, 'admin', '2024-09-13 02:45:04', 'admin', '2024-09-13 14:39:27', '');
INSERT INTO `cy_order_product`
VALUES (4, 7, 1, '单立柱  合抱立柱',
        '[\"钢材比重\",\"开料尺寸\",\"底脚价格 (元)\",\"材料厚度 (mm)\",\"立柱高度 (mm)\",\"价位(元)\"]', '100*140',
        '{\"钢材比重\":\"7.85\",\"开料尺寸\":\"255\",\"底脚价格 (元)\":\"7.5\",\"材料厚度 (mm)\":\"2\",\"立柱高度 (mm)\":\"2250\",\"价位(元)\":\"5200\"}',
        54.34, 18.87, 40, 397.48, 0.4, 2173.6000000000004, 'admin', '2024-09-13 02:45:04', 'admin',
        '2024-09-13 14:39:27', '');

-- ----------------------------
-- Table structure for cy_product
-- ----------------------------
DROP TABLE IF EXISTS `cy_product`;
CREATE TABLE `cy_product`
(
    `id`                bigint(20)                                                     NOT NULL AUTO_INCREMENT COMMENT '编号',
    `name`              varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL DEFAULT '' COMMENT '名称',
    `spec_modal`        varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '规格模版',
    `operation_formula` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '运算公式',
    `create_by`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '创建者',
    `create_time`       datetime                                                       NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '更新者',
    `update_time`       datetime                                                       NULL     DEFAULT NULL COMMENT '更新时间',
    `remark`            varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 2
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '产品表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cy_product
-- ----------------------------
INSERT INTO `cy_product`
VALUES (1, '单立柱  合抱立柱',
        '[\"钢材比重\",\"开料尺寸\",\"材料厚度 (mm)\",\"立柱高度 (mm)\",\"价位(元)\",\"底脚价格(元)\"]',
        '(钢材比重*开料尺寸*材料厚度 (mm)*立柱高度 (mm))/1000000000*价位(元) + 底脚价格 (元)', 'admin',
        '2024-09-07 20:11:11', 'admin', '2024-09-13 14:28:51', NULL);

-- ----------------------------
-- Table structure for cy_product_spec
-- ----------------------------
DROP TABLE IF EXISTS `cy_product_spec`;
CREATE TABLE `cy_product_spec`
(
    `id`           bigint(20)                                                     NOT NULL AUTO_INCREMENT COMMENT '编号',
    `product_id`   bigint(20)                                                     NOT NULL COMMENT '产品编号',
    `product_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL DEFAULT '' COMMENT '产品名称',
    `name`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL DEFAULT '' COMMENT '名称',
    `settle`       varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '配置',
    `price`        double                                                         NULL     DEFAULT 0 COMMENT '价格',
    `unit_weight`  double                                                         NULL     DEFAULT 0 COMMENT '单重',
    `create_by`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '创建者',
    `create_time`  datetime                                                       NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '更新者',
    `update_time`  datetime                                                       NULL     DEFAULT NULL COMMENT '更新时间',
    `remark`       varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 3
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '产品规格表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cy_product_spec
-- ----------------------------
INSERT INTO `cy_product_spec`
VALUES (1, 1, '单立柱  合抱立柱', '90*70',
        '{\"钢材比重\":\"7.85\",\"开料尺寸\":\"245\",\"底脚价格 (元)\":\"3\",\"材料厚度 (mm)\":\"1.5\",\"立柱高度 (mm)\":\"3225\",\"价位(元)\":\"5200\",\"底脚价格(元)\":\"3.5\"}',
        51.38, 9.7, 'admin', '2024-09-07 20:11:11', 'admin', '2024-09-13 14:28:51', '');
INSERT INTO `cy_product_spec`
VALUES (2, 1, '单立柱  合抱立柱', '90*140',
        '{\"钢材比重\":\"7.85\",\"开料尺寸\":\"245\",\"底脚价格 (元)\":\"7.5\",\"材料厚度 (mm)\":\"2\",\"立柱高度 (mm)\":\"3500\",\"价位(元)\":\"5200\",\"底脚价格(元)\":\"3.2\"}',
        147.51, 27.78, 'admin', '2024-09-07 20:11:11', 'admin', '2024-09-13 14:28:51', '');

-- ----------------------------
-- Table structure for gen_table
-- ----------------------------
DROP TABLE IF EXISTS `gen_table`;
CREATE TABLE `gen_table`
(
    `table_id`          bigint(20)                                                     NOT NULL AUTO_INCREMENT COMMENT '编号',
    `table_name`        varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '表名称',
    `table_comment`     varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '表描述',
    `sub_table_name`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '关联子表的表名',
    `sub_table_fk_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '子表关联的外键名',
    `class_name`        varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '实体类名称',
    `tpl_category`      varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT 'crud' COMMENT '使用的模板（crud单表操作 tree树表操作）',
    `tpl_web_type`      varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT '' COMMENT '前端模板类型（element-ui模版 element-plus模版）',
    `package_name`      varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT NULL COMMENT '生成包路径',
    `module_name`       varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '生成模块名',
    `business_name`     varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '生成业务名',
    `function_name`     varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '生成功能名',
    `function_author`   varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '生成功能作者',
    `gen_type`          char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci       NULL DEFAULT '0' COMMENT '生成代码方式（0zip压缩包 1自定义路径）',
    `gen_path`          varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '/' COMMENT '生成路径（不填默认项目路径）',
    `options`           varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '其它生成选项',
    `create_by`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT '' COMMENT '创建者',
    `create_time`       datetime                                                       NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT '' COMMENT '更新者',
    `update_time`       datetime                                                       NULL DEFAULT NULL COMMENT '更新时间',
    `remark`            varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`table_id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 11
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of gen_table
-- ----------------------------
INSERT INTO `gen_table`
VALUES (3, 'cy_product', '产品表', 'cy_product_spec', 'product_id', 'Product', 'sub', 'element-ui',
        'com.ruoyi.business.doc', 'doc', 'product', '产品', 'hongru', '0', '/', '{\"parentMenuId\":\"2006\"}', 'admin',
        '2024-09-06 05:00:40', '', '2024-09-06 05:02:44', NULL);
INSERT INTO `gen_table`
VALUES (4, 'cy_product_spec', '产品规格表', NULL, NULL, 'ProductSpec', 'crud', 'element-ui', 'com.ruoyi.business.doc',
        'doc', 'product_spec', '产品规格', 'hongru', '0', '/', '{\"parentMenuId\":\"2006\"}', 'admin',
        '2024-09-06 05:00:40', '', '2024-09-06 05:02:38', NULL);
INSERT INTO `gen_table`
VALUES (5, 'cy_customer', '客户表', NULL, NULL, 'Customer', 'crud', 'element-ui', 'com.ruoyi.business.doc', 'business',
        'customer', '客户', 'hongru', '0', '/', '{}', 'admin', '2024-09-08 03:07:23', '', '2024-09-09 01:55:50', NULL);
INSERT INTO `gen_table`
VALUES (6, 'cy_customer_after', '客户售后表', NULL, NULL, 'CustomerAfter', 'crud', 'element-ui',
        'com.ruoyi.business.doc', 'doc', 'customer_after', '客户售后', 'hongru', '0', '/',
        '{\"parentMenuId\":\"2006\"}', 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:27:34', NULL);
INSERT INTO `gen_table`
VALUES (7, 'cy_customer_follow', '客户跟进表', NULL, NULL, 'CustomerFollow', 'crud', 'element-ui',
        'com.ruoyi.business.doc', 'doc', 'customer_follow', '客户跟进', 'hongru', '0', '/',
        '{\"parentMenuId\":\"2006\"}', 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:34:24', NULL);
INSERT INTO `gen_table`
VALUES (8, 'cy_customer_refund', '客户回访表', NULL, NULL, 'CustomerRefund', 'crud', 'element-ui',
        'com.ruoyi.business.doc', 'doc', 'customer_refund', '客户回访', 'hongru', '0', '/', '{\"parentMenuId\":2006}',
        'admin', '2024-09-08 03:07:23', '', '2024-09-08 03:08:12', NULL);
INSERT INTO `gen_table`
VALUES (9, 'cy_order', '订单表', 'cy_order_product', 'order_id', 'Order', 'sub', 'element-ui',
        'com.ruoyi.business.order', 'order', 'order', '订单', 'hongru', '0', '/', '{\"parentMenuId\":\"2008\"}',
        'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11', NULL);
INSERT INTO `gen_table`
VALUES (10, 'cy_order_product', '订单产品表', NULL, NULL, 'OrderProduct', 'crud', 'element-ui',
        'com.ruoyi.business.order', 'order', 'order_product', '订单产品', 'hongru', '0', '/', '{}', 'admin',
        '2024-09-10 22:58:36', '', '2024-09-10 22:59:50', NULL);

-- ----------------------------
-- Table structure for gen_table_column
-- ----------------------------
DROP TABLE IF EXISTS `gen_table_column`;
CREATE TABLE `gen_table_column`
(
    `column_id`      bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '编号',
    `table_id`       bigint(20)                                                    NULL DEFAULT NULL COMMENT '归属表编号',
    `column_name`    varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '列名称',
    `column_comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '列描述',
    `column_type`    varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '列类型',
    `java_type`      varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'JAVA类型',
    `java_field`     varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'JAVA字段名',
    `is_pk`          char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT NULL COMMENT '是否主键（1是）',
    `is_increment`   char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT NULL COMMENT '是否自增（1是）',
    `is_required`    char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT NULL COMMENT '是否必填（1是）',
    `is_insert`      char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT NULL COMMENT '是否为插入字段（1是）',
    `is_edit`        char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT NULL COMMENT '是否编辑字段（1是）',
    `is_list`        char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT NULL COMMENT '是否列表字段（1是）',
    `is_query`       char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT NULL COMMENT '是否查询字段（1是）',
    `query_type`     varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'EQ' COMMENT '查询方式（等于、不等于、大于、小于、范围）',
    `html_type`      varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）',
    `dict_type`      varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典类型',
    `sort`           int(11)                                                       NULL DEFAULT NULL COMMENT '排序',
    `create_by`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '创建者',
    `create_time`    datetime                                                      NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '更新者',
    `update_time`    datetime                                                      NULL DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`column_id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 150
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表字段'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------
INSERT INTO `gen_table_column`
VALUES (22, 3, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:44');
INSERT INTO `gen_table_column`
VALUES (23, 3, 'name', '名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '',
        2, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:44');
INSERT INTO `gen_table_column`
VALUES (24, 3, 'spec_modal', '规格模版', 'varchar(512)', 'String', 'specModal', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'textarea', '', 3, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:44');
INSERT INTO `gen_table_column`
VALUES (25, 3, 'operation_formula', '运算公式', 'varchar(1024)', 'String', 'operationFormula', '0', '0', '0', '1', '1',
        '1', '1', 'EQ', 'textarea', '', 4, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:44');
INSERT INTO `gen_table_column`
VALUES (26, 3, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 5, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:44');
INSERT INTO `gen_table_column`
VALUES (27, 3, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'datetime', '', 6, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:44');
INSERT INTO `gen_table_column`
VALUES (28, 3, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 7, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:44');
INSERT INTO `gen_table_column`
VALUES (29, 3, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 8, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:44');
INSERT INTO `gen_table_column`
VALUES (30, 3, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 9, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:44');
INSERT INTO `gen_table_column`
VALUES (31, 4, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:38');
INSERT INTO `gen_table_column`
VALUES (32, 4, 'product_id', '产品编号', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 2, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:38');
INSERT INTO `gen_table_column`
VALUES (33, 4, 'product_name', '产品名称', 'varchar(64)', 'String', 'productName', '0', '0', '1', '1', '1', '1', '1',
        'LIKE', 'input', '', 3, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:38');
INSERT INTO `gen_table_column`
VALUES (34, 4, 'name', '名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '',
        4, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:38');
INSERT INTO `gen_table_column`
VALUES (35, 4, 'settle', '配置', 'varchar(1024)', 'String', 'settle', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'textarea', '', 5, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:38');
INSERT INTO `gen_table_column`
VALUES (36, 4, 'price', '价格', 'double', 'Double', 'price', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6,
        'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:38');
INSERT INTO `gen_table_column`
VALUES (37, 4, 'unit_weight', '单重', 'double', 'Double', 'unitWeight', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 7, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:38');
INSERT INTO `gen_table_column`
VALUES (38, 4, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 8, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:38');
INSERT INTO `gen_table_column`
VALUES (39, 4, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'datetime', '', 9, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:38');
INSERT INTO `gen_table_column`
VALUES (40, 4, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 10, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:38');
INSERT INTO `gen_table_column`
VALUES (41, 4, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 11, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:38');
INSERT INTO `gen_table_column`
VALUES (42, 4, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 12, 'admin', '2024-09-06 05:00:40', '', '2024-09-06 05:02:38');
INSERT INTO `gen_table_column`
VALUES (43, 5, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-09-08 03:07:23', '', '2024-09-09 01:55:50');
INSERT INTO `gen_table_column`
VALUES (44, 5, 'name', '名称', 'varchar(64)', 'String', 'name', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '',
        2, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 01:55:50');
INSERT INTO `gen_table_column`
VALUES (45, 5, 'phone', '电话', 'varchar(64)', 'String', 'phone', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input',
        '', 3, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 01:55:50');
INSERT INTO `gen_table_column`
VALUES (46, 5, 'address', '地址', 'varchar(512)', 'String', 'address', '0', '0', '0', '1', '1', '1', '1', 'LIKE',
        'textarea', '', 4, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 01:55:50');
INSERT INTO `gen_table_column`
VALUES (47, 5, 'product_id', '咨询产品编号', 'bigint(20)', 'Long', 'productId', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 5, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 01:55:50');
INSERT INTO `gen_table_column`
VALUES (48, 5, 'product_name', '咨询产品', 'varchar(64)', 'String', 'productName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 6, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 01:55:50');
INSERT INTO `gen_table_column`
VALUES (49, 5, 'store_name', '店铺', 'varchar(64)', 'String', 'storeName', '0', '0', '0', '1', '1', '1', '1', 'LIKE',
        'input', '', 7, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 01:55:50');
INSERT INTO `gen_table_column`
VALUES (50, 5, 'wang_name', '旺旺', 'varchar(64)', 'String', 'wangName', '0', '0', '0', '1', '1', '1', '1', 'LIKE',
        'input', '', 8, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 01:55:50');
INSERT INTO `gen_table_column`
VALUES (51, 5, 'order_no', '单号', 'varchar(64)', 'String', 'orderNo', '0', '0', '0', '1', '1', '1', '1', 'LIKE',
        'input', '', 9, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 01:55:50');
INSERT INTO `gen_table_column`
VALUES (52, 5, 'deal_status', '交易状态', 'varchar(64)', 'String', 'dealStatus', '0', '0', '0', '1', '1', '1', '1',
        'EQ', 'select', 'cw_customer_deal_status', 10, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 01:55:50');
INSERT INTO `gen_table_column`
VALUES (53, 5, 'status_remark', '备注', 'varchar(64)', 'String', 'statusRemark', '0', '0', '0', '1', '1', '1', '1',
        'EQ', 'input', '', 11, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 01:55:50');
INSERT INTO `gen_table_column`
VALUES (54, 5, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 12, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 01:55:50');
INSERT INTO `gen_table_column`
VALUES (55, 5, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'datetime', '', 13, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 01:55:50');
INSERT INTO `gen_table_column`
VALUES (56, 5, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 14, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 01:55:50');
INSERT INTO `gen_table_column`
VALUES (57, 5, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 15, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 01:55:50');
INSERT INTO `gen_table_column`
VALUES (58, 5, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 16, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 01:55:50');
INSERT INTO `gen_table_column`
VALUES (59, 6, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:27:34');
INSERT INTO `gen_table_column`
VALUES (60, 6, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 2, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:27:34');
INSERT INTO `gen_table_column`
VALUES (61, 6, 'customer_name', '客户名称', 'varchar(64)', 'String', 'customerName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 3, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:27:34');
INSERT INTO `gen_table_column`
VALUES (62, 6, 'after_date', '售后时间', 'datetime', 'Date', 'afterDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN',
        'datetime', '', 4, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:27:34');
INSERT INTO `gen_table_column`
VALUES (63, 6, 'title', '标题', 'varchar(64)', 'String', 'title', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        5, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:27:34');
INSERT INTO `gen_table_column`
VALUES (64, 6, 'content', '售后内容', 'longtext', 'String', 'content', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'editor', '', 6, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:27:34');
INSERT INTO `gen_table_column`
VALUES (65, 6, 'charge_id', '负责人编号', 'bigint(20)', 'Long', 'chargeId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 7, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:27:34');
INSERT INTO `gen_table_column`
VALUES (66, 6, 'charge_name', '负责人', 'varchar(64)', 'String', 'chargeName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 8, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:27:34');
INSERT INTO `gen_table_column`
VALUES (67, 6, 'status', '状态', 'varchar(64)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select',
        'cw_customer_after_status', 9, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:27:34');
INSERT INTO `gen_table_column`
VALUES (68, 6, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 10, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:27:34');
INSERT INTO `gen_table_column`
VALUES (69, 6, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'datetime', '', 11, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:27:34');
INSERT INTO `gen_table_column`
VALUES (70, 6, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 12, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:27:34');
INSERT INTO `gen_table_column`
VALUES (71, 6, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 13, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:27:34');
INSERT INTO `gen_table_column`
VALUES (72, 6, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 14, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:27:34');
INSERT INTO `gen_table_column`
VALUES (73, 7, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:34:24');
INSERT INTO `gen_table_column`
VALUES (74, 7, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 2, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:34:24');
INSERT INTO `gen_table_column`
VALUES (75, 7, 'customer_name', '客户名称', 'varchar(64)', 'String', 'customerName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 3, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:34:24');
INSERT INTO `gen_table_column`
VALUES (76, 7, 'follow_date', '跟进时间', 'datetime', 'Date', 'followDate', '0', '0', '0', '1', '1', '1', '1',
        'BETWEEN', 'datetime', '', 4, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:34:24');
INSERT INTO `gen_table_column`
VALUES (77, 7, 'title', '标题', 'varchar(64)', 'String', 'title', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        5, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:34:24');
INSERT INTO `gen_table_column`
VALUES (78, 7, 'content', '跟进内容', 'longtext', 'String', 'content', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'editor', '', 6, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:34:24');
INSERT INTO `gen_table_column`
VALUES (79, 7, 'charge_id', '负责人编号', 'bigint(20)', 'Long', 'chargeId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 7, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:34:24');
INSERT INTO `gen_table_column`
VALUES (80, 7, 'charge_name', '负责人', 'varchar(64)', 'String', 'chargeName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 8, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:34:24');
INSERT INTO `gen_table_column`
VALUES (81, 7, 'status', '状态', 'varchar(64)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select',
        'cw_customer_follow_status', 9, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:34:24');
INSERT INTO `gen_table_column`
VALUES (82, 7, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 10, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:34:24');
INSERT INTO `gen_table_column`
VALUES (83, 7, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'datetime', '', 11, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:34:24');
INSERT INTO `gen_table_column`
VALUES (84, 7, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 12, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:34:24');
INSERT INTO `gen_table_column`
VALUES (85, 7, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 13, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:34:24');
INSERT INTO `gen_table_column`
VALUES (86, 7, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 14, 'admin', '2024-09-08 03:07:23', '', '2024-09-09 02:34:24');
INSERT INTO `gen_table_column`
VALUES (87, 8, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-09-08 03:07:23', '', '2024-09-08 03:08:12');
INSERT INTO `gen_table_column`
VALUES (88, 8, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 2, 'admin', '2024-09-08 03:07:23', '', '2024-09-08 03:08:12');
INSERT INTO `gen_table_column`
VALUES (89, 8, 'customer_name', '客户名称', 'varchar(64)', 'String', 'customerName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 3, 'admin', '2024-09-08 03:07:23', '', '2024-09-08 03:08:12');
INSERT INTO `gen_table_column`
VALUES (90, 8, 'refund_date', '售后时间', 'datetime', 'Date', 'refundDate', '0', '0', '0', '1', '1', '1', '1',
        'BETWEEN', 'datetime', '', 4, 'admin', '2024-09-08 03:07:23', '', '2024-09-08 03:08:12');
INSERT INTO `gen_table_column`
VALUES (91, 8, 'title', '标题', 'varchar(64)', 'String', 'title', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        5, 'admin', '2024-09-08 03:07:23', '', '2024-09-08 03:08:12');
INSERT INTO `gen_table_column`
VALUES (92, 8, 'content', '售后内容', 'longtext', 'String', 'content', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'editor', '', 6, 'admin', '2024-09-08 03:07:23', '', '2024-09-08 03:08:12');
INSERT INTO `gen_table_column`
VALUES (93, 8, 'charge_id', '负责人编号', 'bigint(20)', 'Long', 'chargeId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 7, 'admin', '2024-09-08 03:07:23', '', '2024-09-08 03:08:12');
INSERT INTO `gen_table_column`
VALUES (94, 8, 'charge_name', '负责人', 'varchar(64)', 'String', 'chargeName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 8, 'admin', '2024-09-08 03:07:23', '', '2024-09-08 03:08:12');
INSERT INTO `gen_table_column`
VALUES (95, 8, 'status', '状态', 'varchar(64)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 9, 'admin', '2024-09-08 03:07:23', '', '2024-09-08 03:08:12');
INSERT INTO `gen_table_column`
VALUES (96, 8, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 10, 'admin', '2024-09-08 03:07:23', '', '2024-09-08 03:08:12');
INSERT INTO `gen_table_column`
VALUES (97, 8, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'datetime', '', 11, 'admin', '2024-09-08 03:07:23', '', '2024-09-08 03:08:12');
INSERT INTO `gen_table_column`
VALUES (98, 8, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 12, 'admin', '2024-09-08 03:07:23', '', '2024-09-08 03:08:12');
INSERT INTO `gen_table_column`
VALUES (99, 8, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 13, 'admin', '2024-09-08 03:07:23', '', '2024-09-08 03:08:12');
INSERT INTO `gen_table_column`
VALUES (100, 8, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 14, 'admin', '2024-09-08 03:07:23', '', '2024-09-08 03:08:12');
INSERT INTO `gen_table_column`
VALUES (101, 9, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (102, 9, 'type', '订单类型', 'varchar(64)', 'String', 'type', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 2, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (103, 9, 'serial_number', '单号', 'varchar(64)', 'String', 'serialNumber', '0', '0', '0', '1', '1', '1', '1',
        'EQ', 'input', '', 3, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (104, 9, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 4, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (105, 9, 'customer_name', '客户', 'varchar(64)', 'String', 'customerName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 5, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (106, 9, 'phone', '电话', 'varchar(64)', 'String', 'phone', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input',
        '', 6, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (107, 9, 'address', '地址', 'varchar(256)', 'String', 'address', '0', '0', '0', '1', '1', '1', '1', 'LIKE',
        'input', '', 7, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (108, 9, 'business_id', '业务员编号', 'bigint(20)', 'Long', 'businessId', '0', '0', '0', '1', '1', '1', '1',
        'EQ', 'input', '', 8, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (109, 9, 'business_name', '业务员', 'varchar(64)', 'String', 'businessName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 9, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (110, 9, 'order_people', '下单人', 'varchar(64)', 'String', 'orderPeople', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 10, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (111, 9, 'order_date', '下单日期', 'datetime', 'Date', 'orderDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN',
        'datetime', '', 11, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (112, 9, 'delivery_date', '出货日期', 'datetime', 'Date', 'deliveryDate', '0', '0', '0', '1', '1', '1', '1',
        'BETWEEN', 'datetime', '', 12, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (113, 9, 'install_date', '安装日期', 'datetime', 'Date', 'installDate', '0', '0', '0', '1', '1', '1', '1',
        'BETWEEN', 'datetime', '', 13, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (114, 9, 'payment_certificate', '付款凭证', 'longtext', 'String', 'paymentCertificate', '0', '0', '0', '1', '1',
        '1', '1', 'EQ', 'imageUpload', '', 14, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (115, 9, 'trans_fee', '运费', 'double', 'Double', 'transFee', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 15, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (116, 9, 'install_fee', '安装费', 'double', 'Double', 'installFee', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 16, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (117, 9, 'tax', '税金', 'double', 'Double', 'tax', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 17,
        'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (118, 9, 'extra_fee', '其他费用', 'double', 'Double', 'extraFee', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 18, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (119, 9, 'total_amount', '合同总价', 'double', 'Double', 'totalAmount', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 20, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (120, 9, 'refund', '回单', 'varchar(64)', 'String', 'refund', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 21, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (121, 9, 'delivery_method', '出货方式', 'varchar(64)', 'String', 'deliveryMethod', '0', '0', '0', '1', '1', '1',
        '1', 'EQ', 'select', 'cw_order_delivery_method', 22, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (122, 9, 'weight', '重量', 'double', 'Double', 'weight', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        23, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (123, 9, 'volume', '体积', 'double', 'Double', 'volume', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        24, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:12');
INSERT INTO `gen_table_column`
VALUES (124, 9, 'shelves_type', '货架类型', 'varchar(64)', 'String', 'shelvesType', '0', '0', '0', '1', '1', '1', '1',
        'EQ', 'select', '', 25, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:12');
INSERT INTO `gen_table_column`
VALUES (125, 9, 'status', '订单状态', 'varchar(64)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'radio', '', 26, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:12');
INSERT INTO `gen_table_column`
VALUES (126, 9, 'remark', '备注', 'longtext', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', 'textarea',
        '', 27, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:12');
INSERT INTO `gen_table_column`
VALUES (127, 9, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 28, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:12');
INSERT INTO `gen_table_column`
VALUES (128, 9, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'datetime', '', 29, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:12');
INSERT INTO `gen_table_column`
VALUES (129, 9, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 30, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:12');
INSERT INTO `gen_table_column`
VALUES (130, 9, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 31, 'admin', '2024-09-10 22:58:36', '', '2024-09-11 01:24:12');
INSERT INTO `gen_table_column`
VALUES (131, 10, 'id', '编号', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-09-10 22:58:36', '', '2024-09-13 02:31:30');
INSERT INTO `gen_table_column`
VALUES (132, 10, 'order_id', '订单编号', 'bigint(20)', 'Long', 'orderId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 2, 'admin', '2024-09-10 22:58:36', '', '2024-09-13 02:31:30');
INSERT INTO `gen_table_column`
VALUES (133, 10, 'product_name', '产品名称', 'varchar(64)', 'String', 'productName', '0', '0', '1', '1', '1', '1', '1',
        'LIKE', 'input', '', 4, 'admin', '2024-09-10 22:58:36', '', '2024-09-13 02:31:30');
INSERT INTO `gen_table_column`
VALUES (134, 10, 'name', '名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input',
        '', 6, 'admin', '2024-09-10 22:58:36', '', '2024-09-13 02:31:30');
INSERT INTO `gen_table_column`
VALUES (135, 10, 'settle', '配置', 'varchar(1024)', 'String', 'settle', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'textarea', '', 7, 'admin', '2024-09-10 22:58:36', '', '2024-09-13 02:31:30');
INSERT INTO `gen_table_column`
VALUES (136, 10, 'price', '价格', 'double', 'Double', 'price', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8,
        'admin', '2024-09-10 22:58:36', '', '2024-09-13 02:31:30');
INSERT INTO `gen_table_column`
VALUES (137, 10, 'unit_weight', '单重', 'double', 'Double', 'unitWeight', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 9, 'admin', '2024-09-10 22:58:36', '', '2024-09-13 02:31:30');
INSERT INTO `gen_table_column`
VALUES (138, 10, 'count', '数量', 'double', 'Double', 'count', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 10,
        'admin', '2024-09-10 22:58:36', '', '2024-09-13 02:31:30');
INSERT INTO `gen_table_column`
VALUES (139, 10, 'weight', '重量', 'double', 'Double', 'weight', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        11, 'admin', '2024-09-10 22:58:36', '', '2024-09-13 02:31:30');
INSERT INTO `gen_table_column`
VALUES (140, 10, 'volume', '体积', 'double', 'Double', 'volume', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        12, 'admin', '2024-09-10 22:58:36', '', '2024-09-13 02:31:30');
INSERT INTO `gen_table_column`
VALUES (141, 10, 'total_amount', '总价', 'double', 'Double', 'totalAmount', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 13, 'admin', '2024-09-10 22:58:36', '', '2024-09-13 02:31:30');
INSERT INTO `gen_table_column`
VALUES (142, 10, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 14, 'admin', '2024-09-10 22:58:36', '', '2024-09-13 02:31:30');
INSERT INTO `gen_table_column`
VALUES (143, 10, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL,
        'EQ', 'datetime', '', 15, 'admin', '2024-09-10 22:58:36', '', '2024-09-13 02:31:30');
INSERT INTO `gen_table_column`
VALUES (144, 10, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 16, 'admin', '2024-09-10 22:58:36', '', '2024-09-13 02:31:30');
INSERT INTO `gen_table_column`
VALUES (145, 10, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 17, 'admin', '2024-09-10 22:58:36', '', '2024-09-13 02:31:30');
INSERT INTO `gen_table_column`
VALUES (146, 10, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 18, 'admin', '2024-09-10 22:58:36', '', '2024-09-13 02:31:30');
INSERT INTO `gen_table_column`
VALUES (147, 9, 'profit', '利润', 'double', 'Double', 'profit', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        19, '', '2024-09-10 23:05:08', '', '2024-09-11 01:24:11');
INSERT INTO `gen_table_column`
VALUES (148, 10, 'product_id', '产品编号', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 3, '', '2024-09-10 23:10:39', '', '2024-09-13 02:31:30');
INSERT INTO `gen_table_column`
VALUES (149, 10, 'spec_modal', '产品规格模版', 'varchar(512)', 'String', 'specModal', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'textarea', '', 5, '', '2024-09-13 02:31:30', '', NULL);

-- ----------------------------
-- Table structure for qrtz_blob_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_blob_triggers`;
CREATE TABLE `qrtz_blob_triggers`
(
    `sched_name`    varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
    `trigger_name`  varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
    `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
    `blob_data`     blob                                                          NULL COMMENT '存放持久化Trigger对象',
    PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
    CONSTRAINT `qrtz_blob_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = 'Blob类型的触发器表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_blob_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_calendars
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_calendars`;
CREATE TABLE `qrtz_calendars`
(
    `sched_name`    varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
    `calendar_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '日历名称',
    `calendar`      blob                                                          NOT NULL COMMENT '存放持久化calendar对象',
    PRIMARY KEY (`sched_name`, `calendar_name`) USING BTREE
) ENGINE = InnoDB
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '日历信息表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_calendars
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_cron_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_cron_triggers`;
CREATE TABLE `qrtz_cron_triggers`
(
    `sched_name`      varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
    `trigger_name`    varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
    `trigger_group`   varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
    `cron_expression` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'cron表达式',
    `time_zone_id`    varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT NULL COMMENT '时区',
    PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
    CONSTRAINT `qrtz_cron_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = 'Cron类型的触发器表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_cron_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_fired_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_fired_triggers`;
CREATE TABLE `qrtz_fired_triggers`
(
    `sched_name`        varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
    `entry_id`          varchar(95) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '调度器实例id',
    `trigger_name`      varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
    `trigger_group`     varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
    `instance_name`     varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度器实例名',
    `fired_time`        bigint(13)                                                    NOT NULL COMMENT '触发的时间',
    `sched_time`        bigint(13)                                                    NOT NULL COMMENT '定时器制定的时间',
    `priority`          int(11)                                                       NOT NULL COMMENT '优先级',
    `state`             varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '状态',
    `job_name`          varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '任务名称',
    `job_group`         varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '任务组名',
    `is_nonconcurrent`  varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '是否并发',
    `requests_recovery` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '是否接受恢复执行',
    PRIMARY KEY (`sched_name`, `entry_id`) USING BTREE
) ENGINE = InnoDB
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '已触发的触发器表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_fired_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_job_details
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_job_details`;
CREATE TABLE `qrtz_job_details`
(
    `sched_name`        varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
    `job_name`          varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '任务名称',
    `job_group`         varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '任务组名',
    `description`       varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '相关介绍',
    `job_class_name`    varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '执行任务类名称',
    `is_durable`        varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL COMMENT '是否持久化',
    `is_nonconcurrent`  varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL COMMENT '是否并发',
    `is_update_data`    varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL COMMENT '是否更新数据',
    `requests_recovery` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL COMMENT '是否接受恢复执行',
    `job_data`          blob                                                          NULL COMMENT '存放持久化job对象',
    PRIMARY KEY (`sched_name`, `job_name`, `job_group`) USING BTREE
) ENGINE = InnoDB
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '任务详细信息表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_job_details
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_locks
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_locks`;
CREATE TABLE `qrtz_locks`
(
    `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
    `lock_name`  varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '悲观锁名称',
    PRIMARY KEY (`sched_name`, `lock_name`) USING BTREE
) ENGINE = InnoDB
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '存储的悲观锁信息表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_locks
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_paused_trigger_grps
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_paused_trigger_grps`;
CREATE TABLE `qrtz_paused_trigger_grps`
(
    `sched_name`    varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
    `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
    PRIMARY KEY (`sched_name`, `trigger_group`) USING BTREE
) ENGINE = InnoDB
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '暂停的触发器表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_paused_trigger_grps
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_scheduler_state
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_scheduler_state`;
CREATE TABLE `qrtz_scheduler_state`
(
    `sched_name`        varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
    `instance_name`     varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '实例名称',
    `last_checkin_time` bigint(13)                                                    NOT NULL COMMENT '上次检查时间',
    `checkin_interval`  bigint(13)                                                    NOT NULL COMMENT '检查间隔时间',
    PRIMARY KEY (`sched_name`, `instance_name`) USING BTREE
) ENGINE = InnoDB
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '调度器状态表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_scheduler_state
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_simple_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_simple_triggers`;
CREATE TABLE `qrtz_simple_triggers`
(
    `sched_name`      varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
    `trigger_name`    varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
    `trigger_group`   varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
    `repeat_count`    bigint(7)                                                     NOT NULL COMMENT '重复的次数统计',
    `repeat_interval` bigint(12)                                                    NOT NULL COMMENT '重复的间隔时间',
    `times_triggered` bigint(10)                                                    NOT NULL COMMENT '已经触发的次数',
    PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
    CONSTRAINT `qrtz_simple_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '简单触发器的信息表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_simple_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_simprop_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_simprop_triggers`;
CREATE TABLE `qrtz_simprop_triggers`
(
    `sched_name`    varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
    `trigger_name`  varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
    `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
    `str_prop_1`    varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'String类型的trigger的第一个参数',
    `str_prop_2`    varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'String类型的trigger的第二个参数',
    `str_prop_3`    varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'String类型的trigger的第三个参数',
    `int_prop_1`    int(11)                                                       NULL DEFAULT NULL COMMENT 'int类型的trigger的第一个参数',
    `int_prop_2`    int(11)                                                       NULL DEFAULT NULL COMMENT 'int类型的trigger的第二个参数',
    `long_prop_1`   bigint(20)                                                    NULL DEFAULT NULL COMMENT 'long类型的trigger的第一个参数',
    `long_prop_2`   bigint(20)                                                    NULL DEFAULT NULL COMMENT 'long类型的trigger的第二个参数',
    `dec_prop_1`    decimal(13, 4)                                                NULL DEFAULT NULL COMMENT 'decimal类型的trigger的第一个参数',
    `dec_prop_2`    decimal(13, 4)                                                NULL DEFAULT NULL COMMENT 'decimal类型的trigger的第二个参数',
    `bool_prop_1`   varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT 'Boolean类型的trigger的第一个参数',
    `bool_prop_2`   varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT 'Boolean类型的trigger的第二个参数',
    PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
    CONSTRAINT `qrtz_simprop_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '同步机制的行锁表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_simprop_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_triggers`;
CREATE TABLE `qrtz_triggers`
(
    `sched_name`     varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
    `trigger_name`   varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '触发器的名字',
    `trigger_group`  varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '触发器所属组的名字',
    `job_name`       varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_job_details表job_name的外键',
    `job_group`      varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_job_details表job_group的外键',
    `description`    varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '相关介绍',
    `next_fire_time` bigint(13)                                                    NULL DEFAULT NULL COMMENT '上一次触发时间（毫秒）',
    `prev_fire_time` bigint(13)                                                    NULL DEFAULT NULL COMMENT '下一次触发时间（默认为-1表示不触发）',
    `priority`       int(11)                                                       NULL DEFAULT NULL COMMENT '优先级',
    `trigger_state`  varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '触发器状态',
    `trigger_type`   varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL COMMENT '触发器的类型',
    `start_time`     bigint(13)                                                    NOT NULL COMMENT '开始时间',
    `end_time`       bigint(13)                                                    NULL DEFAULT NULL COMMENT '结束时间',
    `calendar_name`  varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '日程表名称',
    `misfire_instr`  smallint(2)                                                   NULL DEFAULT NULL COMMENT '补偿执行的策略',
    `job_data`       blob                                                          NULL COMMENT '存放持久化job对象',
    PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
    INDEX `sched_name` (`sched_name`, `job_name`, `job_group`) USING BTREE,
    CONSTRAINT `qrtz_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `job_name`, `job_group`) REFERENCES `qrtz_job_details` (`sched_name`, `job_name`, `job_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '触发器详细信息表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`
(
    `config_id`    int(5)                                                        NOT NULL AUTO_INCREMENT COMMENT '参数主键',
    `config_name`  varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '参数名称',
    `config_key`   varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '参数键名',
    `config_value` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '参数键值',
    `config_type`  char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT 'N' COMMENT '系统内置（Y是 N否）',
    `create_by`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '创建者',
    `create_time`  datetime                                                      NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '更新者',
    `update_time`  datetime                                                      NULL DEFAULT NULL COMMENT '更新时间',
    `remark`       varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`config_id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 8
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '参数配置表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config`
VALUES (1, '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-blue', 'Y', 'admin', '2024-08-27 04:46:39', '',
        NULL, '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO `sys_config`
VALUES (2, '用户管理-账号初始密码', 'sys.user.initPassword', '123456', 'Y', 'admin', '2024-08-27 04:46:39', '', NULL,
        '初始化密码 123456');
INSERT INTO `sys_config`
VALUES (3, '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-light', 'Y', 'admin', '2024-08-27 04:46:39', '', NULL,
        '深色主题theme-dark，浅色主题theme-light');
INSERT INTO `sys_config`
VALUES (4, '账号自助-验证码开关', 'sys.account.captchaEnabled', 'false', 'Y', 'admin', '2024-08-27 04:46:39', '', NULL,
        '是否开启验证码功能（true开启，false关闭）');
INSERT INTO `sys_config`
VALUES (5, '账号自助-是否开启用户注册功能', 'sys.account.registerUser', 'false', 'Y', 'admin', '2024-08-27 04:46:39',
        '', NULL, '是否开启注册用户功能（true开启，false关闭）');
INSERT INTO `sys_config`
VALUES (6, '用户登录-黑名单列表', 'sys.login.blackIPList', '', 'Y', 'admin', '2024-08-27 04:46:39', '', NULL,
        '设置登录IP黑名单限制，多个匹配项以;分隔，支持匹配（*通配、网段）');
INSERT INTO `sys_config`
VALUES (7, '多租户功能', 'sys.tenant.enable', 'false', 'Y', 'admin', '2024-08-27 04:46:39', '', NULL,
        '是否开启多租户功能（true开启，false关闭）');

-- ----------------------------
-- Table structure for sys_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_dept`;
CREATE TABLE `sys_dept`
(
    `dept_id`     bigint(20)                                                   NOT NULL AUTO_INCREMENT COMMENT '部门id',
    `parent_id`   bigint(20)                                                   NULL DEFAULT 0 COMMENT '父部门id',
    `ancestors`   varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '祖级列表',
    `dept_name`   varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '部门名称',
    `order_num`   int(4)                                                       NULL DEFAULT 0 COMMENT '显示顺序',
    `leader`      varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '负责人',
    `phone`       varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系电话',
    `email`       varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮箱',
    `status`      char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL DEFAULT '0' COMMENT '部门状态（0正常 1停用）',
    `del_flag`    char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
    `create_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
    `create_time` datetime                                                     NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
    `update_time` datetime                                                     NULL DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`dept_id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 110
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '部门表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
INSERT INTO `sys_dept`
VALUES (100, 0, '0', '谷雨科技', 0, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-08-27 04:46:38', '', NULL);
INSERT INTO `sys_dept`
VALUES (101, 100, '0,100', '深圳总公司', 1, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-08-27 04:46:38', '', NULL);
INSERT INTO `sys_dept`
VALUES (102, 100, '0,100', '长沙分公司', 2, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-08-27 04:46:38', '', NULL);
INSERT INTO `sys_dept`
VALUES (103, 101, '0,100,101', '研发部门', 1, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-08-27 04:46:38', '', NULL);
INSERT INTO `sys_dept`
VALUES (104, 101, '0,100,101', '市场部门', 2, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-08-27 04:46:38', '', NULL);
INSERT INTO `sys_dept`
VALUES (105, 101, '0,100,101', '测试部门', 3, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-08-27 04:46:38', '', NULL);
INSERT INTO `sys_dept`
VALUES (106, 101, '0,100,101', '财务部门', 4, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-08-27 04:46:38', '', NULL);
INSERT INTO `sys_dept`
VALUES (107, 101, '0,100,101', '运维部门', 5, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-08-27 04:46:38', '', NULL);
INSERT INTO `sys_dept`
VALUES (108, 102, '0,100,102', '市场部门', 1, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-08-27 04:46:38', '', NULL);
INSERT INTO `sys_dept`
VALUES (109, 102, '0,100,102', '财务部门', 2, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-08-27 04:46:38', '', NULL);

-- ----------------------------
-- Table structure for sys_dict_data
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_data`;
CREATE TABLE `sys_dict_data`
(
    `dict_code`   bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '字典编码',
    `dict_sort`   int(4)                                                        NULL DEFAULT 0 COMMENT '字典排序',
    `dict_label`  varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典标签',
    `dict_value`  varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典键值',
    `dict_type`   varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典类型',
    `css_class`   varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '样式属性（其他样式扩展）',
    `list_class`  varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '表格回显样式',
    `is_default`  char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT 'N' COMMENT '是否默认（Y是 N否）',
    `status`      char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
    `create_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '创建者',
    `create_time` datetime                                                      NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '更新者',
    `update_time` datetime                                                      NULL DEFAULT NULL COMMENT '更新时间',
    `remark`      varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`dict_code`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 44
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '字典数据表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
INSERT INTO `sys_dict_data`
VALUES (1, 1, '男', '0', 'sys_user_sex', '', '', 'Y', '0', 'admin', '2024-08-27 04:46:38', '', NULL, '性别男');
INSERT INTO `sys_dict_data`
VALUES (2, 2, '女', '1', 'sys_user_sex', '', '', 'N', '0', 'admin', '2024-08-27 04:46:38', '', NULL, '性别女');
INSERT INTO `sys_dict_data`
VALUES (3, 3, '未知', '2', 'sys_user_sex', '', '', 'N', '0', 'admin', '2024-08-27 04:46:38', '', NULL, '性别未知');
INSERT INTO `sys_dict_data`
VALUES (4, 1, '显示', '0', 'sys_show_hide', '', 'primary', 'Y', '0', 'admin', '2024-08-27 04:46:38', '', NULL,
        '显示菜单');
INSERT INTO `sys_dict_data`
VALUES (5, 2, '隐藏', '1', 'sys_show_hide', '', 'danger', 'N', '0', 'admin', '2024-08-27 04:46:38', '', NULL,
        '隐藏菜单');
INSERT INTO `sys_dict_data`
VALUES (6, 1, '正常', '0', 'sys_normal_disable', '', 'primary', 'Y', '0', 'admin', '2024-08-27 04:46:38', '', NULL,
        '正常状态');
INSERT INTO `sys_dict_data`
VALUES (7, 2, '停用', '1', 'sys_normal_disable', '', 'danger', 'N', '0', 'admin', '2024-08-27 04:46:38', '', NULL,
        '停用状态');
INSERT INTO `sys_dict_data`
VALUES (8, 1, '正常', '0', 'sys_job_status', '', 'primary', 'Y', '0', 'admin', '2024-08-27 04:46:38', '', NULL,
        '正常状态');
INSERT INTO `sys_dict_data`
VALUES (9, 2, '暂停', '1', 'sys_job_status', '', 'danger', 'N', '0', 'admin', '2024-08-27 04:46:38', '', NULL,
        '停用状态');
INSERT INTO `sys_dict_data`
VALUES (10, 1, '默认', 'DEFAULT', 'sys_job_group', '', '', 'Y', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '默认分组');
INSERT INTO `sys_dict_data`
VALUES (11, 2, '系统', 'SYSTEM', 'sys_job_group', '', '', 'N', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '系统分组');
INSERT INTO `sys_dict_data`
VALUES (12, 1, '是', 'Y', 'sys_yes_no', '', 'primary', 'Y', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '系统默认是');
INSERT INTO `sys_dict_data`
VALUES (13, 2, '否', 'N', 'sys_yes_no', '', 'danger', 'N', '0', 'admin', '2024-08-27 04:46:39', '', NULL, '系统默认否');
INSERT INTO `sys_dict_data`
VALUES (14, 1, '通知', '1', 'sys_notice_type', '', 'warning', 'Y', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '通知');
INSERT INTO `sys_dict_data`
VALUES (15, 2, '公告', '2', 'sys_notice_type', '', 'success', 'N', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '公告');
INSERT INTO `sys_dict_data`
VALUES (16, 1, '正常', '0', 'sys_notice_status', '', 'primary', 'Y', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '正常状态');
INSERT INTO `sys_dict_data`
VALUES (17, 2, '关闭', '1', 'sys_notice_status', '', 'danger', 'N', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '关闭状态');
INSERT INTO `sys_dict_data`
VALUES (18, 99, '其他', '0', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '其他操作');
INSERT INTO `sys_dict_data`
VALUES (19, 1, '新增', '1', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '新增操作');
INSERT INTO `sys_dict_data`
VALUES (20, 2, '修改', '2', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '修改操作');
INSERT INTO `sys_dict_data`
VALUES (21, 3, '删除', '3', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '删除操作');
INSERT INTO `sys_dict_data`
VALUES (22, 4, '授权', '4', 'sys_oper_type', '', 'primary', 'N', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '授权操作');
INSERT INTO `sys_dict_data`
VALUES (23, 5, '导出', '5', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '导出操作');
INSERT INTO `sys_dict_data`
VALUES (24, 6, '导入', '6', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '导入操作');
INSERT INTO `sys_dict_data`
VALUES (25, 7, '强退', '7', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '强退操作');
INSERT INTO `sys_dict_data`
VALUES (26, 8, '生成代码', '8', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '生成操作');
INSERT INTO `sys_dict_data`
VALUES (27, 9, '清空数据', '9', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '清空操作');
INSERT INTO `sys_dict_data`
VALUES (28, 1, '成功', '0', 'sys_common_status', '', 'primary', 'N', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '正常状态');
INSERT INTO `sys_dict_data`
VALUES (29, 2, '失败', '1', 'sys_common_status', '', 'danger', 'N', '0', 'admin', '2024-08-27 04:46:39', '', NULL,
        '停用状态');
INSERT INTO `sys_dict_data`
VALUES (30, 0, '未成交', '未成交', 'cw_customer_deal_status', NULL, 'default', 'N', '0', 'admin', '2024-09-09 01:54:34',
        '', NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (31, 1, '已成交', '已成交', 'cw_customer_deal_status', NULL, 'default', 'N', '0', 'admin', '2024-09-09 01:54:43',
        '', NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (32, 0, '待回复', '待回复', 'cw_customer_after_status', NULL, 'default', 'N', '0', 'admin',
        '2024-09-09 02:25:26', '', NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (33, 1, '已回复', '已回复', 'cw_customer_after_status', NULL, 'default', 'N', '0', 'admin',
        '2024-09-09 02:25:35', '', NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (34, 0, '待跟进', '待跟进', 'cw_customer_follow_status', NULL, 'default', 'N', '0', 'admin',
        '2024-09-09 02:33:47', '', NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (35, 0, '跟进中', '跟进中', 'cw_customer_follow_status', NULL, 'default', 'N', '0', 'admin',
        '2024-09-09 02:33:54', '', NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (36, 0, '跟进完', '跟进完', 'cw_customer_follow_status', NULL, 'default', 'N', '0', 'admin',
        '2024-09-09 02:34:02', '', NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (37, 0, '待预约', '待预约', 'cw_customer_refund_status', NULL, 'default', 'N', '0', 'admin',
        '2024-09-09 02:47:30', '', NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (38, 0, '已预约', '已预约', 'cw_customer_refund_status', NULL, 'default', 'N', '0', 'admin',
        '2024-09-09 02:47:37', '', NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (39, 0, '回访中', '回访中', 'cw_customer_refund_status', NULL, 'default', 'N', '0', 'admin',
        '2024-09-09 02:47:47', '', NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (40, 0, '已回访', '已回访', 'cw_customer_refund_status', NULL, 'default', 'N', '0', 'admin',
        '2024-09-09 02:47:55', '', NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (41, 0, '装柜', '装柜', 'cw_order_delivery_method', NULL, 'default', 'N', '0', 'admin', '2024-09-11 01:23:33',
        '', NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (42, 0, '自提', '自提', 'cw_order_delivery_method', NULL, 'default', 'N', '0', 'admin', '2024-09-11 01:23:40',
        '', NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (43, 0, '待定', '待定', 'cw_order_delivery_method', NULL, 'default', 'N', '0', 'admin', '2024-09-11 01:23:46',
        '', NULL, NULL);

-- ----------------------------
-- Table structure for sys_dict_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_type`;
CREATE TABLE `sys_dict_type`
(
    `dict_id`     bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '字典主键',
    `dict_name`   varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典名称',
    `dict_type`   varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典类型',
    `status`      char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
    `config_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT 'N' COMMENT '系统内置（Y是 N否）',
    `create_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '创建者',
    `create_time` datetime                                                      NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '更新者',
    `update_time` datetime                                                      NULL DEFAULT NULL COMMENT '更新时间',
    `remark`      varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`dict_id`) USING BTREE,
    UNIQUE INDEX `dict_type` (`dict_type`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 16
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '字典类型表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
INSERT INTO `sys_dict_type`
VALUES (1, '用户性别', 'sys_user_sex', '0', 'Y', 'admin', '2024-08-27 04:46:38', '', NULL, '用户性别列表');
INSERT INTO `sys_dict_type`
VALUES (2, '菜单状态', 'sys_show_hide', '0', 'Y', 'admin', '2024-08-27 04:46:38', '', NULL, '菜单状态列表');
INSERT INTO `sys_dict_type`
VALUES (3, '系统开关', 'sys_normal_disable', '0', 'Y', 'admin', '2024-08-27 04:46:38', '', NULL, '系统开关列表');
INSERT INTO `sys_dict_type`
VALUES (4, '任务状态', 'sys_job_status', '0', 'Y', 'admin', '2024-08-27 04:46:38', '', NULL, '任务状态列表');
INSERT INTO `sys_dict_type`
VALUES (5, '任务分组', 'sys_job_group', '0', 'Y', 'admin', '2024-08-27 04:46:38', '', NULL, '任务分组列表');
INSERT INTO `sys_dict_type`
VALUES (6, '系统是否', 'sys_yes_no', '0', 'Y', 'admin', '2024-08-27 04:46:38', '', NULL, '系统是否列表');
INSERT INTO `sys_dict_type`
VALUES (7, '通知类型', 'sys_notice_type', '0', 'Y', 'admin', '2024-08-27 04:46:38', '', NULL, '通知类型列表');
INSERT INTO `sys_dict_type`
VALUES (8, '通知状态', 'sys_notice_status', '0', 'Y', 'admin', '2024-08-27 04:46:38', '', NULL, '通知状态列表');
INSERT INTO `sys_dict_type`
VALUES (9, '操作类型', 'sys_oper_type', '0', 'Y', 'admin', '2024-08-27 04:46:38', '', NULL, '操作类型列表');
INSERT INTO `sys_dict_type`
VALUES (10, '系统状态', 'sys_common_status', '0', 'Y', 'admin', '2024-08-27 04:46:38', '', NULL, '登录状态列表');
INSERT INTO `sys_dict_type`
VALUES (11, '客户交易状态', 'cw_customer_deal_status', '0', 'N', 'admin', '2024-09-09 01:54:15', '', NULL, NULL);
INSERT INTO `sys_dict_type`
VALUES (12, '客户售后记录状态', 'cw_customer_after_status', '0', 'N', 'admin', '2024-09-09 02:25:12', 'admin',
        '2024-09-09 02:33:20', NULL);
INSERT INTO `sys_dict_type`
VALUES (13, '客户跟进记录状态', 'cw_customer_follow_status', '0', 'N', 'admin', '2024-09-09 02:33:35', '', NULL, NULL);
INSERT INTO `sys_dict_type`
VALUES (14, '客户回访记录状态', 'cw_customer_refund_status', '0', 'N', 'admin', '2024-09-09 02:47:19', '', NULL, NULL);
INSERT INTO `sys_dict_type`
VALUES (15, '订单出货方式', 'cw_order_delivery_method', '0', 'N', 'admin', '2024-09-11 01:22:50', '', NULL, NULL);

-- ----------------------------
-- Table structure for sys_job
-- ----------------------------
DROP TABLE IF EXISTS `sys_job`;
CREATE TABLE `sys_job`
(
    `job_id`          bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '任务ID',
    `job_name`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '任务名称',
    `job_group`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT 'DEFAULT' COMMENT '任务组名',
    `invoke_target`   varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调用目标字符串',
    `cron_expression` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT 'cron执行表达式',
    `misfire_policy`  varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '3' COMMENT '计划执行错误策略（1立即执行 2执行一次 3放弃执行）',
    `concurrent`      char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL     DEFAULT '1' COMMENT '是否并发执行（0允许 1禁止）',
    `status`          char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL     DEFAULT '0' COMMENT '状态（0正常 1暂停）',
    `create_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`     datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`     datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    `remark`          varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注信息',
    PRIMARY KEY (`job_id`, `job_name`, `job_group`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 4
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '定时任务调度表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_job
-- ----------------------------
INSERT INTO `sys_job`
VALUES (1, '系统默认（无参）', 'DEFAULT', 'ryTask.ryNoParams', '0/10 * * * * ?', '3', '1', '1', 'admin',
        '2024-08-27 04:46:39', '', NULL, '');
INSERT INTO `sys_job`
VALUES (2, '系统默认（有参）', 'DEFAULT', 'ryTask.ryParams(\'ry\')', '0/15 * * * * ?', '3', '1', '1', 'admin',
        '2024-08-27 04:46:39', '', NULL, '');
INSERT INTO `sys_job`
VALUES (3, '系统默认（多参）', 'DEFAULT', 'ryTask.ryMultipleParams(\'ry\', true, 2000L, 316.50D, 100)', '0/20 * * * * ?',
        '3', '1', '1', 'admin', '2024-08-27 04:46:39', '', NULL, '');

-- ----------------------------
-- Table structure for sys_job_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_job_log`;
CREATE TABLE `sys_job_log`
(
    `job_log_id`     bigint(20)                                                     NOT NULL AUTO_INCREMENT COMMENT '任务日志ID',
    `job_name`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL COMMENT '任务名称',
    `job_group`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL COMMENT '任务组名',
    `invoke_target`  varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '调用目标字符串',
    `job_message`    varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT NULL COMMENT '日志信息',
    `status`         char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci       NULL DEFAULT '0' COMMENT '执行状态（0正常 1失败）',
    `exception_info` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '异常信息',
    `create_time`    datetime                                                       NULL DEFAULT NULL COMMENT '创建时间',
    PRIMARY KEY (`job_log_id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '定时任务调度日志表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_job_log
-- ----------------------------

-- ----------------------------
-- Table structure for sys_logininfor
-- ----------------------------
DROP TABLE IF EXISTS `sys_logininfor`;
CREATE TABLE `sys_logininfor`
(
    `info_id`        bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '访问ID',
    `user_name`      varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '用户账号',
    `ipaddr`         varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '登录IP地址',
    `login_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '登录地点',
    `browser`        varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '浏览器类型',
    `os`             varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '操作系统',
    `status`         char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT '0' COMMENT '登录状态（0成功 1失败）',
    `msg`            varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '提示消息',
    `login_time`     datetime                                                      NULL DEFAULT NULL COMMENT '访问时间',
    PRIMARY KEY (`info_id`) USING BTREE,
    INDEX `idx_sys_logininfor_s` (`status`) USING BTREE,
    INDEX `idx_sys_logininfor_lt` (`login_time`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 5
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '系统访问记录'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------
INSERT INTO `sys_logininfor`
VALUES (1, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-09-07 19:52:07');
INSERT INTO `sys_logininfor`
VALUES (2, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-09-10 00:47:17');
INSERT INTO `sys_logininfor`
VALUES (3, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-09-10 22:35:37');
INSERT INTO `sys_logininfor`
VALUES (4, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-09-26 16:44:04');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`
(
    `menu_id`     bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
    `menu_name`   varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '菜单名称',
    `parent_id`   bigint(20)                                                    NULL DEFAULT 0 COMMENT '父菜单ID',
    `order_num`   int(4)                                                        NULL DEFAULT 0 COMMENT '显示顺序',
    `path`        varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '路由地址',
    `component`   varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '组件路径',
    `query`       varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '路由参数',
    `is_frame`    int(1)                                                        NULL DEFAULT 1 COMMENT '是否为外链（0是 1否）',
    `is_cache`    int(1)                                                        NULL DEFAULT 0 COMMENT '是否缓存（0缓存 1不缓存）',
    `menu_type`   char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT '' COMMENT '菜单类型（M目录 C菜单 F按钮）',
    `visible`     char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT '0' COMMENT '菜单状态（0显示 1隐藏）',
    `status`      char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT '0' COMMENT '菜单状态（0正常 1停用）',
    `perms`       varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '权限标识',
    `icon`        varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '#' COMMENT '菜单图标',
    `create_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '创建者',
    `create_time` datetime                                                      NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '更新者',
    `update_time` datetime                                                      NULL DEFAULT NULL COMMENT '更新时间',
    `remark`      varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '备注',
    PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 2046
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '菜单权限表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu`
VALUES (1, '系统管理', 0, 100, 'system', NULL, '', 1, 0, 'M', '0', '0', '', 'system', 'admin', '2024-08-27 04:46:38',
        'admin', '2024-08-27 04:55:21', '系统管理目录');
INSERT INTO `sys_menu`
VALUES (2, '系统监控', 0, 200, 'monitor', NULL, '', 1, 0, 'M', '0', '0', '', 'monitor', 'admin', '2024-08-27 04:46:38',
        'admin', '2024-08-27 04:55:27', '系统监控目录');
INSERT INTO `sys_menu`
VALUES (3, '系统工具', 0, 300, 'tool', NULL, '', 1, 0, 'M', '0', '0', '', 'tool', 'admin', '2024-08-27 04:46:38',
        'admin', '2024-08-27 04:55:24', '系统工具目录');
INSERT INTO `sys_menu`
VALUES (100, '用户管理', 1, 1, 'user', 'system/user/index', '', 1, 0, 'C', '0', '0', 'system:user:list', 'user',
        'admin', '2024-08-27 04:46:38', '', NULL, '用户管理菜单');
INSERT INTO `sys_menu`
VALUES (101, '角色管理', 1, 2, 'role', 'system/role/index', '', 1, 0, 'C', '0', '0', 'system:role:list', 'peoples',
        'admin', '2024-08-27 04:46:38', '', NULL, '角色管理菜单');
INSERT INTO `sys_menu`
VALUES (102, '菜单管理', 1, 3, 'menu', 'system/menu/index', '', 1, 0, 'C', '0', '0', 'system:menu:list', 'tree-table',
        'admin', '2024-08-27 04:46:38', '', NULL, '菜单管理菜单');
INSERT INTO `sys_menu`
VALUES (103, '部门管理', 1, 4, 'dept', 'system/dept/index', '', 1, 0, 'C', '0', '0', 'system:dept:list', 'tree',
        'admin', '2024-08-27 04:46:38', '', NULL, '部门管理菜单');
INSERT INTO `sys_menu`
VALUES (104, '岗位管理', 1, 5, 'post', 'system/post/index', '', 1, 0, 'C', '0', '0', 'system:post:list', 'post',
        'admin', '2024-08-27 04:46:38', '', NULL, '岗位管理菜单');
INSERT INTO `sys_menu`
VALUES (105, '字典管理', 1, 6, 'dict', 'system/dict/index', '', 1, 0, 'C', '0', '0', 'system:dict:list', 'dict',
        'admin', '2024-08-27 04:46:38', '', NULL, '字典管理菜单');
INSERT INTO `sys_menu`
VALUES (106, '参数设置', 1, 7, 'config', 'system/config/index', '', 1, 0, 'C', '0', '0', 'system:config:list', 'edit',
        'admin', '2024-08-27 04:46:38', '', NULL, '参数设置菜单');
INSERT INTO `sys_menu`
VALUES (107, '通知公告', 1, 8, 'notice', 'system/notice/index', '', 1, 0, 'C', '0', '0', 'system:notice:list',
        'message', 'admin', '2024-08-27 04:46:38', '', NULL, '通知公告菜单');
INSERT INTO `sys_menu`
VALUES (108, '日志管理', 1, 9, 'log', '', '', 1, 0, 'M', '0', '0', '', 'log', 'admin', '2024-08-27 04:46:38', '', NULL,
        '日志管理菜单');
INSERT INTO `sys_menu`
VALUES (109, '在线用户', 2, 1, 'online', 'monitor/online/index', '', 1, 0, 'C', '0', '0', 'monitor:online:list',
        'online', 'admin', '2024-08-27 04:46:38', '', NULL, '在线用户菜单');
INSERT INTO `sys_menu`
VALUES (110, '定时任务', 2, 2, 'job', 'monitor/job/index', '', 1, 0, 'C', '0', '0', 'monitor:job:list', 'job', 'admin',
        '2024-08-27 04:46:38', '', NULL, '定时任务菜单');
INSERT INTO `sys_menu`
VALUES (111, '数据监控', 2, 3, 'druid', 'monitor/druid/index', '', 1, 0, 'C', '0', '0', 'monitor:druid:list', 'druid',
        'admin', '2024-08-27 04:46:38', '', NULL, '数据监控菜单');
INSERT INTO `sys_menu`
VALUES (112, '服务监控', 2, 4, 'server', 'monitor/server/index', '', 1, 0, 'C', '0', '0', 'monitor:server:list',
        'server', 'admin', '2024-08-27 04:46:38', '', NULL, '服务监控菜单');
INSERT INTO `sys_menu`
VALUES (113, '缓存监控', 2, 5, 'cache', 'monitor/cache/index', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis',
        'admin', '2024-08-27 04:46:38', '', NULL, '缓存监控菜单');
INSERT INTO `sys_menu`
VALUES (114, '缓存列表', 2, 6, 'cacheList', 'monitor/cache/list', '', 1, 0, 'C', '0', '0', 'monitor:cache:list',
        'redis-list', 'admin', '2024-08-27 04:46:38', '', NULL, '缓存列表菜单');
INSERT INTO `sys_menu`
VALUES (115, '表单构建', 3, 1, 'build', 'tool/build/index', '', 1, 0, 'C', '0', '0', 'tool:build:list', 'build',
        'admin', '2024-08-27 04:46:38', '', NULL, '表单构建菜单');
INSERT INTO `sys_menu`
VALUES (116, '代码生成', 3, 2, 'gen', 'tool/gen/index', '', 1, 0, 'C', '0', '0', 'tool:gen:list', 'code', 'admin',
        '2024-08-27 04:46:38', '', NULL, '代码生成菜单');
INSERT INTO `sys_menu`
VALUES (117, '系统接口', 3, 3, 'swagger', 'tool/swagger/index', '', 1, 0, 'C', '0', '0', 'tool:swagger:list', 'swagger',
        'admin', '2024-08-27 04:46:38', '', NULL, '系统接口菜单');
INSERT INTO `sys_menu`
VALUES (500, '操作日志', 108, 1, 'operlog', 'monitor/operlog/index', '', 1, 0, 'C', '0', '0', 'monitor:operlog:list',
        'form', 'admin', '2024-08-27 04:46:38', '', NULL, '操作日志菜单');
INSERT INTO `sys_menu`
VALUES (501, '登录日志', 108, 2, 'logininfor', 'monitor/logininfor/index', '', 1, 0, 'C', '0', '0',
        'monitor:logininfor:list', 'logininfor', 'admin', '2024-08-27 04:46:38', '', NULL, '登录日志菜单');
INSERT INTO `sys_menu`
VALUES (1000, '用户查询', 100, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:user:query', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1001, '用户新增', 100, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:user:add', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1002, '用户修改', 100, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:user:edit', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1003, '用户删除', 100, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:user:remove', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1004, '用户导出', 100, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:user:export', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1005, '用户导入', 100, 6, '', '', '', 1, 0, 'F', '0', '0', 'system:user:import', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1006, '重置密码', 100, 7, '', '', '', 1, 0, 'F', '0', '0', 'system:user:resetPwd', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1007, '角色查询', 101, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:role:query', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1008, '角色新增', 101, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:role:add', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1009, '角色修改', 101, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:role:edit', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1010, '角色删除', 101, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:role:remove', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1011, '角色导出', 101, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:role:export', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1012, '菜单查询', 102, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:query', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1013, '菜单新增', 102, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:add', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1014, '菜单修改', 102, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:edit', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1015, '菜单删除', 102, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:remove', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1016, '部门查询', 103, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:query', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1017, '部门新增', 103, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:add', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1018, '部门修改', 103, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:edit', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1019, '部门删除', 103, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:remove', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1020, '岗位查询', 104, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:post:query', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1021, '岗位新增', 104, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:post:add', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1022, '岗位修改', 104, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:post:edit', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1023, '岗位删除', 104, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:post:remove', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1024, '岗位导出', 104, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:post:export', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1025, '字典查询', 105, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:query', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1026, '字典新增', 105, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:add', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1027, '字典修改', 105, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:edit', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1028, '字典删除', 105, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:remove', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1029, '字典导出', 105, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:export', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1030, '参数查询', 106, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:query', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1031, '参数新增', 106, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:add', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1032, '参数修改', 106, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1033, '参数删除', 106, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:remove', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1034, '参数导出', 106, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:export', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1035, '公告查询', 107, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:query', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1036, '公告新增', 107, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:add', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1037, '公告修改', 107, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:edit', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1038, '公告删除', 107, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:remove', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1039, '操作查询', 500, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:query', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1040, '操作删除', 500, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:remove', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1041, '日志导出', 500, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:export', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1042, '登录查询', 501, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:query', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1043, '登录删除', 501, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:remove', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1044, '日志导出', 501, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:export', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1045, '账户解锁', 501, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:unlock', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1046, '在线查询', 109, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:query', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1047, '批量强退', 109, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:batchLogout', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1048, '单条强退', 109, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:forceLogout', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1049, '任务查询', 110, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:query', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1050, '任务新增', 110, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:add', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1051, '任务修改', 110, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:edit', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1052, '任务删除', 110, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:remove', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1053, '状态修改', 110, 5, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:changeStatus', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1054, '任务导出', 110, 6, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:export', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1055, '生成查询', 116, 1, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:query', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1056, '生成修改', 116, 2, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:edit', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1057, '生成删除', 116, 3, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:remove', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1058, '导入代码', 116, 4, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:import', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1059, '预览代码', 116, 5, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:preview', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1060, '生成代码', 116, 6, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:code', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1061, '错误日志', 108, 3, 'errorlog', 'monitor/errorlog/index', '', 1, 0, 'C', '0', '0',
        'monitor:errorlog:list', 'bug', 'admin', '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2000, '租户管理', 1, 0, 'tenant', 'system/tenant/index', '', 1, 0, 'C', '1', '1', 'system:tenant:list',
        'international', 'admin', '2024-08-27 04:46:38', 'admin', '2024-08-27 04:54:39', '租户管理菜单');
INSERT INTO `sys_menu`
VALUES (2001, '租户管理查询', 2000, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenant:query', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2002, '租户管理新增', 2000, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenant:add', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2003, '租户管理修改', 2000, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenant:edit', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2004, '租户管理删除', 2000, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenant:remove', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2005, '租户管理导出', 2000, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:tenant:export', '#', 'admin',
        '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2006, '档案管理', 0, 0, 'doc', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'documentation', 'admin',
        '2024-08-27 04:55:15', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2007, '进销存管理', 0, 20, 'erp', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'list', 'admin', '2024-08-27 04:56:22',
        '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2008, '订单管理', 0, 10, 'order', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'form', 'admin', '2024-08-27 04:56:48',
        '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2009, '财务管理', 0, 30, 'finance', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'money', 'admin',
        '2024-08-27 04:57:27', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2016, '产品', 2006, 1, 'product', 'doc/product/index', NULL, 1, 0, 'C', '0', '0', 'doc:product:list', '#',
        'admin', '2024-09-06 04:58:02', '', NULL, '产品菜单');
INSERT INTO `sys_menu`
VALUES (2017, '产品查询', 2016, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product:query', '#', 'admin',
        '2024-09-06 04:58:02', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2018, '产品新增', 2016, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product:add', '#', 'admin',
        '2024-09-06 04:58:02', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2019, '产品修改', 2016, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product:edit', '#', 'admin',
        '2024-09-06 04:58:02', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2020, '产品删除', 2016, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product:remove', '#', 'admin',
        '2024-09-06 04:58:02', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2021, '产品导出', 2016, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product:export', '#', 'admin',
        '2024-09-06 04:58:02', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2022, '客户', 2006, 1, 'customer', 'doc/customer/index', NULL, 1, 0, 'C', '0', '0', 'doc:customer:list', '#',
        'admin', '2024-09-08 03:10:28', 'admin', '2024-09-08 21:31:03', '客户菜单');
INSERT INTO `sys_menu`
VALUES (2023, '客户查询', 2022, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:customer:query', '#', 'admin',
        '2024-09-08 03:10:28', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2024, '客户新增', 2022, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:customer:add', '#', 'admin',
        '2024-09-08 03:10:28', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2025, '客户修改', 2022, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:customer:edit', '#', 'admin',
        '2024-09-08 03:10:28', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2026, '客户删除', 2022, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:customer:remove', '#', 'admin',
        '2024-09-08 03:10:28', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2027, '客户导出', 2022, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:customer:export', '#', 'admin',
        '2024-09-08 03:10:28', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2034, '现货订单', 2008, 1, 'spot_order', 'order/order/spot_order', NULL, 1, 0, 'C', '0', '0',
        'order:spot_order:list', '#', 'admin', '2024-09-26 16:44:51', 'admin', '2024-09-26 16:45:33', '');
INSERT INTO `sys_menu`
VALUES (2035, '定制订单', 2008, 1, 'customer_order', 'order/order/customer_order', NULL, 1, 0, 'C', '0', '0',
        'order:customer_order:list', '#', 'admin', '2024-09-26 16:46:12', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2036, '现货订单查询', 2034, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'order:sport_order:query', '#', 'admin',
        '2024-09-26 16:47:20', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2037, '现货订单新增', 2034, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'order:spot_order:add', '#', 'admin',
        '2024-09-26 16:47:43', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2038, '现货订单修改', 2034, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'order:spot_order:edit', '#', 'admin',
        '2024-09-26 16:48:05', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2039, '现货订单删除', 2034, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'order:spot_order:remove', '#', 'admin',
        '2024-09-26 16:48:30', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2040, '现货订单导出', 2034, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'order:spot_order:export', '#', 'admin',
        '2024-09-26 16:48:52', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2041, '定制订单查询', 2035, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'order:customer_order:query', '#', 'admin',
        '2024-09-26 16:49:25', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2042, '定制订单新增', 2035, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'order:customer_order:add', '#', 'admin',
        '2024-09-26 16:49:49', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2043, '定制订单修改', 2035, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'order:customer_order:edit', '#', 'admin',
        '2024-09-26 16:50:25', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2044, '定制订单删除', 2035, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'order:customer_order:remove', '#', 'admin',
        '2024-09-26 16:50:46', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2045, '定制订单导出', 2035, 1, '', NULL, NULL, 1, 0, 'F', '0', '0', 'order:customer_order:export', '#', 'admin',
        '2024-09-26 16:51:07', '', NULL, '');

-- ----------------------------
-- Table structure for sys_notice
-- ----------------------------
DROP TABLE IF EXISTS `sys_notice`;
CREATE TABLE `sys_notice`
(
    `notice_id`      int(4)                                                        NOT NULL AUTO_INCREMENT COMMENT '公告ID',
    `notice_title`   varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '公告标题',
    `notice_type`    char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NOT NULL COMMENT '公告类型（1通知 2公告）',
    `notice_content` longblob                                                      NULL COMMENT '公告内容',
    `status`         char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT '0' COMMENT '公告状态（0正常 1关闭）',
    `create_by`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '创建者',
    `create_time`    datetime                                                      NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '更新者',
    `update_time`    datetime                                                      NULL DEFAULT NULL COMMENT '更新时间',
    `remark`         varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`notice_id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 3
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '通知公告表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_notice
-- ----------------------------
INSERT INTO `sys_notice`
VALUES (1, '温馨提醒：2018-07-01 谷雨新版本发布啦', '2', 0xE696B0E78988E69CACE58685E5AEB9, '0', 'admin',
        '2024-08-27 04:46:39', '', NULL, '管理员');
INSERT INTO `sys_notice`
VALUES (2, '维护通知：2018-07-01 谷雨系统凌晨维护', '1', 0xE7BBB4E68AA4E58685E5AEB9, '0', 'admin', '2024-08-27 04:46:39',
        '', NULL, '管理员');

-- ----------------------------
-- Table structure for sys_oper_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_oper_log`;
CREATE TABLE `sys_oper_log`
(
    `oper_id`        bigint(20)                                                     NOT NULL AUTO_INCREMENT COMMENT '日志主键',
    `title`          varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT '' COMMENT '模块标题',
    `business_type`  int(2)                                                         NULL DEFAULT 0 COMMENT '业务类型（0其它 1新增 2修改 3删除）',
    `method`         varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '方法名称',
    `request_method` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT '' COMMENT '请求方式',
    `operator_type`  int(1)                                                         NULL DEFAULT 0 COMMENT '操作类别（0其它 1后台用户 2手机端用户）',
    `oper_name`      varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT '' COMMENT '操作人员',
    `dept_name`      varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT '' COMMENT '部门名称',
    `oper_url`       varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '请求URL',
    `oper_ip`        varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '主机地址',
    `oper_location`  varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '操作地点',
    `oper_param`     varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '请求参数',
    `json_result`    varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '返回参数',
    `status`         int(1)                                                         NULL DEFAULT 0 COMMENT '操作状态（0正常 1异常）',
    `error_msg`      varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '错误消息',
    `oper_time`      datetime                                                       NULL DEFAULT NULL COMMENT '操作时间',
    `cost_time`      bigint(20)                                                     NULL DEFAULT 0 COMMENT '消耗时间',
    PRIMARY KEY (`oper_id`) USING BTREE,
    INDEX `idx_sys_oper_log_bt` (`business_type`) USING BTREE,
    INDEX `idx_sys_oper_log_s` (`status`) USING BTREE,
    INDEX `idx_sys_oper_log_ot` (`oper_time`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 249
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '操作日志记录'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------
INSERT INTO `sys_oper_log`
VALUES (100, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"system/tenant/index\",\"createTime\":\"2024-08-27 04:46:38\",\"icon\":\"international\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2000,\"menuName\":\"租户管理\",\"menuType\":\"C\",\"orderNum\":0,\"params\":{},\"parentId\":1,\"path\":\"tenant\",\"perms\":\"system:tenant:list\",\"query\":\"\",\"status\":\"1\",\"updateBy\":\"admin\",\"visible\":\"1\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-08-27 04:54:39', 18);
INSERT INTO `sys_oper_log`
VALUES (101, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"documentation\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"档案管理\",\"menuType\":\"M\",\"orderNum\":0,\"params\":{},\"parentId\":0,\"path\":\"doc\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-08-27 04:55:15', 11);
INSERT INTO `sys_oper_log`
VALUES (102, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createTime\":\"2024-08-27 04:46:38\",\"icon\":\"system\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1,\"menuName\":\"系统管理\",\"menuType\":\"M\",\"orderNum\":100,\"params\":{},\"parentId\":0,\"path\":\"system\",\"perms\":\"\",\"query\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-08-27 04:55:21', 6);
INSERT INTO `sys_oper_log`
VALUES (103, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createTime\":\"2024-08-27 04:46:38\",\"icon\":\"tool\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":3,\"menuName\":\"系统工具\",\"menuType\":\"M\",\"orderNum\":300,\"params\":{},\"parentId\":0,\"path\":\"tool\",\"perms\":\"\",\"query\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-08-27 04:55:24', 7);
INSERT INTO `sys_oper_log`
VALUES (104, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createTime\":\"2024-08-27 04:46:38\",\"icon\":\"monitor\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2,\"menuName\":\"系统监控\",\"menuType\":\"M\",\"orderNum\":200,\"params\":{},\"parentId\":0,\"path\":\"monitor\",\"perms\":\"\",\"query\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-08-27 04:55:27', 6);
INSERT INTO `sys_oper_log`
VALUES (105, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"list\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"进销存管理\",\"menuType\":\"M\",\"orderNum\":20,\"params\":{},\"parentId\":0,\"path\":\"erp\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-08-27 04:56:22', 6);
INSERT INTO `sys_oper_log`
VALUES (106, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"form\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"订单管理\",\"menuType\":\"M\",\"orderNum\":10,\"params\":{},\"parentId\":0,\"path\":\"order\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-08-27 04:56:48', 5);
INSERT INTO `sys_oper_log`
VALUES (107, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"money\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"财务管理\",\"menuType\":\"M\",\"orderNum\":30,\"params\":{},\"parentId\":0,\"path\":\"finance\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-08-27 04:57:27', 6);
INSERT INTO `sys_oper_log`
VALUES (108, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin',
        '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"cy_product,cy_product_spec\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-06 04:55:43', 105);
INSERT INTO `sys_oper_log`
VALUES (109, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"product\",\"className\":\"CyProduct\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 04:55:43\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":2,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 04:55:43\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"SpecModal\",\"columnComment\":\"规格模版\",\"columnId\":3,\"columnName\":\"spec_modal\",\"columnType\":\"varchar(512)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 04:55:43\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"textarea\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"specModal\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CreateBy\",\"columnComment\":\"创建者\",\"columnId\":4,\"columnName\":\"create_by\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 04:55:43\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"createBy\",\"javaType\":\"String\",\"list\":false,',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-06 04:56:16', 34);
INSERT INTO `sys_oper_log`
VALUES (110, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"product_spec\",\"className\":\"CyProductSpec\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":9,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 04:55:43\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"产品编号\",\"columnId\":10,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 04:55:43\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductName\",\"columnComment\":\"产品名称\",\"columnId\":11,\"columnName\":\"product_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 04:55:43\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":12,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 04:55:43\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-06 04:56:55', 34);
INSERT INTO `sys_oper_log`
VALUES (111, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"cy_product,cy_product_spec\"}',
        NULL, 0, NULL, '2024-09-06 04:56:58', 187);
INSERT INTO `sys_oper_log`
VALUES (112, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门',
        '/tool/gen/synchDb/cy_product', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-09-06 04:59:40', 63);
INSERT INTO `sys_oper_log`
VALUES (113, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"product\",\"className\":\"CyProduct\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 04:55:43\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2024-09-06 04:59:40\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":2,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 04:55:43\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2024-09-06 04:59:40\",\"usableColumn\":false},{\"capJavaField\":\"SpecModal\",\"columnComment\":\"规格模版\",\"columnId\":3,\"columnName\":\"spec_modal\",\"columnType\":\"varchar(512)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 04:55:43\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"textarea\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"specModal\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2024-09-06 04:59:40\",\"usableColumn\":false},{\"capJavaField\":\"OperationFormula\",\"columnComment\":\"运算公式\",\"columnId\":21,\"columnName\":\"operation_formula\",\"columnType\":\"varchar(1024)\",\"createBy\":\"\",\"createTime\":\"2024-09-06 04:59:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"textarea\",\"increment\":false,\"insert\":',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-06 04:59:49', 31);
INSERT INTO `sys_oper_log`
VALUES (114, '代码生成', 3, 'com.ruoyi.generator.controller.GenController.remove()', 'DELETE', 1, 'admin', '研发部门',
        '/tool/gen/1,2', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-09-06 05:00:00', 9);
INSERT INTO `sys_oper_log`
VALUES (115, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin',
        '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"cy_product_spec,cy_product\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-06 05:00:40', 105);
INSERT INTO `sys_oper_log`
VALUES (116, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"product_spec\",\"className\":\"ProductSpec\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":31,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 05:00:40\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"产品编号\",\"columnId\":32,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 05:00:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductName\",\"columnComment\":\"产品名称\",\"columnId\":33,\"columnName\":\"product_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 05:00:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":34,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 05:00:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\"',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-06 05:01:11', 33);
INSERT INTO `sys_oper_log`
VALUES (117, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"product\",\"className\":\"Product\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":22,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 05:00:40\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":23,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 05:00:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"SpecModal\",\"columnComment\":\"规格模版\",\"columnId\":24,\"columnName\":\"spec_modal\",\"columnType\":\"varchar(512)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 05:00:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"textarea\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"specModal\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"OperationFormula\",\"columnComment\":\"运算公式\",\"columnId\":25,\"columnName\":\"operation_formula\",\"columnType\":\"varchar(1024)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 05:00:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"textarea\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequire',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-06 05:01:31', 21);
INSERT INTO `sys_oper_log`
VALUES (118, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"cy_product,cy_product_spec\"}',
        NULL, 0, NULL, '2024-09-06 05:01:34', 165);
INSERT INTO `sys_oper_log`
VALUES (119, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"product_spec\",\"className\":\"ProductSpec\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":31,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 05:00:40\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2024-09-06 05:01:11\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"产品编号\",\"columnId\":32,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 05:00:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2024-09-06 05:01:11\",\"usableColumn\":false},{\"capJavaField\":\"ProductName\",\"columnComment\":\"产品名称\",\"columnId\":33,\"columnName\":\"product_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 05:00:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2024-09-06 05:01:11\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":34,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 05:00:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-06 05:02:38', 62);
INSERT INTO `sys_oper_log`
VALUES (120, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"product\",\"className\":\"Product\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":22,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 05:00:40\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2024-09-06 05:01:31\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":23,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 05:00:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2024-09-06 05:01:31\",\"usableColumn\":false},{\"capJavaField\":\"SpecModal\",\"columnComment\":\"规格模版\",\"columnId\":24,\"columnName\":\"spec_modal\",\"columnType\":\"varchar(512)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 05:00:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"textarea\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"specModal\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2024-09-06 05:01:31\",\"usableColumn\":false},{\"capJavaField\":\"OperationFormula\",\"columnComment\":\"运算公式\",\"columnId\":25,\"columnName\":\"operation_formula\",\"columnType\":\"varchar(1024)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-06 05:00:40\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"textarea\",\"increment\":false,\"in',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-06 05:02:44', 26);
INSERT INTO `sys_oper_log`
VALUES (121, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"cy_product,cy_product_spec\"}',
        NULL, 0, NULL, '2024-09-06 05:02:48', 171);
INSERT INTO `sys_oper_log`
VALUES (122, '产品', 1, 'com.ruoyi.business.doc.controller.ProductController.add()', 'POST', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:10\",\"id\":1,\"name\":\"测试产品\",\"params\":{},\"productSpecList\":[],\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:11:10\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-07 20:11:10', 20);
INSERT INTO `sys_oper_log`
VALUES (123, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产品\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[],\"specModal\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:12:27\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-07 20:12:27', 6);
INSERT INTO `sys_oper_log`
VALUES (124, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产品\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[],\"specModal\":\"[\\\"长\\\",\\\"宽\\\",\\\"高\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:12:50\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-07 20:12:50', 6);
INSERT INTO `sys_oper_log`
VALUES (125, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产品\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"name\":\"fsad\",\"params\":{},\"price\":12.0,\"productId\":1,\"productName\":\"现货1\",\"remark\":\"\",\"settle\":\"\",\"unitWeight\":25.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:25:59\"}],\"specModal\":\"[\\\"长\\\",\\\"宽\\\",\\\"高\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:25:59\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-07 20:25:59', 20);
INSERT INTO `sys_oper_log`
VALUES (126, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产品\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"fsad\",\"params\":{},\"price\":12.0,\"productId\":1,\"productName\":\"现货1\",\"remark\":\"\",\"settle\":\"\",\"unitWeight\":25.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:39:04\"}],\"specModal\":\"[\\\"长\\\",\\\"宽\\\",\\\"高\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:39:04\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-07 20:39:04', 8);
INSERT INTO `sys_oper_log`
VALUES (127, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产品\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产\",\"params\":{},\"price\":12.0,\"productId\":1,\"productName\":\"现货1\",\"remark\":\"\",\"settle\":\"\",\"unitWeight\":25.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:55:07\"}],\"specModal\":\"[\\\"长\\\",\\\"宽\\\",\\\"高\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:55:07\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-07 20:55:07', 7);
INSERT INTO `sys_oper_log`
VALUES (128, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产品\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产\",\"params\":{},\"price\":12.0,\"productId\":1,\"productName\":\"现货1\",\"remark\":\"\",\"settle\":\"\",\"unitWeight\":25.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:56:23\"}],\"specModal\":\"[\\\"长\\\",\\\"宽\\\",\\\"高\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:56:23\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-07 20:56:23', 8);
INSERT INTO `sys_oper_log`
VALUES (129, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产品\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产\",\"params\":{},\"price\":12.0,\"productId\":1,\"productName\":\"现货1\",\"remark\":\"\",\"settle\":\"\",\"unitWeight\":25.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:56:48\"}],\"specModal\":\"[\\\"长\\\",\\\"宽\\\",\\\"高\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:56:48\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-07 20:56:48', 6);
INSERT INTO `sys_oper_log`
VALUES (130, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产品\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产\",\"params\":{},\"price\":12.0,\"productId\":1,\"productName\":\"现货1\",\"remark\":\"\",\"settle\":\"\",\"unitWeight\":25.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:57:25\"}],\"specModal\":\"[\\\"长\\\",\\\"宽\\\",\\\"高\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:57:25\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-07 20:57:25', 6);
INSERT INTO `sys_oper_log`
VALUES (131, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产品\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产\",\"params\":{},\"price\":12.0,\"productId\":1,\"productName\":\"测试产品\",\"remark\":\"\",\"settle\":\"[{\\\"长\\\":\\\"\\\"},{\\\"宽\\\":\\\"\\\"},{\\\"高\\\":\\\"\\\"}]\",\"unitWeight\":25.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:57:46\"}],\"specModal\":\"[\\\"长\\\",\\\"宽\\\",\\\"高\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:57:46\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-07 20:57:46', 10);
INSERT INTO `sys_oper_log`
VALUES (132, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产品\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产\",\"params\":{},\"price\":13.0,\"productId\":1,\"productName\":\"测试产品\",\"remark\":\"\",\"settle\":\"[{\\\"长\\\":\\\"\\\"},{\\\"宽\\\":\\\"\\\"},{\\\"高\\\":\\\"\\\"}]\",\"unitWeight\":25.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:58:10\"}],\"specModal\":\"[\\\"长\\\",\\\"宽\\\",\\\"高\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:58:10\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-07 20:58:10', 7);
INSERT INTO `sys_oper_log`
VALUES (133, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产品\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产\",\"params\":{},\"price\":13.0,\"productId\":1,\"productName\":\"测试产品\",\"remark\":\"\",\"settle\":\"[{\\\"长\\\":\\\"\\\"},{\\\"宽\\\":\\\"\\\"},{\\\"高\\\":\\\"\\\"}]\",\"unitWeight\":25.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:59:13\"}],\"specModal\":\"[\\\"长\\\",\\\"宽\\\",\\\"高\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:59:13\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-07 20:59:13', 9);
INSERT INTO `sys_oper_log`
VALUES (134, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产品\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产发\",\"params\":{},\"price\":13.0,\"productId\":1,\"productName\":\"测试产品\",\"remark\":\"\",\"settle\":\"[]\",\"unitWeight\":25.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:59:52\"}],\"specModal\":\"[\\\"长\\\",\\\"宽\\\",\\\"高\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 20:59:52\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-07 20:59:52', 14);
INSERT INTO `sys_oper_log`
VALUES (135, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产品\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产发\",\"params\":{},\"price\":13.0,\"productId\":1,\"productName\":\"测试产品\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"1\\\",\\\"宽\\\":\\\"2\\\",\\\"高\\\":\\\"3\\\"}\",\"unitWeight\":251.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 21:00:57\"}],\"specModal\":\"[\\\"长\\\",\\\"宽\\\",\\\"高\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 21:00:57\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-07 21:00:57', 10);
INSERT INTO `sys_oper_log`
VALUES (136, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产品\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"现货1\",\"params\":{},\"price\":13.0,\"productId\":1,\"productName\":\"测试产品\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"1\\\",\\\"宽\\\":\\\"2\\\",\\\"高\\\":\\\"3\\\"}\",\"unitWeight\":251.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 21:16:08\"},{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"name\":\"31231\",\"params\":{},\"price\":123123.0,\"productId\":1,\"productName\":\"测试产品\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"13231\\\",\\\"宽\\\":\\\"12312\\\",\\\"高\\\":\\\"123123\\\"}\",\"unitWeight\":123123.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 21:16:08\"}],\"specModal\":\"[\\\"长\\\",\\\"宽\\\",\\\"高\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-07 21:16:08\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-07 21:16:08', 7);
INSERT INTO `sys_oper_log`
VALUES (137, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产品\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"现货1123\",\"params\":{},\"price\":13.0,\"productId\":1,\"productName\":\"测试产品\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"1123123\\\",\\\"宽\\\":\\\"21231\\\",\\\"高\\\":\\\"33321\\\"}\",\"unitWeight\":251.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-08 00:30:24\"},{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":2,\"name\":\"31231\",\"params\":{},\"price\":123123.0,\"productId\":1,\"productName\":\"测试产品\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"132311312\\\",\\\"宽\\\":\\\"123121312\\\",\\\"高\\\":\\\"12312312312\\\"}\",\"unitWeight\":123123.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-08 00:30:24\"}],\"specModal\":\"[\\\"长\\\",\\\"宽\\\",\\\"高\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-08 00:30:24\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-08 00:30:24', 40);
INSERT INTO `sys_oper_log`
VALUES (138, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2015', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-09-08 00:37:31', 9);
INSERT INTO `sys_oper_log`
VALUES (139, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2014', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-09-08 00:37:34', 6);
INSERT INTO `sys_oper_log`
VALUES (140, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2013', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-09-08 00:37:37', 7);
INSERT INTO `sys_oper_log`
VALUES (141, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2012', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-09-08 00:37:41', 6);
INSERT INTO `sys_oper_log`
VALUES (142, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2011', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-09-08 00:37:44', 6);
INSERT INTO `sys_oper_log`
VALUES (143, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2010', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-09-08 00:37:47', 6);
INSERT INTO `sys_oper_log`
VALUES (144, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin',
        '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP',
        '{\"tables\":\"cy_customer_refund,cy_customer_follow,cy_customer_after,cy_customer\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-08 03:07:23', 142);
INSERT INTO `sys_oper_log`
VALUES (145, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"customer_refund\",\"className\":\"CustomerRefund\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":87,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":88,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"customerId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerName\",\"columnComment\":\"客户名称\",\"columnId\":89,\"columnName\":\"customer_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"customerName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"RefundDate\",\"columnComment\":\"售后时间\",\"columnId\":90,\"columnName\":\"refund_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-08 03:08:12', 36);
INSERT INTO `sys_oper_log`
VALUES (146, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"customer_follow\",\"className\":\"CustomerFollow\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":73,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":74,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"customerId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerName\",\"columnComment\":\"客户名称\",\"columnId\":75,\"columnName\":\"customer_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"customerName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"FollowDate\",\"columnComment\":\"跟进时间\",\"columnId\":76,\"columnName\":\"follow_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-08 03:08:38', 25);
INSERT INTO `sys_oper_log`
VALUES (147, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"customer_after\",\"className\":\"CustomerAfter\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":59,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":60,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"customerId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerName\",\"columnComment\":\"客户名称\",\"columnId\":61,\"columnName\":\"customer_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"customerName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"AfterDate\",\"columnComment\":\"售后时间\",\"columnId\":62,\"columnName\":\"after_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQu',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-08 03:09:00', 27);
INSERT INTO `sys_oper_log`
VALUES (148, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"customer\",\"className\":\"Customer\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":43,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":44,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Phone\",\"columnComment\":\"电话\",\"columnId\":45,\"columnName\":\"phone\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"phone\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"地址\",\"columnId\":46,\"columnName\":\"address\",\"columnType\":\"varchar(512)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"textarea\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"address\",\"javaT',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-08 03:09:43', 33);
INSERT INTO `sys_oper_log`
VALUES (149, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP',
        '{\"tables\":\"cy_customer,cy_customer_after,cy_customer_follow,cy_customer_refund\"}', NULL, 0, NULL,
        '2024-09-08 03:09:50', 248);
INSERT INTO `sys_oper_log`
VALUES (150, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"business/customer/index\",\"createTime\":\"2024-09-08 03:10:28\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2022,\"menuName\":\"客户\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2006,\"path\":\"customer\",\"perms\":\"business:customer:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-08 03:11:18', 19);
INSERT INTO `sys_oper_log`
VALUES (151, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"doc/customer/index\",\"createTime\":\"2024-09-08 03:10:28\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2022,\"menuName\":\"客户\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2006,\"path\":\"customer\",\"perms\":\"doc:customer:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-08 21:31:03', 23);
INSERT INTO `sys_oper_log`
VALUES (152, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"customer\",\"className\":\"Customer\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":43,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2024-09-08 03:09:43\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":44,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2024-09-08 03:09:43\",\"usableColumn\":false},{\"capJavaField\":\"Phone\",\"columnComment\":\"电话\",\"columnId\":45,\"columnName\":\"phone\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"phone\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2024-09-08 03:09:43\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"地址\",\"columnId\":46,\"columnName\":\"address\",\"columnType\":\"varchar(512)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"textarea\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncremen',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-08 21:33:04', 63);
INSERT INTO `sys_oper_log`
VALUES (153, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"cy_customer\"}', NULL, 0, NULL,
        '2024-09-08 21:33:07', 145);
INSERT INTO `sys_oper_log`
VALUES (154, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/type', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"dictName\":\"客户交易状态\",\"dictType\":\"cw_customer_deal_status\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 01:54:15', 12);
INSERT INTO `sys_oper_log`
VALUES (155, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"未成交\",\"dictSort\":0,\"dictType\":\"cw_customer_deal_status\",\"dictValue\":\"未成交\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 01:54:34', 6);
INSERT INTO `sys_oper_log`
VALUES (156, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"已成交\",\"dictSort\":1,\"dictType\":\"cw_customer_deal_status\",\"dictValue\":\"已成交\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 01:54:43', 5);
INSERT INTO `sys_oper_log`
VALUES (157, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"customer\",\"className\":\"Customer\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":43,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2024-09-08 21:33:04\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":44,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2024-09-08 21:33:04\",\"usableColumn\":false},{\"capJavaField\":\"Phone\",\"columnComment\":\"电话\",\"columnId\":45,\"columnName\":\"phone\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"phone\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2024-09-08 21:33:04\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"地址\",\"columnId\":46,\"columnName\":\"address\",\"columnType\":\"varchar(512)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"textarea\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncremen',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 01:55:50', 55);
INSERT INTO `sys_oper_log`
VALUES (158, '客户', 1, 'com.ruoyi.business.doc.controller.CustomerController.add()', 'POST', 1, 'admin', '研发部门',
        '/business/customer', '127.0.0.1', '内网IP',
        '{\"address\":\"东莞市松山湖\",\"createBy\":\"admin\",\"createTime\":\"2024-09-09 02:07:26\",\"dealStatus\":\"未成交\",\"id\":1,\"name\":\"测试用户\",\"orderNo\":\"4124128971412\",\"params\":{},\"phone\":\"18888888888\",\"productId\":1,\"productName\":\"测试产品\",\"storeName\":\"测试店铺\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 02:07:26\",\"wangName\":\"测试旺旺\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:07:26', 11);
INSERT INTO `sys_oper_log`
VALUES (159, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/type', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"dictName\":\"可出售后记录状态\",\"dictType\":\"cw_customer_after_status\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:25:12', 5);
INSERT INTO `sys_oper_log`
VALUES (160, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"待回复\",\"dictSort\":0,\"dictType\":\"cw_customer_after_status\",\"dictValue\":\"待回复\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:25:26', 4);
INSERT INTO `sys_oper_log`
VALUES (161, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"已回复\",\"dictSort\":1,\"dictType\":\"cw_customer_after_status\",\"dictValue\":\"已回复\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:25:35', 6);
INSERT INTO `sys_oper_log`
VALUES (162, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"customer_after\",\"className\":\"CustomerAfter\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":59,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2024-09-08 03:09:00\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":60,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"customerId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2024-09-08 03:09:00\",\"usableColumn\":false},{\"capJavaField\":\"CustomerName\",\"columnComment\":\"客户名称\",\"columnId\":61,\"columnName\":\"customer_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"customerName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2024-09-08 03:09:00\",\"usableColumn\":false},{\"capJavaField\":\"AfterDate\",\"columnComment\":\"售后时间\",\"columnId\":62,\"columnName\":\"after_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"i',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:27:34', 25);
INSERT INTO `sys_oper_log`
VALUES (163, '客户售后', 1, 'com.ruoyi.business.doc.controller.CustomerAfterController.add()', 'POST', 1, 'admin',
        '研发部门', '/doc/customer_after', '127.0.0.1', '内网IP',
        '{\"afterDate\":\"2024-09-11\",\"chargeId\":2,\"chargeName\":\"测试员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-09 02:28:51\",\"customerId\":1,\"id\":1,\"params\":{},\"status\":\"待回复\",\"title\":\"测试售后\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 02:28:51\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:28:52', 9);
INSERT INTO `sys_oper_log`
VALUES (164, '字典类型', 2, 'com.ruoyi.web.controller.system.SysDictTypeController.edit()', 'PUT', 1, 'admin',
        '研发部门', '/system/dict/type', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-09 02:25:12\",\"dictId\":12,\"dictName\":\"客户售后记录状态\",\"dictType\":\"cw_customer_after_status\",\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:33:20', 9);
INSERT INTO `sys_oper_log`
VALUES (165, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/type', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"dictName\":\"客户跟进记录状态\",\"dictType\":\"cw_customer_follow_status\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:33:35', 4);
INSERT INTO `sys_oper_log`
VALUES (166, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"待跟进\",\"dictSort\":0,\"dictType\":\"cw_customer_follow_status\",\"dictValue\":\"待跟进\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:33:47', 4);
INSERT INTO `sys_oper_log`
VALUES (167, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"跟进中\",\"dictSort\":0,\"dictType\":\"cw_customer_follow_status\",\"dictValue\":\"跟进中\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:33:54', 4);
INSERT INTO `sys_oper_log`
VALUES (168, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"跟进完\",\"dictSort\":0,\"dictType\":\"cw_customer_follow_status\",\"dictValue\":\"跟进完\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:34:02', 4);
INSERT INTO `sys_oper_log`
VALUES (169, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"customer_follow\",\"className\":\"CustomerFollow\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":73,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"updateTime\":\"2024-09-08 03:08:38\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":74,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"customerId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"updateTime\":\"2024-09-08 03:08:38\",\"usableColumn\":false},{\"capJavaField\":\"CustomerName\",\"columnComment\":\"客户名称\",\"columnId\":75,\"columnName\":\"customer_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"customerName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"updateTime\":\"2024-09-08 03:08:38\",\"usableColumn\":false},{\"capJavaField\":\"FollowDate\",\"columnComment\":\"跟进时间\",\"columnId\":76,\"columnName\":\"follow_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-09-08 03:07:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:34:24', 22);
INSERT INTO `sys_oper_log`
VALUES (170, '客户跟进', 1, 'com.ruoyi.business.doc.controller.CustomerFollowController.add()', 'POST', 1, 'admin',
        '研发部门', '/doc/customer_follow', '127.0.0.1', '内网IP',
        '{\"chargeId\":2,\"chargeName\":\"测试员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-09 02:40:57\",\"customerId\":1,\"followDate\":\"2024-09-11\",\"id\":1,\"params\":{},\"status\":\"待跟进\",\"title\":\"测试跟进\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 02:40:57\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:40:57', 6);
INSERT INTO `sys_oper_log`
VALUES (171, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/type', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"dictName\":\"客户回访记录状态\",\"dictType\":\"cw_customer_refund_status\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:47:19', 4);
INSERT INTO `sys_oper_log`
VALUES (172, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"待预约\",\"dictSort\":0,\"dictType\":\"cw_customer_refund_status\",\"dictValue\":\"待预约\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:47:30', 7);
INSERT INTO `sys_oper_log`
VALUES (173, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"已预约\",\"dictSort\":0,\"dictType\":\"cw_customer_refund_status\",\"dictValue\":\"已预约\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:47:37', 6);
INSERT INTO `sys_oper_log`
VALUES (174, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"回访中\",\"dictSort\":0,\"dictType\":\"cw_customer_refund_status\",\"dictValue\":\"回访中\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:47:47', 3);
INSERT INTO `sys_oper_log`
VALUES (175, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"已回访\",\"dictSort\":0,\"dictType\":\"cw_customer_refund_status\",\"dictValue\":\"已回访\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:47:55', 5);
INSERT INTO `sys_oper_log`
VALUES (176, '客户回访', 1, 'com.ruoyi.business.doc.controller.CustomerRefundController.add()', 'POST', 1, 'admin',
        '研发部门', '/doc/customer_refund', '127.0.0.1', '内网IP',
        '{\"chargeId\":1,\"chargeName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-09 02:51:28\",\"customerId\":1,\"id\":1,\"params\":{},\"refundDate\":\"2024-09-11\",\"status\":\"待预约\",\"title\":\"测试回访\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 02:51:28\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:51:28', 6);
INSERT INTO `sys_oper_log`
VALUES (177, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产品\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"现货1123\",\"params\":{},\"price\":13.0,\"productId\":1,\"productName\":\"测试产品\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"1123123\\\",\\\"宽\\\":\\\"21231\\\",\\\"高\\\":\\\"33321\\\"}\",\"unitWeight\":251.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 02:56:13\"},{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":2,\"name\":\"31231\",\"params\":{},\"price\":123123.0,\"productId\":1,\"productName\":\"测试产品\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"132311312\\\",\\\"宽\\\":\\\"123121312\\\",\\\"高\\\":\\\"12312312312\\\"}\",\"unitWeight\":123123.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 02:56:13\"}],\"specModal\":\"[\\\"长\\\",\\\"宽\\\",\\\"高\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 02:56:13\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:56:13', 14);
INSERT INTO `sys_oper_log`
VALUES (178, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"测试产品\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"现货1123\",\"params\":{},\"price\":13.0,\"productId\":1,\"productName\":\"测试产品\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"1123123\\\",\\\"宽\\\":\\\"21231\\\",\\\"高\\\":\\\"33321\\\"}\",\"unitWeight\":2.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 02:57:47\"},{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":2,\"name\":\"31231\",\"params\":{},\"price\":123123.0,\"productId\":1,\"productName\":\"测试产品\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"132311312\\\",\\\"宽\\\":\\\"123121312\\\",\\\"高\\\":\\\"12312312312\\\"}\",\"unitWeight\":12.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 02:57:47\"}],\"specModal\":\"[\\\"长\\\",\\\"宽\\\",\\\"高\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 02:57:47\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:57:47', 6);
INSERT INTO `sys_oper_log`
VALUES (179, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"立柱片\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"现货1\",\"params\":{},\"price\":13.0,\"productId\":1,\"productName\":\"立柱片\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"1123123\\\",\\\"宽\\\":\\\"21231\\\",\\\"高\\\":\\\"33321\\\"}\",\"unitWeight\":2.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 02:58:33\"},{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":2,\"name\":\"现货2\",\"params\":{},\"price\":123123.0,\"productId\":1,\"productName\":\"立柱片\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"132311312\\\",\\\"宽\\\":\\\"123121312\\\",\\\"高\\\":\\\"12312312312\\\"}\",\"unitWeight\":12.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 02:58:33\"}],\"specModal\":\"[\\\"长\\\",\\\"宽\\\",\\\"高\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 02:58:33\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 02:58:33', 9);
INSERT INTO `sys_oper_log`
VALUES (180, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"立柱片\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"90*70\",\"params\":{},\"price\":51.32,\"productId\":1,\"productName\":\"立柱片\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"1123123\\\",\\\"宽\\\":\\\"21231\\\",\\\"高\\\":\\\"33321\\\",\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"3\\\",\\\"材料厚度 (mm)\\\":\\\"1.5\\\",\\\"立柱高度 (mm)\\\":\\\"3225\\\",\\\"价位（元）\\\":\\\"5200\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 03:00:45\"},{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":2,\"name\":\"90*140\",\"params\":{},\"price\":123123.0,\"productId\":1,\"productName\":\"立柱片\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"132311312\\\",\\\"宽\\\":\\\"123121312\\\",\\\"高\\\":\\\"12312312312\\\",\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"7.5\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"3500\\\",\\\"价位（元）\\\":\\\"5200\\\"}\",\"unitWeight\":12.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 03:00:45\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位（元）\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 03:00:45\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 03:00:45', 12);
INSERT INTO `sys_oper_log`
VALUES (181, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"立柱片\",\"operationFormula\":\"(钢材比重*开料尺寸*材料厚度(mm)*立柱高度(mm))/1000000000*价位（元）+底脚价格(元)\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"90*70\",\"params\":{},\"price\":51.32,\"productId\":1,\"productName\":\"立柱片\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"1123123\\\",\\\"宽\\\":\\\"21231\\\",\\\"高\\\":\\\"33321\\\",\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"3\\\",\\\"材料厚度 (mm)\\\":\\\"1.5\\\",\\\"立柱高度 (mm)\\\":\\\"3225\\\",\\\"价位（元）\\\":\\\"5200\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 03:04:45\"},{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":2,\"name\":\"90*140\",\"params\":{},\"price\":123123.0,\"productId\":1,\"productName\":\"立柱片\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"132311312\\\",\\\"宽\\\":\\\"123121312\\\",\\\"高\\\":\\\"12312312312\\\",\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"7.5\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"3500\\\",\\\"价位（元）\\\":\\\"5200\\\"}\",\"unitWeight\":12.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 03:04:45\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位（元）\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 03:04:45\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 03:04:45', 9);
INSERT INTO `sys_oper_log`
VALUES (182, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"立柱片\",\"operationFormula\":\"(钢材比重*开料尺寸*材料厚度(mm)*立柱高度(mm))/1000000000*价位(元) + 底脚价格(元)\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"90*70\",\"params\":{},\"price\":51.32,\"productId\":1,\"productName\":\"立柱片\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"1123123\\\",\\\"宽\\\":\\\"21231\\\",\\\"高\\\":\\\"33321\\\",\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"3\\\",\\\"材料厚度 (mm)\\\":\\\"1.5\\\",\\\"立柱高度 (mm)\\\":\\\"3225\\\",\\\"价位（元）\\\":\\\"5200\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 03:14:04\"},{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":2,\"name\":\"90*140\",\"params\":{},\"price\":123123.0,\"productId\":1,\"productName\":\"立柱片\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"132311312\\\",\\\"宽\\\":\\\"123121312\\\",\\\"高\\\":\\\"12312312312\\\",\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"7.5\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"3500\\\",\\\"价位（元）\\\":\\\"5200\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"unitWeight\":12.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 03:14:04\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 03:14:04\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 03:14:04', 6);
INSERT INTO `sys_oper_log`
VALUES (183, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"operationFormula\":\"(钢材比重*开料尺寸*材料厚度(mm)*立柱高度(mm))/1000000000*价位(元) + 底脚价格(元)\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"90*70\",\"params\":{},\"price\":51.32,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"1123123\\\",\\\"宽\\\":\\\"21231\\\",\\\"高\\\":\\\"33321\\\",\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"3\\\",\\\"材料厚度 (mm)\\\":\\\"1.5\\\",\\\"立柱高度 (mm)\\\":\\\"3225\\\",\\\"价位（元）\\\":\\\"5200\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 03:15:01\"},{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":2,\"name\":\"90*140\",\"params\":{},\"price\":123123.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"长\\\":\\\"132311312\\\",\\\"宽\\\":\\\"123121312\\\",\\\"高\\\":\\\"12312312312\\\",\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"7.5\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"3500\\\",\\\"价位（元）\\\":\\\"5200\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"unitWeight\":12.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 03:15:01\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-09 03:15:01\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-09 03:15:01', 6);
INSERT INTO `sys_oper_log`
VALUES (184, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"operationFormula\":\"(钢材比重*开料尺寸*材料厚度(mm)*立柱高度(mm))/1000000000*价位(元) + 底脚价格(元)\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"name\":\"90*70\",\"params\":{},\"price\":51.38,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"3\\\",\\\"材料厚度 (mm)\\\":\\\"1.5\\\",\\\"立柱高度 (mm)\\\":\\\"3225\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-10 22:58:23\"},{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"name\":\"90*140\",\"params\":{},\"price\":147.51,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"7.5\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"3500\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"unitWeight\":27.78,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-10 22:58:23\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-10 22:58:23\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-10 22:58:23', 27);
INSERT INTO `sys_oper_log`
VALUES (185, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin',
        '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"cy_order_product,cy_order\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-10 22:58:36', 121);
INSERT INTO `sys_oper_log`
VALUES (186, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"order_product\",\"className\":\"OrderProduct\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":131,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"OrderId\",\"columnComment\":\"订单编号\",\"columnId\":132,\"columnName\":\"order_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"orderId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductName\",\"columnComment\":\"产品名称\",\"columnId\":133,\"columnName\":\"product_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":134,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-10 22:59:50', 39);
INSERT INTO `sys_oper_log`
VALUES (187, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"order\",\"className\":\"Order\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":101,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Type\",\"columnComment\":\"订单类型\",\"columnId\":102,\"columnName\":\"type\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"type\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"SerialNumber\",\"columnComment\":\"单号\",\"columnId\":103,\"columnName\":\"serial_number\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"serialNumber\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":104,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaF',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-10 23:01:17', 45);
INSERT INTO `sys_oper_log`
VALUES (188, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"cy_order\"}', NULL, 0, NULL,
        '2024-09-10 23:01:20', 40);
INSERT INTO `sys_oper_log`
VALUES (189, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门',
        '/tool/gen/synchDb/cy_order', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-09-10 23:05:08', 95);
INSERT INTO `sys_oper_log`
VALUES (190, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"order\",\"className\":\"Order\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":101,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2024-09-10 23:05:08\",\"usableColumn\":false},{\"capJavaField\":\"Type\",\"columnComment\":\"订单类型\",\"columnId\":102,\"columnName\":\"type\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"type\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2024-09-10 23:05:08\",\"usableColumn\":false},{\"capJavaField\":\"SerialNumber\",\"columnComment\":\"单号\",\"columnId\":103,\"columnName\":\"serial_number\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"serialNumber\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2024-09-10 23:05:08\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":104,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"i',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-10 23:05:21', 67);
INSERT INTO `sys_oper_log`
VALUES (191, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"cy_order\"}', NULL, 0, NULL,
        '2024-09-10 23:05:25', 124);
INSERT INTO `sys_oper_log`
VALUES (192, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"order\",\"className\":\"Order\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":101,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2024-09-10 23:05:21\",\"usableColumn\":false},{\"capJavaField\":\"Type\",\"columnComment\":\"订单类型\",\"columnId\":102,\"columnName\":\"type\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"type\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2024-09-10 23:05:21\",\"usableColumn\":false},{\"capJavaField\":\"SerialNumber\",\"columnComment\":\"单号\",\"columnId\":103,\"columnName\":\"serial_number\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"serialNumber\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2024-09-10 23:05:21\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":104,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"i',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-10 23:09:00', 76);
INSERT INTO `sys_oper_log`
VALUES (193, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"cy_order\"}', NULL, 0, NULL,
        '2024-09-10 23:09:04', 135);
INSERT INTO `sys_oper_log`
VALUES (194, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门',
        '/tool/gen/synchDb/cy_order_product', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0,
        NULL, '2024-09-10 23:10:39', 76);
INSERT INTO `sys_oper_log`
VALUES (195, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"cy_order\"}', NULL, 0, NULL,
        '2024-09-10 23:10:47', 137);
INSERT INTO `sys_oper_log`
VALUES (196, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/type', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"dictName\":\"订单出货方式\",\"dictType\":\"cw_order_delivery_method\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-11 01:22:50', 12);
INSERT INTO `sys_oper_log`
VALUES (197, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"装柜\",\"dictSort\":0,\"dictType\":\"cw_order_delivery_method\",\"dictValue\":\"装柜\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-11 01:23:33', 7);
INSERT INTO `sys_oper_log`
VALUES (198, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"自提\",\"dictSort\":0,\"dictType\":\"cw_order_delivery_method\",\"dictValue\":\"自提\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-11 01:23:40', 6);
INSERT INTO `sys_oper_log`
VALUES (199, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"待定\",\"dictSort\":0,\"dictType\":\"cw_order_delivery_method\",\"dictValue\":\"待定\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-11 01:23:47', 6);
INSERT INTO `sys_oper_log`
VALUES (200, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"order\",\"className\":\"Order\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":101,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2024-09-10 23:09:00\",\"usableColumn\":false},{\"capJavaField\":\"Type\",\"columnComment\":\"订单类型\",\"columnId\":102,\"columnName\":\"type\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"type\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2024-09-10 23:09:00\",\"usableColumn\":false},{\"capJavaField\":\"SerialNumber\",\"columnComment\":\"单号\",\"columnId\":103,\"columnName\":\"serial_number\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"serialNumber\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2024-09-10 23:09:00\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":104,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-09-10 22:58:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"i',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-11 01:24:12', 74);
INSERT INTO `sys_oper_log`
VALUES (201, '订单', 1, 'com.ruoyi.business.order.controller.OrderController.add()', 'POST', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"fasdfa\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:19:22\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryDate\":\"2024-09-10\",\"deliveryMethod\":\"装柜\",\"extraFee\":1111.0,\"id\":1,\"installDate\":\"2024-09-11\",\"installFee\":1111.0,\"orderDate\":\"2024-09-03\",\"orderPeople\":\"fasdaf\",\"orderProductList\":[{\"count\":5.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:19:22\",\"name\":\"fasdaf\",\"orderId\":1,\"params\":{},\"price\":5.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"\",\"totalAmount\":654.0,\"unitWeight\":5.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:19:22\",\"volume\":5.0,\"weight\":5.0}],\"params\":{},\"phone\":\"sdfa\",\"profit\":null,\"refund\":\"fasdfa\",\"tax\":1111.0,\"totalAmount\":1.23123123E8,\"transFee\":111.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:19:22\",\"volume\":null,\"weight\":null}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 02:19:22', 45);
INSERT INTO `sys_oper_log`
VALUES (202, '订单', 1, 'com.ruoyi.business.order.controller.OrderController.add()', 'POST', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"fasdfasdfasd\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:29:24\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryDate\":\"2024-09-10\",\"deliveryMethod\":\"装柜\",\"extraFee\":1111.0,\"id\":2,\"installDate\":\"2024-09-12\",\"installFee\":1111.0,\"orderDate\":\"2024-09-11\",\"orderPeople\":\"fasdfasd\",\"orderProductList\":[{\"count\":2.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:29:24\",\"name\":\"fasdf\",\"orderId\":2,\"params\":{},\"price\":2.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"\",\"totalAmount\":2.0,\"unitWeight\":2.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:29:24\",\"volume\":2.0,\"weight\":2.0}],\"params\":{},\"phone\":\"fasdfasdf\",\"profit\":null,\"refund\":\"fasdfasd\",\"tax\":1111.0,\"totalAmount\":1.231231231E9,\"transFee\":111.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:29:24\",\"volume\":null,\"weight\":null}',
        NULL, 1,
        '\r\n### Error updating database.  Cause: java.sql.SQLException: Field \'spec_modal\' doesn\'t have a default value\r\n### The error may exist in file [E:\\WorkSpace\\caiyun-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\order\\OrderMapper.xml]\r\n### The error may involve defaultParameterMap\r\n### The error occurred while setting parameters\r\n### SQL: insert into cy_order_product( id, order_id, product_id, product_name, name, settle, price, unit_weight, count, weight, volume, total_amount, create_by, create_time, update_by, update_time, remark) values                        ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,             ?)\r\n### Cause: java.sql.SQLException: Field \'spec_modal\' doesn\'t have a default value\n; Field \'spec_modal\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'spec_modal\' doesn\'t have a default value',
        '2024-09-13 02:29:24', 49);
INSERT INTO `sys_oper_log`
VALUES (203, '订单', 1, 'com.ruoyi.business.order.controller.OrderController.add()', 'POST', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"fasdfasdfasd\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:29:29\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryDate\":\"2024-09-10\",\"deliveryMethod\":\"装柜\",\"extraFee\":1111.0,\"id\":3,\"installDate\":\"2024-09-12\",\"installFee\":1111.0,\"orderDate\":\"2024-09-11\",\"orderPeople\":\"fasdfasd\",\"orderProductList\":[{\"count\":2.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:29:29\",\"name\":\"fasdf\",\"orderId\":3,\"params\":{},\"price\":2.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"\",\"totalAmount\":2.0,\"unitWeight\":2.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:29:29\",\"volume\":2.0,\"weight\":2.0}],\"params\":{},\"phone\":\"fasdfasdf\",\"profit\":null,\"refund\":\"fasdfasd\",\"tax\":1111.0,\"totalAmount\":1.231231231E9,\"transFee\":111.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:29:29\",\"volume\":null,\"weight\":null}',
        NULL, 1,
        '\r\n### Error updating database.  Cause: java.sql.SQLException: Field \'spec_modal\' doesn\'t have a default value\r\n### The error may exist in file [E:\\WorkSpace\\caiyun-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\order\\OrderMapper.xml]\r\n### The error may involve defaultParameterMap\r\n### The error occurred while setting parameters\r\n### SQL: insert into cy_order_product( id, order_id, product_id, product_name, name, settle, price, unit_weight, count, weight, volume, total_amount, create_by, create_time, update_by, update_time, remark) values                        ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,             ?)\r\n### Cause: java.sql.SQLException: Field \'spec_modal\' doesn\'t have a default value\n; Field \'spec_modal\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'spec_modal\' doesn\'t have a default value',
        '2024-09-13 02:29:29', 11);
INSERT INTO `sys_oper_log`
VALUES (204, '订单', 1, 'com.ruoyi.business.order.controller.OrderController.add()', 'POST', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"asdfasdf\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:31:08\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryDate\":\"2024-09-23\",\"deliveryMethod\":\"装柜\",\"extraFee\":111.0,\"id\":4,\"installDate\":\"2024-09-11\",\"installFee\":111.0,\"orderDate\":\"2024-09-11\",\"orderPeople\":\"asdfasdf\",\"orderProductList\":[{\"count\":1.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:31:08\",\"name\":\"1111\",\"orderId\":4,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"\",\"totalAmount\":1.0,\"unitWeight\":1.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:31:08\",\"volume\":1.0,\"weight\":1.0}],\"params\":{},\"phone\":\"sdfasdf\",\"profit\":null,\"refund\":\"fasdfasd\",\"tax\":111.0,\"totalAmount\":1.11111111E8,\"transFee\":111.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:31:08\",\"volume\":null,\"weight\":null}',
        NULL, 1,
        '\r\n### Error updating database.  Cause: java.sql.SQLException: Field \'spec_modal\' doesn\'t have a default value\r\n### The error may exist in file [E:\\WorkSpace\\caiyun-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\order\\OrderMapper.xml]\r\n### The error may involve defaultParameterMap\r\n### The error occurred while setting parameters\r\n### SQL: insert into cy_order_product( id, order_id, product_id, product_name, name, settle, price, unit_weight, count, weight, volume, total_amount, create_by, create_time, update_by, update_time, remark) values                        ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,             ?)\r\n### Cause: java.sql.SQLException: Field \'spec_modal\' doesn\'t have a default value\n; Field \'spec_modal\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'spec_modal\' doesn\'t have a default value',
        '2024-09-13 02:31:08', 8);
INSERT INTO `sys_oper_log`
VALUES (205, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门',
        '/tool/gen/synchDb/cy_order_product', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0,
        NULL, '2024-09-13 02:31:30', 61);
INSERT INTO `sys_oper_log`
VALUES (206, '订单', 1, 'com.ruoyi.business.order.controller.OrderController.add()', 'POST', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"asdfasdfa\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:33:00\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryDate\":\"2024-09-09\",\"deliveryMethod\":\"装柜\",\"extraFee\":1.0,\"id\":5,\"installDate\":\"2024-09-10\",\"installFee\":1.0,\"orderDate\":\"2024-09-03\",\"orderPeople\":\"asdfasdf\",\"orderProductList\":[{\"count\":1.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:33:00\",\"name\":\"1\",\"orderId\":5,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"\",\"totalAmount\":1.0,\"unitWeight\":1.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:33:00\",\"volume\":1.0,\"weight\":1.0}],\"params\":{},\"phone\":\"fasdfasd\",\"profit\":null,\"refund\":\"asdfasdfa\",\"tax\":1.0,\"totalAmount\":1.0,\"transFee\":1.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:33:00\",\"volume\":null,\"weight\":null}',
        NULL, 1,
        '\r\n### Error updating database.  Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'spec_modal\' cannot be null\r\n### The error may exist in file [E:\\WorkSpace\\caiyun-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\order\\OrderMapper.xml]\r\n### The error may involve defaultParameterMap\r\n### The error occurred while setting parameters\r\n### SQL: insert into cy_order_product( id, order_id, product_id, product_name, spec_modal, name, settle, price, unit_weight, count, weight, volume, total_amount, create_by, create_time, update_by, update_time, remark) values                        ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)\r\n### Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'spec_modal\' cannot be null\n; Column \'spec_modal\' cannot be null; nested exception is java.sql.SQLIntegrityConstraintViolationException: Column \'spec_modal\' cannot be null',
        '2024-09-13 02:33:01', 75);
INSERT INTO `sys_oper_log`
VALUES (207, '订单', 1, 'com.ruoyi.business.order.controller.OrderController.add()', 'POST', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"asf\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:35:27\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryDate\":\"2024-09-02\",\"deliveryMethod\":\"装柜\",\"extraFee\":1.0,\"id\":6,\"installDate\":\"2024-08-28\",\"installFee\":1.0,\"orderDate\":\"2024-08-28\",\"orderPeople\":\"11\",\"orderProductList\":[{\"count\":1.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:35:27\",\"name\":\"1\",\"orderId\":6,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":1.0,\"unitWeight\":1.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:35:27\",\"volume\":1.0,\"weight\":1.0}],\"params\":{},\"phone\":\"fasdfa\",\"profit\":null,\"refund\":\"12312\",\"tax\":1.0,\"totalAmount\":1.0,\"transFee\":1.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:35:27\",\"volume\":null,\"weight\":null}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 02:35:27', 12);
INSERT INTO `sys_oper_log`
VALUES (208, '订单', 3, 'com.ruoyi.business.order.controller.OrderController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/order/order/1', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-09-13 02:35:33', 6);
INSERT INTO `sys_oper_log`
VALUES (209, '订单', 2, 'com.ruoyi.business.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"asf\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:35:27\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryDate\":\"2024-09-02\",\"deliveryMethod\":\"装柜\",\"extraFee\":1.0,\"id\":6,\"installDate\":\"2024-08-28\",\"installFee\":1.0,\"orderDate\":\"2024-08-28\",\"orderPeople\":\"11\",\"orderProductList\":[{\"count\":1.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:35:27\",\"id\":2,\"name\":\"1\",\"orderId\":6,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":1.0,\"unitWeight\":1.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:41:56\",\"volume\":1.0,\"weight\":1.0}],\"params\":{},\"phone\":\"fasdfa\",\"profit\":0.0,\"refund\":\"12312\",\"serialNumber\":\"\",\"shelvesType\":\"\",\"status\":\"\",\"tax\":1.0,\"totalAmount\":1.0,\"transFee\":1.0,\"type\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:41:56\",\"volume\":0.0,\"weight\":0.0}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 02:41:56', 15);
INSERT INTO `sys_oper_log`
VALUES (210, '订单', 3, 'com.ruoyi.business.order.controller.OrderController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/order/order/6', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-09-13 02:44:32', 9);
INSERT INTO `sys_oper_log`
VALUES (211, '订单', 1, 'com.ruoyi.business.order.controller.OrderController.add()', 'POST', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"asdfasdf\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryMethod\":\"装柜\",\"extraFee\":1.0,\"id\":7,\"installDate\":\"2024-09-11\",\"installFee\":1.0,\"orderDate\":\"2024-09-04\",\"orderPeople\":\"asdfasdf\",\"orderProductList\":[{\"count\":1.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"name\":\"1\",\"orderId\":7,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"1\\\",\\\"开料尺寸\\\":\\\"1\\\",\\\"底脚价格 (元)\\\":\\\"1\\\",\\\"材料厚度 (mm)\\\":\\\"1\\\",\\\"立柱高度 (mm)\\\":\\\"1\\\",\\\"价位(元)\\\":\\\"1\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":1.0,\"unitWeight\":1.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:45:04\",\"volume\":1.0,\"weight\":1.0}],\"params\":{},\"phone\":\"sdfasdf\",\"profit\":null,\"refund\":\"fasdfasd\",\"tax\":1.0,\"totalAmount\":1.0,\"transFee\":1.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:45:04\",\"volume\":null,\"weight\":null}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 02:45:04', 12);
INSERT INTO `sys_oper_log`
VALUES (212, '订单', 2, 'com.ruoyi.business.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"asdfasdf\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryMethod\":\"装柜\",\"extraFee\":1.0,\"id\":7,\"installDate\":\"2024-09-11\",\"installFee\":1.0,\"orderDate\":\"2024-09-04\",\"orderPeople\":\"asdfasdf\",\"orderProductList\":[{\"count\":1.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":3,\"name\":\"1\",\"orderId\":7,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"1\\\",\\\"开料尺寸\\\":\\\"1\\\",\\\"底脚价格 (元)\\\":\\\"13123\\\",\\\"材料厚度 (mm)\\\":\\\"1\\\",\\\"立柱高度 (mm)\\\":\\\"1\\\",\\\"价位(元)\\\":\\\"1\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":1.0,\"unitWeight\":1.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:45:20\",\"volume\":1.0,\"weight\":1.0},{\"count\":2.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"name\":\"2\",\"orderId\":7,\"params\":{},\"price\":2.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"2\\\",\\\"开料尺寸\\\":\\\"2\\\",\\\"底脚价格 (元)\\\":\\\"2\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"2\\\",\\\"价位(元)\\\":\\\"2\\\"}\",\"totalAmount\":2.0,\"unitWeight\":2.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:45:20\",\"volume\":2.0,\"weight\":2.0}],\"params\":{},\"phone\":\"sdfasdf\",\"profit\":0.0,\"refund\":\"fasdfasd\",\"serialNumber\":\"\",\"shelvesType\":\"\",\"status\":\"\",\"tax\":1.0,\"totalAmount\":1.0,\"transFee\":1.0,\"type\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:45:20\",\"volume\":0.0,\"weight\":0.0}',
        NULL, 1,
        '\r\n### Error updating database.  Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'spec_modal\' cannot be null\r\n### The error may exist in file [E:\\WorkSpace\\caiyun-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\order\\OrderMapper.xml]\r\n### The error may involve defaultParameterMap\r\n### The error occurred while setting parameters\r\n### SQL: insert into cy_order_product( id, order_id, product_id, product_name, spec_modal, name, settle, price, unit_weight, count, weight, volume, total_amount, create_by, create_time, update_by, update_time, remark) values                        ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)          ,              ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)\r\n### Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'spec_modal\' cannot be null\n; Column \'spec_modal\' cannot be null; nested exception is java.sql.SQLIntegrityConstraintViolationException: Column \'spec_modal\' cannot be null',
        '2024-09-13 02:45:20', 13);
INSERT INTO `sys_oper_log`
VALUES (213, '订单', 2, 'com.ruoyi.business.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"asdfasdf\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryMethod\":\"装柜\",\"extraFee\":1.0,\"id\":7,\"installDate\":\"2024-09-11\",\"installFee\":1.0,\"orderDate\":\"2024-09-04\",\"orderPeople\":\"asdfasdf\",\"orderProductList\":[{\"count\":1.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":3,\"name\":\"1\",\"orderId\":7,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"1\\\",\\\"开料尺寸\\\":\\\"1\\\",\\\"底脚价格 (元)\\\":\\\"13123\\\",\\\"材料厚度 (mm)\\\":\\\"1\\\",\\\"立柱高度 (mm)\\\":\\\"1\\\",\\\"价位(元)\\\":\\\"1\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":1.0,\"unitWeight\":1.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:45:25\",\"volume\":1.0,\"weight\":1.0},{\"count\":2.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"name\":\"2\",\"orderId\":7,\"params\":{},\"price\":2.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"2\\\",\\\"开料尺寸\\\":\\\"2\\\",\\\"底脚价格 (元)\\\":\\\"2\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"2\\\",\\\"价位(元)\\\":\\\"2\\\"}\",\"totalAmount\":2.0,\"unitWeight\":2.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:45:25\",\"volume\":2.0,\"weight\":2.0}],\"params\":{},\"phone\":\"sdfasdf\",\"profit\":0.0,\"refund\":\"fasdfasd\",\"serialNumber\":\"\",\"shelvesType\":\"\",\"status\":\"\",\"tax\":1.0,\"totalAmount\":1.0,\"transFee\":1.0,\"type\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:45:25\",\"volume\":0.0,\"weight\":0.0}',
        NULL, 1,
        '\r\n### Error updating database.  Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'spec_modal\' cannot be null\r\n### The error may exist in file [E:\\WorkSpace\\caiyun-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\order\\OrderMapper.xml]\r\n### The error may involve defaultParameterMap\r\n### The error occurred while setting parameters\r\n### SQL: insert into cy_order_product( id, order_id, product_id, product_name, spec_modal, name, settle, price, unit_weight, count, weight, volume, total_amount, create_by, create_time, update_by, update_time, remark) values                        ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)          ,              ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)\r\n### Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'spec_modal\' cannot be null\n; Column \'spec_modal\' cannot be null; nested exception is java.sql.SQLIntegrityConstraintViolationException: Column \'spec_modal\' cannot be null',
        '2024-09-13 02:45:25', 7);
INSERT INTO `sys_oper_log`
VALUES (214, '订单', 2, 'com.ruoyi.business.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"asdfasdf\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryMethod\":\"装柜\",\"extraFee\":1.0,\"id\":7,\"installDate\":\"2024-09-11\",\"installFee\":1.0,\"orderDate\":\"2024-09-04\",\"orderPeople\":\"asdfasdf\",\"orderProductList\":[{\"count\":1.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":3,\"name\":\"1\",\"orderId\":7,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"1\\\",\\\"开料尺寸\\\":\\\"1\\\",\\\"底脚价格 (元)\\\":\\\"13123\\\",\\\"材料厚度 (mm)\\\":\\\"1\\\",\\\"立柱高度 (mm)\\\":\\\"1\\\",\\\"价位(元)\\\":\\\"1\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":1.0,\"unitWeight\":1.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:47:41\",\"volume\":1.0,\"weight\":1.0},{\"count\":1.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"name\":\"1\",\"orderId\":7,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"1\\\",\\\"开料尺寸\\\":\\\"1\\\",\\\"底脚价格 (元)\\\":\\\"1\\\",\\\"材料厚度 (mm)\\\":\\\"1\\\",\\\"立柱高度 (mm)\\\":\\\"1\\\",\\\"价位(元)\\\":\\\"1\\\"}\",\"totalAmount\":1.0,\"unitWeight\":1.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:47:41\",\"volume\":1.0,\"weight\":1.0}],\"params\":{},\"phone\":\"sdfasdf\",\"profit\":0.0,\"refund\":\"fasdfasd\",\"serialNumber\":\"\",\"shelvesType\":\"\",\"status\":\"\",\"tax\":1.0,\"totalAmount\":1.0,\"transFee\":1.0,\"type\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:47:41\",\"volume\":0.0,\"weight\":0.0}',
        NULL, 1,
        '\r\n### Error updating database.  Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'spec_modal\' cannot be null\r\n### The error may exist in file [E:\\WorkSpace\\caiyun-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\order\\OrderMapper.xml]\r\n### The error may involve defaultParameterMap\r\n### The error occurred while setting parameters\r\n### SQL: insert into cy_order_product( id, order_id, product_id, product_name, spec_modal, name, settle, price, unit_weight, count, weight, volume, total_amount, create_by, create_time, update_by, update_time, remark) values                        ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)          ,              ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)\r\n### Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'spec_modal\' cannot be null\n; Column \'spec_modal\' cannot be null; nested exception is java.sql.SQLIntegrityConstraintViolationException: Column \'spec_modal\' cannot be null',
        '2024-09-13 02:47:41', 9);
INSERT INTO `sys_oper_log`
VALUES (215, '订单', 2, 'com.ruoyi.business.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"asdfasdf\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryMethod\":\"装柜\",\"extraFee\":1.0,\"id\":7,\"installDate\":\"2024-09-11\",\"installFee\":1.0,\"orderDate\":\"2024-09-04\",\"orderPeople\":\"asdfasdf\",\"orderProductList\":[{\"count\":1.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":3,\"name\":\"1\",\"orderId\":7,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"1\\\",\\\"开料尺寸\\\":\\\"1\\\",\\\"底脚价格 (元)\\\":\\\"1\\\",\\\"材料厚度 (mm)\\\":\\\"1\\\",\\\"立柱高度 (mm)\\\":\\\"1\\\",\\\"价位(元)\\\":\\\"1\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":1.0,\"unitWeight\":1.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:49:53\",\"volume\":1.0,\"weight\":1.0},{\"count\":2.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"name\":\"2\",\"orderId\":7,\"params\":{},\"price\":2.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"2\\\",\\\"开料尺寸\\\":\\\"2\\\",\\\"底脚价格 (元)\\\":\\\"2\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"2\\\",\\\"价位(元)\\\":\\\"2\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":2.0,\"unitWeight\":2.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:49:53\",\"volume\":2.0,\"weight\":2.0}],\"params\":{},\"phone\":\"sdfasdf\",\"profit\":0.0,\"refund\":\"fasdfasd\",\"serialNumber\":\"\",\"shelvesType\":\"\",\"status\":\"\",\"tax\":1.0,\"totalAmount\":1.0,\"transFee\":1.0,\"type\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:49:53\",\"volume\":0.0,\"weight\":0.0}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 02:49:53', 8);
INSERT INTO `sys_oper_log`
VALUES (216, '订单', 2, 'com.ruoyi.business.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"asdfasdf\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryDate\":\"2024-09-03\",\"deliveryMethod\":\"装柜\",\"extraFee\":1.0,\"id\":7,\"installDate\":\"2024-09-11\",\"installFee\":1.0,\"orderDate\":\"2024-09-04\",\"orderPeople\":\"asdfasdf\",\"orderProductList\":[{\"count\":1.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":3,\"name\":\"1\",\"orderId\":7,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"1\\\",\\\"开料尺寸\\\":\\\"1\\\",\\\"底脚价格 (元)\\\":\\\"1\\\",\\\"材料厚度 (mm)\\\":\\\"1\\\",\\\"立柱高度 (mm)\\\":\\\"11\\\",\\\"价位(元)\\\":\\\"1\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":1.0,\"unitWeight\":1.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:56:50\",\"volume\":1.0,\"weight\":1.0},{\"count\":2.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":4,\"name\":\"2\",\"orderId\":7,\"params\":{},\"price\":2.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"2\\\",\\\"开料尺寸\\\":\\\"2\\\",\\\"底脚价格 (元)\\\":\\\"2\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"2123\\\",\\\"价位(元)\\\":\\\"2\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":2.0,\"unitWeight\":2.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:56:50\",\"volume\":2.0,\"weight\":2.0}],\"params\":{},\"phone\":\"sdfasdf\",\"profit\":0.0,\"refund\":\"fasdfasd\",\"serialNumber\":\"\",\"shelvesType\":\"\",\"status\":\"\",\"tax\":1.0,\"totalAmount\":1.0,\"transFee\":1.0,\"type\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 02:56:50\",\"volume\":0.0,\"weight\":0.0}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 02:56:50', 14);
INSERT INTO `sys_oper_log`
VALUES (217, '订单', 2, 'com.ruoyi.business.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"asdfasdf\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryDate\":\"2024-09-03\",\"deliveryMethod\":\"装柜\",\"extraFee\":1.0,\"id\":7,\"installDate\":\"2024-09-11\",\"installFee\":1.0,\"orderDate\":\"2024-09-04\",\"orderPeople\":\"asdfasdf\",\"orderProductList\":[{\"count\":1.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":3,\"name\":\"1\",\"orderId\":7,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"1\\\",\\\"开料尺寸\\\":\\\"1\\\",\\\"底脚价格 (元)\\\":\\\"1\\\",\\\"材料厚度 (mm)\\\":\\\"1\\\",\\\"立柱高度 (mm)\\\":\\\"11\\\",\\\"价位(元)\\\":\\\"1\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":1.0,\"unitWeight\":1.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 03:08:33\",\"volume\":1.0,\"weight\":1.0},{\"count\":2.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":4,\"name\":\"2\",\"orderId\":7,\"params\":{},\"price\":2.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"2\\\",\\\"开料尺寸\\\":\\\"2\\\",\\\"底脚价格 (元)\\\":\\\"2\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"2123\\\",\\\"价位(元)\\\":\\\"2\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":4.0,\"unitWeight\":2.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 03:08:33\",\"volume\":2.0,\"weight\":2.0}],\"params\":{},\"phone\":\"sdfasdf\",\"profit\":-8.0,\"refund\":\"fasdfasd\",\"serialNumber\":\"\",\"shelvesType\":\"\",\"status\":\"\",\"tax\":1.0,\"totalAmount\":1.0,\"transFee\":1.0,\"type\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 03:08:33\",\"volume\":3.0,\"weight\":3.0}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 03:08:33', 59);
INSERT INTO `sys_oper_log`
VALUES (218, '订单', 2, 'com.ruoyi.business.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"asdfasdf\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryDate\":\"2024-09-03\",\"deliveryMethod\":\"装柜\",\"extraFee\":1.0,\"id\":7,\"installDate\":\"2024-09-11\",\"installFee\":1.0,\"orderDate\":\"2024-09-04\",\"orderPeople\":\"asdfasdf\",\"orderProductList\":[{\"count\":1.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":3,\"name\":\"1\",\"orderId\":7,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"1\\\",\\\"开料尺寸\\\":\\\"1\\\",\\\"底脚价格 (元)\\\":\\\"1\\\",\\\"材料厚度 (mm)\\\":\\\"1\\\",\\\"立柱高度 (mm)\\\":\\\"11\\\",\\\"价位(元)\\\":\\\"1\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":1.0,\"unitWeight\":1.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 03:09:23\",\"volume\":1.0,\"weight\":1.0},{\"count\":2.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":4,\"name\":\"2\",\"orderId\":7,\"params\":{},\"price\":2.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"2\\\",\\\"开料尺寸\\\":\\\"2\\\",\\\"底脚价格 (元)\\\":\\\"2\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"2123\\\",\\\"价位(元)\\\":\\\"2\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":4.0,\"unitWeight\":2.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 03:09:23\",\"volume\":2.0,\"weight\":2.0}],\"params\":{},\"phone\":\"sdfasdf\",\"profit\":491.0,\"refund\":\"fasdfasd\",\"serialNumber\":\"\",\"shelvesType\":\"\",\"status\":\"\",\"tax\":1.0,\"totalAmount\":500.0,\"transFee\":1.0,\"type\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 03:09:23\",\"volume\":3.0,\"weight\":3.0}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 03:09:23', 16);
INSERT INTO `sys_oper_log`
VALUES (219, '订单', 2, 'com.ruoyi.business.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"测试地址\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryDate\":\"2024-09-03\",\"deliveryMethod\":\"装柜\",\"extraFee\":1.0,\"id\":7,\"installDate\":\"2024-09-11\",\"installFee\":1.0,\"orderDate\":\"2024-09-04\",\"orderPeople\":\"测试下单人\",\"orderProductList\":[{\"count\":18.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":3,\"name\":\"100*70\",\"orderId\":7,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"255\\\",\\\"底脚价格 (元)\\\":\\\"3.5\\\",\\\"材料厚度 (mm)\\\":\\\"1.5\\\",\\\"立柱高度 (mm)\\\":\\\"2400\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":18.0,\"unitWeight\":7.61,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 12:30:51\",\"volume\":0.18,\"weight\":429.38},{\"count\":2.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":4,\"name\":\"2\",\"orderId\":7,\"params\":{},\"price\":2.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"2\\\",\\\"开料尺寸\\\":\\\"2\\\",\\\"底脚价格 (元)\\\":\\\"2\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"2123\\\",\\\"价位(元)\\\":\\\"2\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":4.0,\"unitWeight\":2.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 12:30:51\",\"volume\":2.0,\"weight\":2.0}],\"params\":{},\"phone\":\"17369677769\",\"profit\":474.0,\"refund\":\"\",\"serialNumber\":\"\",\"shelvesType\":\"\",\"status\":\"\",\"tax\":1.0,\"totalAmount\":500.0,\"transFee\":1.0,\"type\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 12:30:51\",\"volume\":2.18,\"weight\":431.38}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 12:30:52', 47);
INSERT INTO `sys_oper_log`
VALUES (220, '订单', 2, 'com.ruoyi.business.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"测试地址\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryDate\":\"2024-09-03\",\"deliveryMethod\":\"装柜\",\"extraFee\":1.0,\"id\":7,\"installDate\":\"2024-09-11\",\"installFee\":1.0,\"orderDate\":\"2024-09-04\",\"orderPeople\":\"测试下单人\",\"orderProductList\":[{\"count\":18.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":3,\"name\":\"100*70\",\"orderId\":7,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"255\\\",\\\"底脚价格 (元)\\\":\\\"3.5\\\",\\\"材料厚度 (mm)\\\":\\\"1.5\\\",\\\"立柱高度 (mm)\\\":\\\"2400\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":18.0,\"unitWeight\":7.61,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 12:32:11\",\"volume\":0.18,\"weight\":429.38},{\"count\":40.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":4,\"name\":\"100*140\",\"orderId\":7,\"params\":{},\"price\":2.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"255\\\",\\\"底脚价格 (元)\\\":\\\"7.5\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"2250\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":80.0,\"unitWeight\":18.87,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 12:32:11\",\"volume\":0.4,\"weight\":397.48}],\"params\":{},\"phone\":\"17369677769\",\"profit\":398.0,\"refund\":\"\",\"serialNumber\":\"\",\"shelvesType\":\"\",\"status\":\"\",\"tax\":1.0,\"totalAmount\":500.0,\"transFee\":1.0,\"type\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 12:32:11\",\"volume\":0.5800000000000001,\"weight\":826.86}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 12:32:11', 15);
INSERT INTO `sys_oper_log`
VALUES (221, '订单', 2, 'com.ruoyi.business.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"测试地址\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryDate\":\"2024-09-03\",\"deliveryMethod\":\"装柜\",\"extraFee\":100.0,\"id\":7,\"installDate\":\"2024-09-11\",\"installFee\":600.0,\"orderDate\":\"2024-09-04\",\"orderPeople\":\"测试下单人\",\"orderProductList\":[{\"count\":18.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":3,\"name\":\"100*70\",\"orderId\":7,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"255\\\",\\\"底脚价格 (元)\\\":\\\"3.5\\\",\\\"材料厚度 (mm)\\\":\\\"1.5\\\",\\\"立柱高度 (mm)\\\":\\\"2400\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":18.0,\"unitWeight\":7.61,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 12:32:38\",\"volume\":0.18,\"weight\":429.38},{\"count\":40.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":4,\"name\":\"100*140\",\"orderId\":7,\"params\":{},\"price\":2.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"255\\\",\\\"底脚价格 (元)\\\":\\\"7.5\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"2250\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":80.0,\"unitWeight\":18.87,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 12:32:38\",\"volume\":0.4,\"weight\":397.48}],\"params\":{},\"phone\":\"17369677769\",\"profit\":-218.0,\"refund\":\"\",\"serialNumber\":\"\",\"shelvesType\":\"\",\"status\":\"\",\"tax\":220.0,\"totalAmount\":1100.0,\"transFee\":300.0,\"type\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 12:32:38\",\"volume\":0.5800000000000001,\"weight\":826.86}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 12:32:38', 10);
INSERT INTO `sys_oper_log`
VALUES (222, '订单', 2, 'com.ruoyi.business.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"测试地址\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryDate\":\"2024-09-03\",\"deliveryMethod\":\"装柜\",\"extraFee\":100.0,\"id\":7,\"installDate\":\"2024-09-11\",\"installFee\":600.0,\"orderDate\":\"2024-09-04\",\"orderPeople\":\"测试下单人\",\"orderProductList\":[{\"count\":18.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":3,\"name\":\"100*70\",\"orderId\":7,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"255\\\",\\\"底脚价格 (元)\\\":\\\"3.5\\\",\\\"材料厚度 (mm)\\\":\\\"1.5\\\",\\\"立柱高度 (mm)\\\":\\\"2400\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":18.0,\"unitWeight\":7.61,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 12:32:48\",\"volume\":0.18,\"weight\":429.38},{\"count\":40.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":4,\"name\":\"100*140\",\"orderId\":7,\"params\":{},\"price\":2.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"255\\\",\\\"底脚价格 (元)\\\":\\\"7.5\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"2250\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":80.0,\"unitWeight\":18.87,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 12:32:48\",\"volume\":0.4,\"weight\":397.48}],\"params\":{},\"phone\":\"17369677769\",\"profit\":23682.0,\"refund\":\"\",\"serialNumber\":\"\",\"shelvesType\":\"\",\"status\":\"\",\"tax\":220.0,\"totalAmount\":25000.0,\"transFee\":300.0,\"type\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 12:32:48\",\"volume\":0.5800000000000001,\"weight\":826.86}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 12:32:48', 12);
INSERT INTO `sys_oper_log`
VALUES (223, '订单', 2, 'com.ruoyi.business.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"测试地址\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryDate\":\"2024-09-03\",\"deliveryMethod\":\"装柜\",\"extraFee\":100.0,\"id\":7,\"installDate\":\"2024-09-11\",\"installFee\":600.0,\"orderDate\":\"2024-09-04\",\"orderPeople\":\"测试下单人\",\"orderProductList\":[{\"count\":18.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":3,\"name\":\"100*70\",\"orderId\":7,\"params\":{},\"price\":1.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"255\\\",\\\"底脚价格 (元)\\\":\\\"3.5\\\",\\\"材料厚度 (mm)\\\":\\\"1.5\\\",\\\"立柱高度 (mm)\\\":\\\"2400\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":18.0,\"unitWeight\":7.61,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 12:32:55\",\"volume\":0.18,\"weight\":429.38},{\"count\":40.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":4,\"name\":\"100*140\",\"orderId\":7,\"params\":{},\"price\":2.0,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"255\\\",\\\"底脚价格 (元)\\\":\\\"7.5\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"2250\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":80.0,\"unitWeight\":18.87,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 12:32:55\",\"volume\":0.4,\"weight\":397.48}],\"params\":{},\"phone\":\"17369677769\",\"profit\":1182.0,\"refund\":\"\",\"serialNumber\":\"\",\"shelvesType\":\"\",\"status\":\"\",\"tax\":220.0,\"totalAmount\":2500.0,\"transFee\":300.0,\"type\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 12:32:55\",\"volume\":0.5800000000000001,\"weight\":826.86}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 12:32:55', 9);
INSERT INTO `sys_oper_log`
VALUES (224, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"operationFormula\":\"(钢材比重*开料尺寸*材料厚度(mm)*立柱高度(mm))/1000000000*价位(元) + 底脚价格(元)\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"90*70\",\"params\":{},\"price\":51.38,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"3\\\",\\\"材料厚度 (mm)\\\":\\\"1.5\\\",\\\"立柱高度 (mm)\\\":\\\"3225\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:23:38\"},{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":2,\"name\":\"90*140\",\"params\":{},\"price\":147.51,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"7.5\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"3500\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"unitWeight\":27.78,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:23:38\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\",\\\"底脚价格(元)\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:23:38\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 14:23:38', 38);
INSERT INTO `sys_oper_log`
VALUES (225, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"operationFormula\":\"(钢材比重*开料尺寸*材料厚度(mm)*立柱高度(mm))/1000000000*价位(元) + 底脚价格(元)\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"90*70\",\"params\":{},\"price\":51.38,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"3\\\",\\\"材料厚度 (mm)\\\":\\\"1.5\\\",\\\"立柱高度 (mm)\\\":\\\"3225\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"3.5\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:23:51\"},{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":2,\"name\":\"90*140\",\"params\":{},\"price\":147.51,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"7.5\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"3500\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"3.2\\\"}\",\"unitWeight\":27.78,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:23:51\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\",\\\"底脚价格(元)\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:23:51\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 14:23:51', 12);
INSERT INTO `sys_oper_log`
VALUES (226, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"operationFormula\":\"(钢材比重*开料尺寸*材料厚度 (mm)*立柱高度 (mm))/1000000000*价位 (元) + 底脚价格 (元)\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"90*70\",\"params\":{},\"price\":51.38,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"3\\\",\\\"材料厚度 (mm)\\\":\\\"1.5\\\",\\\"立柱高度 (mm)\\\":\\\"3225\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"3.5\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:27:45\"},{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":2,\"name\":\"90*140\",\"params\":{},\"price\":147.51,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"7.5\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"3500\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"3.2\\\"}\",\"unitWeight\":27.78,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:27:45\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\",\\\"底脚价格(元)\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:27:45\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 14:27:45', 13);
INSERT INTO `sys_oper_log`
VALUES (227, '产品', 2, 'com.ruoyi.business.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"operationFormula\":\"(钢材比重*开料尺寸*材料厚度 (mm)*立柱高度 (mm))/1000000000*价位(元) + 底脚价格 (元)\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":1,\"name\":\"90*70\",\"params\":{},\"price\":51.38,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"3\\\",\\\"材料厚度 (mm)\\\":\\\"1.5\\\",\\\"立柱高度 (mm)\\\":\\\"3225\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"3.5\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:28:51\"},{\"createBy\":\"admin\",\"createTime\":\"2024-09-07 20:11:11\",\"id\":2,\"name\":\"90*140\",\"params\":{},\"price\":147.51,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"底脚价格 (元)\\\":\\\"7.5\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"3500\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"3.2\\\"}\",\"unitWeight\":27.78,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:28:51\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\",\\\"底脚价格(元)\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:28:51\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 14:28:51', 10);
INSERT INTO `sys_oper_log`
VALUES (228, '订单', 2, 'com.ruoyi.business.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"测试地址\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryDate\":\"2024-09-03\",\"deliveryMethod\":\"装柜\",\"extraFee\":100.0,\"id\":7,\"installDate\":\"2024-09-11\",\"installFee\":600.0,\"orderDate\":\"2024-09-04\",\"orderPeople\":\"测试下单人\",\"orderProductList\":[{\"count\":18.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":3,\"name\":\"100*70\",\"orderId\":7,\"params\":{},\"price\":40.97,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"255\\\",\\\"底脚价格 (元)\\\":\\\"3.5\\\",\\\"材料厚度 (mm)\\\":\\\"1.5\\\",\\\"立柱高度 (mm)\\\":\\\"2400\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":737.46,\"unitWeight\":7.61,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:39:15\",\"volume\":0.18,\"weight\":429.38},{\"count\":40.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":4,\"name\":\"100*140\",\"orderId\":7,\"params\":{},\"price\":54.34,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"255\\\",\\\"底脚价格 (元)\\\":\\\"7.5\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"2250\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":2173.6000000000004,\"unitWeight\":18.87,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:39:15\",\"volume\":0.4,\"weight\":397.48}],\"params\":{},\"phone\":\"17369677769\",\"profit\":-1631.06,\"refund\":\"\",\"serialNumber\":\"\",\"shelvesType\":\"\",\"status\":\"\",\"tax\":220.0,\"totalAmount\":2500.0,\"transFee\":300.0,\"type\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:39:15\",\"volume\":0.58,\"weight\":826.86}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 14:39:15', 52);
INSERT INTO `sys_oper_log`
VALUES (229, '订单', 2, 'com.ruoyi.business.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"address\":\"测试地址\",\"businessId\":1,\"businessName\":\"管理员\",\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"customerId\":1,\"customerName\":\"测试用户\",\"deliveryDate\":\"2024-09-03\",\"deliveryMethod\":\"装柜\",\"extraFee\":100.0,\"id\":7,\"installDate\":\"2024-09-11\",\"installFee\":600.0,\"orderDate\":\"2024-09-04\",\"orderPeople\":\"测试下单人\",\"orderProductList\":[{\"count\":18.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":3,\"name\":\"100*70\",\"orderId\":7,\"params\":{},\"price\":40.97,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"255\\\",\\\"底脚价格 (元)\\\":\\\"3.5\\\",\\\"材料厚度 (mm)\\\":\\\"1.5\\\",\\\"立柱高度 (mm)\\\":\\\"2400\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":737.46,\"unitWeight\":7.61,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:39:27\",\"volume\":0.18,\"weight\":429.38},{\"count\":40.0,\"createBy\":\"admin\",\"createTime\":\"2024-09-13 02:45:04\",\"id\":4,\"name\":\"100*140\",\"orderId\":7,\"params\":{},\"price\":54.34,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"255\\\",\\\"底脚价格 (元)\\\":\\\"7.5\\\",\\\"材料厚度 (mm)\\\":\\\"2\\\",\\\"立柱高度 (mm)\\\":\\\"2250\\\",\\\"价位(元)\\\":\\\"5200\\\"}\",\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"底脚价格 (元)\\\",\\\"材料厚度 (mm)\\\",\\\"立柱高度 (mm)\\\",\\\"价位(元)\\\"]\",\"totalAmount\":2173.6000000000004,\"unitWeight\":18.87,\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:39:27\",\"volume\":0.4,\"weight\":397.48}],\"params\":{},\"phone\":\"17369677769\",\"profit\":7868.94,\"refund\":\"\",\"serialNumber\":\"\",\"shelvesType\":\"\",\"status\":\"\",\"tax\":220.0,\"totalAmount\":12000.0,\"transFee\":300.0,\"type\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2024-09-13 14:39:27\",\"volume\":0.58,\"weight\":826.86}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-13 14:39:27', 13);
INSERT INTO `sys_oper_log`
VALUES (230, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"现货订单\",\"menuType\":\"M\",\"orderNum\":1,\"params\":{},\"parentId\":2008,\"path\":\"order/order/spot_order\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-26 16:44:51', 13);
INSERT INTO `sys_oper_log`
VALUES (231, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"order/order/spot_order\",\"createTime\":\"2024-09-26 16:44:51\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2034,\"menuName\":\"现货订单\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2008,\"path\":\"spot_order\",\"perms\":\"order:spot_order:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-26 16:45:33', 6);
INSERT INTO `sys_oper_log`
VALUES (232, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"order/order/customer_order\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"定制订单\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2008,\"path\":\"customer_order\",\"perms\":\"order:customer_order:list\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-26 16:46:12', 6);
INSERT INTO `sys_oper_log`
VALUES (233, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"现货订单查询\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2034,\"perms\":\"order:sport_order:query\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-26 16:47:20', 6);
INSERT INTO `sys_oper_log`
VALUES (234, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"现货订单新增\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2034,\"perms\":\"order:spot_order:add\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-26 16:47:43', 5);
INSERT INTO `sys_oper_log`
VALUES (235, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"现货订单修改\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2034,\"perms\":\"order:spot_order:edit\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-26 16:48:05', 5);
INSERT INTO `sys_oper_log`
VALUES (236, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"现货订单删除\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2034,\"perms\":\"order:spot_order:remove\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-26 16:48:30', 5);
INSERT INTO `sys_oper_log`
VALUES (237, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"现货订单导出\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2034,\"perms\":\"order:spot_order:export\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-26 16:48:52', 4);
INSERT INTO `sys_oper_log`
VALUES (238, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"定制订单查询\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2035,\"perms\":\"order:customer_order:query\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-26 16:49:25', 5);
INSERT INTO `sys_oper_log`
VALUES (239, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"定制订单新增\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2035,\"perms\":\"order:customer_order:add\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-26 16:49:49', 4);
INSERT INTO `sys_oper_log`
VALUES (240, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"定制订单修改\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2035,\"perms\":\"order:customer_order:edit\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-26 16:50:25', 5);
INSERT INTO `sys_oper_log`
VALUES (241, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"定制订单删除\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2035,\"perms\":\"order:customer_order:remove\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-26 16:50:46', 5);
INSERT INTO `sys_oper_log`
VALUES (242, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"定制订单导出\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2035,\"perms\":\"order:customer_order:export\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-09-26 16:51:07', 5);
INSERT INTO `sys_oper_log`
VALUES (243, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2029', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-09-26 18:32:00', 33);
INSERT INTO `sys_oper_log`
VALUES (244, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2030', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-09-26 18:32:03', 9);
INSERT INTO `sys_oper_log`
VALUES (245, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2031', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-09-26 18:32:05', 10);
INSERT INTO `sys_oper_log`
VALUES (246, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2032', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-09-26 18:32:08', 9);
INSERT INTO `sys_oper_log`
VALUES (247, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2033', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-09-26 18:32:11', 12);
INSERT INTO `sys_oper_log`
VALUES (248, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2028', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-09-26 18:32:17', 12);

-- ----------------------------
-- Table structure for sys_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_post`;
CREATE TABLE `sys_post`
(
    `post_id`     bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '岗位ID',
    `post_code`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '岗位编码',
    `post_name`   varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '岗位名称',
    `post_sort`   int(4)                                                        NOT NULL COMMENT '显示顺序',
    `status`      char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NOT NULL COMMENT '状态（0正常 1停用）',
    `create_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '创建者',
    `create_time` datetime                                                      NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '更新者',
    `update_time` datetime                                                      NULL DEFAULT NULL COMMENT '更新时间',
    `remark`      varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`post_id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 5
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '岗位信息表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_post
-- ----------------------------
INSERT INTO `sys_post`
VALUES (1, 'ceo', '董事长', 1, '0', 'admin', '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_post`
VALUES (2, 'se', '项目经理', 2, '0', 'admin', '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_post`
VALUES (3, 'hr', '人力资源', 3, '0', 'admin', '2024-08-27 04:46:38', '', NULL, '');
INSERT INTO `sys_post`
VALUES (4, 'user', '普通员工', 4, '0', 'admin', '2024-08-27 04:46:38', '', NULL, '');

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`
(
    `role_id`             bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '角色ID',
    `role_name`           varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '角色名称',
    `role_key`            varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '角色权限字符串',
    `role_sort`           int(4)                                                        NOT NULL COMMENT '显示顺序',
    `data_scope`          char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT '1' COMMENT '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限）',
    `menu_check_strictly` tinyint(1)                                                    NULL DEFAULT 1 COMMENT '菜单树选择项是否关联显示',
    `dept_check_strictly` tinyint(1)                                                    NULL DEFAULT 1 COMMENT '部门树选择项是否关联显示',
    `status`              char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NOT NULL COMMENT '角色状态（0正常 1停用）',
    `del_flag`            char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
    `create_by`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '创建者',
    `create_time`         datetime                                                      NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '更新者',
    `update_time`         datetime                                                      NULL DEFAULT NULL COMMENT '更新时间',
    `remark`              varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 3
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '角色信息表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role`
VALUES (1, '超级管理员', 'admin', 1, '1', 1, 1, '0', '0', 'admin', '2024-08-27 04:46:38', '', NULL, '超级管理员');
INSERT INTO `sys_role`
VALUES (2, '普通角色', 'common', 2, '2', 1, 1, '0', '0', 'admin', '2024-08-27 04:46:38', '', NULL, '普通角色');

-- ----------------------------
-- Table structure for sys_role_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_dept`;
CREATE TABLE `sys_role_dept`
(
    `role_id` bigint(20) NOT NULL COMMENT '角色ID',
    `dept_id` bigint(20) NOT NULL COMMENT '部门ID',
    PRIMARY KEY (`role_id`, `dept_id`) USING BTREE
) ENGINE = InnoDB
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '角色和部门关联表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_dept
-- ----------------------------
INSERT INTO `sys_role_dept`
VALUES (2, 100);
INSERT INTO `sys_role_dept`
VALUES (2, 101);
INSERT INTO `sys_role_dept`
VALUES (2, 105);

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`
(
    `role_id` bigint(20) NOT NULL COMMENT '角色ID',
    `menu_id` bigint(20) NOT NULL COMMENT '菜单ID',
    PRIMARY KEY (`role_id`, `menu_id`) USING BTREE
) ENGINE = InnoDB
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '角色和菜单关联表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu`
VALUES (2, 1);
INSERT INTO `sys_role_menu`
VALUES (2, 2);
INSERT INTO `sys_role_menu`
VALUES (2, 3);
INSERT INTO `sys_role_menu`
VALUES (2, 4);
INSERT INTO `sys_role_menu`
VALUES (2, 100);
INSERT INTO `sys_role_menu`
VALUES (2, 101);
INSERT INTO `sys_role_menu`
VALUES (2, 102);
INSERT INTO `sys_role_menu`
VALUES (2, 103);
INSERT INTO `sys_role_menu`
VALUES (2, 104);
INSERT INTO `sys_role_menu`
VALUES (2, 105);
INSERT INTO `sys_role_menu`
VALUES (2, 106);
INSERT INTO `sys_role_menu`
VALUES (2, 107);
INSERT INTO `sys_role_menu`
VALUES (2, 108);
INSERT INTO `sys_role_menu`
VALUES (2, 109);
INSERT INTO `sys_role_menu`
VALUES (2, 110);
INSERT INTO `sys_role_menu`
VALUES (2, 111);
INSERT INTO `sys_role_menu`
VALUES (2, 112);
INSERT INTO `sys_role_menu`
VALUES (2, 113);
INSERT INTO `sys_role_menu`
VALUES (2, 114);
INSERT INTO `sys_role_menu`
VALUES (2, 115);
INSERT INTO `sys_role_menu`
VALUES (2, 116);
INSERT INTO `sys_role_menu`
VALUES (2, 117);
INSERT INTO `sys_role_menu`
VALUES (2, 500);
INSERT INTO `sys_role_menu`
VALUES (2, 501);
INSERT INTO `sys_role_menu`
VALUES (2, 1000);
INSERT INTO `sys_role_menu`
VALUES (2, 1001);
INSERT INTO `sys_role_menu`
VALUES (2, 1002);
INSERT INTO `sys_role_menu`
VALUES (2, 1003);
INSERT INTO `sys_role_menu`
VALUES (2, 1004);
INSERT INTO `sys_role_menu`
VALUES (2, 1005);
INSERT INTO `sys_role_menu`
VALUES (2, 1006);
INSERT INTO `sys_role_menu`
VALUES (2, 1007);
INSERT INTO `sys_role_menu`
VALUES (2, 1008);
INSERT INTO `sys_role_menu`
VALUES (2, 1009);
INSERT INTO `sys_role_menu`
VALUES (2, 1010);
INSERT INTO `sys_role_menu`
VALUES (2, 1011);
INSERT INTO `sys_role_menu`
VALUES (2, 1012);
INSERT INTO `sys_role_menu`
VALUES (2, 1013);
INSERT INTO `sys_role_menu`
VALUES (2, 1014);
INSERT INTO `sys_role_menu`
VALUES (2, 1015);
INSERT INTO `sys_role_menu`
VALUES (2, 1016);
INSERT INTO `sys_role_menu`
VALUES (2, 1017);
INSERT INTO `sys_role_menu`
VALUES (2, 1018);
INSERT INTO `sys_role_menu`
VALUES (2, 1019);
INSERT INTO `sys_role_menu`
VALUES (2, 1020);
INSERT INTO `sys_role_menu`
VALUES (2, 1021);
INSERT INTO `sys_role_menu`
VALUES (2, 1022);
INSERT INTO `sys_role_menu`
VALUES (2, 1023);
INSERT INTO `sys_role_menu`
VALUES (2, 1024);
INSERT INTO `sys_role_menu`
VALUES (2, 1025);
INSERT INTO `sys_role_menu`
VALUES (2, 1026);
INSERT INTO `sys_role_menu`
VALUES (2, 1027);
INSERT INTO `sys_role_menu`
VALUES (2, 1028);
INSERT INTO `sys_role_menu`
VALUES (2, 1029);
INSERT INTO `sys_role_menu`
VALUES (2, 1030);
INSERT INTO `sys_role_menu`
VALUES (2, 1031);
INSERT INTO `sys_role_menu`
VALUES (2, 1032);
INSERT INTO `sys_role_menu`
VALUES (2, 1033);
INSERT INTO `sys_role_menu`
VALUES (2, 1034);
INSERT INTO `sys_role_menu`
VALUES (2, 1035);
INSERT INTO `sys_role_menu`
VALUES (2, 1036);
INSERT INTO `sys_role_menu`
VALUES (2, 1037);
INSERT INTO `sys_role_menu`
VALUES (2, 1038);
INSERT INTO `sys_role_menu`
VALUES (2, 1039);
INSERT INTO `sys_role_menu`
VALUES (2, 1040);
INSERT INTO `sys_role_menu`
VALUES (2, 1041);
INSERT INTO `sys_role_menu`
VALUES (2, 1042);
INSERT INTO `sys_role_menu`
VALUES (2, 1043);
INSERT INTO `sys_role_menu`
VALUES (2, 1044);
INSERT INTO `sys_role_menu`
VALUES (2, 1045);
INSERT INTO `sys_role_menu`
VALUES (2, 1046);
INSERT INTO `sys_role_menu`
VALUES (2, 1047);
INSERT INTO `sys_role_menu`
VALUES (2, 1048);
INSERT INTO `sys_role_menu`
VALUES (2, 1049);
INSERT INTO `sys_role_menu`
VALUES (2, 1050);
INSERT INTO `sys_role_menu`
VALUES (2, 1051);
INSERT INTO `sys_role_menu`
VALUES (2, 1052);
INSERT INTO `sys_role_menu`
VALUES (2, 1053);
INSERT INTO `sys_role_menu`
VALUES (2, 1054);
INSERT INTO `sys_role_menu`
VALUES (2, 1055);
INSERT INTO `sys_role_menu`
VALUES (2, 1056);
INSERT INTO `sys_role_menu`
VALUES (2, 1057);
INSERT INTO `sys_role_menu`
VALUES (2, 1058);
INSERT INTO `sys_role_menu`
VALUES (2, 1059);
INSERT INTO `sys_role_menu`
VALUES (2, 1060);

-- ----------------------------
-- Table structure for sys_tenant
-- ----------------------------
DROP TABLE IF EXISTS `sys_tenant`;
CREATE TABLE `sys_tenant`
(
    `id`            bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '租户编号',
    `tenant_name`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '租户名称',
    `jdbc_url`      varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '数据库链接',
    `jdbc_username` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '数据库用户名',
    `jdbc_password` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '数据库密码',
    `expire_date`   datetime                                                      NOT NULL COMMENT '过期时间',
    `status`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '状态',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '创建者',
    `create_time`   datetime                                                      NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '更新者',
    `update_time`   datetime                                                      NULL DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `tenant_name` (`tenant_name`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '租户信息表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_tenant
-- ----------------------------

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`
(
    `user_id`     bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    `wx_open_id`  varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT NULL COMMENT '微信公众平台唯一标识',
    `dept_id`     bigint(20)                                                    NULL DEFAULT NULL COMMENT '部门ID',
    `user_name`   varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '用户账号',
    `nick_name`   varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '用户昵称',
    `user_type`   varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT '00' COMMENT '用户类型（00系统用户）',
    `email`       varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '用户邮箱',
    `phonenumber` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '手机号码',
    `sex`         char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT '0' COMMENT '用户性别（0男 1女 2未知）',
    `avatar`      varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '头像地址',
    `password`    varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '密码',
    `status`      char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT '0' COMMENT '帐号状态（0正常 1停用）',
    `del_flag`    char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
    `login_ip`    varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '最后登录IP',
    `login_date`  datetime                                                      NULL DEFAULT NULL COMMENT '最后登录时间',
    `create_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '创建者',
    `create_time` datetime                                                      NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '更新者',
    `update_time` datetime                                                      NULL DEFAULT NULL COMMENT '更新时间',
    `remark`      varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 3
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '用户信息表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user`
VALUES (1, NULL, 103, 'admin', '管理员', '00', 'peng_hongru@163.com', '15888888888', '1', '',
        '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2024-09-26 16:44:04',
        'admin', '2024-08-27 04:46:38', '', '2024-09-26 16:44:04', '管理员');
INSERT INTO `sys_user`
VALUES (2, NULL, 105, 'test', '测试员', '00', 'peng_hongru@163.com', '15666666666', '1', '',
        '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2024-08-27 04:46:38',
        'admin', '2024-08-27 04:46:38', '', NULL, '测试员');

-- ----------------------------
-- Table structure for sys_user_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_post`;
CREATE TABLE `sys_user_post`
(
    `user_id` bigint(20) NOT NULL COMMENT '用户ID',
    `post_id` bigint(20) NOT NULL COMMENT '岗位ID',
    PRIMARY KEY (`user_id`, `post_id`) USING BTREE
) ENGINE = InnoDB
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '用户与岗位关联表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_post
-- ----------------------------
INSERT INTO `sys_user_post`
VALUES (1, 1);
INSERT INTO `sys_user_post`
VALUES (2, 2);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`
(
    `user_id` bigint(20) NOT NULL COMMENT '用户ID',
    `role_id` bigint(20) NOT NULL COMMENT '角色ID',
    PRIMARY KEY (`user_id`, `role_id`) USING BTREE
) ENGINE = InnoDB
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '用户和角色关联表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role`
VALUES (1, 1);
INSERT INTO `sys_user_role`
VALUES (2, 2);

SET FOREIGN_KEY_CHECKS = 1;
