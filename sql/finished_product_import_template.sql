-- =============================================
-- 产成品库批量导入模板和示例数据
-- 创建时间: 2025-08-09
-- 说明: 用于产成品库批量导入的SQL模板和示例数据
-- =============================================

-- ----------------------------
-- 产成品库批量导入示例数据
-- 注意：实际使用时需要根据具体的客户ID和代理商ID进行调整
-- ----------------------------

-- 示例1：贝腾直销产品
INSERT INTO `bs_finished_product` (`code`, `name`, `spec`, `market_price`, `customer_id`, `customer_name`, `agent_id`, `agent_name`, `create_by`, `remark`) VALUES
('CP011', '贝腾冷冻式干燥机', 'BTLDSJ-100', 18000.00, 351234261626949, '深圳市贝腾科技有限公司', 301192244047941, '贝腾直销', 'admin', '标准冷冻式干燥机'),
('CP012', '贝腾吸附式干燥机', 'BTXFSJ-200', 28000.00, 351234261626949, '深圳市贝腾科技有限公司', 301192244047941, '贝腾直销', 'admin', '无热再生吸附式干燥机'),
('CP013', '贝腾储气罐', 'BTCQG-500L', 3200.00, 351234261626949, '深圳市贝腾科技有限公司', 301192244047941, '贝腾直销', 'admin', '500L储气罐'),
('CP014', '贝腾精密过滤器', 'BTJMGLQ-001', 2800.00, 351234261626949, '深圳市贝腾科技有限公司', 301192244047941, '贝腾直销', 'admin', '高精度过滤器'),
('CP015', '贝腾油水分离器', 'BTYSFQ-002', 1800.00, 351234261626949, '深圳市贝腾科技有限公司', 301192244047941, '贝腾直销', 'admin', '自动排水油水分离器');

-- 示例2：代理商产品
INSERT INTO `bs_finished_product` (`code`, `name`, `spec`, `market_price`, `customer_id`, `customer_name`, `agent_id`, `agent_name`, `create_by`, `remark`) VALUES
('CP016', '压缩机配件包', 'BTPJB-A001', 1200.00, NULL, NULL, 301192238100550, '沈阳盈瑞机械设备有限公司', 'admin', '标准配件包'),
('CP017', '维护保养套装', 'BTWHTC-B001', 800.00, NULL, NULL, 301192238100550, '沈阳盈瑞机械设备有限公司', 'admin', '年度保养套装'),
('CP018', '智能监控模块', 'BTJKM-C001', 4500.00, NULL, NULL, 301192239120454, '山西晋鑫同创机械有限公司', 'admin', '远程监控模块'),
('CP019', '节能控制器', 'BTJNKZQ-D001', 3800.00, NULL, NULL, 301192239120454, '山西晋鑫同创机械有限公司', 'admin', '智能节能控制器'),
('CP020', '安全阀组件', 'BTAQF-E001', 650.00, NULL, NULL, 301192242331718, '深圳市美福安科技有限公司', 'admin', '安全保护阀组件');

-- ----------------------------
-- 批量导入模板（Excel导入时的字段对应）
-- ----------------------------
/*
Excel模板列对应关系：
A列：产成品编号 (code) - 必填，唯一
B列：产成品名称 (name) - 必填
C列：规格 (spec) - 可选
D列：市场价 (market_price) - 必填，数值类型
E列：客户编号 (customer_id) - 可选，数值类型
F列：客户名称 (customer_name) - 可选
G列：代理商编号 (agent_id) - 可选，数值类型
H列：代理商名称 (agent_name) - 可选
I列：备注 (remark) - 可选

导入规则：
1. 产成品编号必须唯一，重复时更新现有记录
2. 产成品名称和市场价为必填项
3. 客户和代理商信息可选，用于数据归属管理
4. 市场价必须为正数，支持两位小数
5. 导入时自动设置创建人和创建时间
*/

-- ----------------------------
-- 批量更新示例（用于导入时的重复数据处理）
-- ----------------------------
INSERT INTO `bs_finished_product` (`code`, `name`, `spec`, `market_price`, `customer_id`, `customer_name`, `agent_id`, `agent_name`, `create_by`, `remark`)
VALUES 
('CP001', '贝腾模芯干燥机（升级版）', 'BTGMXD336-A-V2', 26000.00, 351234261626949, '深圳市贝腾科技有限公司', NULL, NULL, 'admin', '升级版模芯干燥机')
ON DUPLICATE KEY UPDATE
`name` = VALUES(`name`),
`spec` = VALUES(`spec`),
`market_price` = VALUES(`market_price`),
`customer_id` = VALUES(`customer_id`),
`customer_name` = VALUES(`customer_name`),
`agent_id` = VALUES(`agent_id`),
`agent_name` = VALUES(`agent_name`),
`update_by` = VALUES(`create_by`),
`update_time` = NOW(),
`remark` = VALUES(`remark`);

-- ----------------------------
-- 数据验证查询
-- ----------------------------

-- 查询所有产成品库数据
SELECT 
    id,
    code AS '产成品编号',
    name AS '产成品名称',
    spec AS '规格',
    market_price AS '市场价',
    customer_name AS '客户名称',
    agent_name AS '代理商名称',
    create_time AS '创建时间',
    remark AS '备注'
FROM `bs_finished_product` 
WHERE `del_flag` = '0'
ORDER BY `create_time` DESC;

-- 按客户统计产成品数量
SELECT 
    COALESCE(customer_name, '未分配') AS '客户名称',
    COUNT(*) AS '产成品数量',
    AVG(market_price) AS '平均市场价',
    SUM(market_price) AS '总价值'
FROM `bs_finished_product` 
WHERE `del_flag` = '0'
GROUP BY customer_id, customer_name
ORDER BY COUNT(*) DESC;

-- 按代理商统计产成品数量
SELECT 
    COALESCE(agent_name, '直销') AS '代理商名称',
    COUNT(*) AS '产成品数量',
    AVG(market_price) AS '平均市场价',
    SUM(market_price) AS '总价值'
FROM `bs_finished_product` 
WHERE `del_flag` = '0'
GROUP BY agent_id, agent_name
ORDER BY COUNT(*) DESC;

-- 价格区间分析
SELECT 
    CASE 
        WHEN market_price < 1000 THEN '低价位(<1000)'
        WHEN market_price < 5000 THEN '中价位(1000-5000)'
        WHEN market_price < 20000 THEN '高价位(5000-20000)'
        ELSE '超高价位(>=20000)'
    END AS '价格区间',
    COUNT(*) AS '产品数量',
    MIN(market_price) AS '最低价',
    MAX(market_price) AS '最高价',
    AVG(market_price) AS '平均价'
FROM `bs_finished_product` 
WHERE `del_flag` = '0'
GROUP BY 
    CASE 
        WHEN market_price < 1000 THEN '低价位(<1000)'
        WHEN market_price < 5000 THEN '中价位(1000-5000)'
        WHEN market_price < 20000 THEN '高价位(5000-20000)'
        ELSE '超高价位(>=20000)'
    END
ORDER BY MIN(market_price);

-- ----------------------------
-- 清理测试数据（如需要）
-- ----------------------------
/*
-- 删除测试数据
DELETE FROM `bs_finished_product` WHERE `code` LIKE 'CP%';

-- 重置自增ID
ALTER TABLE `bs_finished_product` AUTO_INCREMENT = 1;
*/
