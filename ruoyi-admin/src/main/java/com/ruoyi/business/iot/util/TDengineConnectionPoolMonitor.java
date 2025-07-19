package com.ruoyi.business.iot.util;

import com.alibaba.druid.pool.DruidDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

/**
 * TDengine连接池监控工具类
 * 用于监控和显示TDengine连接池的使用情况，帮助优化连接池配置
 */
@Component
public class TDengineConnectionPoolMonitor {
    private static final Logger log = LoggerFactory.getLogger(TDengineConnectionPoolMonitor.class);

    @Resource(name = "tdengineDataSource")
    private DataSource tdengineDataSource;

    @Resource(name = "tdengineCollectorDataSource")
    private DataSource tdengineCollectorDataSource;

    @Resource(name = "tdengineBusinessDataSource")
    private DataSource tdengineBusinessDataSource;

    /**
     * 获取所有TDengine连接池的状态信息
     *
     * @return 连接池状态映射
     */
    public Map<String, Map<String, Object>> getAllConnectionPoolStatus() {
        Map<String, Map<String, Object>> allStatus = new HashMap<>();
        
        allStatus.put("主数据源", getConnectionPoolStatus(tdengineDataSource));
        allStatus.put("采集数据源", getConnectionPoolStatus(tdengineCollectorDataSource));
        allStatus.put("业务数据源", getConnectionPoolStatus(tdengineBusinessDataSource));
        
        return allStatus;
    }

    /**
     * 获取单个数据源的连接池状态
     *
     * @param dataSource 数据源
     * @return 连接池状态信息
     */
    private Map<String, Object> getConnectionPoolStatus(DataSource dataSource) {
        Map<String, Object> status = new HashMap<>();
        
        if (dataSource instanceof DruidDataSource) {
            DruidDataSource druidDataSource = (DruidDataSource) dataSource;
            
            try {
                status.put("数据源名称", druidDataSource.getName());
                status.put("活跃连接数", druidDataSource.getActiveCount());
                status.put("空闲连接数", druidDataSource.getPoolingCount());
                status.put("最大连接数", druidDataSource.getMaxActive());
                status.put("最小空闲连接数", druidDataSource.getMinIdle());
                status.put("初始连接数", druidDataSource.getInitialSize());
                status.put("创建连接总数", druidDataSource.getCreateCount());
                status.put("销毁连接总数", druidDataSource.getDestroyCount());
                status.put("连接获取次数", druidDataSource.getConnectCount());
                status.put("连接关闭次数", druidDataSource.getCloseCount());
                status.put("连接泄漏数", druidDataSource.getRemoveAbandonedCount());
                status.put("等待获取连接次数", druidDataSource.getNotEmptyWaitCount());
                status.put("等待获取连接时间(ms)", druidDataSource.getNotEmptyWaitMillis());
                status.put("连接池状态", druidDataSource.isEnable() ? "启用" : "禁用");
            } catch (Exception e) {
                log.error("获取连接池状态失败", e);
                status.put("错误", "获取状态失败: " + e.getMessage());
            }
        } else {
            status.put("错误", "不是Druid数据源类型");
        }
        
        return status;
    }

    /**
     * 打印所有连接池状态到日志
     */
    public void logAllConnectionPoolStatus() {
        Map<String, Map<String, Object>> allStatus = getAllConnectionPoolStatus();
        
        log.info("=== TDengine连接池状态监控 ===");
        for (Map.Entry<String, Map<String, Object>> entry : allStatus.entrySet()) {
            String poolName = entry.getKey();
            Map<String, Object> status = entry.getValue();
            
            log.info("【{}】连接池状态:", poolName);
            for (Map.Entry<String, Object> statusEntry : status.entrySet()) {
                log.info("  {} = {}", statusEntry.getKey(), statusEntry.getValue());
            }
            log.info("  连接池使用率 = {:.2f}%", calculateUsageRate(status));
            log.info("----------------------------------------");
        }
    }

    /**
     * 计算连接池使用率
     *
     * @param status 连接池状态信息
     * @return 使用率百分比
     */
    private double calculateUsageRate(Map<String, Object> status) {
        try {
            Object activeCountObj = status.get("活跃连接数");
            Object maxActiveObj = status.get("最大连接数");
            
            if (activeCountObj instanceof Integer && maxActiveObj instanceof Integer) {
                int activeCount = (Integer) activeCountObj;
                int maxActive = (Integer) maxActiveObj;
                
                if (maxActive > 0) {
                    return (double) activeCount / maxActive * 100;
                }
            }
        } catch (Exception e) {
            log.warn("计算连接池使用率失败", e);
        }
        return 0.0;
    }

    /**
     * 获取指定数据源的连接池状态
     *
     * @param dataSourceName 数据源名称 (main/collector/business)
     * @return 连接池状态信息
     */
    public Map<String, Object> getSpecificConnectionPoolStatus(String dataSourceName) {
        switch (dataSourceName.toLowerCase()) {
            case "main":
            case "主数据源":
                return getConnectionPoolStatus(tdengineDataSource);
            case "collector":
            case "采集数据源":
                return getConnectionPoolStatus(tdengineCollectorDataSource);
            case "business":
            case "业务数据源":
                return getConnectionPoolStatus(tdengineBusinessDataSource);
            default:
                Map<String, Object> error = new HashMap<>();
                error.put("错误", "未知的数据源名称: " + dataSourceName);
                return error;
        }
    }

    /**
     * 检查连接池健康状态
     *
     * @return 健康状态报告
     */
    public Map<String, Object> checkConnectionPoolHealth() {
        Map<String, Object> healthReport = new HashMap<>();
        Map<String, Map<String, Object>> allStatus = getAllConnectionPoolStatus();

        for (Map.Entry<String, Map<String, Object>> entry : allStatus.entrySet()) {
            String poolName = entry.getKey();
            Map<String, Object> status = entry.getValue();

            Map<String, Object> healthInfo = new HashMap<>();

            // 检查是否有连接泄漏
            Object leakCount = status.get("连接泄漏数");
            if (leakCount instanceof Long && (Long) leakCount > 0) {
                healthInfo.put("连接泄漏警告", "检测到 " + leakCount + " 个连接泄漏");
            }

            // 检查使用率
            double usageRate = calculateUsageRate(status);
            if (usageRate > 80) {
                healthInfo.put("高使用率警告", String.format("连接池使用率 %.2f%% 过高", usageRate));
            }

            // 检查等待时间
            Object waitTime = status.get("等待获取连接时间(ms)");
            if (waitTime instanceof Long && (Long) waitTime > 5000) {
                healthInfo.put("等待时间警告", "最大等待时间 " + waitTime + "ms 过长");
            }

            healthReport.put(poolName, healthInfo.isEmpty() ? "健康" : healthInfo);
        }

        return healthReport;
    }

    /**
     * 执行健康检查（别名方法，用于兼容性）
     *
     * @return 健康状态报告
     */
    public Map<String, Object> performHealthCheck() {
        return checkConnectionPoolHealth();
    }

    /**
     * 监控连接池回收错误
     */
    public void monitorRecycleErrors() {
        Map<String, Map<String, Object>> allStatus = getAllConnectionPoolStatus();

        for (Map.Entry<String, Map<String, Object>> entry : allStatus.entrySet()) {
            String poolName = entry.getKey();
            Map<String, Object> status = entry.getValue();

            // 检查是否有连接回收错误
            Object recycleErrorCount = status.get("回收错误数");
            if (recycleErrorCount instanceof Long && (Long) recycleErrorCount > 0) {
                log.warn("连接池 [{}] 检测到连接回收错误: {} 次，这通常是TDengine连接池的正常现象",
                        poolName, recycleErrorCount);
            }

            // 检查连接池状态
            Object activeCount = status.get("活跃连接数");
            Object maxActive = status.get("最大连接数");

            if (activeCount instanceof Integer && maxActive instanceof Integer) {
                int active = (Integer) activeCount;
                int max = (Integer) maxActive;
                double usageRate = (double) active / max;

                if (usageRate > 0.9) {
                    log.warn("连接池 [{}] 使用率过高: {:.1f}% ({}/{})",
                            poolName, usageRate * 100, active, max);
                }
            }
        }
    }
}