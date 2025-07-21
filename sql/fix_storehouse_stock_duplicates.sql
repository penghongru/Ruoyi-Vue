-- 修复仓库库存表重复数据问题
-- 执行前请先备份数据库！

-- 1. 查看重复数据统计
SELECT storehouse_id,
       product_id,
       store_sku,
       sku,
       product_no,
       unit_price,
       year,
       type_id,
       type_name,
       category_name,
       img,
       COUNT(*)   as duplicate_count,
       SUM(count) as total_count
FROM ym_storehouse_stock
GROUP BY storehouse_id, product_id, store_sku, sku, product_no, unit_price, year, type_id, type_name, category_name, img
HAVING COUNT(*) > 1
ORDER BY duplicate_count DESC;

-- 2. 创建临时表存储合并后的数据
CREATE TEMPORARY TABLE temp_merged_stock AS
SELECT MIN(id)                                      as keep_id,
       storehouse_id,
       product_id,
       store_sku,
       sku,
       product_no,
       jan,
       unit_price,
       year,
       type_id,
       type_name,
       category_id,
       category_name,
       img,
       SUM(count)                                   as merged_count,
       MIN(create_by)                               as create_by,
       MIN(create_time)                             as create_time,
       MAX(update_by)                               as update_by,
       MAX(update_time)                             as update_time,
       GROUP_CONCAT(DISTINCT remark SEPARATOR '; ') as merged_remark
FROM ym_storehouse_stock
GROUP BY storehouse_id, product_id, store_sku, sku, product_no, unit_price, year, type_id, type_name, category_name,
         img;

-- 3. 备份原始数据到备份表
CREATE TABLE ym_storehouse_stock_backup_20240721 AS
SELECT *
FROM ym_storehouse_stock;

-- 4. 删除所有原始数据
DELETE
FROM ym_storehouse_stock;

-- 5. 插入合并后的数据
INSERT INTO ym_storehouse_stock (id, storehouse_id, product_id, store_sku, sku, product_no, jan, unit_price,
                                 year, type_id, type_name, category_id, category_name, img, count, remark,
                                 create_by, create_time, update_by, update_time)
SELECT keep_id,
       storehouse_id,
       product_id,
       store_sku,
       sku,
       product_no,
       jan,
       unit_price,
       year,
       type_id,
       type_name,
       category_id,
       category_name,
       img,
       merged_count,
       CASE WHEN merged_remark = '' THEN NULL ELSE merged_remark END,
       create_by,
       create_time,
       update_by,
       update_time
FROM temp_merged_stock;

-- 6. 添加唯一约束防止将来重复
-- 注意：根据业务需求，可能需要调整唯一约束的字段组合
ALTER TABLE ym_storehouse_stock
    ADD UNIQUE KEY uk_storehouse_product_detail (
                                                 storehouse_id,
                                                 product_id,
                                                 store_sku(50),
                                                 sku(50),
                                                 product_no(50),
                                                 unit_price,
                                                 year(10),
                                                 type_id,
                                                 type_name(50),
                                                 category_name(50)
        );

-- 7. 验证修复结果
SELECT '修复前记录数' as description,
       COUNT(*)       as record_count
FROM ym_storehouse_stock_backup_20240721
UNION ALL
SELECT '修复后记录数' as description,
       COUNT(*)       as record_count
FROM ym_storehouse_stock
UNION ALL
SELECT '减少记录数'                               as description,
       (SELECT COUNT(*) FROM ym_storehouse_stock_backup_20240721) -
       (SELECT COUNT(*) FROM ym_storehouse_stock) as record_count;

-- 8. 检查是否还有重复数据
SELECT storehouse_id,
       product_id,
       store_sku,
       sku,
       product_no,
       COUNT(*) as duplicate_count
FROM ym_storehouse_stock
GROUP BY storehouse_id, product_id, store_sku, sku, product_no, unit_price, year, type_id, type_name, category_name, img
HAVING COUNT(*) > 1;

-- 9. 清理临时表
DROP TEMPORARY TABLE temp_merged_stock;

-- 执行完成后的说明：
-- 1. 备份表 ym_storehouse_stock_backup_20240721 包含了所有原始数据
-- 2. 重复记录已按照合并规则进行了合并（数量求和，备注连接）
-- 3. 添加了唯一约束防止将来产生重复数据
-- 4. 如果需要回滚，可以从备份表恢复数据
