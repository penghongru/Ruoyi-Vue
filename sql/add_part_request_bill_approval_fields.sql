-- =============================================
-- 配件申请单审批流程字段添加脚本
-- 创建时间: 2025-01-15
-- 说明: 为bs_part_request_bill表添加审批流程相关字段
-- 执行前请先备份数据库！
-- =============================================

-- ----------------------------
-- 1. 为配件申请单表添加审批流程字段
-- ----------------------------
ALTER TABLE `bs_part_request_bill` 
ADD COLUMN `approval_stage` varchar(32) DEFAULT 'sales_review' COMMENT '审批阶段（sales_review-销售审核,service_review-客服审核,finance_review-财务审核,warehouse_out-配件出库）' AFTER `part_status`,
ADD COLUMN `approval_status` varchar(32) DEFAULT 'pending' COMMENT '审批状态（pending-待审批,processing-审批中,approved-审批通过,rejected-审批拒绝,completed-已完成）' AFTER `approval_stage`,
ADD COLUMN `total_amount` decimal(10,2) DEFAULT 0.00 COMMENT '配件总费用金额' AFTER `approval_status`,
ADD COLUMN `sales_reviewer_id` bigint(20) DEFAULT NULL COMMENT '销售审核人ID' AFTER `total_amount`,
ADD COLUMN `sales_reviewer_name` varchar(64) DEFAULT NULL COMMENT '销售审核人姓名' AFTER `sales_reviewer_id`,
ADD COLUMN `sales_review_time` datetime DEFAULT NULL COMMENT '销售审核时间' AFTER `sales_reviewer_name`,
ADD COLUMN `sales_review_opinion` varchar(500) DEFAULT NULL COMMENT '销售审核意见' AFTER `sales_review_time`,
ADD COLUMN `service_reviewer_id` bigint(20) DEFAULT NULL COMMENT '客服审核人ID' AFTER `sales_review_opinion`,
ADD COLUMN `service_reviewer_name` varchar(64) DEFAULT NULL COMMENT '客服审核人姓名' AFTER `service_reviewer_id`,
ADD COLUMN `service_review_time` datetime DEFAULT NULL COMMENT '客服审核时间' AFTER `service_reviewer_name`,
ADD COLUMN `service_review_opinion` varchar(500) DEFAULT NULL COMMENT '客服审核意见' AFTER `service_review_time`,
ADD COLUMN `finance_reviewer_id` bigint(20) DEFAULT NULL COMMENT '财务审核人ID' AFTER `service_review_opinion`,
ADD COLUMN `finance_reviewer_name` varchar(64) DEFAULT NULL COMMENT '财务审核人姓名' AFTER `finance_reviewer_id`,
ADD COLUMN `finance_review_time` datetime DEFAULT NULL COMMENT '财务审核时间' AFTER `finance_reviewer_name`,
ADD COLUMN `finance_review_opinion` varchar(500) DEFAULT NULL COMMENT '财务审核意见' AFTER `finance_review_time`,
ADD COLUMN `warehouse_operator_id` bigint(20) DEFAULT NULL COMMENT '出库操作人ID' AFTER `finance_review_opinion`,
ADD COLUMN `warehouse_operator_name` varchar(64) DEFAULT NULL COMMENT '出库操作人姓名' AFTER `warehouse_operator_id`,
ADD COLUMN `warehouse_out_time` datetime DEFAULT NULL COMMENT '出库时间' AFTER `warehouse_operator_name`,
ADD COLUMN `warehouse_out_opinion` varchar(500) DEFAULT NULL COMMENT '出库备注' AFTER `warehouse_out_time`,
ADD COLUMN `fault_description` text DEFAULT NULL COMMENT '故障描述' AFTER `warehouse_out_opinion`,
ADD COLUMN `fault_images` text DEFAULT NULL COMMENT '故障图片（JSON格式存储）' AFTER `fault_description`;

-- ----------------------------
-- 2. 为配件申请单表添加索引
-- ----------------------------
ALTER TABLE `bs_part_request_bill` 
ADD INDEX `idx_approval_stage` (`approval_stage`),
ADD INDEX `idx_approval_status` (`approval_status`),
ADD INDEX `idx_total_amount` (`total_amount`),
ADD INDEX `idx_sales_reviewer_id` (`sales_reviewer_id`),
ADD INDEX `idx_service_reviewer_id` (`service_reviewer_id`),
ADD INDEX `idx_finance_reviewer_id` (`finance_reviewer_id`),
ADD INDEX `idx_warehouse_operator_id` (`warehouse_operator_id`);

-- ----------------------------
-- 3. 创建配件申请单明细表
-- ----------------------------
DROP TABLE IF EXISTS `bs_part_request_bill_detail`;
CREATE TABLE `bs_part_request_bill_detail` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `part_request_bill_id` bigint(20) NOT NULL COMMENT '配件申请单ID',
  `part_code` varchar(64) DEFAULT NULL COMMENT '配件编码',
  `part_name` varchar(200) NOT NULL COMMENT '配件名称',
  `part_model` varchar(100) DEFAULT NULL COMMENT '配件型号',
  `part_brand` varchar(100) DEFAULT NULL COMMENT '配件品牌',
  `quantity` int(11) NOT NULL DEFAULT 1 COMMENT '申请数量',
  `unit_price` decimal(10,2) DEFAULT 0.00 COMMENT '单价',
  `total_price` decimal(10,2) DEFAULT 0.00 COMMENT '总价',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_part_request_bill_id` (`part_request_bill_id`),
  KEY `idx_part_code` (`part_code`),
  KEY `idx_part_name` (`part_name`),
  CONSTRAINT `fk_part_request_bill_detail_bill_id` FOREIGN KEY (`part_request_bill_id`) REFERENCES `bs_part_request_bill` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='配件申请单明细表';

-- ----------------------------
-- 4. 创建配件申请单状态流转日志表
-- ----------------------------
DROP TABLE IF EXISTS `bs_part_request_bill_status_log`;
CREATE TABLE `bs_part_request_bill_status_log` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `part_request_bill_id` bigint(20) NOT NULL COMMENT '配件申请单ID',
  `part_request_bill_code` varchar(64) DEFAULT NULL COMMENT '配件申请单号',
  `from_stage` varchar(32) DEFAULT NULL COMMENT '原审批阶段',
  `to_stage` varchar(32) DEFAULT NULL COMMENT '目标审批阶段',
  `from_status` varchar(32) DEFAULT NULL COMMENT '原审批状态',
  `to_status` varchar(32) DEFAULT NULL COMMENT '目标审批状态',
  `operator_id` bigint(20) DEFAULT NULL COMMENT '操作人ID',
  `operator_name` varchar(64) DEFAULT NULL COMMENT '操作人姓名',
  `operation_type` varchar(32) NOT NULL COMMENT '操作类型（approve-通过,reject-驳回,return-退回,complete-完成）',
  `opinion` varchar(500) DEFAULT NULL COMMENT '操作意见',
  `operation_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_part_request_bill_id` (`part_request_bill_id`),
  KEY `idx_part_request_bill_code` (`part_request_bill_code`),
  KEY `idx_operator_id` (`operator_id`),
  KEY `idx_operation_type` (`operation_type`),
  KEY `idx_operation_time` (`operation_time`),
  CONSTRAINT `fk_part_request_status_log_bill_id` FOREIGN KEY (`part_request_bill_id`) REFERENCES `bs_part_request_bill` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='配件申请单状态流转日志表';

-- ----------------------------
-- 5. 更新现有数据的默认值
-- ----------------------------
UPDATE `bs_part_request_bill` 
SET 
  `approval_stage` = 'sales_review',
  `approval_status` = 'pending',
  `total_amount` = 0.00
WHERE `approval_stage` IS NULL;

-- ----------------------------
-- 6. 验证字段添加成功
-- ----------------------------
SELECT 
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME = 'bs_part_request_bill'
    AND COLUMN_NAME IN ('approval_stage', 'approval_status', 'total_amount', 'fault_description', 'fault_images')
ORDER BY ORDINAL_POSITION;

-- ----------------------------
-- 7. 验证索引创建
-- ----------------------------
SHOW INDEX FROM bs_part_request_bill WHERE Key_name LIKE 'idx_approval%' OR Key_name LIKE 'idx_total_amount';

-- ----------------------------
-- 8. 验证新表创建
-- ----------------------------
DESC bs_part_request_bill_detail;
DESC bs_part_request_bill_status_log;

-- ----------------------------
-- 9. 测试数据查询
-- ----------------------------
SELECT id, code, approval_stage, approval_status, total_amount, create_time 
FROM bs_part_request_bill 
LIMIT 5;

-- ----------------------------
-- 说明
-- ----------------------------
/*
审批流程说明：

1. 审批阶段 (approval_stage)：
   - sales_review: 销售审核（故障设备所属渠道伙伴/终端客户的销售人员审批）
   - service_review: 客服审核（客服专员添加配件明细）
   - finance_review: 财务审核（费用超过1000元时需要）
   - warehouse_out: 配件出库（配件库存管理员操作）

2. 审批状态 (approval_status)：
   - pending: 待审批
   - processing: 审批中
   - approved: 审批通过
   - rejected: 审批拒绝
   - completed: 已完成

3. 流程规则：
   - 审核1被驳回：修改状态为'已驳回'
   - 后续流程被驳回：返回上一流程
   - 费用超过1000元：需要财务审核
   - 费用低于1000元：跳过财务审核

4. 相关表：
   - bs_part_request_bill: 主表，存储申请单基本信息和审批状态
   - bs_part_request_bill_detail: 明细表，存储配件明细信息
   - bs_part_request_bill_status_log: 日志表，记录状态流转过程
*/
