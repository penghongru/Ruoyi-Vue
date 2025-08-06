package com.ruoyi.system.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.cache.DataDrillCacheManager;
import com.ruoyi.common.cache.DataDrillCacheMonitor;
import com.ruoyi.common.cache.DataDrillCacheWarmup;
import com.ruoyi.common.cache.QueryPerformanceMonitor;
import com.ruoyi.common.cache.CacheFallbackStrategy;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.SecurityUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 数据钻取缓存管理控制器
 * 
 * @author system
 */
@Api(tags = "数据钻取缓存管理")
@RestController
@RequestMapping("/system/cache/dataDrill")
public class DataDrillCacheController extends BaseController {
    
    @Autowired
    private DataDrillCacheManager cacheManager;
    
    @Autowired
    private DataDrillCacheMonitor cacheMonitor;
    
    @Autowired
    private DataDrillCacheWarmup cacheWarmup;

    @Autowired
    private QueryPerformanceMonitor performanceMonitor;

    @Autowired
    private CacheFallbackStrategy fallbackStrategy;
    
    /**
     * 获取全局缓存统计
     */
    @ApiOperation("获取全局缓存统计")
    @PreAuthorize("@ss.hasPermi('system:cache:query')")
    @GetMapping("/stats/global")
    public AjaxResult getGlobalStats() {
        Map<String, Object> stats = cacheMonitor.getGlobalStats();
        return AjaxResult.success(stats);
    }
    
    /**
     * 获取当前部门的缓存统计
     */
    @ApiOperation("获取部门缓存统计")
    @PreAuthorize("@ss.hasPermi('system:cache:query')")
    @GetMapping("/stats/dept")
    public AjaxResult getDeptStats() {
        Long deptId = SecurityUtils.getDeptId();
        var stats = cacheMonitor.getDeptStats(deptId);
        return AjaxResult.success(stats);
    }
    
    /**
     * 获取数据类型统计
     */
    @ApiOperation("获取数据类型统计")
    @PreAuthorize("@ss.hasPermi('system:cache:query')")
    @GetMapping("/stats/dataFlag")
    public AjaxResult getDataFlagStats() {
        var stats = cacheMonitor.getDataFlagStats();
        return AjaxResult.success(stats);
    }
    
    /**
     * 获取缓存使用情况
     */
    @ApiOperation("获取缓存使用情况")
    @PreAuthorize("@ss.hasPermi('system:cache:query')")
    @GetMapping("/usage")
    public AjaxResult getCacheUsage() {
        Map<String, Object> usage = cacheMonitor.getCacheUsage();
        return AjaxResult.success(usage);
    }
    
    /**
     * 获取预热统计
     */
    @ApiOperation("获取预热统计")
    @PreAuthorize("@ss.hasPermi('system:cache:query')")
    @GetMapping("/warmup/stats")
    public AjaxResult getWarmupStats() {
        Map<String, Object> stats = cacheWarmup.getWarmupStats();
        return AjaxResult.success(stats);
    }
    
    /**
     * 清除指定数据类型的缓存
     */
    @ApiOperation("清除数据类型缓存")
    @PreAuthorize("@ss.hasPermi('system:cache:remove')")
    @Log(title = "数据钻取缓存", businessType = BusinessType.DELETE)
    @DeleteMapping("/evict/dataFlag/{dataFlag}")
    public AjaxResult evictDataTypeCache(
            @ApiParam("数据标识") @PathVariable String dataFlag) {
        Long deptId = SecurityUtils.getDeptId();
        cacheManager.evictDataTypeCache(deptId, dataFlag);
        return AjaxResult.success("清除缓存成功");
    }
    
    /**
     * 清除当前部门的所有缓存
     */
    @ApiOperation("清除部门缓存")
    @PreAuthorize("@ss.hasPermi('system:cache:remove')")
    @Log(title = "数据钻取缓存", businessType = BusinessType.DELETE)
    @DeleteMapping("/evict/dept")
    public AjaxResult evictDeptCache() {
        Long deptId = SecurityUtils.getDeptId();
        cacheManager.evictDeptCache(deptId);
        return AjaxResult.success("清除部门缓存成功");
    }
    
    /**
     * 预热当前部门的历史数据
     */
    @ApiOperation("预热部门历史数据")
    @PreAuthorize("@ss.hasPermi('system:cache:edit')")
    @Log(title = "数据钻取缓存", businessType = BusinessType.UPDATE)
    @PostMapping("/warmup/dept")
    public AjaxResult warmupDeptData(
            @ApiParam("预热天数") @RequestParam(defaultValue = "7") int days) {
        
        if (days < 1 || days > 30) {
            return AjaxResult.error("预热天数必须在1-30之间");
        }
        
        Long deptId = SecurityUtils.getDeptId();
        cacheWarmup.warmupHistoricalData(deptId, days);
        return AjaxResult.success("预热任务已启动");
    }
    
    /**
     * 预热下一天的数据结构
     */
    @ApiOperation("预热下一天数据结构")
    @PreAuthorize("@ss.hasPermi('system:cache:edit')")
    @Log(title = "数据钻取缓存", businessType = BusinessType.UPDATE)
    @PostMapping("/warmup/nextDay")
    public AjaxResult warmupNextDay() {
        cacheWarmup.warmupNextDayStructure();
        return AjaxResult.success("预热下一天数据结构成功");
    }
    
    /**
     * 重置缓存统计数据
     */
    @ApiOperation("重置缓存统计")
    @PreAuthorize("@ss.hasPermi('system:cache:remove')")
    @Log(title = "数据钻取缓存", businessType = BusinessType.DELETE)
    @DeleteMapping("/stats/reset")
    public AjaxResult resetStats() {
        cacheMonitor.resetStats();
        return AjaxResult.success("重置统计数据成功");
    }
    
    /**
     * 清理过期的统计数据
     */
    @ApiOperation("清理过期统计数据")
    @PreAuthorize("@ss.hasPermi('system:cache:remove')")
    @Log(title = "数据钻取缓存", businessType = BusinessType.DELETE)
    @DeleteMapping("/stats/clean")
    public AjaxResult cleanExpiredStats() {
        cacheMonitor.cleanExpiredStats();
        return AjaxResult.success("清理过期统计数据成功");
    }
    
    /**
     * 清理过期的预热数据
     */
    @ApiOperation("清理过期预热数据")
    @PreAuthorize("@ss.hasPermi('system:cache:remove')")
    @Log(title = "数据钻取缓存", businessType = BusinessType.DELETE)
    @DeleteMapping("/warmup/clean")
    public AjaxResult cleanExpiredWarmup() {
        cacheWarmup.cleanExpiredWarmupData();
        return AjaxResult.success("清理过期预热数据成功");
    }
    
    /**
     * 获取缓存健康状态
     */
    @ApiOperation("获取缓存健康状态")
    @PreAuthorize("@ss.hasPermi('system:cache:query')")
    @GetMapping("/health")
    public AjaxResult getCacheHealth() {
        Map<String, Object> health = new HashMap<>();
        health.put("globalStats", cacheMonitor.getGlobalStats());
        health.put("cacheUsage", cacheMonitor.getCacheUsage());
        health.put("warmupStats", cacheWarmup.getWarmupStats());
        return AjaxResult.success(health);
    }
    
    /**
     * 获取缓存配置信息
     */
    @ApiOperation("获取缓存配置信息")
    @PreAuthorize("@ss.hasPermi('system:cache:query')")
    @GetMapping("/config")
    public AjaxResult getCacheConfig() {
        Map<String, Object> config = new HashMap<>();
        config.put("historicalDataExpiration", "30天");
        config.put("todayDataExpiration", "5分钟");
        config.put("supportedDataFlags", new String[]{
            "用水量", "用电量", "用气量", "压力露点", "供气压力", "产值",
            "总用水量", "总用电量", "水费", "电费", "总能耗费用",
            "碳排放量", "单位产值能耗", "材料损耗率", "损耗分析",
            "非计划停机时间", "报警数据"
        });
        config.put("supportedGroupOptions", new String[]{"day", "hour", "month"});
        config.put("cacheKeyPattern", "data_drill:{deptId}:{dataFlag}:{groupOption}:{timePoint}");
        return AjaxResult.success(config);
    }

    // ==================== 查询性能监控 API ====================

    /**
     * 获取全局查询性能统计
     */
    @ApiOperation("获取全局查询性能统计")
    @PreAuthorize("@ss.hasPermi('system:cache:query')")
    @GetMapping("/performance/global")
    public AjaxResult getGlobalPerformanceStats() {
        Map<String, Object> stats = performanceMonitor.getGlobalPerformanceStats();
        return AjaxResult.success(stats);
    }

    /**
     * 获取部门查询性能统计
     */
    @ApiOperation("获取部门查询性能统计")
    @PreAuthorize("@ss.hasPermi('system:cache:query')")
    @GetMapping("/performance/dept")
    public AjaxResult getDeptPerformanceStats() {
        Long deptId = SecurityUtils.getDeptId();
        var stats = performanceMonitor.getDeptPerformanceStats(deptId);
        return AjaxResult.success(stats);
    }

    /**
     * 获取慢查询统计
     */
    @ApiOperation("获取慢查询统计")
    @PreAuthorize("@ss.hasPermi('system:cache:query')")
    @GetMapping("/performance/slowQueries")
    public AjaxResult getSlowQueryStats() {
        var stats = performanceMonitor.getSlowQueryStats();
        return AjaxResult.success(stats);
    }

    /**
     * 获取数据类型性能统计
     */
    @ApiOperation("获取数据类型性能统计")
    @PreAuthorize("@ss.hasPermi('system:cache:query')")
    @GetMapping("/performance/dataFlag")
    public AjaxResult getDataFlagPerformanceStats() {
        var stats = performanceMonitor.getDataFlagPerformanceStats();
        return AjaxResult.success(stats);
    }

    /**
     * 获取性能趋势数据
     */
    @ApiOperation("获取性能趋势数据")
    @PreAuthorize("@ss.hasPermi('system:cache:query')")
    @GetMapping("/performance/trends")
    public AjaxResult getPerformanceTrends() {
        Map<String, Object> trends = performanceMonitor.getPerformanceTrends();
        return AjaxResult.success(trends);
    }

    /**
     * 重置查询性能统计
     */
    @ApiOperation("重置查询性能统计")
    @PreAuthorize("@ss.hasPermi('system:cache:remove')")
    @Log(title = "查询性能统计", businessType = BusinessType.DELETE)
    @DeleteMapping("/performance/reset")
    public AjaxResult resetPerformanceStats() {
        performanceMonitor.resetStats();
        return AjaxResult.success("重置查询性能统计成功");
    }

    // ==================== 缓存降级策略 API ====================

    /**
     * 获取降级状态
     */
    @ApiOperation("获取缓存降级状态")
    @PreAuthorize("@ss.hasPermi('system:cache:query')")
    @GetMapping("/fallback/status")
    public AjaxResult getFallbackStatus() {
        Map<String, Object> status = fallbackStrategy.getFallbackStatus();
        return AjaxResult.success(status);
    }

    /**
     * 获取降级统计
     */
    @ApiOperation("获取缓存降级统计")
    @PreAuthorize("@ss.hasPermi('system:cache:query')")
    @GetMapping("/fallback/stats")
    public AjaxResult getFallbackStats() {
        Map<String, Object> stats = fallbackStrategy.getFallbackStats();
        return AjaxResult.success(stats);
    }

    /**
     * 手动启用缓存
     */
    @ApiOperation("启用缓存")
    @PreAuthorize("@ss.hasPermi('system:cache:edit')")
    @Log(title = "缓存降级", businessType = BusinessType.UPDATE)
    @PostMapping("/fallback/enable")
    public AjaxResult enableCache() {
        fallbackStrategy.enableCache();
        return AjaxResult.success("缓存已启用");
    }

    /**
     * 手动禁用缓存
     */
    @ApiOperation("禁用缓存")
    @PreAuthorize("@ss.hasPermi('system:cache:edit')")
    @Log(title = "缓存降级", businessType = BusinessType.UPDATE)
    @PostMapping("/fallback/disable")
    public AjaxResult disableCache() {
        fallbackStrategy.disableCache();
        return AjaxResult.success("缓存已禁用，进入降级模式");
    }

    /**
     * 强制进入降级模式
     */
    @ApiOperation("强制降级模式")
    @PreAuthorize("@ss.hasPermi('system:cache:edit')")
    @Log(title = "缓存降级", businessType = BusinessType.UPDATE)
    @PostMapping("/fallback/force")
    public AjaxResult forceFallbackMode() {
        fallbackStrategy.forceFallbackMode();
        return AjaxResult.success("已强制进入降级模式");
    }

    /**
     * 退出降级模式
     */
    @ApiOperation("退出降级模式")
    @PreAuthorize("@ss.hasPermi('system:cache:edit')")
    @Log(title = "缓存降级", businessType = BusinessType.UPDATE)
    @PostMapping("/fallback/exit")
    public AjaxResult exitFallbackMode() {
        fallbackStrategy.exitFallbackMode();
        return AjaxResult.success("已尝试退出降级模式");
    }

    /**
     * 检查缓存健康状态
     */
    @ApiOperation("检查缓存健康状态")
    @PreAuthorize("@ss.hasPermi('system:cache:query')")
    @GetMapping("/fallback/healthCheck")
    public AjaxResult checkCacheHealth() {
        boolean healthy = fallbackStrategy.isCacheHealthy();
        Map<String, Object> result = new HashMap<>();
        result.put("healthy", healthy);
        result.put("status", healthy ? "健康" : "异常");
        result.put("checkTime", new Date());
        return AjaxResult.success(result);
    }

    // ==================== 缓存调试 API ====================

    /**
     * 调试单个时间点的缓存数据
     */
    @ApiOperation("调试缓存数据")
    @PreAuthorize("@ss.hasPermi('system:cache:query')")
    @GetMapping("/debug/timePoint")
    public AjaxResult debugCacheData(
            @ApiParam("数据标识") @RequestParam String dataFlag,
            @ApiParam("聚合选项") @RequestParam String groupOption,
            @ApiParam("时间点") @RequestParam String timePoint) {

        Long deptId = SecurityUtils.getDeptId();
        Map<String, Object> debugInfo = cacheManager.debugCacheData(deptId, dataFlag, groupOption, timePoint);
        return AjaxResult.success(debugInfo);
    }

    /**
     * 批量调试时间范围的缓存数据
     */
    @ApiOperation("批量调试缓存数据")
    @PreAuthorize("@ss.hasPermi('system:cache:query')")
    @GetMapping("/debug/timeRange")
    public AjaxResult debugCacheDataBatch(
            @ApiParam("数据标识") @RequestParam String dataFlag,
            @ApiParam("聚合选项") @RequestParam String groupOption,
            @ApiParam("开始日期") @RequestParam String startDate,
            @ApiParam("结束日期") @RequestParam String endDate) {

        try {
            Long deptId = SecurityUtils.getDeptId();

            // 解析日期
            Date start = new SimpleDateFormat("yyyy-MM-dd").parse(startDate);
            Date end = new SimpleDateFormat("yyyy-MM-dd").parse(endDate);

            Map<String, Object> debugInfo = cacheManager.debugCacheDataBatch(deptId, dataFlag, start, end, groupOption);
            return AjaxResult.success(debugInfo);

        } catch (Exception e) {
            return AjaxResult.error("日期格式错误，请使用yyyy-MM-dd格式");
        }
    }

    /**
     * 清理包含复杂对象的缓存数据
     */
    @ApiOperation("清理复杂缓存数据")
    @PreAuthorize("@ss.hasPermi('system:cache:remove')")
    @Log(title = "数据钻取缓存", businessType = BusinessType.DELETE)
    @DeleteMapping("/clean/complex")
    public AjaxResult cleanComplexCacheData() {
        Long deptId = SecurityUtils.getDeptId();
        Map<String, Object> cleanStats = cacheManager.cleanComplexCacheData(deptId);
        return AjaxResult.success("清理完成", cleanStats);
    }
}
