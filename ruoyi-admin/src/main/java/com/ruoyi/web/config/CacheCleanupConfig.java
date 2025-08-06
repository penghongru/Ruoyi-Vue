package com.ruoyi.web.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.Set;

/**
 * 缓存清理配置
 * 在应用启动时清理可能包含类型信息的缓存数据
 * 
 * @author system
 */
@Component
public class CacheCleanupConfig implements ApplicationRunner {
    
    private static final Logger log = LoggerFactory.getLogger(CacheCleanupConfig.class);
    
    @Autowired
    private RedisTemplate<Object, Object> redisTemplate;
    
    @Override
    public void run(ApplicationArguments args) throws Exception {
        try {
            log.info("开始清理可能包含类型信息的缓存数据...");
            
            // 清理首页相关缓存
            clearCacheByPattern("*energyConsumption*");
            clearCacheByPattern("*totalEnergyAnalysis*");
            clearCacheByPattern("*getEnergyCostByProvince*");
            clearCacheByPattern("*getBillStatus*");
            clearCacheByPattern("*getMapStatistic*");
            clearCacheByPattern("*getDataAnalysis*");
            
            log.info("缓存清理完成");
            
        } catch (Exception e) {
            log.warn("缓存清理过程中发生错误，但不影响应用启动: {}", e.getMessage());
        }
    }
    
    /**
     * 根据模式清理缓存
     */
    private void clearCacheByPattern(String pattern) {
        try {
            Set<Object> keys = redisTemplate.keys(pattern);
            if (keys != null && !keys.isEmpty()) {
                redisTemplate.delete(keys);
                log.debug("清理缓存模式 {} 下的 {} 个键", pattern, keys.size());
            }
        } catch (Exception e) {
            log.warn("清理缓存模式 {} 时发生错误: {}", pattern, e.getMessage());
        }
    }
}
