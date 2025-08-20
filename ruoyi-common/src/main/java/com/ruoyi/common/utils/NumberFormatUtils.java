package com.ruoyi.common.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;

/**
 * 数值格式化工具类
 * 用于统一数据钻取接口中的数值格式
 * 
 * @author system
 * @date 2025-01-20
 */
public class NumberFormatUtils {
    
    /**
     * 默认保留小数位数
     */
    private static final int DEFAULT_SCALE = 2;
    
    /**
     * 格式化Double值，保留2位小数
     *
     * @param value 原始值
     * @return 格式化后的值
     */
    public static Double formatDouble(Double value) {
        return formatDouble(value, DEFAULT_SCALE);
    }
    
    /**
     * 格式化Double值，保留指定位数小数
     *
     * @param value 原始值
     * @param scale 小数位数
     * @return 格式化后的值
     */
    public static Double formatDouble(Double value, int scale) {
        if (value == null) {
            return 0.0;
        }

        try {
            // 检查是否为异常数值
            if (Double.isNaN(value) || Double.isInfinite(value)) {
                return 0.0;
            }

            // 检查是否为极大数值（科学计数法指数 > 20，即大于1E20）
            // 这样可以保留正常的业务数据，只过滤掉明显异常的极大数值
            if (Math.abs(value) > 1E20) {
                return 0.0;
            }

            BigDecimal bd = new BigDecimal(value);
            bd = bd.setScale(scale, RoundingMode.HALF_UP);
            return bd.doubleValue();
        } catch (Exception e) {
            return 0.0;
        }
    }
    
    /**
     * 安全解析Object为Double并格式化
     * 
     * @param value 原始值
     * @return 格式化后的Double值
     */
    public static Double parseAndFormatDouble(Object value) {
        return parseAndFormatDouble(value, DEFAULT_SCALE);
    }
    
    /**
     * 安全解析Object为Double并格式化
     * 
     * @param value 原始值
     * @param scale 小数位数
     * @return 格式化后的Double值
     */
    public static Double parseAndFormatDouble(Object value, int scale) {
        if (value == null) {
            return 0.0;
        }
        
        try {
            double parsedValue = Double.parseDouble(String.valueOf(value));
            return formatDouble(parsedValue, scale);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    
    /**
     * 格式化为字符串，保留2位小数
     *
     * @param value 原始值
     * @return 格式化后的字符串
     */
    public static String formatToString(Double value) {
        return formatToString(value, DEFAULT_SCALE);
    }
    
    /**
     * 格式化为字符串，保留指定位数小数
     * 
     * @param value 原始值
     * @param scale 小数位数
     * @return 格式化后的字符串
     */
    public static String formatToString(Double value, int scale) {
        if (value == null) {
            return "0.00";
        }
        
        StringBuilder pattern = new StringBuilder("0.");
        for (int i = 0; i < scale; i++) {
            pattern.append("0");
        }
        
        DecimalFormat df = new DecimalFormat(pattern.toString());
        return df.format(value);
    }
    
    /**
     * 批量格式化Double数组
     * 
     * @param values 原始值数组
     * @return 格式化后的值数组
     */
    public static Double[] formatDoubleArray(Double[] values) {
        if (values == null) {
            return new Double[0];
        }
        
        Double[] result = new Double[values.length];
        for (int i = 0; i < values.length; i++) {
            result[i] = formatDouble(values[i]);
        }
        return result;
    }
    
    /**
     * 检查数值是否有效（非null且非NaN且非无穷大）
     * 
     * @param value 待检查的值
     * @return 是否有效
     */
    public static boolean isValidNumber(Double value) {
        return value != null && !Double.isNaN(value) && !Double.isInfinite(value);
    }
    
    /**
     * 获取安全的数值，如果无效则返回0.0
     * 
     * @param value 原始值
     * @return 安全的数值
     */
    public static Double getSafeNumber(Double value) {
        return isValidNumber(value) ? formatDouble(value) : 0.0;
    }
    
    /**
     * 计算百分比并格式化
     * 
     * @param numerator 分子
     * @param denominator 分母
     * @return 格式化后的百分比（0-100）
     */
    public static Double calculatePercentage(Double numerator, Double denominator) {
        if (!isValidNumber(numerator) || !isValidNumber(denominator) || denominator == 0.0) {
            return 0.0;
        }
        
        double percentage = (numerator / denominator) * 100;
        return formatDouble(percentage);
    }
    
    /**
     * 计算增长率并格式化
     * 
     * @param currentValue 当前值
     * @param previousValue 之前值
     * @return 格式化后的增长率（百分比）
     */
    public static Double calculateGrowthRate(Double currentValue, Double previousValue) {
        if (!isValidNumber(currentValue) || !isValidNumber(previousValue) || previousValue == 0.0) {
            return 0.0;
        }
        
        double growthRate = ((currentValue - previousValue) / previousValue) * 100;
        return formatDouble(growthRate);
    }
}
