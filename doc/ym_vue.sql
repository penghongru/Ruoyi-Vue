/*
 Navicat Premium Data Transfer

 Source Server         : 本地MySQL
 Source Server Type    : MySQL
 Source Server Version : 50744
 Source Host           : 127.0.0.1:3306
 Source Schema         : ym_vue

 Target Server Type    : MySQL
 Target Server Version : 50744
 File Encoding         : 65001

 Date: 23/07/2024 15:23:42
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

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
  AUTO_INCREMENT = 26
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of gen_table
-- ----------------------------
INSERT INTO `gen_table`
VALUES (1, 'ym_distribution', '配货表', NULL, NULL, 'Distribution', 'crud', 'element-ui', 'com.ruoyi.distribution',
        'distribution', 'distribution', '配货', 'hongru', '0', '/', '{\"parentMenuId\":\"2002\"}', 'admin',
        '2024-07-10 03:25:11', '', '2024-07-18 15:46:47', NULL);
INSERT INTO `gen_table`
VALUES (2, 'ym_distribution_settle', '配货设置表', NULL, NULL, 'DistributionSettle', 'crud', 'element-ui',
        'com.ruoyi.distribution', 'distribution', 'distribution_settle', '配货设置', 'hongru', '0', '/',
        '{\"parentMenuId\":\"2002\"}', 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:53:11', NULL);
INSERT INTO `gen_table`
VALUES (3, 'ym_order', '订单表', 'ym_order_detail', 'order_id', 'Order', 'sub', 'element-ui', 'com.ruoyi.order',
        'order', 'order', '订单', 'hongru', '0', '/', '{\"parentMenuId\":\"2001\"}', 'admin', '2024-07-10 03:25:11', '',
        '2024-07-18 21:37:16', NULL);
INSERT INTO `gen_table`
VALUES (4, 'ym_order_detail', '订单详情表', NULL, NULL, 'OrderDetail', 'crud', 'element-ui', 'com.ruoyi.business',
        'business', 'detail', '订单详情', 'hongru', '0', '/', '{}', 'admin', '2024-07-10 03:25:11', '',
        '2024-07-10 10:14:56', NULL);
INSERT INTO `gen_table`
VALUES (5, 'ym_order_write_off', '订单冲销表', NULL, NULL, 'OrderWriteOff', 'crud', 'element-ui', 'com.ruoyi.order',
        'order', 'order_write_off', '订单冲销', 'hongru', '0', '/', '{\"parentMenuId\":\"2001\"}', 'admin',
        '2024-07-10 03:25:11', '', '2024-07-10 04:52:21', NULL);
INSERT INTO `gen_table`
VALUES (6, 'ym_outbound', '出库表', 'ym_outbound_detail', 'outbound_id', 'Outbound', 'sub', 'element-ui',
        'com.ruoyi.storage', 'storage', 'outbound', '出库', 'hongru', '0', '/', '{\"parentMenuId\":\"2003\"}', 'admin',
        '2024-07-10 03:25:11', '', '2024-07-19 13:05:59', NULL);
INSERT INTO `gen_table`
VALUES (7, 'ym_outbound_detail', '出库详情表', NULL, NULL, 'OutboundDetail', 'crud', 'element-ui', 'com.ruoyi.business',
        'business', 'detail', '入库详情', 'hongru', '0', '/', '{}', 'admin', '2024-07-10 03:25:11', '',
        '2024-07-10 07:01:00', NULL);
INSERT INTO `gen_table`
VALUES (8, 'ym_packing', '装箱表', 'ym_packing_detail', 'packing_id', 'Packing', 'sub', 'element-ui',
        'com.ruoyi.storage', 'storage', 'packing', '装箱', 'hongru', '0', '/', '{\"parentMenuId\":\"2003\"}', 'admin',
        '2024-07-10 03:25:11', '', '2024-07-10 07:08:32', NULL);
INSERT INTO `gen_table`
VALUES (9, 'ym_packing_detail', '装箱详情表', NULL, NULL, 'PackingDetail', 'crud', 'element-ui', 'com.ruoyi.business',
        'business', 'detail', '装箱详情', 'hongru', '0', '/', '{}', 'admin', '2024-07-10 03:25:11', '',
        '2024-07-10 07:01:45', NULL);
INSERT INTO `gen_table`
VALUES (10, 'ym_product', '商品表', NULL, NULL, 'Product', 'crud', 'element-ui', 'com.ruoyi.doc', 'doc', 'product',
        '商品', 'hongru', '0', '/', '{\"parentMenuId\":2000}', 'admin', '2024-07-10 03:25:12', '',
        '2024-07-10 03:27:23', NULL);
INSERT INTO `gen_table`
VALUES (11, 'ym_product_category', '商品分类表', NULL, NULL, 'ProductCategory', 'crud', 'element-ui', 'com.ruoyi.doc',
        'doc', 'product_category', '商品分类', 'hongru', '0', '/', '{\"parentMenuId\":2000}', 'admin',
        '2024-07-10 03:25:12', '', '2024-07-10 03:26:28', NULL);
INSERT INTO `gen_table`
VALUES (12, 'ym_product_type', '商品类别表', NULL, NULL, 'ProductType', 'crud', 'element-ui', 'com.ruoyi.doc', 'doc',
        'product_type', '商品类别', 'hongru', '0', '/', '{\"parentMenuId\":\"2000\"}', 'admin', '2024-07-10 03:25:12',
        '', '2024-07-10 03:26:34', NULL);
INSERT INTO `gen_table`
VALUES (13, 'ym_purchase', '采购单表', 'ym_purchase_detail', 'purchase_id', 'Purchase', 'sub', 'element-ui',
        'com.ruoyi.order', 'order', 'purchase', '采购单', 'hongru', '0', '/', '{\"parentMenuId\":\"2001\"}', 'admin',
        '2024-07-10 03:25:12', '', '2024-07-19 10:46:17', NULL);
INSERT INTO `gen_table`
VALUES (14, 'ym_purchase_detail', '采购单详情表', NULL, NULL, 'PurchaseDetail', 'crud', 'element-ui',
        'com.ruoyi.business', 'business', 'detail', '采购单详情', 'hongru', '0', '/', '{}', 'admin',
        '2024-07-10 03:25:12', '', '2024-07-19 10:52:45', NULL);
INSERT INTO `gen_table`
VALUES (15, 'ym_purchase_write_off', '采购冲销表', NULL, NULL, 'PurchaseWriteOff', 'crud', 'element-ui',
        'com.ruoyi.order', 'order', 'purchase_write_off', '采购冲销', 'hongru', '0', '/', '{\"parentMenuId\":2001}',
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14', NULL);
INSERT INTO `gen_table`
VALUES (16, 'ym_returned', '退货表', 'ym_returned_detail', 'returned_id', 'Returned', 'sub', 'element-ui',
        'com.ruoyi.storage', 'storage', 'returned', '退货', 'hongru', '0', '/', '{\"parentMenuId\":\"2003\"}', 'admin',
        '2024-07-10 03:25:12', '', '2024-07-19 13:24:39', NULL);
INSERT INTO `gen_table`
VALUES (17, 'ym_returned_detail', '退货详情表', '', '', 'ReturnedDetail', 'crud', 'element-ui', 'com.ruoyi.storage',
        'storage', 'detail', '退货详情', 'hongru', '0', '/', '{\"parentMenuId\":\"2003\"}', 'admin',
        '2024-07-10 03:25:12', '', '2024-07-10 07:02:56', NULL);
INSERT INTO `gen_table`
VALUES (18, 'ym_storage', '入库表', 'ym_storage_detail', 'storage_id', 'Storage', 'sub', 'element-ui',
        'com.ruoyi.storage', 'storage', 'storage', '入库', 'hongru', '0', '/', '{\"parentMenuId\":\"2003\"}', 'admin',
        '2024-07-10 03:25:12', '', '2024-07-19 11:31:56', NULL);
INSERT INTO `gen_table`
VALUES (19, 'ym_storage_detail', '入库详情表', NULL, NULL, 'StorageDetail', 'crud', 'element-ui', 'com.ruoyi.business',
        'business', 'detail', '入库详情', 'hongru', '0', '/', '{}', 'admin', '2024-07-10 03:25:12', '',
        '2024-07-10 07:00:06', NULL);
INSERT INTO `gen_table`
VALUES (20, 'ym_store', '店铺表', 'ym_store_product', 'store_id', 'Store', 'sub', 'element-ui', 'com.ruoyi.doc', 'doc',
        'store', '店铺', 'hongru', '0', '/', '{\"parentMenuId\":\"2000\"}', 'admin', '2024-07-10 03:25:12', '',
        '2024-07-10 03:34:22', NULL);
INSERT INTO `gen_table`
VALUES (21, 'ym_store_product', '店铺商品表', NULL, NULL, 'StoreProduct', 'crud', 'element-ui', 'com.ruoyi.business',
        'business', 'product', '店铺商品', 'hongru', '0', '/', '{}', 'admin', '2024-07-10 03:25:12', '',
        '2024-07-10 03:28:07', NULL);
INSERT INTO `gen_table`
VALUES (22, 'ym_storehouse', '仓库表', 'ym_storehouse_stock', 'storehouse_id', 'Storehouse', 'sub', 'element-ui',
        'com.ruoyi.storage', 'storage', 'storehouse', '仓库', 'hongru', '0', '/', '{\"parentMenuId\":2003}', 'admin',
        '2024-07-10 03:25:12', '', '2024-07-10 06:59:34', NULL);
INSERT INTO `gen_table`
VALUES (24, 'ym_supplier', '供应商表', NULL, NULL, 'Supplier', 'crud', 'element-ui', 'com.ruoyi.doc', 'doc', 'supplier',
        '供应商', 'hongru', '0', '/', '{\"parentMenuId\":2000}', 'admin', '2024-07-10 03:25:12', '',
        '2024-07-10 03:29:02', NULL);
INSERT INTO `gen_table`
VALUES (25, 'ym_storehouse_stock', '库存表', NULL, NULL, 'StorehouseStock', 'crud', 'element-ui', 'com.ruoyi.business',
        'business', 'stock', '库存', 'hongru', '0', '/', '{}', 'admin', '2024-07-10 06:57:56', '',
        '2024-07-10 06:58:59', NULL);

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
  AUTO_INCREMENT = 413
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表字段'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------
INSERT INTO `gen_table_column`
VALUES (1, 1, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (2, 1, 'storehouse_id', '仓库id', 'bigint(20)', 'Long', 'storehouseId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (3, 1, 'storehouse_name', '仓库名称', 'varchar(64)', 'String', 'storehouseName', '0', '0', '0', '1', '1', '1',
        '1', 'LIKE', 'input', '', 4, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (4, 1, 'order_id', '订单id', 'bigint(20)', 'Long', 'orderId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input',
        '', 5, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (5, 1, 'order_no', '订单编号', 'varchar(64)', 'String', 'orderNo', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 6, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (6, 1, 'distribution_type', '配货方式', 'varchar(4)', 'String', 'distributionType', '0', '0', '1', '1', '1', '1',
        '1', 'EQ', 'select', 'ym_distribution_deliver_method', 7, 'admin', '2024-07-10 03:25:11', '',
        '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (7, 1, 'response_id', '负责人id', 'bigint(20)', 'Long', 'responseId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 8, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (8, 1, 'response_name', '负责人名称', 'varchar(64)', 'String', 'responseName', '0', '0', '1', '1', '1', '1', '1',
        'LIKE', 'input', '', 9, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (9, 1, 'product_id', '商品id', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 10, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (10, 1, 'store_sku', '店铺SKU', 'varchar(64)', 'String', 'storeSku', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 11, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (11, 1, 'sku', 'sku', 'varchar(64)', 'String', 'sku', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 12,
        'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (12, 1, 'product_no', '商品编号', 'varchar(64)', 'String', 'productNo', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 13, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (13, 1, 'jan', '正规JAN', 'varchar(64)', 'String', 'jan', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '',
        14, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (14, 1, 'unit_price', '单价', 'double', 'Long', 'unitPrice', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 15, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (15, 1, 'year', '年份', 'varchar(64)', 'String', 'year', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        16, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (16, 1, 'type_id', '类别id', 'bigint(20)', 'Long', 'typeId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 17, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (17, 1, 'type_name', '类别名称', 'varchar(64)', 'String', 'typeName', '0', '0', '0', '1', '1', '1', '1', 'LIKE',
        'input', '', 18, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (18, 1, 'category_id', '分类id', 'bigint(20)', 'Long', 'categoryId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 19, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (19, 1, 'category_name', '分类名称', 'varchar(64)', 'String', 'categoryName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 20, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (20, 1, 'img', '图片', 'longtext', 'String', 'img', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 21,
        'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (21, 1, 'count', '数量', 'double', 'Long', 'count', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 22,
        'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (22, 1, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 23, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (23, 1, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 24, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (24, 1, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, '1',
        'BETWEEN', 'datetime', '', 25, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (25, 1, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 26, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (26, 1, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 27, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 15:46:47');
INSERT INTO `gen_table_column`
VALUES (27, 2, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:53:11');
INSERT INTO `gen_table_column`
VALUES (28, 2, 'start_day', '订单开始天数', 'double', 'Long', 'startDay', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 2, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:53:11');
INSERT INTO `gen_table_column`
VALUES (29, 2, 'end_day', '订单结束天数', 'double', 'Long', 'endDay', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input',
        '', 3, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:53:11');
INSERT INTO `gen_table_column`
VALUES (30, 2, 'method', '配货方式', 'varchar(4)', 'String', 'method', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'select', 'ym_distribution_deliver_method', 4, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:53:11');
INSERT INTO `gen_table_column`
VALUES (31, 2, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 5, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:53:11');
INSERT INTO `gen_table_column`
VALUES (32, 2, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 6, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:53:11');
INSERT INTO `gen_table_column`
VALUES (33, 2, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'datetime', '', 7, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:53:11');
INSERT INTO `gen_table_column`
VALUES (34, 2, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 8, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:53:11');
INSERT INTO `gen_table_column`
VALUES (35, 2, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 9, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:53:11');
INSERT INTO `gen_table_column`
VALUES (36, 3, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:11', '', '2024-07-18 21:37:16');
INSERT INTO `gen_table_column`
VALUES (37, 3, 'order_date', '订单日期', 'datetime', 'Date', 'orderDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN',
        'datetime', '', 2, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 21:37:16');
INSERT INTO `gen_table_column`
VALUES (38, 3, 'order_no', '单号', 'varchar(64)', 'String', 'orderNo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 3, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 21:37:16');
INSERT INTO `gen_table_column`
VALUES (39, 3, 'delivery_date', '交货日期', 'datetime', 'Date', 'deliveryDate', '0', '0', '0', '1', '1', '1', '1',
        'BETWEEN', 'datetime', '', 4, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 21:37:16');
INSERT INTO `gen_table_column`
VALUES (40, 3, 'store_id', '店铺id', 'bigint(20)', 'Long', 'storeId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 5, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 21:37:16');
INSERT INTO `gen_table_column`
VALUES (41, 3, 'store_name', '店铺名称', 'varchar(64)', 'String', 'storeName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 6, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 21:37:16');
INSERT INTO `gen_table_column`
VALUES (42, 3, 'response_id', '负责人id', 'bigint(20)', 'Long', 'responseId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 7, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 21:37:16');
INSERT INTO `gen_table_column`
VALUES (43, 3, 'response_name', '负责人名称', 'varchar(64)', 'String', 'responseName', '0', '0', '0', '1', '1', '1',
        '1', 'LIKE', 'input', '', 8, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 21:37:16');
INSERT INTO `gen_table_column`
VALUES (44, 3, 'type', '订单类型', 'varchar(4)', 'String', 'type', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select',
        'ym_order_type', 9, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 21:37:16');
INSERT INTO `gen_table_column`
VALUES (45, 3, 'status', '状态', 'varchar(4)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select',
        'ym_order_status', 10, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 21:37:16');
INSERT INTO `gen_table_column`
VALUES (46, 3, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 11, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 21:37:16');
INSERT INTO `gen_table_column`
VALUES (47, 3, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 12, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 21:37:17');
INSERT INTO `gen_table_column`
VALUES (48, 3, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'datetime', '', 13, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 21:37:17');
INSERT INTO `gen_table_column`
VALUES (49, 3, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 14, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 21:37:17');
INSERT INTO `gen_table_column`
VALUES (50, 3, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 15, 'admin', '2024-07-10 03:25:11', '', '2024-07-18 21:37:17');
INSERT INTO `gen_table_column`
VALUES (51, 4, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (52, 4, 'order_id', '订单id', 'bigint(20)', 'Long', 'orderId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input',
        '', 2, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (53, 4, 'product_id', '商品id', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (54, 4, 'store_sku', '店铺SKU', 'varchar(64)', 'String', 'storeSku', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 4, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (55, 4, 'sku', 'sku', 'varchar(64)', 'String', 'sku', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 5,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (56, 4, 'product_no', '商品编号', 'varchar(64)', 'String', 'productNo', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 6, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (57, 4, 'jan', '正规JAN', 'varchar(64)', 'String', 'jan', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '',
        7, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (58, 4, 'unit_price', '单价', 'double', 'Long', 'unitPrice', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 8, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (59, 4, 'year', '年份', 'varchar(64)', 'String', 'year', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 9,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (60, 4, 'type_id', '类别id', 'bigint(20)', 'Long', 'typeId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 10, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (61, 4, 'type_name', '类别名称', 'varchar(64)', 'String', 'typeName', '0', '0', '0', '1', '1', '1', '1', 'LIKE',
        'input', '', 11, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (62, 4, 'category_id', '分类id', 'bigint(20)', 'Long', 'categoryId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 12, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (63, 4, 'category_name', '分类名称', 'varchar(64)', 'String', 'categoryName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 13, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (64, 4, 'img', '图片', 'longtext', 'String', 'img', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 14,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (65, 4, 'count', '数量', 'double', 'Long', 'count', '0', '0', '0', '1', '1', '1', '1', 'GT', 'input', '', 15,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (66, 4, 'status', '状态', 'varchar(4)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', '',
        17, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (67, 4, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 18, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (68, 4, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'GT',
        'datetime', '', 19, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (69, 4, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 20, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (70, 4, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 21, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (71, 5, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (72, 5, 'order_id', '订单id', 'bigint(20)', 'Long', 'orderId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input',
        '', 2, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (73, 5, 'order_no', '订单编号', 'varchar(64)', 'String', 'orderNo', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (74, 5, 'write_off_date', '冲销日期', 'datetime', 'Date', 'writeOffDate', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'datetime', '', 4, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (75, 5, 'product_id', '商品id', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 5, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (76, 5, 'store_sku', '店铺SKU', 'varchar(64)', 'String', 'storeSku', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 6, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (77, 5, 'sku', 'sku', 'varchar(64)', 'String', 'sku', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 7,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (78, 5, 'product_no', '商品编号', 'varchar(64)', 'String', 'productNo', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 8, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (79, 5, 'jan', '正规JAN', 'varchar(64)', 'String', 'jan', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '',
        9, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (80, 5, 'unit_price', '单价', 'double', 'Double', 'unitPrice', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 10, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (81, 5, 'year', '年份', 'varchar(64)', 'String', 'year', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        11, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (82, 5, 'type_id', '类别id', 'bigint(20)', 'Long', 'typeId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 12, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (83, 5, 'type_name', '类别名称', 'varchar(64)', 'String', 'typeName', '0', '0', '0', '1', '1', '1', '1', 'LIKE',
        'input', '', 13, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (84, 5, 'category_id', '分类id', 'bigint(20)', 'Long', 'categoryId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 14, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (85, 5, 'category_name', '分类名称', 'varchar(64)', 'String', 'categoryName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 15, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (86, 5, 'img', '图片', 'longtext', 'String', 'img', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 16,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (87, 5, 'count', '冲销数量', 'double', 'Long', 'count', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 17,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (88, 5, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 18, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (89, 5, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 19, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (90, 5, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'datetime', '', 20, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (91, 5, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 21, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (92, 5, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 22, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 04:52:21');
INSERT INTO `gen_table_column`
VALUES (93, 6, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:11', '', '2024-07-19 13:05:59');
INSERT INTO `gen_table_column`
VALUES (94, 6, 'outbound_no', '出库单号', 'varchar(64)', 'String', 'outboundNo', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'input', '', 2, 'admin', '2024-07-10 03:25:11', '', '2024-07-19 13:05:59');
INSERT INTO `gen_table_column`
VALUES (95, 6, 'package_no', '箱号', 'varchar(64)', 'String', 'packageNo', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2024-07-10 03:25:11', '', '2024-07-19 13:05:59');
INSERT INTO `gen_table_column`
VALUES (96, 6, 'weight', '重量', 'varchar(64)', 'String', 'weight', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 4, 'admin', '2024-07-10 03:25:11', '', '2024-07-19 13:05:59');
INSERT INTO `gen_table_column`
VALUES (97, 6, 'delivery_type', '发货方式', 'varchar(4)', 'String', 'deliveryType', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'select', 'ym_out_delivery_method', 5, 'admin', '2024-07-10 03:25:11', '', '2024-07-19 13:05:59');
INSERT INTO `gen_table_column`
VALUES (98, 6, 'storehouse_id', '仓库id', 'bigint(20)', 'Long', 'storehouseId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 6, 'admin', '2024-07-10 03:25:11', '', '2024-07-19 13:05:59');
INSERT INTO `gen_table_column`
VALUES (99, 6, 'storehouse_name', '仓库名称', 'varchar(64)', 'String', 'storehouseName', '0', '0', '1', '1', '1', '1',
        '1', 'LIKE', 'input', '', 7, 'admin', '2024-07-10 03:25:11', '', '2024-07-19 13:05:59');
INSERT INTO `gen_table_column`
VALUES (100, 6, 'response_id', '负责人id', 'bigint(20)', 'Long', 'responseId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 8, 'admin', '2024-07-10 03:25:11', '', '2024-07-19 13:05:59');
INSERT INTO `gen_table_column`
VALUES (101, 6, 'response_name', '负责人名称', 'varchar(64)', 'String', 'responseName', '0', '0', '1', '1', '1', '1',
        '1', 'LIKE', 'input', '', 9, 'admin', '2024-07-10 03:25:11', '', '2024-07-19 13:05:59');
INSERT INTO `gen_table_column`
VALUES (102, 6, 'store_id', '店铺id', 'bigint(20)', 'Long', 'storeId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input',
        '', 10, 'admin', '2024-07-10 03:25:11', '', '2024-07-19 13:05:59');
INSERT INTO `gen_table_column`
VALUES (103, 6, 'store_name', '店铺名称', 'varchar(64)', 'String', 'storeName', '0', '0', '1', '1', '1', '1', '1',
        'LIKE', 'input', '', 11, 'admin', '2024-07-10 03:25:11', '', '2024-07-19 13:05:59');
INSERT INTO `gen_table_column`
VALUES (104, 6, 'outbound_date', '出库日期', 'datetime', 'Date', 'outboundDate', '0', '0', '1', '1', '1', '1', '1',
        'BETWEEN', 'datetime', '', 12, 'admin', '2024-07-10 03:25:11', '', '2024-07-19 13:05:59');
INSERT INTO `gen_table_column`
VALUES (105, 6, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 13, 'admin', '2024-07-10 03:25:11', '', '2024-07-19 13:05:59');
INSERT INTO `gen_table_column`
VALUES (106, 6, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 14, 'admin', '2024-07-10 03:25:11', '', '2024-07-19 13:05:59');
INSERT INTO `gen_table_column`
VALUES (107, 6, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'datetime', '', 15, 'admin', '2024-07-10 03:25:11', '', '2024-07-19 13:05:59');
INSERT INTO `gen_table_column`
VALUES (108, 6, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 16, 'admin', '2024-07-10 03:25:11', '', '2024-07-19 13:05:59');
INSERT INTO `gen_table_column`
VALUES (109, 6, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 17, 'admin', '2024-07-10 03:25:11', '', '2024-07-19 13:05:59');
INSERT INTO `gen_table_column`
VALUES (110, 7, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (111, 7, 'outbound_id', '出库id', 'bigint(20)', 'Long', 'outboundId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 2, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (112, 7, 'product_id', '商品id', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (113, 7, 'store_sku', '店铺SKU', 'varchar(64)', 'String', 'storeSku', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 4, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (114, 7, 'sku', 'sku', 'varchar(64)', 'String', 'sku', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 5,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (115, 7, 'product_no', '商品编号', 'varchar(64)', 'String', 'productNo', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 6, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (116, 7, 'jan', '正规JAN', 'varchar(64)', 'String', 'jan', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '',
        7, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (117, 7, 'unit_price', '单价', 'double', 'Long', 'unitPrice', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 8, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (118, 7, 'year', '年份', 'varchar(64)', 'String', 'year', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        9, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (119, 7, 'type_id', '类别id', 'bigint(20)', 'Long', 'typeId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 10, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (120, 7, 'type_name', '类别名称', 'varchar(64)', 'String', 'typeName', '0', '0', '0', '1', '1', '1', '1', 'LIKE',
        'input', '', 11, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (121, 7, 'category_id', '分类id', 'bigint(20)', 'Long', 'categoryId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 12, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (122, 7, 'category_name', '分类名称', 'varchar(64)', 'String', 'categoryName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 13, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (123, 7, 'img', '图片', 'longtext', 'String', 'img', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 14,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (124, 7, 'count', '数量', 'double', 'Long', 'count', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 15,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (125, 7, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 16, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (126, 7, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 17, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (127, 7, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'datetime', '', 18, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (128, 7, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 19, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (129, 7, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 20, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 08:43:44');
INSERT INTO `gen_table_column`
VALUES (130, 8, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (131, 8, 'packing_no', '出库单号', 'varchar(64)', 'String', 'packingNo', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 2, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (132, 8, 'package_no', '箱号', 'varchar(64)', 'String', 'packageNo', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (133, 8, 'weight', '重量', 'varchar(64)', 'String', 'weight', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 4, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (134, 8, 'delivery_type', '发货方式', 'varchar(4)', 'String', 'deliveryType', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'select', 'ym_packing_deliver_method', 5, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (135, 8, 'storehouse_id', '仓库id', 'bigint(20)', 'Long', 'storehouseId', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'input', '', 6, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (136, 8, 'storehouse_name', '仓库名称', 'varchar(64)', 'String', 'storehouseName', '0', '0', '1', '1', '1', '1',
        '1', 'LIKE', 'input', '', 7, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (137, 8, 'response_id', '负责人id', 'bigint(20)', 'Long', 'responseId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 8, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (138, 8, 'response_name', '负责人名称', 'varchar(64)', 'String', 'responseName', '0', '0', '1', '1', '1', '1',
        '1', 'LIKE', 'input', '', 9, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (139, 8, 'store_id', '店铺id', 'bigint(20)', 'Long', 'storeId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input',
        '', 10, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (140, 8, 'store_name', '店铺名称', 'varchar(64)', 'String', 'storeName', '0', '0', '1', '1', '1', '1', '1',
        'LIKE', 'input', '', 11, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (141, 8, 'outbound_date', '出库日期', 'datetime', 'Date', 'outboundDate', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'datetime', '', 12, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (142, 8, 'status', '状态', 'varchar(4)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select',
        'ym_packing_status', 13, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (143, 8, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 14, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (144, 8, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 15, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (145, 8, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'datetime', '', 16, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (146, 8, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 17, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (147, 8, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 18, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:08:32');
INSERT INTO `gen_table_column`
VALUES (148, 9, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (149, 9, 'packing_id', '装箱id', 'bigint(20)', 'Long', 'packingId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 2, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (150, 9, 'product_id', '商品id', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (151, 9, 'store_sku', '店铺SKU', 'varchar(64)', 'String', 'storeSku', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 4, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (152, 9, 'sku', 'sku', 'varchar(64)', 'String', 'sku', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 5,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (153, 9, 'product_no', '商品编号', 'varchar(64)', 'String', 'productNo', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 6, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (154, 9, 'jan', '正规JAN', 'varchar(64)', 'String', 'jan', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '',
        7, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (155, 9, 'unit_price', '单价', 'double', 'Double', 'unitPrice', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 8, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (156, 9, 'year', '年份', 'varchar(64)', 'String', 'year', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        9, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (157, 9, 'type_id', '类别id', 'bigint(20)', 'Long', 'typeId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 10, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (158, 9, 'type_name', '类别名称', 'varchar(64)', 'String', 'typeName', '0', '0', '0', '1', '1', '1', '1', 'LIKE',
        'input', '', 11, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (159, 9, 'category_id', '分类id', 'bigint(20)', 'Long', 'categoryId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 12, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (160, 9, 'category_name', '分类名称', 'varchar(64)', 'String', 'categoryName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 13, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (161, 9, 'img', '图片', 'longtext', 'String', 'img', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 14,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (162, 9, 'count', '数量', 'double', 'Double', 'count', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 15,
        'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (163, 9, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 16, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (164, 9, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 17, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (165, 9, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'datetime', '', 18, 'admin', '2024-07-10 03:25:11', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (166, 9, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 19, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (167, 9, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 20, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:01:45');
INSERT INTO `gen_table_column`
VALUES (168, 10, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:27:23');
INSERT INTO `gen_table_column`
VALUES (169, 10, 'store_sku', '店铺SKU', 'varchar(64)', 'String', 'storeSku', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 2, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:27:23');
INSERT INTO `gen_table_column`
VALUES (170, 10, 'sku', 'sku', 'varchar(64)', 'String', 'sku', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 3,
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:27:23');
INSERT INTO `gen_table_column`
VALUES (171, 10, 'product_no', '商品编号', 'varchar(64)', 'String', 'productNo', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'input', '', 4, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:27:23');
INSERT INTO `gen_table_column`
VALUES (172, 10, 'jan', '正规JAN', 'varchar(64)', 'String', 'jan', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '',
        5, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:27:23');
INSERT INTO `gen_table_column`
VALUES (173, 10, 'unit_price', '单价', 'double', 'Double', 'unitPrice', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 6, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:27:23');
INSERT INTO `gen_table_column`
VALUES (174, 10, 'year', '年份', 'varchar(64)', 'String', 'year', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        7, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:27:23');
INSERT INTO `gen_table_column`
VALUES (175, 10, 'type_id', '类别id', 'bigint(20)', 'Long', 'typeId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 8, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:27:23');
INSERT INTO `gen_table_column`
VALUES (176, 10, 'type_name', '类别名称', 'varchar(64)', 'String', 'typeName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 9, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:27:23');
INSERT INTO `gen_table_column`
VALUES (177, 10, 'category_id', '分类id', 'bigint(20)', 'Long', 'categoryId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 10, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:27:23');
INSERT INTO `gen_table_column`
VALUES (178, 10, 'category_name', '分类名称', 'varchar(64)', 'String', 'categoryName', '0', '0', '0', '1', '1', '1',
        '1', 'LIKE', 'input', '', 11, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:27:23');
INSERT INTO `gen_table_column`
VALUES (179, 10, 'img', '图片', 'longtext', 'String', 'img', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'imageUpload', '',
        12, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:27:23');
INSERT INTO `gen_table_column`
VALUES (180, 10, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 13, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:27:23');
INSERT INTO `gen_table_column`
VALUES (181, 10, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 14, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:27:23');
INSERT INTO `gen_table_column`
VALUES (182, 10, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL,
        'EQ', 'datetime', '', 15, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:27:23');
INSERT INTO `gen_table_column`
VALUES (183, 10, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 16, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:27:23');
INSERT INTO `gen_table_column`
VALUES (184, 10, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 17, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:27:23');
INSERT INTO `gen_table_column`
VALUES (185, 11, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:26:28');
INSERT INTO `gen_table_column`
VALUES (186, 11, 'name', '分类名称', 'varchar(64)', 'String', 'name', '0', '0', '0', '1', '1', '1', '1', 'LIKE',
        'input', '', 2, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:26:28');
INSERT INTO `gen_table_column`
VALUES (187, 11, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 3, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:26:28');
INSERT INTO `gen_table_column`
VALUES (188, 11, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL,
        'EQ', 'datetime', '', 4, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:26:28');
INSERT INTO `gen_table_column`
VALUES (189, 11, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 5, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:26:28');
INSERT INTO `gen_table_column`
VALUES (190, 11, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 6, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:26:28');
INSERT INTO `gen_table_column`
VALUES (191, 12, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:26:34');
INSERT INTO `gen_table_column`
VALUES (192, 12, 'name', '类型名称', 'varchar(64)', 'String', 'name', '0', '0', '0', '1', '1', '1', '1', 'LIKE',
        'input', '', 2, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:26:34');
INSERT INTO `gen_table_column`
VALUES (193, 12, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 3, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:26:34');
INSERT INTO `gen_table_column`
VALUES (194, 12, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL,
        'EQ', 'datetime', '', 4, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:26:34');
INSERT INTO `gen_table_column`
VALUES (195, 12, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 5, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:26:34');
INSERT INTO `gen_table_column`
VALUES (196, 12, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 6, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:26:34');
INSERT INTO `gen_table_column`
VALUES (197, 13, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:46:17');
INSERT INTO `gen_table_column`
VALUES (198, 13, 'purchase_date', '采购日期', 'datetime', 'Date', 'purchaseDate', '0', '0', '1', '1', '1', '1', '1',
        'BETWEEN', 'datetime', '', 2, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:46:17');
INSERT INTO `gen_table_column`
VALUES (199, 13, 'purchase_order', '采购单号', 'varchar(64)', 'String', 'purchaseOrder', '0', '0', '1', '1', '1', '1',
        '1', 'EQ', 'input', '', 3, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:46:17');
INSERT INTO `gen_table_column`
VALUES (200, 13, 'supplier_id', '供应商id', 'bigint(20)', 'Long', 'supplierId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 4, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:46:17');
INSERT INTO `gen_table_column`
VALUES (201, 13, 'supplier_name', '供应商名称', 'varchar(64)', 'String', 'supplierName', '0', '0', '1', '1', '1', '1',
        '1', 'LIKE', 'input', '', 5, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:46:17');
INSERT INTO `gen_table_column`
VALUES (202, 13, 'status', '状态', 'varchar(4)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select',
        'ym_puchase_status', 6, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:46:17');
INSERT INTO `gen_table_column`
VALUES (203, 13, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 7, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:46:17');
INSERT INTO `gen_table_column`
VALUES (204, 13, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 8, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:46:17');
INSERT INTO `gen_table_column`
VALUES (205, 13, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL,
        'EQ', 'datetime', '', 9, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:46:17');
INSERT INTO `gen_table_column`
VALUES (206, 13, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 10, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:46:17');
INSERT INTO `gen_table_column`
VALUES (207, 13, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 11, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:46:17');
INSERT INTO `gen_table_column`
VALUES (208, 14, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (209, 14, 'purchase_id', '采购单id', 'bigint(20)', 'Long', 'purchaseId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 2, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (210, 14, 'purchase_no', '采购单号', 'varchar(64)', 'String', 'purchaseNo', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'input', '', 3, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (211, 14, 'count', '数量', 'double', 'Long', 'count', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 4,
        'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (212, 14, 'total_price', '总价', 'double', 'Long', 'totalPrice', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 6, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (213, 14, 'delivery_date', '交货日期', 'datetime', 'Date', 'deliveryDate', '0', '0', '1', '1', '1', '1', '1',
        'BETWEEN', 'datetime', '', 7, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (214, 14, 'status', '状态', 'varchar(4)', 'String', 'status', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select',
        'ym_puchase_detail_status', 8, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (215, 14, 'product_id', '商品id', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 9, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (216, 14, 'store_sku', '店铺SKU', 'varchar(64)', 'String', 'storeSku', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 10, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (217, 14, 'sku', 'sku', 'varchar(64)', 'String', 'sku', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 11,
        'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (218, 14, 'product_no', '商品编号', 'varchar(64)', 'String', 'productNo', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'input', '', 12, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (219, 14, 'jan', '正规JAN', 'varchar(64)', 'String', 'jan', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '',
        13, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (220, 14, 'unit_price', '单价', 'double', 'Long', 'unitPrice', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 14, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (221, 14, 'year', '年份', 'varchar(64)', 'String', 'year', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        15, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (222, 14, 'type_id', '类别id', 'bigint(20)', 'Long', 'typeId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 16, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (223, 14, 'type_name', '类别名称', 'varchar(64)', 'String', 'typeName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 17, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (224, 14, 'category_id', '分类id', 'bigint(20)', 'Long', 'categoryId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 18, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (225, 14, 'category_name', '分类名称', 'varchar(64)', 'String', 'categoryName', '0', '0', '0', '1', '1', '1',
        '1', 'LIKE', 'input', '', 19, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (226, 14, 'img', '图片', 'longtext', 'String', 'img', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '',
        20, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (227, 14, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 21, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (228, 14, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL,
        'EQ', 'datetime', '', 22, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (229, 14, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 23, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (230, 14, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 24, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (231, 15, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (232, 15, 'purchase_id', '采购单id', 'bigint(20)', 'Long', 'purchaseId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 2, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (233, 15, 'purchase_no', '采购单号', 'varchar(64)', 'String', 'purchaseNo', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'input', '', 3, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (234, 15, 'write_off_date', '冲销日期', 'datetime', 'Date', 'writeOffDate', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'datetime', '', 4, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (235, 15, 'product_id', '商品id', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 5, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (236, 15, 'store_sku', '店铺SKU', 'varchar(64)', 'String', 'storeSku', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 6, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (237, 15, 'sku', 'sku', 'varchar(64)', 'String', 'sku', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 7,
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (238, 15, 'product_no', '商品编号', 'varchar(64)', 'String', 'productNo', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'input', '', 8, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (239, 15, 'jan', '正规JAN', 'varchar(64)', 'String', 'jan', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '',
        9, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (240, 15, 'unit_price', '单价', 'double', 'Long', 'unitPrice', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 10, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (241, 15, 'year', '年份', 'varchar(64)', 'String', 'year', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        11, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (242, 15, 'type_id', '类别id', 'bigint(20)', 'Long', 'typeId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 12, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (243, 15, 'type_name', '类别名称', 'varchar(64)', 'String', 'typeName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 13, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (244, 15, 'category_id', '分类id', 'bigint(20)', 'Long', 'categoryId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 14, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (245, 15, 'category_name', '分类名称', 'varchar(64)', 'String', 'categoryName', '0', '0', '0', '1', '1', '1',
        '1', 'LIKE', 'input', '', 15, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (246, 15, 'img', '图片', 'longtext', 'String', 'img', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '',
        16, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (247, 15, 'count', '冲销数量', 'double', 'Long', 'count', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '',
        17, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (248, 15, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 18, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (249, 15, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 19, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (250, 15, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL,
        'EQ', 'datetime', '', 20, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (251, 15, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 21, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (252, 15, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 22, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 04:52:14');
INSERT INTO `gen_table_column`
VALUES (253, 16, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:12', '', '2024-07-19 13:24:39');
INSERT INTO `gen_table_column`
VALUES (254, 16, 'returned_no', '退货单号', 'varchar(64)', 'String', 'returnedNo', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'input', '', 2, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 13:24:39');
INSERT INTO `gen_table_column`
VALUES (255, 16, 'storehouse_id', '仓库id', 'bigint(20)', 'Long', 'storehouseId', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'input', '', 3, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 13:24:39');
INSERT INTO `gen_table_column`
VALUES (256, 16, 'storehouse_name', '仓库名称', 'varchar(64)', 'String', 'storehouseName', '0', '0', '1', '1', '1', '1',
        '1', 'LIKE', 'input', '', 4, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 13:24:39');
INSERT INTO `gen_table_column`
VALUES (257, 16, 'response_id', '负责人id', 'bigint(20)', 'Long', 'responseId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 5, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 13:24:39');
INSERT INTO `gen_table_column`
VALUES (258, 16, 'response_name', '负责人名称', 'varchar(64)', 'String', 'responseName', '0', '0', '1', '1', '1', '1',
        '1', 'LIKE', 'input', '', 6, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 13:24:39');
INSERT INTO `gen_table_column`
VALUES (259, 16, 'supplier_id', '供应商id', 'bigint(20)', 'Long', 'supplierId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 7, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 13:24:39');
INSERT INTO `gen_table_column`
VALUES (260, 16, 'supplier_name', '供应商名称', 'varchar(64)', 'String', 'supplierName', '0', '0', '1', '1', '1', '1',
        '1', 'LIKE', 'input', '', 8, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 13:24:39');
INSERT INTO `gen_table_column`
VALUES (261, 16, 'returned_date', '退货日期', 'datetime', 'Date', 'returnedDate', '0', '0', '1', '1', '1', '1', '1',
        'BETWEEN', 'datetime', '', 9, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 13:24:39');
INSERT INTO `gen_table_column`
VALUES (262, 16, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 10, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 13:24:39');
INSERT INTO `gen_table_column`
VALUES (263, 16, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 11, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 13:24:39');
INSERT INTO `gen_table_column`
VALUES (264, 16, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL,
        'EQ', 'datetime', '', 12, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 13:24:39');
INSERT INTO `gen_table_column`
VALUES (265, 16, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 13, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 13:24:39');
INSERT INTO `gen_table_column`
VALUES (266, 16, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 14, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 13:24:39');
INSERT INTO `gen_table_column`
VALUES (267, 17, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (268, 17, 'returned_id', '退货id', 'bigint(20)', 'Long', 'returnedId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 2, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (269, 17, 'product_id', '商品id', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (270, 17, 'store_sku', '店铺SKU', 'varchar(64)', 'String', 'storeSku', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 4, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (271, 17, 'sku', 'sku', 'varchar(64)', 'String', 'sku', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 5,
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (272, 17, 'product_no', '商品编号', 'varchar(64)', 'String', 'productNo', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'input', '', 6, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (273, 17, 'jan', '正规JAN', 'varchar(64)', 'String', 'jan', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '',
        7, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (274, 17, 'unit_price', '单价', 'double', 'Double', 'unitPrice', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 8, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (275, 17, 'year', '年份', 'varchar(64)', 'String', 'year', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        9, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (276, 17, 'type_id', '类别id', 'bigint(20)', 'Long', 'typeId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 10, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (277, 17, 'type_name', '类别名称', 'varchar(64)', 'String', 'typeName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 11, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (278, 17, 'category_id', '分类id', 'bigint(20)', 'Long', 'categoryId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 12, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (279, 17, 'category_name', '分类名称', 'varchar(64)', 'String', 'categoryName', '0', '0', '0', '1', '1', '1',
        '1', 'LIKE', 'input', '', 13, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (280, 17, 'img', '图片', 'longtext', 'String', 'img', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '',
        14, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (281, 17, 'count', '数量', 'double', 'Double', 'count', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 15,
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (282, 17, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 16, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (283, 17, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 17, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (284, 17, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL,
        'EQ', 'datetime', '', 18, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (285, 17, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 19, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (286, 17, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 20, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:02:56');
INSERT INTO `gen_table_column`
VALUES (287, 18, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:12', '', '2024-07-19 11:31:56');
INSERT INTO `gen_table_column`
VALUES (288, 18, 'storage_no', '入库单号', 'varchar(64)', 'String', 'storageNo', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'input', '', 2, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 11:31:56');
INSERT INTO `gen_table_column`
VALUES (289, 18, 'storehouse_id', '仓库id', 'bigint(20)', 'Long', 'storehouseId', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'input', '', 3, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 11:31:56');
INSERT INTO `gen_table_column`
VALUES (290, 18, 'storehouse_name', '仓库名称', 'varchar(64)', 'String', 'storehouseName', '0', '0', '1', '1', '1', '1',
        '1', 'LIKE', 'input', '', 4, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 11:31:56');
INSERT INTO `gen_table_column`
VALUES (291, 18, 'response_id', '负责人id', 'bigint(20)', 'Long', 'responseId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 5, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 11:31:56');
INSERT INTO `gen_table_column`
VALUES (292, 18, 'response_name', '负责人名称', 'varchar(64)', 'String', 'responseName', '0', '0', '1', '1', '1', '1',
        '1', 'LIKE', 'input', '', 6, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 11:31:56');
INSERT INTO `gen_table_column`
VALUES (293, 18, 'supplier_id', '供应商id', 'bigint(20)', 'Long', 'supplierId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 7, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 11:31:56');
INSERT INTO `gen_table_column`
VALUES (294, 18, 'supplier_name', '供应商名称', 'varchar(64)', 'String', 'supplierName', '0', '0', '1', '1', '1', '1',
        '1', 'LIKE', 'input', '', 8, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 11:31:56');
INSERT INTO `gen_table_column`
VALUES (295, 18, 'storage_date', '入库日期', 'datetime', 'Date', 'storageDate', '0', '0', '1', '1', '1', '1', '1',
        'BETWEEN', 'datetime', '', 9, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 11:31:56');
INSERT INTO `gen_table_column`
VALUES (296, 18, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 10, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 11:31:56');
INSERT INTO `gen_table_column`
VALUES (297, 18, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 11, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 11:31:56');
INSERT INTO `gen_table_column`
VALUES (298, 18, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL,
        'EQ', 'datetime', '', 12, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 11:31:56');
INSERT INTO `gen_table_column`
VALUES (299, 18, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 13, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 11:31:56');
INSERT INTO `gen_table_column`
VALUES (300, 18, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 14, 'admin', '2024-07-10 03:25:12', '', '2024-07-19 11:31:56');
INSERT INTO `gen_table_column`
VALUES (301, 19, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (302, 19, 'storage_id', '入库id', 'bigint(20)', 'Long', 'storageId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 2, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (303, 19, 'product_id', '商品id', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (304, 19, 'store_sku', '店铺SKU', 'varchar(64)', 'String', 'storeSku', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 4, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (305, 19, 'sku', 'sku', 'varchar(64)', 'String', 'sku', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 5,
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (306, 19, 'product_no', '商品编号', 'varchar(64)', 'String', 'productNo', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'input', '', 6, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (307, 19, 'jan', '正规JAN', 'varchar(64)', 'String', 'jan', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '',
        7, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (308, 19, 'unit_price', '单价', 'double', 'Double', 'unitPrice', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 8, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (309, 19, 'year', '年份', 'varchar(64)', 'String', 'year', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        9, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (310, 19, 'type_id', '类别id', 'bigint(20)', 'Long', 'typeId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 10, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (311, 19, 'type_name', '类别名称', 'varchar(64)', 'String', 'typeName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 11, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (312, 19, 'category_id', '分类id', 'bigint(20)', 'Long', 'categoryId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 12, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (313, 19, 'category_name', '分类名称', 'varchar(64)', 'String', 'categoryName', '0', '0', '0', '1', '1', '1',
        '1', 'LIKE', 'input', '', 13, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (314, 19, 'img', '图片', 'longtext', 'String', 'img', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '',
        14, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (315, 19, 'count', '数量', 'double', 'Double', 'count', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 15,
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (316, 19, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 16, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (317, 19, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 17, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (318, 19, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL,
        'EQ', 'datetime', '', 18, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (319, 19, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 19, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (320, 19, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 20, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 07:00:06');
INSERT INTO `gen_table_column`
VALUES (321, 20, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:34:22');
INSERT INTO `gen_table_column`
VALUES (322, 20, 'name', '店名', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input',
        '', 2, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:34:22');
INSERT INTO `gen_table_column`
VALUES (323, 20, 'address', '地址', 'varchar(200)', 'String', 'address', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:34:22');
INSERT INTO `gen_table_column`
VALUES (324, 20, 'contract_person', '联系人', 'varchar(64)', 'String', 'contractPerson', '0', '0', '0', '1', '1', '1',
        '1', 'EQ', 'input', '', 4, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:34:22');
INSERT INTO `gen_table_column`
VALUES (325, 20, 'contract_phone', '联系人电话', 'varchar(64)', 'String', 'contractPhone', '0', '0', '0', '1', '1', '1',
        '1', 'EQ', 'input', '', 5, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:34:22');
INSERT INTO `gen_table_column`
VALUES (326, 20, 'type', '类型', 'varchar(4)', 'String', 'type', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select',
        'ym_store_type', 6, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:34:22');
INSERT INTO `gen_table_column`
VALUES (327, 20, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 7, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:34:22');
INSERT INTO `gen_table_column`
VALUES (328, 20, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 8, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:34:22');
INSERT INTO `gen_table_column`
VALUES (329, 20, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL,
        'EQ', 'datetime', '', 9, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:34:22');
INSERT INTO `gen_table_column`
VALUES (330, 20, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 10, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:34:22');
INSERT INTO `gen_table_column`
VALUES (331, 20, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 11, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:34:22');
INSERT INTO `gen_table_column`
VALUES (332, 21, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (333, 21, 'store_id', '店铺id', 'bigint(20)', 'Long', 'storeId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 2, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (334, 21, 'product_id', '商品id', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (335, 21, 'store_sku', '店铺SKU', 'varchar(64)', 'String', 'storeSku', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 4, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (336, 21, 'sku', 'sku', 'varchar(64)', 'String', 'sku', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 5,
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (337, 21, 'product_no', '商品编号', 'varchar(64)', 'String', 'productNo', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'input', '', 6, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (338, 21, 'jan', '正规JAN', 'varchar(64)', 'String', 'jan', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '',
        7, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (339, 21, 'unit_price', '单价', 'double', 'Double', 'unitPrice', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 8, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (340, 21, 'year', '年份', 'varchar(64)', 'String', 'year', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        9, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (341, 21, 'type_id', '类别id', 'bigint(20)', 'Long', 'typeId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 10, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (342, 21, 'type_name', '类别名称', 'varchar(64)', 'String', 'typeName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 11, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (343, 21, 'category_id', '分类id', 'bigint(20)', 'Long', 'categoryId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 12, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (344, 21, 'category_name', '分类名称', 'varchar(64)', 'String', 'categoryName', '0', '0', '0', '1', '1', '1',
        '1', 'LIKE', 'input', '', 13, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (345, 21, 'img', '图片', 'longtext', 'String', 'img', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'imageUpload', '',
        14, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (346, 21, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 15, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (347, 21, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL,
        'EQ', 'datetime', '', 16, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (348, 21, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 17, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (349, 21, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 18, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:28:07');
INSERT INTO `gen_table_column`
VALUES (350, 22, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 06:59:34');
INSERT INTO `gen_table_column`
VALUES (351, 22, 'name', '名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input',
        '', 2, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 06:59:34');
INSERT INTO `gen_table_column`
VALUES (352, 22, 'address', '地址', 'varchar(200)', 'String', 'address', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 06:59:34');
INSERT INTO `gen_table_column`
VALUES (353, 22, 'contract_person', '联系人', 'varchar(64)', 'String', 'contractPerson', '0', '0', '0', '1', '1', '1',
        '1', 'EQ', 'input', '', 4, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 06:59:34');
INSERT INTO `gen_table_column`
VALUES (354, 22, 'contract_phone', '联系人电话', 'varchar(64)', 'String', 'contractPhone', '0', '0', '0', '1', '1', '1',
        '1', 'EQ', 'input', '', 5, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 06:59:34');
INSERT INTO `gen_table_column`
VALUES (355, 22, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 6, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 06:59:34');
INSERT INTO `gen_table_column`
VALUES (356, 22, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 7, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 06:59:34');
INSERT INTO `gen_table_column`
VALUES (357, 22, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL,
        'EQ', 'datetime', '', 8, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 06:59:34');
INSERT INTO `gen_table_column`
VALUES (358, 22, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 9, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 06:59:34');
INSERT INTO `gen_table_column`
VALUES (359, 22, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 10, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 06:59:34');
INSERT INTO `gen_table_column`
VALUES (380, 24, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:29:02');
INSERT INTO `gen_table_column`
VALUES (381, 24, 'name', '名称', 'varchar(64)', 'String', 'name', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input',
        '', 2, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:29:02');
INSERT INTO `gen_table_column`
VALUES (382, 24, 'address', '地址', 'varchar(200)', 'String', 'address', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:29:02');
INSERT INTO `gen_table_column`
VALUES (383, 24, 'contract_person', '联系人', 'varchar(64)', 'String', 'contractPerson', '0', '0', '0', '1', '1', '1',
        '1', 'EQ', 'input', '', 4, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:29:02');
INSERT INTO `gen_table_column`
VALUES (384, 24, 'contract_phone', '联系人电话', 'varchar(64)', 'String', 'contractPhone', '0', '0', '0', '1', '1', '1',
        '1', 'EQ', 'input', '', 5, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:29:02');
INSERT INTO `gen_table_column`
VALUES (385, 24, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 6, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:29:02');
INSERT INTO `gen_table_column`
VALUES (386, 24, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 7, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:29:02');
INSERT INTO `gen_table_column`
VALUES (387, 24, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL,
        'EQ', 'datetime', '', 8, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:29:02');
INSERT INTO `gen_table_column`
VALUES (388, 24, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 9, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:29:02');
INSERT INTO `gen_table_column`
VALUES (389, 24, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 10, 'admin', '2024-07-10 03:25:12', '', '2024-07-10 03:29:02');
INSERT INTO `gen_table_column`
VALUES (390, 4, 'pre_out_count', '待出库数量', 'double', 'Long', 'preOutCount', '0', '0', '0', '1', '1', '1', '1', 'GT',
        'input', '', 16, '', '2024-07-10 05:47:37', '', '2024-07-10 10:14:56');
INSERT INTO `gen_table_column`
VALUES (391, 14, 'pre_in_count', '待入库数量', 'double', 'Long', 'preInCount', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 5, '', '2024-07-10 05:48:39', '', '2024-07-19 10:52:45');
INSERT INTO `gen_table_column`
VALUES (392, 25, 'id', '主键id', 'bigint(20)', 'Long', 'id', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1,
        'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (393, 25, 'storehouse_id', '仓库id', 'bigint(20)', 'Long', 'storehouseId', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'input', '', 2, 'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (394, 25, 'product_id', '商品id', 'bigint(20)', 'Long', 'productId', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 3, 'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (395, 25, 'store_sku', '店铺SKU', 'varchar(64)', 'String', 'storeSku', '0', '0', '1', '1', '1', '1', '1', 'EQ',
        'input', '', 4, 'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (396, 25, 'sku', 'sku', 'varchar(64)', 'String', 'sku', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 5,
        'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (397, 25, 'product_no', '商品编号', 'varchar(64)', 'String', 'productNo', '0', '0', '1', '1', '1', '1', '1',
        'EQ', 'input', '', 6, 'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (398, 25, 'jan', '正规JAN', 'varchar(64)', 'String', 'jan', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '',
        7, 'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (399, 25, 'unit_price', '单价', 'double', 'Double', 'unitPrice', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 8, 'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (400, 25, 'year', '年份', 'varchar(64)', 'String', 'year', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '',
        9, 'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (401, 25, 'type_id', '类别id', 'bigint(20)', 'Long', 'typeId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input',
        '', 10, 'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (402, 25, 'type_name', '类别名称', 'varchar(64)', 'String', 'typeName', '0', '0', '0', '1', '1', '1', '1',
        'LIKE', 'input', '', 11, 'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (403, 25, 'category_id', '分类id', 'bigint(20)', 'Long', 'categoryId', '0', '0', '0', '1', '1', '1', '1', 'EQ',
        'input', '', 12, 'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (404, 25, 'category_name', '分类名称', 'varchar(64)', 'String', 'categoryName', '0', '0', '0', '1', '1', '1',
        '1', 'LIKE', 'input', '', 13, 'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (405, 25, 'img', '图片', 'longtext', 'String', 'img', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '',
        14, 'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (406, 25, 'count', '数量', 'double', 'Long', 'count', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 15,
        'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (407, 25, 'remark', '备注', 'varchar(500)', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ',
        'textarea', '', 16, 'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (408, 25, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ',
        'input', '', 17, 'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (409, 25, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL,
        'EQ', 'datetime', '', 18, 'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (410, 25, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'input', '', 19, 'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (411, 25, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ',
        'datetime', '', 20, 'admin', '2024-07-10 06:57:56', '', '2024-07-10 06:58:59');
INSERT INTO `gen_table_column`
VALUES (412, 1, 'distribution_date', '配货日期', 'datetime', 'Date', 'distributionDate', '0', '0', '1', '1', '1', '1',
        '1', 'EQ', 'datetime', '', 2, '', '2024-07-10 08:07:07', '', '2024-07-18 15:46:47');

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
  AUTO_INCREMENT = 7
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '参数配置表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config`
VALUES (1, '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-blue', 'Y', 'admin', '2024-07-10 02:15:07', '',
        NULL, '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO `sys_config`
VALUES (2, '用户管理-账号初始密码', 'sys.user.initPassword', '123456', 'Y', 'admin', '2024-07-10 02:15:07', '', NULL,
        '初始化密码 123456');
INSERT INTO `sys_config`
VALUES (3, '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-dark', 'Y', 'admin', '2024-07-10 02:15:07', '', NULL,
        '深色主题theme-dark，浅色主题theme-light');
INSERT INTO `sys_config`
VALUES (4, '账号自助-验证码开关', 'sys.account.captchaEnabled', 'false', 'Y', 'admin', '2024-07-10 02:15:07', '', NULL,
        '是否开启验证码功能（true开启，false关闭）');
INSERT INTO `sys_config`
VALUES (5, '账号自助-是否开启用户注册功能', 'sys.account.registerUser', 'false', 'Y', 'admin', '2024-07-10 02:15:07',
        '', NULL, '是否开启注册用户功能（true开启，false关闭）');
INSERT INTO `sys_config`
VALUES (6, '用户登录-黑名单列表', 'sys.login.blackIPList', '', 'Y', 'admin', '2024-07-10 02:15:07', '', NULL,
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
  AUTO_INCREMENT = 110
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '部门表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
INSERT INTO `sys_dept`
VALUES (100, 0, '0', '逐火之蛾科技', 0, '逐火之蛾', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-07-10 02:15:07', '', NULL);
INSERT INTO `sys_dept`
VALUES (101, 100, '0,100', '深圳总公司', 1, '逐火之蛾', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-07-10 02:15:07', '', NULL);
INSERT INTO `sys_dept`
VALUES (102, 100, '0,100', '长沙分公司', 2, '逐火之蛾', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-07-10 02:15:07', '', NULL);
INSERT INTO `sys_dept`
VALUES (103, 101, '0,100,101', '研发部门', 1, '逐火之蛾', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-07-10 02:15:07', '', NULL);
INSERT INTO `sys_dept`
VALUES (104, 101, '0,100,101', '市场部门', 2, '逐火之蛾', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-07-10 02:15:07', '', NULL);
INSERT INTO `sys_dept`
VALUES (105, 101, '0,100,101', '测试部门', 3, '逐火之蛾', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-07-10 02:15:07', '', NULL);
INSERT INTO `sys_dept`
VALUES (106, 101, '0,100,101', '财务部门', 4, '逐火之蛾', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-07-10 02:15:07', '', NULL);
INSERT INTO `sys_dept`
VALUES (107, 101, '0,100,101', '运维部门', 5, '逐火之蛾', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-07-10 02:15:07', '', NULL);
INSERT INTO `sys_dept`
VALUES (108, 102, '0,100,102', '市场部门', 1, '逐火之蛾', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-07-10 02:15:07', '', NULL);
INSERT INTO `sys_dept`
VALUES (109, 102, '0,100,102', '财务部门', 2, '逐火之蛾', '15888888888', 'peng_hongru@163.com', '0', '0', 'admin',
        '2024-07-10 02:15:07', '', NULL);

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
  AUTO_INCREMENT = 119
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '字典数据表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
INSERT INTO `sys_dict_data`
VALUES (1, 1, '男', '0', 'sys_user_sex', '', '', 'Y', '0', 'admin', '2024-07-10 02:15:07', '', NULL, '性别男');
INSERT INTO `sys_dict_data`
VALUES (2, 2, '女', '1', 'sys_user_sex', '', '', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL, '性别女');
INSERT INTO `sys_dict_data`
VALUES (3, 3, '未知', '2', 'sys_user_sex', '', '', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL, '性别未知');
INSERT INTO `sys_dict_data`
VALUES (4, 1, '显示', '0', 'sys_show_hide', '', 'primary', 'Y', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '显示菜单');
INSERT INTO `sys_dict_data`
VALUES (5, 2, '隐藏', '1', 'sys_show_hide', '', 'danger', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '隐藏菜单');
INSERT INTO `sys_dict_data`
VALUES (6, 1, '正常', '0', 'sys_normal_disable', '', 'primary', 'Y', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '正常状态');
INSERT INTO `sys_dict_data`
VALUES (7, 2, '停用', '1', 'sys_normal_disable', '', 'danger', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '停用状态');
INSERT INTO `sys_dict_data`
VALUES (8, 1, '正常', '0', 'sys_job_status', '', 'primary', 'Y', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '正常状态');
INSERT INTO `sys_dict_data`
VALUES (9, 2, '暂停', '1', 'sys_job_status', '', 'danger', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '停用状态');
INSERT INTO `sys_dict_data`
VALUES (10, 1, '默认', 'DEFAULT', 'sys_job_group', '', '', 'Y', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '默认分组');
INSERT INTO `sys_dict_data`
VALUES (11, 2, '系统', 'SYSTEM', 'sys_job_group', '', '', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '系统分组');
INSERT INTO `sys_dict_data`
VALUES (12, 1, '是', 'Y', 'sys_yes_no', '', 'primary', 'Y', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '系统默认是');
INSERT INTO `sys_dict_data`
VALUES (13, 2, '否', 'N', 'sys_yes_no', '', 'danger', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL, '系统默认否');
INSERT INTO `sys_dict_data`
VALUES (14, 1, '通知', '1', 'sys_notice_type', '', 'warning', 'Y', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '通知');
INSERT INTO `sys_dict_data`
VALUES (15, 2, '公告', '2', 'sys_notice_type', '', 'success', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '公告');
INSERT INTO `sys_dict_data`
VALUES (16, 1, '正常', '0', 'sys_notice_status', '', 'primary', 'Y', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '正常状态');
INSERT INTO `sys_dict_data`
VALUES (17, 2, '关闭', '1', 'sys_notice_status', '', 'danger', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '关闭状态');
INSERT INTO `sys_dict_data`
VALUES (18, 99, '其他', '0', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '其他操作');
INSERT INTO `sys_dict_data`
VALUES (19, 1, '新增', '1', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '新增操作');
INSERT INTO `sys_dict_data`
VALUES (20, 2, '修改', '2', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '修改操作');
INSERT INTO `sys_dict_data`
VALUES (21, 3, '删除', '3', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '删除操作');
INSERT INTO `sys_dict_data`
VALUES (22, 4, '授权', '4', 'sys_oper_type', '', 'primary', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '授权操作');
INSERT INTO `sys_dict_data`
VALUES (23, 5, '导出', '5', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '导出操作');
INSERT INTO `sys_dict_data`
VALUES (24, 6, '导入', '6', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '导入操作');
INSERT INTO `sys_dict_data`
VALUES (25, 7, '强退', '7', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '强退操作');
INSERT INTO `sys_dict_data`
VALUES (26, 8, '生成代码', '8', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '生成操作');
INSERT INTO `sys_dict_data`
VALUES (27, 9, '清空数据', '9', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '清空操作');
INSERT INTO `sys_dict_data`
VALUES (28, 1, '成功', '0', 'sys_common_status', '', 'primary', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '正常状态');
INSERT INTO `sys_dict_data`
VALUES (29, 2, '失败', '1', 'sys_common_status', '', 'danger', 'N', '0', 'admin', '2024-07-10 02:15:07', '', NULL,
        '停用状态');
INSERT INTO `sys_dict_data`
VALUES (100, 0, '商店', '0', 'ym_store_type', NULL, 'default', 'N', '0', 'admin', '2024-07-10 03:33:58', '', NULL,
        NULL);
INSERT INTO `sys_dict_data`
VALUES (101, 1, '工厂', '1', 'ym_store_type', NULL, 'default', 'N', '0', 'admin', '2024-07-10 03:34:05', '', NULL,
        NULL);
INSERT INTO `sys_dict_data`
VALUES (102, 0, '未处理', '0', 'ym_order_status', NULL, 'default', 'N', '0', 'admin', '2024-07-10 04:47:36', '', NULL,
        NULL);
INSERT INTO `sys_dict_data`
VALUES (103, 1, '已处理', '1', 'ym_order_status', NULL, 'default', 'N', '0', 'admin', '2024-07-10 04:47:44', '', NULL,
        NULL);
INSERT INTO `sys_dict_data`
VALUES (104, 0, '备货订单', '0', 'ym_order_type', NULL, 'default', 'N', '0', 'admin', '2024-07-10 04:48:15', '', NULL,
        NULL);
INSERT INTO `sys_dict_data`
VALUES (105, 1, '缺货订单', '1', 'ym_order_type', NULL, 'default', 'N', '0', 'admin', '2024-07-10 04:48:23', '', NULL,
        NULL);
INSERT INTO `sys_dict_data`
VALUES (106, 0, '待审核', '0', 'ym_puchase_status', NULL, 'default', 'N', '0', 'admin', '2024-07-10 04:50:56', '', NULL,
        NULL);
INSERT INTO `sys_dict_data`
VALUES (107, 1, '审核通过', '1', 'ym_puchase_status', NULL, 'default', 'N', '0', 'admin', '2024-07-10 04:51:04', '',
        NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (108, 2, '审核未通过', '2', 'ym_puchase_status', NULL, 'default', 'N', '0', 'admin', '2024-07-10 04:51:14', '',
        NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (109, 0, '待处理', '0', 'ym_puchase_detail_status', NULL, 'default', 'N', '0', 'admin', '2024-07-10 06:44:45',
        '', NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (110, 1, '已完成', '1', 'ym_puchase_detail_status', NULL, 'default', 'N', '0', 'admin', '2024-07-10 06:44:51',
        '', NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (111, 0, '陆运', '0', 'ym_out_delivery_method', NULL, 'default', 'N', '0', 'admin', '2024-07-10 07:05:20', '',
        NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (112, 1, '海运', '1', 'ym_out_delivery_method', NULL, 'default', 'N', '0', 'admin', '2024-07-10 07:05:28', '',
        NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (113, 0, '陆运', '0', 'ym_packing_deliver_method', NULL, 'default', 'N', '0', 'admin', '2024-07-10 07:06:48', '',
        NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (114, 1, '海运', '1', 'ym_packing_deliver_method', NULL, 'default', 'N', '0', 'admin', '2024-07-10 07:06:55', '',
        NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (115, 0, '待处理', '0', 'ym_packing_status', NULL, 'default', 'N', '0', 'admin', '2024-07-10 07:08:05', '', NULL,
        NULL);
INSERT INTO `sys_dict_data`
VALUES (116, 1, '已处理', '1', 'ym_packing_status', NULL, 'default', 'N', '0', 'admin', '2024-07-10 07:08:12', '', NULL,
        NULL);
INSERT INTO `sys_dict_data`
VALUES (117, 0, '快递', '0', 'ym_distribution_deliver_method', NULL, 'default', 'N', '0', 'admin',
        '2024-07-10 07:50:09', '', NULL, NULL);
INSERT INTO `sys_dict_data`
VALUES (118, 1, '自提', '1', 'ym_distribution_deliver_method', NULL, 'default', 'N', '0', 'admin',
        '2024-07-10 07:50:16', '', NULL, NULL);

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
  AUTO_INCREMENT = 109
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '字典类型表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
INSERT INTO `sys_dict_type`
VALUES (1, '用户性别', 'sys_user_sex', '0', 'admin', '2024-07-10 02:15:07', '', NULL, '用户性别列表');
INSERT INTO `sys_dict_type`
VALUES (2, '菜单状态', 'sys_show_hide', '0', 'admin', '2024-07-10 02:15:07', '', NULL, '菜单状态列表');
INSERT INTO `sys_dict_type`
VALUES (3, '系统开关', 'sys_normal_disable', '0', 'admin', '2024-07-10 02:15:07', '', NULL, '系统开关列表');
INSERT INTO `sys_dict_type`
VALUES (4, '任务状态', 'sys_job_status', '0', 'admin', '2024-07-10 02:15:07', '', NULL, '任务状态列表');
INSERT INTO `sys_dict_type`
VALUES (5, '任务分组', 'sys_job_group', '0', 'admin', '2024-07-10 02:15:07', '', NULL, '任务分组列表');
INSERT INTO `sys_dict_type`
VALUES (6, '系统是否', 'sys_yes_no', '0', 'admin', '2024-07-10 02:15:07', '', NULL, '系统是否列表');
INSERT INTO `sys_dict_type`
VALUES (7, '通知类型', 'sys_notice_type', '0', 'admin', '2024-07-10 02:15:07', '', NULL, '通知类型列表');
INSERT INTO `sys_dict_type`
VALUES (8, '通知状态', 'sys_notice_status', '0', 'admin', '2024-07-10 02:15:07', '', NULL, '通知状态列表');
INSERT INTO `sys_dict_type`
VALUES (9, '操作类型', 'sys_oper_type', '0', 'admin', '2024-07-10 02:15:07', '', NULL, '操作类型列表');
INSERT INTO `sys_dict_type`
VALUES (10, '系统状态', 'sys_common_status', '0', 'admin', '2024-07-10 02:15:07', '', NULL, '登录状态列表');
INSERT INTO `sys_dict_type`
VALUES (100, '店铺类型', 'ym_store_type', '0', 'admin', '2024-07-10 03:33:45', '', NULL, NULL);
INSERT INTO `sys_dict_type`
VALUES (101, '订单状态', 'ym_order_status', '0', 'admin', '2024-07-10 04:47:17', '', NULL, NULL);
INSERT INTO `sys_dict_type`
VALUES (102, '订单类型', 'ym_order_type', '0', 'admin', '2024-07-10 04:48:01', '', NULL, NULL);
INSERT INTO `sys_dict_type`
VALUES (103, '采购单状态', 'ym_puchase_status', '0', 'admin', '2024-07-10 04:50:43', '', NULL, NULL);
INSERT INTO `sys_dict_type`
VALUES (104, '采购单详情状态', 'ym_puchase_detail_status', '0', 'admin', '2024-07-10 06:44:33', '', NULL, NULL);
INSERT INTO `sys_dict_type`
VALUES (105, '出库发货方式', 'ym_out_delivery_method', '0', 'admin', '2024-07-10 07:05:07', '', NULL, NULL);
INSERT INTO `sys_dict_type`
VALUES (106, '装箱发货方式', 'ym_packing_deliver_method', '0', 'admin', '2024-07-10 07:06:35', '', NULL, NULL);
INSERT INTO `sys_dict_type`
VALUES (107, '装箱状态', 'ym_packing_status', '0', 'admin', '2024-07-10 07:07:53', '', NULL, NULL);
INSERT INTO `sys_dict_type`
VALUES (108, '配货方式', 'ym_distribution_deliver_method', '0', 'admin', '2024-07-10 07:49:55', '', NULL, NULL);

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
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_job`
VALUES (2, '系统默认（有参）', 'DEFAULT', 'ryTask.ryParams(\'ry\')', '0/15 * * * * ?', '3', '1', '1', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_job`
VALUES (3, '系统默认（多参）', 'DEFAULT', 'ryTask.ryMultipleParams(\'ry\', true, 2000L, 316.50D, 100)', '0/20 * * * * ?',
        '3', '1', '1', 'admin', '2024-07-10 02:15:07', '', NULL, '');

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
  AUTO_INCREMENT = 136
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '系统访问记录'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------
INSERT INTO `sys_logininfor`
VALUES (100, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-10 03:44:58');
INSERT INTO `sys_logininfor`
VALUES (101, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 10:39:26');
INSERT INTO `sys_logininfor`
VALUES (102, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 14:33:44');
INSERT INTO `sys_logininfor`
VALUES (103, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '退出成功', '2024-07-18 14:33:45');
INSERT INTO `sys_logininfor`
VALUES (104, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 14:34:02');
INSERT INTO `sys_logininfor`
VALUES (105, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '退出成功', '2024-07-18 14:34:02');
INSERT INTO `sys_logininfor`
VALUES (106, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 14:34:27');
INSERT INTO `sys_logininfor`
VALUES (107, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '退出成功', '2024-07-18 14:34:27');
INSERT INTO `sys_logininfor`
VALUES (108, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 14:34:48');
INSERT INTO `sys_logininfor`
VALUES (109, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '退出成功', '2024-07-18 14:34:48');
INSERT INTO `sys_logininfor`
VALUES (110, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 14:35:18');
INSERT INTO `sys_logininfor`
VALUES (111, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '退出成功', '2024-07-18 14:35:19');
INSERT INTO `sys_logininfor`
VALUES (112, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 14:36:18');
INSERT INTO `sys_logininfor`
VALUES (113, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '退出成功', '2024-07-18 14:36:18');
INSERT INTO `sys_logininfor`
VALUES (114, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 14:37:08');
INSERT INTO `sys_logininfor`
VALUES (115, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '退出成功', '2024-07-18 14:37:08');
INSERT INTO `sys_logininfor`
VALUES (116, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 14:37:21');
INSERT INTO `sys_logininfor`
VALUES (117, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '退出成功', '2024-07-18 14:37:21');
INSERT INTO `sys_logininfor`
VALUES (118, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 14:38:30');
INSERT INTO `sys_logininfor`
VALUES (119, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '退出成功', '2024-07-18 14:38:30');
INSERT INTO `sys_logininfor`
VALUES (120, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 14:40:52');
INSERT INTO `sys_logininfor`
VALUES (121, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '退出成功', '2024-07-18 14:40:52');
INSERT INTO `sys_logininfor`
VALUES (122, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 14:49:56');
INSERT INTO `sys_logininfor`
VALUES (123, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '退出成功', '2024-07-18 14:49:56');
INSERT INTO `sys_logininfor`
VALUES (124, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 14:50:15');
INSERT INTO `sys_logininfor`
VALUES (125, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '退出成功', '2024-07-18 14:50:15');
INSERT INTO `sys_logininfor`
VALUES (126, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 14:51:33');
INSERT INTO `sys_logininfor`
VALUES (127, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '退出成功', '2024-07-18 14:51:33');
INSERT INTO `sys_logininfor`
VALUES (128, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 14:52:03');
INSERT INTO `sys_logininfor`
VALUES (129, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '退出成功', '2024-07-18 14:52:04');
INSERT INTO `sys_logininfor`
VALUES (130, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 14:52:47');
INSERT INTO `sys_logininfor`
VALUES (131, 'province_manage_1', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '退出成功',
        '2024-07-18 20:47:46');
INSERT INTO `sys_logininfor`
VALUES (132, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 20:47:48');
INSERT INTO `sys_logininfor`
VALUES (133, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 21:08:48');
INSERT INTO `sys_logininfor`
VALUES (134, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-18 21:10:16');
INSERT INTO `sys_logininfor`
VALUES (135, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-07-19 17:58:19');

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
  AUTO_INCREMENT = 2115
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '菜单权限表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu`
VALUES (1, '系统管理', 0, 100, 'system', NULL, '', 1, 0, 'M', '0', '0', '', 'system', 'admin', '2024-07-10 02:15:07',
        'admin', '2024-07-10 02:23:20', '系统管理目录');
INSERT INTO `sys_menu`
VALUES (2, '系统监控', 0, 200, 'monitor', NULL, '', 1, 0, 'M', '0', '0', '', 'monitor', 'admin', '2024-07-10 02:15:07',
        'admin', '2024-07-10 02:23:27', '系统监控目录');
INSERT INTO `sys_menu`
VALUES (3, '系统工具', 0, 300, 'tool', NULL, '', 1, 0, 'M', '0', '0', '', 'tool', 'admin', '2024-07-10 02:15:07',
        'admin', '2024-07-10 02:23:23', '系统工具目录');
INSERT INTO `sys_menu`
VALUES (100, '用户管理', 1, 1, 'user', 'system/user/index', '', 1, 0, 'C', '0', '0', 'system:user:list', 'user',
        'admin', '2024-07-10 02:15:07', '', NULL, '用户管理菜单');
INSERT INTO `sys_menu`
VALUES (101, '角色管理', 1, 2, 'role', 'system/role/index', '', 1, 0, 'C', '0', '0', 'system:role:list', 'peoples',
        'admin', '2024-07-10 02:15:07', '', NULL, '角色管理菜单');
INSERT INTO `sys_menu`
VALUES (102, '菜单管理', 1, 3, 'menu', 'system/menu/index', '', 1, 0, 'C', '0', '0', 'system:menu:list', 'tree-table',
        'admin', '2024-07-10 02:15:07', '', NULL, '菜单管理菜单');
INSERT INTO `sys_menu`
VALUES (103, '部门管理', 1, 4, 'dept', 'system/dept/index', '', 1, 0, 'C', '0', '0', 'system:dept:list', 'tree',
        'admin', '2024-07-10 02:15:07', '', NULL, '部门管理菜单');
INSERT INTO `sys_menu`
VALUES (104, '岗位管理', 1, 5, 'post', 'system/post/index', '', 1, 0, 'C', '0', '0', 'system:post:list', 'post',
        'admin', '2024-07-10 02:15:07', '', NULL, '岗位管理菜单');
INSERT INTO `sys_menu`
VALUES (105, '字典管理', 1, 6, 'dict', 'system/dict/index', '', 1, 0, 'C', '0', '0', 'system:dict:list', 'dict',
        'admin', '2024-07-10 02:15:07', '', NULL, '字典管理菜单');
INSERT INTO `sys_menu`
VALUES (106, '参数设置', 1, 7, 'config', 'system/config/index', '', 1, 0, 'C', '0', '0', 'system:config:list', 'edit',
        'admin', '2024-07-10 02:15:07', '', NULL, '参数设置菜单');
INSERT INTO `sys_menu`
VALUES (107, '通知公告', 1, 8, 'notice', 'system/notice/index', '', 1, 0, 'C', '0', '0', 'system:notice:list',
        'message', 'admin', '2024-07-10 02:15:07', '', NULL, '通知公告菜单');
INSERT INTO `sys_menu`
VALUES (108, '日志管理', 1, 9, 'log', '', '', 1, 0, 'M', '0', '0', '', 'log', 'admin', '2024-07-10 02:15:07', '', NULL,
        '日志管理菜单');
INSERT INTO `sys_menu`
VALUES (109, '在线用户', 2, 1, 'online', 'monitor/online/index', '', 1, 0, 'C', '0', '0', 'monitor:online:list',
        'online', 'admin', '2024-07-10 02:15:07', '', NULL, '在线用户菜单');
INSERT INTO `sys_menu`
VALUES (110, '定时任务', 2, 2, 'job', 'monitor/job/index', '', 1, 0, 'C', '0', '0', 'monitor:job:list', 'job', 'admin',
        '2024-07-10 02:15:07', '', NULL, '定时任务菜单');
INSERT INTO `sys_menu`
VALUES (111, '数据监控', 2, 3, 'druid', 'monitor/druid/index', '', 1, 0, 'C', '0', '0', 'monitor:druid:list', 'druid',
        'admin', '2024-07-10 02:15:07', '', NULL, '数据监控菜单');
INSERT INTO `sys_menu`
VALUES (112, '服务监控', 2, 4, 'server', 'monitor/server/index', '', 1, 0, 'C', '0', '0', 'monitor:server:list',
        'server', 'admin', '2024-07-10 02:15:07', '', NULL, '服务监控菜单');
INSERT INTO `sys_menu`
VALUES (113, '缓存监控', 2, 5, 'cache', 'monitor/cache/index', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis',
        'admin', '2024-07-10 02:15:07', '', NULL, '缓存监控菜单');
INSERT INTO `sys_menu`
VALUES (114, '缓存列表', 2, 6, 'cacheList', 'monitor/cache/list', '', 1, 0, 'C', '0', '0', 'monitor:cache:list',
        'redis-list', 'admin', '2024-07-10 02:15:07', '', NULL, '缓存列表菜单');
INSERT INTO `sys_menu`
VALUES (115, '表单构建', 3, 1, 'build', 'tool/build/index', '', 1, 0, 'C', '0', '0', 'tool:build:list', 'build',
        'admin', '2024-07-10 02:15:07', '', NULL, '表单构建菜单');
INSERT INTO `sys_menu`
VALUES (116, '代码生成', 3, 2, 'gen', 'tool/gen/index', '', 1, 0, 'C', '0', '0', 'tool:gen:list', 'code', 'admin',
        '2024-07-10 02:15:07', '', NULL, '代码生成菜单');
INSERT INTO `sys_menu`
VALUES (117, '系统接口', 3, 3, 'swagger', 'tool/swagger/index', '', 1, 0, 'C', '0', '0', 'tool:swagger:list', 'swagger',
        'admin', '2024-07-10 02:15:07', '', NULL, '系统接口菜单');
INSERT INTO `sys_menu`
VALUES (500, '操作日志', 108, 1, 'operlog', 'monitor/operlog/index', '', 1, 0, 'C', '0', '0', 'monitor:operlog:list',
        'form', 'admin', '2024-07-10 02:15:07', '', NULL, '操作日志菜单');
INSERT INTO `sys_menu`
VALUES (501, '登录日志', 108, 2, 'logininfor', 'monitor/logininfor/index', '', 1, 0, 'C', '0', '0',
        'monitor:logininfor:list', 'logininfor', 'admin', '2024-07-10 02:15:07', '', NULL, '登录日志菜单');
INSERT INTO `sys_menu`
VALUES (1000, '用户查询', 100, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:user:query', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1001, '用户新增', 100, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:user:add', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1002, '用户修改', 100, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:user:edit', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1003, '用户删除', 100, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:user:remove', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1004, '用户导出', 100, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:user:export', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1005, '用户导入', 100, 6, '', '', '', 1, 0, 'F', '0', '0', 'system:user:import', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1006, '重置密码', 100, 7, '', '', '', 1, 0, 'F', '0', '0', 'system:user:resetPwd', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1007, '角色查询', 101, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:role:query', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1008, '角色新增', 101, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:role:add', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1009, '角色修改', 101, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:role:edit', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1010, '角色删除', 101, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:role:remove', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1011, '角色导出', 101, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:role:export', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1012, '菜单查询', 102, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:query', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1013, '菜单新增', 102, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:add', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1014, '菜单修改', 102, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:edit', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1015, '菜单删除', 102, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:remove', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1016, '部门查询', 103, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:query', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1017, '部门新增', 103, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:add', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1018, '部门修改', 103, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:edit', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1019, '部门删除', 103, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:remove', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1020, '岗位查询', 104, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:post:query', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1021, '岗位新增', 104, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:post:add', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1022, '岗位修改', 104, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:post:edit', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1023, '岗位删除', 104, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:post:remove', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1024, '岗位导出', 104, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:post:export', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1025, '字典查询', 105, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:query', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1026, '字典新增', 105, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:add', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1027, '字典修改', 105, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:edit', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1028, '字典删除', 105, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:remove', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1029, '字典导出', 105, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:export', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1030, '参数查询', 106, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:query', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1031, '参数新增', 106, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:add', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1032, '参数修改', 106, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1033, '参数删除', 106, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:remove', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1034, '参数导出', 106, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:export', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1035, '公告查询', 107, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:query', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1036, '公告新增', 107, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:add', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1037, '公告修改', 107, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:edit', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1038, '公告删除', 107, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:remove', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1039, '操作查询', 500, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:query', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1040, '操作删除', 500, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:remove', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1041, '日志导出', 500, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:export', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1042, '登录查询', 501, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:query', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1043, '登录删除', 501, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:remove', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1044, '日志导出', 501, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:export', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1045, '账户解锁', 501, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:unlock', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1046, '在线查询', 109, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:query', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1047, '批量强退', 109, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:batchLogout', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1048, '单条强退', 109, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:forceLogout', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1049, '任务查询', 110, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:query', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1050, '任务新增', 110, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:add', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1051, '任务修改', 110, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:edit', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1052, '任务删除', 110, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:remove', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1053, '状态修改', 110, 5, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:changeStatus', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1054, '任务导出', 110, 6, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:export', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1055, '生成查询', 116, 1, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:query', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1056, '生成修改', 116, 2, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:edit', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1057, '生成删除', 116, 3, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:remove', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1058, '导入代码', 116, 4, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:import', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1059, '预览代码', 116, 5, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:preview', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (1060, '生成代码', 116, 6, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:code', '#', 'admin',
        '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2000, '档案管理', 0, 10, 'doc', NULL, NULL, 1, 0, 'M', '0', '0', '', 'documentation', 'admin',
        '2024-07-10 02:23:41', 'admin', '2024-07-10 02:23:51', '');
INSERT INTO `sys_menu`
VALUES (2001, '订单管理', 0, 20, 'order', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'form', 'admin', '2024-07-10 02:24:29',
        '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2002, '配货管理', 0, 30, 'distribution', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'cascader', 'admin',
        '2024-07-10 02:24:58', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2003, '库存管理', 0, 40, 'storage', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'table', 'admin',
        '2024-07-10 02:25:23', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2004, '统计面板', 0, 50, 'stat', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'chart', 'admin', '2024-07-10 02:25:54',
        '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2005, '商品分类', 2000, 1, 'product_category', 'doc/product_category/index', NULL, 1, 0, 'C', '0', '0',
        'doc:product_category:list', '#', 'admin', '2024-07-10 03:30:09', '', NULL, '商品分类菜单');
INSERT INTO `sys_menu`
VALUES (2006, '商品分类查询', 2005, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product_category:query', '#', 'admin',
        '2024-07-10 03:30:09', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2007, '商品分类新增', 2005, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product_category:add', '#', 'admin',
        '2024-07-10 03:30:09', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2008, '商品分类修改', 2005, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product_category:edit', '#', 'admin',
        '2024-07-10 03:30:09', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2009, '商品分类删除', 2005, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product_category:remove', '#', 'admin',
        '2024-07-10 03:30:09', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2010, '商品分类导出', 2005, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product_category:export', '#', 'admin',
        '2024-07-10 03:30:09', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2011, '商品类别', 2000, 1, 'product_type', 'doc/product_type/index', NULL, 1, 0, 'C', '0', '0',
        'doc:product_type:list', '#', 'admin', '2024-07-10 03:30:19', '', NULL, '商品类别菜单');
INSERT INTO `sys_menu`
VALUES (2012, '商品类别查询', 2011, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product_type:query', '#', 'admin',
        '2024-07-10 03:30:19', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2013, '商品类别新增', 2011, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product_type:add', '#', 'admin',
        '2024-07-10 03:30:19', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2014, '商品类别修改', 2011, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product_type:edit', '#', 'admin',
        '2024-07-10 03:30:19', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2015, '商品类别删除', 2011, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product_type:remove', '#', 'admin',
        '2024-07-10 03:30:19', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2016, '商品类别导出', 2011, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product_type:export', '#', 'admin',
        '2024-07-10 03:30:19', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2017, '商品', 2000, 1, 'product', 'doc/product/index', NULL, 1, 0, 'C', '0', '0', 'doc:product:list', '#',
        'admin', '2024-07-10 03:30:28', '', NULL, '商品菜单');
INSERT INTO `sys_menu`
VALUES (2018, '商品查询', 2017, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product:query', '#', 'admin',
        '2024-07-10 03:30:28', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2019, '商品新增', 2017, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product:add', '#', 'admin',
        '2024-07-10 03:30:28', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2020, '商品修改', 2017, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product:edit', '#', 'admin',
        '2024-07-10 03:30:28', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2021, '商品删除', 2017, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product:remove', '#', 'admin',
        '2024-07-10 03:30:28', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2022, '商品导出', 2017, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:product:export', '#', 'admin',
        '2024-07-10 03:30:28', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2023, '店铺', 2000, 1, 'store', 'doc/store/index', NULL, 1, 0, 'C', '0', '0', 'doc:store:list', '#', 'admin',
        '2024-07-10 03:30:40', '', NULL, '店铺菜单');
INSERT INTO `sys_menu`
VALUES (2024, '店铺查询', 2023, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:store:query', '#', 'admin',
        '2024-07-10 03:30:40', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2025, '店铺新增', 2023, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:store:add', '#', 'admin',
        '2024-07-10 03:30:40', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2026, '店铺修改', 2023, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:store:edit', '#', 'admin',
        '2024-07-10 03:30:40', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2027, '店铺删除', 2023, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:store:remove', '#', 'admin',
        '2024-07-10 03:30:40', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2028, '店铺导出', 2023, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:store:export', '#', 'admin',
        '2024-07-10 03:30:40', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2029, '供应商', 2000, 1, 'supplier', 'doc/supplier/index', NULL, 1, 0, 'C', '0', '0', 'doc:supplier:list', '#',
        'admin', '2024-07-10 03:30:46', '', NULL, '供应商菜单');
INSERT INTO `sys_menu`
VALUES (2030, '供应商查询', 2029, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:supplier:query', '#', 'admin',
        '2024-07-10 03:30:46', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2031, '供应商新增', 2029, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:supplier:add', '#', 'admin',
        '2024-07-10 03:30:46', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2032, '供应商修改', 2029, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:supplier:edit', '#', 'admin',
        '2024-07-10 03:30:46', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2033, '供应商删除', 2029, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:supplier:remove', '#', 'admin',
        '2024-07-10 03:30:46', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2034, '供应商导出', 2029, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'doc:supplier:export', '#', 'admin',
        '2024-07-10 03:30:46', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2035, '订单冲销', 2001, 2, 'order_write_off', 'order/order_write_off/index', NULL, 1, 0, 'C', '0', '0',
        'order:order_write_off:list', '#', 'admin', '2024-07-10 04:54:35', 'admin', '2024-07-10 04:55:49',
        '订单冲销菜单');
INSERT INTO `sys_menu`
VALUES (2036, '订单冲销查询', 2035, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:order_write_off:query', '#', 'admin',
        '2024-07-10 04:54:35', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2037, '订单冲销新增', 2035, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:order_write_off:add', '#', 'admin',
        '2024-07-10 04:54:35', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2038, '订单冲销修改', 2035, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:order_write_off:edit', '#', 'admin',
        '2024-07-10 04:54:35', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2039, '订单冲销删除', 2035, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:order_write_off:remove', '#', 'admin',
        '2024-07-10 04:54:35', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2040, '订单冲销导出', 2035, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:order_write_off:export', '#', 'admin',
        '2024-07-10 04:54:35', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2041, '订单', 2001, 1, 'order', 'order/order/index', NULL, 1, 0, 'C', '0', '0', 'order:order:list', '#',
        'admin', '2024-07-10 04:54:42', '', NULL, '订单菜单');
INSERT INTO `sys_menu`
VALUES (2042, '订单查询', 2041, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:order:query', '#', 'admin',
        '2024-07-10 04:54:42', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2043, '订单新增', 2041, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:order:add', '#', 'admin',
        '2024-07-10 04:54:42', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2044, '订单修改', 2041, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:order:edit', '#', 'admin',
        '2024-07-10 04:54:42', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2045, '订单删除', 2041, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:order:remove', '#', 'admin',
        '2024-07-10 04:54:42', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2046, '订单导出', 2041, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:order:export', '#', 'admin',
        '2024-07-10 04:54:42', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2047, '采购冲销', 2001, 4, 'purchase_write_off', 'order/purchase_write_off/index', NULL, 1, 0, 'C', '0', '0',
        'order:purchase_write_off:list', '#', 'admin', '2024-07-10 04:54:49', 'admin', '2024-07-10 04:55:59',
        '采购冲销菜单');
INSERT INTO `sys_menu`
VALUES (2048, '采购冲销查询', 2047, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:purchase_write_off:query', '#',
        'admin', '2024-07-10 04:54:49', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2049, '采购冲销新增', 2047, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:purchase_write_off:add', '#', 'admin',
        '2024-07-10 04:54:49', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2050, '采购冲销修改', 2047, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:purchase_write_off:edit', '#',
        'admin', '2024-07-10 04:54:49', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2051, '采购冲销删除', 2047, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:purchase_write_off:remove', '#',
        'admin', '2024-07-10 04:54:49', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2052, '采购冲销导出', 2047, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:purchase_write_off:export', '#',
        'admin', '2024-07-10 04:54:49', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2053, '采购单', 2001, 3, 'purchase', 'order/purchase/index', NULL, 1, 0, 'C', '0', '0', 'order:purchase:list',
        '#', 'admin', '2024-07-10 04:54:55', 'admin', '2024-07-10 04:55:53', '采购单菜单');
INSERT INTO `sys_menu`
VALUES (2054, '采购单查询', 2053, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:purchase:query', '#', 'admin',
        '2024-07-10 04:54:55', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2055, '采购单新增', 2053, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:purchase:add', '#', 'admin',
        '2024-07-10 04:54:55', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2056, '采购单修改', 2053, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:purchase:edit', '#', 'admin',
        '2024-07-10 04:54:55', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2057, '采购单删除', 2053, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:purchase:remove', '#', 'admin',
        '2024-07-10 04:54:55', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2058, '采购单导出', 2053, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'order:purchase:export', '#', 'admin',
        '2024-07-10 04:54:55', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2059, '出库', 2003, 2, 'outbound', 'storage/outbound/index', NULL, 1, 0, 'C', '0', '0', 'storage:outbound:list',
        '#', 'admin', '2024-07-10 07:09:38', 'admin', '2024-07-10 07:11:05', '出库菜单');
INSERT INTO `sys_menu`
VALUES (2060, '出库查询', 2059, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:outbound:query', '#', 'admin',
        '2024-07-10 07:09:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2061, '出库新增', 2059, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:outbound:add', '#', 'admin',
        '2024-07-10 07:09:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2062, '出库修改', 2059, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:outbound:edit', '#', 'admin',
        '2024-07-10 07:09:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2063, '出库删除', 2059, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:outbound:remove', '#', 'admin',
        '2024-07-10 07:09:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2064, '出库导出', 2059, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:outbound:export', '#', 'admin',
        '2024-07-10 07:09:38', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2065, '装箱', 2003, 4, 'packing', 'storage/packing/index', NULL, 1, 0, 'C', '0', '0', 'storage:packing:list',
        '#', 'admin', '2024-07-10 07:09:47', 'admin', '2024-07-10 07:11:19', '装箱菜单');
INSERT INTO `sys_menu`
VALUES (2066, '装箱查询', 2065, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:packing:query', '#', 'admin',
        '2024-07-10 07:09:47', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2067, '装箱新增', 2065, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:packing:add', '#', 'admin',
        '2024-07-10 07:09:47', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2068, '装箱修改', 2065, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:packing:edit', '#', 'admin',
        '2024-07-10 07:09:47', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2069, '装箱删除', 2065, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:packing:remove', '#', 'admin',
        '2024-07-10 07:09:47', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2070, '装箱导出', 2065, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:packing:export', '#', 'admin',
        '2024-07-10 07:09:47', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2071, '退货', 2003, 5, 'returned', 'storage/returned/index', NULL, 1, 0, 'C', '0', '0', 'storage:returned:list',
        '#', 'admin', '2024-07-10 07:09:54', 'admin', '2024-07-10 07:11:24', '退货菜单');
INSERT INTO `sys_menu`
VALUES (2072, '退货查询', 2071, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:returned:query', '#', 'admin',
        '2024-07-10 07:09:54', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2073, '退货新增', 2071, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:returned:add', '#', 'admin',
        '2024-07-10 07:09:54', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2074, '退货修改', 2071, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:returned:edit', '#', 'admin',
        '2024-07-10 07:09:54', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2075, '退货删除', 2071, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:returned:remove', '#', 'admin',
        '2024-07-10 07:09:54', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2076, '退货导出', 2071, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:returned:export', '#', 'admin',
        '2024-07-10 07:09:54', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2077, '入库', 2003, 3, 'storage', 'storage/storage/index', NULL, 1, 0, 'C', '0', '0', 'storage:storage:list',
        '#', 'admin', '2024-07-10 07:09:59', 'admin', '2024-07-10 07:11:12', '入库菜单');
INSERT INTO `sys_menu`
VALUES (2078, '入库查询', 2077, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:storage:query', '#', 'admin',
        '2024-07-10 07:09:59', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2079, '入库新增', 2077, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:storage:add', '#', 'admin',
        '2024-07-10 07:09:59', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2080, '入库修改', 2077, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:storage:edit', '#', 'admin',
        '2024-07-10 07:09:59', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2081, '入库删除', 2077, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:storage:remove', '#', 'admin',
        '2024-07-10 07:09:59', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2082, '入库导出', 2077, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:storage:export', '#', 'admin',
        '2024-07-10 07:09:59', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2083, '仓库', 2003, 1, 'storehouse', 'storage/storehouse/index', NULL, 1, 0, 'C', '0', '0',
        'storage:storehouse:list', '#', 'admin', '2024-07-10 07:10:06', '', NULL, '仓库菜单');
INSERT INTO `sys_menu`
VALUES (2084, '仓库查询', 2083, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:storehouse:query', '#', 'admin',
        '2024-07-10 07:10:06', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2085, '仓库新增', 2083, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:storehouse:add', '#', 'admin',
        '2024-07-10 07:10:06', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2086, '仓库修改', 2083, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:storehouse:edit', '#', 'admin',
        '2024-07-10 07:10:06', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2087, '仓库删除', 2083, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:storehouse:remove', '#', 'admin',
        '2024-07-10 07:10:06', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2088, '仓库导出', 2083, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'storage:storehouse:export', '#', 'admin',
        '2024-07-10 07:10:06', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2089, '配货设置', 2002, 1, 'distribution_settle', 'distribution/distribution_settle/index', NULL, 1, 0, 'C',
        '0', '0', 'distribution:distribution_settle:list', '#', 'admin', '2024-07-10 07:51:05', '', NULL,
        '配货设置菜单');
INSERT INTO `sys_menu`
VALUES (2090, '配货设置查询', 2089, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'distribution:distribution_settle:query',
        '#', 'admin', '2024-07-10 07:51:05', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2091, '配货设置新增', 2089, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'distribution:distribution_settle:add', '#',
        'admin', '2024-07-10 07:51:05', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2092, '配货设置修改', 2089, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'distribution:distribution_settle:edit', '#',
        'admin', '2024-07-10 07:51:05', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2093, '配货设置删除', 2089, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'distribution:distribution_settle:remove',
        '#', 'admin', '2024-07-10 07:51:05', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2094, '配货设置导出', 2089, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'distribution:distribution_settle:export',
        '#', 'admin', '2024-07-10 07:51:05', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2101, '配货', 2002, 1, 'distribution', 'distribution/distribution/index', NULL, 1, 0, 'C', '0', '0',
        'distribution:distribution:list', '#', 'admin', '2024-07-10 07:54:42', '', NULL, '配货菜单');
INSERT INTO `sys_menu`
VALUES (2102, '配货查询', 2101, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'distribution:distribution:query', '#', 'admin',
        '2024-07-10 07:54:42', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2103, '配货新增', 2101, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'distribution:distribution:add', '#', 'admin',
        '2024-07-10 07:54:42', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2104, '配货修改', 2101, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'distribution:distribution:edit', '#', 'admin',
        '2024-07-10 07:54:42', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2105, '配货删除', 2101, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'distribution:distribution:remove', '#', 'admin',
        '2024-07-10 07:54:42', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2106, '配货导出', 2101, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'distribution:distribution:export', '#', 'admin',
        '2024-07-10 07:54:42', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2107, '营业统计', 2004, 1, 'statistics', 'business/statistics/index', NULL, 1, 0, 'C', '0', '0', '', '#',
        'admin', '2024-07-10 09:40:09', 'admin', '2024-07-18 21:35:32', '');
INSERT INTO `sys_menu`
VALUES (2108, '订单统计', 2004, 2, 'order_statistics', 'business/order_statistics/index', NULL, 1, 0, 'C', '0', '0', '',
        '#', 'admin', '2024-07-18 21:34:21', 'admin', '2024-07-18 21:35:25', '');
INSERT INTO `sys_menu`
VALUES (2109, '采购单统计', 2004, 3, 'purchase_statistics', 'business/purchase_statistics/index', NULL, 1, 0, 'C', '0',
        '0', '', '#', 'admin', '2024-07-19 10:51:15', 'admin', '2024-07-19 10:51:24', '');
INSERT INTO `sys_menu`
VALUES (2110, '入库单统计', 2004, 4, 'storage_statistics', 'business/storage_statistics/index', NULL, 1, 0, 'C', '0',
        '0', '', '#', 'admin', '2024-07-19 11:48:58', 'admin', '2024-07-19 11:49:27', '');
INSERT INTO `sys_menu`
VALUES (2111, '出库单统计', 2004, 5, 'outbound_statistics', 'business/outbound_statistics/index', NULL, 1, 0, 'C', '0',
        '0', NULL, '#', 'admin', '2024-07-19 13:08:27', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2112, '退货统计', 2004, 6, 'returned_statistics', 'business/returned_statistics/index', NULL, 1, 0, 'C', '0',
        '0', NULL, '#', 'admin', '2024-07-19 13:26:55', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2113, '订单分析', 2004, 7, 'order_analyze', 'business/order_analyze', NULL, 1, 0, 'C', '0', '0', NULL, '#',
        'admin', '2024-07-19 14:05:19', '', NULL, '');
INSERT INTO `sys_menu`
VALUES (2114, '采购单分析', 2004, 8, 'purchase_analyze', 'business/purchase_analyze/index', NULL, 1, 0, 'C', '0', '0',
        NULL, '#', 'admin', '2024-07-19 14:24:13', '', NULL, '');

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
VALUES (1, '温馨提醒：2018-07-01 逐火之蛾新版本发布啦', '2', 0xE696B0E78988E69CACE58685E5AEB9, '0', 'admin',
        '2024-07-10 02:15:07', '', NULL, '管理员');
INSERT INTO `sys_notice`
VALUES (2, '维护通知：2018-07-01 逐火之蛾系统凌晨维护', '1', 0xE7BBB4E68AA4E58685E5AEB9, '0', 'admin',
        '2024-07-10 02:15:07', '', NULL, '管理员');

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
  AUTO_INCREMENT = 279
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '操作日志记录'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------
INSERT INTO `sys_oper_log`
VALUES (100, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createTime\":\"2024-07-10 02:15:07\",\"icon\":\"system\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1,\"menuName\":\"系统管理\",\"menuType\":\"M\",\"orderNum\":100,\"params\":{},\"parentId\":0,\"path\":\"system\",\"perms\":\"\",\"query\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 02:23:20', 20);
INSERT INTO `sys_oper_log`
VALUES (101, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createTime\":\"2024-07-10 02:15:07\",\"icon\":\"tool\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":3,\"menuName\":\"系统工具\",\"menuType\":\"M\",\"orderNum\":300,\"params\":{},\"parentId\":0,\"path\":\"tool\",\"perms\":\"\",\"query\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 02:23:23', 7);
INSERT INTO `sys_oper_log`
VALUES (102, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createTime\":\"2024-07-10 02:15:07\",\"icon\":\"monitor\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2,\"menuName\":\"系统监控\",\"menuType\":\"M\",\"orderNum\":200,\"params\":{},\"parentId\":0,\"path\":\"monitor\",\"perms\":\"\",\"query\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 02:23:27', 5);
INSERT INTO `sys_oper_log`
VALUES (103, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"documentation\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"档案管理\",\"menuType\":\"M\",\"orderNum\":1,\"params\":{},\"parentId\":0,\"path\":\"doc\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 02:23:41', 6);
INSERT INTO `sys_oper_log`
VALUES (104, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createTime\":\"2024-07-10 02:23:41\",\"icon\":\"documentation\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2000,\"menuName\":\"档案管理\",\"menuType\":\"M\",\"orderNum\":10,\"params\":{},\"parentId\":0,\"path\":\"doc\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 02:23:51', 5);
INSERT INTO `sys_oper_log`
VALUES (105, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"form\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"订单管理\",\"menuType\":\"M\",\"orderNum\":20,\"params\":{},\"parentId\":0,\"path\":\"order\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 02:24:29', 4);
INSERT INTO `sys_oper_log`
VALUES (106, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"cascader\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"配货管理\",\"menuType\":\"M\",\"orderNum\":30,\"params\":{},\"parentId\":0,\"path\":\"distribution\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 02:24:58', 5);
INSERT INTO `sys_oper_log`
VALUES (107, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"table\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"库存管理\",\"menuType\":\"M\",\"orderNum\":40,\"params\":{},\"parentId\":0,\"path\":\"storage\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 02:25:23', 5);
INSERT INTO `sys_oper_log`
VALUES (108, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"chart\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"统计面板\",\"menuType\":\"M\",\"orderNum\":50,\"params\":{},\"parentId\":0,\"path\":\"stat\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 02:25:54', 4);
INSERT INTO `sys_oper_log`
VALUES (109, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin',
        '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP',
        '{\"tables\":\"ym_store,ym_outbound,ym_order_write_off,ym_storage_detail,ym_order_detail,ym_storage,ym_purchase_detail,ym_order,ym_returned_detail,ym_purchase,ym_distribution_settle,ym_returned,ym_product_type,ym_distribution,ym_purchase_write_off,ym_product_category,ym_product,ym_supplier,ym_packing_detail,ym_storehouse_stock,ym_packing,ym_storehouse,ym_store_product,ym_outbound_detail\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 03:25:12', 552);
INSERT INTO `sys_oper_log`
VALUES (110, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"product_type\",\"className\":\"ProductType\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":191,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"类型名称\",\"columnId\":192,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CreateBy\",\"columnComment\":\"创建者\",\"columnId\":193,\"columnName\":\"create_by\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"createBy\",\"javaType\":\"String\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":true,\"tableId\":12,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CreateTime\",\"columnComment\":\"创建时间\",\"columnId\":194,\"columnName\":\"create_time\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"createTime\",\"javaType\":\"Date\",\"list\":false,\"params\":{},\"pk\":',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 03:26:07', 21);
INSERT INTO `sys_oper_log`
VALUES (111, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"product_category\",\"className\":\"ProductCategory\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":185,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":11,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"分类名称\",\"columnId\":186,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":11,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CreateBy\",\"columnComment\":\"创建者\",\"columnId\":187,\"columnName\":\"create_by\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"createBy\",\"javaType\":\"String\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":true,\"tableId\":11,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CreateTime\",\"columnComment\":\"创建时间\",\"columnId\":188,\"columnName\":\"create_time\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"createTime\",\"javaType\":\"Date\",\"list\":false,\"params\":',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 03:26:28', 10);
INSERT INTO `sys_oper_log`
VALUES (112, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"product_type\",\"className\":\"ProductType\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":191,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 03:26:07\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"类型名称\",\"columnId\":192,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":12,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 03:26:07\",\"usableColumn\":false},{\"capJavaField\":\"CreateBy\",\"columnComment\":\"创建者\",\"columnId\":193,\"columnName\":\"create_by\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"createBy\",\"javaType\":\"String\",\"list\":false,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":true,\"tableId\":12,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 03:26:07\",\"usableColumn\":false},{\"capJavaField\":\"CreateTime\",\"columnComment\":\"创建时间\",\"columnId\":194,\"columnName\":\"create_time\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 03:26:34', 12);
INSERT INTO `sys_oper_log`
VALUES (113, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"product\",\"className\":\"Product\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":168,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StoreSku\",\"columnComment\":\"店铺SKU\",\"columnId\":169,\"columnName\":\"store_sku\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storeSku\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Sku\",\"columnComment\":\"sku\",\"columnId\":170,\"columnName\":\"sku\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"sku\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":10,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductNo\",\"columnComment\":\"商品编号\",\"columnId\":171,\"columnName\":\"product_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 03:27:23', 23);
INSERT INTO `sys_oper_log`
VALUES (114, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"product\",\"className\":\"StoreProduct\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":332,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":21,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StoreId\",\"columnComment\":\"店铺id\",\"columnId\":333,\"columnName\":\"store_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storeId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":21,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"商品id\",\"columnId\":334,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":21,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StoreSku\",\"columnComment\":\"店铺SKU\",\"columnId\":335,\"columnName\":\"store_sku\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\"',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 03:28:07', 24);
INSERT INTO `sys_oper_log`
VALUES (115, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"store\",\"className\":\"Store\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":321,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":20,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"店名\",\"columnId\":322,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":20,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"地址\",\"columnId\":323,\"columnName\":\"address\",\"columnType\":\"varchar(200)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"address\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":20,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ContractPerson\",\"columnComment\":\"联系人\",\"columnId\":324,\"columnName\":\"contract_person\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 03:28:35', 16);
INSERT INTO `sys_oper_log`
VALUES (116, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"supplier\",\"className\":\"Supplier\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":380,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":381,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"地址\",\"columnId\":382,\"columnName\":\"address\",\"columnType\":\"varchar(200)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"address\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":24,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ContractPerson\",\"columnComment\":\"联系人\",\"columnId\":383,\"columnName\":\"contract_person\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"jav',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 03:29:02', 14);
INSERT INTO `sys_oper_log`
VALUES (117, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP',
        '{\"tables\":\"ym_product,ym_product_category,ym_product_type,ym_store,ym_supplier\"}', NULL, 0, NULL,
        '2024-07-10 03:29:22', 238);
INSERT INTO `sys_oper_log`
VALUES (118, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/type', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"dictName\":\"店铺类型\",\"dictType\":\"ym_store_type\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 03:33:45', 85);
INSERT INTO `sys_oper_log`
VALUES (119, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"商店\",\"dictSort\":0,\"dictType\":\"ym_store_type\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 03:33:58', 7);
INSERT INTO `sys_oper_log`
VALUES (120, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"工厂\",\"dictSort\":1,\"dictType\":\"ym_store_type\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 03:34:05', 7);
INSERT INTO `sys_oper_log`
VALUES (121, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"store\",\"className\":\"Store\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":321,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":20,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 03:28:35\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"店名\",\"columnId\":322,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":20,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 03:28:35\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"地址\",\"columnId\":323,\"columnName\":\"address\",\"columnType\":\"varchar(200)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"address\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":20,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 03:28:35\",\"usableColumn\":false},{\"capJavaField\":\"ContractPerson\",\"columnComment\":\"联系人\",\"columnId\":324,\"columnName\":\"contract_person\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdi',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 03:34:22', 43);
INSERT INTO `sys_oper_log`
VALUES (122, '商品分类', 1, 'com.ruoyi.doc.controller.ProductCategoryController.add()', 'POST', 1, 'admin', '研发部门',
        '/doc/product_category', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:53:58\",\"id\":200,\"name\":\"测试分类\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 03:53:58\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 03:53:58', 9);
INSERT INTO `sys_oper_log`
VALUES (123, '商品分类', 1, 'com.ruoyi.doc.controller.ProductCategoryController.add()', 'POST', 1, 'admin', '研发部门',
        '/doc/product_category', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:54:04\",\"id\":201,\"name\":\"测试分类1\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 03:54:04\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 03:54:04', 4);
INSERT INTO `sys_oper_log`
VALUES (124, '商品分类', 1, 'com.ruoyi.doc.controller.ProductCategoryController.add()', 'POST', 1, 'admin', '研发部门',
        '/doc/product_category', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:54:10\",\"id\":202,\"name\":\"测试分类2\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 03:54:10\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 03:54:10', 3);
INSERT INTO `sys_oper_log`
VALUES (125, '商品类别', 1, 'com.ruoyi.doc.controller.ProductTypeController.add()', 'POST', 1, 'admin', '研发部门',
        '/doc/product_type', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:54:20\",\"id\":200,\"name\":\"测试类别1\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 03:54:20\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 03:54:20', 7);
INSERT INTO `sys_oper_log`
VALUES (126, '商品类别', 1, 'com.ruoyi.doc.controller.ProductTypeController.add()', 'POST', 1, 'admin', '研发部门',
        '/doc/product_type', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:54:26\",\"id\":201,\"name\":\"测试类别2\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 03:54:26\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 03:54:26', 5);
INSERT INTO `sys_oper_log`
VALUES (127, '商品', 1, 'com.ruoyi.doc.controller.ProductController.add()', 'POST', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 04:28:45\",\"id\":200,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"productNo\":\"测试商品编号\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 04:28:45\",\"year\":\"2024\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:28:45', 11);
INSERT INTO `sys_oper_log`
VALUES (128, '店铺', 1, 'com.ruoyi.doc.controller.StoreController.add()', 'POST', 1, 'admin', '研发部门', '/doc/store',
        '127.0.0.1', '内网IP',
        '{\"address\":\"测试地址\",\"contractPerson\":\"测试联系人\",\"contractPhone\":\"测试联系电话\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 04:45:18\",\"id\":200,\"name\":\"测试店铺\",\"params\":{},\"storeProductList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"sku\":\"测试sku\",\"storeId\":200,\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"year\":\"2024\"}],\"type\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 04:45:18\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:45:18', 20);
INSERT INTO `sys_oper_log`
VALUES (129, '供应商', 1, 'com.ruoyi.doc.controller.SupplierController.add()', 'POST', 1, 'admin', '研发部门',
        '/doc/supplier', '127.0.0.1', '内网IP',
        '{\"address\":\"测试供应商地址\",\"contractPerson\":\"测试供应商联系人\",\"contractPhone\":\"测试供应商联系电话\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 04:45:46\",\"id\":200,\"name\":\"测试供应商\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 04:45:46\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:45:46', 5);
INSERT INTO `sys_oper_log`
VALUES (130, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/type', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"dictName\":\"订单状态\",\"dictType\":\"ym_order_status\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:47:17', 7);
INSERT INTO `sys_oper_log`
VALUES (131, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"未处理\",\"dictSort\":0,\"dictType\":\"ym_order_status\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:47:36', 6);
INSERT INTO `sys_oper_log`
VALUES (132, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"已处理\",\"dictSort\":1,\"dictType\":\"ym_order_status\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:47:44', 5);
INSERT INTO `sys_oper_log`
VALUES (133, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/type', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"dictName\":\"订单类型\",\"dictType\":\"ym_order_type\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:48:01', 6);
INSERT INTO `sys_oper_log`
VALUES (134, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"备货订单\",\"dictSort\":0,\"dictType\":\"ym_order_type\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:48:15', 4);
INSERT INTO `sys_oper_log`
VALUES (135, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"缺货订单\",\"dictSort\":1,\"dictType\":\"ym_order_type\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:48:23', 6);
INSERT INTO `sys_oper_log`
VALUES (136, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"order\",\"className\":\"Order\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":36,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"OrderDate\",\"columnComment\":\"订单日期\",\"columnId\":37,\"columnName\":\"order_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"orderDate\",\"javaType\":\"Date\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"OrderNo\",\"columnComment\":\"单号\",\"columnId\":38,\"columnName\":\"order_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"orderNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"DeliveryDate\",\"columnComment\":\"交货日期\",\"columnId\":39,\"columnName\":\"delivery_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"jav',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:49:11', 39);
INSERT INTO `sys_oper_log`
VALUES (137, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"order_write_off\",\"className\":\"OrderWriteOff\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":71,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"OrderId\",\"columnComment\":\"订单id\",\"columnId\":72,\"columnName\":\"order_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"orderId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"OrderNo\",\"columnComment\":\"订单编号\",\"columnId\":73,\"columnName\":\"order_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"orderNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"WriteOffDate\",\"columnComment\":\"冲销日期\",\"columnId\":74,\"columnName\":\"write_off_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequir',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:49:52', 37);
INSERT INTO `sys_oper_log`
VALUES (138, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/type', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"dictName\":\"采购单状态\",\"dictType\":\"ym_puchase_status\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:50:43', 6);
INSERT INTO `sys_oper_log`
VALUES (139, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"待审核\",\"dictSort\":0,\"dictType\":\"ym_puchase_status\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:50:56', 4);
INSERT INTO `sys_oper_log`
VALUES (140, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"审核通过\",\"dictSort\":1,\"dictType\":\"ym_puchase_status\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:51:04', 7);
INSERT INTO `sys_oper_log`
VALUES (141, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"审核未通过\",\"dictSort\":2,\"dictType\":\"ym_puchase_status\",\"dictValue\":\"2\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:51:14', 5);
INSERT INTO `sys_oper_log`
VALUES (142, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"purchase\",\"className\":\"Purchase\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":197,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PurchaseDate\",\"columnComment\":\"采购日期\",\"columnId\":198,\"columnName\":\"purchase_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"purchaseDate\",\"javaType\":\"Date\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PurchaseOrder\",\"columnComment\":\"采购单号\",\"columnId\":199,\"columnName\":\"purchase_order\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"purchaseOrder\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"SupplierId\",\"columnComment\":\"供应商id\",\"columnId\":200,\"columnName\":\"supplier_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\"',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:51:39', 18);
INSERT INTO `sys_oper_log`
VALUES (143, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"purchase_write_off\",\"className\":\"PurchaseWriteOff\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":231,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":15,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PurchaseId\",\"columnComment\":\"采购单id\",\"columnId\":232,\"columnName\":\"purchase_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"purchaseId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":15,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PurchaseNo\",\"columnComment\":\"采购单号\",\"columnId\":233,\"columnName\":\"purchase_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"purchaseNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":15,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"WriteOffDate\",\"columnComment\":\"冲销日期\",\"columnId\":234,\"columnName\":\"write_off_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"i',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:52:14', 32);
INSERT INTO `sys_oper_log`
VALUES (144, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"order_write_off\",\"className\":\"OrderWriteOff\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":71,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 04:49:52\",\"usableColumn\":false},{\"capJavaField\":\"OrderId\",\"columnComment\":\"订单id\",\"columnId\":72,\"columnName\":\"order_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"orderId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 04:49:52\",\"usableColumn\":false},{\"capJavaField\":\"OrderNo\",\"columnComment\":\"订单编号\",\"columnId\":73,\"columnName\":\"order_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"orderNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":5,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 04:49:52\",\"usableColumn\":false},{\"capJavaField\":\"WriteOffDate\",\"columnComment\":\"冲销日期\",\"columnId\":74,\"columnName\":\"write_off_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"i',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:52:21', 25);
INSERT INTO `sys_oper_log`
VALUES (145, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP',
        '{\"tables\":\"ym_order,ym_order_write_off,ym_purchase,ym_purchase_write_off\"}', NULL, 0, NULL,
        '2024-07-10 04:52:31', 233);
INSERT INTO `sys_oper_log`
VALUES (146, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"order/order_write_off/index\",\"createTime\":\"2024-07-10 04:54:35\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2035,\"menuName\":\"订单冲销\",\"menuType\":\"C\",\"orderNum\":2,\"params\":{},\"parentId\":2001,\"path\":\"order_write_off\",\"perms\":\"order:order_write_off:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:55:49', 19);
INSERT INTO `sys_oper_log`
VALUES (147, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"order/purchase/index\",\"createTime\":\"2024-07-10 04:54:55\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2053,\"menuName\":\"采购单\",\"menuType\":\"C\",\"orderNum\":3,\"params\":{},\"parentId\":2001,\"path\":\"purchase\",\"perms\":\"order:purchase:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:55:53', 6);
INSERT INTO `sys_oper_log`
VALUES (148, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"order/purchase_write_off/index\",\"createTime\":\"2024-07-10 04:54:49\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2047,\"menuName\":\"采购冲销\",\"menuType\":\"C\",\"orderNum\":4,\"params\":{},\"parentId\":2001,\"path\":\"purchase_write_off\",\"perms\":\"order:purchase_write_off:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 04:55:59', 5);
INSERT INTO `sys_oper_log`
VALUES (149, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"order\",\"className\":\"Order\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":36,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 04:49:11\",\"usableColumn\":false},{\"capJavaField\":\"OrderDate\",\"columnComment\":\"订单日期\",\"columnId\":37,\"columnName\":\"order_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"orderDate\",\"javaType\":\"Date\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 04:49:11\",\"usableColumn\":false},{\"capJavaField\":\"OrderNo\",\"columnComment\":\"单号\",\"columnId\":38,\"columnName\":\"order_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"orderNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 04:49:11\",\"usableColumn\":false},{\"capJavaField\":\"DeliveryDate\",\"columnComment\":\"交货日期\",\"columnId\":39,\"columnName\":\"delivery_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 05:04:46', 51);
INSERT INTO `sys_oper_log`
VALUES (150, '订单', 1, 'com.ruoyi.order.controller.OrderController.add()', 'POST', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 05:16:07\",\"deliveryDate\":\"2024-07-31\",\"id\":200,\"orderDate\":\"2024-07-10\",\"orderDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":0,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"orderId\":200,\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"sku\":\"测试sku\",\"status\":\"\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"year\":\"2024\"}],\"orderNo\":\"测试订单号\",\"params\":{},\"responseId\":1,\"responseName\":\"逐火之蛾\",\"status\":\"0\",\"storeId\":200,\"storeName\":\"测试店铺\",\"type\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 05:16:07\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 05:16:07', 20);
INSERT INTO `sys_oper_log`
VALUES (151, '订单', 2, 'com.ruoyi.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 05:16:07\",\"deliveryDate\":\"2024-07-31\",\"id\":200,\"orderDate\":\"2024-07-10\",\"orderDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":50,\"id\":200,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"orderId\":200,\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"sku\":\"测试sku\",\"status\":\"\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"year\":\"2024\"}],\"orderNo\":\"测试订单号\",\"params\":{},\"remark\":\"\",\"responseId\":1,\"responseName\":\"逐火之蛾\",\"status\":\"0\",\"storeId\":200,\"storeName\":\"测试店铺\",\"type\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 05:16:12\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 05:16:12', 9);
INSERT INTO `sys_oper_log`
VALUES (152, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"purchase\",\"className\":\"Purchase\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":197,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 04:51:39\",\"usableColumn\":false},{\"capJavaField\":\"PurchaseDate\",\"columnComment\":\"采购日期\",\"columnId\":198,\"columnName\":\"purchase_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"purchaseDate\",\"javaType\":\"Date\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 04:51:39\",\"usableColumn\":false},{\"capJavaField\":\"PurchaseOrder\",\"columnComment\":\"采购单号\",\"columnId\":199,\"columnName\":\"purchase_order\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"purchaseOrder\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 04:51:39\",\"usableColumn\":false},{\"capJavaField\":\"SupplierId\",\"columnComment\":\"供应商id\",\"columnId\":200,\"columnName\":\"supplier_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"inp',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 05:47:29', 48);
INSERT INTO `sys_oper_log`
VALUES (153, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门',
        '/tool/gen/synchDb/ym_order_detail', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0,
        NULL, '2024-07-10 05:47:37', 65);
INSERT INTO `sys_oper_log`
VALUES (154, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门',
        '/tool/gen/synchDb/ym_purchase_detail', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0,
        NULL, '2024-07-10 05:48:39', 54);
INSERT INTO `sys_oper_log`
VALUES (155, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"ym_purchase\"}', NULL, 0, NULL,
        '2024-07-10 05:48:54', 46);
INSERT INTO `sys_oper_log`
VALUES (156, '订单', 2, 'com.ruoyi.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 05:16:07\",\"deliveryDate\":\"2024-07-31\",\"id\":200,\"orderDate\":\"2024-07-10\",\"orderDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":50,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"orderId\":200,\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"sku\":\"测试sku\",\"status\":\"\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"year\":\"2024\"}],\"orderNo\":\"测试订单号\",\"params\":{},\"remark\":\"\",\"responseId\":1,\"responseName\":\"逐火之蛾\",\"status\":\"0\",\"storeId\":200,\"storeName\":\"测试店铺\",\"type\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 05:54:52\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 05:54:52', 23);
INSERT INTO `sys_oper_log`
VALUES (157, '订单', 2, 'com.ruoyi.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 05:16:07\",\"deliveryDate\":\"2024-07-31\",\"id\":200,\"orderDate\":\"2024-07-10\",\"orderDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":50,\"id\":200,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"orderId\":200,\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"sku\":\"测试sku\",\"status\":\"\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"year\":\"2024\"}],\"orderNo\":\"测试订单号\",\"params\":{},\"remark\":\"\",\"responseId\":1,\"responseName\":\"逐火之蛾\",\"status\":\"0\",\"storeId\":200,\"storeName\":\"测试店铺\",\"type\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 05:56:31\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 05:56:31', 9);
INSERT INTO `sys_oper_log`
VALUES (158, '订单', 3, 'com.ruoyi.order.controller.OrderController.remove()', 'DELETE', 1, 'admin', '研发部门',
        '/order/order/200', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-07-10 05:56:37', 4);
INSERT INTO `sys_oper_log`
VALUES (159, '订单', 1, 'com.ruoyi.order.controller.OrderController.add()', 'POST', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 05:56:58\",\"deliveryDate\":\"2024-07-24\",\"id\":201,\"orderDate\":\"2024-07-10\",\"orderDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":50,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"orderId\":201,\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"sku\":\"测试sku\",\"status\":\"\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"year\":\"2024\"}],\"orderNo\":\"测试订单号\",\"params\":{},\"responseId\":2,\"responseName\":\"逐火之蛾\",\"status\":\"0\",\"storeId\":200,\"storeName\":\"测试店铺\",\"type\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 05:56:58\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 05:56:58', 8);
INSERT INTO `sys_oper_log`
VALUES (160, '订单', 2, 'com.ruoyi.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 05:56:58\",\"deliveryDate\":\"2024-07-24\",\"id\":201,\"orderDate\":\"2024-07-10\",\"orderDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":50,\"id\":201,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"orderId\":201,\"params\":{},\"preOutCount\":50,\"productId\":200,\"productNo\":\"测试商品编号\",\"sku\":\"测试sku\",\"status\":\"\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"year\":\"2024\"}],\"orderNo\":\"测试订单号\",\"params\":{},\"remark\":\"\",\"responseId\":2,\"responseName\":\"逐火之蛾\",\"status\":\"0\",\"storeId\":200,\"storeName\":\"测试店铺\",\"type\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 06:07:12\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 06:07:12', 109);
INSERT INTO `sys_oper_log`
VALUES (161, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"detail\",\"className\":\"OrderDetail\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":51,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 05:47:37\",\"usableColumn\":false},{\"capJavaField\":\"OrderId\",\"columnComment\":\"订单id\",\"columnId\":52,\"columnName\":\"order_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"orderId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 05:47:37\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"商品id\",\"columnId\":53,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 05:47:37\",\"usableColumn\":false},{\"capJavaField\":\"StoreSku\",\"columnComment\":\"店铺SKU\",\"columnId\":54,\"columnName\":\"store_sku\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isE',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 06:07:35', 64);
INSERT INTO `sys_oper_log`
VALUES (162, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"ym_order_detail\"}', NULL, 0, NULL,
        '2024-07-10 06:08:08', 39);
INSERT INTO `sys_oper_log`
VALUES (163, '订单', 2, 'com.ruoyi.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 05:56:58\",\"deliveryDate\":\"2024-07-24\",\"id\":201,\"orderDate\":\"2024-07-10\",\"orderDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":50,\"id\":201,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"orderId\":201,\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"sku\":\"测试sku\",\"status\":\"\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"year\":\"2024\"}],\"orderNo\":\"测试订单号\",\"params\":{},\"remark\":\"\",\"responseId\":2,\"responseName\":\"逐火之蛾\",\"status\":\"0\",\"storeId\":200,\"storeName\":\"测试店铺\",\"type\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 06:11:29\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 06:11:29', 109);
INSERT INTO `sys_oper_log`
VALUES (164, '订单', 2, 'com.ruoyi.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 05:56:58\",\"deliveryDate\":\"2024-07-24\",\"id\":201,\"orderDate\":\"2024-07-10\",\"orderDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":50,\"id\":201,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"orderId\":201,\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"sku\":\"测试sku\",\"status\":\"\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"year\":\"2024\"}],\"orderNo\":\"测试订单号\",\"params\":{},\"remark\":\"\",\"responseId\":2,\"responseName\":\"逐火之蛾\",\"status\":\"0\",\"storeId\":200,\"storeName\":\"测试店铺\",\"type\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 06:11:36\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 06:11:36', 8);
INSERT INTO `sys_oper_log`
VALUES (165, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门',
        '/tool/gen/synchDb/ym_order_detail', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0,
        NULL, '2024-07-10 06:11:44', 64);
INSERT INTO `sys_oper_log`
VALUES (166, '订单', 2, 'com.ruoyi.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 05:56:58\",\"deliveryDate\":\"2024-07-24\",\"id\":201,\"orderDate\":\"2024-07-10\",\"orderDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":50,\"id\":201,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"orderId\":201,\"params\":{},\"preOutCount\":50,\"productId\":200,\"productNo\":\"测试商品编号\",\"sku\":\"测试sku\",\"status\":\"\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"year\":\"2024\"}],\"orderNo\":\"测试订单号\",\"params\":{},\"remark\":\"\",\"responseId\":2,\"responseName\":\"逐火之蛾\",\"status\":\"0\",\"storeId\":200,\"storeName\":\"测试店铺\",\"type\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 06:12:32\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 06:12:32', 118);
INSERT INTO `sys_oper_log`
VALUES (167, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"ym_purchase\"}', NULL, 0, NULL,
        '2024-07-10 06:13:26', 55);
INSERT INTO `sys_oper_log`
VALUES (168, '订单冲销', 1, 'com.ruoyi.order.controller.OrderWriteOffController.add()', 'POST', 1, 'admin', '研发部门',
        '/order/order_write_off', '127.0.0.1', '内网IP',
        '{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":100,\"createBy\":\"admin\",\"createTime\":\"2024-07-10 06:34:49\",\"id\":200,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"orderId\":201,\"orderNo\":\"测试订单号\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 06:34:49\",\"writeOffDate\":\"2024-07-10\",\"year\":\"2024\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 06:34:49', 97);
INSERT INTO `sys_oper_log`
VALUES (169, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/type', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"dictName\":\"采购单详情状态\",\"dictType\":\"ym_puchase_detail_status\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 06:44:33', 7);
INSERT INTO `sys_oper_log`
VALUES (170, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"待处理\",\"dictSort\":0,\"dictType\":\"ym_puchase_detail_status\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 06:44:45', 7);
INSERT INTO `sys_oper_log`
VALUES (171, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"已完成\",\"dictSort\":1,\"dictType\":\"ym_puchase_detail_status\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 06:44:51', 5);
INSERT INTO `sys_oper_log`
VALUES (172, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"detail\",\"className\":\"PurchaseDetail\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":208,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 05:48:39\",\"usableColumn\":false},{\"capJavaField\":\"PurchaseId\",\"columnComment\":\"采购单id\",\"columnId\":209,\"columnName\":\"purchase_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"purchaseId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 05:48:39\",\"usableColumn\":false},{\"capJavaField\":\"PurchaseNo\",\"columnComment\":\"采购单号\",\"columnId\":210,\"columnName\":\"purchase_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"purchaseNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 05:48:39\",\"usableColumn\":false},{\"capJavaField\":\"Count\",\"columnComment\":\"数量\",\"columnId\":211,\"columnName\":\"count\",\"columnType\":\"double\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 06:45:19', 55);
INSERT INTO `sys_oper_log`
VALUES (173, '采购单', 1, 'com.ruoyi.order.controller.PurchaseController.add()', 'POST', 1, 'admin', '研发部门',
        '/order/purchase', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 06:48:11\",\"id\":200,\"params\":{},\"purchaseDate\":\"2024-07-10\",\"purchaseDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":100,\"deliveryDate\":\"2024-07-17\",\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"preInCount\":100,\"productId\":200,\"productNo\":\"测试商品编号\",\"purchaseId\":200,\"purchaseNo\":\"\",\"sku\":\"测试sku\",\"status\":\"0\",\"storeSku\":\"测试店铺SKU\",\"totalPrice\":6000,\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"year\":\"2024\"}],\"purchaseOrder\":\"测试采购单号\",\"status\":\"0\",\"supplierId\":200,\"supplierName\":\"测试供应商\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 06:48:11\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 06:48:11', 17);
INSERT INTO `sys_oper_log`
VALUES (174, '采购冲销', 1, 'com.ruoyi.order.controller.PurchaseWriteOffController.add()', 'POST', 1, 'admin',
        '研发部门', '/order/purchase_write_off', '127.0.0.1', '内网IP',
        '{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":1000,\"createBy\":\"admin\",\"createTime\":\"2024-07-10 06:56:27\",\"id\":200,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"purchaseId\":200,\"purchaseNo\":\"测试采购单号\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 06:56:27\",\"writeOffDate\":\"2024-07-10\",\"year\":\"2024\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 06:56:27', 6);
INSERT INTO `sys_oper_log`
VALUES (175, '代码生成', 3, 'com.ruoyi.generator.controller.GenController.remove()', 'DELETE', 1, 'admin', '研发部门',
        '/tool/gen/23', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-07-10 06:57:52', 10);
INSERT INTO `sys_oper_log`
VALUES (176, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin',
        '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"ym_storehouse_stock\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 06:57:56', 39);
INSERT INTO `sys_oper_log`
VALUES (177, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"stock\",\"className\":\"StorehouseStock\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":392,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 06:57:56\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseId\",\"columnComment\":\"仓库id\",\"columnId\":393,\"columnName\":\"storehouse_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 06:57:56\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storehouseId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"商品id\",\"columnId\":394,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 06:57:56\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StoreSku\",\"columnComment\":\"店铺SKU\",\"columnId\":395,\"columnName\":\"store_sku\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 06:57:56\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 06:58:59', 31);
INSERT INTO `sys_oper_log`
VALUES (178, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"storehouse\",\"className\":\"Storehouse\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":350,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":22,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Name\",\"columnComment\":\"名称\",\"columnId\":351,\"columnName\":\"name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"name\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":22,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Address\",\"columnComment\":\"地址\",\"columnId\":352,\"columnName\":\"address\",\"columnType\":\"varchar(200)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"address\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":22,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ContractPerson\",\"columnComment\":\"联系人\",\"columnId\":353,\"columnName\":\"contract_person\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 06:59:34', 23);
INSERT INTO `sys_oper_log`
VALUES (179, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"detail\",\"className\":\"StorageDetail\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":301,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":19,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StorageId\",\"columnComment\":\"入库id\",\"columnId\":302,\"columnName\":\"storage_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storageId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":19,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"商品id\",\"columnId\":303,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":19,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StoreSku\",\"columnComment\":\"店铺SKU\",\"columnId\":304,\"columnName\":\"store_sku\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequire',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:00:06', 25);
INSERT INTO `sys_oper_log`
VALUES (180, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"storage\",\"className\":\"Storage\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":287,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":18,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StorageNo\",\"columnComment\":\"入库单号\",\"columnId\":288,\"columnName\":\"storage_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storageNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":18,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseId\",\"columnComment\":\"仓库id\",\"columnId\":289,\"columnName\":\"storehouse_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storehouseId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":18,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseName\",\"columnComment\":\"仓库名称\",\"columnId\":290,\"columnName\":\"storehouse_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQue',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:00:27', 20);
INSERT INTO `sys_oper_log`
VALUES (181, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"detail\",\"className\":\"OutboundDetail\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":110,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"OutboundId\",\"columnComment\":\"出库id\",\"columnId\":111,\"columnName\":\"outbound_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"outboundId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"商品id\",\"columnId\":112,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":7,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StoreSku\",\"columnComment\":\"店铺SKU\",\"columnId\":113,\"columnName\":\"store_sku\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequir',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:01:00', 23);
INSERT INTO `sys_oper_log`
VALUES (182, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"outbound\",\"className\":\"Outbound\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":93,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"OutboundNo\",\"columnComment\":\"出库单号\",\"columnId\":94,\"columnName\":\"outbound_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"outboundNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PackageNo\",\"columnComment\":\"箱号\",\"columnId\":95,\"columnName\":\"package_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"packageNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Weight\",\"columnComment\":\"重量\",\"columnId\":96,\"columnName\":\"weight\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"ja',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:01:18', 25);
INSERT INTO `sys_oper_log`
VALUES (183, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"storage\",\"className\":\"Storage\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":287,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":18,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:00:27\",\"usableColumn\":false},{\"capJavaField\":\"StorageNo\",\"columnComment\":\"入库单号\",\"columnId\":288,\"columnName\":\"storage_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storageNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":18,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:00:27\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseId\",\"columnComment\":\"仓库id\",\"columnId\":289,\"columnName\":\"storehouse_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storehouseId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":18,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:00:27\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseName\",\"columnComment\":\"仓库名称\",\"columnId\":290,\"columnName\":\"storehouse_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"in',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:01:27', 23);
INSERT INTO `sys_oper_log`
VALUES (184, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"detail\",\"className\":\"PackingDetail\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":148,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PackingId\",\"columnComment\":\"装箱id\",\"columnId\":149,\"columnName\":\"packing_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"packingId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"商品id\",\"columnId\":150,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":9,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StoreSku\",\"columnComment\":\"店铺SKU\",\"columnId\":151,\"columnName\":\"store_sku\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:01:45', 28);
INSERT INTO `sys_oper_log`
VALUES (185, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"packing\",\"className\":\"Packing\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":130,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PackingNo\",\"columnComment\":\"出库单号\",\"columnId\":131,\"columnName\":\"packing_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"packingNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PackageNo\",\"columnComment\":\"箱号\",\"columnId\":132,\"columnName\":\"package_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"packageNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Weight\",\"columnComment\":\"重量\",\"columnId\":133,\"columnName\":\"weight\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"jav',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:02:10', 23);
INSERT INTO `sys_oper_log`
VALUES (186, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"detail\",\"className\":\"ReturnedDetail\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":267,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":17,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ReturnedId\",\"columnComment\":\"退货id\",\"columnId\":268,\"columnName\":\"returned_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"returnedId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":17,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"商品id\",\"columnId\":269,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":17,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StoreSku\",\"columnComment\":\"店铺SKU\",\"columnId\":270,\"columnName\":\"store_sku\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isReq',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:02:22', 25);
INSERT INTO `sys_oper_log`
VALUES (187, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"detail\",\"className\":\"ReturnedDetail\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":267,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":17,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:02:22\",\"usableColumn\":false},{\"capJavaField\":\"ReturnedId\",\"columnComment\":\"退货id\",\"columnId\":268,\"columnName\":\"returned_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"returnedId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":17,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:02:22\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"商品id\",\"columnId\":269,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":17,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:02:22\",\"usableColumn\":false},{\"capJavaField\":\"StoreSku\",\"columnComment\":\"店铺SKU\",\"columnId\":270,\"columnName\":\"store_sku\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:02:40', 22);
INSERT INTO `sys_oper_log`
VALUES (188, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"detail\",\"className\":\"ReturnedDetail\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":267,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":17,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:02:40\",\"usableColumn\":false},{\"capJavaField\":\"ReturnedId\",\"columnComment\":\"退货id\",\"columnId\":268,\"columnName\":\"returned_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"returnedId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":17,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:02:40\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"商品id\",\"columnId\":269,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":17,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:02:40\",\"usableColumn\":false},{\"capJavaField\":\"StoreSku\",\"columnComment\":\"店铺SKU\",\"columnId\":270,\"columnName\":\"store_sku\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:02:56', 24);
INSERT INTO `sys_oper_log`
VALUES (189, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"returned\",\"className\":\"Returned\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":253,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":16,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ReturnedNo\",\"columnComment\":\"退货单号\",\"columnId\":254,\"columnName\":\"returned_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"returnedNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":16,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseId\",\"columnComment\":\"仓库id\",\"columnId\":255,\"columnName\":\"storehouse_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storehouseId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":16,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseName\",\"columnComment\":\"仓库名称\",\"columnId\":256,\"columnName\":\"storehouse_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:03:16', 16);
INSERT INTO `sys_oper_log`
VALUES (190, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/type', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"dictName\":\"出库发货方式\",\"dictType\":\"ym_out_delivery_method\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:05:07', 4);
INSERT INTO `sys_oper_log`
VALUES (191, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"陆运\",\"dictSort\":0,\"dictType\":\"ym_out_delivery_method\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:05:20', 5);
INSERT INTO `sys_oper_log`
VALUES (192, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"海运\",\"dictSort\":1,\"dictType\":\"ym_out_delivery_method\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:05:28', 4);
INSERT INTO `sys_oper_log`
VALUES (193, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"outbound\",\"className\":\"Outbound\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":93,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:01:18\",\"usableColumn\":false},{\"capJavaField\":\"OutboundNo\",\"columnComment\":\"出库单号\",\"columnId\":94,\"columnName\":\"outbound_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"outboundNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:01:18\",\"usableColumn\":false},{\"capJavaField\":\"PackageNo\",\"columnComment\":\"箱号\",\"columnId\":95,\"columnName\":\"package_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"packageNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:01:18\",\"usableColumn\":false},{\"capJavaField\":\"Weight\",\"columnComment\":\"重量\",\"columnId\":96,\"columnName\":\"weight\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:05:56', 23);
INSERT INTO `sys_oper_log`
VALUES (194, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/type', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"dictName\":\"装箱发货方式\",\"dictType\":\"ym_packing_deliver_method\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:06:35', 4);
INSERT INTO `sys_oper_log`
VALUES (195, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"陆运\",\"dictSort\":0,\"dictType\":\"ym_packing_deliver_method\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:06:48', 5);
INSERT INTO `sys_oper_log`
VALUES (196, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"海运\",\"dictSort\":1,\"dictType\":\"ym_packing_deliver_method\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:06:55', 4);
INSERT INTO `sys_oper_log`
VALUES (197, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/type', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"dictName\":\"装箱状态\",\"dictType\":\"ym_packing_status\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:07:53', 3);
INSERT INTO `sys_oper_log`
VALUES (198, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"待处理\",\"dictSort\":0,\"dictType\":\"ym_packing_status\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:08:05', 4);
INSERT INTO `sys_oper_log`
VALUES (199, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"已处理\",\"dictSort\":1,\"dictType\":\"ym_packing_status\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:08:12', 4);
INSERT INTO `sys_oper_log`
VALUES (200, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"packing\",\"className\":\"Packing\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":130,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:02:10\",\"usableColumn\":false},{\"capJavaField\":\"PackingNo\",\"columnComment\":\"出库单号\",\"columnId\":131,\"columnName\":\"packing_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"packingNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:02:10\",\"usableColumn\":false},{\"capJavaField\":\"PackageNo\",\"columnComment\":\"箱号\",\"columnId\":132,\"columnName\":\"package_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"packageNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:02:10\",\"usableColumn\":false},{\"capJavaField\":\"Weight\",\"columnComment\":\"重量\",\"columnId\":133,\"columnName\":\"weight\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:08:19', 27);
INSERT INTO `sys_oper_log`
VALUES (201, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"packing\",\"className\":\"Packing\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":130,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:08:19\",\"usableColumn\":false},{\"capJavaField\":\"PackingNo\",\"columnComment\":\"出库单号\",\"columnId\":131,\"columnName\":\"packing_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"packingNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:08:19\",\"usableColumn\":false},{\"capJavaField\":\"PackageNo\",\"columnComment\":\"箱号\",\"columnId\":132,\"columnName\":\"package_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"packageNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":8,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:08:19\",\"usableColumn\":false},{\"capJavaField\":\"Weight\",\"columnComment\":\"重量\",\"columnId\":133,\"columnName\":\"weight\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:08:32', 25);
INSERT INTO `sys_oper_log`
VALUES (202, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP',
        '{\"tables\":\"ym_outbound,ym_packing,ym_returned,ym_storage,ym_storehouse\"}', NULL, 0, NULL,
        '2024-07-10 07:09:11', 178);
INSERT INTO `sys_oper_log`
VALUES (203, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"storage/outbound/index\",\"createTime\":\"2024-07-10 07:09:38\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2059,\"menuName\":\"出库\",\"menuType\":\"C\",\"orderNum\":2,\"params\":{},\"parentId\":2003,\"path\":\"outbound\",\"perms\":\"storage:outbound:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:11:05', 17);
INSERT INTO `sys_oper_log`
VALUES (204, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"storage/storage/index\",\"createTime\":\"2024-07-10 07:09:59\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2077,\"menuName\":\"入库\",\"menuType\":\"C\",\"orderNum\":3,\"params\":{},\"parentId\":2003,\"path\":\"storage\",\"perms\":\"storage:storage:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:11:12', 6);
INSERT INTO `sys_oper_log`
VALUES (205, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"storage/packing/index\",\"createTime\":\"2024-07-10 07:09:47\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2065,\"menuName\":\"装箱\",\"menuType\":\"C\",\"orderNum\":4,\"params\":{},\"parentId\":2003,\"path\":\"packing\",\"perms\":\"storage:packing:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:11:19', 7);
INSERT INTO `sys_oper_log`
VALUES (206, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"storage/returned/index\",\"createTime\":\"2024-07-10 07:09:54\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2071,\"menuName\":\"退货\",\"menuType\":\"C\",\"orderNum\":5,\"params\":{},\"parentId\":2003,\"path\":\"returned\",\"perms\":\"storage:returned:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:11:24', 4);
INSERT INTO `sys_oper_log`
VALUES (207, '仓库', 1, 'com.ruoyi.storage.controller.StorehouseController.add()', 'POST', 1, 'admin', '研发部门',
        '/storage/storehouse', '127.0.0.1', '内网IP',
        '{\"address\":\"测试仓库地址\",\"contractPerson\":\"测试仓库联系人\",\"contractPhone\":\"测试仓库联系方式\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 07:15:36\",\"id\":200,\"name\":\"测试仓库\",\"params\":{},\"storehouseStockList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":80,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"storehouseId\":200,\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"year\":\"2024\"}],\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 07:15:36\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:15:36', 29);
INSERT INTO `sys_oper_log`
VALUES (208, '出库', 1, 'com.ruoyi.storage.controller.OutboundController.add()', 'POST', 1, 'admin', '研发部门',
        '/storage/outbound', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 07:24:58\",\"deliveryType\":\"0\",\"id\":200,\"outboundDate\":\"2024-07-10\",\"outboundDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":500,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"outboundId\":200,\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"year\":\"2024\"}],\"outboundNo\":\"测试出库单号\",\"packageNo\":\"测试出库单箱号\",\"params\":{},\"responseId\":2,\"responseName\":\"逐火之蛾\",\"storeId\":200,\"storeName\":\"测试店铺\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 07:24:58\",\"weight\":\"测试出库单重量\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:24:58', 18);
INSERT INTO `sys_oper_log`
VALUES (209, '出库', 2, 'com.ruoyi.storage.controller.OutboundController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/storage/outbound', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 07:24:58\",\"deliveryType\":\"0\",\"id\":200,\"outboundDate\":\"2024-07-10\",\"outboundDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":500,\"id\":200,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"outboundId\":200,\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"year\":\"2024\"}],\"outboundNo\":\"测试出库单号\",\"packageNo\":\"测试出库单箱号\",\"params\":{},\"remark\":\"\",\"responseId\":2,\"responseName\":\"逐火之蛾\",\"storeId\":200,\"storeName\":\"测试店铺\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 07:26:03\",\"weight\":\"测试出库单重量\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:26:03', 9);
INSERT INTO `sys_oper_log`
VALUES (210, '入库', 1, 'com.ruoyi.storage.controller.StorageController.add()', 'POST', 1, 'admin', '研发部门',
        '/storage/storage', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 07:33:27\",\"id\":200,\"params\":{},\"responseId\":2,\"responseName\":\"逐火之蛾\",\"storageDate\":\"2024-07-10\",\"storageDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":300.0,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storageId\":200,\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"year\":\"2024\"}],\"storageNo\":\"测试入库单号\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"supplierId\":200,\"supplierName\":\"测试供应商\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 07:33:27\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:33:27', 15);
INSERT INTO `sys_oper_log`
VALUES (211, '装箱', 1, 'com.ruoyi.storage.controller.PackingController.add()', 'POST', 1, 'admin', '研发部门',
        '/storage/packing', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 07:41:38\",\"deliveryType\":\"0\",\"id\":200,\"outboundDate\":\"2024-07-17\",\"packageNo\":\"测试装箱单箱号\",\"packingDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":500.0,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"packingId\":200,\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"year\":\"2024\"}],\"packingNo\":\"测试装箱单号\",\"params\":{},\"responseId\":1,\"responseName\":\"逐火之蛾\",\"status\":\"0\",\"storeId\":200,\"storeName\":\"测试店铺\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 07:41:38\",\"weight\":\"测试装箱单重量\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:41:38', 15);
INSERT INTO `sys_oper_log`
VALUES (212, '退货', 1, 'com.ruoyi.storage.controller.ReturnedController.add()', 'POST', 1, 'admin', '研发部门',
        '/storage/returned', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 07:44:30\",\"id\":200,\"params\":{},\"responseId\":1,\"responseName\":\"逐火之蛾\",\"returnedDate\":\"2024-07-18\",\"returnedDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":800.0,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"remark\":\"\",\"returnedId\":200,\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"year\":\"2024\"}],\"returnedNo\":\"测试退货单号\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"supplierId\":200,\"supplierName\":\"测试供应商\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 07:44:30\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:44:30', 17);
INSERT INTO `sys_oper_log`
VALUES (213, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"distribution_settle\",\"className\":\"DistributionSettle\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":27,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StartDay\",\"columnComment\":\"订单开始天数\",\"columnId\":28,\"columnName\":\"start_day\",\"columnType\":\"double\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"startDay\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"EndDay\",\"columnComment\":\"订单结束天数\",\"columnId\":29,\"columnName\":\"end_day\",\"columnType\":\"double\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"endDay\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Method\",\"columnComment\":\"配货方式\",\"columnId\":30,\"columnName\":\"method\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"java',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:48:37', 25);
INSERT INTO `sys_oper_log`
VALUES (214, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"distribution\",\"className\":\"Distribution\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseId\",\"columnComment\":\"仓库id\",\"columnId\":2,\"columnName\":\"storehouse_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storehouseId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseName\",\"columnComment\":\"仓库名称\",\"columnId\":3,\"columnName\":\"storehouse_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"storehouseName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"OrderId\",\"columnComment\":\"订单id\",\"columnId\":4,\"columnName\":\"order_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQ',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:49:07', 38);
INSERT INTO `sys_oper_log`
VALUES (215, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/type', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"dictName\":\"配货方式\",\"dictType\":\"ym_distribution_deliver_method\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:49:55', 8);
INSERT INTO `sys_oper_log`
VALUES (216, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"快递\",\"dictSort\":0,\"dictType\":\"ym_distribution_deliver_method\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:50:09', 8);
INSERT INTO `sys_oper_log`
VALUES (217, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin',
        '研发部门', '/system/dict/data', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"自提\",\"dictSort\":1,\"dictType\":\"ym_distribution_deliver_method\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:50:16', 5);
INSERT INTO `sys_oper_log`
VALUES (218, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"distribution\",\"className\":\"Distribution\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:49:07\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseId\",\"columnComment\":\"仓库id\",\"columnId\":2,\"columnName\":\"storehouse_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storehouseId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:49:07\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseName\",\"columnComment\":\"仓库名称\",\"columnId\":3,\"columnName\":\"storehouse_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"storehouseName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:49:07\",\"usableColumn\":false},{\"capJavaField\":\"OrderId\",\"columnComment\":\"订单id\",\"columnId\":4,\"columnName\":\"order_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:50:27', 40);
INSERT INTO `sys_oper_log`
VALUES (219, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"distribution\",\"className\":\"Distribution\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:50:27\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseId\",\"columnComment\":\"仓库id\",\"columnId\":2,\"columnName\":\"storehouse_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storehouseId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:50:27\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseName\",\"columnComment\":\"仓库名称\",\"columnId\":3,\"columnName\":\"storehouse_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"storehouseName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:50:27\",\"usableColumn\":false},{\"capJavaField\":\"OrderId\",\"columnComment\":\"订单id\",\"columnId\":4,\"columnName\":\"order_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:50:34', 36);
INSERT INTO `sys_oper_log`
VALUES (220, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP',
        '{\"tables\":\"ym_distribution,ym_distribution_settle\"}', NULL, 0, NULL, '2024-07-10 07:50:38', 164);
INSERT INTO `sys_oper_log`
VALUES (221, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"distribution_settle\",\"className\":\"DistributionSettle\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":27,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:48:37\",\"usableColumn\":false},{\"capJavaField\":\"StartDay\",\"columnComment\":\"订单开始天数\",\"columnId\":28,\"columnName\":\"start_day\",\"columnType\":\"double\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"startDay\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:48:37\",\"usableColumn\":false},{\"capJavaField\":\"EndDay\",\"columnComment\":\"订单结束天数\",\"columnId\":29,\"columnName\":\"end_day\",\"columnType\":\"double\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"endDay\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:48:37\",\"usableColumn\":false},{\"capJavaField\":\"Method\",\"columnComment\":\"配货方式\",\"columnId\":30,\"columnName\":\"method\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"ym_distribution_deliver_method\",\"edit\":true,\"htmlType\":\"select\",\"i',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:52:13', 59);
INSERT INTO `sys_oper_log`
VALUES (222, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"distribution_settle\",\"className\":\"DistributionSettle\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":27,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:52:12\",\"usableColumn\":false},{\"capJavaField\":\"StartDay\",\"columnComment\":\"订单开始天数\",\"columnId\":28,\"columnName\":\"start_day\",\"columnType\":\"double\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"startDay\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:52:12\",\"usableColumn\":false},{\"capJavaField\":\"EndDay\",\"columnComment\":\"订单结束天数\",\"columnId\":29,\"columnName\":\"end_day\",\"columnType\":\"double\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"endDay\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":2,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:52:12\",\"usableColumn\":false},{\"capJavaField\":\"Method\",\"columnComment\":\"配货方式\",\"columnId\":30,\"columnName\":\"method\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"ym_distribution_deliver_method\",\"edit\":true,\"htmlType\":\"select\",\"i',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:53:11', 29);
INSERT INTO `sys_oper_log`
VALUES (223, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"distribution\",\"className\":\"Distribution\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:50:34\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseId\",\"columnComment\":\"仓库id\",\"columnId\":2,\"columnName\":\"storehouse_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storehouseId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:50:34\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseName\",\"columnComment\":\"仓库名称\",\"columnId\":3,\"columnName\":\"storehouse_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"storehouseName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:50:34\",\"usableColumn\":false},{\"capJavaField\":\"OrderId\",\"columnComment\":\"订单id\",\"columnId\":4,\"columnName\":\"order_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 07:53:19', 43);
INSERT INTO `sys_oper_log`
VALUES (224, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin',
        '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP',
        '{\"tables\":\"ym_distribution,ym_distribution_settle\"}', NULL, 0, NULL, '2024-07-10 07:53:23', 69);
INSERT INTO `sys_oper_log`
VALUES (225, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2096', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-07-10 07:54:20', 13);
INSERT INTO `sys_oper_log`
VALUES (226, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2097', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-07-10 07:54:22', 8);
INSERT INTO `sys_oper_log`
VALUES (227, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2098', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-07-10 07:54:24', 8);
INSERT INTO `sys_oper_log`
VALUES (228, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2099', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-07-10 07:54:27', 5);
INSERT INTO `sys_oper_log`
VALUES (229, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2100', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-07-10 07:54:30', 5);
INSERT INTO `sys_oper_log`
VALUES (230, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/system/menu/2095', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-07-10 07:54:34', 6);
INSERT INTO `sys_oper_log`
VALUES (231, '配货', 1, 'com.ruoyi.distribution.controller.DistributionController.add()', 'POST', 1, 'admin',
        '研发部门', '/distribution/distribution', '127.0.0.1', '内网IP',
        '{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":200.0,\"createBy\":\"admin\",\"createTime\":\"2024-07-10 08:05:01\",\"distributionType\":\"1\",\"id\":200,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"orderId\":201,\"orderNo\":\"测试订单号\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"responseId\":1,\"responseName\":\"逐火之蛾\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 08:05:01\",\"year\":\"2024\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 08:05:01', 15);
INSERT INTO `sys_oper_log`
VALUES (232, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门',
        '/tool/gen/synchDb/ym_distribution', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0,
        NULL, '2024-07-10 08:07:07', 75);
INSERT INTO `sys_oper_log`
VALUES (233, '配货', 1, 'com.ruoyi.distribution.controller.DistributionController.add()', 'POST', 1, 'admin',
        '研发部门', '/distribution/distribution', '127.0.0.1', '内网IP',
        '{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":500,\"createBy\":\"admin\",\"createTime\":\"2024-07-10 08:08:54\",\"distributionDate\":\"2024-07-10\",\"distributionType\":\"0\",\"id\":200,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"orderId\":201,\"orderNo\":\"测试订单号\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"responseId\":1,\"responseName\":\"逐火之蛾\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 08:08:54\",\"year\":\"2024\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 08:08:54', 94);
INSERT INTO `sys_oper_log`
VALUES (234, '配货', 1, 'com.ruoyi.distribution.controller.DistributionController.add()', 'POST', 1, 'admin',
        '研发部门', '/distribution/distribution', '127.0.0.1', '内网IP',
        '{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":20,\"createBy\":\"admin\",\"createTime\":\"2024-07-10 08:33:43\",\"distributionDate\":\"2024-07-11\",\"distributionType\":\"0\",\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"orderId\":201,\"orderNo\":\"测试订单号\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"responseId\":1,\"responseName\":\"逐火之蛾\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 08:33:43\",\"year\":\"2024\"}',
        NULL, 1,
        '\r\n### Error updating database.  Cause: java.sql.SQLException: Field \'storehouse_id\' doesn\'t have a default value\r\n### The error may exist in file [E:\\WorkSpace\\yaman-erp\\RuoYi-Vue\\ruoyi-admin\\target\\classes\\mapper\\distribution\\DistributionMapper.xml]\r\n### The error may involve com.ruoyi.distribution.mapper.DistributionMapper.insertDistribution-Inline\r\n### The error occurred while setting parameters\r\n### SQL: insert into ym_distribution          ( distribution_date,                                       order_id,             order_no,             distribution_type,             response_id,             response_name,             product_id,             store_sku,             sku,             product_no,             jan,             unit_price,             year,             type_id,             type_name,             category_id,             category_name,             img,             count,                          create_by,             create_time,             update_by,             update_time )           values ( ?,                                       ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,             ?,                          ?,             ?,             ?,             ? )\r\n### Cause: java.sql.SQLException: Field \'storehouse_id\' doesn\'t have a default value\n; Field \'storehouse_id\' doesn\'t have a default value; nested exception is java.sql.SQLException: Field \'storehouse_id\' doesn\'t have a default value',
        '2024-07-10 08:33:43', 35);
INSERT INTO `sys_oper_log`
VALUES (235, '配货', 1, 'com.ruoyi.distribution.controller.DistributionController.add()', 'POST', 1, 'admin',
        '研发部门', '/distribution/distribution', '127.0.0.1', '内网IP',
        '{\"categoryName\":\"测试分类1\",\"count\":20,\"createBy\":\"admin\",\"createTime\":\"2024-07-10 08:36:10\",\"distributionDate\":\"2024-07-11\",\"distributionType\":\"1\",\"id\":201,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"orderId\":201,\"orderNo\":\"测试订单号\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"responseId\":1,\"responseName\":\"逐火之蛾\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"storehouseId\":200,\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 08:36:10\",\"year\":\"2024\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 08:36:10', 5);
INSERT INTO `sys_oper_log`
VALUES (236, '配货', 1, 'com.ruoyi.distribution.controller.DistributionController.add()', 'POST', 1, 'admin',
        '研发部门', '/distribution/distribution', '127.0.0.1', '内网IP',
        '{\"categoryName\":\"测试分类1\",\"count\":20,\"createBy\":\"admin\",\"createTime\":\"2024-07-10 08:37:45\",\"distributionDate\":\"2024-07-03\",\"distributionType\":\"0\",\"id\":202,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"orderId\":201,\"orderNo\":\"测试订单号\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"responseId\":1,\"responseName\":\"逐火之蛾\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"updateBy\":\"admin\",\"updateTime\":\"2024-07-10 08:37:45\",\"year\":\"2024\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 08:37:45', 7);
INSERT INTO `sys_oper_log`
VALUES (237, '配货', 3, 'com.ruoyi.distribution.controller.DistributionController.remove()', 'DELETE', 1, 'admin',
        '研发部门', '/distribution/distribution/201', '127.0.0.1', '内网IP', '{}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 08:37:56', 5);
INSERT INTO `sys_oper_log`
VALUES (238, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门',
        '/tool/gen/synchDb/ym_outbound_detail', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0,
        NULL, '2024-07-10 08:43:44', 69);
INSERT INTO `sys_oper_log`
VALUES (239, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"detail\",\"className\":\"OrderDetail\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":51,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 06:11:44\",\"usableColumn\":false},{\"capJavaField\":\"OrderId\",\"columnComment\":\"订单id\",\"columnId\":52,\"columnName\":\"order_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"orderId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 06:11:44\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"商品id\",\"columnId\":53,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 06:11:44\",\"usableColumn\":false},{\"capJavaField\":\"StoreSku\",\"columnComment\":\"店铺SKU\",\"columnId\":54,\"columnName\":\"store_sku\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isE',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 08:44:29', 40);
INSERT INTO `sys_oper_log`
VALUES (240, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"business/statistics/\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"营业统计\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2004,\"path\":\"statistics\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 09:40:09', 96);
INSERT INTO `sys_oper_log`
VALUES (241, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"business/statistics/index\",\"createTime\":\"2024-07-10 09:40:09\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2107,\"menuName\":\"营业统计\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2004,\"path\":\"statistics\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 09:40:22', 8);
INSERT INTO `sys_oper_log`
VALUES (242, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"detail\",\"className\":\"OrderDetail\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":51,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 08:44:29\",\"usableColumn\":false},{\"capJavaField\":\"OrderId\",\"columnComment\":\"订单id\",\"columnId\":52,\"columnName\":\"order_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"orderId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 08:44:29\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"商品id\",\"columnId\":53,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":4,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 08:44:29\",\"usableColumn\":false},{\"capJavaField\":\"StoreSku\",\"columnComment\":\"店铺SKU\",\"columnId\":54,\"columnName\":\"store_sku\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isE',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 10:14:57', 66);
INSERT INTO `sys_oper_log`
VALUES (243, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"distribution\",\"className\":\"Distribution\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 08:07:07\",\"usableColumn\":false},{\"capJavaField\":\"DistributionDate\",\"columnComment\":\"配货日期\",\"columnId\":412,\"columnName\":\"distribution_date\",\"columnType\":\"datetime\",\"createBy\":\"\",\"createTime\":\"2024-07-10 08:07:07\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"distributionDate\",\"javaType\":\"Date\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseId\",\"columnComment\":\"仓库id\",\"columnId\":2,\"columnName\":\"storehouse_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storehouseId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 08:07:07\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseName\",\"columnComment\":\"仓库名称\",\"columnId\":3,\"columnName\":\"storehouse_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"inse',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-10 10:15:22', 44);
INSERT INTO `sys_oper_log`
VALUES (244, '商品', 2, 'com.ruoyi.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 04:28:45\",\"id\":200,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-07-18 10:50:46\",\"year\":\"2024\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-18 10:50:46', 13);
INSERT INTO `sys_oper_log`
VALUES (245, '商品', 2, 'com.ruoyi.doc.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/doc/product', '127.0.0.1', '内网IP',
        '{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 04:28:45\",\"id\":200,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg,/profile/upload/2024/07/18/images_20240718105229A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"updateBy\":\"admin\",\"updateTime\":\"2024-07-18 10:52:36\",\"year\":\"2024\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-18 10:52:36', 6);
INSERT INTO `sys_oper_log`
VALUES (246, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"distribution\",\"className\":\"Distribution\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":1,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 10:15:22\",\"usableColumn\":false},{\"capJavaField\":\"DistributionDate\",\"columnComment\":\"配货日期\",\"columnId\":412,\"columnName\":\"distribution_date\",\"columnType\":\"datetime\",\"createBy\":\"\",\"createTime\":\"2024-07-10 08:07:07\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"distributionDate\",\"javaType\":\"Date\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 10:15:22\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseId\",\"columnComment\":\"仓库id\",\"columnId\":2,\"columnName\":\"storehouse_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storehouseId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":1,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 10:15:22\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseName\",\"columnComment\":\"仓库名称\",\"columnId\":3,\"columnName\":\"storehouse_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlTy',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-18 15:46:47', 72);
INSERT INTO `sys_oper_log`
VALUES (247, '订单', 2, 'com.ruoyi.order.controller.OrderController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/order', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 05:56:58\",\"deliveryDate\":\"2024-07-24\",\"id\":201,\"orderDate\":\"2024-07-10\",\"orderDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":50.0,\"createTime\":\"2024-07-10 00:00:00\",\"id\":201,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"orderId\":201,\"params\":{},\"preOutCount\":50.0,\"productId\":200,\"productNo\":\"测试商品编号\",\"sku\":\"测试sku\",\"status\":\"\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"year\":\"2024\"}],\"orderNo\":\"测试订单号\",\"params\":{},\"remark\":\"\",\"responseId\":2,\"responseName\":\"逐火之蛾\",\"status\":\"0\",\"storeId\":200,\"storeName\":\"测试店铺\",\"type\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-18 21:28:46\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-18 21:28:46', 105);
INSERT INTO `sys_oper_log`
VALUES (248, '采购单', 2, 'com.ruoyi.order.controller.PurchaseController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/order/purchase', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 06:48:11\",\"id\":200,\"params\":{},\"purchaseDate\":\"2024-07-10\",\"purchaseDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":100.0,\"createTime\":\"2024-07-10 00:00:00\",\"deliveryDate\":\"2024-07-17\",\"id\":200,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"preInCount\":100.0,\"productId\":200,\"productNo\":\"测试商品编号\",\"purchaseId\":200,\"purchaseNo\":\"\",\"sku\":\"测试sku\",\"status\":\"0\",\"storeSku\":\"测试店铺SKU\",\"totalPrice\":6000.0,\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"year\":\"2024\"}],\"purchaseOrder\":\"测试采购单号\",\"remark\":\"\",\"status\":\"0\",\"supplierId\":200,\"supplierName\":\"测试供应商\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-18 21:28:50\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-18 21:28:50', 17);
INSERT INTO `sys_oper_log`
VALUES (249, '出库', 2, 'com.ruoyi.storage.controller.OutboundController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/storage/outbound', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 07:24:58\",\"deliveryType\":\"0\",\"id\":200,\"outboundDate\":\"2024-07-10\",\"outboundDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":500.0,\"createTime\":\"2024-07-10 00:00:00\",\"id\":200,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"outboundId\":200,\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"year\":\"2024\"}],\"outboundNo\":\"测试出库单号\",\"packageNo\":\"测试出库单箱号\",\"params\":{},\"remark\":\"\",\"responseId\":2,\"responseName\":\"逐火之蛾\",\"storeId\":200,\"storeName\":\"测试店铺\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-18 21:28:57\",\"weight\":\"测试出库单重量\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-18 21:28:57', 16);
INSERT INTO `sys_oper_log`
VALUES (250, '入库', 2, 'com.ruoyi.storage.controller.StorageController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/storage/storage', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-10 07:33:28\",\"id\":200,\"params\":{},\"remark\":\"\",\"responseId\":2,\"responseName\":\"逐火之蛾\",\"storageDate\":\"2024-07-10\",\"storageDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":300.0,\"createTime\":\"2024-07-10 00:00:00\",\"id\":200,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storageId\":200,\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"year\":\"2024\"}],\"storageNo\":\"测试入库单号\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"supplierId\":200,\"supplierName\":\"测试供应商\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-18 21:29:01\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-18 21:29:01', 16);
INSERT INTO `sys_oper_log`
VALUES (251, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"business/order_statistics/index\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"订单统计\",\"menuType\":\"C\",\"orderNum\":2,\"params\":{},\"parentId\":2004,\"path\":\"order_statistics\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-18 21:34:21', 11);
INSERT INTO `sys_oper_log`
VALUES (252, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"business/order_statistics/index\",\"createTime\":\"2024-07-18 21:34:21\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2108,\"menuName\":\"订单统计\",\"menuType\":\"C\",\"orderNum\":2,\"params\":{},\"parentId\":2004,\"path\":\"order_statistics\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-18 21:35:25', 6);
INSERT INTO `sys_oper_log`
VALUES (253, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"business/statistics/index\",\"createTime\":\"2024-07-10 09:40:09\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2107,\"menuName\":\"营业统计\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":2004,\"path\":\"statistics\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-18 21:35:32', 5);
INSERT INTO `sys_oper_log`
VALUES (254, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"order\",\"className\":\"Order\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":36,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 05:04:46\",\"usableColumn\":false},{\"capJavaField\":\"OrderDate\",\"columnComment\":\"订单日期\",\"columnId\":37,\"columnName\":\"order_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"orderDate\",\"javaType\":\"Date\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"BETWEEN\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 05:04:46\",\"usableColumn\":false},{\"capJavaField\":\"OrderNo\",\"columnComment\":\"单号\",\"columnId\":38,\"columnName\":\"order_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"orderNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":3,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 05:04:46\",\"usableColumn\":false},{\"capJavaField\":\"DeliveryDate\",\"columnComment\":\"交货日期\",\"columnId\":39,\"columnName\":\"delivery_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-18 21:37:17', 37);
INSERT INTO `sys_oper_log`
VALUES (255, '入库', 1, 'com.ruoyi.storage.controller.StorageController.add()', 'POST', 1, 'admin', '研发部门',
        '/storage/storage', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-19 09:03:37\",\"params\":{},\"responseId\":2,\"responseName\":\"逐火之蛾\",\"storageDate\":\"2024-07-19\",\"storageDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":800.0,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg,/profile/upload/2024/07/18/images_20240718105229A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"year\":\"2024\"}],\"storageNo\":\"测试入库单2\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"supplierId\":200,\"supplierName\":\"测试供应商\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-19 09:03:37\"}',
        NULL, 1,
        'Cannot invoke \"com.ruoyi.order.domain.PurchaseDetail.getPreInCount()\" because \"purchaseDetail\" is null',
        '2024-07-19 09:03:37', 23);
INSERT INTO `sys_oper_log`
VALUES (256, '入库', 1, 'com.ruoyi.storage.controller.StorageController.add()', 'POST', 1, 'admin', '研发部门',
        '/storage/storage', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-19 09:03:43\",\"params\":{},\"responseId\":2,\"responseName\":\"逐火之蛾\",\"storageDate\":\"2024-07-19\",\"storageDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":800.0,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg,/profile/upload/2024/07/18/images_20240718105229A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"year\":\"2024\"}],\"storageNo\":\"测试入库单2\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"supplierId\":200,\"supplierName\":\"测试供应商\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-19 09:03:43\"}',
        NULL, 1,
        'Cannot invoke \"com.ruoyi.order.domain.PurchaseDetail.getPreInCount()\" because \"purchaseDetail\" is null',
        '2024-07-19 09:03:43', 3);
INSERT INTO `sys_oper_log`
VALUES (257, '入库', 1, 'com.ruoyi.storage.controller.StorageController.add()', 'POST', 1, 'admin', '研发部门',
        '/storage/storage', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-19 09:03:47\",\"params\":{},\"responseId\":2,\"responseName\":\"逐火之蛾\",\"storageDate\":\"2024-07-19\",\"storageDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":800.0,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg,/profile/upload/2024/07/18/images_20240718105229A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"year\":\"2024\"}],\"storageNo\":\"测试入库单2\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"supplierId\":200,\"supplierName\":\"测试供应商\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-19 09:03:47\"}',
        NULL, 1,
        'Cannot invoke \"com.ruoyi.order.domain.PurchaseDetail.getPreInCount()\" because \"purchaseDetail\" is null',
        '2024-07-19 09:03:47', 4);
INSERT INTO `sys_oper_log`
VALUES (258, '入库', 1, 'com.ruoyi.storage.controller.StorageController.add()', 'POST', 1, 'admin', '研发部门',
        '/storage/storage', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-19 09:05:45\",\"params\":{},\"responseId\":2,\"responseName\":\"逐火之蛾\",\"storageDate\":\"2024-07-19\",\"storageDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":800.0,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg,/profile/upload/2024/07/18/images_20240718105229A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"year\":\"2024\"}],\"storageNo\":\"测试入库单2\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"supplierId\":200,\"supplierName\":\"测试供应商\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-19 09:05:45\"}',
        NULL, 1,
        'Cannot invoke \"com.ruoyi.order.domain.PurchaseDetail.getPreInCount()\" because \"purchaseDetail\" is null',
        '2024-07-19 09:06:45', 59832);
INSERT INTO `sys_oper_log`
VALUES (259, '入库', 1, 'com.ruoyi.storage.controller.StorageController.add()', 'POST', 1, 'admin', '研发部门',
        '/storage/storage', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-19 09:08:09\",\"params\":{},\"responseId\":2,\"responseName\":\"逐火之蛾\",\"storageDate\":\"2024-07-19\",\"storageDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":800.0,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg,/profile/upload/2024/07/18/images_20240718105229A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"year\":\"2024\"}],\"storageNo\":\"测试入库单2\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"supplierId\":200,\"supplierName\":\"测试供应商\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-19 09:08:09\"}',
        NULL, 1,
        'Cannot invoke \"com.ruoyi.order.domain.PurchaseDetail.getPreInCount()\" because \"purchaseDetail\" is null',
        '2024-07-19 09:08:28', 19168);
INSERT INTO `sys_oper_log`
VALUES (260, '入库', 1, 'com.ruoyi.storage.controller.StorageController.add()', 'POST', 1, 'admin', '研发部门',
        '/storage/storage', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-19 09:08:31\",\"params\":{},\"responseId\":2,\"responseName\":\"逐火之蛾\",\"storageDate\":\"2024-07-19\",\"storageDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":800.0,\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg,/profile/upload/2024/07/18/images_20240718105229A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"year\":\"2024\"}],\"storageNo\":\"测试入库单2\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"supplierId\":200,\"supplierName\":\"测试供应商\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-19 09:08:31\"}',
        NULL, 1,
        'Cannot invoke \"com.ruoyi.order.domain.PurchaseDetail.getPreInCount()\" because \"purchaseDetail\" is null',
        '2024-07-19 09:08:49', 18365);
INSERT INTO `sys_oper_log`
VALUES (261, '入库', 1, 'com.ruoyi.storage.controller.StorageController.add()', 'POST', 1, 'admin', '研发部门',
        '/storage/storage', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-19 09:10:18\",\"id\":201,\"params\":{},\"responseId\":2,\"responseName\":\"逐火之蛾\",\"storageDate\":\"2024-07-19\",\"storageDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":700.0,\"createTime\":\"2024-07-19 00:00:00\",\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg,/profile/upload/2024/07/18/images_20240718105229A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storageId\":201,\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"year\":\"2024\"}],\"storageNo\":\"测试入库单2\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"supplierId\":200,\"supplierName\":\"测试供应商\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-19 09:10:18\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-19 09:10:30', 12879);
INSERT INTO `sys_oper_log`
VALUES (262, '入库', 1, 'com.ruoyi.storage.controller.StorageController.add()', 'POST', 1, 'admin', '研发部门',
        '/storage/storage', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-19 09:10:40\",\"id\":202,\"params\":{},\"responseId\":2,\"responseName\":\"逐火之蛾\",\"storageDate\":\"2024-07-19\",\"storageDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":800.0,\"createTime\":\"2024-07-19 00:00:00\",\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg,/profile/upload/2024/07/18/images_20240718105229A001.jpg\",\"jan\":\"测试正规JAN\",\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storageId\":202,\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60.0,\"year\":\"2024\"}],\"storageNo\":\"测试入库单2\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"supplierId\":200,\"supplierName\":\"测试供应商\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-19 09:10:40\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-19 09:10:40', 10);
INSERT INTO `sys_oper_log`
VALUES (263, '出库', 1, 'com.ruoyi.storage.controller.OutboundController.add()', 'POST', 1, 'admin', '研发部门',
        '/storage/outbound', '127.0.0.1', '内网IP',
        '{\"createBy\":\"admin\",\"createTime\":\"2024-07-19 09:14:31\",\"deliveryType\":\"0\",\"id\":201,\"outboundDate\":\"2024-07-19\",\"outboundDetailList\":[{\"categoryId\":201,\"categoryName\":\"测试分类1\",\"count\":250.0,\"createTime\":\"2024-07-19 00:00:00\",\"img\":\"/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg,/profile/upload/2024/07/18/images_20240718105229A001.jpg\",\"jan\":\"测试正规JAN\",\"outboundId\":201,\"params\":{},\"productId\":200,\"productNo\":\"测试商品编号\",\"remark\":\"\",\"sku\":\"测试sku\",\"storeSku\":\"测试店铺SKU\",\"typeId\":200,\"typeName\":\"测试类别1\",\"unitPrice\":60,\"year\":\"2024\"}],\"outboundNo\":\"测试出库单2\",\"packageNo\":\"测试箱号2\",\"params\":{},\"responseId\":2,\"responseName\":\"逐火之蛾\",\"storeId\":200,\"storeName\":\"测试店铺\",\"storehouseId\":200,\"storehouseName\":\"测试仓库\",\"updateBy\":\"admin\",\"updateTime\":\"2024-07-19 09:14:31\",\"weight\":\"测试重量2\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-19 09:14:31', 121);
INSERT INTO `sys_oper_log`
VALUES (264, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"purchase\",\"className\":\"Purchase\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":197,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 05:47:29\",\"usableColumn\":false},{\"capJavaField\":\"PurchaseDate\",\"columnComment\":\"采购日期\",\"columnId\":198,\"columnName\":\"purchase_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"purchaseDate\",\"javaType\":\"Date\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"BETWEEN\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 05:47:29\",\"usableColumn\":false},{\"capJavaField\":\"PurchaseOrder\",\"columnComment\":\"采购单号\",\"columnId\":199,\"columnName\":\"purchase_order\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"purchaseOrder\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":13,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 05:47:29\",\"usableColumn\":false},{\"capJavaField\":\"SupplierId\",\"columnComment\":\"供应商id\",\"columnId\":200,\"columnName\":\"supplier_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\"',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-19 10:46:17', 46);
INSERT INTO `sys_oper_log`
VALUES (265, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"/business/purchase_statistics/index\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"采购单统计\",\"menuType\":\"C\",\"orderNum\":3,\"params\":{},\"parentId\":2004,\"path\":\"purchase_statistics\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-19 10:51:15', 100);
INSERT INTO `sys_oper_log`
VALUES (266, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"business/purchase_statistics/index\",\"createTime\":\"2024-07-19 10:51:15\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2109,\"menuName\":\"采购单统计\",\"menuType\":\"C\",\"orderNum\":3,\"params\":{},\"parentId\":2004,\"path\":\"purchase_statistics\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-19 10:51:24', 9);
INSERT INTO `sys_oper_log`
VALUES (267, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"detail\",\"className\":\"PurchaseDetail\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":208,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 06:45:18\",\"usableColumn\":false},{\"capJavaField\":\"PurchaseId\",\"columnComment\":\"采购单id\",\"columnId\":209,\"columnName\":\"purchase_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"purchaseId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 06:45:18\",\"usableColumn\":false},{\"capJavaField\":\"PurchaseNo\",\"columnComment\":\"采购单号\",\"columnId\":210,\"columnName\":\"purchase_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"purchaseNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":14,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 06:45:18\",\"usableColumn\":false},{\"capJavaField\":\"Count\",\"columnComment\":\"数量\",\"columnId\":211,\"columnName\":\"count\",\"columnType\":\"double\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-19 10:52:45', 62);
INSERT INTO `sys_oper_log`
VALUES (268, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"storage\",\"className\":\"Storage\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":287,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":18,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:01:27\",\"usableColumn\":false},{\"capJavaField\":\"StorageNo\",\"columnComment\":\"入库单号\",\"columnId\":288,\"columnName\":\"storage_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storageNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":18,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:01:27\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseId\",\"columnComment\":\"仓库id\",\"columnId\":289,\"columnName\":\"storehouse_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storehouseId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":18,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:01:27\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseName\",\"columnComment\":\"仓库名称\",\"columnId\":290,\"columnName\":\"storehouse_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"in',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-19 11:31:56', 59);
INSERT INTO `sys_oper_log`
VALUES (269, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"business/storage_statistics/index\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"入库单统计\",\"menuType\":\"C\",\"orderNum\":4,\"params\":{},\"parentId\":2107,\"path\":\"storage_statistics\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-19 11:48:58', 93);
INSERT INTO `sys_oper_log`
VALUES (270, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"business/storage_statistics/index\",\"createTime\":\"2024-07-19 11:48:58\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2110,\"menuName\":\"入库单统计\",\"menuType\":\"C\",\"orderNum\":4,\"params\":{},\"parentId\":2004,\"path\":\"storage_statistics\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-19 11:49:27', 6);
INSERT INTO `sys_oper_log`
VALUES (271, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"outbound\",\"className\":\"Outbound\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":93,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:05:56\",\"usableColumn\":false},{\"capJavaField\":\"OutboundNo\",\"columnComment\":\"出库单号\",\"columnId\":94,\"columnName\":\"outbound_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"outboundNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:05:56\",\"usableColumn\":false},{\"capJavaField\":\"PackageNo\",\"columnComment\":\"箱号\",\"columnId\":95,\"columnName\":\"package_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"packageNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":6,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:05:56\",\"usableColumn\":false},{\"capJavaField\":\"Weight\",\"columnComment\":\"重量\",\"columnId\":96,\"columnName\":\"weight\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:11\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-19 13:05:59', 65);
INSERT INTO `sys_oper_log`
VALUES (272, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"business/outbound_statistics/index\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"出库单统计\",\"menuType\":\"C\",\"orderNum\":5,\"params\":{},\"parentId\":2004,\"path\":\"outbound_statistics\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-19 13:08:27', 102);
INSERT INTO `sys_oper_log`
VALUES (273, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门',
        '/tool/gen', '127.0.0.1', '内网IP',
        '{\"businessName\":\"returned\",\"className\":\"Returned\",\"columns\":[{\"capJavaField\":\"Id\",\"columnComment\":\"主键id\",\"columnId\":253,\"columnName\":\"id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"id\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":16,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:03:16\",\"usableColumn\":false},{\"capJavaField\":\"ReturnedNo\",\"columnComment\":\"退货单号\",\"columnId\":254,\"columnName\":\"returned_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"returnedNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":2,\"superColumn\":false,\"tableId\":16,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:03:16\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseId\",\"columnComment\":\"仓库id\",\"columnId\":255,\"columnName\":\"storehouse_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"1\",\"javaField\":\"storehouseId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":true,\"sort\":3,\"superColumn\":false,\"tableId\":16,\"updateBy\":\"\",\"updateTime\":\"2024-07-10 07:03:16\",\"usableColumn\":false},{\"capJavaField\":\"StorehouseName\",\"columnComment\":\"仓库名称\",\"columnId\":256,\"columnName\":\"storehouse_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-07-10 03:25:12\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-19 13:24:39', 60);
INSERT INTO `sys_oper_log`
VALUES (274, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"business/returned_statistics/index\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"退货统计\",\"menuType\":\"C\",\"orderNum\":6,\"params\":{},\"parentId\":2004,\"path\":\"returned_statistics\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-19 13:26:55', 11);
INSERT INTO `sys_oper_log`
VALUES (275, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"business/order_analyze\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"订单分析\",\"menuType\":\"C\",\"orderNum\":7,\"params\":{},\"parentId\":2004,\"path\":\"order_analyze\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-19 14:05:19', 95);
INSERT INTO `sys_oper_log`
VALUES (276, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"business/purchase_analyze/index\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"采购单统计\",\"menuType\":\"C\",\"orderNum\":8,\"params\":{},\"parentId\":2004,\"path\":\"purchase_analyze\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"新增菜单\'采购单统计\'失败，菜单名称已存在\",\"code\":500}', 0, NULL, '2024-07-19 14:24:00', 14);
INSERT INTO `sys_oper_log`
VALUES (277, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门',
        '/system/menu', '127.0.0.1', '内网IP',
        '{\"children\":[],\"component\":\"business/purchase_analyze/index\",\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"采购单分析\",\"menuType\":\"C\",\"orderNum\":8,\"params\":{},\"parentId\":2004,\"path\":\"purchase_analyze\",\"status\":\"0\",\"visible\":\"0\"}',
        '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-07-19 14:24:13', 9);
INSERT INTO `sys_oper_log`
VALUES (278, '商品', 3, 'com.ruoyi.doc.controller.ProductController.remove()', 'DELETE', 1, 'admin', '研发部门',
        '/doc/product/201', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL,
        '2024-07-19 15:58:49', 10);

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
VALUES (1, 'ceo', '董事长', 1, '0', 'admin', '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_post`
VALUES (2, 'se', '项目经理', 2, '0', 'admin', '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_post`
VALUES (3, 'hr', '人力资源', 3, '0', 'admin', '2024-07-10 02:15:07', '', NULL, '');
INSERT INTO `sys_post`
VALUES (4, 'user', '普通员工', 4, '0', 'admin', '2024-07-10 02:15:07', '', NULL, '');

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
VALUES (1, '超级管理员', 'admin', 1, '1', 1, 1, '0', '0', 'admin', '2024-07-10 02:15:07', '', NULL, '超级管理员');
INSERT INTO `sys_role`
VALUES (2, '普通角色', 'common', 2, '2', 1, 1, '0', '0', 'admin', '2024-07-10 02:15:07', '', NULL, '普通角色');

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
VALUES (1, NULL, 103, 'admin', '逐火之蛾', '00', 'peng_hongru@163.com', '15888888888', '1', '',
        '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2024-07-19 17:58:19',
        'admin', '2024-07-10 02:15:07', '', '2024-07-19 17:58:19', '管理员');
INSERT INTO `sys_user`
VALUES (2, NULL, 105, 'test', '逐火之蛾', '00', 'peng_hongru@163.com', '15666666666', '1', '',
        '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2024-07-10 02:15:07',
        'admin', '2024-07-10 02:15:07', '', NULL, '测试员');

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

-- ----------------------------
-- Table structure for ym_distribution
-- ----------------------------
DROP TABLE IF EXISTS `ym_distribution`;
CREATE TABLE `ym_distribution`
(
    `id`                bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `distribution_date` datetime                                                      NOT NULL COMMENT '配货日期',
    `storehouse_id`     bigint(20)                                                    NOT NULL COMMENT '仓库id',
    `storehouse_name`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '仓库名称',
    `order_id`          bigint(20)                                                    NOT NULL COMMENT '订单id',
    `order_no`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '订单编号',
    `distribution_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL DEFAULT '' COMMENT '配货方式',
    `response_id`       bigint(20)                                                    NOT NULL COMMENT '负责人id',
    `response_name`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '负责人名称',
    `product_id`        bigint(20)                                                    NOT NULL COMMENT '商品id',
    `store_sku`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '店铺SKU',
    `sku`               varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT 'sku',
    `product_no`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '商品编号',
    `jan`               varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '正规JAN',
    `unit_price`        double                                                        NULL     DEFAULT 0 COMMENT '单价',
    `year`              varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '年份',
    `type_id`           bigint(20)                                                    NULL     DEFAULT NULL COMMENT '类别id',
    `type_name`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '类别名称',
    `category_id`       bigint(20)                                                    NULL     DEFAULT NULL COMMENT '分类id',
    `category_name`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '分类名称',
    `img`               longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL COMMENT '图片',
    `count`             double                                                        NOT NULL DEFAULT 0 COMMENT '数量',
    `remark`            varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`       datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`         varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`       datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 203
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '配货表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_distribution
-- ----------------------------
INSERT INTO `ym_distribution`
VALUES (200, '2024-07-10 00:00:00', 200, '测试仓库', 201, '测试订单号', '0', 1, '逐火之蛾', 200, '测试店铺SKU',
        '测试sku', '测试商品编号', '测试正规JAN', 60, '2024', 200, '测试类别1', 201, '测试分类1',
        '/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg', 500, '', 'admin', '2024-07-10 08:08:54',
        'admin', '2024-07-10 08:08:54');
INSERT INTO `ym_distribution`
VALUES (202, '2024-07-03 00:00:00', 200, '测试仓库', 201, '测试订单号', '0', 1, '逐火之蛾', 200, '测试店铺SKU',
        '测试sku', '测试商品编号', '测试正规JAN', 60, '2024', 200, '测试类别1', NULL, '测试分类1',
        '/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg', 20, '', 'admin', '2024-07-10 08:37:46',
        'admin', '2024-07-10 08:37:46');

-- ----------------------------
-- Table structure for ym_distribution_settle
-- ----------------------------
DROP TABLE IF EXISTS `ym_distribution_settle`;
CREATE TABLE `ym_distribution_settle`
(
    `id`          bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `start_day`   double                                                        NOT NULL DEFAULT 0 COMMENT '订单开始天数',
    `end_day`     double                                                        NOT NULL DEFAULT 0 COMMENT '订单结束天数',
    `method`      varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL DEFAULT '' COMMENT '配货方式',
    `remark`      varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time` datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time` datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '配货设置表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_distribution_settle
-- ----------------------------

-- ----------------------------
-- Table structure for ym_order
-- ----------------------------
DROP TABLE IF EXISTS `ym_order`;
CREATE TABLE `ym_order`
(
    `id`            bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `order_date`    datetime                                                      NULL DEFAULT NULL COMMENT '订单日期',
    `order_no`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '单号',
    `delivery_date` datetime                                                      NULL DEFAULT NULL COMMENT '交货日期',
    `store_id`      bigint(20)                                                    NULL DEFAULT NULL COMMENT '店铺id',
    `store_name`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT NULL COMMENT '店铺名称',
    `response_id`   bigint(20)                                                    NULL DEFAULT NULL COMMENT '负责人id',
    `response_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT NULL COMMENT '负责人名称',
    `type`          varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT '' COMMENT '订单类型',
    `status`        varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT '' COMMENT '状态',
    `remark`        varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '备注',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '创建者',
    `create_time`   datetime                                                      NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT '' COMMENT '更新者',
    `update_time`   datetime                                                      NULL DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 204
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '订单表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_order
-- ----------------------------
INSERT INTO `ym_order`
VALUES (201, '2024-07-10 00:00:00', '测试订单号', '2024-07-24 00:00:00', 200, '测试店铺', 2, '逐火之蛾', '0', '0', '',
        'admin', '2024-07-10 05:56:58', 'admin', '2024-07-18 21:28:46');
INSERT INTO `ym_order`
VALUES (203, '2024-11-15 00:00:00', 'rqwerq', '2024-11-15 00:00:00', NULL, 'fasaf', NULL, 'fas', 'as', '0', '', '',
        NULL, '', NULL);

-- ----------------------------
-- Table structure for ym_order_detail
-- ----------------------------
DROP TABLE IF EXISTS `ym_order_detail`;
CREATE TABLE `ym_order_detail`
(
    `id`            bigint(20)                                                   NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `order_id`      bigint(20)                                                   NULL     DEFAULT NULL COMMENT '订单id',
    `product_id`    bigint(20)                                                   NULL     DEFAULT NULL COMMENT '商品id',
    `store_sku`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '店铺SKU',
    `sku`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT 'sku',
    `product_no`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '商品编号',
    `jan`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '正规JAN',
    `unit_price`    double                                                       NULL     DEFAULT 0 COMMENT '单价',
    `year`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '年份',
    `type_id`       bigint(20)                                                   NULL     DEFAULT NULL COMMENT '类别id',
    `type_name`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '类别名称',
    `category_id`   bigint(20)                                                   NULL     DEFAULT NULL COMMENT '分类id',
    `category_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '分类名称',
    `img`           longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci    NULL COMMENT '图片',
    `count`         double                                                       NULL     DEFAULT 0 COMMENT '数量',
    `pre_out_count` double                                                       NULL     DEFAULT 0 COMMENT '待出库数量',
    `status`        varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '状态',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '创建者',
    `create_time`   datetime                                                     NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '更新者',
    `update_time`   datetime                                                     NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 203
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '订单详情表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_order_detail
-- ----------------------------
INSERT INTO `ym_order_detail`
VALUES (201, 201, 200, '测试店铺SKU', '测试sku', '测试商品编号', '测试正规JAN', 60, '2024', 200, '测试类别1', 201,
        '测试分类1', '/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg', 50, 0, '', NULL,
        '2024-07-10 00:00:00', NULL, NULL);
INSERT INTO `ym_order_detail`
VALUES (202, 203, NULL, 'asdf', 'fasdf', 'fsadf', 'fff', 30, '2024', NULL, 'ff', NULL, 'aa', '', 20, 20, '0', NULL,
        '2024-11-15 00:00:00', NULL, NULL);

-- ----------------------------
-- Table structure for ym_order_write_off
-- ----------------------------
DROP TABLE IF EXISTS `ym_order_write_off`;
CREATE TABLE `ym_order_write_off`
(
    `id`             bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `order_id`       bigint(20)                                                    NOT NULL COMMENT '订单id',
    `order_no`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '订单编号',
    `write_off_date` datetime                                                      NOT NULL COMMENT '冲销日期',
    `product_id`     bigint(20)                                                    NOT NULL COMMENT '商品id',
    `store_sku`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '店铺SKU',
    `sku`            varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT 'sku',
    `product_no`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '商品编号',
    `jan`            varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '正规JAN',
    `unit_price`     double                                                        NULL     DEFAULT 0 COMMENT '单价',
    `year`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '年份',
    `type_id`        bigint(20)                                                    NULL     DEFAULT NULL COMMENT '类别id',
    `type_name`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '类别名称',
    `category_id`    bigint(20)                                                    NULL     DEFAULT NULL COMMENT '分类id',
    `category_name`  varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '分类名称',
    `img`            longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL COMMENT '图片',
    `count`          double                                                        NOT NULL DEFAULT 0 COMMENT '冲销数量',
    `remark`         varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`    datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`    datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 201
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '订单冲销表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_order_write_off
-- ----------------------------
INSERT INTO `ym_order_write_off`
VALUES (200, 201, '测试订单号', '2024-07-10 00:00:00', 200, '测试店铺SKU', '测试sku', '测试商品编号', '测试正规JAN', 60,
        '2024', 200, '测试类别1', 201, '测试分类1', '/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg',
        100, '', 'admin', '2024-07-10 06:34:49', 'admin', '2024-07-10 06:34:49');

-- ----------------------------
-- Table structure for ym_outbound
-- ----------------------------
DROP TABLE IF EXISTS `ym_outbound`;
CREATE TABLE `ym_outbound`
(
    `id`              bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `outbound_no`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '出库单号',
    `package_no`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '箱号',
    `weight`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '重量',
    `delivery_type`   varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '发货方式',
    `storehouse_id`   bigint(20)                                                    NULL     DEFAULT NULL COMMENT '仓库id',
    `storehouse_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '仓库名称',
    `response_id`     bigint(20)                                                    NULL     DEFAULT NULL COMMENT '负责人id',
    `response_name`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '负责人名称',
    `store_id`        bigint(20)                                                    NULL     DEFAULT NULL COMMENT '店铺id',
    `store_name`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '店铺名称',
    `outbound_date`   datetime                                                      NULL     DEFAULT NULL COMMENT '出库日期',
    `remark`          varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`     datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`     datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 203
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '出库表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_outbound
-- ----------------------------
INSERT INTO `ym_outbound`
VALUES (200, '测试出库单号', '测试出库单箱号', '测试出库单重量', '0', 200, '测试仓库', 2, '逐火之蛾', 200, '测试店铺',
        '2024-07-10 00:00:00', '', 'admin', '2024-07-10 07:24:58', 'admin', '2024-07-18 21:28:57');
INSERT INTO `ym_outbound`
VALUES (201, '测试出库单2', '测试箱号2', '测试重量2', '0', 200, '测试仓库', 2, '逐火之蛾', 200, '测试店铺',
        '2024-07-19 00:00:00', '', 'admin', '2024-07-19 09:14:32', 'admin', '2024-07-19 09:14:32');
INSERT INTO `ym_outbound`
VALUES (202, '', '', '', '', NULL, '', NULL, 'adsfasf', NULL, 'fasdfa', NULL, '', '', NULL, '', NULL);

-- ----------------------------
-- Table structure for ym_outbound_detail
-- ----------------------------
DROP TABLE IF EXISTS `ym_outbound_detail`;
CREATE TABLE `ym_outbound_detail`
(
    `id`            bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `outbound_id`   bigint(20)                                                    NULL     DEFAULT NULL COMMENT '出库id',
    `product_id`    bigint(20)                                                    NULL     DEFAULT NULL COMMENT '商品id',
    `store_sku`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '店铺SKU',
    `sku`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT 'sku',
    `product_no`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '商品编号',
    `jan`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '正规JAN',
    `unit_price`    double                                                        NULL     DEFAULT 0 COMMENT '单价',
    `year`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '年份',
    `type_id`       bigint(20)                                                    NULL     DEFAULT NULL COMMENT '类别id',
    `type_name`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '类别名称',
    `category_id`   bigint(20)                                                    NULL     DEFAULT NULL COMMENT '分类id',
    `category_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '分类名称',
    `img`           longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL COMMENT '图片',
    `count`         double                                                        NOT NULL DEFAULT 0 COMMENT '数量',
    `remark`        varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`   datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`   datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 203
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '入库详情表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_outbound_detail
-- ----------------------------
INSERT INTO `ym_outbound_detail`
VALUES (200, 200, 200, '测试店铺SKU', '测试sku', '测试商品编号', '测试正规JAN', 60, '2024', 200, '测试类别1', 201,
        '测试分类1', '/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg', 500, '', NULL,
        '2024-07-10 00:00:00', NULL, NULL);
INSERT INTO `ym_outbound_detail`
VALUES (201, 201, 200, '测试店铺SKU', '测试sku', '测试商品编号', '测试正规JAN', 60, '2024', 200, '测试类别1', 201,
        '测试分类1',
        '/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg,/profile/upload/2024/07/18/images_20240718105229A001.jpg',
        250, '', NULL, '2024-07-19 00:00:00', NULL, NULL);
INSERT INTO `ym_outbound_detail`
VALUES (202, 202, NULL, 'fasdfa', 'asfasdf', 'adsfasdf', 'asdfasdf', 23, '2024', NULL, 'fasdf', NULL, 'fasdf', '', 23,
        NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for ym_packing
-- ----------------------------
DROP TABLE IF EXISTS `ym_packing`;
CREATE TABLE `ym_packing`
(
    `id`              bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `packing_no`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '出库单号',
    `package_no`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '箱号',
    `weight`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '重量',
    `delivery_type`   varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL DEFAULT '' COMMENT '发货方式',
    `storehouse_id`   bigint(20)                                                    NOT NULL COMMENT '仓库id',
    `storehouse_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '仓库名称',
    `response_id`     bigint(20)                                                    NOT NULL COMMENT '负责人id',
    `response_name`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '负责人名称',
    `store_id`        bigint(20)                                                    NOT NULL COMMENT '店铺id',
    `store_name`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '店铺名称',
    `outbound_date`   datetime                                                      NOT NULL COMMENT '出库日期',
    `status`          varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '状态',
    `remark`          varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`     datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`     datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 201
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '装箱表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_packing
-- ----------------------------
INSERT INTO `ym_packing`
VALUES (200, '测试装箱单号', '测试装箱单箱号', '测试装箱单重量', '0', 200, '测试仓库', 1, '逐火之蛾', 200, '测试店铺',
        '2024-07-17 00:00:00', '0', '', 'admin', '2024-07-10 07:41:39', 'admin', '2024-07-10 07:41:39');

-- ----------------------------
-- Table structure for ym_packing_detail
-- ----------------------------
DROP TABLE IF EXISTS `ym_packing_detail`;
CREATE TABLE `ym_packing_detail`
(
    `id`            bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `packing_id`    bigint(20)                                                    NOT NULL COMMENT '装箱id',
    `product_id`    bigint(20)                                                    NOT NULL COMMENT '商品id',
    `store_sku`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '店铺SKU',
    `sku`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT 'sku',
    `product_no`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '商品编号',
    `jan`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '正规JAN',
    `unit_price`    double                                                        NULL     DEFAULT 0 COMMENT '单价',
    `year`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '年份',
    `type_id`       bigint(20)                                                    NULL     DEFAULT NULL COMMENT '类别id',
    `type_name`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '类别名称',
    `category_id`   bigint(20)                                                    NULL     DEFAULT NULL COMMENT '分类id',
    `category_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '分类名称',
    `img`           longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL COMMENT '图片',
    `count`         double                                                        NOT NULL DEFAULT 0 COMMENT '数量',
    `remark`        varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`   datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`   datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 201
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '装箱详情表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_packing_detail
-- ----------------------------
INSERT INTO `ym_packing_detail`
VALUES (200, 200, 200, '测试店铺SKU', '测试sku', '测试商品编号', '测试正规JAN', 60, '2024', 200, '测试类别1', 201,
        '测试分类1', '/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg', 500, '', NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for ym_product
-- ----------------------------
DROP TABLE IF EXISTS `ym_product`;
CREATE TABLE `ym_product`
(
    `id`            bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `store_sku`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '店铺SKU',
    `sku`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT 'sku',
    `product_no`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '商品编号',
    `jan`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '正规JAN',
    `unit_price`    double                                                        NULL     DEFAULT 0 COMMENT '单价',
    `year`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '年份',
    `type_id`       bigint(20)                                                    NULL     DEFAULT NULL COMMENT '类别id',
    `type_name`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '类别名称',
    `category_id`   bigint(20)                                                    NULL     DEFAULT NULL COMMENT '分类id',
    `category_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '分类名称',
    `img`           longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL COMMENT '图片',
    `remark`        varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`   datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`   datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 203
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '商品表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_product
-- ----------------------------
INSERT INTO `ym_product`
VALUES (200, '测试店铺SKU', '测试sku', '测试商品编号', '测试正规JAN', 60, '2024', 200, '测试类别1', 201, '测试分类1',
        '/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg,/profile/upload/2024/07/18/images_20240718105229A001.jpg',
        '', 'admin', '2024-07-10 04:28:45', 'admin', '2024-07-18 10:52:36');
INSERT INTO `ym_product`
VALUES (202, '测试导入', '测试导入', '测试导入', '测试导入', 10, '2014', NULL, '2', NULL, '1', NULL, '', '', NULL, '',
        NULL);

-- ----------------------------
-- Table structure for ym_product_category
-- ----------------------------
DROP TABLE IF EXISTS `ym_product_category`;
CREATE TABLE `ym_product_category`
(
    `id`          bigint(20)                                                   NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `name`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '分类名称',
    `create_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
    `create_time` datetime                                                     NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
    `update_time` datetime                                                     NULL DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 203
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '商品分类表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_product_category
-- ----------------------------
INSERT INTO `ym_product_category`
VALUES (200, '测试分类', 'admin', '2024-07-10 03:53:58', 'admin', '2024-07-10 03:53:58');
INSERT INTO `ym_product_category`
VALUES (201, '测试分类1', 'admin', '2024-07-10 03:54:04', 'admin', '2024-07-10 03:54:04');
INSERT INTO `ym_product_category`
VALUES (202, '测试分类2', 'admin', '2024-07-10 03:54:10', 'admin', '2024-07-10 03:54:10');

-- ----------------------------
-- Table structure for ym_product_type
-- ----------------------------
DROP TABLE IF EXISTS `ym_product_type`;
CREATE TABLE `ym_product_type`
(
    `id`          bigint(20)                                                   NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `name`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '类型名称',
    `create_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
    `create_time` datetime                                                     NULL DEFAULT NULL COMMENT '创建时间',
    `update_by`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
    `update_time` datetime                                                     NULL DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 202
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '商品类别表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_product_type
-- ----------------------------
INSERT INTO `ym_product_type`
VALUES (200, '测试类别1', 'admin', '2024-07-10 03:54:20', 'admin', '2024-07-10 03:54:20');
INSERT INTO `ym_product_type`
VALUES (201, '测试类别2', 'admin', '2024-07-10 03:54:26', 'admin', '2024-07-10 03:54:26');

-- ----------------------------
-- Table structure for ym_purchase
-- ----------------------------
DROP TABLE IF EXISTS `ym_purchase`;
CREATE TABLE `ym_purchase`
(
    `id`             bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `purchase_date`  datetime                                                      NOT NULL COMMENT '采购日期',
    `purchase_order` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '采购单号',
    `supplier_id`    bigint(20)                                                    NULL     DEFAULT NULL COMMENT '供应商id',
    `supplier_name`  varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '供应商名称',
    `status`         varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '状态',
    `remark`         varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`    datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`    datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 204
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '采购单表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_purchase
-- ----------------------------
INSERT INTO `ym_purchase`
VALUES (200, '2024-07-10 00:00:00', '测试采购单号', 200, '测试供应商', '0', '', 'admin', '2024-07-10 06:48:11', 'admin',
        '2024-07-18 21:28:51');
INSERT INTO `ym_purchase`
VALUES (202, '2011-04-25 00:00:00', '', NULL, 'fasdfasd', '0', '', '', NULL, '', NULL);
INSERT INTO `ym_purchase`
VALUES (203, '2011-04-25 00:00:00', 'sdfasdf', NULL, 'fasdfasd', '0', '', '', NULL, '', NULL);

-- ----------------------------
-- Table structure for ym_purchase_detail
-- ----------------------------
DROP TABLE IF EXISTS `ym_purchase_detail`;
CREATE TABLE `ym_purchase_detail`
(
    `id`            bigint(20)                                                   NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `purchase_id`   bigint(20)                                                   NULL     DEFAULT NULL COMMENT '采购单id',
    `purchase_no`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '采购单号',
    `count`         double                                                       NOT NULL DEFAULT 0 COMMENT '数量',
    `pre_in_count`  double                                                       NULL     DEFAULT 0 COMMENT '待入库数量',
    `total_price`   double                                                       NULL     DEFAULT 0 COMMENT '总价',
    `delivery_date` datetime                                                     NOT NULL COMMENT '交货日期',
    `status`        varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '状态',
    `product_id`    bigint(20)                                                   NULL     DEFAULT NULL COMMENT '商品id',
    `store_sku`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '店铺SKU',
    `sku`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT 'sku',
    `product_no`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '商品编号',
    `jan`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '正规JAN',
    `unit_price`    double                                                       NULL     DEFAULT 0 COMMENT '单价',
    `year`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '年份',
    `type_id`       bigint(20)                                                   NULL     DEFAULT NULL COMMENT '类别id',
    `type_name`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '类别名称',
    `category_id`   bigint(20)                                                   NULL     DEFAULT NULL COMMENT '分类id',
    `category_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '分类名称',
    `img`           longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci    NULL COMMENT '图片',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '创建者',
    `create_time`   datetime                                                     NULL     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '更新者',
    `update_time`   datetime                                                     NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 203
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '采购单详情表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_purchase_detail
-- ----------------------------
INSERT INTO `ym_purchase_detail`
VALUES (200, 200, '', 100, 0, 6000, '2024-07-17 00:00:00', '0', 200, '测试店铺SKU', '测试sku', '测试商品编号',
        '测试正规JAN', 60, '2024', 200, '测试类别1', 201, '测试分类1',
        '/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg', NULL, '2024-07-10 00:00:00', NULL, NULL);
INSERT INTO `ym_purchase_detail`
VALUES (201, 202, 'sdfasdf', 20, 20, NULL, '2011-04-25 00:00:00', '0', NULL, 'asdfasdf', 'asdfasd', 'fasdfa', 'fasdf',
        23, '2015', NULL, 'asdf', NULL, 'asfda', NULL, NULL, '2011-04-25 00:00:00', NULL, NULL);
INSERT INTO `ym_purchase_detail`
VALUES (202, 203, NULL, 20, 20, NULL, '2011-04-25 00:00:00', '0', NULL, 'asdfasdf', 'asdfasd', 'fasdfa', 'fasdf', 23,
        '2015', NULL, 'asdf', NULL, 'asfda', NULL, NULL, '2011-04-25 00:00:00', NULL, NULL);

-- ----------------------------
-- Table structure for ym_purchase_write_off
-- ----------------------------
DROP TABLE IF EXISTS `ym_purchase_write_off`;
CREATE TABLE `ym_purchase_write_off`
(
    `id`             bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `purchase_id`    bigint(20)                                                    NOT NULL COMMENT '采购单id',
    `purchase_no`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '采购单号',
    `write_off_date` datetime                                                      NOT NULL COMMENT '冲销日期',
    `product_id`     bigint(20)                                                    NOT NULL COMMENT '商品id',
    `store_sku`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '店铺SKU',
    `sku`            varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT 'sku',
    `product_no`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '商品编号',
    `jan`            varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '正规JAN',
    `unit_price`     double                                                        NULL     DEFAULT 0 COMMENT '单价',
    `year`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '年份',
    `type_id`        bigint(20)                                                    NULL     DEFAULT NULL COMMENT '类别id',
    `type_name`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '类别名称',
    `category_id`    bigint(20)                                                    NULL     DEFAULT NULL COMMENT '分类id',
    `category_name`  varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '分类名称',
    `img`            longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL COMMENT '图片',
    `count`          double                                                        NOT NULL DEFAULT 0 COMMENT '冲销数量',
    `remark`         varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`    datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`    datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 201
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '采购冲销表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_purchase_write_off
-- ----------------------------
INSERT INTO `ym_purchase_write_off`
VALUES (200, 200, '测试采购单号', '2024-07-10 00:00:00', 200, '测试店铺SKU', '测试sku', '测试商品编号', '测试正规JAN',
        60, '2024', 200, '测试类别1', 201, '测试分类1',
        '/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg', 1000, '', 'admin', '2024-07-10 06:56:28',
        'admin', '2024-07-10 06:56:28');

-- ----------------------------
-- Table structure for ym_returned
-- ----------------------------
DROP TABLE IF EXISTS `ym_returned`;
CREATE TABLE `ym_returned`
(
    `id`              bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `returned_no`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '退货单号',
    `storehouse_id`   bigint(20)                                                    NOT NULL COMMENT '仓库id',
    `storehouse_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '仓库名称',
    `response_id`     bigint(20)                                                    NOT NULL COMMENT '负责人id',
    `response_name`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '负责人名称',
    `supplier_id`     bigint(20)                                                    NOT NULL COMMENT '供应商id',
    `supplier_name`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '供应商名称',
    `returned_date`   datetime                                                      NOT NULL COMMENT '退货日期',
    `remark`          varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`     datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`     datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 201
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '退货表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_returned
-- ----------------------------
INSERT INTO `ym_returned`
VALUES (200, '测试退货单号', 200, '测试仓库', 1, '逐火之蛾', 200, '测试供应商', '2024-07-18 00:00:00', '', 'admin',
        '2024-07-10 07:44:31', 'admin', '2024-07-10 07:44:31');

-- ----------------------------
-- Table structure for ym_returned_detail
-- ----------------------------
DROP TABLE IF EXISTS `ym_returned_detail`;
CREATE TABLE `ym_returned_detail`
(
    `id`            bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `returned_id`   bigint(20)                                                    NOT NULL COMMENT '退货id',
    `product_id`    bigint(20)                                                    NOT NULL COMMENT '商品id',
    `store_sku`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '店铺SKU',
    `sku`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT 'sku',
    `product_no`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '商品编号',
    `jan`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '正规JAN',
    `unit_price`    double                                                        NULL     DEFAULT 0 COMMENT '单价',
    `year`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '年份',
    `type_id`       bigint(20)                                                    NULL     DEFAULT NULL COMMENT '类别id',
    `type_name`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '类别名称',
    `category_id`   bigint(20)                                                    NULL     DEFAULT NULL COMMENT '分类id',
    `category_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '分类名称',
    `img`           longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL COMMENT '图片',
    `count`         double                                                        NOT NULL DEFAULT 0 COMMENT '数量',
    `remark`        varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`   datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`   datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 201
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '退货详情表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_returned_detail
-- ----------------------------
INSERT INTO `ym_returned_detail`
VALUES (200, 200, 200, '测试店铺SKU', '测试sku', '测试商品编号', '测试正规JAN', 60, '2024', 200, '测试类别1', 201,
        '测试分类1', '/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg', 800, '', NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for ym_storage
-- ----------------------------
DROP TABLE IF EXISTS `ym_storage`;
CREATE TABLE `ym_storage`
(
    `id`              bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `storage_no`      varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '入库单号',
    `storehouse_id`   bigint(20)                                                    NOT NULL COMMENT '仓库id',
    `storehouse_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '仓库名称',
    `response_id`     bigint(20)                                                    NOT NULL COMMENT '负责人id',
    `response_name`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '负责人名称',
    `supplier_id`     bigint(20)                                                    NOT NULL COMMENT '供应商id',
    `supplier_name`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '供应商名称',
    `storage_date`    datetime                                                      NOT NULL COMMENT '入库日期',
    `remark`          varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`     datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`     datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 203
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '入库表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_storage
-- ----------------------------
INSERT INTO `ym_storage`
VALUES (200, '测试入库单号', 200, '测试仓库', 2, '逐火之蛾', 200, '测试供应商', '2024-07-10 00:00:00', '', 'admin',
        '2024-07-10 07:33:28', 'admin', '2024-07-18 21:29:02');
INSERT INTO `ym_storage`
VALUES (201, '测试入库单2', 200, '测试仓库', 2, '逐火之蛾', 200, '测试供应商', '2024-07-19 00:00:00', '', 'admin',
        '2024-07-19 09:10:18', 'admin', '2024-07-19 09:10:18');
INSERT INTO `ym_storage`
VALUES (202, '测试入库单2', 200, '测试仓库', 2, '逐火之蛾', 200, '测试供应商', '2024-07-19 00:00:00', '', 'admin',
        '2024-07-19 09:10:40', 'admin', '2024-07-19 09:10:40');

-- ----------------------------
-- Table structure for ym_storage_detail
-- ----------------------------
DROP TABLE IF EXISTS `ym_storage_detail`;
CREATE TABLE `ym_storage_detail`
(
    `id`            bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `storage_id`    bigint(20)                                                    NOT NULL COMMENT '入库id',
    `product_id`    bigint(20)                                                    NOT NULL COMMENT '商品id',
    `store_sku`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '店铺SKU',
    `sku`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT 'sku',
    `product_no`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '商品编号',
    `jan`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '正规JAN',
    `unit_price`    double                                                        NULL     DEFAULT 0 COMMENT '单价',
    `year`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '年份',
    `type_id`       bigint(20)                                                    NULL     DEFAULT NULL COMMENT '类别id',
    `type_name`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '类别名称',
    `category_id`   bigint(20)                                                    NULL     DEFAULT NULL COMMENT '分类id',
    `category_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '分类名称',
    `img`           longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL COMMENT '图片',
    `count`         double                                                        NOT NULL DEFAULT 0 COMMENT '数量',
    `remark`        varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`   datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`   datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 203
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '入库详情表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_storage_detail
-- ----------------------------
INSERT INTO `ym_storage_detail`
VALUES (200, 200, 200, '测试店铺SKU', '测试sku', '测试商品编号', '测试正规JAN', 60, '2024', 200, '测试类别1', 201,
        '测试分类1', '/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg', 300, '', NULL,
        '2024-07-10 00:00:00', NULL, NULL);
INSERT INTO `ym_storage_detail`
VALUES (201, 201, 200, '测试店铺SKU', '测试sku', '测试商品编号', '测试正规JAN', 60, '2024', 200, '测试类别1', 201,
        '测试分类1',
        '/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg,/profile/upload/2024/07/18/images_20240718105229A001.jpg',
        700, '', NULL, '2024-07-19 00:00:00', NULL, NULL);
INSERT INTO `ym_storage_detail`
VALUES (202, 202, 200, '测试店铺SKU', '测试sku', '测试商品编号', '测试正规JAN', 60, '2024', 200, '测试类别1', 201,
        '测试分类1',
        '/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg,/profile/upload/2024/07/18/images_20240718105229A001.jpg',
        800, '', NULL, '2024-07-19 00:00:00', NULL, NULL);

-- ----------------------------
-- Table structure for ym_store
-- ----------------------------
DROP TABLE IF EXISTS `ym_store`;
CREATE TABLE `ym_store`
(
    `id`              bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `name`            varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '店名',
    `address`         varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '地址',
    `contract_person` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '联系人',
    `contract_phone`  varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '联系人电话',
    `type`            varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL     DEFAULT '' COMMENT '类型',
    `remark`          varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`     datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`     datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 201
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '店铺表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_store
-- ----------------------------
INSERT INTO `ym_store`
VALUES (200, '测试店铺', '测试地址', '测试联系人', '测试联系电话', '0', '', 'admin', '2024-07-10 04:45:19', 'admin',
        '2024-07-10 04:45:19');

-- ----------------------------
-- Table structure for ym_store_product
-- ----------------------------
DROP TABLE IF EXISTS `ym_store_product`;
CREATE TABLE `ym_store_product`
(
    `id`            bigint(20)                                                   NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `store_id`      bigint(20)                                                   NOT NULL COMMENT '店铺id',
    `product_id`    bigint(20)                                                   NOT NULL COMMENT '商品id',
    `store_sku`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '店铺SKU',
    `sku`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT 'sku',
    `product_no`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '商品编号',
    `jan`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '正规JAN',
    `unit_price`    double                                                       NULL     DEFAULT 0 COMMENT '单价',
    `year`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '年份',
    `type_id`       bigint(20)                                                   NULL     DEFAULT NULL COMMENT '类别id',
    `type_name`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '类别名称',
    `category_id`   bigint(20)                                                   NULL     DEFAULT NULL COMMENT '分类id',
    `category_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT NULL COMMENT '分类名称',
    `img`           longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci    NULL COMMENT '图片',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '创建者',
    `create_time`   datetime                                                     NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '更新者',
    `update_time`   datetime                                                     NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 201
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '店铺商品表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_store_product
-- ----------------------------
INSERT INTO `ym_store_product`
VALUES (200, 200, 200, '测试店铺SKU', '测试sku', '测试商品编号', '测试正规JAN', 60, '2024', 200, '测试类别1', 201,
        '测试分类1', '/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg', NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for ym_storehouse
-- ----------------------------
DROP TABLE IF EXISTS `ym_storehouse`;
CREATE TABLE `ym_storehouse`
(
    `id`              bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `name`            varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '名称',
    `address`         varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '地址',
    `contract_person` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '联系人',
    `contract_phone`  varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '联系人电话',
    `remark`          varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`     datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`     datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 201
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '仓库表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_storehouse
-- ----------------------------
INSERT INTO `ym_storehouse`
VALUES (200, '测试仓库', '测试仓库地址', '测试仓库联系人', '测试仓库联系方式', '', 'admin', '2024-07-10 07:15:36',
        'admin', '2024-07-10 07:15:36');

-- ----------------------------
-- Table structure for ym_storehouse_stock
-- ----------------------------
DROP TABLE IF EXISTS `ym_storehouse_stock`;
CREATE TABLE `ym_storehouse_stock`
(
    `id`            bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `storehouse_id` bigint(20)                                                    NOT NULL COMMENT '仓库id',
    `product_id`    bigint(20)                                                    NOT NULL COMMENT '商品id',
    `store_sku`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '店铺SKU',
    `sku`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT 'sku',
    `product_no`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '商品编号',
    `jan`           varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '正规JAN',
    `unit_price`    double                                                        NULL     DEFAULT 0 COMMENT '单价',
    `year`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '年份',
    `type_id`       bigint(20)                                                    NULL     DEFAULT NULL COMMENT '类别id',
    `type_name`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '类别名称',
    `category_id`   bigint(20)                                                    NULL     DEFAULT NULL COMMENT '分类id',
    `category_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT NULL COMMENT '分类名称',
    `img`           longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL COMMENT '图片',
    `count`         double                                                        NULL     DEFAULT 0 COMMENT '数量',
    `remark`        varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`   datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`   datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 201
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '库存表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_storehouse_stock
-- ----------------------------
INSERT INTO `ym_storehouse_stock`
VALUES (200, 200, 200, '测试店铺SKU', '测试sku', '测试商品编号', '测试正规JAN', 60, '2024', 200, '测试类别1', 201,
        '测试分类1', '/profile/upload/2024/07/10/Vol.172-1080_20240710042843A001.jpg', 80, '', NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for ym_supplier
-- ----------------------------
DROP TABLE IF EXISTS `ym_supplier`;
CREATE TABLE `ym_supplier`
(
    `id`              bigint(20)                                                    NOT NULL AUTO_INCREMENT COMMENT '主键id',
    `name`            varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL DEFAULT '' COMMENT '名称',
    `address`         varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '地址',
    `contract_person` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '联系人',
    `contract_phone`  varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '联系人电话',
    `remark`          varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL     DEFAULT '' COMMENT '备注',
    `create_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '创建者',
    `create_time`     datetime                                                      NULL     DEFAULT NULL COMMENT '创建时间',
    `update_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL     DEFAULT '' COMMENT '更新者',
    `update_time`     datetime                                                      NULL     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 201
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '供应商表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ym_supplier
-- ----------------------------
INSERT INTO `ym_supplier`
VALUES (200, '测试供应商', '测试供应商地址', '测试供应商联系人', '测试供应商联系电话', '', 'admin',
        '2024-07-10 04:45:46', 'admin', '2024-07-10 04:45:46');

SET FOREIGN_KEY_CHECKS = 1;
