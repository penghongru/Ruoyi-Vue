-- 对比测试：修复前后的差异

-- 1. 修复前的逻辑（错误的关联）
SELECT '=== 修复前：按 waste_id 关联（错误） ===' as test_name;
SELECT waste_id,
       waste_name,
       ROUND(SUM(weight) - IFNULL((SELECT SUM(hw_outbound_record.weight) 
                                   FROM hw_outbound_record 
                                   WHERE hw_warehouse_record.waste_id = hw_outbound_record.waste_id), 0), 6) as weight
FROM hw_warehouse_record
WHERE type = '0'
GROUP BY waste_id, waste_name
ORDER BY weight
LIMIT 10;

-- 2. 修复后的逻辑（正确的关联）
SELECT '=== 修复后：按 record_id 关联（正确） ===' as test_name;
SELECT w.waste_id,
       w.waste_name,
       ROUND(SUM(w.weight) - IFNULL(SUM(o.weight), 0), 2) as weight
FROM hw_warehouse_record w
         LEFT JOIN hw_outbound_record o ON w.id = o.record_id
WHERE w.type = '0'
GROUP BY w.waste_id, w.waste_name
HAVING weight > 0
ORDER BY weight DESC
LIMIT 10;

-- 3. 验证关联方式的差异
SELECT '=== 验证：两种关联方式的差异 ===' as test_name;
SELECT 
    '按 waste_id 关联' as method,
    COUNT(DISTINCT waste_id) as waste_count
FROM (
    SELECT DISTINCT hw_warehouse_record.waste_id
    FROM hw_warehouse_record
    LEFT JOIN hw_outbound_record ON hw_warehouse_record.waste_id = hw_outbound_record.waste_id
    WHERE hw_warehouse_record.type = '0'
) t1
UNION ALL
SELECT 
    '按 record_id 关联' as method,
    COUNT(DISTINCT waste_id) as waste_count
FROM (
    SELECT DISTINCT w.waste_id
    FROM hw_warehouse_record w
    LEFT JOIN hw_outbound_record o ON w.id = o.record_id
    WHERE w.type = '0'
) t2;

-- 4. 检查是否有孤立的出库记录（入库记录被删除但出库记录还存在）
SELECT '=== 检查孤立的出库记录 ===' as test_name;
SELECT COUNT(*) as orphan_outbound_count,
       '如果大于0，说明存在孤立的出库记录' as description
FROM hw_outbound_record o
WHERE NOT EXISTS (
    SELECT 1 FROM hw_warehouse_record w WHERE w.id = o.record_id
);

-- 5. 验证小数位数
SELECT '=== 验证小数位数（修复后应该都是2位或更少） ===' as test_name;
SELECT w.waste_id,
       w.waste_name,
       ROUND(SUM(w.weight) - IFNULL(SUM(o.weight), 0), 2) as weight,
       CASE 
           WHEN weight = FLOOR(weight) THEN '0位'
           WHEN weight * 10 = FLOOR(weight * 10) THEN '1位'
           WHEN weight * 100 = FLOOR(weight * 100) THEN '2位'
           ELSE '超过2位'
       END as decimal_places
FROM hw_warehouse_record w
         LEFT JOIN hw_outbound_record o ON w.id = o.record_id
WHERE w.type = '0'
GROUP BY w.waste_id, w.waste_name
HAVING weight > 0
LIMIT 10;

-- 6. 统计修复前后的数据差异
SELECT '=== 统计修复前后的数据差异 ===' as test_name;
SELECT 
    '修复前' as version,
    COUNT(*) as positive_count,
    SUM(CASE WHEN weight < 0 THEN 1 ELSE 0 END) as negative_count
FROM (
    SELECT ROUND(SUM(weight) - IFNULL((SELECT SUM(hw_outbound_record.weight) 
                                       FROM hw_outbound_record 
                                       WHERE hw_warehouse_record.waste_id = hw_outbound_record.waste_id), 0), 6) as weight
    FROM hw_warehouse_record
    WHERE type = '0'
    GROUP BY waste_id, waste_name
) t1
UNION ALL
SELECT 
    '修复后' as version,
    COUNT(*) as positive_count,
    SUM(CASE WHEN weight < 0 THEN 1 ELSE 0 END) as negative_count
FROM (
    SELECT ROUND(SUM(w.weight) - IFNULL(SUM(o.weight), 0), 2) as weight
    FROM hw_warehouse_record w
             LEFT JOIN hw_outbound_record o ON w.id = o.record_id
    WHERE w.type = '0'
    GROUP BY w.waste_id, w.waste_name
) t2;

