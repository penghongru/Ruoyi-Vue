-- ----------------------------
-- 设计单模块数据库结构
-- ----------------------------

-- 设计单主表
DROP TABLE IF EXISTS `cy_design_order`;
CREATE TABLE `cy_design_order`
(
    `id`              bigint(20) UNSIGNED                                          NOT NULL AUTO_INCREMENT COMMENT '编号',
    `code`            varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设计单号',
    `quotation_id`    bigint(20) UNSIGNED                                          NULL DEFAULT NULL COMMENT '定制核价单编号',
    `order_id`        bigint(20) UNSIGNED                                          NULL DEFAULT NULL COMMENT '订单编号',
    `business_user`   varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '业务员',
    `delivery_method` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '出货方式',
    `receiver`        varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '接单人',
    `design_date`     date                                                         NULL DEFAULT NULL COMMENT '设计日期',
    `status`          varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '设计中' COMMENT '状态',
    `remark`          text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci        NULL COMMENT '备注',
    `metadata`        json                                                         NULL COMMENT '拓展元数据',
    `tenant_id`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户id',
    `version`         bigint(20) UNSIGNED                                          NULL DEFAULT 0 COMMENT '乐观锁版本号',
    `del_flag`        char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci     NULL DEFAULT '0' COMMENT '删除标记: 0-正常;2-删除',
    `create_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建人',
    `create_time`     datetime                                                     NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新人',
    `update_time`     datetime                                                     NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `uk_code` (`code`) USING BTREE,
    INDEX `idx_quotation_id` (`quotation_id`) USING BTREE,
    INDEX `idx_order_id` (`order_id`) USING BTREE,
    INDEX `idx_status` (`status`) USING BTREE,
    INDEX `idx_create_time` (`create_time`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '设计单主表'
  ROW_FORMAT = Dynamic;

-- 设计单明细表
DROP TABLE IF EXISTS `cy_design_order_item`;
CREATE TABLE `cy_design_order_item`
(
    `id`                 bigint(20) UNSIGNED                                            NOT NULL AUTO_INCREMENT COMMENT '编号',
    `design_order_id`    bigint(20) UNSIGNED                                            NULL DEFAULT NULL COMMENT '设计单编号',
    `product_id`         bigint(20)                                                     NULL DEFAULT NULL COMMENT '产品编号',
    `spec_modal`         varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT NULL COMMENT '规格模版',
    `product_name`       varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT NULL COMMENT '产品名称',
    `name`               varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT NULL COMMENT '名称',
    `settle`             text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci          NULL COMMENT '配置',
    `quantity`           bigint(20)                                                     NULL DEFAULT NULL COMMENT '数量',
    `total_price`        decimal(12, 2)                                                 NULL DEFAULT NULL COMMENT '总价',
    `product_params`     varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产品参数',
    `product_type`       varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '产品类型',
    `production_process` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NULL DEFAULT NULL COMMENT '生产工序配置',
    `status`             varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT '设计中' COMMENT '状态',
    `remark`             text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci          NULL COMMENT '备注',
    `metadata`           json                                                           NULL COMMENT '拓展元数据',
    `tenant_id`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT NULL COMMENT '租户id',
    `version`            bigint(20) UNSIGNED                                            NULL DEFAULT 0 COMMENT '乐观锁版本号',
    `del_flag`           char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci       NULL DEFAULT '0' COMMENT '删除标记: 0-正常;2-删除',
    `create_by`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT '' COMMENT '创建人',
    `create_time`        datetime                                                       NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`          varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NULL DEFAULT '' COMMENT '更新人',
    `update_time`        datetime                                                       NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    INDEX `idx_design_order_id` (`design_order_id`) USING BTREE,
    INDEX `idx_product_id` (`product_id`) USING BTREE,
    INDEX `idx_status` (`status`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_general_ci COMMENT = '设计单明细表'
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- 字典数据配置
-- ----------------------------

-- 设计单状态字典类型
INSERT INTO `sys_dict_type`
VALUES (NULL, '设计单状态', 'cy_design_order_status', '0', 'admin', now(), '', NULL, '设计单状态列表');

-- 获取设计单状态字典类型ID
SET @design_order_status_dict_type_id = LAST_INSERT_ID();

-- 设计单状态字典数据
INSERT INTO `sys_dict_data`
VALUES (NULL, 1, '设计中', '设计中', 'cy_design_order_status', '', 'primary', 'N', '0', 'admin', now(), '', NULL,
        '设计中状态');
INSERT INTO `sys_dict_data`
VALUES (NULL, 2, '设计完成', '设计完成', 'cy_design_order_status', '', 'success', 'N', '0', 'admin', now(), '', NULL,
        '设计完成状态');
INSERT INTO `sys_dict_data`
VALUES (NULL, 3, '已取消', '已取消', 'cy_design_order_status', '', 'danger', 'N', '0', 'admin', now(), '', NULL,
        '已取消状态');

-- 生产工序字典类型
INSERT INTO `sys_dict_type`
VALUES (NULL, '生产工序', 'cy_production_process', '0', 'admin', now(), '', NULL, '生产工序类型列表');

-- 获取生产工序字典类型ID
SET @production_process_dict_type_id = LAST_INSERT_ID();

-- 生产工序字典数据
INSERT INTO `sys_dict_data`
VALUES (NULL, 1, '滚扎', '滚扎', 'cy_production_process', '', 'default', 'N', '0', 'admin', now(), '', NULL,
        '滚扎工艺');
INSERT INTO `sys_dict_data`
VALUES (NULL, 2, '冲压', '冲压', 'cy_production_process', '', 'default', 'N', '0', 'admin', now(), '', NULL,
        '冲压工艺');
INSERT INTO `sys_dict_data`
VALUES (NULL, 3, '剪板', '剪板', 'cy_production_process', '', 'default', 'N', '0', 'admin', now(), '', NULL,
        '剪板工艺');
INSERT INTO `sys_dict_data`
VALUES (NULL, 4, '折弯', '折弯', 'cy_production_process', '', 'default', 'N', '0', 'admin', now(), '', NULL,
        '折弯工艺');
INSERT INTO `sys_dict_data`
VALUES (NULL, 5, '激光切割', '激光切割', 'cy_production_process', '', 'default', 'N', '0', 'admin', now(), '', NULL,
        '激光切割工艺');
INSERT INTO `sys_dict_data`
VALUES (NULL, 6, '焊接', '焊接', 'cy_production_process', '', 'default', 'N', '0', 'admin', now(), '', NULL,
        '焊接工艺');
INSERT INTO `sys_dict_data`
VALUES (NULL, 7, '喷涂', '喷涂', 'cy_production_process', '', 'default', 'N', '0', 'admin', now(), '', NULL,
        '喷涂工艺');