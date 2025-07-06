package com.ruoyi.business.iot.controller;

import com.ruoyi.business.iot.util.TDengineConnectionPoolMonitor;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * TDengine连接池监控控制器
 * 提供Web接口查看连接池状态
 */
@RestController
@RequestMapping("/business/iot/connectionpool")
public class TDengineConnectionPoolController {

    @Autowired
    private TDengineConnectionPoolMonitor connectionPoolMonitor;

    /**
     * 获取所有TDengine连接池状态
     */
    @GetMapping("/status")
    public AjaxResult getAllConnectionPoolStatus() {
        try {
            Map<String, Map<String, Object>> allStatus = connectionPoolMonitor.getAllConnectionPoolStatus();
            return AjaxResult.success("获取连接池状态成功", allStatus);
        } catch (Exception e) {
            return AjaxResult.error("获取连接池状态失败: " + e.getMessage());
        }
    }

    /**
     * 获取指定数据源的连接池状态
     * @param dataSourceName 数据源名称 (main/collector/business)
     */
    @GetMapping("/status/{dataSourceName}")
    public AjaxResult getSpecificConnectionPoolStatus(@PathVariable String dataSourceName) {
        try {
            Map<String, Object> status = connectionPoolMonitor.getSpecificConnectionPoolStatus(dataSourceName);
            return AjaxResult.success("获取" + dataSourceName + "连接池状态成功", status);
        } catch (Exception e) {
            return AjaxResult.error("获取连接池状态失败: " + e.getMessage());
        }
    }

    /**
     * 检查连接池健康状态
     */
    @GetMapping("/health")
    public AjaxResult checkConnectionPoolHealth() {
        try {
            Map<String, Object> healthReport = connectionPoolMonitor.checkConnectionPoolHealth();
            return AjaxResult.success("连接池健康检查完成", healthReport);
        } catch (Exception e) {
            return AjaxResult.error("连接池健康检查失败: " + e.getMessage());
        }
    }

    /**
     * 将连接池状态记录到日志中
     */
    @GetMapping("/log")
    public AjaxResult logConnectionPoolStatus() {
        try {
            connectionPoolMonitor.logAllConnectionPoolStatus();
            return AjaxResult.success("连接池状态已记录到日志中");
        } catch (Exception e) {
            return AjaxResult.error("记录连接池状态失败: " + e.getMessage());
        }
    }
} 