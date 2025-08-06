package com.ruoyi.common.cache;

import com.ruoyi.common.utils.TimePointUtils;
import org.springframework.stereotype.Component;

/**
 * 缓存过期策略
 * 根据数据的时间特性设置不同的缓存过期时间
 * 
 * @author system
 */
@Component
public class CacheExpirationStrategy {
    
    /**
     * 历史数据缓存过期时间（秒）- 30天
     * 历史数据不会再变化，可以长期缓存
     */
    private static final int HISTORICAL_DATA_EXPIRE_SECONDS = 30 * 24 * 60 * 60;
    
    /**
     * 今天数据缓存过期时间（秒）- 5分钟
     * 今天的数据还在变化，需要较短的缓存时间
     */
    private static final int TODAY_DATA_EXPIRE_SECONDS = 5 * 60;
    
    /**
     * 未来数据不缓存
     */
    private static final int FUTURE_DATA_EXPIRE_SECONDS = 0;
    
    /**
     * 获取指定时间点的缓存过期时间
     * 
     * @param timePoint 时间点字符串
     * @param groupOption 聚合选项
     * @return 缓存过期时间（秒），0表示不缓存
     */
    public int getCacheExpiration(String timePoint, String groupOption) {
        if (TimePointUtils.isHistoricalData(timePoint, groupOption)) {
            // 历史数据：长期缓存
            return HISTORICAL_DATA_EXPIRE_SECONDS;
        } else if (TimePointUtils.isTodayData(timePoint, groupOption)) {
            // 今天的数据：短期缓存
            return TODAY_DATA_EXPIRE_SECONDS;
        } else {
            // 未来数据：不缓存
            return FUTURE_DATA_EXPIRE_SECONDS;
        }
    }
    
    /**
     * 判断是否应该缓存该时间点的数据
     * 
     * @param timePoint 时间点字符串
     * @param groupOption 聚合选项
     * @return true表示应该缓存
     */
    public boolean shouldCache(String timePoint, String groupOption) {
        return getCacheExpiration(timePoint, groupOption) > 0;
    }
    
    /**
     * 获取历史数据缓存过期时间
     * 
     * @return 历史数据缓存过期时间（秒）
     */
    public int getHistoricalDataExpiration() {
        return HISTORICAL_DATA_EXPIRE_SECONDS;
    }
    
    /**
     * 获取今天数据缓存过期时间
     * 
     * @return 今天数据缓存过期时间（秒）
     */
    public int getTodayDataExpiration() {
        return TODAY_DATA_EXPIRE_SECONDS;
    }
    
    /**
     * 根据数据类型获取建议的缓存过期时间
     * 某些数据类型可能需要特殊的缓存策略
     * 
     * @param dataFlag 数据标识
     * @param timePoint 时间点
     * @param groupOption 聚合选项
     * @return 缓存过期时间（秒）
     */
    public int getCacheExpirationByDataType(String dataFlag, String timePoint, String groupOption) {
        // 基础过期时间
        int baseExpiration = getCacheExpiration(timePoint, groupOption);
        
        // 根据数据类型进行调整
        switch (dataFlag) {
            case "报警数据":
                // 报警数据变化较频繁，缓存时间稍短
                if (TimePointUtils.isTodayData(timePoint, groupOption)) {
                    return Math.min(baseExpiration, 2 * 60); // 最多2分钟
                }
                break;
            case "非计划停机时间":
                // 停机数据可能会有延迟上报，今天的数据缓存时间稍长
                if (TimePointUtils.isTodayData(timePoint, groupOption)) {
                    return Math.max(baseExpiration, 10 * 60); // 至少10分钟
                }
                break;
            default:
                // 其他数据类型使用默认策略
                break;
        }
        
        return baseExpiration;
    }
}
