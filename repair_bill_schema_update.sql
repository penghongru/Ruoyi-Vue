-- =============================================
-- 维修单表结构变更SQL脚本
-- 支持维修单状态流转与业务流程需求
-- MySQL 5.7 兼容版本
-- 创建时间: 2025-09-10
-- =============================================

-- 1. 为 bs_repair_bill 表添加新字段
-- 注意：bill_type 字段已存在，需要修改其用途和注释
ALTER TABLE `bs_repair_bill`
MODIFY COLUMN `bill_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'tenant' COMMENT '单据类型：tenant-维修单，beiteng-再维修单',
ADD COLUMN `approval_id` bigint NULL DEFAULT NULL COMMENT '审批单ID' AFTER `repair_status`,
ADD COLUMN `approval_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审批流程类型：custom-客户自定义，fixed-固定流程' AFTER `approval_id`,
ADD COLUMN `audit_stage` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '固定审核阶段：audit1/audit2/audit3/audit4' AFTER `approval_type`,
ADD COLUMN `source_repair_id` bigint NULL DEFAULT NULL COMMENT '来源维修单ID（再维修单使用）' AFTER `audit_stage`,
ADD COLUMN `rejection_reason` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '验收失败原因' AFTER `check_description`;

-- 2. 修改现有字段注释，完善状态定义
ALTER TABLE `bs_repair_bill`
MODIFY COLUMN `repair_status` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '维修状态：待派工/配件申请中/已派工/维修实施中/客户验收/已完成/已取消',
MODIFY COLUMN `dispatch_approval_status` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '派工审核状态：待审核/审核中/审核通过/审核驳回',
MODIFY COLUMN `part_approval_status` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '配件审核状态：无需配件/配件申请中/配件已到货';

-- 3. 添加索引优化查询性能
ALTER TABLE `bs_repair_bill`
ADD INDEX `idx_bs_repair_bill_approval_id` (`approval_id` ASC) USING BTREE COMMENT '审批单ID索引',
ADD INDEX `idx_bs_repair_bill_source_repair_id` (`source_repair_id` ASC) USING BTREE COMMENT '来源维修单ID索引',
ADD INDEX `idx_bs_repair_bill_status_type` (`repair_status` ASC, `bill_type` ASC) USING BTREE COMMENT '状态和类型组合索引',
ADD INDEX `idx_bs_repair_bill_audit_stage` (`audit_stage` ASC) USING BTREE COMMENT '审核阶段索引';

-- 4. 更新现有数据，设置默认值
UPDATE `bs_repair_bill` SET `bill_type` = 'tenant' WHERE `bill_type` IS NULL OR `bill_type` = '';

-- 5. 创建维修单状态流转日志表（可选，用于追踪状态变更历史）
DROP TABLE IF EXISTS `bs_repair_bill_status_log`;
CREATE TABLE `bs_repair_bill_status_log` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `repair_bill_id` bigint NOT NULL COMMENT '维修单ID',
  `repair_bill_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '维修单号',
  `from_status` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '原状态',
  `to_status` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '目标状态',
  `operation_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '操作类型：cancel/dispatch/approve/complete/accept/reject',
  `operation_reason` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作原因',
  `operator_id` bigint NULL DEFAULT NULL COMMENT '操作人ID',
  `operator_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人姓名',
  `operation_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  `remark` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_repair_bill_status_log_repair_id` (`repair_bill_id` ASC) USING BTREE,
  INDEX `idx_repair_bill_status_log_operation_time` (`operation_time` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '维修单状态流转日志表' ROW_FORMAT = DYNAMIC;

-- 6. 在基础数据模块审批配置中添加派工审批配置（需要手动配置）
-- 注意：此部分需要在系统管理界面手动添加，SQL仅作为参考
/*
INSERT INTO `sys_dict_type` VALUES 
(NULL, '派工审批配置', 'dispatch_approval_config', '0', 'admin', NOW(), 'admin', NOW(), '派工审批流程配置');

INSERT INTO `sys_dict_data` VALUES 
(NULL, 1, '派工审批', 'dispatch_approval', 'dispatch_approval_config', '', '', 'Y', '0', 'admin', NOW(), 'admin', NOW(), '派工审批流程');
*/

-- 7. 维修单配件关联表已存在：bs_maintenance_consume
-- 无需创建新表，使用现有的 bs_maintenance_consume 表

-- 8. 验证表结构变更
-- 查看 bs_repair_bill 表结构
-- DESC bs_repair_bill;

-- 9. 数据完整性约束（可选）
-- 添加外键约束（根据实际需要决定是否启用）
/*
ALTER TABLE `bs_repair_bill`
ADD CONSTRAINT `fk_repair_bill_source` FOREIGN KEY (`source_repair_id`) REFERENCES `bs_repair_bill` (`id`) ON DELETE SET NULL ON UPDATE CASCADE;

-- 注意：配件关联使用现有的 bs_maintenance_consume 表，如需外键约束请根据实际表结构调整
*/

-- =============================================
-- 变更说明：
-- 1. 修改了现有 bill_type 字段用途，用于区分维修单和再维修单
-- 2. 添加了审批流程相关字段 approval_id, approval_type, audit_stage
-- 3. 添加了再维修单来源追踪字段 source_repair_id
-- 4. 添加了验收失败原因字段 rejection_reason
-- 5. 完善了现有状态字段的注释说明
-- 6. 创建了状态流转日志表用于审计
-- 7. 使用现有的维修单配件关联表 bs_maintenance_consume
-- 8. 添加了相关索引优化查询性能
-- 9. 更新了现有数据的默认值
--
-- 字段映射说明：
-- - bill_type: 复用现有字段，tenant=维修单, beiteng=再维修单
-- - dispatch_approval_status: 现有字段，用于派工审核状态
-- - part_approval_status: 现有字段，用于配件审核状态
-- - repair_status: 现有字段，主要的维修状态流转字段
-- =============================================
