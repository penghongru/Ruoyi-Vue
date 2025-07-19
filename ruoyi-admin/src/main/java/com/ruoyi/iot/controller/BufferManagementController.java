package com.ruoyi.iot.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.iot.collector.DeviceDataBuffer;
import com.ruoyi.iot.monitor.BufferMonitorService;
import com.ruoyi.iot.backup.DataBackupService;
import com.ruoyi.business.iot.util.TDengineConnectionPoolMonitor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

/**
 * 缓冲区管理控制器
 * 提供缓冲区状态监控、管理和故障排查功能
 * 
 * @author system
 * @date 2025-01-19
 */
@RestController
@RequestMapping("/iot/buffer")
public class BufferManagementController extends BaseController {
    
    @Resource
    private DeviceDataBuffer deviceDataBuffer;
    
    @Resource
    private BufferMonitorService bufferMonitorService;
    
    @Resource
    private DataBackupService dataBackupService;
    
    @Resource
    private TDengineConnectionPoolMonitor connectionPoolMonitor;
    
    /**
     * 获取缓冲区状态
     */
    @PreAuthorize("@ss.hasPermi('iot:buffer:status')")
    @GetMapping("/status")
    public AjaxResult getBufferStatus() {
        try {
            Map<String, Object> status = new HashMap<>();
            
            // 缓冲区基本状态
            status.put("bufferStatus", deviceDataBuffer.getBufferStatus());
            
            // 监控报告
            status.put("monitorReport", bufferMonitorService.getMonitorReport());
            
            // 备份状态
            status.put("backupStatus", dataBackupService.getBackupStatus());
            
            // 连接池状态
            status.put("connectionPools", connectionPoolMonitor.getAllConnectionPoolStatus());
            
            return AjaxResult.success("获取缓冲区状态成功", status);
            
        } catch (Exception e) {
            logger.error("获取缓冲区状态失败", e);
            return AjaxResult.error("获取缓冲区状态失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取详细的性能指标
     */
    @PreAuthorize("@ss.hasPermi('iot:buffer:metrics')")
    @GetMapping("/metrics")
    public AjaxResult getMetrics() {
        try {
            Map<String, Object> metrics = new HashMap<>();
            
            // 缓冲区指标
            String bufferStatus = deviceDataBuffer.getBufferStatus();
            metrics.put("buffer", parseBufferMetrics(bufferStatus));
            
            // 连接池指标
            Map<String, Map<String, Object>> poolStatus = connectionPoolMonitor.getAllConnectionPoolStatus();
            metrics.put("connectionPools", poolStatus);
            
            // 健康检查
            Map<String, Object> healthCheck = connectionPoolMonitor.performHealthCheck();
            metrics.put("healthCheck", healthCheck);
            
            return AjaxResult.success("获取性能指标成功", metrics);
            
        } catch (Exception e) {
            logger.error("获取性能指标失败", e);
            return AjaxResult.error("获取性能指标失败: " + e.getMessage());
        }
    }
    
    /**
     * 强制刷新缓冲区
     */
    @PreAuthorize("@ss.hasPermi('iot:buffer:flush')")
    @PostMapping("/flush")
    public AjaxResult flushBuffer() {
        try {
            deviceDataBuffer.flush();
            return AjaxResult.success("缓冲区刷新成功");
        } catch (Exception e) {
            logger.error("刷新缓冲区失败", e);
            return AjaxResult.error("刷新缓冲区失败: " + e.getMessage());
        }
    }
    
    /**
     * 重置监控指标
     */
    @PreAuthorize("@ss.hasPermi('iot:buffer:reset')")
    @PostMapping("/reset-metrics")
    public AjaxResult resetMetrics() {
        try {
            bufferMonitorService.resetMetrics();
            return AjaxResult.success("监控指标重置成功");
        } catch (Exception e) {
            logger.error("重置监控指标失败", e);
            return AjaxResult.error("重置监控指标失败: " + e.getMessage());
        }
    }
    
    /**
     * 手动触发备份数据恢复
     */
    @PreAuthorize("@ss.hasPermi('iot:buffer:recover')")
    @PostMapping("/recover-backup")
    public AjaxResult recoverBackup() {
        try {
            dataBackupService.recoverBackupData();
            return AjaxResult.success("备份数据恢复任务已触发");
        } catch (Exception e) {
            logger.error("触发备份数据恢复失败", e);
            return AjaxResult.error("触发备份数据恢复失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取连接池详细状态
     */
    @PreAuthorize("@ss.hasPermi('iot:buffer:connection')")
    @GetMapping("/connection-pools")
    public AjaxResult getConnectionPools() {
        try {
            Map<String, Object> result = new HashMap<>();
            
            // 所有连接池状态
            result.put("allPools", connectionPoolMonitor.getAllConnectionPoolStatus());
            
            // 健康检查
            result.put("healthCheck", connectionPoolMonitor.performHealthCheck());
            
            return AjaxResult.success("获取连接池状态成功", result);
            
        } catch (Exception e) {
            logger.error("获取连接池状态失败", e);
            return AjaxResult.error("获取连接池状态失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取指定连接池状态
     */
    @PreAuthorize("@ss.hasPermi('iot:buffer:connection')")
    @GetMapping("/connection-pools/{poolName}")
    public AjaxResult getSpecificConnectionPool(@PathVariable String poolName) {
        try {
            Map<String, Object> poolStatus = connectionPoolMonitor.getSpecificConnectionPoolStatus(poolName);
            return AjaxResult.success("获取连接池状态成功", poolStatus);
        } catch (Exception e) {
            logger.error("获取指定连接池状态失败", e);
            return AjaxResult.error("获取指定连接池状态失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取系统健康状态
     */
    @PreAuthorize("@ss.hasPermi('iot:buffer:health')")
    @GetMapping("/health")
    public AjaxResult getSystemHealth() {
        try {
            Map<String, Object> health = new HashMap<>();
            
            // 缓冲区健康状态
            String bufferStatus = deviceDataBuffer.getBufferStatus();
            health.put("bufferHealth", analyzeBufferHealth(bufferStatus));
            
            // 连接池健康状态
            health.put("connectionPoolHealth", connectionPoolMonitor.performHealthCheck());
            
            // 备份服务状态
            health.put("backupHealth", dataBackupService.getBackupStatus());
            
            // 整体健康评分
            health.put("overallHealth", calculateOverallHealth(health));
            
            return AjaxResult.success("获取系统健康状态成功", health);
            
        } catch (Exception e) {
            logger.error("获取系统健康状态失败", e);
            return AjaxResult.error("获取系统健康状态失败: " + e.getMessage());
        }
    }
    
    /**
     * 解析缓冲区指标
     */
    private Map<String, Object> parseBufferMetrics(String bufferStatus) {
        Map<String, Object> metrics = new HashMap<>();
        
        try {
            // 解析状态字符串，提取关键指标
            // 格式: "主缓冲区: x/y, 溢出缓冲区: a/b, 总接收: c, 总处理: d, 总丢失: e"
            String[] parts = bufferStatus.split(",");
            
            for (String part : parts) {
                String trimmed = part.trim();
                if (trimmed.startsWith("主缓冲区:")) {
                    String[] values = trimmed.substring("主缓冲区:".length()).trim().split("/");
                    if (values.length == 2) {
                        metrics.put("mainBufferUsed", Integer.parseInt(values[0].trim()));
                        metrics.put("mainBufferCapacity", Integer.parseInt(values[1].trim()));
                    }
                } else if (trimmed.startsWith("溢出缓冲区:")) {
                    String[] values = trimmed.substring("溢出缓冲区:".length()).trim().split("/");
                    if (values.length == 2) {
                        metrics.put("overflowBufferUsed", Integer.parseInt(values[0].trim()));
                        metrics.put("overflowBufferCapacity", Integer.parseInt(values[1].trim()));
                    }
                } else if (trimmed.startsWith("总接收:")) {
                    metrics.put("totalReceived", Long.parseLong(trimmed.substring("总接收:".length()).trim()));
                } else if (trimmed.startsWith("总处理:")) {
                    metrics.put("totalProcessed", Long.parseLong(trimmed.substring("总处理:".length()).trim()));
                } else if (trimmed.startsWith("总丢失:")) {
                    metrics.put("totalDropped", Long.parseLong(trimmed.substring("总丢失:".length()).trim()));
                }
            }
            
        } catch (Exception e) {
            logger.warn("解析缓冲区指标失败: {}", e.getMessage());
            metrics.put("parseError", e.getMessage());
        }
        
        return metrics;
    }
    
    /**
     * 分析缓冲区健康状态
     */
    private Map<String, Object> analyzeBufferHealth(String bufferStatus) {
        Map<String, Object> health = new HashMap<>();
        Map<String, Object> metrics = parseBufferMetrics(bufferStatus);
        
        // 计算使用率
        if (metrics.containsKey("mainBufferUsed") && metrics.containsKey("mainBufferCapacity")) {
            int used = (Integer) metrics.get("mainBufferUsed");
            int capacity = (Integer) metrics.get("mainBufferCapacity");
            double usageRate = (double) used / capacity;
            
            health.put("mainBufferUsageRate", usageRate);
            health.put("mainBufferStatus", usageRate > 0.8 ? "WARNING" : usageRate > 0.5 ? "CAUTION" : "HEALTHY");
        }
        
        // 检查是否有数据丢失
        if (metrics.containsKey("totalDropped")) {
            long dropped = (Long) metrics.get("totalDropped");
            health.put("dataLossStatus", dropped > 0 ? "DATA_LOSS_DETECTED" : "NO_DATA_LOSS");
        }
        
        return health;
    }
    
    /**
     * 计算整体健康评分
     */
    private String calculateOverallHealth(Map<String, Object> healthData) {
        // 简单的健康评分逻辑
        // 实际应用中可以根据具体需求制定更复杂的评分规则
        
        boolean hasWarnings = false;
        boolean hasErrors = false;
        
        // 检查各个组件的健康状态
        for (Object value : healthData.values()) {
            if (value instanceof Map) {
                Map<?, ?> componentHealth = (Map<?, ?>) value;
                for (Object status : componentHealth.values()) {
                    if (status instanceof String) {
                        String statusStr = (String) status;
                        if (statusStr.contains("WARNING") || statusStr.contains("CAUTION")) {
                            hasWarnings = true;
                        }
                        if (statusStr.contains("ERROR") || statusStr.contains("CRITICAL") || statusStr.contains("DATA_LOSS")) {
                            hasErrors = true;
                        }
                    }
                }
            }
        }
        
        if (hasErrors) {
            return "CRITICAL";
        } else if (hasWarnings) {
            return "WARNING";
        } else {
            return "HEALTHY";
        }
    }
}
