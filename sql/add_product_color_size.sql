-- 为商品表添加颜色尺码字段
-- 执行时间：请在业务低峰期执行
-- 影响范围：ym_product表

-- 添加颜色尺码字段
ALTER TABLE ym_product
    ADD COLUMN color_size VARCHAR(100) NULL COMMENT '颜色尺码' AFTER img;

-- 为新字段添加索引（可选，如果需要按颜色尺码查询）
-- CREATE INDEX idx_product_color_size ON ym_product(color_size);

-- 验证字段添加是否成功
SELECT COLUMN_NAME, DATA_TYPE, IS_NULLABLE, COLUMN_DEFAULT, COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS
WHERE TABLE_SCHEMA = DATABASE()
  AND TABLE_NAME = 'ym_product'
  AND COLUMN_NAME = 'color_size';
