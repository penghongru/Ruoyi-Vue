package com.ruoyi.framework.config;

import com.alibaba.druid.filter.stat.StatFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 自定义TDengine统计过滤器
 * 
 * 覆盖默认的StatFilter以避免对TDengine特有语法进行解析
 */
public class TDengineStatFilter extends StatFilter {
    private static final Logger log = LoggerFactory.getLogger(TDengineStatFilter.class);
    
    /**
     * 重写SQL合并方法，处理TDengine特有语法
     */
    @Override
    public String mergeSql(String sql) {
        // 检测是否包含TDengine特有语法
        if (sql != null && (
                sql.contains("USING") && sql.contains("TAGS") || // 创建子表语法
                sql.contains("SERVER_STATUS") // TDengine验证查询
            )) {
            // 对于TDengine特有语法，不进行SQL合并，直接返回原始SQL
            log.debug("检测到TDengine特有语法，跳过SQL合并: {}", sql);
            return sql;
        }
        
        // 对于普通SQL，使用默认的合并逻辑
        try {
            return super.mergeSql(sql);
        } catch (Exception e) {
            // 如果解析失败，记录日志并返回原始SQL
            log.warn("SQL合并失败，返回原始SQL: {}, 错误: {}", sql, e.getMessage());
            return sql;
        }
    }
} 