package com.ruoyi.business.statistic.service;

import com.ruoyi.business.iot.service.impl.TDEngineDeviceDataServiceImpl;
import com.ruoyi.common.utils.DeptCacheUtils;
import com.ruoyi.common.utils.TimeSeriesUtils;
import com.ruoyi.utils.BelongUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 数据分析缓存服务
 * 专门处理数据分析接口的多层级缓存逻辑，提升查询性能
 * 
 * @author system
 * @date 2025-01-20
 */
@Service
public class DataAnalysisCacheService {
    
    private static final Logger log = LoggerFactory.getLogger(DataAnalysisCacheService.class);
    
    @Resource
    private DeptCacheUtils deptCacheUtils;
    
    @Resource
    private BelongUtil belongUtil;
    
    @Resource
    private TDEngineDeviceDataServiceImpl deviceDataService;
    
    /**
     * 线程池用于并行查询
     */
    private final ExecutorService executorService = Executors.newFixedThreadPool(8);
    
    /**
     * 获取设备ID列表（带缓存）
     * 
     * @param deptId 部门ID
     * @return 设备ID列表
     */
    public List<Long> getCachedDeviceIds(Long deptId) {
        return deptCacheUtils.getOrSetDeviceList(deptId, "getBelongDeviceIds", "", () -> {
            log.debug("从数据库查询部门{}的设备列表", deptId);
            return belongUtil.getBelongDeviceIds();
        });
    }
    
    /**
     * 获取用水量数据（带缓存）
     *
     * @param deptId 部门ID
     * @param deviceIds 设备ID列表
     * @param timeStart 开始时间
     * @param timeEnd 结束时间
     * @param groupOption 分组选项
     * @return 用水量数据
     */
    public List<Map<String, Object>> getCachedWaterUseData(Long deptId, List<Long> deviceIds,
                                                           Date timeStart, Date timeEnd, String groupOption) {
        return deptCacheUtils.getOrSetDataType(deptId, "用水量", timeStart, timeEnd, groupOption, () -> {
            log.debug("从数据库查询部门{}的用水量数据，时间范围：{} - {}，设备ID：{}", deptId, timeStart, timeEnd, deviceIds);
            List<Map<String, Object>> rawData = deviceDataService.getPropertyDiffByDevice("总用水量", deviceIds, timeStart, timeEnd, groupOption);
            log.debug("查询到的原始用水量数据：{}", rawData);

            // 补全缺失的时间点，保持设备数据结构完整
            List<Map<String, Object>> result = TimeSeriesUtils.fillMissingTimePointsWithCompleteDeviceDataAndDeviceList(
                    rawData, timeStart, timeEnd, groupOption, deviceIds);
            log.debug("补全后的用水量数据：{}", result);
            return result;
        });
    }

    /**
     * 获取用电量数据（带缓存）
     *
     * @param deptId 部门ID
     * @param deviceIds 设备ID列表
     * @param timeStart 开始时间
     * @param timeEnd 结束时间
     * @param groupOption 分组选项
     * @return 用电量数据
     */
    public List<Map<String, Object>> getCachedElectricityUseData(Long deptId, List<Long> deviceIds,
                                                                Date timeStart, Date timeEnd, String groupOption) {
        return deptCacheUtils.getOrSetDataType(deptId, "用电量", timeStart, timeEnd, groupOption, () -> {
            log.debug("从数据库查询部门{}的用电量数据，时间范围：{} - {}，设备ID：{}", deptId, timeStart, timeEnd, deviceIds);
            List<Map<String, Object>> rawData = deviceDataService.getPropertyDiffByDevice("当前总有功电能", deviceIds, timeStart, timeEnd, groupOption);
            // 补全缺失的时间点，保持设备数据结构完整
            return TimeSeriesUtils.fillMissingTimePointsWithCompleteDeviceDataAndDeviceList(
                    rawData, timeStart, timeEnd, groupOption, deviceIds);
        });
    }

    /**
     * 获取用气量数据（带缓存）
     *
     * @param deptId 部门ID
     * @param deviceIds 设备ID列表
     * @param timeStart 开始时间
     * @param timeEnd 结束时间
     * @param groupOption 分组选项
     * @return 用气量数据
     */
    public List<Map<String, Object>> getCachedGasUseData(Long deptId, List<Long> deviceIds,
                                                         Date timeStart, Date timeEnd, String groupOption) {
        return deptCacheUtils.getOrSetDataType(deptId, "用气量", timeStart, timeEnd, groupOption, () -> {
            log.debug("从数据库查询部门{}的用气量数据，时间范围：{} - {}，设备ID：{}", deptId, timeStart, timeEnd, deviceIds);
            List<Map<String, Object>> rawData = deviceDataService.getPropertyDiffByDevice("累积流量", deviceIds, timeStart, timeEnd, groupOption);
            // 补全缺失的时间点，保持设备数据结构完整
            return TimeSeriesUtils.fillMissingTimePointsWithCompleteDeviceDataAndDeviceList(
                    rawData, timeStart, timeEnd, groupOption, deviceIds);
        });
    }

    /**
     * 获取压力露点数据（带缓存）
     *
     * @param deptId 部门ID
     * @param deviceIds 设备ID列表
     * @param timeStart 开始时间
     * @param timeEnd 结束时间
     * @param groupOption 分组选项
     * @return 压力露点数据
     */
    public List<Map<String, Object>> getCachedAirPressData(Long deptId, List<Long> deviceIds,
                                                           Date timeStart, Date timeEnd, String groupOption) {
        return deptCacheUtils.getOrSetDataType(deptId, "压力露点", timeStart, timeEnd, groupOption, () -> {
            log.debug("从数据库查询部门{}的压力露点数据，时间范围：{} - {}", deptId, timeStart, timeEnd);
            List<Map<String, Object>> rawData = deviceDataService.getPropertyAvg("压力露点", deviceIds, timeStart, timeEnd, groupOption);
            // 补全缺失的时间点
            return TimeSeriesUtils.fillMissingTimePoints(rawData, timeStart, timeEnd, groupOption);
        });
    }
    
    /**
     * 并行获取多种数据类型的分析结果
     * 
     * @param deptId 部门ID
     * @param deviceIds 设备ID列表
     * @param dataFlags 数据标识（逗号分隔）
     * @param timeStart 开始时间
     * @param timeEnd 结束时间
     * @param groupOption 分组选项
     * @return 分析结果Map
     */
    public Map<String, Object> getParallelAnalysisData(Long deptId, List<Long> deviceIds, String dataFlags,
                                                       Date timeStart, Date timeEnd, String groupOption) {
        Map<String, Object> result = new ConcurrentHashMap<>();
        String[] flags = dataFlags.split(",");

        // 创建并行任务列表
        List<CompletableFuture<Void>> futures = new ArrayList<>();

        for (String flag : flags) {
            String trimmedFlag = flag.trim();
            CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
                try {
                    switch (trimmedFlag) {
                        case "用水量":
                            result.put("waterUse", getCachedWaterUseData(deptId, deviceIds, timeStart, timeEnd, groupOption));
                            break;
                        case "用电量":
                            result.put("electricityUse", getCachedElectricityUseData(deptId, deviceIds, timeStart, timeEnd, groupOption));
                            break;
                        case "用气量":
                            result.put("gasUse", getCachedGasUseData(deptId, deviceIds, timeStart, timeEnd, groupOption));
                            break;
                        case "压力露点":
                            result.put("airPress", getCachedAirPressData(deptId, deviceIds, timeStart, timeEnd, groupOption));
                            break;
                        default:
                            log.warn("未知的数据标识: {}", trimmedFlag);
                            break;
                    }
                } catch (Exception e) {
                    log.error("查询数据类型 {} 时发生错误", trimmedFlag, e);
                }
            }, executorService);
            futures.add(future);
        }

        // 等待所有任务完成
        try {
            CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).get();
        } catch (Exception e) {
            log.error("并行查询数据时发生错误", e);
        }

        return result;
    }
    
    /**
     * 清除指定部门的数据分析缓存
     * 
     * @param deptId 部门ID
     */
    public void evictAnalysisCache(Long deptId) {
        // 清除设备列表缓存
        deptCacheUtils.evict(deptId, "getBelongDeviceIds", "");
        
        // 清除各种数据类型缓存（这里只能清除部门级别的，具体的时间范围缓存需要在数据更新时清除）
        log.info("清除部门{}的数据分析缓存", deptId);
    }
    
    /**
     * 预热缓存 - 为常用的查询预加载数据
     * 
     * @param deptId 部门ID
     */
    public void warmupCache(Long deptId) {
        try {
            // 预加载设备列表
            getCachedDeviceIds(deptId);
            log.info("完成部门{}的缓存预热", deptId);
        } catch (Exception e) {
            log.error("部门{}缓存预热失败", deptId, e);
        }
    }
    
    /**
     * 获取缓存统计信息
     * 
     * @return 缓存统计信息
     */
    public String getCacheStats() {
        return "数据分析缓存服务运行正常，使用多层级缓存策略";
    }
}
