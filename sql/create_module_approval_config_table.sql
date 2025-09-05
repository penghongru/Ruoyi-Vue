-- =============================================
-- 基础数据模块审批配置表
-- 创建时间: 2025-01-15
-- 说明: 用于配置租户的基础数据模块使用的审批配置
-- =============================================

-- ----------------------------
-- 创建基础数据模块审批配置表
-- ----------------------------
DROP TABLE IF EXISTS `bs_module_approval_config`;
CREATE TABLE `bs_module_approval_config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `customer_id` bigint(20) DEFAULT NULL COMMENT '客户ID',
  `customer_name` varchar(100) DEFAULT NULL COMMENT '客户名称',
  `agent_id` bigint(20) DEFAULT NULL COMMENT '代理商ID',
  `agent_name` varchar(100) DEFAULT NULL COMMENT '代理商名称',
  `module_type` varchar(50) NOT NULL COMMENT '模块类型（material_cost:物料损耗,device_stop:设备停机,electricity_cost:电耗,water_cost:水耗,production_record:产值记录）',
  `module_name` varchar(100) NOT NULL COMMENT '模块名称',
  `approval_id` bigint(20) NOT NULL COMMENT '关联的审批配置ID',
  `approval_name` varchar(200) DEFAULT NULL COMMENT '审批配置名称',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_tenant_module` (`customer_id`, `agent_id`, `module_type`),
  KEY `idx_customer_id` (`customer_id`),
  KEY `idx_agent_id` (`agent_id`),
  KEY `idx_module_type` (`module_type`),
  KEY `idx_approval_id` (`approval_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='基础数据模块审批配置表';

-- ----------------------------
-- 插入初始数据（示例）
-- ----------------------------
INSERT INTO `bs_module_approval_config` VALUES 
(1, NULL, NULL, 1, '示例代理商', 'material_cost', '物料损耗', 1, '物料损耗审批流程', '0', '物料损耗模块的审批配置', '0', 'admin', NOW(), 'admin', NOW()),
(2, NULL, NULL, 1, '示例代理商', 'device_stop', '设备停机记录', 2, '设备停机审批流程', '0', '设备停机记录模块的审批配置', '0', 'admin', NOW(), 'admin', NOW()),
(3, NULL, NULL, 1, '示例代理商', 'electricity_cost', '电耗', 3, '电耗审批流程', '0', '电耗模块的审批配置', '0', 'admin', NOW(), 'admin', NOW()),
(4, NULL, NULL, 1, '示例代理商', 'water_cost', '水耗', 4, '水耗审批流程', '0', '水耗模块的审批配置', '0', 'admin', NOW(), 'admin', NOW()),
(5, NULL, NULL, 1, '示例代理商', 'production_record', '产值记录', 5, '产值记录审批流程', '0', '产值记录模块的审批配置', '0', 'admin', NOW(), 'admin', NOW());

-- ----------------------------
-- 创建模块类型字典数据
-- ----------------------------
INSERT INTO sys_dict_type VALUES (NULL, '基础数据模块类型', 'bs_module_type', '0', 'admin', NOW(), '', NULL, '基础数据模块类型列表');

-- 获取刚插入的字典类型ID
SET @dict_type_id = LAST_INSERT_ID();

INSERT INTO sys_dict_data VALUES 
(NULL, 1, '物料损耗', 'material_cost', 'bs_module_type', '', '', 'Y', '0', 'admin', NOW(), '', NULL, '物料损耗模块'),
(NULL, 2, '设备停机记录', 'device_stop', 'bs_module_type', '', '', 'Y', '0', 'admin', NOW(), '', NULL, '设备停机记录模块'),
(NULL, 3, '电耗', 'electricity_cost', 'bs_module_type', '', '', 'Y', '0', 'admin', NOW(), '', NULL, '电耗模块'),
(NULL, 4, '水耗', 'water_cost', 'bs_module_type', '', '', 'Y', '0', 'admin', NOW(), '', NULL, '水耗模块'),
(NULL, 5, '产值记录', 'production_record', 'bs_module_type', '', '', 'Y', '0', 'admin', NOW(), '', NULL, '产值记录模块');

-- ----------------------------
-- 验证表创建结果
-- ----------------------------
SELECT 
    COLUMN_NAME,
    DATA_TYPE,
    IS_NULLABLE,
    COLUMN_DEFAULT,
    COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = DATABASE() 
    AND TABLE_NAME = 'bs_module_approval_config'
ORDER BY ORDINAL_POSITION;

-- 验证索引创建
SHOW INDEX FROM bs_module_approval_config;

-- 验证初始数据
SELECT * FROM bs_module_approval_config;

-- ----------------------------
-- 说明
-- ----------------------------
/*
表结构说明：

1. 主要字段：
   - customer_id/agent_id: 租户标识，支持客户和代理商两种类型
   - module_type: 模块类型，使用英文标识便于程序处理
   - module_name: 模块中文名称，便于界面显示
   - approval_id: 关联的审批配置ID
   - status: 配置状态，支持启用/停用

2. 唯一约束：
   - uk_tenant_module: 确保同一租户的同一模块只能有一个配置

3. 索引设计：
   - 支持按租户、模块类型、审批配置等维度快速查询

4. 扩展性：
   - 支持后续添加新的基础数据模块
   - 支持多租户隔离
   - 支持配置的启用/停用管理

使用方式：
- 租户可以为每个基础数据模块配置对应的审批流程
- 系统根据配置自动选择合适的审批流程
- 支持动态修改配置，无需重启系统
*/
