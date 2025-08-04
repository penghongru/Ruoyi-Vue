package com.ruoyi.statistic.strategy;

import com.ruoyi.statistic.domain.DataAnalysisRequest;
import com.ruoyi.statistic.domain.TimeSeriesData;

import java.util.List;
import java.util.Set;

/**
 * 数据查询策略接口
 * 
 * @author system
 * @date 2025-01-20
 */
public interface DataQueryStrategy {
    
    /**
     * 获取策略支持的数据类型
     */
    Set<String> getSupportedDataTypes();
    
    /**
     * 查询数据
     * 
     * @param request 查询请求
     * @param dataType 数据类型
     * @return 时间序列数据
     */
    List<TimeSeriesData> queryData(DataAnalysisRequest request, String dataType);
    
    /**
     * 获取策略优先级（数字越小优先级越高）
     */
    default int getPriority() {
        return 100;
    }
    
    /**
     * 是否支持并行查询
     */
    default boolean supportsParallelQuery() {
        return true;
    }
    
    /**
     * 获取依赖的数据类型
     */
    default Set<String> getDependencies(String dataType) {
        return Set.of();
    }
    
    /**
     * 是否需要缓存
     */
    default boolean needsCache() {
        return true;
    }
    
    /**
     * 获取缓存过期时间（秒）
     */
    default int getCacheExpireSeconds() {
        return 300; // 5分钟
    }
}
