-- =============================================
-- 产值上报需求优化 - 数据库脚本
-- 创建时间: 2025-08-09
-- 说明: 新建产成品库和产值记录子表，优化产值上报功能
-- =============================================

-- ----------------------------
-- 1. 产成品库表
-- ----------------------------
DROP TABLE IF EXISTS `bs_finished_product`;
CREATE TABLE `bs_finished_product` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产成品编号',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产成品名称',
  `spec` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '规格',
  `market_price` decimal(10, 2) NOT NULL COMMENT '市场价',
  `customer_id` bigint(20) NULL DEFAULT NULL COMMENT '客户编号',
  `customer_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '客户名称',
  `agent_id` bigint(20) NULL DEFAULT NULL COMMENT '代理商编号',
  `agent_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '代理商名称',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_code`(`code`) USING BTREE COMMENT '产成品编号唯一索引',
  INDEX `idx_customer_id`(`customer_id`) USING BTREE COMMENT '客户ID索引',
  INDEX `idx_agent_id`(`agent_id`) USING BTREE COMMENT '代理商ID索引'
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '产成品库表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- 2. 产值记录子表
-- ----------------------------
DROP TABLE IF EXISTS `bs_production_record_item`;
CREATE TABLE `bs_production_record_item` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `production_record_id` bigint(20) NOT NULL COMMENT '产值记录主表ID',
  `finished_product_id` bigint(20) NOT NULL COMMENT '产成品ID',
  `finished_product_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产成品编号',
  `finished_product_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产成品名称',
  `spec` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '规格',
  `market_price` decimal(10, 2) NOT NULL COMMENT '市场价',
  `quantity` decimal(10, 2) NOT NULL COMMENT '数量',
  `total_value` decimal(12, 2) NOT NULL COMMENT '小计金额',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_production_record_id`(`production_record_id`) USING BTREE COMMENT '产值记录ID索引',
  INDEX `idx_finished_product_id`(`finished_product_id`) USING BTREE COMMENT '产成品ID索引',
  CONSTRAINT `fk_production_record_item_record` FOREIGN KEY (`production_record_id`) REFERENCES `bs_production_record` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_production_record_item_product` FOREIGN KEY (`finished_product_id`) REFERENCES `bs_finished_product` (`id`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '产值记录子表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- 3. 产成品库测试数据
-- ----------------------------
INSERT INTO `bs_finished_product` VALUES 
(1, 'CP001', '贝腾模芯干燥机', 'BTGMXD336-A', 25000.00, 351234261626949, '深圳市贝腾科技有限公司', NULL, NULL, '0', 'admin', CURRENT_TIMESTAMP(), 'admin', CURRENT_TIMESTAMP(), '标准型模芯干燥机'),
(2, 'CP002', '贝腾一体机', 'BTGMXD465-B', 35000.00, 351234261626949, '深圳市贝腾科技有限公司', NULL, NULL, '0', 'admin', CURRENT_TIMESTAMP(), 'admin', CURRENT_TIMESTAMP(), '高效型一体机'),
(3, 'CP003', '智能水表', 'DN-50-40', 1200.00, 351234261626949, '深圳市贝腾科技有限公司', NULL, NULL, '0', 'admin', CURRENT_TIMESTAMP(), 'admin', CURRENT_TIMESTAMP(), '智能水表设备'),
(4, 'CP004', '单相电子式电能表', 'DDS4921', 800.00, 351234261626949, '深圳市贝腾科技有限公司', NULL, NULL, '0', 'admin', CURRENT_TIMESTAMP(), 'admin', CURRENT_TIMESTAMP(), '单相电能表'),
(5, 'CP005', '贝腾热式流量计', 'BTLLJ-001', 3500.00, 351234261626949, '深圳市贝腾科技有限公司', NULL, NULL, '0', 'admin', CURRENT_TIMESTAMP(), 'admin', CURRENT_TIMESTAMP(), '热式流量计'),
(6, 'CP006', '压缩空气过滤器', 'BTGLQ-002', 1500.00, 351234261626949, '深圳市贝腾科技有限公司', NULL, NULL, '0', 'admin', CURRENT_TIMESTAMP(), 'admin', CURRENT_TIMESTAMP(), '高效过滤器'),
(7, 'CP007', '智能控制器', 'BTKZQ-003', 2800.00, 351234261626949, '深圳市贝腾科技有限公司', NULL, NULL, '0', 'admin', CURRENT_TIMESTAMP(), 'admin', CURRENT_TIMESTAMP(), '智能控制设备'),
(8, 'CP008', '压力传感器', 'BTCGQ-004', 650.00, 351234261626949, '深圳市贝腾科技有限公司', NULL, NULL, '0', 'admin', CURRENT_TIMESTAMP(), 'admin', CURRENT_TIMESTAMP(), '高精度压力传感器'),
(9, 'CP009', '温度传感器', 'BTWDCGQ-005', 450.00, 351234261626949, '深圳市贝腾科技有限公司', NULL, NULL, '0', 'admin', CURRENT_TIMESTAMP(), 'admin', CURRENT_TIMESTAMP(), '温度检测传感器'),
(10, 'CP010', '配套管件', 'BTGJ-006', 200.00, 351234261626949, '深圳市贝腾科技有限公司', NULL, NULL, '0', 'admin', CURRENT_TIMESTAMP(), 'admin', CURRENT_TIMESTAMP(), '标准配套管件');

-- ----------------------------
-- 4. 产成品库菜单SQL
-- ----------------------------
-- 主菜单
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
VALUES('产成品库', '2005', '16', 'finished_product', 'basic/finished_product/index', 1, 0, 'C', '0', '0', 'basic:finished_product:list', '#', 'admin', CURRENT_TIMESTAMP(), '', NULL, '产成品库菜单');

-- 获取主菜单ID
SET @parentId = LAST_INSERT_ID();

-- 按钮权限
INSERT INTO sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark) VALUES
('产成品库查询', @parentId, 1, '#', '', 1, 0, 'F', '0', '0', 'basic:finished_product:query', '#', 'admin', CURRENT_TIMESTAMP(), '', NULL, ''),
('产成品库新增', @parentId, 2, '#', '', 1, 0, 'F', '0', '0', 'basic:finished_product:add', '#', 'admin', CURRENT_TIMESTAMP(), '', NULL, ''),
('产成品库修改', @parentId, 3, '#', '', 1, 0, 'F', '0', '0', 'basic:finished_product:edit', '#', 'admin', CURRENT_TIMESTAMP(), '', NULL, ''),
('产成品库删除', @parentId, 4, '#', '', 1, 0, 'F', '0', '0', 'basic:finished_product:remove', '#', 'admin', CURRENT_TIMESTAMP(), '', NULL, ''),
('产成品库导出', @parentId, 5, '#', '', 1, 0, 'F', '0', '0', 'basic:finished_product:export', '#', 'admin', CURRENT_TIMESTAMP(), '', NULL, ''),
('产成品库导入', @parentId, 6, '#', '', 1, 0, 'F', '0', '0', 'basic:finished_product:import', '#', 'admin', CURRENT_TIMESTAMP(), '', NULL, '');

-- ----------------------------
-- 5. 产值记录子表测试数据
-- ----------------------------
-- 为现有的产值记录添加子表数据示例
INSERT INTO `bs_production_record_item` VALUES 
(1, 224, 1, 'CP001', '贝腾模芯干燥机', 'BTGMXD336-A', 25000.00, 1.00, 25000.00, '0', 'admin', CURRENT_TIMESTAMP(), 'admin', CURRENT_TIMESTAMP()),
(2, 225, 2, 'CP002', '贝腾一体机', 'BTGMXD465-B', 35000.00, 2.00, 70000.00, '0', 'admin', CURRENT_TIMESTAMP(), 'admin', CURRENT_TIMESTAMP()),
(3, 225, 3, 'CP003', '智能水表', 'DN-50-40', 1200.00, 5.00, 6000.00, '0', 'admin', CURRENT_TIMESTAMP(), 'admin', CURRENT_TIMESTAMP()),
(4, 226, 4, 'CP004', '单相电子式电能表', 'DDS4921', 800.00, 10.00, 8000.00, '0', 'admin', CURRENT_TIMESTAMP(), 'admin', CURRENT_TIMESTAMP()),
(5, 226, 5, 'CP005', '贝腾热式流量计', 'BTLLJ-001', 3500.00, 3.00, 10500.00, '0', 'admin', CURRENT_TIMESTAMP(), 'admin', CURRENT_TIMESTAMP());

-- ----------------------------
-- 6. 产值计算说明
-- ----------------------------
-- 产值记录主表的 production_value 字段将通过后端业务逻辑计算
-- 计算公式：SUM(子表.market_price * 子表.quantity)
-- 在以下操作时需要重新计算产值：
-- 1. 新增产值记录子表数据时
-- 2. 修改产值记录子表数据时
-- 3. 删除产值记录子表数据时
-- 4. 前端提交产值记录时

-- ----------------------------
-- 7. 更新现有产值记录的产值（基于子表数据）
-- ----------------------------
UPDATE `bs_production_record` pr 
SET `production_value` = (
    SELECT COALESCE(SUM(pri.total_value), 0) 
    FROM `bs_production_record_item` pri 
    WHERE pri.production_record_id = pr.id 
    AND pri.del_flag = '0'
),
`update_time` = CURRENT_TIMESTAMP()
WHERE EXISTS (
    SELECT 1 FROM `bs_production_record_item` pri 
    WHERE pri.production_record_id = pr.id 
    AND pri.del_flag = '0'
);

-- ----------------------------
-- 脚本执行完成
-- ----------------------------
