package com.ruoyi.iot.controller;

import com.ruoyi.business.iot.util.TDengineCollectorJdbcUtil;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.iot.cache.SubTableCacheManager;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

/**
 * IOT缓存管理控制器
 * 
 * @author system
 * @date 2025-01-09
 */
@Api(tags = "IOT缓存管理")
@RestController
@RequestMapping("/iot/cache")
public class IotCacheController extends BaseController {
    
    @Resource
    private SubTableCacheManager subTableCacheManager;
    
    @Resource
    private TDengineCollectorJdbcUtil tdengineCollectorJdbcUtil;
    
    @ApiOperation("获取子表缓存统计信息")
    @GetMapping("/subtable/statistics")
    public AjaxResult getSubTableCacheStatistics() {
        Map<String, Object> result = new HashMap<>();
        result.put("cacheSize", subTableCacheManager.getCacheSize());
        result.put("hitRate", subTableCacheManager.getCacheHitRate());
        result.put("statistics", subTableCacheManager.getStatistics());
        result.put("jdbcStatistics", tdengineCollectorJdbcUtil.getCacheStatistics());
        
        return AjaxResult.success(result);
    }
    
    @ApiOperation("清空子表缓存")
    @PostMapping("/subtable/clear")
    public AjaxResult clearSubTableCache() {
        int sizeBefore = subTableCacheManager.getCacheSize();
        subTableCacheManager.clearCache();
        
        Map<String, Object> result = new HashMap<>();
        result.put("message", "子表缓存已清空");
        result.put("clearedCount", sizeBefore);
        
        return AjaxResult.success(result);
    }
    
    @ApiOperation("获取所有缓存的子表")
    @GetMapping("/subtable/list")
    public AjaxResult getCachedSubTables() {
        return AjaxResult.success(subTableCacheManager.getAllCachedSubTables());
    }
    
    @ApiOperation("手动添加子表到缓存")
    @PostMapping("/subtable/add")
    public AjaxResult addSubTableToCache(@RequestParam("subTableName") String subTableName) {
        subTableCacheManager.addSubTableToCache(subTableName);
        
        Map<String, Object> result = new HashMap<>();
        result.put("message", "子表已添加到缓存");
        result.put("subTableName", subTableName);
        result.put("cacheSize", subTableCacheManager.getCacheSize());
        
        return AjaxResult.success(result);
    }
    
    @ApiOperation("从缓存中移除子表")
    @DeleteMapping("/subtable/remove")
    public AjaxResult removeSubTableFromCache(@RequestParam("subTableName") String subTableName) {
        boolean removed = subTableCacheManager.removeSubTableFromCache(subTableName);
        
        Map<String, Object> result = new HashMap<>();
        result.put("message", removed ? "子表已从缓存中移除" : "子表不存在于缓存中");
        result.put("subTableName", subTableName);
        result.put("removed", removed);
        result.put("cacheSize", subTableCacheManager.getCacheSize());
        
        return AjaxResult.success(result);
    }
    
    @ApiOperation("获取缓存详细信息")
    @GetMapping("/info")
    public AjaxResult getCacheInfo() {
        Map<String, Object> result = new HashMap<>();
        
        // 子表缓存信息
        Map<String, Object> subTableInfo = new HashMap<>();
        subTableInfo.put("size", subTableCacheManager.getCacheSize());
        subTableInfo.put("hitRate", subTableCacheManager.getCacheHitRate());
        subTableInfo.put("statistics", subTableCacheManager.getStatistics());
        
        // JDBC工具统计信息
        Map<String, Object> jdbcInfo = new HashMap<>();
        jdbcInfo.put("statistics", tdengineCollectorJdbcUtil.getCacheStatistics());
        
        result.put("subTableCache", subTableInfo);
        result.put("jdbcUtil", jdbcInfo);
        result.put("timestamp", System.currentTimeMillis());
        
        return AjaxResult.success(result);
    }
}
