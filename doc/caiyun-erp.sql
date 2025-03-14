/*
 Navicat Premium Data Transfer

 Source Server         : 财运货架-开发
 Source Server Type    : MySQL
 Source Server Version : 50744 (5.7.44-log)
 Source Host           : 47.94.82.44:3306
 Source Schema         : caiyun-erp

 Target Server Type    : MySQL
 Target Server Version : 50744 (5.7.44-log)
 File Encoding         : 65001

 Date: 14/03/2025 19:33:37
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for cy_customer
-- ----------------------------
DROP TABLE IF EXISTS `cy_customer`;
CREATE TABLE `cy_customer`
(
    `id`           bigint(20) UNSIGNED                                           NOT NULL AUTO_INCREMENT COMMENT '编号',
    `code`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '编码',
    `name`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '名称',
    `phone`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '电话',
    `address`      varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '地址',
    `product_id`   bigint(20)                                                    NULL     DEFAULT NULL COMMENT '咨询产品编号',
    `product_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '咨询产品',
    `store_name`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '店铺',
    `wang_name`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '旺旺',
    `order_no`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '单号',
    `deal_status`  varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '交易状态',
    `status`       varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '状态',
    `remark`       text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci         NULL COMMENT '备注',
    `metadata`     json                                                          NULL COMMENT '拓展元数据',
    `tenant_id`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '租户id',
    `version`      bigint(20) UNSIGNED                                           NULL     DEFAULT 0 COMMENT '乐观锁版本号',
    `del_flag`     char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NOT NULL DEFAULT '0' COMMENT '删除标记: 0-正常;2-删除',
    `create_by`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建人',
    `create_time`  datetime                                                      NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新人',
    `update_time`  datetime                                                      NULL     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `code` (`code`) USING BTREE,
    INDEX `idx_code` (`code`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '客户表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cy_customer
-- ----------------------------

-- ----------------------------
-- Table structure for cy_customer_after
-- ----------------------------
DROP TABLE IF EXISTS `cy_customer_after`;
CREATE TABLE `cy_customer_after`
(
    `id`            bigint(20) UNSIGNED                                          NOT NULL AUTO_INCREMENT COMMENT '编号',
    `code`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '编码',
    `customer_id`   bigint(20)                                                   NULL     DEFAULT NULL COMMENT '客户编号',
    `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '客户名称',
    `after_date`    datetime                                                     NULL     DEFAULT NULL COMMENT '售后时间',
    `title`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '标题',
    `content`       longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci    NULL COMMENT '售后内容',
    `charge_id`     bigint(20)                                                   NULL     DEFAULT NULL COMMENT '负责人编号',
    `charge_name`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '负责人',
    `status`        varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '状态',
    `remark`        text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci        NULL COMMENT '备注',
    `metadata`      json                                                         NULL COMMENT '拓展元数据',
    `tenant_id`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '租户id',
    `version`       bigint(20) UNSIGNED                                          NULL     DEFAULT 0 COMMENT '乐观锁版本号',
    `del_flag`      char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NOT NULL DEFAULT '0' COMMENT '删除标记: 0-正常;2-删除',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '创建人',
    `create_time`   datetime                                                     NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '更新人',
    `update_time`   datetime                                                     NULL     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `code` (`code`) USING BTREE,
    INDEX `idx_code` (`code`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '客户售后表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cy_customer_after
-- ----------------------------

-- ----------------------------
-- Table structure for cy_customer_follow
-- ----------------------------
DROP TABLE IF EXISTS `cy_customer_follow`;
CREATE TABLE `cy_customer_follow`
(
    `id`            bigint(20) UNSIGNED                                          NOT NULL AUTO_INCREMENT COMMENT '编号',
    `code`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '编码',
    `status`        varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '状态',
    `customer_id`   bigint(20)                                                   NULL     DEFAULT NULL COMMENT '客户编号',
    `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '客户名称',
    `follow_date`   datetime                                                     NULL     DEFAULT NULL COMMENT '跟进时间',
    `title`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '标题',
    `content`       longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci    NULL COMMENT '跟进内容',
    `charge_id`     bigint(20)                                                   NULL     DEFAULT NULL COMMENT '负责人编号',
    `charge_name`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '负责人',
    `remark`        text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci        NULL COMMENT '备注',
    `metadata`      json                                                         NULL COMMENT '拓展元数据',
    `tenant_id`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '租户id',
    `version`       bigint(20) UNSIGNED                                          NULL     DEFAULT 0 COMMENT '乐观锁版本号',
    `del_flag`      char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NOT NULL DEFAULT '0' COMMENT '删除标记: 0-正常;2-删除',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '创建人',
    `create_time`   datetime                                                     NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '更新人',
    `update_time`   datetime                                                     NULL     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `code` (`code`) USING BTREE,
    INDEX `idx_code` (`code`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '客户跟进表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cy_customer_follow
-- ----------------------------

-- ----------------------------
-- Table structure for cy_customer_refund
-- ----------------------------
DROP TABLE IF EXISTS `cy_customer_refund`;
CREATE TABLE `cy_customer_refund`
(
    `id`            bigint(20) UNSIGNED                                          NOT NULL AUTO_INCREMENT COMMENT '编号',
    `code`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '编码',
    `customer_id`   bigint(20)                                                   NULL     DEFAULT NULL COMMENT '客户编号',
    `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '客户名称',
    `refund_date`   datetime                                                     NULL     DEFAULT NULL COMMENT '售后时间',
    `title`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '标题',
    `content`       longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci    NULL COMMENT '售后内容',
    `charge_id`     bigint(20)                                                   NULL     DEFAULT NULL COMMENT '负责人编号',
    `charge_name`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '负责人',
    `status`        varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '状态',
    `remark`        text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci        NULL COMMENT '备注',
    `metadata`      json                                                         NULL COMMENT '拓展元数据',
    `tenant_id`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '租户id',
    `version`       bigint(20) UNSIGNED                                          NULL     DEFAULT 0 COMMENT '乐观锁版本号',
    `del_flag`      char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NOT NULL DEFAULT '0' COMMENT '删除标记: 0-正常;2-删除',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '创建人',
    `create_time`   datetime                                                     NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '更新人',
    `update_time`   datetime                                                     NULL     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `code` (`code`) USING BTREE,
    INDEX `idx_code` (`code`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '客户回访表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cy_customer_refund
-- ----------------------------

-- ----------------------------
-- Table structure for cy_order
-- ----------------------------
DROP TABLE IF EXISTS `cy_order`;
CREATE TABLE `cy_order`
(
    `id`                  bigint(20) UNSIGNED                                           NOT NULL AUTO_INCREMENT COMMENT '编号',
    `code`                varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '编码',
    `type`                varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '订单类型',
    `serial_number`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '单号',
    `customer_id`         bigint(20)                                                    NULL     DEFAULT NULL COMMENT '客户编号',
    `customer_name`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '客户',
    `phone`               varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '电话',
    `address`             varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '地址',
    `business_id`         bigint(20)                                                    NULL     DEFAULT NULL COMMENT '业务员编号',
    `business_name`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '业务员',
    `order_people`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '下单人',
    `order_date`          datetime                                                      NULL     DEFAULT NULL COMMENT '下单日期',
    `delivery_date`       datetime                                                      NULL     DEFAULT NULL COMMENT '出货日期',
    `install_date`        datetime                                                      NULL     DEFAULT NULL COMMENT '安装日期',
    `payment_certificate` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL COMMENT '付款凭证',
    `trans_fee`           double                                                        NULL     DEFAULT 0 COMMENT '运费',
    `install_fee`         double                                                        NULL     DEFAULT 0 COMMENT '安装费',
    `tax`                 double                                                        NULL     DEFAULT 0 COMMENT '税金',
    `extra_fee`           double                                                        NULL     DEFAULT 0 COMMENT '其他费用',
    `profit`              double                                                        NULL     DEFAULT 0 COMMENT '利润',
    `total_amount`        double                                                        NULL     DEFAULT 0 COMMENT '合同总价',
    `refund`              varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '回单',
    `delivery_method`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '出货方式',
    `weight`              double                                                        NULL     DEFAULT 0 COMMENT '重量',
    `volume`              double                                                        NULL     DEFAULT 0 COMMENT '体积',
    `shelves_type`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '货架类型',
    `status`              varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '订单状态',
    `remark`              text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci         NULL COMMENT '备注',
    `metadata`            json                                                          NULL COMMENT '拓展元数据',
    `tenant_id`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '租户id',
    `version`             bigint(20) UNSIGNED                                           NULL     DEFAULT 0 COMMENT '乐观锁版本号',
    `del_flag`            char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      NOT NULL DEFAULT '0' COMMENT '删除标记: 0-正常;2-删除',
    `create_by`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建人',
    `create_time`         datetime                                                      NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新人',
    `update_time`         datetime                                                      NULL     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `code` (`code`) USING BTREE,
    INDEX `idx_code` (`code`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '订单表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cy_order
-- ----------------------------

-- ----------------------------
-- Table structure for cy_order_product
-- ----------------------------
DROP TABLE IF EXISTS `cy_order_product`;
CREATE TABLE `cy_order_product`
(
    `id`           bigint(20) UNSIGNED                                            NOT NULL AUTO_INCREMENT COMMENT '编号',
    `code`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '编码',
    `order_id`     bigint(20)                                                     NOT NULL COMMENT '订单编号',
    `product_id`   bigint(20)                                                     NOT NULL COMMENT '产品编号',
    `spec_modal`   varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '规格模版',
    `product_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL DEFAULT '' COMMENT '产品名称',
    `name`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL DEFAULT '' COMMENT '名称',
    `settle`       varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '配置',
    `price`        double                                                         NULL     DEFAULT 0 COMMENT '价格',
    `unit_weight`  double                                                         NULL     DEFAULT 0 COMMENT '单重',
    `count`        double                                                         NULL     DEFAULT 0 COMMENT '数量',
    `weight`       double                                                         NULL     DEFAULT 0 COMMENT '重量',
    `volume`       double                                                         NULL     DEFAULT 0 COMMENT '体积',
    `total_amount` double                                                         NULL     DEFAULT 0 COMMENT '总价',
    `status`       varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '状态',
    `remark`       text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci          NULL COMMENT '备注',
    `metadata`     json                                                           NULL COMMENT '拓展元数据',
    `tenant_id`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '租户id',
    `version`      bigint(20) UNSIGNED                                            NULL     DEFAULT 0 COMMENT '乐观锁版本号',
    `del_flag`     char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci       NOT NULL DEFAULT '0' COMMENT '删除标记: 0-正常;2-删除',
    `create_by`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '创建人',
    `create_time`  datetime                                                       NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '更新人',
    `update_time`  datetime                                                       NULL     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `code` (`code`) USING BTREE,
    INDEX `idx_code` (`code`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '订单产品表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cy_order_product
-- ----------------------------

-- ----------------------------
-- Table structure for cy_product
-- ----------------------------
DROP TABLE IF EXISTS `cy_product`;
CREATE TABLE `cy_product`
(
    `id`                bigint(20) UNSIGNED                                            NOT NULL AUTO_INCREMENT COMMENT '编号',
    `code`              varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '编码',
    `name`              varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL DEFAULT '' COMMENT '名称',
    `spec_modal`        varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '规格模版',
    `operation_formula` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '运算公式',
    `status`            varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '状态',
    `remark`            text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci          NULL COMMENT '备注',
    `metadata`          json                                                           NULL COMMENT '拓展元数据',
    `tenant_id`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '租户id',
    `version`           bigint(20) UNSIGNED                                            NULL     DEFAULT 0 COMMENT '乐观锁版本号',
    `del_flag`          char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci       NOT NULL DEFAULT '0' COMMENT '删除标记: 0-正常;2-删除',
    `create_by`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '创建人',
    `create_time`       datetime                                                       NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '更新人',
    `update_time`       datetime                                                       NULL     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `code` (`code`) USING BTREE,
    INDEX `idx_code` (`code`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 3
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '产品表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cy_product
-- ----------------------------
INSERT INTO `cy_product`
VALUES (1, NULL, '单立柱  合抱立柱',
        '[\"钢材比重\",\"开料尺寸\",\"材料厚度(mm)\",\"立柱高度(mm)\",\"价位(元)\",\"底脚价格(元)\",\"价格(元)\",\"单重(kg)\"]',
        '[{\"name\":\"价格(元)\",\"expression\":\"(钢材比重 * 开料尺寸 * 材料厚度(mm) * 立柱高度(mm)) / 1000000000 * 价位(元) + (底脚价格)\",\"description\":\"计算价格\"}]',
        '', NULL, NULL, NULL, 6, '0', 'admin', '2025-03-14 17:53:37', 'admin', '2025-03-14 18:29:23');
INSERT INTO `cy_product`
VALUES (2, NULL, '立柱片',
        '[\"钢材比重\",\"立柱片宽度(mm)\",\"立柱片高度(mm)\",\"材料厚度(mm)\",\"横撑数量\",\"斜撑数量\",\"价位(元)\",\"副横杆数量\",\"副横杆宽度\",\"副横杆高度\",\"立柱片数量\",\"总价\"]',
        '', '', NULL, NULL, NULL, 0, '0', 'admin', '2025-03-14 18:05:06', 'admin', '2025-03-14 18:05:06');

-- ----------------------------
-- Table structure for cy_product_spec
-- ----------------------------
DROP TABLE IF EXISTS `cy_product_spec`;
CREATE TABLE `cy_product_spec`
(
    `id`           bigint(20) UNSIGNED                                            NOT NULL AUTO_INCREMENT COMMENT '编号',
    `code`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '编码',
    `product_id`   bigint(20)                                                     NOT NULL COMMENT '产品编号',
    `product_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL DEFAULT '' COMMENT '产品名称',
    `name`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL DEFAULT '' COMMENT '名称',
    `settle`       varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '配置',
    `price`        double                                                         NULL     DEFAULT 0 COMMENT '价格',
    `unit_weight`  double                                                         NULL     DEFAULT 0 COMMENT '单重',
    `status`       varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '状态',
    `remark`       text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci          NULL COMMENT '备注',
    `metadata`     json                                                           NULL COMMENT '拓展元数据',
    `tenant_id`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT NULL COMMENT '租户id',
    `version`      bigint(20) UNSIGNED                                            NULL     DEFAULT 0 COMMENT '乐观锁版本号',
    `del_flag`     char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci       NOT NULL DEFAULT '0' COMMENT '删除标记: 0-正常;2-删除',
    `create_by`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '创建人',
    `create_time`  datetime                                                       NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '更新人',
    `update_time`  datetime                                                       NULL     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `code` (`code`) USING BTREE,
    INDEX `idx_code` (`code`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 4
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '产品规格表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cy_product_spec
-- ----------------------------
INSERT INTO `cy_product_spec`
VALUES (1, NULL, 1, '单立柱  合抱立柱', '90*70',
        '{\"钢材比重\":\"7.85\",\"开料尺寸\":\"245\",\"材料厚度(mm)\":\"1.5\",\"立柱高度(mm)\":\"3225\",\"价位(元)\":\"5200\",\"底脚价格(元)\":\"3\"}',
        51.38, 9.7, NULL, '', NULL, NULL, NULL, '0', 'admin', '2025-03-14 17:53:37', 'admin', '2025-03-14 18:29:23');
INSERT INTO `cy_product_spec`
VALUES (2, NULL, 1, '单立柱  合抱立柱', '90*140',
        '{\"钢材比重\":\"7.85\",\"开料尺寸\":\"245\",\"材料厚度(mm)\":\"2\",\"立柱高度(mm)\":\"3500\",\"价位(元)\":\"5200\",\"底脚价格(元)\":\"7.5\"}',
        147.51, 27.78, NULL, '', NULL, NULL, NULL, '0', 'admin', '2025-03-14 17:53:37', 'admin', '2025-03-14 18:29:23');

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
  AUTO_INCREMENT = 17
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of gen_table
-- ----------------------------
INSERT INTO `gen_table`
VALUES (9, 'cy_customer', '客户表', NULL, NULL, 'Customer', 'crud', 'element-ui', 'com.ruoyi.doc', 'doc', 'customer',
        '客户管理', 'hongru.super@gmail.com', '0', '/', '{\"parentMenuId\":2000}', 'admin', '2025-03-14 17:32:22', '',
        '2025-03-14 17:34:56', NULL);
INSERT INTO `gen_table`
VALUES (10, 'cy_customer_after', '客户售后表', NULL, NULL, 'CustomerAfter', 'crud', 'element-ui', 'com.ruoyi.doc',
        'doc', 'customer_after', '客户售后', 'hongru.super@gmail.com', '0', '/', '{\"parentMenuId\":2000}', 'admin',
        '2025-03-14 17:32:24', '', '2025-03-14 17:37:30', NULL);
INSERT INTO `gen_table`
VALUES (11, 'cy_customer_follow', '客户跟进表', NULL, NULL, 'CustomerFollow', 'crud', 'element-ui', 'com.ruoyi.doc',
        'doc', 'customer_follow', '客户跟进', 'hongru.super@gmail.com', '0', '/', '{\"parentMenuId\":2000}', 'admin',
        '2025-03-14 17:32:26', '', '2025-03-14 17:37:06', NULL);
INSERT INTO `gen_table`
VALUES (12, 'cy_customer_refund', '客户回访表', NULL, NULL, 'CustomerRefund', 'crud', 'element-ui', 'com.ruoyi.doc',
        'doc', 'customer_refund', '客户回访', 'hongru.super@gmail.com', '0', '/', '{\"parentMenuId\":2000}', 'admin',
        '2025-03-14 17:32:28', '', '2025-03-14 17:36:40', NULL);
INSERT INTO `gen_table`
VALUES (13, 'cy_order', '订单表', NULL, NULL, 'Order', 'crud', 'element-ui', 'com.ruoyi.order', 'order', 'order',
        '订单管理', 'hongru.super@gmail.com', '0', '/', '{\"parentMenuId\":2001}', 'admin', '2025-03-14 17:32:30', '',
        '2025-03-14 17:38:37', NULL);
INSERT INTO `gen_table`
VALUES (14, 'cy_order_product', '订单产品表', NULL, NULL, 'OrderProduct', 'crud', 'element-ui', 'com.ruoyi.order',
        'order', 'order_product', '订单产品', 'hongru.super@gmail.com', '0', '/', '{\"parentMenuId\":2001}', 'admin',
        '2025-03-14 17:32:33', '', '2025-03-14 17:38:11', NULL);
INSERT INTO `gen_table`
VALUES (15, 'cy_product', '产品表', 'cy_product_spec', 'product_id', 'Product', 'sub', 'element-ui', 'com.ruoyi.doc',
        'doc', 'product', '产品管理', 'hongru.super@gmail.com', '0', '/', '{\"parentMenuId\":2000}', 'admin',
        '2025-03-14 17:32:35', '', '2025-03-14 17:36:12', NULL);
INSERT INTO `gen_table`
VALUES (16, 'cy_product_spec', '产品规格表', NULL, NULL, 'ProductSpec', 'crud', 'element-ui', 'com.ruoyi.doc', 'doc',
        'product_spec', '产品规格管理', 'hongru.super@gmail.com', '0', '/', '{\"parentMenuId\":2000}', 'admin',
        '2025-03-14 17:32:37', '', '2025-03-14 17:35:39', NULL);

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
  AUTO_INCREMENT = 343
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表字段'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------
INSERT INTO `gen_table_column`
VALUES (172, 9, 'id', '编号', 'bigint(20) unsigned', 'Long', 'id', '1', '1', '0', NULL, NULL, NULL, NULL, 'EQ', 'input',
        '', 1, 'admin', '2025-03-14 17:32:23', '', '2025-03-14 17:34:56');
INSERT INTO `gen_table_column`
VALUES (173, 9, 'code', '编码', 'varchar(64)', 'String', 'code', '0', '0', '0', '1', NULL, '1', '1', 'EQ', 'input', '',
        2, 'admin', '2025-03-14 17:32:23', '', '2025-03-14 17:34:56');
INSERT INTO `gen_table_column`
VALUES (174, 9, 'name', '名称', 'varchar(64)', 'String', 'name', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '',
        3, 'admin', '2025-03-14 17:32:23', '', '2025-03-14 17:34:56');
INSERT INTO `gen_table_column`
VALUES (175, 9, 'phone', '电话', 'varchar(64)', 'String', 'phone', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        4, 'admin', '2025-03-14 17:32:23', '', '2025-03-14 17:34:56');
INSERT INTO `gen_table_column`
VALUES (176, 9, 'address', '地址', 'varchar(512)', 'String', 'address', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'textarea', '', 5, 'admin', '2025-03-14 17:32:23', '', '2025-03-14 17:34:56');
INSERT INTO `gen_table_column`
VALUES (177, 9, 'product_id', '咨询产品编号', 'bigint(20)', 'Long', 'productId', '0', '0', '0', '1', '1', '1', '1',
        'EQ', 'input', '', 6, 'admin', '2025-03-14 17:32:23', '', '2025-03-14 17:34:57');
INSERT INTO `gen_table_column`
VALUES (178, 9, 'product_name', '咨询产品', 'varchar(64)', 'String', 'productName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 7, 'admin', '2025-03-14 17:32:23', '', '2025-03-14 17:34:57');
INSERT INTO `gen_table_column`
VALUES (179, 9, 'store_name', '店铺', 'varchar(64)', 'String', 'storeName', '0', '0', '0', '1', '1', '1', '1', 'LIKE',
        'input', '', 8, 'admin', '2025-03-14 17:32:23', '', '2025-03-14 17:34:57');
INSERT INTO `gen_table_column`
VALUES (180, 9, 'wang_name', '旺旺', 'varchar(64)', 'String', 'wangName', '0', '0', '0', '1', '1', '1', '1', 'LIKE',
        'input', '', 9, 'admin', '2025-03-14 17:32:23', '', '2025-03-14 17:34:57');
INSERT INTO `gen_table_column`
VALUES (181, 9, 'order_no', '单号', 'varchar(64)', 'String', 'orderNo', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 10, 'admin', '2025-03-14 17:32:23', '', '2025-03-14 17:34:57');
INSERT INTO `gen_table_column`
VALUES (182, 9, 'deal_status', '交易状态', 'varchar(64)', 'String', 'dealStatus', '0', '0', '0', '1', '1', '1', '1',
        'EQ', 'radio', '', 11, 'admin', '2025-03-14 17:32:23', '', '2025-03-14 17:34:57');
INSERT INTO `gen_table_column`
VALUES (183, 9, 'status', '状态', 'varchar(32)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio',
        '', 12, 'admin', '2025-03-14 17:32:24', '', '2025-03-14 17:34:57');
INSERT INTO `gen_table_column`
VALUES (184, 9, 'remark', '备注', 'text', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', 'editor', '',
        13, 'admin', '2025-03-14 17:32:24', '', '2025-03-14 17:34:57');
INSERT INTO `gen_table_column`
VALUES (185, 9, 'metadata', '拓展元数据', 'json', 'String', 'metadata', '0', '0', '0', '0', '0', NULL, NULL, 'EQ',
        'textarea', '', 14, 'admin', '2025-03-14 17:32:24', '', '2025-03-14 17:34:57');
INSERT INTO `gen_table_column`
VALUES (186, 9, 'tenant_id', '租户id', 'varchar(64)', 'String', 'tenantId', '0', '0', '0', NULL, NULL, NULL, NULL, 'EQ',
        'input', '', 15, 'admin', '2025-03-14 17:32:24', '', '2025-03-14 17:34:57');
INSERT INTO `gen_table_column`
VALUES (187, 9, 'version', '乐观锁版本号', 'bigint(20) unsigned', 'Long', 'version', '0', '0', '0', NULL, NULL, NULL,
        NULL, 'EQ', 'input', '', 16, 'admin', '2025-03-14 17:32:24', '', '2025-03-14 17:34:58');
INSERT INTO `gen_table_column`
VALUES (188, 9, 'del_flag', '删除标记: 0-正常;2-删除', 'char(1)', 'String', 'delFlag', '0', '0', '1', NULL, NULL, NULL,
        NULL, 'EQ', 'input', '', 17, 'admin', '2025-03-14 17:32:24', '', '2025-03-14 17:34:58');
INSERT INTO `gen_table_column`
VALUES (189, 9, 'create_by', '创建人', 'varchar(64)', 'String', 'createBy', '0', '0', '0', NULL, NULL, NULL, NULL, 'EQ',
        'input', '', 18, 'admin', '2025-03-14 17:32:24', '', '2025-03-14 17:34:58');
INSERT INTO `gen_table_column`
VALUES (190, 9, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', NULL, NULL, NULL, NULL,
        'BETWEEN', 'datetime', '', 19, 'admin', '2025-03-14 17:32:24', '', '2025-03-14 17:34:58');
INSERT INTO `gen_table_column`
VALUES (191, 9, 'update_by', '更新人', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', NULL, NULL, NULL, NULL, 'EQ',
        'input', '', 20, 'admin', '2025-03-14 17:32:24', '', '2025-03-14 17:34:58');
INSERT INTO `gen_table_column`
VALUES (192, 9, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', NULL, NULL, NULL, NULL,
        'BETWEEN', 'datetime', '', 21, 'admin', '2025-03-14 17:32:24', '', '2025-03-14 17:34:58');
INSERT INTO `gen_table_column`
VALUES (193, 10, 'id', '编号', 'bigint(20) unsigned', 'Long', 'id', '1', '1', '0', NULL, NULL, NULL, NULL, 'EQ',
        'input', '', 1, 'admin', '2025-03-14 17:32:25', '', '2025-03-14 17:37:30');
INSERT INTO `gen_table_column`
VALUES (194, 10, 'code', '编码', 'varchar(64)', 'String', 'code', '0', '0', '0', '1', NULL, '1', '1', 'EQ', 'input', '',
        2, 'admin', '2025-03-14 17:32:25', '', '2025-03-14 17:37:30');
INSERT INTO `gen_table_column`
VALUES (195, 10, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2025-03-14 17:32:25', '', '2025-03-14 17:37:30');
INSERT INTO `gen_table_column`
VALUES (196, 10, 'customer_name', '客户名称', 'varchar(64)', 'String', 'customerName', '0', '0', '0', '1', '1', '1',
        '1', 'LIKE', 'input', '', 4, 'admin', '2025-03-14 17:32:25', '', '2025-03-14 17:37:30');
INSERT INTO `gen_table_column`
VALUES (197, 10, 'after_date', '售后时间', 'datetime', 'Date', 'afterDate', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'datetime', '', 5, 'admin', '2025-03-14 17:32:25', '', '2025-03-14 17:37:30');
INSERT INTO `gen_table_column`
VALUES (198, 10, 'title', '标题', 'varchar(64)', 'String', 'title', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 6, 'admin', '2025-03-14 17:32:25', '', '2025-03-14 17:37:30');
INSERT INTO `gen_table_column`
VALUES (199, 10, 'content', '售后内容', 'longtext', 'String', 'content', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'editor', '', 7, 'admin', '2025-03-14 17:32:25', '', '2025-03-14 17:37:30');
INSERT INTO `gen_table_column`
VALUES (200, 10, 'charge_id', '负责人编号', 'bigint(20)', 'Long', 'chargeId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 8, 'admin', '2025-03-14 17:32:25', '', '2025-03-14 17:37:30');
INSERT INTO `gen_table_column`
VALUES (201, 10, 'charge_name', '负责人', 'varchar(64)', 'String', 'chargeName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 9, 'admin', '2025-03-14 17:32:25', '', '2025-03-14 17:37:30');
INSERT INTO `gen_table_column`
VALUES (202, 10, 'status', '状态', 'varchar(32)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio',
        '', 10, 'admin', '2025-03-14 17:32:25', '', '2025-03-14 17:37:30');
INSERT INTO `gen_table_column`
VALUES (203, 10, 'remark', '备注', 'text', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', 'editor', '',
        11, 'admin', '2025-03-14 17:32:25', '', '2025-03-14 17:37:30');
INSERT INTO `gen_table_column`
VALUES (204, 10, 'metadata', '拓展元数据', 'json', 'String', 'metadata', '0', '0', '0', '0', '0', NULL, NULL, 'EQ',
        'textarea', '', 12, 'admin', '2025-03-14 17:32:25', '', '2025-03-14 17:37:31');
INSERT INTO `gen_table_column`
VALUES (205, 10, 'tenant_id', '租户id', 'varchar(64)', 'String', 'tenantId', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 13, 'admin', '2025-03-14 17:32:26', '', '2025-03-14 17:37:31');
INSERT INTO `gen_table_column`
VALUES (206, 10, 'version', '乐观锁版本号', 'bigint(20) unsigned', 'Long', 'version', '0', '0', '0', NULL, NULL, NULL,
        NULL, 'EQ', 'input', '', 14, 'admin', '2025-03-14 17:32:26', '', '2025-03-14 17:37:31');
INSERT INTO `gen_table_column`
VALUES (207, 10, 'del_flag', '删除标记: 0-正常;2-删除', 'char(1)', 'String', 'delFlag', '0', '0', '1', NULL, NULL, NULL,
        NULL, 'EQ', 'input', '', 15, 'admin', '2025-03-14 17:32:26', '', '2025-03-14 17:37:31');
INSERT INTO `gen_table_column`
VALUES (208, 10, 'create_by', '创建人', 'varchar(64)', 'String', 'createBy', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 16, 'admin', '2025-03-14 17:32:26', '', '2025-03-14 17:37:31');
INSERT INTO `gen_table_column`
VALUES (209, 10, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', NULL, NULL, NULL, NULL,
        'BETWEEN', 'datetime', '', 17, 'admin', '2025-03-14 17:32:26', '', '2025-03-14 17:37:31');
INSERT INTO `gen_table_column`
VALUES (210, 10, 'update_by', '更新人', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 18, 'admin', '2025-03-14 17:32:26', '', '2025-03-14 17:37:31');
INSERT INTO `gen_table_column`
VALUES (211, 10, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', NULL, NULL, NULL, NULL,
        'BETWEEN', 'datetime', '', 19, 'admin', '2025-03-14 17:32:26', '', '2025-03-14 17:37:31');
INSERT INTO `gen_table_column`
VALUES (212, 11, 'id', '编号', 'bigint(20) unsigned', 'Long', 'id', '1', '1', '0', NULL, NULL, NULL, NULL, 'EQ',
        'input', '', 1, 'admin', '2025-03-14 17:32:26', '', '2025-03-14 17:37:06');
INSERT INTO `gen_table_column`
VALUES (213, 11, 'code', '编码', 'varchar(64)', 'String', 'code', '0', '0', '0', '1', NULL, '1', '1', 'EQ', 'input', '',
        2, 'admin', '2025-03-14 17:32:26', '', '2025-03-14 17:37:06');
INSERT INTO `gen_table_column`
VALUES (214, 11, 'status', '状态', 'varchar(32)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio',
        '', 3, 'admin', '2025-03-14 17:32:26', '', '2025-03-14 17:37:07');
INSERT INTO `gen_table_column`
VALUES (215, 11, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 4, 'admin', '2025-03-14 17:32:27', '', '2025-03-14 17:37:07');
INSERT INTO `gen_table_column`
VALUES (216, 11, 'customer_name', '客户名称', 'varchar(64)', 'String', 'customerName', '0', '0', '0', '1', '1', '1',
        '1', 'LIKE', 'input', '', 5, 'admin', '2025-03-14 17:32:27', '', '2025-03-14 17:37:07');
INSERT INTO `gen_table_column`
VALUES (217, 11, 'follow_date', '跟进时间', 'datetime', 'Date', 'followDate', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'datetime', '', 6, 'admin', '2025-03-14 17:32:27', '', '2025-03-14 17:37:07');
INSERT INTO `gen_table_column`
VALUES (218, 11, 'title', '标题', 'varchar(64)', 'String', 'title', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 7, 'admin', '2025-03-14 17:32:27', '', '2025-03-14 17:37:07');
INSERT INTO `gen_table_column`
VALUES (219, 11, 'content', '跟进内容', 'longtext', 'String', 'content', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'editor', '', 8, 'admin', '2025-03-14 17:32:27', '', '2025-03-14 17:37:07');
INSERT INTO `gen_table_column`
VALUES (220, 11, 'charge_id', '负责人编号', 'bigint(20)', 'Long', 'chargeId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 9, 'admin', '2025-03-14 17:32:27', '', '2025-03-14 17:37:07');
INSERT INTO `gen_table_column`
VALUES (221, 11, 'charge_name', '负责人', 'varchar(64)', 'String', 'chargeName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 10, 'admin', '2025-03-14 17:32:27', '', '2025-03-14 17:37:07');
INSERT INTO `gen_table_column`
VALUES (222, 11, 'remark', '备注', 'text', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', 'editor', '',
        11, 'admin', '2025-03-14 17:32:27', '', '2025-03-14 17:37:07');
INSERT INTO `gen_table_column`
VALUES (223, 11, 'metadata', '拓展元数据', 'json', 'String', 'metadata', '0', '0', '0', '0', '0', NULL, NULL, 'EQ',
        'textarea', '', 12, 'admin', '2025-03-14 17:32:27', '', '2025-03-14 17:37:07');
INSERT INTO `gen_table_column`
VALUES (224, 11, 'tenant_id', '租户id', 'varchar(64)', 'String', 'tenantId', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 13, 'admin', '2025-03-14 17:32:27', '', '2025-03-14 17:37:07');
INSERT INTO `gen_table_column`
VALUES (225, 11, 'version', '乐观锁版本号', 'bigint(20) unsigned', 'Long', 'version', '0', '0', '0', NULL, NULL, NULL,
        NULL, 'EQ', 'input', '', 14, 'admin', '2025-03-14 17:32:27', '', '2025-03-14 17:37:08');
INSERT INTO `gen_table_column`
VALUES (226, 11, 'del_flag', '删除标记: 0-正常;2-删除', 'char(1)', 'String', 'delFlag', '0', '0', '1', NULL, NULL, NULL,
        NULL, 'EQ', 'input', '', 15, 'admin', '2025-03-14 17:32:28', '', '2025-03-14 17:37:08');
INSERT INTO `gen_table_column`
VALUES (227, 11, 'create_by', '创建人', 'varchar(64)', 'String', 'createBy', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 16, 'admin', '2025-03-14 17:32:28', '', '2025-03-14 17:37:08');
INSERT INTO `gen_table_column`
VALUES (228, 11, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', NULL, NULL, NULL, NULL,
        'BETWEEN', 'datetime', '', 17, 'admin', '2025-03-14 17:32:28', '', '2025-03-14 17:37:08');
INSERT INTO `gen_table_column`
VALUES (229, 11, 'update_by', '更新人', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 18, 'admin', '2025-03-14 17:32:28', '', '2025-03-14 17:37:08');
INSERT INTO `gen_table_column`
VALUES (230, 11, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', NULL, NULL, NULL, NULL,
        'BETWEEN', 'datetime', '', 19, 'admin', '2025-03-14 17:32:28', '', '2025-03-14 17:37:08');
INSERT INTO `gen_table_column`
VALUES (231, 12, 'id', '编号', 'bigint(20) unsigned', 'Long', 'id', '1', '1', '0', NULL, NULL, NULL, NULL, 'EQ',
        'input', '', 1, 'admin', '2025-03-14 17:32:28', '', '2025-03-14 17:36:41');
INSERT INTO `gen_table_column`
VALUES (232, 12, 'code', '编码', 'varchar(64)', 'String', 'code', '0', '0', '0', '1', NULL, '1', '1', 'EQ', 'input', '',
        2, 'admin', '2025-03-14 17:32:28', '', '2025-03-14 17:36:41');
INSERT INTO `gen_table_column`
VALUES (233, 12, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2025-03-14 17:32:28', '', '2025-03-14 17:36:41');
INSERT INTO `gen_table_column`
VALUES (234, 12, 'customer_name', '客户名称', 'varchar(64)', 'String', 'customerName', '0', '0', '0', '1', '1', '1',
        '1', 'LIKE', 'input', '', 4, 'admin', '2025-03-14 17:32:28', '', '2025-03-14 17:36:41');
INSERT INTO `gen_table_column`
VALUES (235, 12, 'refund_date', '售后时间', 'datetime', 'Date', 'refundDate', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'datetime', '', 5, 'admin', '2025-03-14 17:32:28', '', '2025-03-14 17:36:41');
INSERT INTO `gen_table_column`
VALUES (236, 12, 'title', '标题', 'varchar(64)', 'String', 'title', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 6, 'admin', '2025-03-14 17:32:29', '', '2025-03-14 17:36:41');
INSERT INTO `gen_table_column`
VALUES (237, 12, 'content', '售后内容', 'longtext', 'String', 'content', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'editor', '', 7, 'admin', '2025-03-14 17:32:29', '', '2025-03-14 17:36:41');
INSERT INTO `gen_table_column`
VALUES (238, 12, 'charge_id', '负责人编号', 'bigint(20)', 'Long', 'chargeId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 8, 'admin', '2025-03-14 17:32:29', '', '2025-03-14 17:36:41');
INSERT INTO `gen_table_column`
VALUES (239, 12, 'charge_name', '负责人', 'varchar(64)', 'String', 'chargeName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 9, 'admin', '2025-03-14 17:32:29', '', '2025-03-14 17:36:41');
INSERT INTO `gen_table_column`
VALUES (240, 12, 'status', '状态', 'varchar(32)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio',
        '', 10, 'admin', '2025-03-14 17:32:29', '', '2025-03-14 17:36:41');
INSERT INTO `gen_table_column`
VALUES (241, 12, 'remark', '备注', 'text', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', 'editor', '',
        11, 'admin', '2025-03-14 17:32:29', '', '2025-03-14 17:36:41');
INSERT INTO `gen_table_column`
VALUES (242, 12, 'metadata', '拓展元数据', 'json', 'String', 'metadata', '0', '0', '0', '0', '0', NULL, NULL, 'EQ',
        'textarea', '', 12, 'admin', '2025-03-14 17:32:29', '', '2025-03-14 17:36:41');
INSERT INTO `gen_table_column`
VALUES (243, 12, 'tenant_id', '租户id', 'varchar(64)', 'String', 'tenantId', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 13, 'admin', '2025-03-14 17:32:29', '', '2025-03-14 17:36:41');
INSERT INTO `gen_table_column`
VALUES (244, 12, 'version', '乐观锁版本号', 'bigint(20) unsigned', 'Long', 'version', '0', '0', '0', NULL, NULL, NULL,
        NULL, 'EQ', 'input', '', 14, 'admin', '2025-03-14 17:32:29', '', '2025-03-14 17:36:42');
INSERT INTO `gen_table_column`
VALUES (245, 12, 'del_flag', '删除标记: 0-正常;2-删除', 'char(1)', 'String', 'delFlag', '0', '0', '1', NULL, NULL, NULL,
        NULL, 'EQ', 'input', '', 15, 'admin', '2025-03-14 17:32:29', '', '2025-03-14 17:36:42');
INSERT INTO `gen_table_column`
VALUES (246, 12, 'create_by', '创建人', 'varchar(64)', 'String', 'createBy', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 16, 'admin', '2025-03-14 17:32:29', '', '2025-03-14 17:36:42');
INSERT INTO `gen_table_column`
VALUES (247, 12, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', NULL, NULL, NULL, NULL,
        'BETWEEN', 'datetime', '', 17, 'admin', '2025-03-14 17:32:29', '', '2025-03-14 17:36:42');
INSERT INTO `gen_table_column`
VALUES (248, 12, 'update_by', '更新人', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 18, 'admin', '2025-03-14 17:32:30', '', '2025-03-14 17:36:42');
INSERT INTO `gen_table_column`
VALUES (249, 12, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', NULL, NULL, NULL, NULL,
        'BETWEEN', 'datetime', '', 19, 'admin', '2025-03-14 17:32:30', '', '2025-03-14 17:36:42');
INSERT INTO `gen_table_column`
VALUES (250, 13, 'id', '编号', 'bigint(20) unsigned', 'Long', 'id', '1', '1', '0', NULL, NULL, NULL, NULL, 'EQ',
        'input', '', 1, 'admin', '2025-03-14 17:32:30', '', '2025-03-14 17:38:37');
INSERT INTO `gen_table_column`
VALUES (251, 13, 'code', '编码', 'varchar(64)', 'String', 'code', '0', '0', '0', '1', NULL, '1', '1', 'EQ', 'input', '',
        2, 'admin', '2025-03-14 17:32:30', '', '2025-03-14 17:38:37');
INSERT INTO `gen_table_column`
VALUES (252, 13, 'type', '订单类型', 'varchar(64)', 'String', 'type', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select',
        '', 3, 'admin', '2025-03-14 17:32:30', '', '2025-03-14 17:38:37');
INSERT INTO `gen_table_column`
VALUES (253, 13, 'serial_number', '单号', 'varchar(64)', 'String', 'serialNumber', '0', '0', '0', '1', '1', '1', '1',
        'EQ', 'input', '', 4, 'admin', '2025-03-14 17:32:30', '', '2025-03-14 17:38:37');
INSERT INTO `gen_table_column`
VALUES (254, 13, 'customer_id', '客户编号', 'bigint(20)', 'Long', 'customerId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 5, 'admin', '2025-03-14 17:32:30', '', '2025-03-14 17:38:37');
INSERT INTO `gen_table_column`
VALUES (255, 13, 'customer_name', '客户', 'varchar(64)', 'String', 'customerName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 6, 'admin', '2025-03-14 17:32:30', '', '2025-03-14 17:38:37');
INSERT INTO `gen_table_column`
VALUES (256, 13, 'phone', '电话', 'varchar(64)', 'String', 'phone', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 7, 'admin', '2025-03-14 17:32:30', '', '2025-03-14 17:38:37');
INSERT INTO `gen_table_column`
VALUES (257, 13, 'address', '地址', 'varchar(256)', 'String', 'address', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 8, 'admin', '2025-03-14 17:32:30', '', '2025-03-14 17:38:37');
INSERT INTO `gen_table_column`
VALUES (258, 13, 'business_id', '业务员编号', 'bigint(20)', 'Long', 'businessId', '0', '0', '0', '1', '1', '1', '1',
        'EQ', 'input', '', 9, 'admin', '2025-03-14 17:32:31', '', '2025-03-14 17:38:37');
INSERT INTO `gen_table_column`
VALUES (259, 13, 'business_name', '业务员', 'varchar(64)', 'String', 'businessName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 10, 'admin', '2025-03-14 17:32:31', '', '2025-03-14 17:38:37');
INSERT INTO `gen_table_column`
VALUES (260, 13, 'order_people', '下单人', 'varchar(64)', 'String', 'orderPeople', '0', '0', '0', '1', '1', '1', '1',
        'EQ', 'input', '', 11, 'admin', '2025-03-14 17:32:31', '', '2025-03-14 17:38:38');
INSERT INTO `gen_table_column`
VALUES (261, 13, 'order_date', '下单日期', 'datetime', 'Date', 'orderDate', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'datetime', '', 12, 'admin', '2025-03-14 17:32:31', '', '2025-03-14 17:38:38');
INSERT INTO `gen_table_column`
VALUES (262, 13, 'delivery_date', '出货日期', 'datetime', 'Date', 'deliveryDate', '0', '0', '0', '1', '1', '1', '1',
        'EQ', 'datetime', '', 13, 'admin', '2025-03-14 17:32:31', '', '2025-03-14 17:38:38');
INSERT INTO `gen_table_column`
VALUES (263, 13, 'install_date', '安装日期', 'datetime', 'Date', 'installDate', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'datetime', '', 14, 'admin', '2025-03-14 17:32:31', '', '2025-03-14 17:38:38');
INSERT INTO `gen_table_column`
VALUES (264, 13, 'payment_certificate', '付款凭证', 'longtext', 'String', 'paymentCertificate', '0', '0', '0', '1', '1',
        '1', '1', 'EQ', 'textarea', '', 15, 'admin', '2025-03-14 17:32:31', '', '2025-03-14 17:38:38');
INSERT INTO `gen_table_column`
VALUES (265, 13, 'trans_fee', '运费', 'double', 'Double', 'transFee', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 16, 'admin', '2025-03-14 17:32:31', '', '2025-03-14 17:38:38');
INSERT INTO `gen_table_column`
VALUES (266, 13, 'install_fee', '安装费', 'double', 'Double', 'installFee', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 17, 'admin', '2025-03-14 17:32:31', '', '2025-03-14 17:38:38');
INSERT INTO `gen_table_column`
VALUES (267, 13, 'tax', '税金', 'double', 'Double', 'tax', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 18,
        'admin', '2025-03-14 17:32:31', '', '2025-03-14 17:38:38');
INSERT INTO `gen_table_column`
VALUES (268, 13, 'extra_fee', '其他费用', 'double', 'Double', 'extraFee', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 19, 'admin', '2025-03-14 17:32:31', '', '2025-03-14 17:38:38');
INSERT INTO `gen_table_column`
VALUES (269, 13, 'profit', '利润', 'double', 'Double', 'profit', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        20, 'admin', '2025-03-14 17:32:32', '', '2025-03-14 17:38:38');
INSERT INTO `gen_table_column`
VALUES (270, 13, 'total_amount', '合同总价', 'double', 'Double', 'totalAmount', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 21, 'admin', '2025-03-14 17:32:32', '', '2025-03-14 17:38:38');
INSERT INTO `gen_table_column`
VALUES (271, 13, 'refund', '回单', 'varchar(64)', 'String', 'refund', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 22, 'admin', '2025-03-14 17:32:32', '', '2025-03-14 17:38:38');
INSERT INTO `gen_table_column`
VALUES (272, 13, 'delivery_method', '出货方式', 'varchar(64)', 'String', 'deliveryMethod', '0', '0', '0', '1', '1', '1',
        '1', 'EQ', 'input', '', 23, 'admin', '2025-03-14 17:32:32', '', '2025-03-14 17:38:39');
INSERT INTO `gen_table_column`
VALUES (273, 13, 'weight', '重量', 'double', 'Double', 'weight', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        24, 'admin', '2025-03-14 17:32:32', '', '2025-03-14 17:38:39');
INSERT INTO `gen_table_column`
VALUES (274, 13, 'volume', '体积', 'double', 'Double', 'volume', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        25, 'admin', '2025-03-14 17:32:32', '', '2025-03-14 17:38:39');
INSERT INTO `gen_table_column`
VALUES (275, 13, 'shelves_type', '货架类型', 'varchar(64)', 'String', 'shelvesType', '0', '0', '0', '1', '1', '1', '1',
        'EQ', 'select', '', 26, 'admin', '2025-03-14 17:32:32', '', '2025-03-14 17:38:39');
INSERT INTO `gen_table_column`
VALUES (276, 13, 'status', '订单状态', 'varchar(64)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'radio', '', 27, 'admin', '2025-03-14 17:32:32', '', '2025-03-14 17:38:39');
INSERT INTO `gen_table_column`
VALUES (277, 13, 'remark', '备注', 'text', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', 'editor', '',
        28, 'admin', '2025-03-14 17:32:32', '', '2025-03-14 17:38:39');
INSERT INTO `gen_table_column`
VALUES (278, 13, 'metadata', '拓展元数据', 'json', 'String', 'metadata', '0', '0', '0', '0', '0', NULL, NULL, 'EQ',
        'textarea', '', 29, 'admin', '2025-03-14 17:32:32', '', '2025-03-14 17:38:39');
INSERT INTO `gen_table_column`
VALUES (279, 13, 'tenant_id', '租户id', 'varchar(64)', 'String', 'tenantId', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 30, 'admin', '2025-03-14 17:32:32', '', '2025-03-14 17:38:39');
INSERT INTO `gen_table_column`
VALUES (280, 13, 'version', '乐观锁版本号', 'bigint(20) unsigned', 'Long', 'version', '0', '0', '0', NULL, NULL, NULL,
        NULL, 'EQ', 'input', '', 31, 'admin', '2025-03-14 17:32:32', '', '2025-03-14 17:38:39');
INSERT INTO `gen_table_column`
VALUES (281, 13, 'del_flag', '删除标记: 0-正常;2-删除', 'char(1)', 'String', 'delFlag', '0', '0', '1', NULL, NULL, NULL,
        NULL, 'EQ', 'input', '', 32, 'admin', '2025-03-14 17:32:33', '', '2025-03-14 17:38:39');
INSERT INTO `gen_table_column`
VALUES (282, 13, 'create_by', '创建人', 'varchar(64)', 'String', 'createBy', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 33, 'admin', '2025-03-14 17:32:33', '', '2025-03-14 17:38:39');
INSERT INTO `gen_table_column`
VALUES (283, 13, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', NULL, NULL, NULL, NULL,
        'BETWEEN', 'datetime', '', 34, 'admin', '2025-03-14 17:32:33', '', '2025-03-14 17:38:39');
INSERT INTO `gen_table_column`
VALUES (284, 13, 'update_by', '更新人', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 35, 'admin', '2025-03-14 17:32:33', '', '2025-03-14 17:38:40');
INSERT INTO `gen_table_column`
VALUES (285, 13, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', NULL, NULL, NULL, NULL,
        'BETWEEN', 'datetime', '', 36, 'admin', '2025-03-14 17:32:33', '', '2025-03-14 17:38:40');
INSERT INTO `gen_table_column`
VALUES (286, 14, 'id', '编号', 'bigint(20) unsigned', 'Long', 'id', '1', '1', '0', NULL, NULL, NULL, NULL, 'EQ',
        'input', '', 1, 'admin', '2025-03-14 17:32:33', '', '2025-03-14 17:38:11');
INSERT INTO `gen_table_column`
VALUES (287, 14, 'code', '编码', 'varchar(64)', 'String', 'code', '0', '0', '0', '1', NULL, '1', '1', 'EQ', 'input', '',
        2, 'admin', '2025-03-14 17:32:33', '', '2025-03-14 17:38:11');
INSERT INTO `gen_table_column`
VALUES (288, 14, 'order_id', '订单编号', 'bigint(20)', 'Long', 'orderId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2025-03-14 17:32:33', '', '2025-03-14 17:38:11');
INSERT INTO `gen_table_column`
VALUES (289, 14, 'product_id', '产品编号', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 4, 'admin', '2025-03-14 17:32:33', '', '2025-03-14 17:38:11');
INSERT INTO `gen_table_column`
VALUES (290, 14, 'spec_modal', '规格模版', 'varchar(512)', 'String', 'specModal', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'textarea', '', 5, 'admin', '2025-03-14 17:32:33', '', '2025-03-14 17:38:11');
INSERT INTO `gen_table_column`
VALUES (291, 14, 'product_name', '产品名称', 'varchar(64)', 'String', 'productName', '0', '0', '1', '1', '1', '1', '1',
        'LIKE', 'input', '', 6, 'admin', '2025-03-14 17:32:34', '', '2025-03-14 17:38:11');
INSERT INTO `gen_table_column`
VALUES (292, 14, 'name', '名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input',
        '', 7, 'admin', '2025-03-14 17:32:34', '', '2025-03-14 17:38:11');
INSERT INTO `gen_table_column`
VALUES (293, 14, 'settle', '配置', 'varchar(1024)', 'String', 'settle', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'textarea', '', 8, 'admin', '2025-03-14 17:32:34', '', '2025-03-14 17:38:11');
INSERT INTO `gen_table_column`
VALUES (294, 14, 'price', '价格', 'double', 'Double', 'price', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 9,
        'admin', '2025-03-14 17:32:34', '', '2025-03-14 17:38:11');
INSERT INTO `gen_table_column`
VALUES (295, 14, 'unit_weight', '单重', 'double', 'Double', 'unitWeight', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 10, 'admin', '2025-03-14 17:32:34', '', '2025-03-14 17:38:11');
INSERT INTO `gen_table_column`
VALUES (296, 14, 'count', '数量', 'double', 'Double', 'count', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 11,
        'admin', '2025-03-14 17:32:34', '', '2025-03-14 17:38:12');
INSERT INTO `gen_table_column`
VALUES (297, 14, 'weight', '重量', 'double', 'Double', 'weight', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        12, 'admin', '2025-03-14 17:32:34', '', '2025-03-14 17:38:12');
INSERT INTO `gen_table_column`
VALUES (298, 14, 'volume', '体积', 'double', 'Double', 'volume', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        13, 'admin', '2025-03-14 17:32:34', '', '2025-03-14 17:38:12');
INSERT INTO `gen_table_column`
VALUES (299, 14, 'total_amount', '总价', 'double', 'Double', 'totalAmount', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 14, 'admin', '2025-03-14 17:32:34', '', '2025-03-14 17:38:12');
INSERT INTO `gen_table_column`
VALUES (300, 14, 'status', '状态', 'varchar(32)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio',
        '', 15, 'admin', '2025-03-14 17:32:34', '', '2025-03-14 17:38:12');
INSERT INTO `gen_table_column`
VALUES (301, 14, 'remark', '备注', 'text', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', 'editor', '',
        16, 'admin', '2025-03-14 17:32:34', '', '2025-03-14 17:38:12');
INSERT INTO `gen_table_column`
VALUES (302, 14, 'metadata', '拓展元数据', 'json', 'String', 'metadata', '0', '0', '0', '0', '0', NULL, NULL, 'EQ',
        'textarea', '', 17, 'admin', '2025-03-14 17:32:34', '', '2025-03-14 17:38:12');
INSERT INTO `gen_table_column`
VALUES (303, 14, 'tenant_id', '租户id', 'varchar(64)', 'String', 'tenantId', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 18, 'admin', '2025-03-14 17:32:35', '', '2025-03-14 17:38:12');
INSERT INTO `gen_table_column`
VALUES (304, 14, 'version', '乐观锁版本号', 'bigint(20) unsigned', 'Long', 'version', '0', '0', '0', NULL, NULL, NULL,
        NULL, 'EQ', 'input', '', 19, 'admin', '2025-03-14 17:32:35', '', '2025-03-14 17:38:12');
INSERT INTO `gen_table_column`
VALUES (305, 14, 'del_flag', '删除标记: 0-正常;2-删除', 'char(1)', 'String', 'delFlag', '0', '0', '1', NULL, NULL, NULL,
        NULL, 'EQ', 'input', '', 20, 'admin', '2025-03-14 17:32:35', '', '2025-03-14 17:38:12');
INSERT INTO `gen_table_column`
VALUES (306, 14, 'create_by', '创建人', 'varchar(64)', 'String', 'createBy', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 21, 'admin', '2025-03-14 17:32:35', '', '2025-03-14 17:38:12');
INSERT INTO `gen_table_column`
VALUES (307, 14, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', NULL, NULL, NULL, NULL,
        'BETWEEN', 'datetime', '', 22, 'admin', '2025-03-14 17:32:35', '', '2025-03-14 17:38:12');
INSERT INTO `gen_table_column`
VALUES (308, 14, 'update_by', '更新人', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 23, 'admin', '2025-03-14 17:32:35', '', '2025-03-14 17:38:13');
INSERT INTO `gen_table_column`
VALUES (309, 14, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', NULL, NULL, NULL, NULL,
        'BETWEEN', 'datetime', '', 24, 'admin', '2025-03-14 17:32:35', '', '2025-03-14 17:38:13');
INSERT INTO `gen_table_column`
VALUES (310, 15, 'id', '编号', 'bigint(20) unsigned', 'Long', 'id', '1', '1', '0', NULL, NULL, NULL, NULL, 'EQ',
        'input', '', 1, 'admin', '2025-03-14 17:32:35', '', '2025-03-14 17:36:12');
INSERT INTO `gen_table_column`
VALUES (311, 15, 'code', '编码', 'varchar(64)', 'String', 'code', '0', '0', '0', '1', NULL, '1', '1', 'EQ', 'input', '',
        2, 'admin', '2025-03-14 17:32:35', '', '2025-03-14 17:36:12');
INSERT INTO `gen_table_column`
VALUES (312, 15, 'name', '名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input',
        '', 3, 'admin', '2025-03-14 17:32:36', '', '2025-03-14 17:36:13');
INSERT INTO `gen_table_column`
VALUES (313, 15, 'spec_modal', '规格模版', 'varchar(512)', 'String', 'specModal', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'textarea', '', 4, 'admin', '2025-03-14 17:32:36', '', '2025-03-14 17:36:13');
INSERT INTO `gen_table_column`
VALUES (314, 15, 'operation_formula', '运算公式', 'varchar(1024)', 'String', 'operationFormula', '0', '0', '0', '1',
        '1', '1', '1', 'EQ', 'textarea', '', 5, 'admin', '2025-03-14 17:32:36', '', '2025-03-14 17:36:13');
INSERT INTO `gen_table_column`
VALUES (315, 15, 'status', '状态', 'varchar(32)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio',
        '', 6, 'admin', '2025-03-14 17:32:36', '', '2025-03-14 17:36:13');
INSERT INTO `gen_table_column`
VALUES (316, 15, 'remark', '备注', 'text', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', 'editor', '',
        7, 'admin', '2025-03-14 17:32:36', '', '2025-03-14 17:36:13');
INSERT INTO `gen_table_column`
VALUES (317, 15, 'metadata', '拓展元数据', 'json', 'String', 'metadata', '0', '0', '0', '0', '0', NULL, NULL, 'EQ',
        'textarea', '', 8, 'admin', '2025-03-14 17:32:36', '', '2025-03-14 17:36:13');
INSERT INTO `gen_table_column`
VALUES (318, 15, 'tenant_id', '租户id', 'varchar(64)', 'String', 'tenantId', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 9, 'admin', '2025-03-14 17:32:36', '', '2025-03-14 17:36:13');
INSERT INTO `gen_table_column`
VALUES (319, 15, 'version', '乐观锁版本号', 'bigint(20) unsigned', 'Long', 'version', '0', '0', '0', NULL, NULL, NULL,
        NULL, 'EQ', 'input', '', 10, 'admin', '2025-03-14 17:32:36', '', '2025-03-14 17:36:13');
INSERT INTO `gen_table_column`
VALUES (320, 15, 'del_flag', '删除标记: 0-正常;2-删除', 'char(1)', 'String', 'delFlag', '0', '0', '1', NULL, NULL, NULL,
        NULL, 'EQ', 'input', '', 11, 'admin', '2025-03-14 17:32:36', '', '2025-03-14 17:36:13');
INSERT INTO `gen_table_column`
VALUES (321, 15, 'create_by', '创建人', 'varchar(64)', 'String', 'createBy', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 12, 'admin', '2025-03-14 17:32:36', '', '2025-03-14 17:36:13');
INSERT INTO `gen_table_column`
VALUES (322, 15, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', NULL, NULL, NULL, NULL,
        'BETWEEN', 'datetime', '', 13, 'admin', '2025-03-14 17:32:36', '', '2025-03-14 17:36:13');
INSERT INTO `gen_table_column`
VALUES (323, 15, 'update_by', '更新人', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 14, 'admin', '2025-03-14 17:32:36', '', '2025-03-14 17:36:13');
INSERT INTO `gen_table_column`
VALUES (324, 15, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', NULL, NULL, NULL, NULL,
        'BETWEEN', 'datetime', '', 15, 'admin', '2025-03-14 17:32:37', '', '2025-03-14 17:36:14');
INSERT INTO `gen_table_column`
VALUES (325, 16, 'id', '编号', 'bigint(20) unsigned', 'Long', 'id', '1', '1', '0', NULL, NULL, NULL, NULL, 'EQ',
        'input', '', 1, 'admin', '2025-03-14 17:32:37', '', '2025-03-14 17:35:39');
INSERT INTO `gen_table_column`
VALUES (326, 16, 'code', '编码', 'varchar(64)', 'String', 'code', '0', '0', '0', '1', NULL, '1', '1', 'EQ', 'input', '',
        2, 'admin', '2025-03-14 17:32:37', '', '2025-03-14 17:35:39');
INSERT INTO `gen_table_column`
VALUES (327, 16, 'product_id', '产品编号', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2025-03-14 17:32:37', '', '2025-03-14 17:35:39');
INSERT INTO `gen_table_column`
VALUES (328, 16, 'product_name', '产品名称', 'varchar(64)', 'String', 'productName', '0', '0', '1', '1', '1', '1', '1',
        'LIKE', 'input', '', 4, 'admin', '2025-03-14 17:32:37', '', '2025-03-14 17:35:39');
INSERT INTO `gen_table_column`
VALUES (329, 16, 'name', '名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input',
        '', 5, 'admin', '2025-03-14 17:32:37', '', '2025-03-14 17:35:40');
INSERT INTO `gen_table_column`
VALUES (330, 16, 'settle', '配置', 'varchar(1024)', 'String', 'settle', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'textarea', '', 6, 'admin', '2025-03-14 17:32:37', '', '2025-03-14 17:35:40');
INSERT INTO `gen_table_column`
VALUES (331, 16, 'price', '价格', 'double', 'Double', 'price', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7,
        'admin', '2025-03-14 17:32:37', '', '2025-03-14 17:35:40');
INSERT INTO `gen_table_column`
VALUES (332, 16, 'unit_weight', '单重', 'double', 'Double', 'unitWeight', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 8, 'admin', '2025-03-14 17:32:37', '', '2025-03-14 17:35:40');
INSERT INTO `gen_table_column`
VALUES (333, 16, 'status', '状态', 'varchar(32)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio',
        '', 9, 'admin', '2025-03-14 17:32:37', '', '2025-03-14 17:35:40');
INSERT INTO `gen_table_column`
VALUES (334, 16, 'remark', '备注', 'text', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', 'editor', '',
        10, 'admin', '2025-03-14 17:32:38', '', '2025-03-14 17:35:40');
INSERT INTO `gen_table_column`
VALUES (335, 16, 'metadata', '拓展元数据', 'json', 'String', 'metadata', '0', '0', '0', '0', '0', NULL, NULL, 'EQ',
        'textarea', '', 11, 'admin', '2025-03-14 17:32:38', '', '2025-03-14 17:35:40');
INSERT INTO `gen_table_column`
VALUES (336, 16, 'tenant_id', '租户id', 'varchar(64)', 'String', 'tenantId', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 12, 'admin', '2025-03-14 17:32:38', '', '2025-03-14 17:35:40');
INSERT INTO `gen_table_column`
VALUES (337, 16, 'version', '乐观锁版本号', 'bigint(20) unsigned', 'Long', 'version', '0', '0', '0', NULL, NULL, NULL,
        NULL, 'EQ', 'input', '', 13, 'admin', '2025-03-14 17:32:38', '', '2025-03-14 17:35:40');
INSERT INTO `gen_table_column`
VALUES (338, 16, 'del_flag', '删除标记: 0-正常;2-删除', 'char(1)', 'String', 'delFlag', '0', '0', '1', NULL, NULL, NULL,
        NULL, 'EQ', 'input', '', 14, 'admin', '2025-03-14 17:32:38', '', '2025-03-14 17:35:40');
INSERT INTO `gen_table_column`
VALUES (339, 16, 'create_by', '创建人', 'varchar(64)', 'String', 'createBy', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 15, 'admin', '2025-03-14 17:32:38', '', '2025-03-14 17:35:40');
INSERT INTO `gen_table_column`
VALUES (340, 16, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', NULL, NULL, NULL, NULL,
        'BETWEEN', 'datetime', '', 16, 'admin', '2025-03-14 17:32:38', '', '2025-03-14 17:35:40');
INSERT INTO `gen_table_column`
VALUES (341, 16, 'update_by', '更新人', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', NULL, NULL, NULL, NULL,
        'EQ', 'input', '', 17, 'admin', '2025-03-14 17:32:38', '', '2025-03-14 17:35:41');
INSERT INTO `gen_table_column`
VALUES (342, 16, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', NULL, NULL, NULL, NULL,
        'BETWEEN', 'datetime', '', 18, 'admin', '2025-03-14 17:32:38', '', '2025-03-14 17:35:41');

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
  ROW_FORMAT = DYNAMIC;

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
  ROW_FORMAT = DYNAMIC;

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
  ROW_FORMAT = DYNAMIC;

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
  ROW_FORMAT = DYNAMIC;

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
  ROW_FORMAT = DYNAMIC;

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
  ROW_FORMAT = DYNAMIC;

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
  ROW_FORMAT = DYNAMIC;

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
  ROW_FORMAT = DYNAMIC;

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
  ROW_FORMAT = DYNAMIC;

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
  ROW_FORMAT = DYNAMIC;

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
  ROW_FORMAT = DYNAMIC;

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
  AUTO_INCREMENT = 100
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '参数配置表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config`
VALUES (1, '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-blue', 'Y', 'admin', '2025-03-14 17:17:23', '',
        NULL, '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO `sys_config`
VALUES (2, '用户管理-账号初始密码', 'sys.user.initPassword', '123456', 'Y', 'admin', '2025-03-14 17:17:23', '', NULL,
        '初始化密码 123456');
INSERT INTO `sys_config`
VALUES (3, '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-dark', 'Y', 'admin', '2025-03-14 17:17:23', '', NULL,
        '深色主题theme-dark，浅色主题theme-light');
INSERT INTO `sys_config`
VALUES (4, '账号自助-验证码开关', 'sys.account.captchaEnabled', 'false', 'Y', 'admin', '2025-03-14 17:17:24', '', NULL,
        '是否开启验证码功能（true开启，false关闭）');
INSERT INTO `sys_config`
VALUES (5, '账号自助-是否开启用户注册功能', 'sys.account.registerUser', 'false', 'Y', 'admin', '2025-03-14 17:17:24',
        '', NULL, '是否开启注册用户功能（true开启，false关闭）');
INSERT INTO `sys_config`
VALUES (6, '用户登录-黑名单列表', 'sys.login.blackIPList', '', 'Y', 'admin', '2025-03-14 17:17:24', '', NULL,
        '设置登录IP黑名单限制，多个匹配项以;分隔，支持匹配（*通配、网段）');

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
  AUTO_INCREMENT = 200
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '部门表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
INSERT INTO `sys_dept`
VALUES (100, 0, '0', '谷雨科技', 0, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2025-03-14 17:16:02', '', NULL);
INSERT INTO `sys_dept`
VALUES (101, 100, '0,100', '深圳总公司', 1, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2025-03-14 17:16:02', '', NULL);
INSERT INTO `sys_dept`
VALUES (102, 100, '0,100', '长沙分公司', 2, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2025-03-14 17:16:03', '', NULL);
INSERT INTO `sys_dept`
VALUES (103, 101, '0,100,101', '研发部门', 1, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2025-03-14 17:16:03', '', NULL);
INSERT INTO `sys_dept`
VALUES (104, 101, '0,100,101', '市场部门', 2, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2025-03-14 17:16:03', '', NULL);
INSERT INTO `sys_dept`
VALUES (105, 101, '0,100,101', '测试部门', 3, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2025-03-14 17:16:04', '', NULL);
INSERT INTO `sys_dept`
VALUES (106, 101, '0,100,101', '财务部门', 4, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2025-03-14 17:16:04', '', NULL);
INSERT INTO `sys_dept`
VALUES (107, 101, '0,100,101', '运维部门', 5, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2025-03-14 17:16:04', '', NULL);
INSERT INTO `sys_dept`
VALUES (108, 102, '0,100,102', '市场部门', 1, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2025-03-14 17:16:05', '', NULL);
INSERT INTO `sys_dept`
VALUES (109, 102, '0,100,102', '财务部门', 2, '谷雨', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2025-03-14 17:16:05', '', NULL);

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
  AUTO_INCREMENT = 100
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '字典数据表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
INSERT INTO `sys_dict_data`
VALUES (1, 1, '男', '0', 'sys_user_sex', '', '', 'Y', '0', 'admin', '2025-03-14 17:17:13', '', NULL, '性别男');
INSERT INTO `sys_dict_data`
VALUES (2, 2, '女', '1', 'sys_user_sex', '', '', 'N', '0', 'admin', '2025-03-14 17:17:14', '', NULL, '性别女');
INSERT INTO `sys_dict_data`
VALUES (3, 3, '未知', '2', 'sys_user_sex', '', '', 'N', '0', 'admin', '2025-03-14 17:17:14', '', NULL, '性别未知');
INSERT INTO `sys_dict_data`
VALUES (4, 1, '显示', '0', 'sys_show_hide', '', 'primary', 'Y', '0', 'admin', '2025-03-14 17:17:14', '', NULL,
        '显示菜单');
INSERT INTO `sys_dict_data`
VALUES (5, 2, '隐藏', '1', 'sys_show_hide', '', 'danger', 'N', '0', 'admin', '2025-03-14 17:17:14', '', NULL,
        '隐藏菜单');
INSERT INTO `sys_dict_data`
VALUES (6, 1, '正常', '0', 'sys_normal_disable', '', 'primary', 'Y', '0', 'admin', '2025-03-14 17:17:15', '', NULL,
        '正常状态');
INSERT INTO `sys_dict_data`
VALUES (7, 2, '停用', '1', 'sys_normal_disable', '', 'danger', 'N', '0', 'admin', '2025-03-14 17:17:15', '', NULL,
        '停用状态');
INSERT INTO `sys_dict_data`
VALUES (8, 1, '正常', '0', 'sys_job_status', '', 'primary', 'Y', '0', 'admin', '2025-03-14 17:17:15', '', NULL,
        '正常状态');
INSERT INTO `sys_dict_data`
VALUES (9, 2, '暂停', '1', 'sys_job_status', '', 'danger', 'N', '0', 'admin', '2025-03-14 17:17:16', '', NULL,
        '停用状态');
INSERT INTO `sys_dict_data`
VALUES (10, 1, '默认', 'DEFAULT', 'sys_job_group', '', '', 'Y', '0', 'admin', '2025-03-14 17:17:16', '', NULL,
        '默认分组');
INSERT INTO `sys_dict_data`
VALUES (11, 2, '系统', 'SYSTEM', 'sys_job_group', '', '', 'N', '0', 'admin', '2025-03-14 17:17:16', '', NULL,
        '系统分组');
INSERT INTO `sys_dict_data`
VALUES (12, 1, '是', 'Y', 'sys_yes_no', '', 'primary', 'Y', '0', 'admin', '2025-03-14 17:17:17', '', NULL,
        '系统默认是');
INSERT INTO `sys_dict_data`
VALUES (13, 2, '否', 'N', 'sys_yes_no', '', 'danger', 'N', '0', 'admin', '2025-03-14 17:17:17', '', NULL, '系统默认否');
INSERT INTO `sys_dict_data`
VALUES (14, 1, '通知', '1', 'sys_notice_type', '', 'warning', 'Y', '0', 'admin', '2025-03-14 17:17:17', '', NULL,
        '通知');
INSERT INTO `sys_dict_data`
VALUES (15, 2, '公告', '2', 'sys_notice_type', '', 'success', 'N', '0', 'admin', '2025-03-14 17:17:18', '', NULL,
        '公告');
INSERT INTO `sys_dict_data`
VALUES (16, 1, '正常', '0', 'sys_notice_status', '', 'primary', 'Y', '0', 'admin', '2025-03-14 17:17:18', '', NULL,
        '正常状态');
INSERT INTO `sys_dict_data`
VALUES (17, 2, '关闭', '1', 'sys_notice_status', '', 'danger', 'N', '0', 'admin', '2025-03-14 17:17:18', '', NULL,
        '关闭状态');
INSERT INTO `sys_dict_data`
VALUES (18, 99, '其他', '0', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2025-03-14 17:17:18', '', NULL,
        '其他操作');
INSERT INTO `sys_dict_data`
VALUES (19, 1, '新增', '1', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2025-03-14 17:17:19', '', NULL,
        '新增操作');
INSERT INTO `sys_dict_data`
VALUES (20, 2, '修改', '2', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2025-03-14 17:17:19', '', NULL,
        '修改操作');
INSERT INTO `sys_dict_data`
VALUES (21, 3, '删除', '3', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2025-03-14 17:17:19', '', NULL,
        '删除操作');
INSERT INTO `sys_dict_data`
VALUES (22, 4, '授权', '4', 'sys_oper_type', '', 'primary', 'N', '0', 'admin', '2025-03-14 17:17:20', '', NULL,
        '授权操作');
INSERT INTO `sys_dict_data`
VALUES (23, 5, '导出', '5', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2025-03-14 17:17:20', '', NULL,
        '导出操作');
INSERT INTO `sys_dict_data`
VALUES (24, 6, '导入', '6', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2025-03-14 17:17:20', '', NULL,
        '导入操作');
INSERT INTO `sys_dict_data`
VALUES (25, 7, '强退', '7', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2025-03-14 17:17:21', '', NULL,
        '强退操作');
INSERT INTO `sys_dict_data`
VALUES (26, 8, '生成代码', '8', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2025-03-14 17:17:21', '', NULL,
        '生成操作');
INSERT INTO `sys_dict_data`
VALUES (27, 9, '清空数据', '9', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2025-03-14 17:17:21', '', NULL,
        '清空操作');
INSERT INTO `sys_dict_data`
VALUES (28, 1, '成功', '0', 'sys_common_status', '', 'primary', 'N', '0', 'admin', '2025-03-14 17:17:22', '', NULL,
        '正常状态');
INSERT INTO `sys_dict_data`
VALUES (29, 2, '失败', '1', 'sys_common_status', '', 'danger', 'N', '0', 'admin', '2025-03-14 17:17:22', '', NULL,
        '停用状态');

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
    `create_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '创建者',
    `create_time` datetime                                                      NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '更新者',
    `update_time` datetime                                                      NULL DEFAULT NULL COMMENT '更新时间',
    `remark`      varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`dict_id`) USING BTREE,
    UNIQUE INDEX `dict_type` (`dict_type`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 100
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '字典类型表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
INSERT INTO `sys_dict_type`
VALUES (1, '用户性别', 'sys_user_sex', '0', 'admin', '2025-03-14 17:17:09', '', NULL, '用户性别列表');
INSERT INTO `sys_dict_type`
VALUES (2, '菜单状态', 'sys_show_hide', '0', 'admin', '2025-03-14 17:17:10', '', NULL, '菜单状态列表');
INSERT INTO `sys_dict_type`
VALUES (3, '系统开关', 'sys_normal_disable', '0', 'admin', '2025-03-14 17:17:10', '', NULL, '系统开关列表');
INSERT INTO `sys_dict_type`
VALUES (4, '任务状态', 'sys_job_status', '0', 'admin', '2025-03-14 17:17:10', '', NULL, '任务状态列表');
INSERT INTO `sys_dict_type`
VALUES (5, '任务分组', 'sys_job_group', '0', 'admin', '2025-03-14 17:17:11', '', NULL, '任务分组列表');
INSERT INTO `sys_dict_type`
VALUES (6, '系统是否', 'sys_yes_no', '0', 'admin', '2025-03-14 17:17:11', '', NULL, '系统是否列表');
INSERT INTO `sys_dict_type`
VALUES (7, '通知类型', 'sys_notice_type', '0', 'admin', '2025-03-14 17:17:11', '', NULL, '通知类型列表');
INSERT INTO `sys_dict_type`
VALUES (8, '通知状态', 'sys_notice_status', '0', 'admin', '2025-03-14 17:17:12', '', NULL, '通知状态列表');
INSERT INTO `sys_dict_type`
VALUES (9, '操作类型', 'sys_oper_type', '0', 'admin', '2025-03-14 17:17:12', '', NULL, '操作类型列表');
INSERT INTO `sys_dict_type`
VALUES (10, '系统状态', 'sys_common_status', '0', 'admin', '2025-03-14 17:17:12', '', NULL, '登录状态列表');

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
  AUTO_INCREMENT = 100
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '定时任务调度表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_job
-- ----------------------------
INSERT INTO `sys_job`
VALUES (1, '系统默认（无参）', 'DEFAULT', 'ryTask.ryNoParams', '0/10 * * * * ?', '3', '1', '1', 'admin',
        '2025-03-14 17:17:26', '', NULL, '');
INSERT INTO `sys_job`
VALUES (2, '系统默认（有参）', 'DEFAULT', 'ryTask.ryParams(\'ry\')', '0/15 * * * * ?', '3', '1', '1', 'admin',
        '2025-03-14 17:17:26', '', NULL, '');
INSERT INTO `sys_job`
VALUES (3, '系统默认（多参）', 'DEFAULT', 'ryTask.ryMultipleParams(\'ry\', true, 2000L, 316.50D, 100)', '0/20 * * * * ?',
        '3', '1', '1', 'admin', '2025-03-14 17:17:27', '', NULL, '');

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
  AUTO_INCREMENT = 104
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '系统访问记录'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------
INSERT INTO `sys_logininfor`
VALUES (100, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2025-03-14 17:24:27');
INSERT INTO `sys_logininfor`
VALUES (101, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '1', '验证码已失效', '2025-03-14 17:28:45');
INSERT INTO `sys_logininfor`
VALUES (102, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '1', '验证码已失效', '2025-03-14 17:28:47');
INSERT INTO `sys_logininfor`
VALUES (103, 'admin', '127.0.0.1', '内网IP', 'Chrome 13', 'Windows 10', '0', '登录成功', '2025-03-14 17:29:40');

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
    `route_name`  varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '路由名称',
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
  AUTO_INCREMENT = 2020
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '菜单权限表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu`
VALUES (1, '系统管理', 0, 1, 'system', NULL, '', '', 1, 0, 'M', '0', '0', '', 'system', 'admin', '2025-03-14 17:16:10',
        '', NULL, '系统管理目录');
INSERT INTO `sys_menu`
VALUES (2, '系统监控', 0, 2, 'monitor', NULL, '', '', 1, 0, 'M', '0', '0', '', 'monitor', 'admin',
        '2025-03-14 17:16:11', '', NULL, '系统监控目录');
INSERT INTO `sys_menu`
VALUES (3, '系统工具', 0, 3, 'tool', NULL, '', '', 1, 0, 'M', '0', '0', '', 'tool', 'admin', '2025-03-14 17:16:11', '',
        NULL, '系统工具目录');
INSERT INTO `sys_menu`
VALUES (100, '用户管理', 1, 1, 'user', 'system/user/index', '', '', 1, 0, 'C', '0', '0', 'system:user:list', 'user',
        'admin', '2025-03-14 17:16:11', '', NULL, '用户管理菜单');
INSERT INTO `sys_menu`
VALUES (101, '角色管理', 1, 2, 'role', 'system/role/index', '', '', 1, 0, 'C', '0', '0', 'system:role:list', 'peoples',
        'admin', '2025-03-14 17:16:12', '', NULL, '角色管理菜单');
INSERT INTO `sys_menu`
VALUES (102, '菜单管理', 1, 3, 'menu', 'system/menu/index', '', '', 1, 0, 'C', '0', '0', 'system:menu:list',
        'tree-table', 'admin', '2025-03-14 17:16:12', '', NULL, '菜单管理菜单');
INSERT INTO `sys_menu`
VALUES (103, '部门管理', 1, 4, 'dept', 'system/dept/index', '', '', 1, 0, 'C', '0', '0', 'system:dept:list', 'tree',
        'admin', '2025-03-14 17:16:12', '', NULL, '部门管理菜单');
INSERT INTO `sys_menu`
VALUES (104, '岗位管理', 1, 5, 'post', 'system/post/index', '', '', 1, 0, 'C', '0', '0', 'system:post:list', 'post',
        'admin', '2025-03-14 17:16:13', '', NULL, '岗位管理菜单');
INSERT INTO `sys_menu`
VALUES (105, '字典管理', 1, 6, 'dict', 'system/dict/index', '', '', 1, 0, 'C', '0', '0', 'system:dict:list', 'dict',
        'admin', '2025-03-14 17:16:13', '', NULL, '字典管理菜单');
INSERT INTO `sys_menu`
VALUES (106, '参数设置', 1, 7, 'config', 'system/config/index', '', '', 1, 0, 'C', '0', '0', 'system:config:list',
        'edit', 'admin', '2025-03-14 17:16:13', '', NULL, '参数设置菜单');
INSERT INTO `sys_menu`
VALUES (107, '通知公告', 1, 8, 'notice', 'system/notice/index', '', '', 1, 0, 'C', '0', '0', 'system:notice:list',
        'message', 'admin', '2025-03-14 17:16:13', '', NULL, '通知公告菜单');
INSERT INTO `sys_menu`
VALUES (108, '日志管理', 1, 9, 'log', '', '', '', 1, 0, 'M', '0', '0', '', 'log', 'admin', '2025-03-14 17:16:14', '',
        NULL, '日志管理菜单');
INSERT INTO `sys_menu`
VALUES (109, '在线用户', 2, 1, 'online', 'monitor/online/index', '', '', 1, 0, 'C', '0', '0', 'monitor:online:list',
        'online', 'admin', '2025-03-14 17:16:14', '', NULL, '在线用户菜单');
INSERT INTO `sys_menu`
VALUES (110, '定时任务', 2, 2, 'job', 'monitor/job/index', '', '', 1, 0, 'C', '0', '0', 'monitor:job:list', 'job',
        'admin', '2025-03-14 17:16:14', '', NULL, '定时任务菜单');
INSERT INTO `sys_menu`
VALUES (111, '数据监控', 2, 3, 'druid', 'monitor/druid/index', '', '', 1, 0, 'C', '0', '0', 'monitor:druid:list',
        'druid', 'admin', '2025-03-14 17:16:15', '', NULL, '数据监控菜单');
INSERT INTO `sys_menu`
VALUES (112, '服务监控', 2, 4, 'server', 'monitor/server/index', '', '', 1, 0, 'C', '0', '0', 'monitor:server:list',
        'server', 'admin', '2025-03-14 17:16:15', '', NULL, '服务监控菜单');
INSERT INTO `sys_menu`
VALUES (113, '缓存监控', 2, 5, 'cache', 'monitor/cache/index', '', '', 1, 0, 'C', '0', '0', 'monitor:cache:list',
        'redis', 'admin', '2025-03-14 17:16:15', '', NULL, '缓存监控菜单');
INSERT INTO `sys_menu`
VALUES (114, '缓存列表', 2, 6, 'cacheList', 'monitor/cache/list', '', '', 1, 0, 'C', '0', '0', 'monitor:cache:list',
        'redis-list', 'admin', '2025-03-14 17:16:16', '', NULL, '缓存列表菜单');
INSERT INTO `sys_menu`
VALUES (115, '表单构建', 3, 1, 'build', 'tool/build/index', '', '', 1, 0, 'C', '0', '0', 'tool:build:list', 'build',
        'admin', '2025-03-14 17:16:16', '', NULL, '表单构建菜单');
INSERT INTO `sys_menu`
VALUES (116, '代码生成', 3, 2, 'gen', 'tool/gen/index', '', '', 1, 0, 'C', '0', '0', 'tool:gen:list', 'code', 'admin',
        '2025-03-14 17:16:16', '', NULL, '代码生成菜单');
INSERT INTO `sys_menu`
VALUES (117, '系统接口', 3, 3, 'swagger', 'tool/swagger/index', '', '', 1, 0, 'C', '0', '0', 'tool:swagger:list',
        'swagger', 'admin', '2025-03-14 17:16:17', '', NULL, '系统接口菜单');
INSERT INTO `sys_menu`
VALUES (500, '操作日志', 108, 1, 'operlog', 'monitor/operlog/index', '', '', 1, 0, 'C', '0', '0',
        'monitor:operlog:list', 'form', 'admin', '2025-03-14 17:16:17', '', NULL, '操作日志菜单');
INSERT INTO `sys_menu`
VALUES (501, '登录日志', 108, 2, 'logininfor', 'monitor/logininfor/index', '', '', 1, 0, 'C', '0', '0',
        'monitor:logininfor:list', 'logininfor', 'admin', '2025-03-14 17:16:17', '', NULL, '登录日志菜单');
INSERT INTO `sys_menu`
VALUES (1000, '用户查询', 100, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:query', '#', 'admin',
        '2025-03-14 17:16:18', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1001, '用户新增', 100, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:add', '#', 'admin',
        '2025-03-14 17:16:18', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1002, '用户修改', 100, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:edit', '#', 'admin',
        '2025-03-14 17:16:18', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1003, '用户删除', 100, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:remove', '#', 'admin',
        '2025-03-14 17:16:19', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1004, '用户导出', 100, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:export', '#', 'admin',
        '2025-03-14 17:16:19', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1005, '用户导入', 100, 6, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:import', '#', 'admin',
        '2025-03-14 17:16:19', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1006, '重置密码', 100, 7, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:resetPwd', '#', 'admin',
        '2025-03-14 17:16:19', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1007, '角色查询', 101, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:query', '#', 'admin',
        '2025-03-14 17:16:20', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1008, '角色新增', 101, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:add', '#', 'admin',
        '2025-03-14 17:16:20', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1009, '角色修改', 101, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:edit', '#', 'admin',
        '2025-03-14 17:16:20', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1010, '角色删除', 101, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:remove', '#', 'admin',
        '2025-03-14 17:16:21', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1011, '角色导出', 101, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:export', '#', 'admin',
        '2025-03-14 17:16:21', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1012, '菜单查询', 102, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:menu:query', '#', 'admin',
        '2025-03-14 17:16:21', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1013, '菜单新增', 102, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:menu:add', '#', 'admin',
        '2025-03-14 17:16:22', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1014, '菜单修改', 102, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:menu:edit', '#', 'admin',
        '2025-03-14 17:16:22', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1015, '菜单删除', 102, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:menu:remove', '#', 'admin',
        '2025-03-14 17:16:22', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1016, '部门查询', 103, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:dept:query', '#', 'admin',
        '2025-03-14 17:16:23', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1017, '部门新增', 103, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:dept:add', '#', 'admin',
        '2025-03-14 17:16:23', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1018, '部门修改', 103, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:dept:edit', '#', 'admin',
        '2025-03-14 17:16:23', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1019, '部门删除', 103, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:dept:remove', '#', 'admin',
        '2025-03-14 17:16:24', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1020, '岗位查询', 104, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:query', '#', 'admin',
        '2025-03-14 17:16:24', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1021, '岗位新增', 104, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:add', '#', 'admin',
        '2025-03-14 17:16:24', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1022, '岗位修改', 104, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:edit', '#', 'admin',
        '2025-03-14 17:16:25', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1023, '岗位删除', 104, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:remove', '#', 'admin',
        '2025-03-14 17:16:25', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1024, '岗位导出', 104, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:export', '#', 'admin',
        '2025-03-14 17:16:25', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1025, '字典查询', 105, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:query', '#', 'admin',
        '2025-03-14 17:16:25', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1026, '字典新增', 105, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:add', '#', 'admin',
        '2025-03-14 17:16:26', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1027, '字典修改', 105, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:edit', '#', 'admin',
        '2025-03-14 17:16:26', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1028, '字典删除', 105, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:remove', '#', 'admin',
        '2025-03-14 17:16:26', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1029, '字典导出', 105, 5, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:export', '#', 'admin',
        '2025-03-14 17:16:27', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1030, '参数查询', 106, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:query', '#', 'admin',
        '2025-03-14 17:16:27', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1031, '参数新增', 106, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:add', '#', 'admin',
        '2025-03-14 17:16:27', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1032, '参数修改', 106, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin',
        '2025-03-14 17:16:28', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1033, '参数删除', 106, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:remove', '#', 'admin',
        '2025-03-14 17:16:28', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1034, '参数导出', 106, 5, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:export', '#', 'admin',
        '2025-03-14 17:16:28', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1035, '公告查询', 107, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:notice:query', '#', 'admin',
        '2025-03-14 17:16:29', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1036, '公告新增', 107, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:notice:add', '#', 'admin',
        '2025-03-14 17:16:29', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1037, '公告修改', 107, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:notice:edit', '#', 'admin',
        '2025-03-14 17:16:29', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1038, '公告删除', 107, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:notice:remove', '#', 'admin',
        '2025-03-14 17:16:30', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1039, '操作查询', 500, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:query', '#', 'admin',
        '2025-03-14 17:16:30', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1040, '操作删除', 500, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:remove', '#', 'admin',
        '2025-03-14 17:16:30', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1041, '日志导出', 500, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:export', '#', 'admin',
        '2025-03-14 17:16:30', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1042, '登录查询', 501, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:query', '#', 'admin',
        '2025-03-14 17:16:31', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1043, '登录删除', 501, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:remove', '#', 'admin',
        '2025-03-14 17:16:31', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1044, '日志导出', 501, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:export', '#', 'admin',
        '2025-03-14 17:16:31', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1045, '账户解锁', 501, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:unlock', '#', 'admin',
        '2025-03-14 17:16:32', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1046, '在线查询', 109, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:online:query', '#', 'admin',
        '2025-03-14 17:16:32', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1047, '批量强退', 109, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:online:batchLogout', '#', 'admin',
        '2025-03-14 17:16:33', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1048, '单条强退', 109, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:online:forceLogout', '#', 'admin',
        '2025-03-14 17:16:33', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1049, '任务查询', 110, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:query', '#', 'admin',
        '2025-03-14 17:16:33', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1050, '任务新增', 110, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:add', '#', 'admin',
        '2025-03-14 17:16:34', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1051, '任务修改', 110, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:edit', '#', 'admin',
        '2025-03-14 17:16:34', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1052, '任务删除', 110, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:remove', '#', 'admin',
        '2025-03-14 17:16:34', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1053, '状态修改', 110, 5, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:changeStatus', '#', 'admin',
        '2025-03-14 17:16:34', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1054, '任务导出', 110, 6, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:export', '#', 'admin',
        '2025-03-14 17:16:35', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1055, '生成查询', 116, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:query', '#', 'admin',
        '2025-03-14 17:16:35', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1056, '生成修改', 116, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:edit', '#', 'admin',
        '2025-03-14 17:16:35', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1057, '生成删除', 116, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:remove', '#', 'admin',
        '2025-03-14 17:16:36', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1058, '导入代码', 116, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:import', '#', 'admin',
        '2025-03-14 17:16:36', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1059, '预览代码', 116, 5, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:preview', '#', 'admin',
        '2025-03-14 17:16:36', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1060, '生成代码', 116, 6, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:code', '#', 'admin',
        '2025-03-14 17:16:37', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1061, '错误日志', 108, 3, 'errorlog', 'monitor/errorlog/index', '', '', 1, 0, 'C', '0', '0', 'errorlog', 'bug',
        'admin', '2025-03-14 17:16:32', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2000, '基础数据', 0, 0, '/doc', NULL, NULL, '', 1, 0, 'M', '0', '0', NULL, '#', 'admin', '2025-03-14 17:34:17',
        '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2001, '订单管理', 0, 0, '/order', NULL, NULL, '', 1, 0, 'M', '0', '0', NULL, '#', 'admin',
        '2025-03-14 17:34:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2002, '客户管理', 2000, 1, 'customer', 'doc/customer/index', NULL, '', 1, 0, 'C', '0', '0', 'doc:customer:list',
        '#', 'admin', '2025-03-14 17:41:51', '', NULL, '客户管理菜单');
INSERT INTO `sys_menu`
VALUES (2003, '客户管理查询', 2002, 1, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'doc:customer:query', '#', 'admin',
        '2025-03-14 17:41:52', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2004, '客户管理新增', 2002, 2, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'doc:customer:add', '#', 'admin',
        '2025-03-14 17:41:52', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2005, '客户管理修改', 2002, 3, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'doc:customer:edit', '#', 'admin',
        '2025-03-14 17:41:52', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2006, '客户管理删除', 2002, 4, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'doc:customer:remove', '#', 'admin',
        '2025-03-14 17:41:53', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2007, '客户管理导出', 2002, 5, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'doc:customer:export', '#', 'admin',
        '2025-03-14 17:41:53', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2008, '订单管理', 2001, 1, 'order', 'order/order/index', NULL, '', 1, 0, 'C', '0', '0', 'order:order:list', '#',
        'admin', '2025-03-14 17:42:00', '', NULL, '订单管理菜单');
INSERT INTO `sys_menu`
VALUES (2009, '订单管理查询', 2008, 1, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'order:order:query', '#', 'admin',
        '2025-03-14 17:42:01', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2010, '订单管理新增', 2008, 2, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'order:order:add', '#', 'admin',
        '2025-03-14 17:42:01', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2011, '订单管理修改', 2008, 3, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'order:order:edit', '#', 'admin',
        '2025-03-14 17:42:01', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2012, '订单管理删除', 2008, 4, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'order:order:remove', '#', 'admin',
        '2025-03-14 17:42:02', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2013, '订单管理导出', 2008, 5, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'order:order:export', '#', 'admin',
        '2025-03-14 17:42:02', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2014, '产品管理', 2000, 1, 'product', 'doc/product/index', NULL, '', 1, 0, 'C', '0', '0', 'doc:product:list',
        '#', 'admin', '2025-03-14 17:42:15', '', NULL, '产品管理菜单');
INSERT INTO `sys_menu`
VALUES (2015, '产品管理查询', 2014, 1, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'doc:product:query', '#', 'admin',
        '2025-03-14 17:42:16', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2016, '产品管理新增', 2014, 2, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'doc:product:add', '#', 'admin',
        '2025-03-14 17:42:17', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2017, '产品管理修改', 2014, 3, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'doc:product:edit', '#', 'admin',
        '2025-03-14 17:42:17', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2018, '产品管理删除', 2014, 4, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'doc:product:remove', '#', 'admin',
        '2025-03-14 17:42:17', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2019, '产品管理导出', 2014, 5, '#', '', NULL, '', 1, 0, 'F', '0', '0', 'doc:product:export', '#', 'admin',
        '2025-03-14 17:42:18', '', NULL, '');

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
  AUTO_INCREMENT = 10
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '通知公告表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_notice
-- ----------------------------
INSERT INTO `sys_notice`
VALUES (1, '温馨提醒：2018-07-01 谷雨新版本发布啦', '2', 0xE696B0E78988E69CACE58685E5AEB9, '0', 'admin',
        '2025-03-14 17:17:28', '', NULL, '管理员');
INSERT INTO `sys_notice`
VALUES (2, '维护通知：2018-07-01 谷雨系统凌晨维护', '1', 0xE7BBB4E68AA4E58685E5AEB9, '0', 'admin', '2025-03-14 17:17:29',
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
  AUTO_INCREMENT = 128
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '操作日志记录'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------
INSERT INTO `sys_oper_log`
VALUES (100, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin',
        '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP',
        '{\"tables\":\"cy_order_product,cy_customer_refund,cy_order,cy_customer_after,cy_customer_follow,cy_customer,cy_product_spec,cy_product\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 17:30:39', 16318);
INSERT INTO `sys_oper_log`
VALUES (101, '代码生成', 3, 'com.ruoyi.generator.controller.GenController.remove()', 'DELETE', 1, 'admin', '研发部门',
        '/tool/gen/8,7,6,5,4,3,2,1', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2025-03-14 17:32:13', 374);
INSERT INTO `sys_oper_log`
VALUES (102, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin',
        '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP',
        '{\"tables\":\"cy_product,cy_product_spec,cy_customer,cy_customer_follow,cy_customer_after,cy_customer_refund,cy_order,cy_order_product\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 17:32:38', 16157);
INSERT INTO `sys_oper_log`
VALUES (103, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"customer\",\"className\":\"Customer\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":172,\"columnName\":\"id\",\"columnType\":\"bigint(20) unsigned\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:23\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"编码\",\"columnId\":173,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:23\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":174,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Phone\",\"columnComment\":\"电话\",\"columnId\":175,\"columnName\":\"phone\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"phone\",\"javaType\":\"String\",\"list\":true,\"p',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 17:33:33', 2006);
INSERT INTO `sys_oper_log`
VALUES (104, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"基础数据\",\"menuType\":\"M\",\"orderNum\":0,\"params\":{},\"parentId\":0,\"path\":\"/doc\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 17:34:17', 132);
INSERT INTO `sys_oper_log`
VALUES (105, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"订单管理\",\"menuType\":\"M\",\"orderNum\":0,\"params\":{},\"parentId\":0,\"path\":\"/order\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 17:34:38', 128);
INSERT INTO `sys_oper_log`
VALUES (106, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"customer\",\"className\":\"Customer\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":172,\"columnName\":\"id\",\"columnType\":\"bigint(20) unsigned\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:23\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2025-03-14 17:33:31\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"编码\",\"columnId\":173,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:23\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2025-03-14 17:33:31\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":174,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"updateTime\":\"2025-03-14 17:33:31\",\"usableColumn\":false},{\"capJavaField\":\"Phone\",\"columnComment\":\"电话\",\"columnId\":175,\"columnName\":\"phone\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:23\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isL',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 17:34:58', 2161);
INSERT INTO `sys_oper_log`
VALUES (107, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"product_spec\",\"className\":\"ProductSpec\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":325,\"columnName\":\"id\",\"columnType\":\"bigint(20) unsigned\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:37\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":16,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"编码\",\"columnId\":326,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:37\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":16,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"产品编号\",\"columnId\":327,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":16,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductName\",\"columnComment\":\"产品名称\",\"columnId\":328,\"columnName\":\"product_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"prod',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 17:35:41', 1778);
INSERT INTO `sys_oper_log`
VALUES (108, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"product\",\"className\":\"Product\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":310,\"columnName\":\"id\",\"columnType\":\"bigint(20) unsigned\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:35\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":15,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"编码\",\"columnId\":311,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:35\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":15,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":312,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":15,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"SpecModal\",\"columnComment\":\"规格模版\",\"columnId\":313,\"columnName\":\"spec_modal\",\"columnType\":\"varchar(512)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"textarea\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"specModal\",\"javaType\":\"Str',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 17:36:14', 1509);
INSERT INTO `sys_oper_log`
VALUES (109, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"customer_refund\",\"className\":\"CustomerRefund\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":231,\"columnName\":\"id\",\"columnType\":\"bigint(20) unsigned\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:28\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"编码\",\"columnId\":232,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:28\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":233,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:28\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"customerId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerName\",\"columnComment\":\"客户名称\",\"columnId\":234,\"columnName\":\"customer_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:28\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"java',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 17:36:42', 1726);
INSERT INTO `sys_oper_log`
VALUES (110, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"customer_follow\",\"className\":\"CustomerFollow\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":212,\"columnName\":\"id\",\"columnType\":\"bigint(20) unsigned\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:26\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":11,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"编码\",\"columnId\":213,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:26\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":11,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Status\",\"columnComment\":\"状态\",\"columnId\":214,\"columnName\":\"status\",\"columnType\":\"varchar(32)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:26\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"radio\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"status\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":11,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":215,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:27\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"customerI',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 17:37:08', 1885);
INSERT INTO `sys_oper_log`
VALUES (111, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"customer_after\",\"className\":\"CustomerAfter\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":193,\"columnName\":\"id\",\"columnType\":\"bigint(20) unsigned\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:25\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"编码\",\"columnId\":194,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:25\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerId\",\"columnComment\":\"客户编号\",\"columnId\":195,\"columnName\":\"customer_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:25\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"customerId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CustomerName\",\"columnComment\":\"客户名称\",\"columnId\":196,\"columnName\":\"customer_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:25\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaFi',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 17:37:31', 1804);
INSERT INTO `sys_oper_log`
VALUES (112, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"order_product\",\"className\":\"OrderProduct\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":286,\"columnName\":\"id\",\"columnType\":\"bigint(20) unsigned\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:33\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"编码\",\"columnId\":287,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:33\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"OrderId\",\"columnComment\":\"订单编号\",\"columnId\":288,\"columnName\":\"order_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:33\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"orderId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"产品编号\",\"columnId\":289,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:33\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"j',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 17:38:13', 2289);
INSERT INTO `sys_oper_log`
VALUES (113, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"order\",\"className\":\"Order\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"编号\",\"columnId\":250,\"columnName\":\"id\",\"columnType\":\"bigint(20) unsigned\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:30\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Code\",\"columnComment\":\"编码\",\"columnId\":251,\"columnName\":\"code\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:30\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"code\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Type\",\"columnComment\":\"订单类型\",\"columnId\":252,\"columnName\":\"type\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:30\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"type\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"SerialNumber\",\"columnComment\":\"单号\",\"columnId\":253,\"columnName\":\"serial_number\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:32:30\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"serialNumber\",\"javaType\":\"St',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 17:38:40', 3166);
INSERT INTO `sys_oper_log`
VALUES (114, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP',
        '{\"tables\":\"cy_product_spec,cy_product,cy_order_product,cy_order,cy_customer_refund,cy_customer_follow,cy_customer_after,cy_customer\"}',
        NULL, 0, NULL, '2025-03-14 17:38:44', 679);
INSERT INTO `sys_oper_log`
VALUES (115, '产品管理', 1, 'com.ruoyi.doc.controller.ProductController.add()', 'POST', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"params\":{},\"productSpecList\":[],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"材料厚度(mm)\\\",\\\"立柱高度(mm)\\\",\\\"价位(元)\\\",\\\"底脚几个(元)\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 17:53:37\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 17:53:36', 243);
INSERT INTO `sys_oper_log`
VALUES (116, '产品管理', 2, 'com.ruoyi.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"材料厚度(mm)\\\",\\\"立柱高度(mm)\\\",\\\"价位(元)\\\",\\\"底脚价格(元)\\\"]\",\"status\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 17:54:35\",\"version\":1}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 17:54:35', 296);
INSERT INTO `sys_oper_log`
VALUES (117, '产品管理', 2, 'com.ruoyi.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"name\":\"90*70\",\"params\":{},\"price\":null,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"材料厚度(mm)\\\":\\\"1.5\\\",\\\"立柱高度(mm)\\\":\\\"3225\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"3\\\"}\",\"unitWeight\":null,\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 17:55:18\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"材料厚度(mm)\\\",\\\"立柱高度(mm)\\\",\\\"价位(元)\\\",\\\"底脚价格(元)\\\"]\",\"status\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 17:55:18\",\"version\":1}',
        NULL, 1,
        '\r\n### Error updating database.  Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'del_flag\' cannot be null\r\n### The error may exist in file [F:\\WorkSpace\\caiyun-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\doc\\ProductMapper.xml]\r\n### The error may involve defaultParameterMap\r\n### The error occurred while setting parameters\r\n### SQL: insert into cy_product_spec( id, code, product_id, product_name, name, settle, price, unit_weight, status, remark, metadata, tenant_id, version, del_flag, create_by, create_time, update_by, update_time) values                  ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)\r\n### Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'del_flag\' cannot be null\n; Column \'del_flag\' cannot be null; nested exception is java.sql.SQLIntegrityConstraintViolationException: Column \'del_flag\' cannot be null',
        '2025-03-14 17:55:17', 349);
INSERT INTO `sys_oper_log`
VALUES (118, '产品管理', 2, 'com.ruoyi.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"name\":\"90*70\",\"params\":{},\"price\":51.38,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"材料厚度(mm)\\\":\\\"1.5\\\",\\\"立柱高度(mm)\\\":\\\"3225\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"3\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 17:55:30\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"材料厚度(mm)\\\",\\\"立柱高度(mm)\\\",\\\"价位(元)\\\",\\\"底脚价格(元)\\\"]\",\"status\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 17:55:30\",\"version\":1}',
        NULL, 1,
        '\r\n### Error updating database.  Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'del_flag\' cannot be null\r\n### The error may exist in file [F:\\WorkSpace\\caiyun-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\doc\\ProductMapper.xml]\r\n### The error may involve defaultParameterMap\r\n### The error occurred while setting parameters\r\n### SQL: insert into cy_product_spec( id, code, product_id, product_name, name, settle, price, unit_weight, status, remark, metadata, tenant_id, version, del_flag, create_by, create_time, update_by, update_time) values                  ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)\r\n### Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'del_flag\' cannot be null\n; Column \'del_flag\' cannot be null; nested exception is java.sql.SQLIntegrityConstraintViolationException: Column \'del_flag\' cannot be null',
        '2025-03-14 17:55:30', 310);
INSERT INTO `sys_oper_log`
VALUES (119, '产品管理', 2, 'com.ruoyi.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"name\":\"90*70\",\"params\":{},\"price\":51.38,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"材料厚度(mm)\\\":\\\"1.5\\\",\\\"立柱高度(mm)\\\":\\\"3225\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"3\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 17:55:36\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"材料厚度(mm)\\\",\\\"立柱高度(mm)\\\",\\\"价位(元)\\\",\\\"底脚价格(元)\\\"]\",\"status\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 17:55:36\",\"version\":1}',
        NULL, 1,
        '\r\n### Error updating database.  Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'del_flag\' cannot be null\r\n### The error may exist in file [F:\\WorkSpace\\caiyun-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\doc\\ProductMapper.xml]\r\n### The error may involve defaultParameterMap\r\n### The error occurred while setting parameters\r\n### SQL: insert into cy_product_spec( id, code, product_id, product_name, name, settle, price, unit_weight, status, remark, metadata, tenant_id, version, del_flag, create_by, create_time, update_by, update_time) values                  ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)\r\n### Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'del_flag\' cannot be null\n; Column \'del_flag\' cannot be null; nested exception is java.sql.SQLIntegrityConstraintViolationException: Column \'del_flag\' cannot be null',
        '2025-03-14 17:55:36', 288);
INSERT INTO `sys_oper_log`
VALUES (120, '产品管理', 2, 'com.ruoyi.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"name\":\"90*70\",\"params\":{},\"price\":51.38,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"材料厚度(mm)\\\":\\\"1.5\\\",\\\"立柱高度(mm)\\\":\\\"3225\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"3\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 17:55:56\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"材料厚度(mm)\\\",\\\"立柱高度(mm)\\\",\\\"价位(元)\\\",\\\"底脚价格(元)\\\"]\",\"status\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 17:55:56\",\"version\":1}',
        NULL, 1,
        '\r\n### Error updating database.  Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'del_flag\' cannot be null\r\n### The error may exist in file [F:\\WorkSpace\\caiyun-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\doc\\ProductMapper.xml]\r\n### The error may involve defaultParameterMap\r\n### The error occurred while setting parameters\r\n### SQL: insert into cy_product_spec( id, code, product_id, product_name, name, settle, price, unit_weight, status, remark, metadata, tenant_id, version, del_flag, create_by, create_time, update_by, update_time) values                  ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)\r\n### Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'del_flag\' cannot be null\n; Column \'del_flag\' cannot be null; nested exception is java.sql.SQLIntegrityConstraintViolationException: Column \'del_flag\' cannot be null',
        '2025-03-14 17:55:55', 300);
INSERT INTO `sys_oper_log`
VALUES (121, '产品管理', 2, 'com.ruoyi.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"name\":\"90*70\",\"params\":{},\"price\":51.38,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"材料厚度(mm)\\\":\\\"1.5\\\",\\\"立柱高度(mm)\\\":\\\"3225\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"3\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 17:56:00\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"材料厚度(mm)\\\",\\\"立柱高度(mm)\\\",\\\"价位(元)\\\",\\\"底脚价格(元)\\\"]\",\"status\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 17:56:00\",\"version\":1}',
        NULL, 1,
        '\r\n### Error updating database.  Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'del_flag\' cannot be null\r\n### The error may exist in file [F:\\WorkSpace\\caiyun-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\doc\\ProductMapper.xml]\r\n### The error may involve defaultParameterMap\r\n### The error occurred while setting parameters\r\n### SQL: insert into cy_product_spec( id, code, product_id, product_name, name, settle, price, unit_weight, status, remark, metadata, tenant_id, version, del_flag, create_by, create_time, update_by, update_time) values                  ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)\r\n### Cause: java.sql.SQLIntegrityConstraintViolationException: Column \'del_flag\' cannot be null\n; Column \'del_flag\' cannot be null; nested exception is java.sql.SQLIntegrityConstraintViolationException: Column \'del_flag\' cannot be null',
        '2025-03-14 17:56:00', 286);
INSERT INTO `sys_oper_log`
VALUES (122, '产品管理', 2, 'com.ruoyi.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"operationFormula\":\"\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"name\":\"90*70\",\"params\":{},\"price\":51.38,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"材料厚度(mm)\\\":\\\"1.5\\\",\\\"立柱高度(mm)\\\":\\\"3225\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"3\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 17:58:18\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"材料厚度(mm)\\\",\\\"立柱高度(mm)\\\",\\\"价位(元)\\\",\\\"底脚价格(元)\\\"]\",\"status\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 17:58:18\",\"version\":2}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 17:58:17', 462);
INSERT INTO `sys_oper_log`
VALUES (123, '产品管理', 2, 'com.ruoyi.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"operationFormula\":\"(钢材比重 * 开料尺寸 * 材料厚度(mm) * 立柱高度(mm)) / 1000000000 * 价位(元) + (底脚价格)\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"id\":1,\"name\":\"90*70\",\"params\":{},\"price\":51.38,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"材料厚度(mm)\\\":\\\"1.5\\\",\\\"立柱高度(mm)\\\":\\\"3225\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"3\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 18:00:15\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"材料厚度(mm)\\\",\\\"立柱高度(mm)\\\",\\\"价位(元)\\\",\\\"底脚价格(元)\\\"]\",\"status\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 18:00:15\",\"version\":3}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 18:00:15', 445);
INSERT INTO `sys_oper_log`
VALUES (124, '产品管理', 2, 'com.ruoyi.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"operationFormula\":\"(钢材比重 * 开料尺寸 * 材料厚度(mm) * 立柱高度(mm)) / 1000000000 * 价位(元) + (底脚价格)\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"id\":1,\"name\":\"90*70\",\"params\":{},\"price\":51.38,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"材料厚度(mm)\\\":\\\"1.5\\\",\\\"立柱高度(mm)\\\":\\\"3225\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"3\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 18:01:31\"},{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"name\":\"90*140\",\"params\":{},\"price\":147.51,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"材料厚度(mm)\\\":\\\"2\\\",\\\"立柱高度(mm)\\\":\\\"3500\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"7.5\\\"}\",\"unitWeight\":27.78,\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 18:01:31\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"材料厚度(mm)\\\",\\\"立柱高度(mm)\\\",\\\"价位(元)\\\",\\\"底脚价格(元)\\\"]\",\"status\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 18:01:31\",\"version\":4}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 18:01:31', 386);
INSERT INTO `sys_oper_log`
VALUES (125, '产品管理', 2, 'com.ruoyi.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"operationFormula\":\"(钢材比重 * 开料尺寸 * 材料厚度(mm) * 立柱高度(mm)) / 1000000000 * 价位(元) + (底脚价格)\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"id\":1,\"name\":\"90*70\",\"params\":{},\"price\":51.38,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"材料厚度(mm)\\\":\\\"1.5\\\",\\\"立柱高度(mm)\\\":\\\"3225\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"3\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 18:02:17\"},{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"id\":2,\"name\":\"90*140\",\"params\":{},\"price\":147.51,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"材料厚度(mm)\\\":\\\"2\\\",\\\"立柱高度(mm)\\\":\\\"3500\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"7.5\\\"}\",\"unitWeight\":27.78,\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 18:02:17\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"材料厚度(mm)\\\",\\\"立柱高度(mm)\\\",\\\"价位(元)\\\",\\\"底脚价格(元)\\\"]\",\"status\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 18:02:17\",\"version\":5}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 18:02:17', 381);
INSERT INTO `sys_oper_log`
VALUES (126, '产品管理', 1, 'com.ruoyi.doc.controller.ProductController.add()', 'POST', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 18:05:06\",\"id\":2,\"name\":\"立柱片\",\"params\":{},\"productSpecList\":[],\"specModal\":\"[\\\"钢材比重\\\",\\\"立柱片宽度(mm)\\\",\\\"立柱片高度(mm)\\\",\\\"材料厚度(mm)\\\",\\\"横撑数量\\\",\\\"斜撑数量\\\",\\\"价位(元)\\\",\\\"副横杆数量\\\",\\\"副横杆宽度\\\",\\\"副横杆高度\\\",\\\"立柱片数量\\\",\\\"总价\\\"]\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 18:05:06\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 18:05:05', 270);
INSERT INTO `sys_oper_log`
VALUES (127, '产品管理', 2, 'com.ruoyi.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"id\":1,\"name\":\"单立柱  合抱立柱\",\"operationFormula\":\"[{\\\"name\\\":\\\"价格(元)\\\",\\\"expression\\\":\\\"(钢材比重 * 开料尺寸 * 材料厚度(mm) * 立柱高度(mm)) / 1000000000 * 价位(元) + (底脚价格)\\\",\\\"description\\\":\\\"计算价格\\\"}]\",\"params\":{},\"productSpecList\":[{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"id\":1,\"name\":\"90*70\",\"params\":{},\"price\":51.38,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"材料厚度(mm)\\\":\\\"1.5\\\",\\\"立柱高度(mm)\\\":\\\"3225\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"3\\\"}\",\"unitWeight\":9.7,\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 18:29:22\"},{\"createBy\":\"admin\",\"createTime\":\"2025-03-14 17:53:37\",\"delFlag\":\"0\",\"id\":2,\"name\":\"90*140\",\"params\":{},\"price\":147.51,\"productId\":1,\"productName\":\"单立柱  合抱立柱\",\"remark\":\"\",\"settle\":\"{\\\"钢材比重\\\":\\\"7.85\\\",\\\"开料尺寸\\\":\\\"245\\\",\\\"材料厚度(mm)\\\":\\\"2\\\",\\\"立柱高度(mm)\\\":\\\"3500\\\",\\\"价位(元)\\\":\\\"5200\\\",\\\"底脚价格(元)\\\":\\\"7.5\\\"}\",\"unitWeight\":27.78,\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 18:29:22\"}],\"specModal\":\"[\\\"钢材比重\\\",\\\"开料尺寸\\\",\\\"材料厚度(mm)\\\",\\\"立柱高度(mm)\\\",\\\"价位(元)\\\",\\\"底脚价格(元)\\\",\\\"价格(元)\\\",\\\"单重(kg)\\\"]\",\"status\":\"\",\"updateBy\":\"admin\",\"updateTime\":\"2025-03-14 18:29:22\",\"version\":6}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2025-03-14 18:29:22', 442);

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
VALUES (1, 'ceo', '董事长', 1, '0', 'admin', '2025-03-14 17:16:07', '', NULL, '');
INSERT INTO `sys_post`
VALUES (2, 'se', '项目经理', 2, '0', 'admin', '2025-03-14 17:16:07', '', NULL, '');
INSERT INTO `sys_post`
VALUES (3, 'hr', '人力资源', 3, '0', 'admin', '2025-03-14 17:16:08', '', NULL, '');
INSERT INTO `sys_post`
VALUES (4, 'user', '普通员工', 4, '0', 'admin', '2025-03-14 17:16:08', '', NULL, '');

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
  AUTO_INCREMENT = 100
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '角色信息表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role`
VALUES (1, '超级管理员', 'admin', 1, '1', 1, 1, '0', '0', 'admin', '2025-03-14 17:16:09', '', NULL, '超级管理员');
INSERT INTO `sys_role`
VALUES (2, '普通角色', 'common', 2, '2', 1, 1, '0', '0', 'admin', '2025-03-14 17:16:09', '', NULL, '普通角色');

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
  ROW_FORMAT = DYNAMIC;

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
  AUTO_INCREMENT = 100
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '用户信息表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user`
VALUES (1, NULL, 103, 'admin', '管理员', '00', 'peng_hongru@163.com', '15888888888', '1', '',
        '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2025-03-14 17:29:42',
        'admin', '2025-03-14 17:16:06', '', '2025-03-14 17:29:40', '管理员');
INSERT INTO `sys_user`
VALUES (2, NULL, 105, 'test', '测试员', '00', 'peng_hongru@163.com', '15666666666', '1', '',
        '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2025-03-14 17:16:06',
        'admin', '2025-03-14 17:16:06', '', NULL, '测试员');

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
