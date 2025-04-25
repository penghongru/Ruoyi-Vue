/*
 Navicat Premium Data Transfer

 Source Server         : 嘉裕华-开发
 Source Server Type    : MySQL
 Source Server Version : 50740
 Source Host           : 139.9.85.218:3306
 Source Schema         : jiayuhua-erp

 Target Server Type    : MySQL
 Target Server Version : 50740
 File Encoding         : 65001

 Date: 19/08/2024 11:50:08
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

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
) ENGINE = InnoDB AUTO_INCREMENT = 50 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gen_table
-- ----------------------------
INSERT INTO `gen_table` VALUES (25, 'jiayuhua_account_detail', '账户明细表', NULL, NULL, 'AccountDetail', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'account_detail', '账户明细', 'hongru', '0', '/', '{\"parentMenuId\":1066}', 'admin', '2024-03-01 19:53:34', '', '2024-03-01 20:10:57', NULL);
INSERT INTO `gen_table` VALUES (26, 'jiayuhua_company', '公司表', NULL, NULL, 'Company', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'company', '仓储公司', 'hongru', '0', '/', '{\"parentMenuId\":1063}', 'admin', '2024-03-01 19:53:34', '', '2024-03-08 01:03:08', NULL);
INSERT INTO `gen_table` VALUES (27, 'jiayuhua_finance_agreement', '融资协议表', NULL, NULL, 'FinanceAgreement', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'finance_agreement', '融资协议', 'hongru', '0', '/', '{\"parentMenuId\":\"1062\"}', 'admin', '2024-03-01 19:53:35', '', '2024-03-11 05:26:15', NULL);
INSERT INTO `gen_table` VALUES (28, 'jiayuhua_finance_fee', '财务费用表', NULL, NULL, 'FinanceFee', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'finance_fee', '财务费用', 'hongru', '0', '/', '{\"parentMenuId\":1066}', 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:15:54', NULL);
INSERT INTO `gen_table` VALUES (29, 'jiayuhua_manage_fee', '管理费用表', NULL, NULL, 'ManageFee', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'manage_fee', '管理费用', 'hongru', '0', '/', '{\"parentMenuId\":1066}', 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:16:43', NULL);
INSERT INTO `gen_table` VALUES (30, 'jiayuhua_payment_bill', '付款单表', NULL, NULL, 'PaymentBill', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'payment_bill', '付款单', 'hongru', '0', '/', '{\"parentMenuId\":1066}', 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:17:43', NULL);
INSERT INTO `gen_table` VALUES (31, 'jiayuhua_product', '商品表', NULL, NULL, 'Product', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'product', '商品', 'hongru', '0', '/', '{\"parentMenuId\":1061}', 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:08', NULL);
INSERT INTO `gen_table` VALUES (32, 'jiayuhua_receive_account', '我司收款账户表', NULL, NULL, 'ReceiveAccount', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'receive_account', '我司收款账户', 'hongru', '0', '/', '{\"parentMenuId\":1066}', 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:52', NULL);
INSERT INTO `gen_table` VALUES (33, 'jiayuhua_receive_bill', '收款单表', NULL, NULL, 'ReceiveBill', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'receive_bill', '收款单', 'hongru', '0', '/', '{\"parentMenuId\":1066}', 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:19:46', NULL);
INSERT INTO `gen_table` VALUES (34, 'jiayuhua_sale_area', '销售区域表', NULL, NULL, 'SaleArea', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'sales_area', '销售区域', 'hongru', '0', '/', '{\"parentMenuId\":1061}', 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:20:16', NULL);
INSERT INTO `gen_table` VALUES (35, 'jiayuhua_storage_agreement', '仓储协议表', NULL, NULL, 'StorageAgreement', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'storage_agreement', '仓储协议', 'hongru', '0', '/', '{\"parentMenuId\":1063}', 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54', NULL);
INSERT INTO `gen_table` VALUES (36, 'jiayuhua_visit', '拜访记录表', NULL, NULL, 'Visit', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'visit_record', '拜访记录', 'hongru', '0', '/', '{\"parentMenuId\":1062}', 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:22:46', NULL);
INSERT INTO `gen_table` VALUES (37, 'jiayuhua_outbound_order', '出库单表', NULL, NULL, 'OutboundOrder', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'outbound_order', '出库单', 'hongru', '0', '/', '{\"parentMenuId\":1063}', 'admin', '2024-03-08 00:02:26', '', '2024-03-08 00:03:14', NULL);
INSERT INTO `gen_table` VALUES (41, 'jiayuhua_purchase_order', '采购单表', NULL, NULL, 'PurchaseOrder', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'purchase_order', '采购单', 'hongru', '0', '/', '{\"parentMenuId\":1062}', 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42', NULL);
INSERT INTO `gen_table` VALUES (43, 'jiayuhua_sales_order', '销售订单表', NULL, NULL, 'SalesOrder', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'sales_order', '销售订单', 'hongru', '0', '/', '{\"parentMenuId\":1065}', 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:13', NULL);
INSERT INTO `gen_table` VALUES (44, 'jiayuhua_storage_order', '入库单表', NULL, NULL, 'StorageOrder', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'storage_order', '入库单', 'hongru', '0', '/', '{\"parentMenuId\":1063}', 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:29', NULL);
INSERT INTO `gen_table` VALUES (45, 'jiayuhua_transport', '运输表', NULL, NULL, 'Transport', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'transport', '运输', 'hongru', '0', '/', '{\"parentMenuId\":1064}', 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:55', NULL);
INSERT INTO `gen_table` VALUES (46, 'jiayuhua_container', '集装箱表', NULL, NULL, 'Container', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'container', '集装箱', 'hongru', '0', '/', '{}', 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:18:52', NULL);
INSERT INTO `gen_table` VALUES (47, 'jiayuhua_container_exception', '集装箱异常表', NULL, NULL, 'ContainerException', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'container_exception', '集装箱异常', 'hongru', '0', '/', '{}', 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:19:14', NULL);
INSERT INTO `gen_table` VALUES (48, 'jiayuhua_pound', '磅单表', NULL, NULL, 'Pound', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'pound', '磅单', 'hongru', '0', '/', '{}', 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:23', NULL);
INSERT INTO `gen_table` VALUES (49, 'jiayuhua_quality', '质量表', NULL, NULL, 'Quality', 'crud', 'element-ui', 'com.ruoyi.business', 'business', 'quality', '质量', 'hongru', '0', '/', '{}', 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:32', NULL);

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
) ENGINE = InnoDB AUTO_INCREMENT = 691 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表字段' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------
INSERT INTO `gen_table_column` VALUES (337, 25, 'account_detail_id', '账户明细ID', 'bigint(20)', 'Long', 'accountDetailId', '1', '1', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-01 19:53:34', '', '2024-03-01 20:10:57');
INSERT INTO `gen_table_column` VALUES (338, 25, 'payment_account', '付款账户', 'varchar(64)', 'String', 'paymentAccount', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2024-03-01 19:53:34', '', '2024-03-01 20:10:57');
INSERT INTO `gen_table_column` VALUES (339, 25, 'payment_name', '付款账户名称', 'varchar(64)', 'String', 'paymentName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-03-01 19:53:34', '', '2024-03-01 20:10:57');
INSERT INTO `gen_table_column` VALUES (340, 25, 'receive_account', '收款账户', 'varchar(64)', 'String', 'receiveAccount', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2024-03-01 19:53:34', '', '2024-03-01 20:10:57');
INSERT INTO `gen_table_column` VALUES (341, 25, 'receive_name', '收款账户名称', 'varchar(64)', 'String', 'receiveName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2024-03-01 19:53:34', '', '2024-03-01 20:10:57');
INSERT INTO `gen_table_column` VALUES (342, 25, 'amount', '金额', 'double', 'Long', 'amount', '0', '0', '0', '1', '1', '1', '0', 'EQ', 'input', '', 6, 'admin', '2024-03-01 19:53:34', '', '2024-03-01 20:10:57');
INSERT INTO `gen_table_column` VALUES (343, 25, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '0', NULL, 'EQ', 'editor', '', 7, 'admin', '2024-03-01 19:53:34', '', '2024-03-01 20:10:57');
INSERT INTO `gen_table_column` VALUES (344, 25, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 8, 'admin', '2024-03-01 19:53:34', '', '2024-03-01 20:10:57');
INSERT INTO `gen_table_column` VALUES (345, 25, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 9, 'admin', '2024-03-01 19:53:34', '', '2024-03-01 20:10:57');
INSERT INTO `gen_table_column` VALUES (346, 25, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 10, 'admin', '2024-03-01 19:53:34', '', '2024-03-01 20:10:57');
INSERT INTO `gen_table_column` VALUES (347, 25, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 11, 'admin', '2024-03-01 19:53:34', '', '2024-03-01 20:10:57');
INSERT INTO `gen_table_column` VALUES (348, 26, 'company_id', '公司ID', 'bigint(20)', 'Long', 'companyId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-01 19:53:34', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (349, 26, 'company_type', '公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户', 'varchar(4)', 'String', 'companyType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', 'jiayuhua_company_type', 2, 'admin', '2024-03-01 19:53:34', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (350, 26, 'company_nature', '公司性质: 0-民办;1-国企;2-个人', 'varchar(4)', 'String', 'companyNature', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', 'jiayuhua_company_nature', 3, 'admin', '2024-03-01 19:53:34', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (351, 26, 'bank_account', '收款账户', 'varchar(256)', 'String', 'bankAccount', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2024-03-01 19:53:34', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (352, 26, 'bank_name', '收款账户名称', 'varchar(256)', 'String', 'bankName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2024-03-01 19:53:34', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (353, 26, 'bank_create', '收款账户开户行', 'varchar(256)', 'String', 'bankCreate', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2024-03-01 19:53:34', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (354, 26, 'tax_id', '税号', 'varchar(128)', 'String', 'taxId', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 7, 'admin', '2024-03-01 19:53:34', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (355, 26, 'company_name', '公司名称', 'varchar(128)', 'String', 'companyName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 8, 'admin', '2024-03-01 19:53:34', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (356, 26, 'available_type', '有效期类型: 0-到期失效;1-长期', 'varchar(2)', 'String', 'availableType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', 'jiayuhua_licence_available_type', 9, 'admin', '2024-03-01 19:53:34', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (357, 26, 'available_date', '到期时间', 'datetime', 'Date', 'availableDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 10, 'admin', '2024-03-01 19:53:34', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (358, 26, 'register_capital', '注册资金', 'varchar(32)', 'String', 'registerCapital', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 11, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (359, 26, 'legal_person', '法人', 'varchar(32)', 'String', 'legalPerson', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 12, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (360, 26, 'register_address', '注册地址', 'varchar(512)', 'String', 'registerAddress', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'textarea', '', 13, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (361, 26, 'register_time', '注册时间', 'datetime', 'Date', 'registerTime', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 14, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (362, 26, 'business_contract', '业务联系人', 'varchar(32)', 'String', 'businessContract', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 15, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (363, 26, 'business_phone', '业务联系电话', 'varchar(32)', 'String', 'businessPhone', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 16, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (364, 26, 'finance_contract', '财务联系人', 'varchar(32)', 'String', 'financeContract', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 17, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (365, 26, 'finance_phone', '财务联系电话', 'varchar(32)', 'String', 'financePhone', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 18, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (366, 26, 'email', '邮箱', 'varchar(128)', 'String', 'email', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 19, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:08');
INSERT INTO `gen_table_column` VALUES (367, 26, 'main_address', '邮寄地址', 'varchar(512)', 'String', 'mainAddress', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'textarea', '', 20, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (368, 26, 'fax', '传真', 'varchar(32)', 'String', 'fax', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 21, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (369, 26, 'response_person_id', '我司负责人id', 'bigint(20)', 'Long', 'responsePersonId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 22, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (370, 26, 'response_person_name', '我司负责人名称', 'varchar(64)', 'String', 'responsePersonName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 23, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (371, 26, 'belong', '所属: 0-北方;1-南方', 'varchar(2)', 'String', 'belong', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', 'jiayuhua_company_belong', 24, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (372, 26, 'sale_area_id', '所属销售片区id', 'bigint(20)', 'Long', 'saleAreaId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 25, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (373, 26, 'sale_area_name', '所属销售片区名称', 'varchar(64)', 'String', 'saleAreaName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 26, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (374, 26, 'agreement_available_date', '协议有效期', 'datetime', 'Date', 'agreementAvailableDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 27, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (375, 26, 'payment_available_date', '付款委托有效期', 'datetime', 'Date', 'paymentAvailableDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 28, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (376, 26, 'road_transport_permit', '道路运输许可', 'varchar(256)', 'String', 'roadTransportPermit', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 29, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (377, 26, 'grain_purchase_permit', '粮食收购许可', 'varchar(256)', 'String', 'grainPurchasePermit', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 30, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (378, 26, 'grain_purchase_permit_date', '粮食收购许可有效期', 'datetime', 'Date', 'grainPurchasePermitDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 31, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (379, 26, 'credits_amount', '销售客户授信额度', 'double', 'Long', 'creditsAmount', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 32, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (380, 26, 'port_id', '销售客户所属区域港口id', 'bigint(20)', 'Long', 'portId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 33, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (381, 26, 'port_name', '销售客户所属区域港口名称', 'varchar(64)', 'String', 'portName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 34, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (382, 26, 'extra', '附件信息', 'text', 'String', 'extra', '0', '0', '0', '1', '1', '0', '0', 'EQ', 'textarea', '', 35, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (383, 26, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '0', NULL, 'EQ', 'input', '', 36, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (384, 26, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 37, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (385, 26, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 38, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (386, 26, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 39, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (387, 26, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 40, 'admin', '2024-03-01 19:53:35', '', '2024-03-08 01:03:09');
INSERT INTO `gen_table_column` VALUES (388, 27, 'finance_agreement_id', '协议ID', 'bigint(20)', 'Long', 'financeAgreementId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-01 19:53:35', '', '2024-03-11 05:26:15');
INSERT INTO `gen_table_column` VALUES (389, 27, 'company_id', '融资公司id', 'bigint(20)', 'Long', 'companyId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-03-01 19:53:35', '', '2024-03-11 05:26:15');
INSERT INTO `gen_table_column` VALUES (390, 27, 'company_name', '融资公司名称', 'varchar(64)', 'String', 'companyName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2024-03-01 19:53:35', '', '2024-03-11 05:26:15');
INSERT INTO `gen_table_column` VALUES (391, 27, 'agreement_start_date', '协议开始时间', 'datetime', 'Date', 'agreementStartDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 5, 'admin', '2024-03-01 19:53:35', '', '2024-03-11 05:26:15');
INSERT INTO `gen_table_column` VALUES (392, 27, 'agreement_end_date', '协议结束时间', 'datetime', 'Date', 'agreementEndDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 6, 'admin', '2024-03-01 19:53:35', '', '2024-03-11 05:26:15');
INSERT INTO `gen_table_column` VALUES (393, 27, 'fee_detail', '融资费用信息', 'varchar(256)', 'String', 'feeDetail', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-03-01 19:53:35', '', '2024-03-11 05:26:15');
INSERT INTO `gen_table_column` VALUES (394, 27, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', NULL, '', 8, 'admin', '2024-03-01 19:53:35', '', '2024-03-11 05:26:15');
INSERT INTO `gen_table_column` VALUES (395, 27, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 9, 'admin', '2024-03-01 19:53:35', '', '2024-03-11 05:26:15');
INSERT INTO `gen_table_column` VALUES (396, 27, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 10, 'admin', '2024-03-01 19:53:36', '', '2024-03-11 05:26:15');
INSERT INTO `gen_table_column` VALUES (397, 27, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 11, 'admin', '2024-03-01 19:53:36', '', '2024-03-11 05:26:15');
INSERT INTO `gen_table_column` VALUES (398, 27, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 12, 'admin', '2024-03-01 19:53:36', '', '2024-03-11 05:26:15');
INSERT INTO `gen_table_column` VALUES (399, 28, 'finance_fee_id', '财务费用ID', 'bigint(20)', 'Long', 'financeFeeId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:15:54');
INSERT INTO `gen_table_column` VALUES (400, 28, 'title', '费用名称', 'varchar(64)', 'String', 'title', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:15:54');
INSERT INTO `gen_table_column` VALUES (401, 28, 'finance_fee_type', '费用类型: 0-利息;1-手续费;2-其他', 'varchar(2)', 'String', 'financeFeeType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', 'jiayuhua_finance_fee_type', 3, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:15:54');
INSERT INTO `gen_table_column` VALUES (402, 28, 'account', '我司账户', 'varchar(64)', 'String', 'account', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:15:54');
INSERT INTO `gen_table_column` VALUES (403, 28, 'account_name', '我司账户名称', 'varchar(64)', 'String', 'accountName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 5, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:15:54');
INSERT INTO `gen_table_column` VALUES (404, 28, 'total_amount', '总金额', 'double', 'Long', 'totalAmount', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:15:54');
INSERT INTO `gen_table_column` VALUES (405, 28, 'payment_amount', '实付金额', 'double', 'Long', 'paymentAmount', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:15:54');
INSERT INTO `gen_table_column` VALUES (406, 28, 'fee_date', '费用日期', 'datetime', 'Date', 'feeDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 8, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:15:54');
INSERT INTO `gen_table_column` VALUES (407, 28, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '0', NULL, 'EQ', 'editor', '', 9, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:15:54');
INSERT INTO `gen_table_column` VALUES (408, 28, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 10, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:15:54');
INSERT INTO `gen_table_column` VALUES (409, 28, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 11, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:15:54');
INSERT INTO `gen_table_column` VALUES (410, 28, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 12, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:15:54');
INSERT INTO `gen_table_column` VALUES (411, 28, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 13, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:15:54');
INSERT INTO `gen_table_column` VALUES (412, 29, 'manage_fee_id', '管理费用ID', 'bigint(20)', 'Long', 'manageFeeId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:16:43');
INSERT INTO `gen_table_column` VALUES (413, 29, 'title', '费用名称', 'varchar(64)', 'String', 'title', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:16:43');
INSERT INTO `gen_table_column` VALUES (414, 29, 'manage_fee_type', '费用类型: 0-工资;1-报销', 'varchar(2)', 'String', 'manageFeeType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', 'jiayuhua_manage_fee_type', 3, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:16:43');
INSERT INTO `gen_table_column` VALUES (415, 29, 'total_amount', '总金额', 'double', 'Long', 'totalAmount', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:16:43');
INSERT INTO `gen_table_column` VALUES (416, 29, 'payment_amount', '实付金额', 'double', 'Long', 'paymentAmount', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:16:43');
INSERT INTO `gen_table_column` VALUES (417, 29, 'fee_date', '费用日期', 'datetime', 'Date', 'feeDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 6, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:16:43');
INSERT INTO `gen_table_column` VALUES (418, 29, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '0', NULL, 'EQ', 'editor', '', 7, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:16:43');
INSERT INTO `gen_table_column` VALUES (419, 29, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 8, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:16:43');
INSERT INTO `gen_table_column` VALUES (420, 29, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 9, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:16:43');
INSERT INTO `gen_table_column` VALUES (421, 29, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 10, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:16:43');
INSERT INTO `gen_table_column` VALUES (422, 29, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 11, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:16:43');
INSERT INTO `gen_table_column` VALUES (423, 30, 'payment_bill_id', '收款单ID', 'bigint(20)', 'Long', 'paymentBillId', '1', '1', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:17:43');
INSERT INTO `gen_table_column` VALUES (424, 30, 'company_id', '付款公司id', 'bigint(20)', 'Long', 'companyId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:17:43');
INSERT INTO `gen_table_column` VALUES (425, 30, 'company_name', '付款公司名称', 'varchar(64)', 'String', 'companyName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:17:43');
INSERT INTO `gen_table_column` VALUES (426, 30, 'payment_type', '付款类型: 0-采购费用;1-仓库租金;2-入库费用;3-出库费用;4-陆运费用;5-海运费用;6-代订费用;7-港口费用', 'varchar(2)', 'String', 'paymentType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', 'jiayuhua_payment_type', 4, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:17:43');
INSERT INTO `gen_table_column` VALUES (427, 30, 'origin_id', '来源id', 'bigint(20)', 'Long', 'originId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:17:43');
INSERT INTO `gen_table_column` VALUES (428, 30, 'origin_name', '来源名称', 'varchar(64)', 'String', 'originName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:17:43');
INSERT INTO `gen_table_column` VALUES (429, 30, 'total_amount', '总金额', 'double', 'Long', 'totalAmount', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:17:43');
INSERT INTO `gen_table_column` VALUES (430, 30, 'receive_amount', '已付款金额', 'double', 'Long', 'receiveAmount', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:17:43');
INSERT INTO `gen_table_column` VALUES (431, 30, 'bill_status', '发票状态: 0-未开票;1-已开票', 'varchar(2)', 'String', 'billStatus', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', 'jiayuhua_bill_status', 9, 'admin', '2024-03-01 19:53:36', '', '2024-03-01 20:17:43');
INSERT INTO `gen_table_column` VALUES (432, 30, 'bill_date', '开票日期', 'datetime', 'Date', 'billDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 10, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:17:43');
INSERT INTO `gen_table_column` VALUES (433, 30, 'end_date', '付款截止日期', 'datetime', 'Date', 'endDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 11, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:17:43');
INSERT INTO `gen_table_column` VALUES (434, 30, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '0', NULL, 'EQ', 'editor', '', 12, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:17:43');
INSERT INTO `gen_table_column` VALUES (435, 30, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 13, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:17:43');
INSERT INTO `gen_table_column` VALUES (436, 30, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 14, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:17:43');
INSERT INTO `gen_table_column` VALUES (437, 30, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 15, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:17:43');
INSERT INTO `gen_table_column` VALUES (438, 30, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 16, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:17:43');
INSERT INTO `gen_table_column` VALUES (439, 31, 'product_id', '商品ID', 'bigint(20)', 'Long', 'productId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:08');
INSERT INTO `gen_table_column` VALUES (440, 31, 'product_name', '商品名称', 'varchar(128)', 'String', 'productName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:08');
INSERT INTO `gen_table_column` VALUES (441, 31, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', 'editor', '', 3, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:08');
INSERT INTO `gen_table_column` VALUES (442, 31, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 4, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:08');
INSERT INTO `gen_table_column` VALUES (443, 31, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 5, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:08');
INSERT INTO `gen_table_column` VALUES (444, 31, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 6, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:08');
INSERT INTO `gen_table_column` VALUES (445, 31, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 7, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:08');
INSERT INTO `gen_table_column` VALUES (446, 32, 'receive_account_id', '收款账户ID', 'bigint(20)', 'Long', 'receiveAccountId', '1', '1', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:52');
INSERT INTO `gen_table_column` VALUES (447, 32, 'account', '收款账户', 'varchar(64)', 'String', 'account', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:52');
INSERT INTO `gen_table_column` VALUES (448, 32, 'account_name', '账户名称', 'varchar(64)', 'String', 'accountName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:52');
INSERT INTO `gen_table_column` VALUES (449, 32, 'full_name', '账户全称', 'varchar(128)', 'String', 'fullName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:52');
INSERT INTO `gen_table_column` VALUES (450, 32, 'open_bank', '开户行', 'varchar(128)', 'String', 'openBank', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:52');
INSERT INTO `gen_table_column` VALUES (451, 32, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '0', NULL, 'EQ', 'editor', '', 6, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:52');
INSERT INTO `gen_table_column` VALUES (452, 32, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 7, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:52');
INSERT INTO `gen_table_column` VALUES (453, 32, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 8, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:52');
INSERT INTO `gen_table_column` VALUES (454, 32, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 9, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:52');
INSERT INTO `gen_table_column` VALUES (455, 32, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 10, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:18:52');
INSERT INTO `gen_table_column` VALUES (456, 33, 'receive_bill_id', '收款单ID', 'bigint(20)', 'Long', 'receiveBillId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:19:46');
INSERT INTO `gen_table_column` VALUES (457, 33, 'company_id', '收款公司id', 'bigint(20)', 'Long', 'companyId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:19:46');
INSERT INTO `gen_table_column` VALUES (458, 33, 'company_name', '收款公司名称', 'varchar(64)', 'String', 'companyName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:19:46');
INSERT INTO `gen_table_column` VALUES (459, 33, 'total_amount', '总金额', 'double', 'Long', 'totalAmount', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:19:46');
INSERT INTO `gen_table_column` VALUES (460, 33, 'receive_amount', '已收款金额', 'double', 'Long', 'receiveAmount', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:19:46');
INSERT INTO `gen_table_column` VALUES (461, 33, 'bill_status', '发票状态: 0-未开票;1-已开票', 'varchar(2)', 'String', 'billStatus', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', 'jiayuhua_bill_status', 6, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:19:46');
INSERT INTO `gen_table_column` VALUES (462, 33, 'bill_date', '开票日期', 'datetime', 'Date', 'billDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 7, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:19:46');
INSERT INTO `gen_table_column` VALUES (463, 33, 'end_date', '收款截止日期', 'datetime', 'Date', 'endDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 8, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:19:46');
INSERT INTO `gen_table_column` VALUES (464, 33, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '0', NULL, 'EQ', 'editor', '', 9, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:19:46');
INSERT INTO `gen_table_column` VALUES (465, 33, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 10, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:19:46');
INSERT INTO `gen_table_column` VALUES (466, 33, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 11, 'admin', '2024-03-01 19:53:37', '', '2024-03-01 20:19:46');
INSERT INTO `gen_table_column` VALUES (467, 33, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 12, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:19:46');
INSERT INTO `gen_table_column` VALUES (468, 33, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 13, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:19:46');
INSERT INTO `gen_table_column` VALUES (469, 34, 'sale_area_id', '销售区域ID', 'bigint(20)', 'Long', 'saleAreaId', '1', '1', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:20:16');
INSERT INTO `gen_table_column` VALUES (470, 34, 'sale_area_name', '销售区域名称', 'varchar(128)', 'String', 'saleAreaName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:20:16');
INSERT INTO `gen_table_column` VALUES (471, 34, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', 'editor', '', 3, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:20:16');
INSERT INTO `gen_table_column` VALUES (472, 34, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 4, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:20:16');
INSERT INTO `gen_table_column` VALUES (473, 34, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 5, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:20:16');
INSERT INTO `gen_table_column` VALUES (474, 34, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 6, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:20:16');
INSERT INTO `gen_table_column` VALUES (475, 34, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 7, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:20:16');
INSERT INTO `gen_table_column` VALUES (476, 35, 'storage_agreement_id', '协议ID', 'bigint(20)', 'Long', 'storageAgreementId', '1', '1', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (477, 35, 'company_id', '仓库公司id', 'bigint(20)', 'Long', 'companyId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (478, 35, 'company_name', '仓库名称', 'varchar(64)', 'String', 'companyName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (479, 35, 'agreement_type', '协议类型: 0-租赁;1-周转', 'varchar(2)', 'String', 'agreementType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', 'jiayuhua_storage_agreement_type', 4, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (480, 35, 'rent_fee', '租金', 'double', 'Long', 'rentFee', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (481, 35, 'agreement_start_date', '协议开始时间', 'datetime', 'Date', 'agreementStartDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 6, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (482, 35, 'agreement_end_date', '协议结束时间', 'datetime', 'Date', 'agreementEndDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 7, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (483, 35, 'free_days', '免费周转天数', 'double', 'Long', 'freeDays', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (484, 35, 'over_fee_type', '超期收费类型: 0-固定收费;1-阶梯收费', 'varchar(2)', 'String', 'overFeeType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', 'jiayuhua_product_action_fee_type', 9, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (485, 35, 'over_fee_unit', '超期收费规则', 'varchar(64)', 'String', 'overFeeUnit', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 10, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (486, 35, 'package_fee_type', '装箱收费类型: 0-按箱收费;1-按吨收费', 'varchar(2)', 'String', 'packageFeeType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', 'jiayuhua_product_action_fee_type', 11, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (487, 35, 'package_fee_unit', '装箱收费单位费用', 'double', 'Long', 'packageFeeUnit', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 12, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (488, 35, 'pound_fee_type', '库磅收费类型: 0-按箱收费;1-按吨收费', 'varchar(2)', 'String', 'poundFeeType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', 'jiayuhua_product_action_fee_type', 13, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (489, 35, 'pound_fee_unit', '库磅收费单位费用', 'double', 'Long', 'poundFeeUnit', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 14, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (490, 35, 'filter_fee_type', '过筛收费类型: 0-按箱收费;1-按吨收费', 'varchar(2)', 'String', 'filterFeeType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', 'jiayuhua_product_action_fee_type', 15, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (491, 35, 'filter_fee_unit', '过筛收费单位费用', 'double', 'Long', 'filterFeeUnit', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 16, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (492, 35, 'cover_to_port', '包到港: 0-否;1-是', 'varchar(2)', 'String', 'coverToPort', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', 'sys_yes_no', 17, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (493, 35, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '0', NULL, 'EQ', 'editor', '', 18, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (494, 35, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 19, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (495, 35, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 20, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (496, 35, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 21, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (497, 35, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 22, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:21:54');
INSERT INTO `gen_table_column` VALUES (498, 36, 'storage_agreement_id', '拜访记录ID', 'bigint(20)', 'Long', 'storageAgreementId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:22:46');
INSERT INTO `gen_table_column` VALUES (499, 36, 'company_id', '客户id', 'bigint(20)', 'Long', 'companyId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:22:46');
INSERT INTO `gen_table_column` VALUES (500, 36, 'company_name', '客户名称', 'varchar(128)', 'String', 'companyName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:22:46');
INSERT INTO `gen_table_column` VALUES (501, 36, 'visit_status', '拜访状态: 0-未拜访;1-已拜访', 'varchar(2)', 'String', 'visitStatus', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', 'jiayuhua_company_visit_status', 4, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:22:46');
INSERT INTO `gen_table_column` VALUES (502, 36, 'response_person_id', '我司负责人id', 'bigint(20)', 'Long', 'responsePersonId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-03-01 19:53:38', '', '2024-03-01 20:22:46');
INSERT INTO `gen_table_column` VALUES (503, 36, 'response_person_name', '我司负责人名称', 'varchar(64)', 'String', 'responsePersonName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2024-03-01 19:53:39', '', '2024-03-01 20:22:46');
INSERT INTO `gen_table_column` VALUES (504, 36, 'visit_date', '拜访时间', 'datetime', 'Date', 'visitDate', '0', '0', '0', '1', '1', '1', '1', 'BETWEEN', 'datetime', '', 7, 'admin', '2024-03-01 19:53:39', '', '2024-03-01 20:22:46');
INSERT INTO `gen_table_column` VALUES (505, 36, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '0', NULL, 'EQ', 'editor', '', 8, 'admin', '2024-03-01 19:53:39', '', '2024-03-01 20:22:46');
INSERT INTO `gen_table_column` VALUES (506, 36, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'input', '', 9, 'admin', '2024-03-01 19:53:39', '', '2024-03-01 20:22:46');
INSERT INTO `gen_table_column` VALUES (507, 36, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '0', NULL, NULL, NULL, 'EQ', 'datetime', '', 10, 'admin', '2024-03-01 19:53:39', '', '2024-03-01 20:22:46');
INSERT INTO `gen_table_column` VALUES (508, 36, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'input', '', 11, 'admin', '2024-03-01 19:53:39', '', '2024-03-01 20:22:46');
INSERT INTO `gen_table_column` VALUES (509, 36, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '0', '0', NULL, NULL, 'EQ', 'datetime', '', 12, 'admin', '2024-03-01 19:53:39', '', '2024-03-01 20:22:46');
INSERT INTO `gen_table_column` VALUES (510, 37, 'outbound_order_id', '出库单ID', 'bigint(20)', 'Long', 'outboundOrderId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-08 00:02:26', '', '2024-03-08 00:03:14');
INSERT INTO `gen_table_column` VALUES (511, 37, 'company_id', '仓库id', 'bigint(20)', 'Long', 'companyId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-03-08 00:02:26', '', '2024-03-08 00:03:14');
INSERT INTO `gen_table_column` VALUES (512, 37, 'company_name', '仓库名称', 'varchar(64)', 'String', 'companyName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-03-08 00:02:26', '', '2024-03-08 00:03:14');
INSERT INTO `gen_table_column` VALUES (513, 37, 'outbound_date', '出库日期', 'datetime', 'Date', 'outboundDate', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 4, 'admin', '2024-03-08 00:02:26', '', '2024-03-08 00:03:14');
INSERT INTO `gen_table_column` VALUES (514, 37, 'order_status', '入库单状态:0-待入库;1-已入库;2-已出清', 'varchar(8)', 'String', 'orderStatus', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', '', 5, 'admin', '2024-03-08 00:02:27', '', '2024-03-08 00:03:14');
INSERT INTO `gen_table_column` VALUES (515, 37, 'fee_info', '费用信息', 'text', 'String', 'feeInfo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 6, 'admin', '2024-03-08 00:02:27', '', '2024-03-08 00:03:14');
INSERT INTO `gen_table_column` VALUES (516, 37, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', NULL, '', 7, 'admin', '2024-03-08 00:02:27', '', '2024-03-08 00:03:14');
INSERT INTO `gen_table_column` VALUES (517, 37, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 8, 'admin', '2024-03-08 00:02:27', '', '2024-03-08 00:03:14');
INSERT INTO `gen_table_column` VALUES (518, 37, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 9, 'admin', '2024-03-08 00:02:27', '', '2024-03-08 00:03:14');
INSERT INTO `gen_table_column` VALUES (519, 37, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 10, 'admin', '2024-03-08 00:02:27', '', '2024-03-08 00:03:15');
INSERT INTO `gen_table_column` VALUES (520, 37, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 11, 'admin', '2024-03-08 00:02:27', '', '2024-03-08 00:03:15');
INSERT INTO `gen_table_column` VALUES (555, 41, 'purchase_order_id', '采购单ID', 'bigint(20)', 'Long', 'purchaseOrderId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (556, 41, 'purchase_order_no', '采购单号', 'varchar(64)', 'String', 'purchaseOrderNo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (557, 41, 'delivery_type', '交付类型:0-装箱;1-散粮入库', 'varchar(8)', 'String', 'deliveryType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', '', 3, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (558, 41, 'purchase_fee', '采购费用信息', 'varchar(512)', 'String', 'purchaseFee', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 4, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (559, 41, 'supplier_id', '供应商ID', 'bigint(20)', 'Long', 'supplierId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (560, 41, 'supplier_name', '供应商名称', 'varchar(64)', 'String', 'supplierName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 6, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (561, 41, 'product_id', '商品ID', 'bigint(20)', 'Long', 'productId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (562, 41, 'product_price', '商品采购价', 'double', 'Long', 'productPrice', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (563, 41, 'product_name', '商品名称', 'varchar(64)', 'String', 'productName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 9, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (564, 41, 'product_location', '商品产地', 'varchar(64)', 'String', 'productLocation', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 10, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (565, 41, 'product_date', '商品生产日期', 'datetime', 'Date', 'productDate', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 11, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (566, 41, 'air_dry', '吹风: 0-否;1-是', 'varchar(8)', 'String', 'airDry', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 12, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (567, 41, 'filter_pass', '过筛: 0-否;1-是', 'varchar(8)', 'String', 'filterPass', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 13, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (568, 41, 'sign_date', '签约时间', 'datetime', 'Date', 'signDate', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 14, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (569, 41, 'delivery_date', '交货时间', 'datetime', 'Date', 'deliveryDate', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 15, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (570, 41, 'bill_date', '开票时间', 'datetime', 'Date', 'billDate', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 16, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (571, 41, 'payment_date', '付款时间', 'datetime', 'Date', 'paymentDate', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 17, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (572, 41, 'settle_date', '结算时间', 'datetime', 'Date', 'settleDate', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 18, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (573, 41, 'supplier_outbound_date', '供应商出库时间', 'datetime', 'Date', 'supplierOutboundDate', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 19, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (574, 41, 'storage_date', '我司入库时间', 'datetime', 'Date', 'storageDate', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 20, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (575, 41, 'deduction', '不符合质量标准扣费', 'double', 'Long', 'deduction', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 21, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (576, 41, 'rank_info', '评分信息', 'double', 'Long', 'rankInfo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 22, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (577, 41, 'rank_person_id', '评价人ID', 'bigint(20)', 'Long', 'rankPersonId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 23, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (578, 41, 'rank_person_name', '评价人名称', 'varchar(64)', 'String', 'rankPersonName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 24, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (579, 41, 'fee_info', '费用信息', 'text', 'String', 'feeInfo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 25, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (580, 41, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', NULL, '', 26, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (581, 41, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 27, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (582, 41, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 28, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (583, 41, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 29, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (584, 41, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 30, 'admin', '2024-03-08 00:02:28', '', '2024-03-08 00:04:42');
INSERT INTO `gen_table_column` VALUES (598, 43, 'sales_order_id', '销售订单id', 'bigint(20)', 'Long', 'salesOrderId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:13');
INSERT INTO `gen_table_column` VALUES (599, 43, 'company_id', '销售客户id', 'bigint(20)', 'Long', 'companyId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:13');
INSERT INTO `gen_table_column` VALUES (600, 43, 'company_name', '销售客户名称', 'varchar(64)', 'String', 'companyName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:13');
INSERT INTO `gen_table_column` VALUES (601, 43, 'order_status', '销售订单状态', 'varchar(8)', 'String', 'orderStatus', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', '', 4, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:13');
INSERT INTO `gen_table_column` VALUES (602, 43, 'fee_info', '费用信息', 'text', 'String', 'feeInfo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 5, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:13');
INSERT INTO `gen_table_column` VALUES (603, 43, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', NULL, '', 6, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:13');
INSERT INTO `gen_table_column` VALUES (604, 43, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 7, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:13');
INSERT INTO `gen_table_column` VALUES (605, 43, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 8, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:13');
INSERT INTO `gen_table_column` VALUES (606, 43, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 9, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:13');
INSERT INTO `gen_table_column` VALUES (607, 43, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 10, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:13');
INSERT INTO `gen_table_column` VALUES (608, 44, 'storage_order_id', '协议ID', 'bigint(20)', 'Long', 'storageOrderId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:29');
INSERT INTO `gen_table_column` VALUES (609, 44, 'company_id', '仓库id', 'bigint(20)', 'Long', 'companyId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:29');
INSERT INTO `gen_table_column` VALUES (610, 44, 'company_name', '仓库名称', 'varchar(64)', 'String', 'companyName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:29');
INSERT INTO `gen_table_column` VALUES (611, 44, 'storage_date', '入库日期', 'datetime', 'Date', 'storageDate', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 4, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:29');
INSERT INTO `gen_table_column` VALUES (612, 44, 'order_status', '入库单状态:0-待入库;1-已入库;2-已出清', 'varchar(8)', 'String', 'orderStatus', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', '', 5, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:29');
INSERT INTO `gen_table_column` VALUES (613, 44, 'fee_info', '费用信息', 'text', 'String', 'feeInfo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 6, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:29');
INSERT INTO `gen_table_column` VALUES (614, 44, 'loss', '损耗', 'double', 'Long', 'loss', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:30');
INSERT INTO `gen_table_column` VALUES (615, 44, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', NULL, '', 8, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:30');
INSERT INTO `gen_table_column` VALUES (616, 44, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 9, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:30');
INSERT INTO `gen_table_column` VALUES (617, 44, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 10, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:30');
INSERT INTO `gen_table_column` VALUES (618, 44, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 11, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:30');
INSERT INTO `gen_table_column` VALUES (619, 44, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 12, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:30');
INSERT INTO `gen_table_column` VALUES (620, 45, 'transport_id', '运输ID', 'bigint(20)', 'Long', 'transportId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:55');
INSERT INTO `gen_table_column` VALUES (621, 45, 'transport_type', '运输类型: 0-陆运;1-海运', 'varchar(8)', 'String', 'transportType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', '', 2, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:55');
INSERT INTO `gen_table_column` VALUES (622, 45, 'transport_status', '运输状态: 0-装货;1-运输;2-卸货', 'varchar(8)', 'String', 'transportStatus', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', '', 3, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:55');
INSERT INTO `gen_table_column` VALUES (623, 45, 'transport_no', '运输编号', 'varchar(64)', 'String', 'transportNo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:55');
INSERT INTO `gen_table_column` VALUES (624, 45, 'start_point', '起点', 'varchar(64)', 'String', 'startPoint', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:55');
INSERT INTO `gen_table_column` VALUES (625, 45, 'end_point', '终点', 'varchar(64)', 'String', 'endPoint', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:55');
INSERT INTO `gen_table_column` VALUES (626, 45, 'company_id', '运输公司id', 'bigint(20)', 'Long', 'companyId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:55');
INSERT INTO `gen_table_column` VALUES (627, 45, 'company_name', '运输公司名称', 'varchar(64)', 'String', 'companyName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 8, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:55');
INSERT INTO `gen_table_column` VALUES (628, 45, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', NULL, '', 9, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:55');
INSERT INTO `gen_table_column` VALUES (629, 45, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 10, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:55');
INSERT INTO `gen_table_column` VALUES (630, 45, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 11, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:55');
INSERT INTO `gen_table_column` VALUES (631, 45, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 12, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:55');
INSERT INTO `gen_table_column` VALUES (632, 45, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 13, 'admin', '2024-03-08 00:02:29', '', '2024-03-08 00:05:55');
INSERT INTO `gen_table_column` VALUES (633, 27, 'agreement_no', '融资协议号', 'varchar(64)', 'String', 'agreementNo', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 2, '', '2024-03-11 05:25:59', '', '2024-03-11 05:26:15');
INSERT INTO `gen_table_column` VALUES (639, 46, 'container_id', '集装箱ID', 'bigint(20)', 'Long', 'containerId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:18:52');
INSERT INTO `gen_table_column` VALUES (640, 46, 'container_no', '集装箱编号', 'varchar(64)', 'String', 'containerNo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:18:52');
INSERT INTO `gen_table_column` VALUES (641, 46, 'product_id', '商品id', 'bigint(20)', 'Long', 'productId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:18:52');
INSERT INTO `gen_table_column` VALUES (642, 46, 'product_name', '商品名称', 'varchar(64)', 'String', 'productName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:18:52');
INSERT INTO `gen_table_column` VALUES (643, 46, 'product_count', '商品数量', 'double', 'Long', 'productCount', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:18:52');
INSERT INTO `gen_table_column` VALUES (644, 46, 'product_purchase_price', '商品采购价', 'double', 'Long', 'productPurchasePrice', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:18:52');
INSERT INTO `gen_table_column` VALUES (645, 46, 'product_sales_price', '商品销售价', 'double', 'Long', 'productSalesPrice', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:18:52');
INSERT INTO `gen_table_column` VALUES (646, 46, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', NULL, '', 8, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:18:52');
INSERT INTO `gen_table_column` VALUES (647, 46, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 9, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:18:52');
INSERT INTO `gen_table_column` VALUES (648, 46, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 10, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:18:52');
INSERT INTO `gen_table_column` VALUES (649, 46, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 11, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:18:52');
INSERT INTO `gen_table_column` VALUES (650, 46, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 12, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:18:52');
INSERT INTO `gen_table_column` VALUES (651, 47, 'container_exception_id', '集装箱异常ID', 'bigint(20)', 'Long', 'containerExceptionId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:19:14');
INSERT INTO `gen_table_column` VALUES (652, 47, 'container_id', '集装箱id', 'bigint(20)', 'Long', 'containerId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:19:14');
INSERT INTO `gen_table_column` VALUES (653, 47, 'container_no', '集装箱编号', 'varchar(64)', 'String', 'containerNo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:19:14');
INSERT INTO `gen_table_column` VALUES (654, 47, 'exception_title', '异常说明', 'varchar(64)', 'String', 'exceptionTitle', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:19:14');
INSERT INTO `gen_table_column` VALUES (655, 47, 'exception_status', '异常状态: 0-未处理;1-已处理;', 'varchar(8)', 'String', 'exceptionStatus', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', '', 5, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:19:14');
INSERT INTO `gen_table_column` VALUES (656, 47, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', NULL, '', 6, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:19:14');
INSERT INTO `gen_table_column` VALUES (657, 47, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 7, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:19:14');
INSERT INTO `gen_table_column` VALUES (658, 47, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 8, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:19:14');
INSERT INTO `gen_table_column` VALUES (659, 47, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 9, 'admin', '2024-03-12 06:13:51', '', '2024-03-12 06:19:14');
INSERT INTO `gen_table_column` VALUES (660, 47, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 10, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:15');
INSERT INTO `gen_table_column` VALUES (661, 48, 'pound_id', '磅单ID', 'bigint(20)', 'Long', 'poundId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:23');
INSERT INTO `gen_table_column` VALUES (662, 48, 'container_id', '集装箱ID', 'bigint(20)', 'Long', 'containerId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:23');
INSERT INTO `gen_table_column` VALUES (663, 48, 'container_no', '集装箱箱号', 'varchar(64)', 'String', 'containerNo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:23');
INSERT INTO `gen_table_column` VALUES (664, 48, 'pound_no', '磅单编号', 'varchar(64)', 'String', 'poundNo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:23');
INSERT INTO `gen_table_column` VALUES (665, 48, 'pound_container_count', '磅重集装箱数量', 'int(11)', 'Long', 'poundContainerCount', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:23');
INSERT INTO `gen_table_column` VALUES (666, 48, 'pound_date', '称重时间', 'datetime', 'Date', 'poundDate', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 6, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:24');
INSERT INTO `gen_table_column` VALUES (667, 48, 'pound_weight', '磅重数量', 'double', 'Long', 'poundWeight', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:24');
INSERT INTO `gen_table_column` VALUES (668, 48, 'pound_exception', '磅重异常', 'varchar(64)', 'String', 'poundException', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:24');
INSERT INTO `gen_table_column` VALUES (669, 48, 'pound_type', '磅单类型: 0-库磅;1-港磅;', 'varchar(8)', 'String', 'poundType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', '', 9, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:24');
INSERT INTO `gen_table_column` VALUES (670, 48, 'exception_status', '异常状态: 0-未处理;1-已处理', 'varchar(8)', 'String', 'exceptionStatus', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'radio', '', 10, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:24');
INSERT INTO `gen_table_column` VALUES (671, 48, 'principal_id', '负责人id', 'bigint(20)', 'Long', 'principalId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 11, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:24');
INSERT INTO `gen_table_column` VALUES (672, 48, 'principle_name', '负责人名称', 'varchar(64)', 'String', 'principleName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 12, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:24');
INSERT INTO `gen_table_column` VALUES (673, 48, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', NULL, '', 13, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:24');
INSERT INTO `gen_table_column` VALUES (674, 48, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 14, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:24');
INSERT INTO `gen_table_column` VALUES (675, 48, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 15, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:24');
INSERT INTO `gen_table_column` VALUES (676, 48, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 16, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:24');
INSERT INTO `gen_table_column` VALUES (677, 48, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 17, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:24');
INSERT INTO `gen_table_column` VALUES (678, 49, 'quality_id', '质量ID', 'bigint(20)', 'Long', 'qualityId', '1', '1', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:32');
INSERT INTO `gen_table_column` VALUES (679, 49, 'container_id', '集装箱id', 'bigint(20)', 'Long', 'containerId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:32');
INSERT INTO `gen_table_column` VALUES (680, 49, 'container_no', '集装箱编号', 'varchar(64)', 'String', 'containerNo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:32');
INSERT INTO `gen_table_column` VALUES (681, 49, 'moisture', '水分', 'double', 'Long', 'moisture', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:32');
INSERT INTO `gen_table_column` VALUES (682, 49, 'test_weight', '容重', 'double', 'Long', 'testWeight', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:32');
INSERT INTO `gen_table_column` VALUES (683, 49, 'mildew', '霉变', 'double', 'Long', 'mildew', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:32');
INSERT INTO `gen_table_column` VALUES (684, 49, 'toxin', '毒素', 'varchar(512)', 'String', 'toxin', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 7, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:32');
INSERT INTO `gen_table_column` VALUES (685, 49, 'fee_info', '费用信息', 'text', 'String', 'feeInfo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'textarea', '', 8, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:32');
INSERT INTO `gen_table_column` VALUES (686, 49, 'remark', '备注', 'blob', 'String', 'remark', '0', '0', '0', '1', '1', '1', NULL, 'EQ', NULL, '', 9, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:32');
INSERT INTO `gen_table_column` VALUES (687, 49, 'create_by', '创建者', 'varchar(64)', 'String', 'createBy', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 10, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:32');
INSERT INTO `gen_table_column` VALUES (688, 49, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'datetime', '', 11, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:32');
INSERT INTO `gen_table_column` VALUES (689, 49, 'update_by', '更新者', 'varchar(64)', 'String', 'updateBy', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'input', '', 12, 'admin', '2024-03-12 06:13:52', '', '2024-03-12 06:19:33');
INSERT INTO `gen_table_column` VALUES (690, 49, 'update_time', '更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', NULL, NULL, 'EQ', 'datetime', '', 13, 'admin', '2024-03-12 06:13:53', '', '2024-03-12 06:19:33');

-- ----------------------------
-- Table structure for jiayuhua_account_detail
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_account_detail`;
CREATE TABLE `jiayuhua_account_detail`  (
  `account_detail_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '账户明细ID',
  `payment_account` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '付款账户',
  `payment_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '付款账户名称',
  `receive_account` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款账户',
  `receive_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款账户名称',
  `amount` double NULL DEFAULT 0 COMMENT '金额',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`account_detail_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '账户明细表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_account_detail
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_company
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_company`;
CREATE TABLE `jiayuhua_company`  (
  `company_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '公司ID',
  `company_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户',
  `company_nature` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '公司性质: 0-民办;1-国企;2-个人',
  `bank_account` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款账户',
  `bank_name` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款账户名称',
  `bank_create` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款账户开户行',
  `tax_id` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '税号',
  `company_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '公司名称',
  `available_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '有效期类型: 0-到期失效;1-长期',
  `available_date` datetime NULL DEFAULT NULL COMMENT '到期时间',
  `register_capital` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册资金',
  `legal_person` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '法人',
  `register_address` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册地址',
  `register_time` datetime NULL DEFAULT NULL COMMENT '注册时间',
  `business_contract` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '业务联系人',
  `business_phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '业务联系电话',
  `finance_contract` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '财务联系人',
  `finance_phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '财务联系电话',
  `email` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `main_address` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮寄地址',
  `fax` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '传真',
  `response_person_id` bigint(20) NULL DEFAULT NULL COMMENT '我司负责人id',
  `response_person_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '我司负责人名称',
  `belong` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '所属: 0-北方;1-南方',
  `sale_area_id` bigint(20) NULL DEFAULT NULL COMMENT '所属销售片区id',
  `sale_area_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '所属销售片区名称',
  `agreement_available_date` datetime NULL DEFAULT NULL COMMENT '协议有效期',
  `payment_available_date` datetime NULL DEFAULT NULL COMMENT '付款委托有效期',
  `road_transport_permit` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '道路运输许可',
  `grain_purchase_permit` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '粮食收购许可',
  `grain_purchase_permit_date` datetime NULL DEFAULT NULL COMMENT '粮食收购许可有效期',
  `credits_amount` double NULL DEFAULT NULL COMMENT '销售客户授信额度',
  `port_id` bigint(20) NULL DEFAULT NULL COMMENT '销售客户所属区域港口id',
  `port_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '销售客户所属区域港口名称',
  `extra` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '附件信息',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`company_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000006 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '公司表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_company
-- ----------------------------
INSERT INTO `jiayuhua_company` VALUES (1000001, '0', '1', '123456789', '456456456', NULL, NULL, '测试供应商', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '0', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '/profile/upload/2024/03/11/EW166_20240311223923A083.png,/profile/upload/2024/03/11/VV020A_20240311223923A084.png$$/profile/upload/2024/03/11/报价单导入模板(产品编号)测试_20240311223935A085.xlsx', NULL, 'admin', '2024-03-09 21:44:13', 'admin', '2024-03-11 22:39:38');
INSERT INTO `jiayuhua_company` VALUES (1000003, '1', '1', '123456', NULL, NULL, NULL, 'test', '1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, '测试用户', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '/profile/upload/2024/03/11/EW144_20240311225704A086.png$$/profile/upload/2024/03/11/客户导入模板_20240108153614A001_20240311225708A087.xlsx', NULL, 'admin', '2024-03-11 22:57:11', 'admin', '2024-03-11 22:57:11');
INSERT INTO `jiayuhua_company` VALUES (1000004, '9', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '/profile/upload/2024/03/11/VV020A_20240311231014A003.png,/profile/upload/2024/03/11/EW166_20240311231014A001.png,/profile/upload/2024/03/11/VV020C_20240311231014A002.png$$/profile/upload/2024/03/11/客户导入模板_20240108153614A001_20240311231031A011.xlsx', NULL, 'admin', '2024-03-11 23:10:33', 'admin', '2024-03-11 23:10:51');
INSERT INTO `jiayuhua_company` VALUES (1000005, '0', '0', '2433227867867', '25557574654', '123456789', '3434323423', 'test02', NULL, NULL, '5000', NULL, NULL, '2023-03-06 00:00:00', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, '测试用户', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '/profile/upload/2024/03/12/VV020C_20240312202215A001.png$$undefined', NULL, 'admin', '2024-03-12 20:22:19', 'admin', '2024-03-12 20:22:19');

-- ----------------------------
-- Table structure for jiayuhua_container
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_container`;
CREATE TABLE `jiayuhua_container`  (
  `container_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '集装箱ID',
  `container_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '集装箱编号',
  `product_id` bigint(20) NULL DEFAULT NULL COMMENT '商品id',
  `product_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商品名称',
  `product_count` double NULL DEFAULT NULL COMMENT '商品数量',
  `product_purchase_price` double NULL DEFAULT NULL COMMENT '商品采购价',
  `product_sales_price` double NULL DEFAULT NULL COMMENT '商品销售价',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`container_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '集装箱表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_container
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_container_exception
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_container_exception`;
CREATE TABLE `jiayuhua_container_exception`  (
  `container_exception_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '集装箱异常ID',
  `container_id` bigint(20) NULL DEFAULT NULL COMMENT '集装箱id',
  `container_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '集装箱编号',
  `exception_title` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常说明',
  `exception_status` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常状态: 0-未处理;1-已处理;',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`container_exception_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '集装箱异常表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_container_exception
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_finance_agreement
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_finance_agreement`;
CREATE TABLE `jiayuhua_finance_agreement`  (
  `finance_agreement_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '协议ID',
  `agreement_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '融资协议号',
  `company_id` bigint(20) NULL DEFAULT NULL COMMENT '融资公司id',
  `company_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '融资公司名称',
  `agreement_start_date` datetime NULL DEFAULT NULL COMMENT '协议开始时间',
  `agreement_end_date` datetime NULL DEFAULT NULL COMMENT '协议结束时间',
  `fee_detail` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '融资费用信息',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`finance_agreement_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000001 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '融资协议表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_finance_agreement
-- ----------------------------
INSERT INTO `jiayuhua_finance_agreement` VALUES (1000000, '42412314', 1000000, '测试融资公司', '2024-03-01 00:00:00', '2024-03-30 00:00:00', NULL, NULL, 'admin', '2024-03-11 05:33:20', 'admin', '2024-03-11 05:33:20');

-- ----------------------------
-- Table structure for jiayuhua_finance_fee
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_finance_fee`;
CREATE TABLE `jiayuhua_finance_fee`  (
  `finance_fee_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '财务费用ID',
  `title` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '费用名称',
  `finance_fee_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '费用类型: 0-利息;1-手续费;2-其他',
  `account` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '我司账户',
  `account_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '我司账户名称',
  `total_amount` double NULL DEFAULT 0 COMMENT '总金额',
  `payment_amount` double NULL DEFAULT 0 COMMENT '实付金额',
  `fee_date` datetime NULL DEFAULT NULL COMMENT '费用日期',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`finance_fee_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '财务费用表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_finance_fee
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_manage_fee
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_manage_fee`;
CREATE TABLE `jiayuhua_manage_fee`  (
  `manage_fee_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '管理费用ID',
  `title` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '费用名称',
  `manage_fee_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '费用类型: 0-工资;1-报销',
  `total_amount` double NULL DEFAULT 0 COMMENT '总金额',
  `payment_amount` double NULL DEFAULT 0 COMMENT '实付金额',
  `fee_date` datetime NULL DEFAULT NULL COMMENT '费用日期',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`manage_fee_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000001 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '管理费用表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_manage_fee
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_outbound_order
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_outbound_order`;
CREATE TABLE `jiayuhua_outbound_order`  (
  `outbound_order_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '出库单ID',
  `company_id` bigint(20) NULL DEFAULT NULL COMMENT '仓库id',
  `company_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '仓库名称',
  `outbound_date` datetime NULL DEFAULT NULL COMMENT '出库日期',
  `order_status` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '入库单状态:0-待入库;1-已入库;2-已出清',
  `fee_info` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '费用信息',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`outbound_order_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '出库单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_outbound_order
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_payment_bill
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_payment_bill`;
CREATE TABLE `jiayuhua_payment_bill`  (
  `payment_bill_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '收款单ID',
  `company_id` bigint(20) NULL DEFAULT NULL COMMENT '付款公司id',
  `company_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '付款公司名称',
  `payment_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '付款类型: 0-采购费用;1-仓库租金;2-入库费用;3-出库费用;4-陆运费用;5-海运费用;6-代订费用;7-港口费用',
  `origin_id` bigint(20) NULL DEFAULT NULL COMMENT '来源id',
  `origin_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '来源名称',
  `total_amount` double NULL DEFAULT 0 COMMENT '总金额',
  `receive_amount` double NULL DEFAULT 0 COMMENT '已付款金额',
  `bill_status` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '发票状态: 0-未开票;1-已开票',
  `bill_date` datetime NULL DEFAULT NULL COMMENT '开票日期',
  `end_date` datetime NULL DEFAULT NULL COMMENT '付款截止日期',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`payment_bill_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '付款单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_payment_bill
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_pound
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_pound`;
CREATE TABLE `jiayuhua_pound`  (
  `pound_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '磅单ID',
  `container_id` bigint(20) NULL DEFAULT NULL COMMENT '集装箱ID',
  `container_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '集装箱箱号',
  `pound_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '磅单编号',
  `pound_container_count` int(11) NULL DEFAULT 1 COMMENT '磅重集装箱数量',
  `pound_date` datetime NULL DEFAULT NULL COMMENT '称重时间',
  `pound_weight` double NULL DEFAULT NULL COMMENT '磅重数量',
  `pound_exception` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '磅重异常',
  `pound_type` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '磅单类型: 0-库磅;1-港磅;',
  `exception_status` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常状态: 0-未处理;1-已处理',
  `principal_id` bigint(20) NULL DEFAULT NULL COMMENT '负责人id',
  `principle_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '负责人名称',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`pound_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '磅单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_pound
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_product
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_product`;
CREATE TABLE `jiayuhua_product`  (
  `product_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '商品ID',
  `product_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商品名称',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`product_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000004 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '商品表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_product
-- ----------------------------
INSERT INTO `jiayuhua_product` VALUES (1000000, '玉米', NULL, 'admin', '2024-03-11 20:09:32', 'admin', '2024-03-11 20:09:32');
INSERT INTO `jiayuhua_product` VALUES (1000001, '大米', NULL, 'admin', '2024-03-11 20:09:38', 'admin', '2024-03-11 20:09:38');
INSERT INTO `jiayuhua_product` VALUES (1000002, '大豆', NULL, 'admin', '2024-03-11 20:09:44', 'admin', '2024-03-11 20:09:44');
INSERT INTO `jiayuhua_product` VALUES (1000003, '花生', NULL, 'admin', '2024-03-11 20:09:49', 'admin', '2024-03-11 20:09:49');

-- ----------------------------
-- Table structure for jiayuhua_purchase_order
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_purchase_order`;
CREATE TABLE `jiayuhua_purchase_order`  (
  `purchase_order_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '采购单ID',
  `purchase_order_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '采购单号',
  `delivery_type` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '交付类型:0-装箱;1-散粮入库',
  `purchase_fee` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '采购费用信息',
  `supplier_id` bigint(20) NULL DEFAULT NULL COMMENT '供应商ID',
  `supplier_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '供应商名称',
  `product_id` bigint(20) NULL DEFAULT NULL COMMENT '商品ID',
  `product_price` double NULL DEFAULT NULL COMMENT '商品采购价',
  `product_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商品名称',
  `product_location` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商品产地',
  `product_date` datetime NULL DEFAULT NULL COMMENT '商品生产日期',
  `air_dry` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '吹风: 0-否;1-是',
  `filter_pass` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '过筛: 0-否;1-是',
  `sign_date` datetime NULL DEFAULT NULL COMMENT '签约时间',
  `delivery_date` datetime NULL DEFAULT NULL COMMENT '交货时间',
  `bill_date` datetime NULL DEFAULT NULL COMMENT '开票时间',
  `payment_date` datetime NULL DEFAULT NULL COMMENT '付款时间',
  `settle_date` datetime NULL DEFAULT NULL COMMENT '结算时间',
  `supplier_outbound_date` datetime NULL DEFAULT NULL COMMENT '供应商出库时间',
  `storage_date` datetime NULL DEFAULT NULL COMMENT '我司入库时间',
  `deduction` double NULL DEFAULT NULL COMMENT '不符合质量标准扣费',
  `rank_info` double NULL DEFAULT NULL COMMENT '评分信息',
  `rank_person_id` bigint(20) NULL DEFAULT NULL COMMENT '评价人ID',
  `rank_person_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '评价人名称',
  `fee_info` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '费用信息',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`purchase_order_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '采购单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_purchase_order
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_quality
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_quality`;
CREATE TABLE `jiayuhua_quality`  (
  `quality_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '质量ID',
  `container_id` bigint(20) NULL DEFAULT NULL COMMENT '集装箱id',
  `container_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '集装箱编号',
  `moisture` double NULL DEFAULT NULL COMMENT '水分',
  `test_weight` double NULL DEFAULT NULL COMMENT '容重',
  `mildew` double NULL DEFAULT NULL COMMENT '霉变',
  `toxin` double NULL DEFAULT NULL COMMENT '毒素',
  `fee_info` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '费用信息',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`quality_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '质量表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_quality
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_receive_account
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_receive_account`;
CREATE TABLE `jiayuhua_receive_account`  (
  `receive_account_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '收款账户ID',
  `account` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款账户',
  `account_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账户名称',
  `full_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账户全称',
  `open_bank` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开户行',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`receive_account_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000001 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '我司收款账户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_receive_account
-- ----------------------------
INSERT INTO `jiayuhua_receive_account` VALUES (1000000, '7589570398457', '测试账户', '开发测试账户', '测试银行', NULL, 'admin', '2024-03-08 00:41:38', 'admin', '2024-03-08 00:41:38');

-- ----------------------------
-- Table structure for jiayuhua_receive_bill
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_receive_bill`;
CREATE TABLE `jiayuhua_receive_bill`  (
  `receive_bill_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '收款单ID',
  `company_id` bigint(20) NULL DEFAULT NULL COMMENT '收款公司id',
  `company_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款公司名称',
  `total_amount` double NULL DEFAULT 0 COMMENT '总金额',
  `receive_amount` double NULL DEFAULT 0 COMMENT '已收款金额',
  `bill_status` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '发票状态: 0-未开票;1-已开票',
  `bill_date` datetime NULL DEFAULT NULL COMMENT '开票日期',
  `end_date` datetime NULL DEFAULT NULL COMMENT '收款截止日期',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`receive_bill_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '收款单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_receive_bill
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_rel_container_outbound
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_rel_container_outbound`;
CREATE TABLE `jiayuhua_rel_container_outbound`  (
  `container_id` bigint(20) NOT NULL COMMENT '集装箱id',
  `outbound_id` bigint(20) NOT NULL COMMENT '销售id',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`container_id`, `outbound_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '集装箱-销售关系表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_rel_container_outbound
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_rel_container_purchase
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_rel_container_purchase`;
CREATE TABLE `jiayuhua_rel_container_purchase`  (
  `container_id` bigint(20) NOT NULL COMMENT '集装箱id',
  `purchase_id` bigint(20) NOT NULL COMMENT '采购id',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`container_id`, `purchase_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '集装箱-运输表关系' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_rel_container_purchase
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_rel_container_sales
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_rel_container_sales`;
CREATE TABLE `jiayuhua_rel_container_sales`  (
  `container_id` bigint(20) NOT NULL COMMENT '集装箱id',
  `sales_id` bigint(20) NOT NULL COMMENT '销售id',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`container_id`, `sales_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '集装箱-销售关系表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_rel_container_sales
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_rel_container_storage
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_rel_container_storage`;
CREATE TABLE `jiayuhua_rel_container_storage`  (
  `container_id` bigint(20) NOT NULL COMMENT '集装箱id',
  `storage_id` bigint(20) NOT NULL COMMENT '入库id',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`container_id`, `storage_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '集装箱-入库关系表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_rel_container_storage
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_rel_container_transport
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_rel_container_transport`;
CREATE TABLE `jiayuhua_rel_container_transport`  (
  `container_id` bigint(20) NOT NULL COMMENT '集装箱id',
  `transport_id` bigint(20) NOT NULL COMMENT '运输id',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`container_id`, `transport_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '集装箱-运输表关系' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_rel_container_transport
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_rel_outbound_storage
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_rel_outbound_storage`;
CREATE TABLE `jiayuhua_rel_outbound_storage`  (
  `storage_order_id` bigint(20) NOT NULL COMMENT '入库单id',
  `outbound_order_id` bigint(20) NOT NULL COMMENT '出库单id',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`storage_order_id`, `outbound_order_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '出库单_入库单关系表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_rel_outbound_storage
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_rel_purchase_finance
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_rel_purchase_finance`;
CREATE TABLE `jiayuhua_rel_purchase_finance`  (
  `purchase_order_id` bigint(20) NOT NULL COMMENT '采购单ID',
  `finance_agreement_id` bigint(20) NOT NULL COMMENT '融资协议id',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`purchase_order_id`, `finance_agreement_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '采购单_融资协议关系表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_rel_purchase_finance
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_rel_purchase_storage
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_rel_purchase_storage`;
CREATE TABLE `jiayuhua_rel_purchase_storage`  (
  `storage_id` bigint(20) NOT NULL COMMENT '入库单id',
  `purchase_id` bigint(20) NOT NULL COMMENT '采购id',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`storage_id`, `purchase_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '采购单-入库单关系表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_rel_purchase_storage
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_sale_area
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_sale_area`;
CREATE TABLE `jiayuhua_sale_area`  (
  `sale_area_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '销售区域ID',
  `sale_area_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '销售区域名称',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`sale_area_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000002 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '销售区域表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_sale_area
-- ----------------------------
INSERT INTO `jiayuhua_sale_area` VALUES (1000000, '舟山港', NULL, 'admin', '2024-03-09 21:32:33', 'admin', '2024-03-11 20:10:09');
INSERT INTO `jiayuhua_sale_area` VALUES (1000001, '皎漂港', NULL, 'admin', '2024-03-11 20:10:00', 'admin', '2024-03-11 20:10:00');

-- ----------------------------
-- Table structure for jiayuhua_sales_order
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_sales_order`;
CREATE TABLE `jiayuhua_sales_order`  (
  `sales_order_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '销售订单id',
  `company_id` bigint(20) NULL DEFAULT NULL COMMENT '销售客户id',
  `company_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '销售客户名称',
  `order_status` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '销售订单状态',
  `fee_info` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '费用信息',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`sales_order_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '销售订单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_sales_order
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_storage_agreement
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_storage_agreement`;
CREATE TABLE `jiayuhua_storage_agreement`  (
  `storage_agreement_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '协议ID',
  `company_id` bigint(20) NULL DEFAULT NULL COMMENT '仓库公司id',
  `company_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '仓库名称',
  `agreement_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '协议类型: 0-租赁;1-周转',
  `rent_fee` double NULL DEFAULT 0 COMMENT '租金',
  `agreement_start_date` datetime NULL DEFAULT NULL COMMENT '协议开始时间',
  `agreement_end_date` datetime NULL DEFAULT NULL COMMENT '协议结束时间',
  `free_days` double NULL DEFAULT 0 COMMENT '免费周转天数',
  `over_fee_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '超期收费类型: 0-固定收费;1-阶梯收费',
  `over_fee_unit` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '超期收费规则',
  `package_fee_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '装箱收费类型: 0-按箱收费;1-按吨收费',
  `package_fee_unit` double NULL DEFAULT 0 COMMENT '装箱收费单位费用',
  `pound_fee_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '库磅收费类型: 0-按箱收费;1-按吨收费',
  `pound_fee_unit` double NULL DEFAULT 0 COMMENT '库磅收费单位费用',
  `filter_fee_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '过筛收费类型: 0-按箱收费;1-按吨收费',
  `filter_fee_unit` double NULL DEFAULT 0 COMMENT '过筛收费单位费用',
  `cover_to_port` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包到港: 0-否;1-是',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`storage_agreement_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '仓储协议表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_storage_agreement
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_storage_order
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_storage_order`;
CREATE TABLE `jiayuhua_storage_order`  (
  `storage_order_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '协议ID',
  `company_id` bigint(20) NULL DEFAULT NULL COMMENT '仓库id',
  `company_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '仓库名称',
  `storage_date` datetime NULL DEFAULT NULL COMMENT '入库日期',
  `order_status` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '入库单状态:0-待入库;1-已入库;2-已出清',
  `fee_info` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '费用信息',
  `loss` double NULL DEFAULT NULL COMMENT '损耗',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`storage_order_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '入库单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_storage_order
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_transport
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_transport`;
CREATE TABLE `jiayuhua_transport`  (
  `transport_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '运输ID',
  `transport_type` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '运输类型: 0-陆运;1-海运',
  `transport_status` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '运输状态: 0-装货;1-运输;2-卸货',
  `transport_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '运输编号',
  `start_point` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '起点',
  `end_point` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '终点',
  `company_id` bigint(20) NULL DEFAULT NULL COMMENT '运输公司id',
  `company_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '运输公司名称',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`transport_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '陆运表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_transport
-- ----------------------------

-- ----------------------------
-- Table structure for jiayuhua_visit
-- ----------------------------
DROP TABLE IF EXISTS `jiayuhua_visit`;
CREATE TABLE `jiayuhua_visit`  (
  `storage_agreement_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '拜访记录ID',
  `company_id` bigint(20) NULL DEFAULT NULL COMMENT '客户id',
  `company_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户名称',
  `visit_status` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '拜访状态: 0-未拜访;1-已拜访',
  `response_person_id` bigint(20) NULL DEFAULT NULL COMMENT '我司负责人id',
  `response_person_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '我司负责人名称',
  `visit_date` datetime NULL DEFAULT NULL COMMENT '拜访时间',
  `remark` blob NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`storage_agreement_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1000006 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '拜访记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jiayuhua_visit
-- ----------------------------
INSERT INTO `jiayuhua_visit` VALUES (1000000, 1000001, '测试供应商', '0', 2, '测试用户', '2024-03-20 00:00:00', 0x3C703E746573743C2F703E, 'admin', '2024-03-12 19:03:05', 'admin', '2024-03-12 19:39:24');
INSERT INTO `jiayuhua_visit` VALUES (1000001, 1000001, '测试供应商', '1', 1, '管理员', '2024-03-15 00:00:00', 0x3C703E746573743C2F703E, 'admin', '2024-03-12 19:39:13', 'admin', '2024-03-12 19:39:13');
INSERT INTO `jiayuhua_visit` VALUES (1000002, 1000001, '测试供应商', '0', 1, '管理员', '2024-03-14 00:00:00', 0x3C703E7465737430323C2F703E, 'admin', '2024-03-12 20:32:54', 'admin', '2024-03-12 20:32:54');
INSERT INTO `jiayuhua_visit` VALUES (1000003, 1000001, '测试供应商', '1', 1, '管理员', '2024-03-16 00:00:00', 0x3C703E7465737430323C2F703E, 'admin', '2024-03-12 20:47:03', 'admin', '2024-03-12 20:47:03');
INSERT INTO `jiayuhua_visit` VALUES (1000004, 1000001, '测试供应商', '1', 1, '管理员', '2024-03-16 00:00:00', 0x3C703E7465737430323C2F703E, 'admin', '2024-03-12 20:47:07', 'admin', '2024-03-12 20:47:07');
INSERT INTO `jiayuhua_visit` VALUES (1000005, 1000005, 'test02', '0', 2, '测试用户', '2024-03-20 00:00:00', 0x3C703E7465737430333C2F703E, 'admin', '2024-03-12 22:52:41', 'admin', '2024-03-12 22:52:41');

-- ----------------------------
-- Table structure for qrtz_blob_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_blob_triggers`;
CREATE TABLE `qrtz_blob_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `blob_data` blob NULL COMMENT '存放持久化Trigger对象',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_blob_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'Blob类型的触发器表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_blob_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_calendars
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_calendars`;
CREATE TABLE `qrtz_calendars`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `calendar_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '日历名称',
  `calendar` blob NOT NULL COMMENT '存放持久化calendar对象',
  PRIMARY KEY (`sched_name`, `calendar_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '日历信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_calendars
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_cron_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_cron_triggers`;
CREATE TABLE `qrtz_cron_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `cron_expression` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'cron表达式',
  `time_zone_id` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '时区',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_cron_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'Cron类型的触发器表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_cron_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_fired_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_fired_triggers`;
CREATE TABLE `qrtz_fired_triggers`  (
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
-- Records of qrtz_fired_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_job_details
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_job_details`;
CREATE TABLE `qrtz_job_details`  (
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
-- Records of qrtz_job_details
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_locks
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_locks`;
CREATE TABLE `qrtz_locks`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `lock_name` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '悲观锁名称',
  PRIMARY KEY (`sched_name`, `lock_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '存储的悲观锁信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_locks
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_paused_trigger_grps
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_paused_trigger_grps`;
CREATE TABLE `qrtz_paused_trigger_grps`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  PRIMARY KEY (`sched_name`, `trigger_group`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '暂停的触发器表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_paused_trigger_grps
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_scheduler_state
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_scheduler_state`;
CREATE TABLE `qrtz_scheduler_state`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `instance_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '实例名称',
  `last_checkin_time` bigint(13) NOT NULL COMMENT '上次检查时间',
  `checkin_interval` bigint(13) NOT NULL COMMENT '检查间隔时间',
  PRIMARY KEY (`sched_name`, `instance_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '调度器状态表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_scheduler_state
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_simple_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_simple_triggers`;
CREATE TABLE `qrtz_simple_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `repeat_count` bigint(7) NOT NULL COMMENT '重复的次数统计',
  `repeat_interval` bigint(12) NOT NULL COMMENT '重复的间隔时间',
  `times_triggered` bigint(10) NOT NULL COMMENT '已经触发的次数',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_simple_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '简单触发器的信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_simple_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_simprop_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_simprop_triggers`;
CREATE TABLE `qrtz_simprop_triggers`  (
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
  CONSTRAINT `qrtz_simprop_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '同步机制的行锁表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_simprop_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_triggers`;
CREATE TABLE `qrtz_triggers`  (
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
  CONSTRAINT `qrtz_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `job_name`, `job_group`) REFERENCES `qrtz_job_details` (`sched_name`, `job_name`, `job_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '触发器详细信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_triggers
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
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '参数配置表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-blue', 'Y', 'admin', '2024-02-19 07:55:30', '', NULL, '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO `sys_config` VALUES (2, '用户管理-账号初始密码', 'sys.user.initPassword', '123456', 'Y', 'admin', '2024-02-19 07:55:30', '', NULL, '初始化密码 123456');
INSERT INTO `sys_config` VALUES (3, '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-dark', 'Y', 'admin', '2024-02-19 07:55:30', '', NULL, '深色主题theme-dark，浅色主题theme-light');
INSERT INTO `sys_config` VALUES (4, '账号自助-验证码开关', 'sys.account.captchaEnabled', 'false', 'Y', 'admin', '2024-02-19 07:55:30', 'admin', '2024-02-19 08:48:16', '是否开启验证码功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (5, '账号自助-是否开启用户注册功能', 'sys.account.registerUser', 'false', 'Y', 'admin', '2024-02-19 07:55:30', '', NULL, '是否开启注册用户功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (6, '用户登录-黑名单列表', 'sys.login.blackIPList', '', 'Y', 'admin', '2024-02-19 07:55:30', '', NULL, '设置登录IP黑名单限制，多个匹配项以;分隔，支持匹配（*通配、网段）');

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
INSERT INTO `sys_dept` VALUES (100, 0, '0', '逐火之蛾科技', 0, '逐火之蛾', '15888888888', 'hongru.super@gmail.com', '0', '0', 'admin', '2024-02-19 07:55:30', '', NULL);
INSERT INTO `sys_dept` VALUES (101, 100, '0,100', '深圳总公司', 1, '逐火之蛾', '15888888888', 'hongru.super@gmail.com', '0', '0', 'admin', '2024-02-19 07:55:30', '', NULL);
INSERT INTO `sys_dept` VALUES (102, 100, '0,100', '长沙分公司', 2, '逐火之蛾', '15888888888', 'hongru.super@gmail.com', '0', '0', 'admin', '2024-02-19 07:55:30', '', NULL);
INSERT INTO `sys_dept` VALUES (103, 101, '0,100,101', '研发部门', 1, '逐火之蛾', '15888888888', 'hongru.super@gmail.com', '0', '0', 'admin', '2024-02-19 07:55:30', '', NULL);
INSERT INTO `sys_dept` VALUES (104, 101, '0,100,101', '市场部门', 2, '逐火之蛾', '15888888888', 'hongru.super@gmail.com', '0', '0', 'admin', '2024-02-19 07:55:30', '', NULL);
INSERT INTO `sys_dept` VALUES (105, 101, '0,100,101', '测试部门', 3, '逐火之蛾', '15888888888', 'hongru.super@gmail.com', '0', '0', 'admin', '2024-02-19 07:55:30', '', NULL);
INSERT INTO `sys_dept` VALUES (106, 101, '0,100,101', '财务部门', 4, '逐火之蛾', '15888888888', 'hongru.super@gmail.com', '0', '0', 'admin', '2024-02-19 07:55:30', '', NULL);
INSERT INTO `sys_dept` VALUES (107, 101, '0,100,101', '运维部门', 5, '逐火之蛾', '15888888888', 'hongru.super@gmail.com', '0', '0', 'admin', '2024-02-19 07:55:30', '', NULL);
INSERT INTO `sys_dept` VALUES (108, 102, '0,100,102', '市场部门', 1, '逐火之蛾', '15888888888', 'hongru.super@gmail.com', '0', '0', 'admin', '2024-02-19 07:55:30', '', NULL);
INSERT INTO `sys_dept` VALUES (109, 102, '0,100,102', '财务部门', 2, '逐火之蛾', '15888888888', 'hongru.super@gmail.com', '0', '0', 'admin', '2024-02-19 07:55:30', '', NULL);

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
) ENGINE = InnoDB AUTO_INCREMENT = 139 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '字典数据表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
INSERT INTO `sys_dict_data` VALUES (1, 1, '男', '0', 'sys_user_sex', '', '', 'Y', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '性别男');
INSERT INTO `sys_dict_data` VALUES (2, 2, '女', '1', 'sys_user_sex', '', '', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '性别女');
INSERT INTO `sys_dict_data` VALUES (3, 3, '未知', '2', 'sys_user_sex', '', '', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '性别未知');
INSERT INTO `sys_dict_data` VALUES (4, 1, '显示', '0', 'sys_show_hide', '', 'primary', 'Y', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '显示菜单');
INSERT INTO `sys_dict_data` VALUES (5, 2, '隐藏', '1', 'sys_show_hide', '', 'danger', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '隐藏菜单');
INSERT INTO `sys_dict_data` VALUES (6, 1, '正常', '0', 'sys_normal_disable', '', 'primary', 'Y', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (7, 2, '停用', '1', 'sys_normal_disable', '', 'danger', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (8, 1, '正常', '0', 'sys_job_status', '', 'primary', 'Y', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (9, 2, '暂停', '1', 'sys_job_status', '', 'danger', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (10, 1, '默认', 'DEFAULT', 'sys_job_group', '', '', 'Y', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '默认分组');
INSERT INTO `sys_dict_data` VALUES (11, 2, '系统', 'SYSTEM', 'sys_job_group', '', '', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '系统分组');
INSERT INTO `sys_dict_data` VALUES (12, 1, '是', 'Y', 'sys_yes_no', '', 'primary', 'Y', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '系统默认是');
INSERT INTO `sys_dict_data` VALUES (13, 2, '否', 'N', 'sys_yes_no', '', 'danger', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '系统默认否');
INSERT INTO `sys_dict_data` VALUES (14, 1, '通知', '1', 'sys_notice_type', '', 'warning', 'Y', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '通知');
INSERT INTO `sys_dict_data` VALUES (15, 2, '公告', '2', 'sys_notice_type', '', 'success', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '公告');
INSERT INTO `sys_dict_data` VALUES (16, 1, '正常', '0', 'sys_notice_status', '', 'primary', 'Y', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (17, 2, '关闭', '1', 'sys_notice_status', '', 'danger', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '关闭状态');
INSERT INTO `sys_dict_data` VALUES (18, 99, '其他', '0', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '其他操作');
INSERT INTO `sys_dict_data` VALUES (19, 1, '新增', '1', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '新增操作');
INSERT INTO `sys_dict_data` VALUES (20, 2, '修改', '2', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '修改操作');
INSERT INTO `sys_dict_data` VALUES (21, 3, '删除', '3', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '删除操作');
INSERT INTO `sys_dict_data` VALUES (22, 4, '授权', '4', 'sys_oper_type', '', 'primary', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '授权操作');
INSERT INTO `sys_dict_data` VALUES (23, 5, '导出', '5', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '导出操作');
INSERT INTO `sys_dict_data` VALUES (24, 6, '导入', '6', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '导入操作');
INSERT INTO `sys_dict_data` VALUES (25, 7, '强退', '7', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '强退操作');
INSERT INTO `sys_dict_data` VALUES (26, 8, '生成代码', '8', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '生成操作');
INSERT INTO `sys_dict_data` VALUES (27, 9, '清空数据', '9', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '清空操作');
INSERT INTO `sys_dict_data` VALUES (28, 1, '成功', '0', 'sys_common_status', '', 'primary', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (29, 2, '失败', '1', 'sys_common_status', '', 'danger', 'N', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (100, 0, '供应商', '0', 'jiayuhua_company_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:04:18', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (101, 1, '融资单位', '1', 'jiayuhua_company_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:04:27', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (102, 2, '车队', '2', 'jiayuhua_company_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:04:35', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (103, 3, '船务公司', '3', 'jiayuhua_company_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:04:45', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (104, 4, '订舱代理公司', '4', 'jiayuhua_company_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:04:54', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (105, 5, '衡重公司', '5', 'jiayuhua_company_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:05:02', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (106, 6, '仓储公司', '6', 'jiayuhua_company_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:05:10', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (107, 7, '保险公司', '7', 'jiayuhua_company_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:05:18', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (108, 8, '港口', '8', 'jiayuhua_company_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:05:40', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (109, 0, '民办', '0', 'jiayuhua_company_nature', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:06:00', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (110, 1, '国企', '1', 'jiayuhua_company_nature', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:06:12', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (111, 2, '个人', '2', 'jiayuhua_company_nature', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:06:20', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (112, 0, '到期失效', '0', 'jiayuhua_licence_available_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:06:34', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (113, 1, '长期', '1', 'jiayuhua_licence_available_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:06:41', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (114, 0, '北方', '0', 'jiayuhua_company_belong', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:07:00', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (115, 1, '南方', '1', 'jiayuhua_company_belong', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:07:07', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (116, 0, '未拜访', '0', 'jiayuhua_company_visit_status', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:07:19', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (117, 1, '已拜访', '1', 'jiayuhua_company_visit_status', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:07:27', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (118, 0, '租赁', '0', 'jiayuhua_storage_agreement_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:07:55', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (119, 1, '周转', '1', 'jiayuhua_storage_agreement_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:08:02', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (120, 0, '固定收费', '0', 'jiayuhua_storage_over_fee_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:08:14', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (121, 1, '阶梯收费', '1', 'jiayuhua_storage_over_fee_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:08:21', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (122, 0, '按箱收费', '0', 'jiayuhua_product_action_fee_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:08:36', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (123, 1, '按吨收费', '1', 'jiayuhua_product_action_fee_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:08:44', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (124, 0, '未开票', '0', 'jiayuhua_bill_status', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:09:07', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (125, 1, '已开票', '1', 'jiayuhua_bill_status', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:09:14', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (126, 0, '采购费用', '0', 'jiayuhua_payment_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:09:38', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (127, 1, '仓库租金', '1', 'jiayuhua_payment_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:09:45', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (128, 2, '入库费用', '2', 'jiayuhua_payment_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:09:53', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (129, 3, '出库费用', '3', 'jiayuhua_payment_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:10:05', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (130, 4, '陆运费用', '4', 'jiayuhua_payment_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:10:20', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (131, 5, '海运费用', '5', 'jiayuhua_payment_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:10:29', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (132, 7, '代订费用', '7', 'jiayuhua_payment_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:10:38', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (133, 8, '港口费用', '8', 'jiayuhua_payment_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:10:46', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (134, 0, '工资', '0', 'jiayuhua_manage_fee_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:11:22', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (135, 1, '报销', '1', 'jiayuhua_manage_fee_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:11:29', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (136, 0, '利息', '0', 'jiayuhua_finance_fee_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:11:42', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (137, 1, '手续费', '1', 'jiayuhua_finance_fee_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:11:50', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (138, 2, '其他', '2', 'jiayuhua_finance_fee_type', NULL, 'default', 'N', '0', 'admin', '2024-02-19 08:11:56', '', NULL, NULL);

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
INSERT INTO `sys_dict_type` VALUES (1, '用户性别', 'sys_user_sex', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '用户性别列表');
INSERT INTO `sys_dict_type` VALUES (2, '菜单状态', 'sys_show_hide', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '菜单状态列表');
INSERT INTO `sys_dict_type` VALUES (3, '系统开关', 'sys_normal_disable', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '系统开关列表');
INSERT INTO `sys_dict_type` VALUES (4, '任务状态', 'sys_job_status', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '任务状态列表');
INSERT INTO `sys_dict_type` VALUES (5, '任务分组', 'sys_job_group', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '任务分组列表');
INSERT INTO `sys_dict_type` VALUES (6, '系统是否', 'sys_yes_no', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '系统是否列表');
INSERT INTO `sys_dict_type` VALUES (7, '通知类型', 'sys_notice_type', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '通知类型列表');
INSERT INTO `sys_dict_type` VALUES (8, '通知状态', 'sys_notice_status', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '通知状态列表');
INSERT INTO `sys_dict_type` VALUES (9, '操作类型', 'sys_oper_type', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '操作类型列表');
INSERT INTO `sys_dict_type` VALUES (10, '系统状态', 'sys_common_status', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '登录状态列表');
INSERT INTO `sys_dict_type` VALUES (100, '公司类型', 'jiayuhua_company_type', '0', 'admin', '2024-02-19 07:57:07', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (101, '公司性质', 'jiayuhua_company_nature', '0', 'admin', '2024-02-19 07:57:38', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (102, '执照有效期类型', 'jiayuhua_licence_available_type', '0', 'admin', '2024-02-19 07:58:13', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (103, '公司归属', 'jiayuhua_company_belong', '0', 'admin', '2024-02-19 07:58:40', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (104, '拜访状态', 'jiayuhua_company_visit_status', '0', 'admin', '2024-02-19 07:59:10', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (105, '仓库租赁类型', 'jiayuhua_storage_agreement_type', '0', 'admin', '2024-02-19 07:59:48', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (106, '仓库超期收费类型', 'jiayuhua_storage_over_fee_type', '0', 'admin', '2024-02-19 08:00:22', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (107, '商品操作收费方式', 'jiayuhua_product_action_fee_type', '0', 'admin', '2024-02-19 08:01:01', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (108, '开票状态', 'jiayuhua_bill_status', '0', 'admin', '2024-02-19 08:01:38', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (109, '付款单类型', 'jiayuhua_payment_type', '0', 'admin', '2024-02-19 08:02:10', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (110, '管理费用类型', 'jiayuhua_manage_fee_type', '0', 'admin', '2024-02-19 08:02:35', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (111, '财务费用类型', 'jiayuhua_finance_fee_type', '0', 'admin', '2024-02-19 08:02:59', '', NULL, NULL);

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
INSERT INTO `sys_job` VALUES (1, '系统默认（无参）', 'DEFAULT', 'ryTask.ryNoParams', '0/10 * * * * ?', '3', '1', '1', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_job` VALUES (2, '系统默认（有参）', 'DEFAULT', 'ryTask.ryParams(\'ry\')', '0/15 * * * * ?', '3', '1', '1', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_job` VALUES (3, '系统默认（多参）', 'DEFAULT', 'ryTask.ryMultipleParams(\'ry\', true, 2000L, 316.50D, 100)', '0/20 * * * * ?', '3', '1', '1', 'admin', '2024-02-19 07:55:30', '', NULL, '');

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
) ENGINE = InnoDB AUTO_INCREMENT = 79 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统访问记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------
INSERT INTO `sys_logininfor` VALUES (1, 'admin', '192.168.1.4', '内网IP', 'Chrome 12', 'Windows 10', '1', '验证码错误', '2024-02-19 08:47:41');
INSERT INTO `sys_logininfor` VALUES (2, 'admin', '192.168.1.4', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-02-19 08:47:47');
INSERT INTO `sys_logininfor` VALUES (3, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-02-19 12:12:56');
INSERT INTO `sys_logininfor` VALUES (4, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-01 19:28:44');
INSERT INTO `sys_logininfor` VALUES (5, 'admin', '192.168.1.5', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-01 19:53:06');
INSERT INTO `sys_logininfor` VALUES (6, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-01 20:27:03');
INSERT INTO `sys_logininfor` VALUES (7, 'viviang', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '1', '用户不存在/密码错误', '2024-03-01 21:06:35');
INSERT INTO `sys_logininfor` VALUES (8, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-01 21:06:37');
INSERT INTO `sys_logininfor` VALUES (9, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-02 20:52:48');
INSERT INTO `sys_logininfor` VALUES (10, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-02 21:26:03');
INSERT INTO `sys_logininfor` VALUES (11, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '退出成功', '2024-03-02 22:10:35');
INSERT INTO `sys_logininfor` VALUES (12, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-02 22:11:00');
INSERT INTO `sys_logininfor` VALUES (13, 'admin', '192.168.3.24', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-02 22:11:21');
INSERT INTO `sys_logininfor` VALUES (14, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '退出成功', '2024-03-02 22:31:23');
INSERT INTO `sys_logininfor` VALUES (15, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-02 22:31:30');
INSERT INTO `sys_logininfor` VALUES (16, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-03 18:53:52');
INSERT INTO `sys_logininfor` VALUES (17, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-03 21:48:00');
INSERT INTO `sys_logininfor` VALUES (18, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-05 13:02:07');
INSERT INTO `sys_logininfor` VALUES (19, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-05 14:19:13');
INSERT INTO `sys_logininfor` VALUES (20, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-05 15:04:52');
INSERT INTO `sys_logininfor` VALUES (21, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '退出成功', '2024-03-05 15:20:23');
INSERT INTO `sys_logininfor` VALUES (22, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-05 15:20:35');
INSERT INTO `sys_logininfor` VALUES (23, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-05 15:21:37');
INSERT INTO `sys_logininfor` VALUES (24, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '退出成功', '2024-03-05 15:45:13');
INSERT INTO `sys_logininfor` VALUES (25, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-05 16:54:26');
INSERT INTO `sys_logininfor` VALUES (26, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-05 17:00:59');
INSERT INTO `sys_logininfor` VALUES (27, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-05 17:01:11');
INSERT INTO `sys_logininfor` VALUES (28, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '退出成功', '2024-03-05 17:01:12');
INSERT INTO `sys_logininfor` VALUES (29, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-05 17:01:23');
INSERT INTO `sys_logininfor` VALUES (30, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-05 18:35:02');
INSERT INTO `sys_logininfor` VALUES (31, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-05 20:21:09');
INSERT INTO `sys_logininfor` VALUES (32, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-06 12:10:37');
INSERT INTO `sys_logininfor` VALUES (33, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '退出成功', '2024-03-06 12:23:22');
INSERT INTO `sys_logininfor` VALUES (34, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-06 12:25:07');
INSERT INTO `sys_logininfor` VALUES (35, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-06 12:41:28');
INSERT INTO `sys_logininfor` VALUES (36, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '退出成功', '2024-03-06 12:41:46');
INSERT INTO `sys_logininfor` VALUES (37, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '退出成功', '2024-03-06 12:47:58');
INSERT INTO `sys_logininfor` VALUES (38, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-06 12:47:59');
INSERT INTO `sys_logininfor` VALUES (39, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-06 12:48:01');
INSERT INTO `sys_logininfor` VALUES (40, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-06 12:48:06');
INSERT INTO `sys_logininfor` VALUES (41, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-06 19:19:57');
INSERT INTO `sys_logininfor` VALUES (42, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-06 19:20:08');
INSERT INTO `sys_logininfor` VALUES (43, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-06 19:20:15');
INSERT INTO `sys_logininfor` VALUES (44, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-06 20:26:32');
INSERT INTO `sys_logininfor` VALUES (45, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-06 21:26:59');
INSERT INTO `sys_logininfor` VALUES (46, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '退出成功', '2024-03-06 21:33:57');
INSERT INTO `sys_logininfor` VALUES (47, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-06 21:33:59');
INSERT INTO `sys_logininfor` VALUES (48, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-06 21:35:41');
INSERT INTO `sys_logininfor` VALUES (49, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '退出成功', '2024-03-06 21:36:48');
INSERT INTO `sys_logininfor` VALUES (50, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-06 21:36:50');
INSERT INTO `sys_logininfor` VALUES (51, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-06 21:37:16');
INSERT INTO `sys_logininfor` VALUES (52, 'admin', '192.168.1.4', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-06 21:45:38');
INSERT INTO `sys_logininfor` VALUES (53, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-07 23:13:03');
INSERT INTO `sys_logininfor` VALUES (54, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-07 23:58:54');
INSERT INTO `sys_logininfor` VALUES (55, 'admin', '192.168.1.4', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-08 00:34:11');
INSERT INTO `sys_logininfor` VALUES (56, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-08 01:13:15');
INSERT INTO `sys_logininfor` VALUES (57, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-08 21:51:56');
INSERT INTO `sys_logininfor` VALUES (58, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-09 17:08:08');
INSERT INTO `sys_logininfor` VALUES (59, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-09 20:56:10');
INSERT INTO `sys_logininfor` VALUES (60, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-11 04:14:44');
INSERT INTO `sys_logininfor` VALUES (61, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-11 20:02:47');
INSERT INTO `sys_logininfor` VALUES (62, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-11 20:13:00');
INSERT INTO `sys_logininfor` VALUES (63, 'admin', '192.168.1.5', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-11 20:31:49');
INSERT INTO `sys_logininfor` VALUES (64, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-11 20:50:59');
INSERT INTO `sys_logininfor` VALUES (65, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-12 04:27:21');
INSERT INTO `sys_logininfor` VALUES (66, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-12 06:02:01');
INSERT INTO `sys_logininfor` VALUES (67, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-12 07:22:49');
INSERT INTO `sys_logininfor` VALUES (68, 'admin', '192.168.1.5', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-12 07:34:33');
INSERT INTO `sys_logininfor` VALUES (69, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-12 12:20:39');
INSERT INTO `sys_logininfor` VALUES (70, 'admin', '192.168.1.5', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-12 12:27:57');
INSERT INTO `sys_logininfor` VALUES (71, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-12 15:08:18');
INSERT INTO `sys_logininfor` VALUES (72, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-12 15:08:29');
INSERT INTO `sys_logininfor` VALUES (73, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-12 16:46:43');
INSERT INTO `sys_logininfor` VALUES (74, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-12 20:21:18');
INSERT INTO `sys_logininfor` VALUES (75, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-12 23:24:17');
INSERT INTO `sys_logininfor` VALUES (76, 'admin', '127.0.0.1', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-13 08:19:40');
INSERT INTO `sys_logininfor` VALUES (77, 'admin', '127.0.0.1', '内网IP', 'Chrome 9', 'Mac OS X', '0', '登录成功', '2024-03-13 08:31:06');
INSERT INTO `sys_logininfor` VALUES (78, 'admin', '192.168.1.5', '内网IP', 'Chrome 12', 'Windows 10', '0', '登录成功', '2024-03-13 08:50:05');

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
) ENGINE = InnoDB AUTO_INCREMENT = 1253 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '菜单权限表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, '系统管理', 0, 100, 'system', NULL, '', 1, 0, 'M', '0', '0', '', 'system', 'admin', '2024-02-19 07:55:30', 'admin', '2024-03-01 20:09:16', '系统管理目录');
INSERT INTO `sys_menu` VALUES (2, '系统监控', 0, 101, 'monitor', NULL, '', 1, 0, 'M', '0', '0', '', 'monitor', 'admin', '2024-02-19 07:55:30', 'admin', '2024-03-01 20:09:21', '系统监控目录');
INSERT INTO `sys_menu` VALUES (3, '系统工具', 0, 102, 'tool', NULL, '', 1, 0, 'M', '0', '0', '', 'tool', 'admin', '2024-02-19 07:55:30', 'admin', '2024-03-01 20:09:25', '系统工具目录');
INSERT INTO `sys_menu` VALUES (100, '用户管理', 1, 1, 'user', 'system/user/index', '', 1, 0, 'C', '0', '0', 'system:user:list', 'user', 'admin', '2024-02-19 07:55:30', '', NULL, '用户管理菜单');
INSERT INTO `sys_menu` VALUES (101, '角色管理', 1, 2, 'role', 'system/role/index', '', 1, 0, 'C', '0', '0', 'system:role:list', 'peoples', 'admin', '2024-02-19 07:55:30', '', NULL, '角色管理菜单');
INSERT INTO `sys_menu` VALUES (102, '菜单管理', 1, 3, 'menu', 'system/menu/index', '', 1, 0, 'C', '0', '0', 'system:menu:list', 'tree-table', 'admin', '2024-02-19 07:55:30', '', NULL, '菜单管理菜单');
INSERT INTO `sys_menu` VALUES (103, '部门管理', 1, 4, 'dept', 'system/dept/index', '', 1, 0, 'C', '0', '0', 'system:dept:list', 'tree', 'admin', '2024-02-19 07:55:30', '', NULL, '部门管理菜单');
INSERT INTO `sys_menu` VALUES (104, '岗位管理', 1, 5, 'post', 'system/post/index', '', 1, 0, 'C', '0', '0', 'system:post:list', 'post', 'admin', '2024-02-19 07:55:30', '', NULL, '岗位管理菜单');
INSERT INTO `sys_menu` VALUES (105, '字典管理', 1, 6, 'dict', 'system/dict/index', '', 1, 0, 'C', '0', '0', 'system:dict:list', 'dict', 'admin', '2024-02-19 07:55:30', '', NULL, '字典管理菜单');
INSERT INTO `sys_menu` VALUES (106, '参数设置', 1, 7, 'config', 'system/config/index', '', 1, 0, 'C', '0', '0', 'system:config:list', 'edit', 'admin', '2024-02-19 07:55:30', '', NULL, '参数设置菜单');
INSERT INTO `sys_menu` VALUES (107, '通知公告', 1, 8, 'notice', 'system/notice/index', '', 1, 0, 'C', '0', '0', 'system:notice:list', 'message', 'admin', '2024-02-19 07:55:30', '', NULL, '通知公告菜单');
INSERT INTO `sys_menu` VALUES (108, '日志管理', 1, 9, 'log', '', '', 1, 0, 'M', '0', '0', '', 'log', 'admin', '2024-02-19 07:55:30', '', NULL, '日志管理菜单');
INSERT INTO `sys_menu` VALUES (109, '在线用户', 2, 1, 'online', 'monitor/online/index', '', 1, 0, 'C', '0', '0', 'monitor:online:list', 'online', 'admin', '2024-02-19 07:55:30', '', NULL, '在线用户菜单');
INSERT INTO `sys_menu` VALUES (110, '定时任务', 2, 2, 'job', 'monitor/job/index', '', 1, 0, 'C', '0', '0', 'monitor:job:list', 'job', 'admin', '2024-02-19 07:55:30', '', NULL, '定时任务菜单');
INSERT INTO `sys_menu` VALUES (111, '数据监控', 2, 3, 'druid', 'monitor/druid/index', '', 1, 0, 'C', '0', '0', 'monitor:druid:list', 'druid', 'admin', '2024-02-19 07:55:30', '', NULL, '数据监控菜单');
INSERT INTO `sys_menu` VALUES (112, '服务监控', 2, 4, 'server', 'monitor/server/index', '', 1, 0, 'C', '0', '0', 'monitor:server:list', 'server', 'admin', '2024-02-19 07:55:30', '', NULL, '服务监控菜单');
INSERT INTO `sys_menu` VALUES (113, '缓存监控', 2, 5, 'cache', 'monitor/cache/index', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis', 'admin', '2024-02-19 07:55:30', '', NULL, '缓存监控菜单');
INSERT INTO `sys_menu` VALUES (114, '缓存列表', 2, 6, 'cacheList', 'monitor/cache/list', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis-list', 'admin', '2024-02-19 07:55:30', '', NULL, '缓存列表菜单');
INSERT INTO `sys_menu` VALUES (115, '表单构建', 3, 1, 'build', 'tool/build/index', '', 1, 0, 'C', '0', '0', 'tool:build:list', 'build', 'admin', '2024-02-19 07:55:30', '', NULL, '表单构建菜单');
INSERT INTO `sys_menu` VALUES (116, '代码生成', 3, 2, 'gen', 'tool/gen/index', '', 1, 0, 'C', '0', '0', 'tool:gen:list', 'code', 'admin', '2024-02-19 07:55:30', '', NULL, '代码生成菜单');
INSERT INTO `sys_menu` VALUES (117, '系统接口', 3, 3, 'swagger', 'tool/swagger/index', '', 1, 0, 'C', '0', '0', 'tool:swagger:list', 'swagger', 'admin', '2024-02-19 07:55:30', '', NULL, '系统接口菜单');
INSERT INTO `sys_menu` VALUES (500, '操作日志', 108, 1, 'operlog', 'monitor/operlog/index', '', 1, 0, 'C', '0', '0', 'monitor:operlog:list', 'form', 'admin', '2024-02-19 07:55:30', '', NULL, '操作日志菜单');
INSERT INTO `sys_menu` VALUES (501, '登录日志', 108, 2, 'logininfor', 'monitor/logininfor/index', '', 1, 0, 'C', '0', '0', 'monitor:logininfor:list', 'logininfor', 'admin', '2024-02-19 07:55:30', '', NULL, '登录日志菜单');
INSERT INTO `sys_menu` VALUES (1000, '用户查询', 100, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:user:query', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1001, '用户新增', 100, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:user:add', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1002, '用户修改', 100, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:user:edit', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1003, '用户删除', 100, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:user:remove', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1004, '用户导出', 100, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:user:export', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1005, '用户导入', 100, 6, '', '', '', 1, 0, 'F', '0', '0', 'system:user:import', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1006, '重置密码', 100, 7, '', '', '', 1, 0, 'F', '0', '0', 'system:user:resetPwd', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1007, '角色查询', 101, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:role:query', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1008, '角色新增', 101, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:role:add', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1009, '角色修改', 101, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:role:edit', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1010, '角色删除', 101, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:role:remove', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1011, '角色导出', 101, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:role:export', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1012, '菜单查询', 102, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:query', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1013, '菜单新增', 102, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:add', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1014, '菜单修改', 102, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:edit', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1015, '菜单删除', 102, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:remove', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1016, '部门查询', 103, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:query', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1017, '部门新增', 103, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:add', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1018, '部门修改', 103, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:edit', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1019, '部门删除', 103, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:remove', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1020, '岗位查询', 104, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:post:query', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1021, '岗位新增', 104, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:post:add', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1022, '岗位修改', 104, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:post:edit', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1023, '岗位删除', 104, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:post:remove', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1024, '岗位导出', 104, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:post:export', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1025, '字典查询', 105, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:query', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1026, '字典新增', 105, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:add', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1027, '字典修改', 105, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:edit', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1028, '字典删除', 105, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:remove', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1029, '字典导出', 105, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:export', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1030, '参数查询', 106, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:query', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1031, '参数新增', 106, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:add', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1032, '参数修改', 106, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1033, '参数删除', 106, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:remove', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1034, '参数导出', 106, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:export', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1035, '公告查询', 107, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:query', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1036, '公告新增', 107, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:add', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1037, '公告修改', 107, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:edit', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1038, '公告删除', 107, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:remove', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1039, '操作查询', 500, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:query', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1040, '操作删除', 500, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:remove', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1041, '日志导出', 500, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:export', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1042, '登录查询', 501, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:query', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1043, '登录删除', 501, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:remove', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1044, '日志导出', 501, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:export', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1045, '账户解锁', 501, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:unlock', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1046, '在线查询', 109, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:query', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1047, '批量强退', 109, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:batchLogout', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1048, '单条强退', 109, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:forceLogout', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1049, '任务查询', 110, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:query', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1050, '任务新增', 110, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:add', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1051, '任务修改', 110, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:edit', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1052, '任务删除', 110, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:remove', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1053, '状态修改', 110, 5, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:changeStatus', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1054, '任务导出', 110, 6, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:export', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1055, '生成查询', 116, 1, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:query', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1056, '生成修改', 116, 2, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:edit', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1057, '生成删除', 116, 3, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:remove', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1058, '导入代码', 116, 4, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:import', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1059, '预览代码', 116, 5, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:preview', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1060, '生成代码', 116, 6, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:code', '#', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1061, '基础信息', 0, 0, 'basic', NULL, NULL, 1, 0, 'M', '0', '0', '', 'build', 'admin', '2024-03-01 20:09:10', 'admin', '2024-03-05 18:47:31', '');
INSERT INTO `sys_menu` VALUES (1062, '采购', 0, 1, 'purchase', NULL, NULL, 1, 0, 'M', '0', '0', '', 'shopping', 'admin', '2024-03-01 20:09:42', 'admin', '2024-03-05 18:51:20', '');
INSERT INTO `sys_menu` VALUES (1063, '仓储', 0, 2, 'storage', NULL, NULL, 1, 0, 'M', '0', '0', '', 'redis', 'admin', '2024-03-01 20:09:57', 'admin', '2024-03-05 18:52:10', '');
INSERT INTO `sys_menu` VALUES (1064, '运输管理', 0, 3, 'transport', NULL, NULL, 1, 0, 'M', '0', '0', '', 'nested', 'admin', '2024-03-01 20:10:11', 'admin', '2024-03-05 19:05:55', '');
INSERT INTO `sys_menu` VALUES (1065, '销售', 0, 4, 'sales', NULL, NULL, 1, 0, 'M', '0', '0', '', 'chart', 'admin', '2024-03-01 20:10:21', 'admin', '2024-03-05 18:53:43', '');
INSERT INTO `sys_menu` VALUES (1066, '财务', 0, 5, 'finance', NULL, NULL, 1, 0, 'M', '0', '0', '', 'monitor', 'admin', '2024-03-01 20:10:31', 'admin', '2024-03-05 18:54:27', '');
INSERT INTO `sys_menu` VALUES (1067, '账户流水', 1066, 6, 'account_detail', 'business/account_detail/index', NULL, 1, 0, 'C', '0', '0', 'business:account_detail:list', '#', 'admin', '2024-03-01 20:24:49', 'admin', '2024-03-08 01:08:11', '账户明细菜单');
INSERT INTO `sys_menu` VALUES (1068, '账户明细查询', 1067, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:account_detail:query', '#', 'admin', '2024-03-01 20:24:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1069, '账户明细新增', 1067, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:account_detail:add', '#', 'admin', '2024-03-01 20:24:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1070, '账户明细修改', 1067, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:account_detail:edit', '#', 'admin', '2024-03-01 20:24:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1071, '账户明细删除', 1067, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:account_detail:remove', '#', 'admin', '2024-03-01 20:24:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1072, '账户明细导出', 1067, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:account_detail:export', '#', 'admin', '2024-03-01 20:24:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1079, '融资协议', 1062, 4, 'finance_agreement', 'business/finance_agreement/index', NULL, 1, 0, 'C', '0', '0', 'business:finance_agreement:list', '#', 'admin', '2024-03-01 20:25:09', 'admin', '2024-03-08 01:05:15', '融资协议菜单');
INSERT INTO `sys_menu` VALUES (1080, '融资协议查询', 1079, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:finance_agreement:query', '#', 'admin', '2024-03-01 20:25:09', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1081, '融资协议新增', 1079, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:finance_agreement:add', '#', 'admin', '2024-03-01 20:25:09', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1082, '融资协议修改', 1079, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:finance_agreement:edit', '#', 'admin', '2024-03-01 20:25:09', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1083, '融资协议删除', 1079, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:finance_agreement:remove', '#', 'admin', '2024-03-01 20:25:09', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1084, '融资协议导出', 1079, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:finance_agreement:export', '#', 'admin', '2024-03-01 20:25:09', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1085, '财务费用', 1066, 5, 'finance_fee', 'business/finance_fee/index', NULL, 1, 0, 'C', '0', '0', 'business:finance_fee:list', '#', 'admin', '2024-03-01 20:25:18', 'admin', '2024-03-08 01:07:58', '财务费用菜单');
INSERT INTO `sys_menu` VALUES (1086, '财务费用查询', 1085, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:finance_fee:query', '#', 'admin', '2024-03-01 20:25:18', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1087, '财务费用新增', 1085, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:finance_fee:add', '#', 'admin', '2024-03-01 20:25:18', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1088, '财务费用修改', 1085, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:finance_fee:edit', '#', 'admin', '2024-03-01 20:25:18', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1089, '财务费用删除', 1085, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:finance_fee:remove', '#', 'admin', '2024-03-01 20:25:18', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1090, '财务费用导出', 1085, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:finance_fee:export', '#', 'admin', '2024-03-01 20:25:18', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1091, '管理费用', 1066, 4, 'manage_fee', 'business/manage_fee/index', NULL, 1, 0, 'C', '0', '0', 'business:manage_fee:list', '#', 'admin', '2024-03-01 20:25:27', 'admin', '2024-03-08 01:07:53', '管理费用菜单');
INSERT INTO `sys_menu` VALUES (1092, '管理费用查询', 1091, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:manage_fee:query', '#', 'admin', '2024-03-01 20:25:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1093, '管理费用新增', 1091, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:manage_fee:add', '#', 'admin', '2024-03-01 20:25:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1094, '管理费用修改', 1091, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:manage_fee:edit', '#', 'admin', '2024-03-01 20:25:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1095, '管理费用删除', 1091, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:manage_fee:remove', '#', 'admin', '2024-03-01 20:25:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1096, '管理费用导出', 1091, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:manage_fee:export', '#', 'admin', '2024-03-01 20:25:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1097, '付款单', 1066, 2, 'payment_bill', 'business/payment_bill/index', NULL, 1, 0, 'C', '0', '0', 'business:payment_bill:list', '#', 'admin', '2024-03-01 20:25:36', 'admin', '2024-03-08 01:07:37', '付款单菜单');
INSERT INTO `sys_menu` VALUES (1098, '付款单查询', 1097, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:payment_bill:query', '#', 'admin', '2024-03-01 20:25:36', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1099, '付款单新增', 1097, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:payment_bill:add', '#', 'admin', '2024-03-01 20:25:36', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1100, '付款单修改', 1097, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:payment_bill:edit', '#', 'admin', '2024-03-01 20:25:36', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1101, '付款单删除', 1097, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:payment_bill:remove', '#', 'admin', '2024-03-01 20:25:36', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1102, '付款单导出', 1097, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:payment_bill:export', '#', 'admin', '2024-03-01 20:25:36', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1103, '商品', 1061, 1, 'product', 'business/product/index', NULL, 1, 0, 'C', '0', '0', 'business:product:list', 'table', 'admin', '2024-03-01 20:25:46', 'admin', '2024-03-05 18:50:22', '商品菜单');
INSERT INTO `sys_menu` VALUES (1104, '商品查询', 1103, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:product:query', '#', 'admin', '2024-03-01 20:25:46', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1105, '商品新增', 1103, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:product:add', '#', 'admin', '2024-03-01 20:25:46', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1106, '商品修改', 1103, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:product:edit', '#', 'admin', '2024-03-01 20:25:46', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1107, '商品删除', 1103, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:product:remove', '#', 'admin', '2024-03-01 20:25:46', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1108, '商品导出', 1103, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:product:export', '#', 'admin', '2024-03-01 20:25:46', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1109, '我司收款账户', 1066, 1, 'receive_account', 'business/receive_account/index', NULL, 1, 0, 'C', '0', '0', 'business:receive_account:list', '#', 'admin', '2024-03-01 20:25:55', '', NULL, '我司收款账户菜单');
INSERT INTO `sys_menu` VALUES (1110, '我司收款账户查询', 1109, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:receive_account:query', '#', 'admin', '2024-03-01 20:25:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1111, '我司收款账户新增', 1109, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:receive_account:add', '#', 'admin', '2024-03-01 20:25:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1112, '我司收款账户修改', 1109, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:receive_account:edit', '#', 'admin', '2024-03-01 20:25:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1113, '我司收款账户删除', 1109, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:receive_account:remove', '#', 'admin', '2024-03-01 20:25:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1114, '我司收款账户导出', 1109, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:receive_account:export', '#', 'admin', '2024-03-01 20:25:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1115, '收款单', 1066, 3, 'receive_bill', 'business/receive_bill/index', NULL, 1, 0, 'C', '0', '0', 'business:receive_bill:list', '#', 'admin', '2024-03-01 20:26:06', 'admin', '2024-03-08 01:07:43', '收款单菜单');
INSERT INTO `sys_menu` VALUES (1116, '收款单查询', 1115, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:receive_bill:query', '#', 'admin', '2024-03-01 20:26:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1117, '收款单新增', 1115, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:receive_bill:add', '#', 'admin', '2024-03-01 20:26:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1118, '收款单修改', 1115, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:receive_bill:edit', '#', 'admin', '2024-03-01 20:26:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1119, '收款单删除', 1115, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:receive_bill:remove', '#', 'admin', '2024-03-01 20:26:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1120, '收款单导出', 1115, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:receive_bill:export', '#', 'admin', '2024-03-01 20:26:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1121, '销售区域', 1061, 1, 'sales_area', 'business/sales_area/index', NULL, 1, 0, 'C', '0', '0', 'business:sales_area:list', 'checkbox', 'admin', '2024-03-01 20:26:13', 'admin', '2024-03-05 18:50:57', '销售区域菜单');
INSERT INTO `sys_menu` VALUES (1122, '销售区域查询', 1121, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sales_area:query', '#', 'admin', '2024-03-01 20:26:13', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1123, '销售区域新增', 1121, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sales_area:add', '#', 'admin', '2024-03-01 20:26:13', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1124, '销售区域修改', 1121, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sales_area:edit', '#', 'admin', '2024-03-01 20:26:13', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1125, '销售区域删除', 1121, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sales_area:remove', '#', 'admin', '2024-03-01 20:26:13', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1126, '销售区域导出', 1121, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sales_area:export', '#', 'admin', '2024-03-01 20:26:13', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1127, '仓储协议', 1063, 2, 'storage_agreement', 'business/storage_agreement/index', NULL, 1, 0, 'C', '0', '0', 'business:storage_agreement:list', '#', 'admin', '2024-03-01 20:26:21', 'admin', '2024-03-08 01:05:30', '仓储协议菜单');
INSERT INTO `sys_menu` VALUES (1128, '仓储协议查询', 1127, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:storage_agreement:query', '#', 'admin', '2024-03-01 20:26:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1129, '仓储协议新增', 1127, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:storage_agreement:add', '#', 'admin', '2024-03-01 20:26:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1130, '仓储协议修改', 1127, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:storage_agreement:edit', '#', 'admin', '2024-03-01 20:26:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1131, '仓储协议删除', 1127, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:storage_agreement:remove', '#', 'admin', '2024-03-01 20:26:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1132, '仓储协议导出', 1127, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:storage_agreement:export', '#', 'admin', '2024-03-01 20:26:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1139, '销售客户', 1065, 2, 'sales_customer', 'business/sales_customer/index', NULL, 1, 0, 'C', '0', '0', 'business:company:list', '#', 'admin', '2024-03-06 21:14:49', 'admin', '2024-03-08 01:07:25', '销售客户菜单');
INSERT INTO `sys_menu` VALUES (1140, '销售客户查询', 1139, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:query', '#', 'admin', '2024-03-06 21:14:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1141, '销售客户新增', 1139, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:add', '#', 'admin', '2024-03-06 21:14:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1142, '销售客户修改', 1139, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:edit', '#', 'admin', '2024-03-06 21:14:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1143, '销售客户删除', 1139, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:remove', '#', 'admin', '2024-03-06 21:14:50', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1144, '销售客户导出', 1139, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:export', '#', 'admin', '2024-03-06 21:14:50', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1145, '出库单', 1063, 4, 'outbound_order', 'business/outbound_order/index', NULL, 1, 0, 'C', '0', '0', 'business:outbound_order:list', '#', 'admin', '2024-03-08 00:07:19', 'admin', '2024-03-08 01:05:40', '出库单菜单');
INSERT INTO `sys_menu` VALUES (1146, '出库单查询', 1145, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:outbound_order:query', '#', 'admin', '2024-03-08 00:07:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1147, '出库单新增', 1145, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:outbound_order:add', '#', 'admin', '2024-03-08 00:07:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1148, '出库单修改', 1145, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:outbound_order:edit', '#', 'admin', '2024-03-08 00:07:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1149, '出库单删除', 1145, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:outbound_order:remove', '#', 'admin', '2024-03-08 00:07:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1150, '出库单导出', 1145, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:outbound_order:export', '#', 'admin', '2024-03-08 00:07:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1151, '集装箱异常', 1064, 5, 'container_exception', 'business/container_exception/index', NULL, 1, 0, 'C', '0', '0', 'business:container_exception:list', '#', 'admin', '2024-03-08 00:07:23', 'admin', '2024-03-12 06:16:32', '集装箱异常菜单');
INSERT INTO `sys_menu` VALUES (1152, '集装箱异常查询', 1151, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:container_exception:query', '#', 'admin', '2024-03-08 00:07:23', 'admin', '2024-03-12 06:16:40', '');
INSERT INTO `sys_menu` VALUES (1153, '集装箱异常新增', 1151, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:container_exception:add', '#', 'admin', '2024-03-08 00:07:23', 'admin', '2024-03-12 06:16:45', '');
INSERT INTO `sys_menu` VALUES (1154, '集装箱异常修改', 1151, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:container_exception:edit', '#', 'admin', '2024-03-08 00:07:23', 'admin', '2024-03-12 06:16:50', '');
INSERT INTO `sys_menu` VALUES (1155, '集装箱异常删除', 1151, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:container_exception:remove', '#', 'admin', '2024-03-08 00:07:23', 'admin', '2024-03-12 06:16:56', '');
INSERT INTO `sys_menu` VALUES (1156, '集装箱异常导出', 1151, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:container_exception:export', '#', 'admin', '2024-03-08 00:07:23', 'admin', '2024-03-12 06:17:01', '');
INSERT INTO `sys_menu` VALUES (1157, '集装箱', 1064, 2, 'container', 'business/container/index', NULL, 1, 0, 'C', '0', '0', 'business:container:list', '#', 'admin', '2024-03-08 00:07:33', 'admin', '2024-03-12 06:15:46', '集装箱菜单');
INSERT INTO `sys_menu` VALUES (1158, '集装箱查询', 1157, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:container:query', '#', 'admin', '2024-03-08 00:07:33', 'admin', '2024-03-12 06:15:54', '');
INSERT INTO `sys_menu` VALUES (1159, '集装箱新增', 1157, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:container:add', '#', 'admin', '2024-03-08 00:07:34', 'admin', '2024-03-12 06:15:59', '');
INSERT INTO `sys_menu` VALUES (1160, '集装箱修改', 1157, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:container:edit', '#', 'admin', '2024-03-08 00:07:34', 'admin', '2024-03-12 06:16:04', '');
INSERT INTO `sys_menu` VALUES (1161, '集装箱删除', 1157, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:container:remove', '#', 'admin', '2024-03-08 00:07:34', 'admin', '2024-03-12 06:16:10', '');
INSERT INTO `sys_menu` VALUES (1162, '集装箱导出', 1157, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:container:export', '#', 'admin', '2024-03-08 00:07:34', 'admin', '2024-03-12 06:16:16', '');
INSERT INTO `sys_menu` VALUES (1163, '磅单', 1064, 4, 'pound', 'business/pound/index', NULL, 1, 0, 'C', '0', '0', 'business:pound:list', '#', 'admin', '2024-03-08 00:07:45', 'admin', '2024-03-08 01:06:21', '磅单菜单');
INSERT INTO `sys_menu` VALUES (1164, '磅单查询', 1163, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:pound:query', '#', 'admin', '2024-03-08 00:07:45', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1165, '磅单新增', 1163, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:pound:add', '#', 'admin', '2024-03-08 00:07:45', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1166, '磅单修改', 1163, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:pound:edit', '#', 'admin', '2024-03-08 00:07:45', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1167, '磅单删除', 1163, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:pound:remove', '#', 'admin', '2024-03-08 00:07:45', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1168, '磅单导出', 1163, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:pound:export', '#', 'admin', '2024-03-08 00:07:45', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1169, '采购单', 1062, 1, 'purchase_order', 'business/purchase_order/index', NULL, 1, 0, 'C', '0', '0', 'business:purchase_order:list', '#', 'admin', '2024-03-08 00:07:55', '', NULL, '采购单菜单');
INSERT INTO `sys_menu` VALUES (1170, '采购单查询', 1169, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:purchase_order:query', '#', 'admin', '2024-03-08 00:07:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1171, '采购单新增', 1169, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:purchase_order:add', '#', 'admin', '2024-03-08 00:07:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1172, '采购单修改', 1169, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:purchase_order:edit', '#', 'admin', '2024-03-08 00:07:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1173, '采购单删除', 1169, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:purchase_order:remove', '#', 'admin', '2024-03-08 00:07:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1174, '采购单导出', 1169, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:purchase_order:export', '#', 'admin', '2024-03-08 00:07:55', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1175, '质量', 1064, 3, 'quality', 'business/quality/index', NULL, 1, 0, 'C', '0', '0', 'business:quality:list', '#', 'admin', '2024-03-08 00:08:03', 'admin', '2024-03-08 01:06:16', '质量菜单');
INSERT INTO `sys_menu` VALUES (1176, '质量查询', 1175, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:quality:query', '#', 'admin', '2024-03-08 00:08:03', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1177, '质量新增', 1175, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:quality:add', '#', 'admin', '2024-03-08 00:08:03', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1178, '质量修改', 1175, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:quality:edit', '#', 'admin', '2024-03-08 00:08:03', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1179, '质量删除', 1175, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:quality:remove', '#', 'admin', '2024-03-08 00:08:03', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1180, '质量导出', 1175, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:quality:export', '#', 'admin', '2024-03-08 00:08:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1181, '销售订单', 1065, 1, 'sales_order', 'business/sales_order/index', NULL, 1, 0, 'C', '0', '0', 'business:sales_order:list', '#', 'admin', '2024-03-08 00:08:13', '', NULL, '销售订单菜单');
INSERT INTO `sys_menu` VALUES (1182, '销售订单查询', 1181, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sales_order:query', '#', 'admin', '2024-03-08 00:08:13', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1183, '销售订单新增', 1181, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sales_order:add', '#', 'admin', '2024-03-08 00:08:13', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1184, '销售订单修改', 1181, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sales_order:edit', '#', 'admin', '2024-03-08 00:08:13', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1185, '销售订单删除', 1181, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sales_order:remove', '#', 'admin', '2024-03-08 00:08:13', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1186, '销售订单导出', 1181, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:sales_order:export', '#', 'admin', '2024-03-08 00:08:13', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1187, '入库单', 1063, 3, 'storage_order', 'business/storage_order/index', NULL, 1, 0, 'C', '0', '0', 'business:storage_order:list', '#', 'admin', '2024-03-08 00:08:21', 'admin', '2024-03-08 01:05:35', '入库单菜单');
INSERT INTO `sys_menu` VALUES (1188, '入库单查询', 1187, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:storage_order:query', '#', 'admin', '2024-03-08 00:08:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1189, '入库单新增', 1187, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:storage_order:add', '#', 'admin', '2024-03-08 00:08:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1190, '入库单修改', 1187, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:storage_order:edit', '#', 'admin', '2024-03-08 00:08:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1191, '入库单删除', 1187, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:storage_order:remove', '#', 'admin', '2024-03-08 00:08:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1192, '入库单导出', 1187, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:storage_order:export', '#', 'admin', '2024-03-08 00:08:21', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1193, '运输', 1064, 1, 'transport', 'business/transport/index', NULL, 1, 0, 'C', '0', '0', 'business:transport:list', '#', 'admin', '2024-03-08 00:08:30', '', NULL, '运输菜单');
INSERT INTO `sys_menu` VALUES (1194, '运输查询', 1193, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:transport:query', '#', 'admin', '2024-03-08 00:08:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1195, '运输新增', 1193, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:transport:add', '#', 'admin', '2024-03-08 00:08:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1196, '运输修改', 1193, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:transport:edit', '#', 'admin', '2024-03-08 00:08:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1197, '运输删除', 1193, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:transport:remove', '#', 'admin', '2024-03-08 00:08:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1198, '运输导出', 1193, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:transport:export', '#', 'admin', '2024-03-08 00:08:30', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1199, '供应商', 1062, 2, 'supplier', 'business/supplier/index', NULL, 1, 0, 'C', '0', '0', 'business:company:list', '#', 'admin', '2024-03-08 01:00:01', 'admin', '2024-03-08 01:08:48', '供应商菜单');
INSERT INTO `sys_menu` VALUES (1200, '供应商查询', 1199, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:query', '#', 'admin', '2024-03-08 01:00:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1201, '供应商新增', 1199, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:add', '#', 'admin', '2024-03-08 01:00:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1202, '供应商修改', 1199, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:edit', '#', 'admin', '2024-03-08 01:00:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1203, '供应商删除', 1199, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:remove', '#', 'admin', '2024-03-08 01:00:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1204, '供应商导出', 1199, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:export', '#', 'admin', '2024-03-08 01:00:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1205, '融资单位', 1062, 3, 'finance_company', 'business/finance_company/index', NULL, 1, 0, 'C', '0', '0', 'business:company:list', '#', 'admin', '2024-03-08 01:00:06', 'admin', '2024-03-08 01:12:19', '融资单位菜单');
INSERT INTO `sys_menu` VALUES (1206, '融资单位查询', 1205, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:query', '#', 'admin', '2024-03-08 01:00:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1207, '融资单位新增', 1205, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:add', '#', 'admin', '2024-03-08 01:00:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1208, '融资单位修改', 1205, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:edit', '#', 'admin', '2024-03-08 01:00:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1209, '融资单位删除', 1205, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:remove', '#', 'admin', '2024-03-08 01:00:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1210, '融资单位导出', 1205, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:export', '#', 'admin', '2024-03-08 01:00:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1211, '车队', 1064, 6, 'fleet', 'business/fleet/index', NULL, 1, 0, 'C', '0', '0', 'business:company:list', '#', 'admin', '2024-03-08 01:00:33', 'admin', '2024-03-08 01:10:18', '车队菜单');
INSERT INTO `sys_menu` VALUES (1212, '车队查询', 1211, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:query', '#', 'admin', '2024-03-08 01:00:33', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1213, '车队新增', 1211, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:add', '#', 'admin', '2024-03-08 01:00:33', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1214, '车队修改', 1211, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:edit', '#', 'admin', '2024-03-08 01:00:33', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1215, '车队删除', 1211, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:remove', '#', 'admin', '2024-03-08 01:00:33', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1216, '车队导出', 1211, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:export', '#', 'admin', '2024-03-08 01:00:33', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1217, '船务公司', 1064, 7, 'ship_company', 'business/ship_company/index', NULL, 1, 0, 'C', '0', '0', 'business:company:list', '#', 'admin', '2024-03-08 01:00:56', 'admin', '2024-03-08 01:10:30', '船务公司菜单');
INSERT INTO `sys_menu` VALUES (1218, '船务公司查询', 1217, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:query', '#', 'admin', '2024-03-08 01:00:56', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1219, '船务公司新增', 1217, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:add', '#', 'admin', '2024-03-08 01:00:56', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1220, '船务公司修改', 1217, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:edit', '#', 'admin', '2024-03-08 01:00:56', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1221, '船务公司删除', 1217, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:remove', '#', 'admin', '2024-03-08 01:00:56', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1222, '船务公司导出', 1217, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:export', '#', 'admin', '2024-03-08 01:00:56', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1223, '代理公司', 1064, 8, 'proxy_company', 'business/proxy_company/index', NULL, 1, 0, 'C', '0', '0', 'business:company:list', '#', 'admin', '2024-03-08 01:01:31', 'admin', '2024-03-08 01:14:07', '代理公司菜单');
INSERT INTO `sys_menu` VALUES (1224, '代理公司查询', 1223, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:query', '#', 'admin', '2024-03-08 01:01:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1225, '代理公司新增', 1223, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:add', '#', 'admin', '2024-03-08 01:01:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1226, '代理公司修改', 1223, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:edit', '#', 'admin', '2024-03-08 01:01:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1227, '代理公司删除', 1223, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:remove', '#', 'admin', '2024-03-08 01:01:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1228, '代理公司导出', 1223, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:export', '#', 'admin', '2024-03-08 01:01:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1229, '衡重公司', 1064, 9, 'weight_company', 'business/weight_company/index', NULL, 1, 0, 'C', '0', '0', 'business:company:list', '#', 'admin', '2024-03-08 01:01:54', 'admin', '2024-03-08 01:10:55', '衡重公司菜单');
INSERT INTO `sys_menu` VALUES (1230, '衡重公司查询', 1229, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:query', '#', 'admin', '2024-03-08 01:01:54', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1231, '衡重公司新增', 1229, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:add', '#', 'admin', '2024-03-08 01:01:54', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1232, '衡重公司修改', 1229, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:edit', '#', 'admin', '2024-03-08 01:01:54', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1233, '衡重公司删除', 1229, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:remove', '#', 'admin', '2024-03-08 01:01:54', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1234, '衡重公司导出', 1229, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:export', '#', 'admin', '2024-03-08 01:01:54', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1235, '保险公司', 1064, 10, 'policy_company', 'business/policy_company/index', NULL, 1, 0, 'C', '0', '0', 'business:company:list', '#', 'admin', '2024-03-08 01:02:27', 'admin', '2024-03-08 01:11:07', '保险公司菜单');
INSERT INTO `sys_menu` VALUES (1236, '保险公司查询', 1235, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:query', '#', 'admin', '2024-03-08 01:02:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1237, '保险公司新增', 1235, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:add', '#', 'admin', '2024-03-08 01:02:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1238, '保险公司修改', 1235, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:edit', '#', 'admin', '2024-03-08 01:02:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1239, '保险公司删除', 1235, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:remove', '#', 'admin', '2024-03-08 01:02:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1240, '保险公司导出', 1235, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:export', '#', 'admin', '2024-03-08 01:02:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1241, '港口', 1064, 11, 'port', 'business/port/index', NULL, 1, 0, 'C', '0', '0', 'business:company:list', '#', 'admin', '2024-03-08 01:02:51', 'admin', '2024-03-08 01:11:24', '港口菜单');
INSERT INTO `sys_menu` VALUES (1242, '港口查询', 1241, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:query', '#', 'admin', '2024-03-08 01:02:51', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1243, '港口新增', 1241, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:add', '#', 'admin', '2024-03-08 01:02:51', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1244, '港口修改', 1241, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:edit', '#', 'admin', '2024-03-08 01:02:51', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1245, '港口删除', 1241, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:remove', '#', 'admin', '2024-03-08 01:02:51', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1246, '港口导出', 1241, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:export', '#', 'admin', '2024-03-08 01:02:51', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1247, '仓储公司', 1063, 1, 'storage_company', 'business/storage_company/index', NULL, 1, 0, 'C', '0', '0', 'business:company:list', '#', 'admin', '2024-03-08 01:03:17', 'admin', '2024-03-08 01:10:05', '仓储公司菜单');
INSERT INTO `sys_menu` VALUES (1248, '仓储公司查询', 1247, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:query', '#', 'admin', '2024-03-08 01:03:17', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1249, '仓储公司新增', 1247, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:add', '#', 'admin', '2024-03-08 01:03:17', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1250, '仓储公司修改', 1247, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:edit', '#', 'admin', '2024-03-08 01:03:17', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1251, '仓储公司删除', 1247, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:remove', '#', 'admin', '2024-03-08 01:03:17', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1252, '仓储公司导出', 1247, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'business:company:export', '#', 'admin', '2024-03-08 01:03:17', '', NULL, '');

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
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '通知公告表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_notice
-- ----------------------------
INSERT INTO `sys_notice` VALUES (1, '温馨提醒：2018-07-01 逐火之蛾新版本发布啦', '2', 0xE696B0E78988E69CACE58685E5AEB9, '0', 'admin', '2024-02-19 07:55:30', '', NULL, '管理员');
INSERT INTO `sys_notice` VALUES (2, '维护通知：2018-07-01 逐火之蛾系统凌晨维护', '1', 0xE7BBB4E68AA4E58685E5AEB9, '0', 'admin', '2024-02-19 07:55:30', '', NULL, '管理员');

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
) ENGINE = InnoDB AUTO_INCREMENT = 337 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '操作日志记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------
INSERT INTO `sys_oper_log` VALUES (100, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_company,jiayuhua_visit,jiayuhua_account_detail,jiayuhua_storage_agreement,jiayuhua_sale_area,jiayuhua_receive_account,jiayuhua_finance_fee,jiayuhua_receive_bill,jiayuhua_payment_bill,jiayuhua_manage_fee,jiayuhua_finance_agreement,jiayuhua_product\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 07:56:06', 446);
INSERT INTO `sys_oper_log` VALUES (101, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"公司类型\",\"dictType\":\"jiayuhua_company_type\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 07:57:07', 9);
INSERT INTO `sys_oper_log` VALUES (102, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"公司性质\",\"dictType\":\"jiayuhua_company_nature\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 07:57:38', 6);
INSERT INTO `sys_oper_log` VALUES (103, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"执照有效期类型\",\"dictType\":\"jiayuhua_licence_available_type\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 07:58:13', 8);
INSERT INTO `sys_oper_log` VALUES (104, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"公司归属\",\"dictType\":\"jiayuhua_company_belong\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 07:58:40', 6);
INSERT INTO `sys_oper_log` VALUES (105, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"拜访状态\",\"dictType\":\"jiayuhua_company_visit_status\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 07:59:10', 6);
INSERT INTO `sys_oper_log` VALUES (106, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"仓库租赁类型\",\"dictType\":\"jiayuhua_storage_agreement_type\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 07:59:48', 7);
INSERT INTO `sys_oper_log` VALUES (107, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"仓库超期收费类型\",\"dictType\":\"jiayuhua_storage_over_fee_type\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:00:22', 9);
INSERT INTO `sys_oper_log` VALUES (108, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"商品操作收费方式\",\"dictType\":\"jiayuhua_product_action_fee_type\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:01:01', 9);
INSERT INTO `sys_oper_log` VALUES (109, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"开票状态\",\"dictType\":\"jiayuhua_bill_status\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:01:38', 7);
INSERT INTO `sys_oper_log` VALUES (110, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"付款单类型\",\"dictType\":\"jiayuhua_payment_type\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:02:10', 8);
INSERT INTO `sys_oper_log` VALUES (111, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"管理费用类型\",\"dictType\":\"jiayuhua_manage_fee_type\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:02:35', 7);
INSERT INTO `sys_oper_log` VALUES (112, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"财务费用类型\",\"dictType\":\"jiayuhua_finance_fee_type\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:02:59', 7);
INSERT INTO `sys_oper_log` VALUES (113, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"供应商\",\"dictSort\":0,\"dictType\":\"jiayuhua_company_type\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:04:18', 6);
INSERT INTO `sys_oper_log` VALUES (114, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"融资单位\",\"dictSort\":1,\"dictType\":\"jiayuhua_company_type\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:04:27', 5);
INSERT INTO `sys_oper_log` VALUES (115, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"车队\",\"dictSort\":2,\"dictType\":\"jiayuhua_company_type\",\"dictValue\":\"2\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:04:35', 6);
INSERT INTO `sys_oper_log` VALUES (116, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"船务公司\",\"dictSort\":3,\"dictType\":\"jiayuhua_company_type\",\"dictValue\":\"3\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:04:45', 5);
INSERT INTO `sys_oper_log` VALUES (117, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"订舱代理公司\",\"dictSort\":4,\"dictType\":\"jiayuhua_company_type\",\"dictValue\":\"4\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:04:54', 6);
INSERT INTO `sys_oper_log` VALUES (118, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"衡重公司\",\"dictSort\":5,\"dictType\":\"jiayuhua_company_type\",\"dictValue\":\"5\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:05:02', 6);
INSERT INTO `sys_oper_log` VALUES (119, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"仓储公司\",\"dictSort\":6,\"dictType\":\"jiayuhua_company_type\",\"dictValue\":\"6\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:05:10', 8);
INSERT INTO `sys_oper_log` VALUES (120, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"保险公司\",\"dictSort\":7,\"dictType\":\"jiayuhua_company_type\",\"dictValue\":\"7\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:05:18', 6);
INSERT INTO `sys_oper_log` VALUES (121, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"港口\",\"dictSort\":8,\"dictType\":\"jiayuhua_company_type\",\"dictValue\":\"8\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:05:40', 5);
INSERT INTO `sys_oper_log` VALUES (122, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"民办\",\"dictSort\":0,\"dictType\":\"jiayuhua_company_nature\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:06:00', 4);
INSERT INTO `sys_oper_log` VALUES (123, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"国企\",\"dictSort\":1,\"dictType\":\"jiayuhua_company_nature\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:06:12', 5);
INSERT INTO `sys_oper_log` VALUES (124, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"个人\",\"dictSort\":2,\"dictType\":\"jiayuhua_company_nature\",\"dictValue\":\"2\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:06:20', 5);
INSERT INTO `sys_oper_log` VALUES (125, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"到期失效\",\"dictSort\":0,\"dictType\":\"jiayuhua_licence_available_type\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:06:34', 5);
INSERT INTO `sys_oper_log` VALUES (126, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"长期\",\"dictSort\":1,\"dictType\":\"jiayuhua_licence_available_type\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:06:41', 6);
INSERT INTO `sys_oper_log` VALUES (127, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"北方\",\"dictSort\":0,\"dictType\":\"jiayuhua_company_belong\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:07:00', 5);
INSERT INTO `sys_oper_log` VALUES (128, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"南方\",\"dictSort\":1,\"dictType\":\"jiayuhua_company_belong\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:07:07', 6);
INSERT INTO `sys_oper_log` VALUES (129, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"未拜访\",\"dictSort\":0,\"dictType\":\"jiayuhua_company_visit_status\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:07:19', 5);
INSERT INTO `sys_oper_log` VALUES (130, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"已拜访\",\"dictSort\":1,\"dictType\":\"jiayuhua_company_visit_status\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:07:27', 5);
INSERT INTO `sys_oper_log` VALUES (131, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"租赁\",\"dictSort\":0,\"dictType\":\"jiayuhua_storage_agreement_type\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:07:55', 5);
INSERT INTO `sys_oper_log` VALUES (132, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"周转\",\"dictSort\":1,\"dictType\":\"jiayuhua_storage_agreement_type\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:08:02', 6);
INSERT INTO `sys_oper_log` VALUES (133, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"固定收费\",\"dictSort\":0,\"dictType\":\"jiayuhua_storage_over_fee_type\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:08:14', 5);
INSERT INTO `sys_oper_log` VALUES (134, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"阶梯收费\",\"dictSort\":1,\"dictType\":\"jiayuhua_storage_over_fee_type\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:08:21', 5);
INSERT INTO `sys_oper_log` VALUES (135, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"按箱收费\",\"dictSort\":0,\"dictType\":\"jiayuhua_product_action_fee_type\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:08:36', 5);
INSERT INTO `sys_oper_log` VALUES (136, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"按吨收费\",\"dictSort\":1,\"dictType\":\"jiayuhua_product_action_fee_type\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:08:44', 4);
INSERT INTO `sys_oper_log` VALUES (137, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"未开票\",\"dictSort\":0,\"dictType\":\"jiayuhua_bill_status\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:09:07', 4);
INSERT INTO `sys_oper_log` VALUES (138, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"已开票\",\"dictSort\":1,\"dictType\":\"jiayuhua_bill_status\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:09:14', 4);
INSERT INTO `sys_oper_log` VALUES (139, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"采购费用\",\"dictSort\":0,\"dictType\":\"jiayuhua_payment_type\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:09:38', 5);
INSERT INTO `sys_oper_log` VALUES (140, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"仓库租金\",\"dictSort\":1,\"dictType\":\"jiayuhua_payment_type\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:09:45', 5);
INSERT INTO `sys_oper_log` VALUES (141, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"入库费用\",\"dictSort\":2,\"dictType\":\"jiayuhua_payment_type\",\"dictValue\":\"2\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:09:53', 5);
INSERT INTO `sys_oper_log` VALUES (142, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"出库费用\",\"dictSort\":3,\"dictType\":\"jiayuhua_payment_type\",\"dictValue\":\"3\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:10:05', 6);
INSERT INTO `sys_oper_log` VALUES (143, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"陆运费用\",\"dictSort\":4,\"dictType\":\"jiayuhua_payment_type\",\"dictValue\":\"4\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:10:20', 5);
INSERT INTO `sys_oper_log` VALUES (144, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"海运费用\",\"dictSort\":5,\"dictType\":\"jiayuhua_payment_type\",\"dictValue\":\"5\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:10:29', 5);
INSERT INTO `sys_oper_log` VALUES (145, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"代订费用\",\"dictSort\":7,\"dictType\":\"jiayuhua_payment_type\",\"dictValue\":\"7\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:10:38', 5);
INSERT INTO `sys_oper_log` VALUES (146, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"港口费用\",\"dictSort\":8,\"dictType\":\"jiayuhua_payment_type\",\"dictValue\":\"8\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:10:46', 6);
INSERT INTO `sys_oper_log` VALUES (147, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"工资\",\"dictSort\":0,\"dictType\":\"jiayuhua_manage_fee_type\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:11:22', 6);
INSERT INTO `sys_oper_log` VALUES (148, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"报销\",\"dictSort\":1,\"dictType\":\"jiayuhua_manage_fee_type\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:11:29', 4);
INSERT INTO `sys_oper_log` VALUES (149, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"利息\",\"dictSort\":0,\"dictType\":\"jiayuhua_finance_fee_type\",\"dictValue\":\"0\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:11:42', 5);
INSERT INTO `sys_oper_log` VALUES (150, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"手续费\",\"dictSort\":1,\"dictType\":\"jiayuhua_finance_fee_type\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:11:50', 5);
INSERT INTO `sys_oper_log` VALUES (151, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"其他\",\"dictSort\":2,\"dictType\":\"jiayuhua_finance_fee_type\",\"dictValue\":\"2\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:11:56', 6);
INSERT INTO `sys_oper_log` VALUES (152, '代码生成', 3, 'com.ruoyi.generator.controller.GenController.remove()', 'DELETE', 1, 'admin', '研发部门', '/tool/gen/1,2,3,4,5,6,7,8,9,10,11,12', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:13:28', 29);
INSERT INTO `sys_oper_log` VALUES (153, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_company,jiayuhua_visit,jiayuhua_account_detail,jiayuhua_storage_agreement,jiayuhua_sale_area,jiayuhua_receive_account,jiayuhua_finance_fee,jiayuhua_receive_bill,jiayuhua_payment_bill,jiayuhua_manage_fee,jiayuhua_finance_agreement,jiayuhua_product\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:13:36', 413);
INSERT INTO `sys_oper_log` VALUES (154, '参数管理', 2, 'com.ruoyi.web.controller.system.SysConfigController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/config', '192.168.1.4', '内网IP', '{\"configId\":4,\"configKey\":\"sys.account.captchaEnabled\",\"configName\":\"账号自助-验证码开关\",\"configType\":\"Y\",\"configValue\":\"false\",\"createBy\":\"admin\",\"createTime\":\"2024-02-19 07:55:30\",\"params\":{},\"remark\":\"是否开启验证码功能（true开启，false关闭）\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-02-19 08:48:16', 68);
INSERT INTO `sys_oper_log` VALUES (155, '代码生成', 3, 'com.ruoyi.generator.controller.GenController.remove()', 'DELETE', 1, 'admin', '研发部门', '/tool/gen/13,14,15,16,17,18,19,20,21,22,23,24', '192.168.1.5', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 19:53:21', 123);
INSERT INTO `sys_oper_log` VALUES (156, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '192.168.1.5', '内网IP', '{\"tables\":\"jiayuhua_product,jiayuhua_payment_bill,jiayuhua_manage_fee,jiayuhua_finance_fee,jiayuhua_finance_agreement,jiayuhua_company,jiayuhua_visit,jiayuhua_account_detail,jiayuhua_storage_agreement,jiayuhua_sale_area,jiayuhua_receive_bill,jiayuhua_receive_account\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 19:53:39', 4857);
INSERT INTO `sys_oper_log` VALUES (157, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.5', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"基础信息\",\"menuType\":\"M\",\"orderNum\":0,\"params\":{},\"parentId\":0,\"path\":\"basic\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:09:10', 53);
INSERT INTO `sys_oper_log` VALUES (158, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.5', '内网IP', '{\"children\":[],\"createTime\":\"2024-02-19 07:55:30\",\"icon\":\"system\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1,\"menuName\":\"系统管理\",\"menuType\":\"M\",\"orderNum\":100,\"params\":{},\"parentId\":0,\"path\":\"system\",\"perms\":\"\",\"query\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:09:16', 44);
INSERT INTO `sys_oper_log` VALUES (159, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.5', '内网IP', '{\"children\":[],\"createTime\":\"2024-02-19 07:55:30\",\"icon\":\"monitor\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2,\"menuName\":\"系统监控\",\"menuType\":\"M\",\"orderNum\":101,\"params\":{},\"parentId\":0,\"path\":\"monitor\",\"perms\":\"\",\"query\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:09:21', 46);
INSERT INTO `sys_oper_log` VALUES (160, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.5', '内网IP', '{\"children\":[],\"createTime\":\"2024-02-19 07:55:30\",\"icon\":\"tool\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":3,\"menuName\":\"系统工具\",\"menuType\":\"M\",\"orderNum\":102,\"params\":{},\"parentId\":0,\"path\":\"tool\",\"perms\":\"\",\"query\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:09:25', 46);
INSERT INTO `sys_oper_log` VALUES (161, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.5', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"采购\",\"menuType\":\"M\",\"orderNum\":1,\"params\":{},\"parentId\":0,\"path\":\"purchase\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:09:42', 45);
INSERT INTO `sys_oper_log` VALUES (162, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.5', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"仓储\",\"menuType\":\"M\",\"orderNum\":2,\"params\":{},\"parentId\":0,\"path\":\"storage\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:09:57', 39);
INSERT INTO `sys_oper_log` VALUES (163, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.5', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"运输\",\"menuType\":\"M\",\"orderNum\":3,\"params\":{},\"parentId\":0,\"path\":\"transport\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:10:11', 47);
INSERT INTO `sys_oper_log` VALUES (164, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.5', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"销售\",\"menuType\":\"M\",\"orderNum\":4,\"params\":{},\"parentId\":0,\"path\":\"sales\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:10:21', 44);
INSERT INTO `sys_oper_log` VALUES (165, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '192.168.1.5', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"财务\",\"menuType\":\"M\",\"orderNum\":5,\"params\":{},\"parentId\":0,\"path\":\"finance\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:10:31', 46);
INSERT INTO `sys_oper_log` VALUES (166, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.5', '内网IP', '{\"businessName\":\"account_detail\",\"className\":\"AccountDetail\",\"columns\":[{\"capJavaField\":\"AccountDetailId\",\"columnComment\":\"账户明细ID\",\"columnId\":337,\"columnName\":\"account_detail_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"accountDetailId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PaymentAccount\",\"columnComment\":\"付款账户\",\"columnId\":338,\"columnName\":\"payment_account\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"paymentAccount\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PaymentName\",\"columnComment\":\"付款账户名称\",\"columnId\":339,\"columnName\":\"payment_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"paymentName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ReceiveAccount\",\"columnComment\":\"收款账户\",\"columnId\":340,\"columnName\":\"receive_account\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":t', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:10:38', 380);
INSERT INTO `sys_oper_log` VALUES (167, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.5', '内网IP', '{\"businessName\":\"account_detail\",\"className\":\"AccountDetail\",\"columns\":[{\"capJavaField\":\"AccountDetailId\",\"columnComment\":\"账户明细ID\",\"columnId\":337,\"columnName\":\"account_detail_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"accountDetailId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"updateTime\":\"2024-03-01 20:10:37\",\"usableColumn\":false},{\"capJavaField\":\"PaymentAccount\",\"columnComment\":\"付款账户\",\"columnId\":338,\"columnName\":\"payment_account\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"paymentAccount\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"updateTime\":\"2024-03-01 20:10:37\",\"usableColumn\":false},{\"capJavaField\":\"PaymentName\",\"columnComment\":\"付款账户名称\",\"columnId\":339,\"columnName\":\"payment_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"paymentName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":25,\"updateBy\":\"\",\"updateTime\":\"2024-03-01 20:10:37\",\"usableColumn\":false},{\"capJavaField\":\"ReceiveAccount\",\"columnComment\":\"收款账户\",\"columnId\":340,\"columnName\":\"receive_account\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"cr', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:10:57', 297);
INSERT INTO `sys_oper_log` VALUES (168, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.5', '内网IP', '{\"businessName\":\"company\",\"className\":\"Company\",\"columns\":[{\"capJavaField\":\"CompanyId\",\"columnComment\":\"公司ID\",\"columnId\":348,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyType\",\"columnComment\":\"公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户\",\"columnId\":349,\"columnName\":\"company_type\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_type\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyType\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyNature\",\"columnComment\":\"公司性质: 0-民办;1-国企;2-个人\",\"columnId\":350,\"columnName\":\"company_nature\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_nature\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyNature\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"BankAccount\",\"columnComment\":\"收款账户\",\"columnId\":351,\"columnName\":\"bank_account\",\"columnType\":\"varchar(256)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:5', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:13:48', 1026);
INSERT INTO `sys_oper_log` VALUES (169, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.5', '内网IP', '{\"businessName\":\"finance_agreement\",\"className\":\"FinanceAgreement\",\"columns\":[{\"capJavaField\":\"FinanceAgreementId\",\"columnComment\":\"协议ID\",\"columnId\":388,\"columnName\":\"finance_agreement_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:35\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"financeAgreementId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":27,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyId\",\"columnComment\":\"融资公司id\",\"columnId\":389,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:35\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":27,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyName\",\"columnComment\":\"融资公司名称\",\"columnId\":390,\"columnName\":\"company_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:35\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":27,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"AgreementStartDate\",\"columnComment\":\"协议开始时间\",\"columnId\":391,\"columnName\":\"agreement_start_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:35\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"inse', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:14:27', 291);
INSERT INTO `sys_oper_log` VALUES (170, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.5', '内网IP', '{\"businessName\":\"finance_fee\",\"className\":\"FinanceFee\",\"columns\":[{\"capJavaField\":\"FinanceFeeId\",\"columnComment\":\"财务费用ID\",\"columnId\":399,\"columnName\":\"finance_fee_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:36\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"financeFeeId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":28,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Title\",\"columnComment\":\"费用名称\",\"columnId\":400,\"columnName\":\"title\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"title\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":28,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"FinanceFeeType\",\"columnComment\":\"费用类型: 0-利息;1-手续费;2-其他\",\"columnId\":401,\"columnName\":\"finance_fee_type\",\"columnType\":\"varchar(2)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:36\",\"dictType\":\"jiayuhua_finance_fee_type\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"financeFeeType\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":28,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Account\",\"columnComment\":\"我司账户\",\"columnId\":402,\"columnName\":\"account\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:15:54', 332);
INSERT INTO `sys_oper_log` VALUES (171, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.5', '内网IP', '{\"businessName\":\"manage_fee\",\"className\":\"ManageFee\",\"columns\":[{\"capJavaField\":\"ManageFeeId\",\"columnComment\":\"管理费用ID\",\"columnId\":412,\"columnName\":\"manage_fee_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:36\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"manageFeeId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":29,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Title\",\"columnComment\":\"费用名称\",\"columnId\":413,\"columnName\":\"title\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"title\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":29,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ManageFeeType\",\"columnComment\":\"费用类型: 0-工资;1-报销\",\"columnId\":414,\"columnName\":\"manage_fee_type\",\"columnType\":\"varchar(2)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:36\",\"dictType\":\"jiayuhua_manage_fee_type\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"manageFeeType\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":29,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"TotalAmount\",\"columnComment\":\"总金额\",\"columnId\":415,\"columnName\":\"total_amount\",\"columnType\":\"double\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncre', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:16:43', 305);
INSERT INTO `sys_oper_log` VALUES (172, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.5', '内网IP', '{\"businessName\":\"payment_bill\",\"className\":\"PaymentBill\",\"columns\":[{\"capJavaField\":\"PaymentBillId\",\"columnComment\":\"收款单ID\",\"columnId\":423,\"columnName\":\"payment_bill_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:36\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"paymentBillId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":30,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyId\",\"columnComment\":\"付款公司id\",\"columnId\":424,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":30,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyName\",\"columnComment\":\"付款公司名称\",\"columnId\":425,\"columnName\":\"company_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:36\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":30,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PaymentType\",\"columnComment\":\"付款类型: 0-采购费用;1-仓库租金;2-入库费用;3-出库费用;4-陆运费用;5-海运费用;6-代订费用;7-港口费用\",\"columnId\":426,\"columnName\":\"payment_type\",\"columnType\":\"varchar(2)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:36\",\"dictType\":\"jiayuhua_payment_type\",\"edit\":true,\"html', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:17:43', 398);
INSERT INTO `sys_oper_log` VALUES (173, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.5', '内网IP', '{\"businessName\":\"product\",\"className\":\"Product\",\"columns\":[{\"capJavaField\":\"ProductId\",\"columnComment\":\"商品ID\",\"columnId\":439,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:37\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":31,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductName\",\"columnComment\":\"商品名称\",\"columnId\":440,\"columnName\":\"product_name\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"productName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":31,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Remark\",\"columnComment\":\"备注\",\"columnId\":441,\"columnName\":\"remark\",\"columnType\":\"blob\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"editor\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"remark\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":true,\"tableId\":31,\"updateBy\":\"\",\"usableColumn\":true},{\"capJavaField\":\"CreateBy\",\"columnComment\":\"创建者\",\"columnId\":442,\"columnName\":\"create_by\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:37\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isIncrement\":\"0\",\"isInsert\":\"0\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"createBy\",\"javaType', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:18:08', 247);
INSERT INTO `sys_oper_log` VALUES (174, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.5', '内网IP', '{\"businessName\":\"receive_account\",\"className\":\"ReceiveAccount\",\"columns\":[{\"capJavaField\":\"ReceiveAccountId\",\"columnComment\":\"收款账户ID\",\"columnId\":446,\"columnName\":\"receive_account_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:37\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"receiveAccountId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":32,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Account\",\"columnComment\":\"收款账户\",\"columnId\":447,\"columnName\":\"account\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"account\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":32,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"AccountName\",\"columnComment\":\"账户名称\",\"columnId\":448,\"columnName\":\"account_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"accountName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":32,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"FullName\",\"columnComment\":\"账户全称\",\"columnId\":449,\"columnName\":\"full_name\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:18:52', 268);
INSERT INTO `sys_oper_log` VALUES (175, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.5', '内网IP', '{\"businessName\":\"receive_bill\",\"className\":\"ReceiveBill\",\"columns\":[{\"capJavaField\":\"ReceiveBillId\",\"columnComment\":\"收款单ID\",\"columnId\":456,\"columnName\":\"receive_bill_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:37\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"receiveBillId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":33,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyId\",\"columnComment\":\"收款公司id\",\"columnId\":457,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":33,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyName\",\"columnComment\":\"收款公司名称\",\"columnId\":458,\"columnName\":\"company_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":33,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"TotalAmount\",\"columnComment\":\"总金额\",\"columnId\":459,\"columnName\":\"total_amount\",\"columnType\":\"double\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:37\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInse', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:19:47', 340);
INSERT INTO `sys_oper_log` VALUES (176, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.5', '内网IP', '{\"businessName\":\"sales_area\",\"className\":\"SaleArea\",\"columns\":[{\"capJavaField\":\"SaleAreaId\",\"columnComment\":\"销售区域ID\",\"columnId\":469,\"columnName\":\"sale_area_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:38\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"saleAreaId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":34,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"SaleAreaName\",\"columnComment\":\"销售区域名称\",\"columnId\":470,\"columnName\":\"sale_area_name\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:38\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"saleAreaName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":34,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Remark\",\"columnComment\":\"备注\",\"columnId\":471,\"columnName\":\"remark\",\"columnType\":\"blob\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:38\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"editor\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"remark\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":true,\"tableId\":34,\"updateBy\":\"\",\"usableColumn\":true},{\"capJavaField\":\"CreateBy\",\"columnComment\":\"创建者\",\"columnId\":472,\"columnName\":\"create_by\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:38\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":false,\"isIncrement\":\"0\",\"isInsert\":\"0\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"cr', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:20:16', 205);
INSERT INTO `sys_oper_log` VALUES (177, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.5', '内网IP', '{\"businessName\":\"storage_agreement\",\"className\":\"StorageAgreement\",\"columns\":[{\"capJavaField\":\"StorageAgreementId\",\"columnComment\":\"协议ID\",\"columnId\":476,\"columnName\":\"storage_agreement_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:38\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":false,\"isIncrement\":\"1\",\"isInsert\":\"0\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"storageAgreementId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":35,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyId\",\"columnComment\":\"仓库公司id\",\"columnId\":477,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:38\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":35,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyName\",\"columnComment\":\"仓库名称\",\"columnId\":478,\"columnName\":\"company_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:38\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":35,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"AgreementType\",\"columnComment\":\"协议类型: 0-租赁;1-周转\",\"columnId\":479,\"columnName\":\"agreement_type\",\"columnType\":\"varchar(2)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:38\",\"dictType\":\"jiayuhua_storage_agreement_type\",\"edit\":true,\"htmlType\":\"sel', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:21:54', 647);
INSERT INTO `sys_oper_log` VALUES (178, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.5', '内网IP', '{\"businessName\":\"visit_record\",\"className\":\"Visit\",\"columns\":[{\"capJavaField\":\"StorageAgreementId\",\"columnComment\":\"拜访记录ID\",\"columnId\":498,\"columnName\":\"storage_agreement_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:38\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"storageAgreementId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":36,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyId\",\"columnComment\":\"客户id\",\"columnId\":499,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:38\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":36,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyName\",\"columnComment\":\"客户名称\",\"columnId\":500,\"columnName\":\"company_name\",\"columnType\":\"varchar(128)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:38\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":36,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"VisitStatus\",\"columnComment\":\"拜访状态: 0-未拜访;1-已拜访\",\"columnId\":501,\"columnName\":\"visit_status\",\"columnType\":\"varchar(2)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:38\",\"dictType\":\"jiayuhua_company_visit_status\",\"edit\":true,\"htmlType\":\"select\",\"increment\":fal', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-01 20:22:46', 318);
INSERT INTO `sys_oper_log` VALUES (179, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '192.168.1.5', '内网IP', '{\"tables\":\"jiayuhua_account_detail,jiayuhua_company,jiayuhua_finance_agreement,jiayuhua_finance_fee,jiayuhua_manage_fee,jiayuhua_payment_bill,jiayuhua_product,jiayuhua_receive_account,jiayuhua_receive_bill,jiayuhua_sale_area,jiayuhua_storage_agreement,jiayuhua_visit\"}', NULL, 0, NULL, '2024-03-01 20:23:24', 595);
INSERT INTO `sys_oper_log` VALUES (180, '商品', 1, 'com.ruoyi.business.controller.ProductController.add()', 'POST', 1, 'admin', '研发部门', '/business/product', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-02 21:37:47\",\"params\":{},\"productId\":1000000,\"productName\":\"test01\",\"remark\":\"<p><span class=\\\"ql-size-large\\\">测试数据</span></p>\",\"updateBy\":\"admin\",\"updateTime\":\"2024-03-02 21:37:47\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-02 21:38:10', 18527);
INSERT INTO `sys_oper_log` VALUES (181, '商品', 1, 'com.ruoyi.business.controller.ProductController.add()', 'POST', 1, 'admin', '研发部门', '/business/product', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-02 21:37:41\",\"params\":{},\"productId\":1000001,\"productName\":\"test01\",\"remark\":\"<p><span class=\\\"ql-size-large\\\">测试数据</span></p>\",\"updateBy\":\"admin\",\"updateTime\":\"2024-03-02 21:37:41\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-02 21:38:22', 36367);
INSERT INTO `sys_oper_log` VALUES (182, '商品', 2, 'com.ruoyi.business.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/product', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-02 21:37:48\",\"params\":{},\"productId\":1000000,\"productName\":\"test01\",\"remark\":\"<p>单位吨</p>\",\"updateBy\":\"admin\",\"updateTime\":\"2024-03-02 21:54:46\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-02 21:54:51', 54);
INSERT INTO `sys_oper_log` VALUES (183, '商品', 2, 'com.ruoyi.business.controller.ProductController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/product', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-02 21:37:48\",\"params\":{},\"productId\":1000000,\"productName\":\"test02\",\"remark\":\"<p>单位吨</p>\",\"updateBy\":\"admin\",\"updateTime\":\"2024-03-02 21:55:42\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-02 21:55:47', 58);
INSERT INTO `sys_oper_log` VALUES (184, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2024-03-01 20:09:10\",\"icon\":\"table\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1061,\"menuName\":\"基础信息\",\"menuType\":\"M\",\"orderNum\":0,\"params\":{},\"parentId\":0,\"path\":\"basic\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-05 18:47:10', 125);
INSERT INTO `sys_oper_log` VALUES (185, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2024-03-01 20:09:10\",\"icon\":\"build\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1061,\"menuName\":\"基础信息\",\"menuType\":\"M\",\"orderNum\":0,\"params\":{},\"parentId\":0,\"path\":\"basic\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-05 18:47:31', 103);
INSERT INTO `sys_oper_log` VALUES (186, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"business/product/index\",\"createTime\":\"2024-03-01 20:25:46\",\"icon\":\"theme\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1103,\"menuName\":\"商品\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":1061,\"path\":\"product\",\"perms\":\"business:product:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-05 18:48:33', 104);
INSERT INTO `sys_oper_log` VALUES (187, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"business/product/index\",\"createTime\":\"2024-03-01 20:25:46\",\"icon\":\"shopping\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1103,\"menuName\":\"商品\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":1061,\"path\":\"product\",\"perms\":\"business:product:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-05 18:49:15', 113);
INSERT INTO `sys_oper_log` VALUES (188, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"business/sales_area/index\",\"createTime\":\"2024-03-01 20:26:13\",\"icon\":\"shopping\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1121,\"menuName\":\"销售区域\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":1061,\"path\":\"sales_area\",\"perms\":\"business:sales_area:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-05 18:49:26', 109);
INSERT INTO `sys_oper_log` VALUES (189, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"business/product/index\",\"createTime\":\"2024-03-01 20:25:46\",\"icon\":\"theme\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1103,\"menuName\":\"商品\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":1061,\"path\":\"product\",\"perms\":\"business:product:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-05 18:49:36', 105);
INSERT INTO `sys_oper_log` VALUES (190, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"business/product/index\",\"createTime\":\"2024-03-01 20:25:46\",\"icon\":\"table\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1103,\"menuName\":\"商品\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":1061,\"path\":\"product\",\"perms\":\"business:product:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-05 18:50:22', 106);
INSERT INTO `sys_oper_log` VALUES (191, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"business/sales_area/index\",\"createTime\":\"2024-03-01 20:26:13\",\"icon\":\"checkbox\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1121,\"menuName\":\"销售区域\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":1061,\"path\":\"sales_area\",\"perms\":\"business:sales_area:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-05 18:50:58', 106);
INSERT INTO `sys_oper_log` VALUES (192, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2024-03-01 20:09:42\",\"icon\":\"shopping\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1062,\"menuName\":\"采购\",\"menuType\":\"M\",\"orderNum\":1,\"params\":{},\"parentId\":0,\"path\":\"purchase\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-05 18:51:20', 109);
INSERT INTO `sys_oper_log` VALUES (193, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2024-03-01 20:09:57\",\"icon\":\"redis\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1063,\"menuName\":\"仓储\",\"menuType\":\"M\",\"orderNum\":2,\"params\":{},\"parentId\":0,\"path\":\"storage\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-05 18:52:10', 121);
INSERT INTO `sys_oper_log` VALUES (194, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2024-03-01 20:10:11\",\"icon\":\"nested\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1064,\"menuName\":\"运输\",\"menuType\":\"M\",\"orderNum\":3,\"params\":{},\"parentId\":0,\"path\":\"transport\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-05 18:53:13', 111);
INSERT INTO `sys_oper_log` VALUES (195, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2024-03-01 20:10:21\",\"icon\":\"chart\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1065,\"menuName\":\"销售\",\"menuType\":\"M\",\"orderNum\":4,\"params\":{},\"parentId\":0,\"path\":\"sales\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-05 18:53:43', 101);
INSERT INTO `sys_oper_log` VALUES (196, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2024-03-01 20:10:31\",\"icon\":\"monitor\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1066,\"menuName\":\"财务\",\"menuType\":\"M\",\"orderNum\":5,\"params\":{},\"parentId\":0,\"path\":\"finance\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-05 18:54:27', 109);
INSERT INTO `sys_oper_log` VALUES (197, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2024-03-01 20:10:11\",\"icon\":\"nested\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1064,\"menuName\":\"运输管理\",\"menuType\":\"M\",\"orderNum\":3,\"params\":{},\"parentId\":0,\"path\":\"transport\",\"perms\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-05 19:05:56', 104);
INSERT INTO `sys_oper_log` VALUES (198, '商品', 3, 'com.ruoyi.business.controller.ProductController.remove()', 'DELETE', 1, 'admin', '研发部门', '/business/product/1000001,1000000', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-06 12:15:15', 79);
INSERT INTO `sys_oper_log` VALUES (199, '商品', 1, 'com.ruoyi.business.controller.ProductController.add()', 'POST', 1, 'admin', '研发部门', '/business/product', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-06 12:15:36\",\"params\":{},\"productId\":1000002,\"productName\":\"test01\",\"remark\":\"单位 \",\"updateBy\":\"admin\",\"updateTime\":\"2024-03-06 12:15:36\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-06 12:15:36', 81);
INSERT INTO `sys_oper_log` VALUES (200, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"company\",\"className\":\"Company\",\"columns\":[{\"capJavaField\":\"CompanyId\",\"columnComment\":\"公司ID\",\"columnId\":348,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-01 20:13:47\",\"usableColumn\":false},{\"capJavaField\":\"CompanyType\",\"columnComment\":\"公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户\",\"columnId\":349,\"columnName\":\"company_type\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_type\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyType\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-01 20:13:47\",\"usableColumn\":false},{\"capJavaField\":\"CompanyNature\",\"columnComment\":\"公司性质: 0-民办;1-国企;2-个人\",\"columnId\":350,\"columnName\":\"company_nature\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_nature\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyNature\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-01 20:13:47\",\"usableColumn\":false},{\"capJavaField\":\"BankAccount\",\"columnComment\":\"收款账户\",\"columnId\":351', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-06 21:11:31', 2614);
INSERT INTO `sys_oper_log` VALUES (201, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_company\"}', NULL, 0, NULL, '2024-03-06 21:11:37', 474);
INSERT INTO `sys_oper_log` VALUES (202, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"business/sales_customer/index\",\"createTime\":\"2024-03-06 21:14:49\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1139,\"menuName\":\"销售客户\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":1065,\"path\":\"company\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-06 21:33:13', 53);
INSERT INTO `sys_oper_log` VALUES (203, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"business/sales_customer/index\",\"createTime\":\"2024-03-06 21:14:49\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1139,\"menuName\":\"销售客户\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":1065,\"path\":\"sales_customer\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-06 21:34:41', 41);
INSERT INTO `sys_oper_log` VALUES (204, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_sales_order,jiayuhua_package_exception,jiayuhua_transport,jiayuhua_storage_order,jiayuhua_quality,jiayuhua_purchase_order,jiayuhua_pound,jiayuhua_package,jiayuhua_outbound_order\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 00:02:29', 3059);
INSERT INTO `sys_oper_log` VALUES (205, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"outbound_order\",\"className\":\"OutboundOrder\",\"columns\":[{\"capJavaField\":\"OutboundOrderId\",\"columnComment\":\"出库单ID\",\"columnId\":510,\"columnName\":\"outbound_order_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:26\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"outboundOrderId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":37,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyId\",\"columnComment\":\"仓库id\",\"columnId\":511,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:26\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":37,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyName\",\"columnComment\":\"仓库名称\",\"columnId\":512,\"columnName\":\"company_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:26\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":37,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"OutboundDate\",\"columnComment\":\"出库日期\",\"columnId\":513,\"columnName\":\"outbound_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:26\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncremen', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 00:03:15', 298);
INSERT INTO `sys_oper_log` VALUES (206, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"package\",\"className\":\"Package\",\"columns\":[{\"capJavaField\":\"PackageId\",\"columnComment\":\"集装箱ID\",\"columnId\":521,\"columnName\":\"package_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:27\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"packageId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":38,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PackageNo\",\"columnComment\":\"集装箱编号\",\"columnId\":522,\"columnName\":\"package_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:27\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"packageNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":38,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Remark\",\"columnComment\":\"备注\",\"columnId\":523,\"columnName\":\"remark\",\"columnType\":\"blob\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:27\",\"dictType\":\"\",\"edit\":true,\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"remark\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":true,\"tableId\":38,\"updateBy\":\"\",\"usableColumn\":true},{\"capJavaField\":\"CreateBy\",\"columnComment\":\"创建者\",\"columnId\":524,\"columnName\":\"create_by\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:27\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isPk\":\"0\",\"isRequired\":\"0\",\"javaField\":\"createBy\",\"javaType\":\"String\",\"list\":false,\"par', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 00:03:42', 285);
INSERT INTO `sys_oper_log` VALUES (207, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"package_exception\",\"className\":\"PackageException\",\"columns\":[{\"capJavaField\":\"PackageExceptionId\",\"columnComment\":\"集装箱异常ID\",\"columnId\":528,\"columnName\":\"package_exception_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:27\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"packageExceptionId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":39,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PackageId\",\"columnComment\":\"集装箱id\",\"columnId\":529,\"columnName\":\"package_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:27\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"packageId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":39,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PackageNo\",\"columnComment\":\"集装箱编号\",\"columnId\":530,\"columnName\":\"package_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:27\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"packageNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":39,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ExceptionTitle\",\"columnComment\":\"异常说明\",\"columnId\":531,\"columnName\":\"exception_title\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:27\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 00:04:02', 270);
INSERT INTO `sys_oper_log` VALUES (208, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"pound\",\"className\":\"Pound\",\"columns\":[{\"capJavaField\":\"PoundId\",\"columnComment\":\"磅单ID\",\"columnId\":538,\"columnName\":\"pound_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:27\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"poundId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":40,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PackageId\",\"columnComment\":\"集装箱ID\",\"columnId\":539,\"columnName\":\"package_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:27\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"packageId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":40,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PackageNo\",\"columnComment\":\"集装箱箱号\",\"columnId\":540,\"columnName\":\"package_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:27\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"packageNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":40,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PoundNo\",\"columnComment\":\"磅单编号\",\"columnId\":541,\"columnName\":\"pound_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:27\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 00:04:21', 533);
INSERT INTO `sys_oper_log` VALUES (209, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"purchase_order\",\"className\":\"PurchaseOrder\",\"columns\":[{\"capJavaField\":\"PurchaseOrderId\",\"columnComment\":\"采购单ID\",\"columnId\":555,\"columnName\":\"purchase_order_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:28\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"purchaseOrderId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":41,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PurchaseOrderNo\",\"columnComment\":\"采购单号\",\"columnId\":556,\"columnName\":\"purchase_order_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:28\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"purchaseOrderNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":41,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"DeliveryType\",\"columnComment\":\"交付类型:0-装箱;1-散粮入库\",\"columnId\":557,\"columnName\":\"delivery_type\",\"columnType\":\"varchar(8)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:28\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"deliveryType\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":41,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PurchaseFee\",\"columnComment\":\"采购费用信息\",\"columnId\":558,\"columnName\":\"purchase_fee\",\"columnType\":\"varchar(512)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:28\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"textarea\",\"increment\":false', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 00:04:42', 633);
INSERT INTO `sys_oper_log` VALUES (210, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"quality\",\"className\":\"Quality\",\"columns\":[{\"capJavaField\":\"QualityId\",\"columnComment\":\"质量ID\",\"columnId\":585,\"columnName\":\"quality_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:28\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"qualityId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":42,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PackageId\",\"columnComment\":\"集装箱id\",\"columnId\":586,\"columnName\":\"package_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:28\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"packageId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":42,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PackageNo\",\"columnComment\":\"集装箱编号\",\"columnId\":587,\"columnName\":\"package_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:28\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"packageNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":42,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Moisture\",\"columnComment\":\"水分\",\"columnId\":588,\"columnName\":\"moisture\",\"columnType\":\"double\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:28\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 00:04:53', 330);
INSERT INTO `sys_oper_log` VALUES (211, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"sales_order\",\"className\":\"SalesOrder\",\"columns\":[{\"capJavaField\":\"SalesOrderId\",\"columnComment\":\"销售订单id\",\"columnId\":598,\"columnName\":\"sales_order_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:29\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"salesOrderId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":43,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyId\",\"columnComment\":\"销售客户id\",\"columnId\":599,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:29\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":43,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyName\",\"columnComment\":\"销售客户名称\",\"columnId\":600,\"columnName\":\"company_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:29\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":43,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"OrderStatus\",\"columnComment\":\"销售订单状态\",\"columnId\":601,\"columnName\":\"order_status\",\"columnType\":\"varchar(8)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:29\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"radio\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isI', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 00:05:13', 338);
INSERT INTO `sys_oper_log` VALUES (212, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"storage_order\",\"className\":\"StorageOrder\",\"columns\":[{\"capJavaField\":\"StorageOrderId\",\"columnComment\":\"协议ID\",\"columnId\":608,\"columnName\":\"storage_order_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:29\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"storageOrderId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":44,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyId\",\"columnComment\":\"仓库id\",\"columnId\":609,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:29\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":44,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyName\",\"columnComment\":\"仓库名称\",\"columnId\":610,\"columnName\":\"company_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:29\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyName\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":44,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"StorageDate\",\"columnComment\":\"入库日期\",\"columnId\":611,\"columnName\":\"storage_date\",\"columnType\":\"datetime\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:29\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"datetime\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 00:05:30', 286);
INSERT INTO `sys_oper_log` VALUES (213, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"transport\",\"className\":\"Transport\",\"columns\":[{\"capJavaField\":\"TransportId\",\"columnComment\":\"运输ID\",\"columnId\":620,\"columnName\":\"transport_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:29\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"transportId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":45,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"TransportType\",\"columnComment\":\"运输类型: 0-陆运;1-海运\",\"columnId\":621,\"columnName\":\"transport_type\",\"columnType\":\"varchar(8)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:29\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"transportType\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":45,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"TransportStatus\",\"columnComment\":\"运输状态: 0-装货;1-运输;2-卸货\",\"columnId\":622,\"columnName\":\"transport_status\",\"columnType\":\"varchar(8)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:29\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"radio\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"transportStatus\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":45,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"TransportNo\",\"columnComment\":\"运输编号\",\"columnId\":623,\"columnName\":\"transport_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:02:29\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":tru', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 00:05:55', 326);
INSERT INTO `sys_oper_log` VALUES (214, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_outbound_order,jiayuhua_package,jiayuhua_package_exception,jiayuhua_pound,jiayuhua_purchase_order,jiayuhua_quality,jiayuhua_sales_order,jiayuhua_storage_order,jiayuhua_transport\"}', NULL, 0, NULL, '2024-03-08 00:06:47', 341);
INSERT INTO `sys_oper_log` VALUES (215, '我司收款账户', 1, 'com.ruoyi.business.controller.ReceiveAccountController.add()', 'POST', 1, 'admin', '研发部门', '/business/receive_account', '192.168.1.4', '内网IP', '{\"account\":\"7589570398457\",\"accountName\":\"测试账户\",\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:41:37\",\"fullName\":\"开发测试账户\",\"openBank\":\"测试银行\",\"params\":{},\"receiveAccountId\":1000000,\"updateBy\":\"admin\",\"updateTime\":\"2024-03-08 00:41:37\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 00:36:41', 38);
INSERT INTO `sys_oper_log` VALUES (216, '管理费用', 1, 'com.ruoyi.business.controller.ManageFeeController.add()', 'POST', 1, 'admin', '研发部门', '/business/manage_fee', '192.168.1.4', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-08 00:46:42\",\"manageFeeId\":1000000,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-03-08 00:46:42\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 00:41:46', 46);
INSERT INTO `sys_oper_log` VALUES (217, '管理费用', 3, 'com.ruoyi.business.controller.ManageFeeController.remove()', 'DELETE', 1, 'admin', '研发部门', '/business/manage_fee/1000000', '192.168.1.4', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 00:41:51', 36);
INSERT INTO `sys_oper_log` VALUES (218, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.4', '内网IP', '{\"businessName\":\"company\",\"className\":\"Company\",\"columns\":[{\"capJavaField\":\"CompanyId\",\"columnComment\":\"公司ID\",\"columnId\":348,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-06 21:11:28\",\"usableColumn\":false},{\"capJavaField\":\"CompanyType\",\"columnComment\":\"公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户\",\"columnId\":349,\"columnName\":\"company_type\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_type\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyType\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-06 21:11:28\",\"usableColumn\":false},{\"capJavaField\":\"CompanyNature\",\"columnComment\":\"公司性质: 0-民办;1-国企;2-个人\",\"columnId\":350,\"columnName\":\"company_nature\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_nature\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyNature\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-06 21:11:28\",\"usableColumn\":false},{\"capJavaField\":\"BankAccount\",\"columnComment\":\"收款账户\",\"columnId\":351', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 00:59:33', 918);
INSERT INTO `sys_oper_log` VALUES (219, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.4', '内网IP', '{\"businessName\":\"company\",\"className\":\"Company\",\"columns\":[{\"capJavaField\":\"CompanyId\",\"columnComment\":\"公司ID\",\"columnId\":348,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 00:59:32\",\"usableColumn\":false},{\"capJavaField\":\"CompanyType\",\"columnComment\":\"公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户\",\"columnId\":349,\"columnName\":\"company_type\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_type\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyType\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 00:59:32\",\"usableColumn\":false},{\"capJavaField\":\"CompanyNature\",\"columnComment\":\"公司性质: 0-民办;1-国企;2-个人\",\"columnId\":350,\"columnName\":\"company_nature\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_nature\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyNature\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 00:59:32\",\"usableColumn\":false},{\"capJavaField\":\"BankAccount\",\"columnComment\":\"收款账户\",\"columnId\":351', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 00:59:57', 1065);
INSERT INTO `sys_oper_log` VALUES (220, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.4', '内网IP', '{\"businessName\":\"company\",\"className\":\"Company\",\"columns\":[{\"capJavaField\":\"CompanyId\",\"columnComment\":\"公司ID\",\"columnId\":348,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 00:59:56\",\"usableColumn\":false},{\"capJavaField\":\"CompanyType\",\"columnComment\":\"公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户\",\"columnId\":349,\"columnName\":\"company_type\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_type\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyType\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 00:59:56\",\"usableColumn\":false},{\"capJavaField\":\"CompanyNature\",\"columnComment\":\"公司性质: 0-民办;1-国企;2-个人\",\"columnId\":350,\"columnName\":\"company_nature\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_nature\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyNature\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 00:59:56\",\"usableColumn\":false},{\"capJavaField\":\"BankAccount\",\"columnComment\":\"收款账户\",\"columnId\":351', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:00:26', 833);
INSERT INTO `sys_oper_log` VALUES (221, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.4', '内网IP', '{\"businessName\":\"company\",\"className\":\"Company\",\"columns\":[{\"capJavaField\":\"CompanyId\",\"columnComment\":\"公司ID\",\"columnId\":348,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:00:25\",\"usableColumn\":false},{\"capJavaField\":\"CompanyType\",\"columnComment\":\"公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户\",\"columnId\":349,\"columnName\":\"company_type\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_type\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyType\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:00:25\",\"usableColumn\":false},{\"capJavaField\":\"CompanyNature\",\"columnComment\":\"公司性质: 0-民办;1-国企;2-个人\",\"columnId\":350,\"columnName\":\"company_nature\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_nature\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyNature\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:00:25\",\"usableColumn\":false},{\"capJavaField\":\"BankAccount\",\"columnComment\":\"收款账户\",\"columnId\":351', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:00:47', 1078);
INSERT INTO `sys_oper_log` VALUES (222, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.4', '内网IP', '{\"businessName\":\"company\",\"className\":\"Company\",\"columns\":[{\"capJavaField\":\"CompanyId\",\"columnComment\":\"公司ID\",\"columnId\":348,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:00:46\",\"usableColumn\":false},{\"capJavaField\":\"CompanyType\",\"columnComment\":\"公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户\",\"columnId\":349,\"columnName\":\"company_type\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_type\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyType\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:00:46\",\"usableColumn\":false},{\"capJavaField\":\"CompanyNature\",\"columnComment\":\"公司性质: 0-民办;1-国企;2-个人\",\"columnId\":350,\"columnName\":\"company_nature\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_nature\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyNature\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:00:46\",\"usableColumn\":false},{\"capJavaField\":\"BankAccount\",\"columnComment\":\"收款账户\",\"columnId\":351', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:01:15', 1052);
INSERT INTO `sys_oper_log` VALUES (223, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.4', '内网IP', '{\"businessName\":\"company\",\"className\":\"Company\",\"columns\":[{\"capJavaField\":\"CompanyId\",\"columnComment\":\"公司ID\",\"columnId\":348,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:01:14\",\"usableColumn\":false},{\"capJavaField\":\"CompanyType\",\"columnComment\":\"公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户\",\"columnId\":349,\"columnName\":\"company_type\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_type\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyType\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:01:14\",\"usableColumn\":false},{\"capJavaField\":\"CompanyNature\",\"columnComment\":\"公司性质: 0-民办;1-国企;2-个人\",\"columnId\":350,\"columnName\":\"company_nature\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_nature\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyNature\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:01:15\",\"usableColumn\":false},{\"capJavaField\":\"BankAccount\",\"columnComment\":\"收款账户\",\"columnId\":351', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:01:44', 1060);
INSERT INTO `sys_oper_log` VALUES (224, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.4', '内网IP', '{\"businessName\":\"company\",\"className\":\"Company\",\"columns\":[{\"capJavaField\":\"CompanyId\",\"columnComment\":\"公司ID\",\"columnId\":348,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:01:43\",\"usableColumn\":false},{\"capJavaField\":\"CompanyType\",\"columnComment\":\"公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户\",\"columnId\":349,\"columnName\":\"company_type\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_type\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyType\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:01:43\",\"usableColumn\":false},{\"capJavaField\":\"CompanyNature\",\"columnComment\":\"公司性质: 0-民办;1-国企;2-个人\",\"columnId\":350,\"columnName\":\"company_nature\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_nature\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyNature\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:01:44\",\"usableColumn\":false},{\"capJavaField\":\"BankAccount\",\"columnComment\":\"收款账户\",\"columnId\":351', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:02:19', 824);
INSERT INTO `sys_oper_log` VALUES (225, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.4', '内网IP', '{\"businessName\":\"company\",\"className\":\"Company\",\"columns\":[{\"capJavaField\":\"CompanyId\",\"columnComment\":\"公司ID\",\"columnId\":348,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:02:19\",\"usableColumn\":false},{\"capJavaField\":\"CompanyType\",\"columnComment\":\"公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户\",\"columnId\":349,\"columnName\":\"company_type\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_type\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyType\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:02:19\",\"usableColumn\":false},{\"capJavaField\":\"CompanyNature\",\"columnComment\":\"公司性质: 0-民办;1-国企;2-个人\",\"columnId\":350,\"columnName\":\"company_nature\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_nature\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyNature\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:02:19\",\"usableColumn\":false},{\"capJavaField\":\"BankAccount\",\"columnComment\":\"收款账户\",\"columnId\":351', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:02:43', 1070);
INSERT INTO `sys_oper_log` VALUES (226, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '192.168.1.4', '内网IP', '{\"businessName\":\"company\",\"className\":\"Company\",\"columns\":[{\"capJavaField\":\"CompanyId\",\"columnComment\":\"公司ID\",\"columnId\":348,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:02:42\",\"usableColumn\":false},{\"capJavaField\":\"CompanyType\",\"columnComment\":\"公司类型: 0-供应商;1-融资单位;2-车队;3-船务公司;4-订舱代理公司;5-衡重公司;6-仓储公司;7-保险公司;8-港口;9-销售客户\",\"columnId\":349,\"columnName\":\"company_type\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_type\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyType\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:02:42\",\"usableColumn\":false},{\"capJavaField\":\"CompanyNature\",\"columnComment\":\"公司性质: 0-民办;1-国企;2-个人\",\"columnId\":350,\"columnName\":\"company_nature\",\"columnType\":\"varchar(4)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:34\",\"dictType\":\"jiayuhua_company_nature\",\"edit\":true,\"htmlType\":\"select\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyNature\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":26,\"updateBy\":\"\",\"updateTime\":\"2024-03-08 01:02:42\",\"usableColumn\":false},{\"capJavaField\":\"BankAccount\",\"columnComment\":\"收款账户\",\"columnId\":351', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:03:09', 1047);
INSERT INTO `sys_oper_log` VALUES (227, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/menu/1074', '192.168.1.4', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:04:11', 48);
INSERT INTO `sys_oper_log` VALUES (228, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/menu/1075', '192.168.1.4', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:04:15', 55);
INSERT INTO `sys_oper_log` VALUES (229, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/menu/1076', '192.168.1.4', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:04:17', 57);
INSERT INTO `sys_oper_log` VALUES (230, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/menu/1077', '192.168.1.4', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:04:19', 57);
INSERT INTO `sys_oper_log` VALUES (231, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/menu/1078', '192.168.1.4', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:04:22', 48);
INSERT INTO `sys_oper_log` VALUES (232, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/menu/1073', '192.168.1.4', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:04:24', 58);
INSERT INTO `sys_oper_log` VALUES (233, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/menu/1134', '192.168.1.4', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:04:30', 57);
INSERT INTO `sys_oper_log` VALUES (234, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/menu/1135', '192.168.1.4', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:04:33', 61);
INSERT INTO `sys_oper_log` VALUES (235, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/menu/1136', '192.168.1.4', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:04:35', 55);
INSERT INTO `sys_oper_log` VALUES (236, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/menu/1137', '192.168.1.4', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:04:38', 58);
INSERT INTO `sys_oper_log` VALUES (237, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/menu/1138', '192.168.1.4', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:04:41', 53);
INSERT INTO `sys_oper_log` VALUES (238, '菜单管理', 3, 'com.ruoyi.web.controller.system.SysMenuController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/menu/1133', '192.168.1.4', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:04:46', 55);
INSERT INTO `sys_oper_log` VALUES (239, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/company/index\",\"createTime\":\"2024-03-08 01:00:01\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1199,\"menuName\":\"供应商\",\"menuType\":\"C\",\"orderNum\":2,\"params\":{},\"parentId\":1062,\"path\":\"company\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:05:04', 42);
INSERT INTO `sys_oper_log` VALUES (240, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/company/index\",\"createTime\":\"2024-03-08 01:00:06\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1205,\"menuName\":\"融资单位\",\"menuType\":\"C\",\"orderNum\":3,\"params\":{},\"parentId\":1062,\"path\":\"company\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:05:10', 42);
INSERT INTO `sys_oper_log` VALUES (241, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/finance_agreement/index\",\"createTime\":\"2024-03-01 20:25:09\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1079,\"menuName\":\"融资协议\",\"menuType\":\"C\",\"orderNum\":4,\"params\":{},\"parentId\":1062,\"path\":\"finance_agreement\",\"perms\":\"business:finance_agreement:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:05:15', 36);
INSERT INTO `sys_oper_log` VALUES (242, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/storage_agreement/index\",\"createTime\":\"2024-03-01 20:26:21\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1127,\"menuName\":\"仓储协议\",\"menuType\":\"C\",\"orderNum\":2,\"params\":{},\"parentId\":1063,\"path\":\"storage_agreement\",\"perms\":\"business:storage_agreement:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:05:30', 43);
INSERT INTO `sys_oper_log` VALUES (243, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/storage_order/index\",\"createTime\":\"2024-03-08 00:08:21\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1187,\"menuName\":\"入库单\",\"menuType\":\"C\",\"orderNum\":3,\"params\":{},\"parentId\":1063,\"path\":\"storage_order\",\"perms\":\"business:storage_order:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:05:35', 37);
INSERT INTO `sys_oper_log` VALUES (244, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/outbound_order/index\",\"createTime\":\"2024-03-08 00:07:19\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1145,\"menuName\":\"出库单\",\"menuType\":\"C\",\"orderNum\":4,\"params\":{},\"parentId\":1063,\"path\":\"outbound_order\",\"perms\":\"business:outbound_order:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:05:40', 44);
INSERT INTO `sys_oper_log` VALUES (245, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/package/index\",\"createTime\":\"2024-03-08 00:07:33\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1157,\"menuName\":\"集装箱\",\"menuType\":\"C\",\"orderNum\":2,\"params\":{},\"parentId\":1064,\"path\":\"package\",\"perms\":\"business:package:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:06:05', 36);
INSERT INTO `sys_oper_log` VALUES (246, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/quality/index\",\"createTime\":\"2024-03-08 00:08:03\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1175,\"menuName\":\"质量\",\"menuType\":\"C\",\"orderNum\":3,\"params\":{},\"parentId\":1064,\"path\":\"quality\",\"perms\":\"business:quality:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:06:16', 42);
INSERT INTO `sys_oper_log` VALUES (247, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/pound/index\",\"createTime\":\"2024-03-08 00:07:45\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1163,\"menuName\":\"磅单\",\"menuType\":\"C\",\"orderNum\":4,\"params\":{},\"parentId\":1064,\"path\":\"pound\",\"perms\":\"business:pound:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:06:21', 34);
INSERT INTO `sys_oper_log` VALUES (248, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/package_exception/index\",\"createTime\":\"2024-03-08 00:07:23\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1151,\"menuName\":\"集装箱异常\",\"menuType\":\"C\",\"orderNum\":5,\"params\":{},\"parentId\":1064,\"path\":\"package_exception\",\"perms\":\"business:package_exception:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:06:29', 42);
INSERT INTO `sys_oper_log` VALUES (249, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/company/index\",\"createTime\":\"2024-03-08 01:00:33\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1211,\"menuName\":\"车队\",\"menuType\":\"C\",\"orderNum\":6,\"params\":{},\"parentId\":1064,\"path\":\"company\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:06:39', 36);
INSERT INTO `sys_oper_log` VALUES (250, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/company/index\",\"createTime\":\"2024-03-08 01:00:56\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1217,\"menuName\":\"船务公司\",\"menuType\":\"C\",\"orderNum\":7,\"params\":{},\"parentId\":1064,\"path\":\"company\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:06:43', 43);
INSERT INTO `sys_oper_log` VALUES (251, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/company/index\",\"createTime\":\"2024-03-08 01:01:31\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1223,\"menuName\":\"代理公司\",\"menuType\":\"C\",\"orderNum\":8,\"params\":{},\"parentId\":1064,\"path\":\"company\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:06:53', 40);
INSERT INTO `sys_oper_log` VALUES (252, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/company/index\",\"createTime\":\"2024-03-08 01:01:54\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1229,\"menuName\":\"衡重公司\",\"menuType\":\"C\",\"orderNum\":9,\"params\":{},\"parentId\":1064,\"path\":\"company\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:06:58', 45);
INSERT INTO `sys_oper_log` VALUES (253, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/company/index\",\"createTime\":\"2024-03-08 01:02:27\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1235,\"menuName\":\"保险公司\",\"menuType\":\"C\",\"orderNum\":10,\"params\":{},\"parentId\":1064,\"path\":\"company\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:07:04', 36);
INSERT INTO `sys_oper_log` VALUES (254, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/company/index\",\"createTime\":\"2024-03-08 01:02:51\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1241,\"menuName\":\"港口\",\"menuType\":\"C\",\"orderNum\":11,\"params\":{},\"parentId\":1064,\"path\":\"company\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:07:08', 45);
INSERT INTO `sys_oper_log` VALUES (255, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/sales_customer/index\",\"createTime\":\"2024-03-06 21:14:49\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1139,\"menuName\":\"销售客户\",\"menuType\":\"C\",\"orderNum\":2,\"params\":{},\"parentId\":1065,\"path\":\"sales_customer\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:07:25', 36);
INSERT INTO `sys_oper_log` VALUES (256, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/payment_bill/index\",\"createTime\":\"2024-03-01 20:25:36\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1097,\"menuName\":\"付款单\",\"menuType\":\"C\",\"orderNum\":2,\"params\":{},\"parentId\":1066,\"path\":\"payment_bill\",\"perms\":\"business:payment_bill:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:07:37', 43);
INSERT INTO `sys_oper_log` VALUES (257, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/receive_bill/index\",\"createTime\":\"2024-03-01 20:26:06\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1115,\"menuName\":\"收款单\",\"menuType\":\"C\",\"orderNum\":3,\"params\":{},\"parentId\":1066,\"path\":\"receive_bill\",\"perms\":\"business:receive_bill:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:07:43', 36);
INSERT INTO `sys_oper_log` VALUES (258, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/manage_fee/index\",\"createTime\":\"2024-03-01 20:25:27\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1091,\"menuName\":\"管理费用\",\"menuType\":\"C\",\"orderNum\":4,\"params\":{},\"parentId\":1066,\"path\":\"manage_fee\",\"perms\":\"business:manage_fee:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:07:53', 52);
INSERT INTO `sys_oper_log` VALUES (259, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/finance_fee/index\",\"createTime\":\"2024-03-01 20:25:18\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1085,\"menuName\":\"财务费用\",\"menuType\":\"C\",\"orderNum\":5,\"params\":{},\"parentId\":1066,\"path\":\"finance_fee\",\"perms\":\"business:finance_fee:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:07:58', 37);
INSERT INTO `sys_oper_log` VALUES (260, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/account_detail/index\",\"createTime\":\"2024-03-01 20:24:49\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1067,\"menuName\":\"账户流水\",\"menuType\":\"C\",\"orderNum\":6,\"params\":{},\"parentId\":1066,\"path\":\"account_detail\",\"perms\":\"business:account_detail:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:08:11', 47);
INSERT INTO `sys_oper_log` VALUES (261, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/supplier/index\",\"createTime\":\"2024-03-08 01:00:01\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1199,\"menuName\":\"供应商\",\"menuType\":\"C\",\"orderNum\":2,\"params\":{},\"parentId\":1062,\"path\":\"supplier\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:08:48', 37);
INSERT INTO `sys_oper_log` VALUES (262, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/finance_company/index\",\"createTime\":\"2024-03-08 01:00:06\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1205,\"menuName\":\"融资单位\",\"menuType\":\"C\",\"orderNum\":3,\"params\":{},\"parentId\":1062,\"path\":\"finance_company\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:09:51', 42);
INSERT INTO `sys_oper_log` VALUES (263, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/storage_company/index\",\"createTime\":\"2024-03-08 01:03:17\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1247,\"menuName\":\"仓储公司\",\"menuType\":\"C\",\"orderNum\":1,\"params\":{},\"parentId\":1063,\"path\":\"storage_company\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:10:05', 37);
INSERT INTO `sys_oper_log` VALUES (264, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/fleet/index\",\"createTime\":\"2024-03-08 01:00:33\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1211,\"menuName\":\"车队\",\"menuType\":\"C\",\"orderNum\":6,\"params\":{},\"parentId\":1064,\"path\":\"fleet\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:10:19', 44);
INSERT INTO `sys_oper_log` VALUES (265, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/ship_company/index\",\"createTime\":\"2024-03-08 01:00:56\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1217,\"menuName\":\"船务公司\",\"menuType\":\"C\",\"orderNum\":7,\"params\":{},\"parentId\":1064,\"path\":\"ship_company\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:10:30', 35);
INSERT INTO `sys_oper_log` VALUES (266, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/proxy_company/index\",\"createTime\":\"2024-03-08 01:01:31\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1223,\"menuName\":\"代理公司\",\"menuType\":\"C\",\"orderNum\":8,\"params\":{},\"parentId\":1064,\"path\":\"proxy_company\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:10:42', 43);
INSERT INTO `sys_oper_log` VALUES (267, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/weight_company/index\",\"createTime\":\"2024-03-08 01:01:54\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1229,\"menuName\":\"衡重公司\",\"menuType\":\"C\",\"orderNum\":9,\"params\":{},\"parentId\":1064,\"path\":\"weight_company\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:10:55', 48);
INSERT INTO `sys_oper_log` VALUES (268, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/policy_company/index\",\"createTime\":\"2024-03-08 01:02:27\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1235,\"menuName\":\"保险公司\",\"menuType\":\"C\",\"orderNum\":10,\"params\":{},\"parentId\":1064,\"path\":\"policy_company\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:11:07', 36);
INSERT INTO `sys_oper_log` VALUES (269, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/port/index\",\"createTime\":\"2024-03-08 01:02:51\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1241,\"menuName\":\"港口\",\"menuType\":\"C\",\"orderNum\":11,\"params\":{},\"parentId\":1064,\"path\":\"port\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:11:24', 42);
INSERT INTO `sys_oper_log` VALUES (270, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '192.168.1.4', '内网IP', '{\"children\":[],\"component\":\"business/finance_company/index\",\"createTime\":\"2024-03-08 01:00:06\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1205,\"menuName\":\"融资单位\",\"menuType\":\"C\",\"orderNum\":3,\"params\":{},\"parentId\":1062,\"path\":\"finance_company\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:12:19', 43);
INSERT INTO `sys_oper_log` VALUES (271, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"business/proxy_company/index\",\"createTime\":\"2024-03-08 01:01:31\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1223,\"menuName\":\"代理公司\",\"menuType\":\"C\",\"orderNum\":8,\"params\":{},\"parentId\":1064,\"path\":\"proxy_company\",\"perms\":\"business:company:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-08 01:14:07', 46);
INSERT INTO `sys_oper_log` VALUES (272, '销售区域', 1, 'com.ruoyi.business.controller.SaleAreaController.add()', 'POST', 1, 'admin', '研发部门', '/business/sales_area', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-09 21:32:33\",\"params\":{},\"saleAreaId\":1000000,\"updateBy\":\"admin\",\"updateTime\":\"2024-03-09 21:32:33\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-09 21:32:33', 86);
INSERT INTO `sys_oper_log` VALUES (273, '公司', 1, 'com.ruoyi.business.controller.CompanyController.add()', 'POST', 1, 'admin', '研发部门', '/business/company', '127.0.0.1', '内网IP', '{\"bankAccount\":\"123456789\",\"bankName\":\"456456456\",\"companyId\":1000000,\"companyNature\":\"1\",\"companyType\":\"0\",\"createBy\":\"admin\",\"createTime\":\"2024-03-09 21:43:59\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-03-09 21:43:59\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-09 21:44:18', 18696);
INSERT INTO `sys_oper_log` VALUES (274, '公司', 1, 'com.ruoyi.business.controller.CompanyController.add()', 'POST', 1, 'admin', '研发部门', '/business/company', '127.0.0.1', '内网IP', '{\"bankAccount\":\"123456789\",\"bankName\":\"456456456\",\"companyId\":1000001,\"companyNature\":\"1\",\"companyType\":\"0\",\"createBy\":\"admin\",\"createTime\":\"2024-03-09 21:44:13\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-03-09 21:44:13\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-09 21:44:31', 18296);
INSERT INTO `sys_oper_log` VALUES (275, '公司', 2, 'com.ruoyi.business.controller.CompanyController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/company', '127.0.0.1', '内网IP', '{\"availableDate\":\"2024-03-11\",\"availableType\":\"1\",\"bankAccount\":\"123456789\",\"bankName\":\"456456456\",\"companyId\":1000000,\"companyNature\":\"1\",\"companyType\":\"0\",\"createBy\":\"admin\",\"createTime\":\"2024-03-09 21:43:59\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-03-09 21:44:44\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-09 21:44:44', 65);
INSERT INTO `sys_oper_log` VALUES (276, '公司', 2, 'com.ruoyi.business.controller.CompanyController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/company', '127.0.0.1', '内网IP', '{\"availableDate\":\"2024-03-11\",\"availableType\":\"1\",\"bankAccount\":\"123456789\",\"bankName\":\"456456456\",\"businessPhone\":\"18000\",\"companyId\":1000000,\"companyNature\":\"1\",\"companyType\":\"0\",\"createBy\":\"admin\",\"createTime\":\"2024-03-09 21:43:59\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-03-09 21:45:18\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-09 21:45:18', 62);
INSERT INTO `sys_oper_log` VALUES (277, '公司', 2, 'com.ruoyi.business.controller.CompanyController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/company', '127.0.0.1', '内网IP', '{\"availableType\":\"1\",\"bankAccount\":\"123456789\",\"bankName\":\"456456456\",\"belong\":\"0\",\"companyId\":1000001,\"companyNature\":\"1\",\"companyType\":\"0\",\"createBy\":\"admin\",\"createTime\":\"2024-03-09 21:44:13\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-03-09 21:45:58\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-09 21:45:59', 69);
INSERT INTO `sys_oper_log` VALUES (278, '公司', 2, 'com.ruoyi.business.controller.CompanyController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/company', '127.0.0.1', '内网IP', '{\"availableDate\":\"2024-03-11\",\"availableType\":\"1\",\"bankAccount\":\"123456789\",\"bankName\":\"456456456\",\"businessPhone\":\"18000\",\"companyId\":1000000,\"companyNature\":\"2\",\"companyType\":\"0\",\"createBy\":\"admin\",\"createTime\":\"2024-03-09 21:43:59\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-03-09 21:46:44\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-09 21:46:44', 61);
INSERT INTO `sys_oper_log` VALUES (279, '公司', 2, 'com.ruoyi.business.controller.CompanyController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/company', '127.0.0.1', '内网IP', '{\"availableDate\":\"2024-03-11\",\"availableType\":\"0\",\"bankAccount\":\"123456789\",\"bankName\":\"456456456\",\"businessPhone\":\"18000\",\"companyId\":1000000,\"companyNature\":\"2\",\"companyType\":\"0\",\"createBy\":\"admin\",\"createTime\":\"2024-03-09 21:43:59\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-03-09 21:46:57\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-09 21:46:57', 67);
INSERT INTO `sys_oper_log` VALUES (280, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/jiayuhua_finance_agreement', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 05:25:59', 360);
INSERT INTO `sys_oper_log` VALUES (281, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"finance_agreement\",\"className\":\"FinanceAgreement\",\"columns\":[{\"capJavaField\":\"FinanceAgreementId\",\"columnComment\":\"协议ID\",\"columnId\":388,\"columnName\":\"finance_agreement_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:35\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"financeAgreementId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":27,\"updateBy\":\"\",\"updateTime\":\"2024-03-11 05:25:59\",\"usableColumn\":false},{\"capJavaField\":\"AgreementNo\",\"columnComment\":\"融资协议号\",\"columnId\":633,\"columnName\":\"agreement_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"\",\"createTime\":\"2024-03-11 05:25:59\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"agreementNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"LIKE\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":27,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"CompanyId\",\"columnComment\":\"融资公司id\",\"columnId\":389,\"columnName\":\"company_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:35\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"companyId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":27,\"updateBy\":\"\",\"updateTime\":\"2024-03-11 05:25:59\",\"usableColumn\":false},{\"capJavaField\":\"CompanyName\",\"columnComment\":\"融资公司名称\",\"columnId\":390,\"columnName\":\"company_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-01 19:53:35\",\"dictType\":\"\",\"edit', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 05:26:15', 322);
INSERT INTO `sys_oper_log` VALUES (282, '公司', 2, 'com.ruoyi.business.controller.CompanyController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/company', '127.0.0.1', '内网IP', '{\"availableDate\":\"2024-03-11\",\"availableType\":\"0\",\"bankAccount\":\"123456789\",\"bankName\":\"456456456\",\"businessPhone\":\"18000\",\"companyId\":1000000,\"companyName\":\"测试融资公司\",\"companyNature\":\"2\",\"companyType\":\"0\",\"createBy\":\"admin\",\"createTime\":\"2024-03-09 21:43:59\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-03-11 05:33:11\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 05:28:10', 49);
INSERT INTO `sys_oper_log` VALUES (283, '融资协议', 1, 'com.ruoyi.business.controller.FinanceAgreementController.add()', 'POST', 1, 'admin', '研发部门', '/business/finance_agreement', '127.0.0.1', '内网IP', '{\"agreementEndDate\":\"2024-03-30\",\"agreementNo\":\"42412314\",\"agreementStartDate\":\"2024-03-01\",\"companyId\":1000000,\"companyName\":\"测试融资公司\",\"createBy\":\"admin\",\"createTime\":\"2024-03-11 05:33:20\",\"financeAgreementId\":1000000,\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-03-11 05:33:20\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 05:28:18', 33);
INSERT INTO `sys_oper_log` VALUES (284, '公司', 2, 'com.ruoyi.business.controller.CompanyController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/company', '127.0.0.1', '内网IP', '{\"availableDate\":\"2024-03-11\",\"availableType\":\"0\",\"bankAccount\":\"123456789\",\"bankName\":\"456456456\",\"businessPhone\":\"18000\",\"companyId\":1000000,\"companyName\":\"测试融资公司\",\"companyNature\":\"2\",\"companyType\":\"0\",\"createBy\":\"admin\",\"createTime\":\"2024-03-09 21:43:59\",\"params\":{},\"responsePersonId\":2,\"responsePersonName\":\"测试用户\",\"updateBy\":\"admin\",\"updateTime\":\"2024-03-11 05:40:04\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 05:35:03', 34);
INSERT INTO `sys_oper_log` VALUES (285, '商品', 1, 'com.ruoyi.business.controller.ProductController.add()', 'POST', 1, 'admin', '研发部门', '/business/product', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-11 20:09:31\",\"params\":{},\"productId\":1000000,\"productName\":\"玉米\",\"updateBy\":\"admin\",\"updateTime\":\"2024-03-11 20:09:31\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 20:04:29', 35);
INSERT INTO `sys_oper_log` VALUES (286, '商品', 1, 'com.ruoyi.business.controller.ProductController.add()', 'POST', 1, 'admin', '研发部门', '/business/product', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-11 20:09:37\",\"params\":{},\"productId\":1000001,\"productName\":\"大米\",\"updateBy\":\"admin\",\"updateTime\":\"2024-03-11 20:09:37\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 20:04:35', 27);
INSERT INTO `sys_oper_log` VALUES (287, '商品', 1, 'com.ruoyi.business.controller.ProductController.add()', 'POST', 1, 'admin', '研发部门', '/business/product', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-11 20:09:43\",\"params\":{},\"productId\":1000002,\"productName\":\"大豆\",\"updateBy\":\"admin\",\"updateTime\":\"2024-03-11 20:09:43\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 20:04:41', 27);
INSERT INTO `sys_oper_log` VALUES (288, '商品', 1, 'com.ruoyi.business.controller.ProductController.add()', 'POST', 1, 'admin', '研发部门', '/business/product', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-11 20:09:49\",\"params\":{},\"productId\":1000003,\"productName\":\"花生\",\"updateBy\":\"admin\",\"updateTime\":\"2024-03-11 20:09:49\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 20:04:46', 27);
INSERT INTO `sys_oper_log` VALUES (289, '销售区域', 1, 'com.ruoyi.business.controller.SaleAreaController.add()', 'POST', 1, 'admin', '研发部门', '/business/sales_area', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-11 20:10:00\",\"params\":{},\"saleAreaId\":1000001,\"saleAreaName\":\"皎漂港\",\"updateBy\":\"admin\",\"updateTime\":\"2024-03-11 20:10:00\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 20:04:57', 30);
INSERT INTO `sys_oper_log` VALUES (290, '销售区域', 2, 'com.ruoyi.business.controller.SaleAreaController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/sales_area', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-09 21:32:33\",\"params\":{},\"saleAreaId\":1000000,\"saleAreaName\":\"舟山港\",\"updateBy\":\"admin\",\"updateTime\":\"2024-03-11 20:10:09\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 20:05:06', 27);
INSERT INTO `sys_oper_log` VALUES (291, '公司', 2, 'com.ruoyi.business.controller.CompanyController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/company', '127.0.0.1', '内网IP', '{\"availableType\":\"1\",\"bankAccount\":\"123456789\",\"bankName\":\"456456456\",\"belong\":\"0\",\"companyId\":1000001,\"companyName\":\"测试供应商\",\"companyNature\":\"1\",\"companyType\":\"0\",\"createBy\":\"admin\",\"createTime\":\"2024-03-09 21:44:13\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-03-11 20:10:22\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 20:05:20', 34);
INSERT INTO `sys_oper_log` VALUES (292, '公司', 3, 'com.ruoyi.business.controller.CompanyController.remove()', 'DELETE', 1, 'admin', '研发部门', '/business/company/1000000', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 20:07:35', 29);
INSERT INTO `sys_oper_log` VALUES (293, '公司', 1, 'com.ruoyi.business.controller.CompanyController.add()', 'POST', 1, 'admin', '研发部门', '/business/company', '127.0.0.1', '内网IP', '{\"companyId\":1000002,\"companyType\":\"0\",\"createBy\":\"admin\",\"createTime\":\"2024-03-11 21:53:34\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-03-11 21:53:34\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 21:53:35', 92);
INSERT INTO `sys_oper_log` VALUES (294, '公司', 3, 'com.ruoyi.business.controller.CompanyController.remove()', 'DELETE', 1, 'admin', '研发部门', '/business/company/1000002', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 21:55:34', 80);
INSERT INTO `sys_oper_log` VALUES (295, '公司', 2, 'com.ruoyi.business.controller.CompanyController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/company', '127.0.0.1', '内网IP', '{\"availableType\":\"1\",\"bankAccount\":\"123456789\",\"bankName\":\"456456456\",\"belong\":\"0\",\"companyId\":1000001,\"companyName\":\"测试供应商\",\"companyNature\":\"1\",\"companyType\":\"0\",\"createBy\":\"admin\",\"createTime\":\"2024-03-09 21:44:13\",\"extra\":\"/profile/upload/2024/03/11/EW166_20240311223923A083.png,/profile/upload/2024/03/11/VV020A_20240311223923A084.png$$/profile/upload/2024/03/11/报价单导入模板(产品编号)测试_20240311223935A085.xlsx\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-03-11 22:39:37\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 22:39:38', 65);
INSERT INTO `sys_oper_log` VALUES (296, '公司', 1, 'com.ruoyi.business.controller.CompanyController.add()', 'POST', 1, 'admin', '研发部门', '/business/company', '127.0.0.1', '内网IP', '{\"availableType\":\"1\",\"bankAccount\":\"123456\",\"companyId\":1000003,\"companyName\":\"test\",\"companyNature\":\"1\",\"companyType\":\"1\",\"createBy\":\"admin\",\"createTime\":\"2024-03-11 22:57:10\",\"extra\":\"/profile/upload/2024/03/11/EW144_20240311225704A086.png$$/profile/upload/2024/03/11/客户导入模板_20240108153614A001_20240311225708A087.xlsx\",\"params\":{},\"responsePersonId\":2,\"responsePersonName\":\"测试用户\",\"updateBy\":\"admin\",\"updateTime\":\"2024-03-11 22:57:10\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 22:57:11', 67);
INSERT INTO `sys_oper_log` VALUES (297, '公司', 1, 'com.ruoyi.business.controller.CompanyController.add()', 'POST', 1, 'admin', '研发部门', '/business/company', '127.0.0.1', '内网IP', '{\"companyId\":1000004,\"companyType\":\"9\",\"createBy\":\"admin\",\"createTime\":\"2024-03-11 23:10:33\",\"extra\":\"/profile/upload/2024/03/11/VV020A_20240311231014A003.png,/profile/upload/2024/03/11/EW166_20240311231014A001.png,/profile/upload/2024/03/11/VV020C_20240311231014A002.png,/profile/upload/2024/03/11/ZK011_20240311231014A004.jpg,/profile/upload/2024/03/11/AS037_20240311231025A006.png,/profile/upload/2024/03/11/AS700_20240311231025A007.jpg$$/profile/upload/2024/03/11/产品导入模板(图片)测试_20240311231031A010.xlsx,/profile/upload/2024/03/11/供应商导入模板_20240108161536A007 (1)_20240311231031A008.xlsx,/profile/upload/2024/03/11/客户导入模板_20240108153614A001_20240311231031A011.xlsx,/profile/upload/2024/03/11/报价单导入模板(产品编号)_20240108162521A009_20240311231031A009.xlsx\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-03-11 23:10:33\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 23:10:34', 142);
INSERT INTO `sys_oper_log` VALUES (298, '公司', 2, 'com.ruoyi.business.controller.CompanyController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/company', '127.0.0.1', '内网IP', '{\"companyId\":1000004,\"companyType\":\"9\",\"createBy\":\"admin\",\"createTime\":\"2024-03-11 23:10:33\",\"extra\":\"/profile/upload/2024/03/11/VV020A_20240311231014A003.png,/profile/upload/2024/03/11/EW166_20240311231014A001.png,/profile/upload/2024/03/11/VV020C_20240311231014A002.png$$/profile/upload/2024/03/11/客户导入模板_20240108153614A001_20240311231031A011.xlsx\",\"params\":{},\"updateBy\":\"admin\",\"updateTime\":\"2024-03-11 23:10:50\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-11 23:10:51', 84);
INSERT INTO `sys_oper_log` VALUES (299, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_outbound_order,jiayuhua_package,jiayuhua_package_exception,jiayuhua_pound,jiayuhua_purchase_order,jiayuhua_quality,jiayuhua_sales_order,jiayuhua_storage_order,jiayuhua_transport\"}', NULL, 0, NULL, '2024-03-12 06:02:37', 498);
INSERT INTO `sys_oper_log` VALUES (300, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/jiayuhua_package', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:08:20', 356);
INSERT INTO `sys_oper_log` VALUES (301, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/jiayuhua_package', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:10:55', 359);
INSERT INTO `sys_oper_log` VALUES (302, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/jiayuhua_pound', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:11:01', 612);
INSERT INTO `sys_oper_log` VALUES (303, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/jiayuhua_quality', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:11:05', 473);
INSERT INTO `sys_oper_log` VALUES (304, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/jiayuhua_package_exception', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:11:20', 359);
INSERT INTO `sys_oper_log` VALUES (305, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_outbound_order,jiayuhua_package,jiayuhua_package_exception,jiayuhua_pound,jiayuhua_purchase_order,jiayuhua_quality,jiayuhua_sales_order,jiayuhua_storage_order,jiayuhua_transport\"}', NULL, 0, NULL, '2024-03-12 06:11:31', 457);
INSERT INTO `sys_oper_log` VALUES (306, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/tool/gen/synchDb/jiayuhua_package', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:13:28', 314);
INSERT INTO `sys_oper_log` VALUES (307, '代码生成', 3, 'com.ruoyi.generator.controller.GenController.remove()', 'DELETE', 1, 'admin', '研发部门', '/tool/gen/38,39,42,40', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:13:43', 108);
INSERT INTO `sys_oper_log` VALUES (308, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_container,jiayuhua_container_exception,jiayuhua_quality,jiayuhua_pound\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:13:53', 1803);
INSERT INTO `sys_oper_log` VALUES (309, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_quality,jiayuhua_pound,jiayuhua_container_exception,jiayuhua_container,jiayuhua_transport,jiayuhua_storage_order,jiayuhua_sales_order,jiayuhua_purchase_order,jiayuhua_outbound_order\"}', NULL, 0, NULL, '2024-03-12 06:14:06', 363);
INSERT INTO `sys_oper_log` VALUES (310, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"business/container/index\",\"createTime\":\"2024-03-08 00:07:33\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1157,\"menuName\":\"集装箱\",\"menuType\":\"C\",\"orderNum\":2,\"params\":{},\"parentId\":1064,\"path\":\"container\",\"perms\":\"business:container:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:15:46', 54);
INSERT INTO `sys_oper_log` VALUES (311, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"\",\"createTime\":\"2024-03-08 00:07:33\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1158,\"menuName\":\"集装箱查询\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":1157,\"path\":\"#\",\"perms\":\"business:container:query\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:15:54', 43);
INSERT INTO `sys_oper_log` VALUES (312, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"\",\"createTime\":\"2024-03-08 00:07:34\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1159,\"menuName\":\"集装箱新增\",\"menuType\":\"F\",\"orderNum\":2,\"params\":{},\"parentId\":1157,\"path\":\"#\",\"perms\":\"business:container:add\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:15:59', 44);
INSERT INTO `sys_oper_log` VALUES (313, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"\",\"createTime\":\"2024-03-08 00:07:34\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1160,\"menuName\":\"集装箱修改\",\"menuType\":\"F\",\"orderNum\":3,\"params\":{},\"parentId\":1157,\"path\":\"#\",\"perms\":\"business:container:edit\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:16:04', 42);
INSERT INTO `sys_oper_log` VALUES (314, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"\",\"createTime\":\"2024-03-08 00:07:34\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1161,\"menuName\":\"集装箱删除\",\"menuType\":\"F\",\"orderNum\":4,\"params\":{},\"parentId\":1157,\"path\":\"#\",\"perms\":\"business:container:remove\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:16:10', 43);
INSERT INTO `sys_oper_log` VALUES (315, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"\",\"createTime\":\"2024-03-08 00:07:34\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1162,\"menuName\":\"集装箱导出\",\"menuType\":\"F\",\"orderNum\":5,\"params\":{},\"parentId\":1157,\"path\":\"#\",\"perms\":\"business:container:export\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:16:16', 42);
INSERT INTO `sys_oper_log` VALUES (316, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"business/container_exception/index\",\"createTime\":\"2024-03-08 00:07:23\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1151,\"menuName\":\"集装箱异常\",\"menuType\":\"C\",\"orderNum\":5,\"params\":{},\"parentId\":1064,\"path\":\"container_exception\",\"perms\":\"business:container_exception:list\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:16:32', 43);
INSERT INTO `sys_oper_log` VALUES (317, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"\",\"createTime\":\"2024-03-08 00:07:23\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1152,\"menuName\":\"集装箱异常查询\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":1151,\"path\":\"#\",\"perms\":\"business:container_exception:query\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:16:40', 42);
INSERT INTO `sys_oper_log` VALUES (318, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"\",\"createTime\":\"2024-03-08 00:07:23\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1153,\"menuName\":\"集装箱异常新增\",\"menuType\":\"F\",\"orderNum\":2,\"params\":{},\"parentId\":1151,\"path\":\"#\",\"perms\":\"business:container_exception:add\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:16:45', 41);
INSERT INTO `sys_oper_log` VALUES (319, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"\",\"createTime\":\"2024-03-08 00:07:23\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1154,\"menuName\":\"集装箱异常修改\",\"menuType\":\"F\",\"orderNum\":3,\"params\":{},\"parentId\":1151,\"path\":\"#\",\"perms\":\"business:container_exception:edit\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:16:50', 42);
INSERT INTO `sys_oper_log` VALUES (320, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"\",\"createTime\":\"2024-03-08 00:07:23\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1155,\"menuName\":\"集装箱异常删除\",\"menuType\":\"F\",\"orderNum\":4,\"params\":{},\"parentId\":1151,\"path\":\"#\",\"perms\":\"business:container_exception:remove\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:16:56', 43);
INSERT INTO `sys_oper_log` VALUES (321, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"\",\"createTime\":\"2024-03-08 00:07:23\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":1156,\"menuName\":\"集装箱异常导出\",\"menuType\":\"F\",\"orderNum\":5,\"params\":{},\"parentId\":1151,\"path\":\"#\",\"perms\":\"business:container_exception:export\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:17:01', 42);
INSERT INTO `sys_oper_log` VALUES (322, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"container\",\"className\":\"Container\",\"columns\":[{\"capJavaField\":\"ContainerId\",\"columnComment\":\"集装箱ID\",\"columnId\":639,\"columnName\":\"container_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 06:13:51\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"containerId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":46,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ContainerNo\",\"columnComment\":\"集装箱编号\",\"columnId\":640,\"columnName\":\"container_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 06:13:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"containerNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":46,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductId\",\"columnComment\":\"商品id\",\"columnId\":641,\"columnName\":\"product_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 06:13:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"productId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":46,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ProductName\",\"columnComment\":\"商品名称\",\"columnId\":642,\"columnName\":\"product_name\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 06:13:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"is', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:18:52', 341);
INSERT INTO `sys_oper_log` VALUES (323, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"container_exception\",\"className\":\"ContainerException\",\"columns\":[{\"capJavaField\":\"ContainerExceptionId\",\"columnComment\":\"集装箱异常ID\",\"columnId\":651,\"columnName\":\"container_exception_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 06:13:51\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"containerExceptionId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":47,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ContainerId\",\"columnComment\":\"集装箱id\",\"columnId\":652,\"columnName\":\"container_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 06:13:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"containerId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":47,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ContainerNo\",\"columnComment\":\"集装箱编号\",\"columnId\":653,\"columnName\":\"container_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 06:13:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"containerNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":47,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ExceptionTitle\",\"columnComment\":\"异常说明\",\"columnId\":654,\"columnName\":\"exception_title\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 06:13:51\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:19:15', 295);
INSERT INTO `sys_oper_log` VALUES (324, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"pound\",\"className\":\"Pound\",\"columns\":[{\"capJavaField\":\"PoundId\",\"columnComment\":\"磅单ID\",\"columnId\":661,\"columnName\":\"pound_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 06:13:52\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"poundId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":48,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ContainerId\",\"columnComment\":\"集装箱ID\",\"columnId\":662,\"columnName\":\"container_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 06:13:52\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"containerId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":48,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ContainerNo\",\"columnComment\":\"集装箱箱号\",\"columnId\":663,\"columnName\":\"container_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 06:13:52\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"containerNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":48,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"PoundNo\",\"columnComment\":\"磅单编号\",\"columnId\":664,\"columnName\":\"pound_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 06:13:52\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:19:24', 422);
INSERT INTO `sys_oper_log` VALUES (325, '代码生成', 2, 'com.ruoyi.generator.controller.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/tool/gen', '127.0.0.1', '内网IP', '{\"businessName\":\"quality\",\"className\":\"Quality\",\"columns\":[{\"capJavaField\":\"QualityId\",\"columnComment\":\"质量ID\",\"columnId\":678,\"columnName\":\"quality_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 06:13:52\",\"dictType\":\"\",\"edit\":false,\"htmlType\":\"input\",\"increment\":true,\"insert\":true,\"isIncrement\":\"1\",\"isInsert\":\"1\",\"isPk\":\"1\",\"isRequired\":\"0\",\"javaField\":\"qualityId\",\"javaType\":\"Long\",\"list\":false,\"params\":{},\"pk\":true,\"query\":false,\"queryType\":\"EQ\",\"required\":false,\"sort\":1,\"superColumn\":false,\"tableId\":49,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ContainerId\",\"columnComment\":\"集装箱id\",\"columnId\":679,\"columnName\":\"container_id\",\"columnType\":\"bigint(20)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 06:13:52\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"containerId\",\"javaType\":\"Long\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":2,\"superColumn\":false,\"tableId\":49,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"ContainerNo\",\"columnComment\":\"集装箱编号\",\"columnId\":680,\"columnName\":\"container_no\",\"columnType\":\"varchar(64)\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 06:13:52\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"0\",\"isQuery\":\"1\",\"isRequired\":\"0\",\"javaField\":\"containerNo\",\"javaType\":\"String\",\"list\":true,\"params\":{},\"pk\":false,\"query\":true,\"queryType\":\"EQ\",\"required\":false,\"sort\":3,\"superColumn\":false,\"tableId\":49,\"updateBy\":\"\",\"usableColumn\":false},{\"capJavaField\":\"Moisture\",\"columnComment\":\"水分\",\"columnId\":681,\"columnName\":\"moisture\",\"columnType\":\"double\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 06:13:52\",\"dictType\":\"\",\"edit\":true,\"htmlType\":\"input\",\"increment\":false,\"insert\":true,\"isEdit\":\"1\",\"isIncrement\":\"0\",\"isInsert\":\"1\",\"isList\":\"1\",\"isPk\":\"', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 06:19:33', 333);
INSERT INTO `sys_oper_log` VALUES (326, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"jiayuhua_quality,jiayuhua_pound,jiayuhua_container_exception,jiayuhua_container,jiayuhua_transport,jiayuhua_storage_order,jiayuhua_sales_order,jiayuhua_purchase_order,jiayuhua_outbound_order\"}', NULL, 0, NULL, '2024-03-12 06:19:46', 435);
INSERT INTO `sys_oper_log` VALUES (327, '拜访记录', 1, 'com.ruoyi.business.controller.VisitController.add()', 'POST', 1, 'admin', '研发部门', '/business/visit_record', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-12 19:03:04\",\"params\":{},\"remark\":\"<p>test</p>\",\"responsePersonId\":2,\"responsePersonName\":\"测试用户\",\"storageAgreementId\":1000000,\"updateBy\":\"admin\",\"updateTime\":\"2024-03-12 19:03:04\",\"visitDate\":\"2024-03-11\",\"visitStatus\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 19:03:05', 93);
INSERT INTO `sys_oper_log` VALUES (328, '拜访记录', 2, 'com.ruoyi.business.controller.VisitController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/visit_record', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-12 19:03:05\",\"params\":{},\"remark\":\"<p>test</p>\",\"responsePersonId\":2,\"responsePersonName\":\"测试用户\",\"storageAgreementId\":1000000,\"updateBy\":\"admin\",\"updateTime\":\"2024-03-12 19:07:19\",\"visitDate\":\"2024-03-15\",\"visitStatus\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 19:07:20', 62);
INSERT INTO `sys_oper_log` VALUES (329, '拜访记录', 2, 'com.ruoyi.business.controller.VisitController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/visit_record', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-12 19:03:05\",\"params\":{},\"remark\":\"<p>test</p>\",\"responsePersonId\":2,\"responsePersonName\":\"测试用户\",\"storageAgreementId\":1000000,\"updateBy\":\"admin\",\"updateTime\":\"2024-03-12 19:07:32\",\"visitDate\":\"2024-03-20\",\"visitStatus\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 19:07:33', 59);
INSERT INTO `sys_oper_log` VALUES (330, '拜访记录', 1, 'com.ruoyi.business.controller.VisitController.add()', 'POST', 1, 'admin', '研发部门', '/business/visit_record', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-12 19:39:12\",\"params\":{},\"remark\":\"<p>test</p>\",\"responsePersonId\":1,\"responsePersonName\":\"管理员\",\"storageAgreementId\":1000001,\"updateBy\":\"admin\",\"updateTime\":\"2024-03-12 19:39:12\",\"visitDate\":\"2024-03-15\",\"visitStatus\":\"1\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 19:39:13', 68);
INSERT INTO `sys_oper_log` VALUES (331, '拜访记录', 2, 'com.ruoyi.business.controller.VisitController.edit()', 'PUT', 1, 'admin', '研发部门', '/business/visit_record', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-12 19:03:05\",\"params\":{},\"remark\":\"<p>test</p>\",\"responsePersonId\":2,\"responsePersonName\":\"测试用户\",\"storageAgreementId\":1000000,\"updateBy\":\"admin\",\"updateTime\":\"2024-03-12 19:39:24\",\"visitDate\":\"2024-03-20\",\"visitStatus\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 19:39:24', 73);
INSERT INTO `sys_oper_log` VALUES (332, '公司', 1, 'com.ruoyi.business.controller.CompanyController.add()', 'POST', 1, 'admin', '研发部门', '/business/company', '127.0.0.1', '内网IP', '{\"bankAccount\":\"2433227867867\",\"bankCreate\":\"123456789\",\"bankName\":\"25557574654\",\"companyId\":1000005,\"companyName\":\"test02\",\"companyNature\":\"0\",\"companyType\":\"0\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 20:22:18\",\"extra\":\"/profile/upload/2024/03/12/VV020C_20240312202215A001.png$$undefined\",\"params\":{},\"registerCapital\":\"5000\",\"registerTime\":\"2023-03-06\",\"responsePersonId\":2,\"responsePersonName\":\"测试用户\",\"taxId\":\"3434323423\",\"updateBy\":\"admin\",\"updateTime\":\"2024-03-12 20:22:18\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 20:22:19', 69);
INSERT INTO `sys_oper_log` VALUES (333, '拜访记录', 1, 'com.ruoyi.business.controller.VisitController.add()', 'POST', 1, 'admin', '研发部门', '/business/visit_record', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-12 20:32:54\",\"params\":{},\"remark\":\"<p>test02</p>\",\"responsePersonId\":1,\"responsePersonName\":\"管理员\",\"storageAgreementId\":1000002,\"updateBy\":\"admin\",\"updateTime\":\"2024-03-12 20:32:54\",\"visitDate\":\"2024-03-14\",\"visitStatus\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 20:32:54', 73);
INSERT INTO `sys_oper_log` VALUES (334, '拜访记录', 1, 'com.ruoyi.business.controller.VisitController.add()', 'POST', 1, 'admin', '研发部门', '/business/visit_record', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-12 20:47:03\",\"params\":{},\"remark\":\"<p>test02</p>\",\"responsePersonId\":1,\"responsePersonName\":\"管理员\",\"storageAgreementId\":1000003,\"updateBy\":\"admin\",\"updateTime\":\"2024-03-12 20:47:03\",\"visitDate\":\"2024-03-16\",\"visitStatus\":\"1\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 20:47:21', 18292);
INSERT INTO `sys_oper_log` VALUES (335, '拜访记录', 1, 'com.ruoyi.business.controller.VisitController.add()', 'POST', 1, 'admin', '研发部门', '/business/visit_record', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"createTime\":\"2024-03-12 20:47:06\",\"params\":{},\"remark\":\"<p>test02</p>\",\"responsePersonId\":1,\"responsePersonName\":\"管理员\",\"storageAgreementId\":1000004,\"updateBy\":\"admin\",\"updateTime\":\"2024-03-12 20:47:06\",\"visitDate\":\"2024-03-16\",\"visitStatus\":\"1\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 20:47:25', 18472);
INSERT INTO `sys_oper_log` VALUES (336, '拜访记录', 1, 'com.ruoyi.business.controller.VisitController.add()', 'POST', 1, 'admin', '研发部门', '/business/visit_record', '127.0.0.1', '内网IP', '{\"companyId\":1000005,\"companyName\":\"test02\",\"createBy\":\"admin\",\"createTime\":\"2024-03-12 22:52:41\",\"params\":{},\"remark\":\"<p>test03</p>\",\"responsePersonId\":2,\"responsePersonName\":\"测试用户\",\"storageAgreementId\":1000005,\"updateBy\":\"admin\",\"updateTime\":\"2024-03-12 22:52:41\",\"visitDate\":\"2024-03-20\",\"visitStatus\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-03-12 22:52:41', 116);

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
INSERT INTO `sys_post` VALUES (1, 'ceo', '董事长', 1, '0', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_post` VALUES (2, 'se', '项目经理', 2, '0', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_post` VALUES (3, 'hr', '人力资源', 3, '0', 'admin', '2024-02-19 07:55:30', '', NULL, '');
INSERT INTO `sys_post` VALUES (4, 'user', '普通员工', 4, '0', 'admin', '2024-02-19 07:55:30', '', NULL, '');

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
INSERT INTO `sys_role` VALUES (1, '超级管理员', 'admin', 1, '1', 1, 1, '0', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '超级管理员');
INSERT INTO `sys_role` VALUES (2, '普通角色', 'common', 2, '2', 1, 1, '0', '0', 'admin', '2024-02-19 07:55:30', '', NULL, '普通角色');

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
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 103, 'admin', '管理员', '00', 'ry@163.com', '15888888888', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '192.168.1.5', '2024-03-13 08:55:09', 'admin', '2024-02-19 07:55:30', '', '2024-03-13 08:50:05', '管理员');
INSERT INTO `sys_user` VALUES (2, 105, 'test', '测试用户', '00', 'hongru.super@gmail.com', '15666666666', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2024-02-19 07:55:30', 'admin', '2024-02-19 07:55:30', '', NULL, '测试员');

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
