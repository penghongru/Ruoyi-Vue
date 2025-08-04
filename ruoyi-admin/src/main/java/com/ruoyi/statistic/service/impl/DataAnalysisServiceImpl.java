package com.ruoyi.statistic.service.impl;

import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.statistic.domain.DataAnalysisRequest;
import com.ruoyi.statistic.domain.DataAnalysisResult;
import com.ruoyi.statistic.domain.TimeSeriesData;
import com.ruoyi.statistic.service.DataAnalysisService;
import com.ruoyi.statistic.strategy.DataQueryStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 数据分析服务实现
 *
 * @author system
 * @date 2025-01-20
 */
@Service
public class DataAnalysisServiceImpl implements DataAnalysisService {

    private static final Logger log = LoggerFactory.getLogger(DataAnalysisServiceImpl.class);
    
    @Autowired
    private List<DataQueryStrategy> queryStrategies;
    
    @Autowired
    private RedisCache redisCache;
    
    /**
     * 策略映射缓存
     */
    private final Map<String, DataQueryStrategy> strategyMap = new ConcurrentHashMap<>();
    
    /**
     * 初始化策略映射
     */
    private void initializeStrategyMap() {
        if (strategyMap.isEmpty()) {
            synchronized (this) {
                if (strategyMap.isEmpty()) {
                    for (DataQueryStrategy strategy : queryStrategies) {
                        for (String dataType : strategy.getSupportedDataTypes()) {
                            strategyMap.put(dataType, strategy);
                        }
                    }
                    log.info("初始化数据查询策略映射，支持的数据类型: {}", strategyMap.keySet());
                }
            }
        }
    }
    
    @Override
    public DataAnalysisResult analyzeData(DataAnalysisRequest request) {
        long startTime = System.currentTimeMillis();
        
        // 初始化策略映射
        initializeStrategyMap();
        
        DataAnalysisResult result = new DataAnalysisResult();
        
        try {
            // 分析数据依赖关系
            Map<String, Set<String>> dependencies = analyzeDependencies(request.getDataFlags());
            
            // 执行并行查询（无依赖的数据类型）
            Set<String> independentDataTypes = getIndependentDataTypes(request.getDataFlags(), dependencies);
            executeParallelQueries(request, independentDataTypes, result);
            
            // 执行串行查询（有依赖的数据类型）
            Set<String> dependentDataTypes = request.getDataFlags().stream()
                .filter(dataType -> !independentDataTypes.contains(dataType))
                .collect(Collectors.toSet());
            executeSerialQueries(request, dependentDataTypes, dependencies, result);
            
            // 统计执行信息
            long endTime = System.currentTimeMillis();
            result.getStats().setTotalExecutionTime(endTime - startTime);
            result.getStats().setParallelQueries(independentDataTypes.size());
            result.getStats().setSerialQueries(dependentDataTypes.size());
            
            log.info("数据分析完成，总耗时: {}ms, 并行查询: {}, 串行查询: {}, 缓存命中率: {:.2f}%", 
                result.getStats().getTotalExecutionTime(),
                result.getStats().getParallelQueries(),
                result.getStats().getSerialQueries(),
                result.getStats().getCacheHitRate() * 100);
            
        } catch (Exception e) {
            log.error("数据分析执行失败", e);
            result.addError("system", "数据分析执行失败: " + e.getMessage());
        }
        
        return result;
    }
    
    /**
     * 分析数据依赖关系
     */
    private Map<String, Set<String>> analyzeDependencies(Set<String> dataFlags) {
        Map<String, Set<String>> dependencies = new HashMap<>();
        
        for (String dataFlag : dataFlags) {
            DataQueryStrategy strategy = strategyMap.get(dataFlag);
            if (strategy != null) {
                Set<String> deps = strategy.getDependencies(dataFlag);
                if (!deps.isEmpty()) {
                    dependencies.put(dataFlag, deps);
                }
            }
        }
        
        return dependencies;
    }
    
    /**
     * 获取无依赖的数据类型
     */
    private Set<String> getIndependentDataTypes(Set<String> dataFlags, Map<String, Set<String>> dependencies) {
        return dataFlags.stream()
            .filter(dataFlag -> !dependencies.containsKey(dataFlag))
            .filter(dataFlag -> strategyMap.containsKey(dataFlag))
            .filter(dataFlag -> strategyMap.get(dataFlag).supportsParallelQuery())
            .collect(Collectors.toSet());
    }
    
    /**
     * 执行并行查询
     */
    private void executeParallelQueries(DataAnalysisRequest request, Set<String> dataTypes, DataAnalysisResult result) {
        if (dataTypes.isEmpty()) {
            return;
        }
        
        log.debug("开始执行并行查询，数据类型: {}", dataTypes);
        
        List<CompletableFuture<Void>> futures = dataTypes.stream()
            .map(dataType -> CompletableFuture.runAsync(() -> {
                try {
                    long startTime = System.currentTimeMillis();
                    List<TimeSeriesData> data = queryDataWithCache(request, dataType);
                    result.addData(dataType, data);
                    
                    long endTime = System.currentTimeMillis();
                    result.getStats().addDataTypeExecutionTime(dataType, endTime - startTime);
                    
                } catch (Exception e) {
                    log.error("并行查询失败，数据类型: {}", dataType, e);
                    result.addError(dataType, "查询失败: " + e.getMessage());
                }
            }))
            .collect(Collectors.toList());
        
        // 等待所有并行查询完成
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
    }
    
    /**
     * 执行串行查询
     */
    private void executeSerialQueries(DataAnalysisRequest request, Set<String> dataTypes, 
                                    Map<String, Set<String>> dependencies, DataAnalysisResult result) {
        if (dataTypes.isEmpty()) {
            return;
        }
        
        log.debug("开始执行串行查询，数据类型: {}", dataTypes);
        
        // 按依赖关系排序
        List<String> sortedDataTypes = topologicalSort(dataTypes, dependencies);
        
        for (String dataType : sortedDataTypes) {
            try {
                long startTime = System.currentTimeMillis();
                List<TimeSeriesData> data = queryDataWithCache(request, dataType);
                result.addData(dataType, data);
                
                long endTime = System.currentTimeMillis();
                result.getStats().addDataTypeExecutionTime(dataType, endTime - startTime);
                
            } catch (Exception e) {
                log.error("串行查询失败，数据类型: {}", dataType, e);
                result.addError(dataType, "查询失败: " + e.getMessage());
            }
        }
    }
    
    /**
     * 拓扑排序（简化版本）
     */
    private List<String> topologicalSort(Set<String> dataTypes, Map<String, Set<String>> dependencies) {
        List<String> result = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        
        for (String dataType : dataTypes) {
            if (!visited.contains(dataType)) {
                topologicalSortDFS(dataType, dependencies, visited, result);
            }
        }
        
        return result;
    }
    
    private void topologicalSortDFS(String dataType, Map<String, Set<String>> dependencies, 
                                   Set<String> visited, List<String> result) {
        visited.add(dataType);
        
        Set<String> deps = dependencies.get(dataType);
        if (deps != null) {
            for (String dep : deps) {
                if (!visited.contains(dep)) {
                    topologicalSortDFS(dep, dependencies, visited, result);
                }
            }
        }
        
        result.add(dataType);
    }
    
    /**
     * 带缓存的数据查询
     */
    private List<TimeSeriesData> queryDataWithCache(DataAnalysisRequest request, String dataType) {
        DataQueryStrategy strategy = strategyMap.get(dataType);
        if (strategy == null) {
            log.warn("未找到数据类型对应的查询策略: {}", dataType);
            return Collections.emptyList();
        }
        
        // 检查缓存
        if (strategy.needsCache() && !request.isForceRefresh()) {
            String cacheKey = generateCacheKey(request, dataType);
            List<TimeSeriesData> cachedData = redisCache.getCacheObject(cacheKey);
            
            if (cachedData != null) {
                log.debug("缓存命中，数据类型: {}", dataType);
                return cachedData;
            }
        }
        
        // 查询数据
        List<TimeSeriesData> data = strategy.queryData(request, dataType);
        
        // 缓存数据
        if (strategy.needsCache() && data != null) {
            String cacheKey = generateCacheKey(request, dataType);
            redisCache.setCacheObject(cacheKey, data, strategy.getCacheExpireSeconds(), TimeUnit.SECONDS);
            log.debug("数据已缓存，数据类型: {}, 过期时间: {}秒", dataType, strategy.getCacheExpireSeconds());
        }
        
        return data != null ? data : Collections.emptyList();
    }
    
    /**
     * 生成缓存键
     */
    private String generateCacheKey(DataAnalysisRequest request, String dataType) {
        return String.format("data_analysis:%d:%s:%s:%s:%s", 
            request.getDeptId(),
            dataType,
            request.getStartDate().getTime(),
            request.getEndDate().getTime(),
            request.getGroupOption()
        );
    }
    
    @Override
    public void clearCache(Long deptId) {
        String pattern = "data_analysis:" + deptId + ":*";
        redisCache.deleteObject(pattern);
        log.info("已清除部门{}的数据分析缓存", deptId);
    }
    
    @Override
    public Object getCacheStats(Long deptId) {
        // 实现缓存统计逻辑
        Map<String, Object> stats = new HashMap<>();
        stats.put("deptId", deptId);
        stats.put("cachePattern", "data_analysis:" + deptId + ":*");
        // 可以添加更多统计信息
        return stats;
    }
}
