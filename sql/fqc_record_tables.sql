-- =============================================
-- FQC不良记录模块数据库表结构
-- 创建时间: 2025-09-30
-- 说明: 包含FQC不良记录主表和子表
-- =============================================

-- ----------------------------
-- 1. FQC不良记录主表 (bs_fqc_record)
-- ----------------------------
DROP TABLE IF EXISTS `bs_fqc_record`;
CREATE TABLE `bs_fqc_record`
(
    `id`                BIGINT AUTO_INCREMENT COMMENT '编号',
    `code`              VARCHAR(64)                           NULL COMMENT 'FQC记录编号',
    `customer_id`       BIGINT                                NULL COMMENT '客户编号',
    `customer_name`     VARCHAR(64)                           NULL COMMENT '客户名称',
    `agent_id`          BIGINT                                NULL COMMENT '代理商编号',
    `agent_name`        VARCHAR(64)                           NULL COMMENT '代理商名称',
    `record_day`        DATETIME                              NULL COMMENT '日期',
    `approval_status`   VARCHAR(64)                           NULL COMMENT '审批状态',
    `approval_order_id` BIGINT                                NULL COMMENT '关联的审批单ID',
    `del_flag`          CHAR        DEFAULT '0'               NULL COMMENT '删除标志（0代表存在 2代表删除）',
    `create_by`         VARCHAR(64) DEFAULT ''                NULL COMMENT '创建者',
    `create_time`       DATETIME    DEFAULT CURRENT_TIMESTAMP NULL COMMENT '创建时间',
    `update_by`         VARCHAR(64) DEFAULT ''                NULL COMMENT '更新者',
    `update_time`       DATETIME    DEFAULT CURRENT_TIMESTAMP NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `remark`            VARCHAR(500)                          NULL COMMENT '备注',
    PRIMARY KEY (`id`),
    UNIQUE KEY `code` (`code`),
    KEY `idx_approval_order_id` (`approval_order_id`),
    KEY `idx_customer_id` (`customer_id`),
    KEY `idx_agent_id` (`agent_id`),
    KEY `idx_record_day` (`record_day`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_general_ci
  ROW_FORMAT = DYNAMIC COMMENT ='FQC不良记录表';

-- ----------------------------
-- 2. FQC不良记录子表 (bs_fqc_record_item)
-- ----------------------------
DROP TABLE IF EXISTS `bs_fqc_record_item`;
CREATE TABLE `bs_fqc_record_item`
(
    `id`                    BIGINT AUTO_INCREMENT COMMENT '编号',
    `fqc_record_id`         BIGINT                                 NOT NULL COMMENT 'FQC主表ID',
    `finished_product_id`   BIGINT                                 NOT NULL COMMENT '产成品ID',
    `finished_product_code` VARCHAR(64)                            NOT NULL COMMENT '产成品编号',
    `finished_product_name` VARCHAR(128)                           NOT NULL COMMENT '产成品名称',
    `spec`                  VARCHAR(128) DEFAULT ''                NULL COMMENT '规格',
    `quantity`              DECIMAL(10, 2)                         NOT NULL COMMENT '不良数量',
    `total_value`           DECIMAL(12, 2)                         NOT NULL COMMENT '总数量',
    `del_flag`              CHAR         DEFAULT '0'               NULL COMMENT '删除标志（0代表存在 2代表删除）',
    `create_by`             VARCHAR(64)  DEFAULT ''                NULL COMMENT '创建者',
    `create_time`           DATETIME     DEFAULT CURRENT_TIMESTAMP NULL COMMENT '创建时间',
    `update_by`             VARCHAR(64)  DEFAULT ''                NULL COMMENT '更新者',
    `update_time`           DATETIME     DEFAULT CURRENT_TIMESTAMP NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `remark`                VARCHAR(500)                           NULL COMMENT '备注',
    PRIMARY KEY (`id`),
    KEY `idx_fqc_record_id` (`fqc_record_id`) COMMENT 'FQC记录ID索引',
    KEY `idx_finished_product_id` (`finished_product_id`) COMMENT '产成品ID索引'
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_general_ci
  ROW_FORMAT = DYNAMIC COMMENT ='FQC不良记录子表';

-- ----------------------------
-- 说明：
-- 1. 主表索引已修正，包含常用查询字段的索引
-- 2. 子表索引已修正，idx_fqc_record_id 对应 fqc_record_id 字段
-- 3. 所有表都包含标准的审计字段（create_by, create_time, update_by, update_time）
-- 4. 字符集统一使用 utf8mb4，排序规则为 utf8mb4_general_ci
-- 5. 审批状态字段用于与审批流程集成
-- ----------------------------

