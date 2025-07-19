package com.ruoyi.iot.startup;

import com.ruoyi.iot.collector.DeviceDataBuffer;
import com.ruoyi.iot.backup.DataBackupService;
import com.ruoyi.business.iot.util.TDengineConnectionPoolMonitor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Map;

/**
 * 系统健康检查器
 * 在系统启动时检查各个组件的健康状态，确保系统正常运行
 * 
 * @author system
 * @date 2025-01-19
 */
@Component
@Order(100) // 确保在其他组件初始化后执行
public class SystemHealthChecker implements CommandLineRunner {
    
    private static final Logger LOGGER = LoggerFactory.getLogger("iot-collector");
    
    @Resource
    private DeviceDataBuffer deviceDataBuffer;
    
    @Resource
    private DataBackupService dataBackupService;
    
    @Resource
    private TDengineConnectionPoolMonitor connectionPoolMonitor;
    
    @Override
    public void run(String... args) throws Exception {
        LOGGER.info("开始系统健康检查...");
        
        boolean allHealthy = true;
        
        // 检查缓冲区状态
        allHealthy &= checkBufferHealth();
        
        // 检查连接池状态
        allHealthy &= checkConnectionPoolHealth();
        
        // 检查备份服务状态
        allHealthy &= checkBackupServiceHealth();
        
        // 输出总体检查结果
        if (allHealthy) {
            LOGGER.info("✅ 系统健康检查完成，所有组件运行正常");
            LOGGER.info("=== 系统就绪，可以开始处理设备数据 ===");
        } else {
            LOGGER.error("❌ 系统健康检查发现问题，请检查上述错误信息");
            LOGGER.error("=== 系统可能无法正常处理设备数据 ===");
        }
        
        // 输出系统配置摘要
        printSystemSummary();
    }
    
    /**
     * 检查缓冲区健康状态
     */
    private boolean checkBufferHealth() {
        try {
            LOGGER.info("检查设备数据缓冲区...");
            
            String bufferStatus = deviceDataBuffer.getBufferStatus();
            LOGGER.info("缓冲区状态: {}", bufferStatus);
            
            // 解析缓冲区状态，检查是否正常
            if (bufferStatus.contains("主缓冲区:") && bufferStatus.contains("溢出缓冲区:")) {
                LOGGER.info("✅ 设备数据缓冲区运行正常");
                return true;
            } else {
                LOGGER.error("❌ 设备数据缓冲区状态异常");
                return false;
            }
            
        } catch (Exception e) {
            LOGGER.error("❌ 检查设备数据缓冲区失败: {}", e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 检查连接池健康状态
     */
    private boolean checkConnectionPoolHealth() {
        try {
            LOGGER.info("检查TDengine连接池...");
            
            Map<String, Map<String, Object>> allPools = connectionPoolMonitor.getAllConnectionPoolStatus();
            boolean allPoolsHealthy = true;
            
            for (Map.Entry<String, Map<String, Object>> entry : allPools.entrySet()) {
                String poolName = entry.getKey();
                Map<String, Object> poolStatus = entry.getValue();
                
                LOGGER.info("连接池 [{}] 状态:", poolName);
                for (Map.Entry<String, Object> statusEntry : poolStatus.entrySet()) {
                    LOGGER.info("  {} = {}", statusEntry.getKey(), statusEntry.getValue());
                }
                
                // 检查连接池是否健康
                Object activeCount = poolStatus.get("活跃连接数");
                Object maxActive = poolStatus.get("最大连接数");
                
                if (activeCount instanceof Integer && maxActive instanceof Integer) {
                    int active = (Integer) activeCount;
                    int max = (Integer) maxActive;
                    
                    if (active >= 0 && max > 0) {
                        LOGGER.info("✅ 连接池 [{}] 运行正常", poolName);
                    } else {
                        LOGGER.error("❌ 连接池 [{}] 配置异常", poolName);
                        allPoolsHealthy = false;
                    }
                } else {
                    LOGGER.warn("⚠️ 连接池 [{}] 状态信息不完整", poolName);
                }
            }
            
            // 执行健康检查
            Map<String, Object> healthCheck = connectionPoolMonitor.performHealthCheck();
            LOGGER.info("连接池健康检查结果:");
            for (Map.Entry<String, Object> entry : healthCheck.entrySet()) {
                LOGGER.info("  {} = {}", entry.getKey(), entry.getValue());
            }
            
            return allPoolsHealthy;
            
        } catch (Exception e) {
            LOGGER.error("❌ 检查TDengine连接池失败: {}", e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 检查备份服务健康状态
     */
    private boolean checkBackupServiceHealth() {
        try {
            LOGGER.info("检查数据备份服务...");
            
            String backupStatus = dataBackupService.getBackupStatus();
            LOGGER.info("备份服务状态: {}", backupStatus);
            
            if (backupStatus.contains("备份服务已禁用")) {
                LOGGER.info("ℹ️ 数据备份服务已禁用");
                return true; // 禁用不算异常
            } else if (backupStatus.contains("备份文件数:")) {
                LOGGER.info("✅ 数据备份服务运行正常");
                return true;
            } else {
                LOGGER.error("❌ 数据备份服务状态异常");
                return false;
            }
            
        } catch (Exception e) {
            LOGGER.error("❌ 检查数据备份服务失败: {}", e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 输出系统配置摘要
     */
    private void printSystemSummary() {
        LOGGER.info("=== 系统配置摘要 ===");
        
        try {
            // 缓冲区配置
            String bufferStatus = deviceDataBuffer.getBufferStatus();
            LOGGER.info("缓冲区配置: {}", bufferStatus);
            
            // 连接池配置
            Map<String, Map<String, Object>> allPools = connectionPoolMonitor.getAllConnectionPoolStatus();
            LOGGER.info("连接池数量: {}", allPools.size());
            
            for (String poolName : allPools.keySet()) {
                Map<String, Object> poolStatus = allPools.get(poolName);
                Object maxActive = poolStatus.get("最大连接数");
                Object minIdle = poolStatus.get("最小空闲连接数");
                LOGGER.info("  {} - 最大连接: {}, 最小空闲: {}", poolName, maxActive, minIdle);
            }
            
            // 备份服务配置
            String backupStatus = dataBackupService.getBackupStatus();
            LOGGER.info("备份服务: {}", backupStatus);
            
        } catch (Exception e) {
            LOGGER.warn("输出系统配置摘要失败: {}", e.getMessage());
        }
        
        LOGGER.info("=== 配置摘要结束 ===");
    }
    
    /**
     * 输出性能建议
     */
    private void printPerformanceRecommendations() {
        LOGGER.info("=== 性能优化建议 ===");
        
        try {
            // 分析当前配置并给出建议
            Map<String, Map<String, Object>> allPools = connectionPoolMonitor.getAllConnectionPoolStatus();
            
            for (Map.Entry<String, Map<String, Object>> entry : allPools.entrySet()) {
                String poolName = entry.getKey();
                Map<String, Object> poolStatus = entry.getValue();
                
                Object maxActive = poolStatus.get("最大连接数");
                Object activeCount = poolStatus.get("活跃连接数");
                
                if (maxActive instanceof Integer && activeCount instanceof Integer) {
                    int max = (Integer) maxActive;
                    int active = (Integer) activeCount;
                    
                    double usageRate = (double) active / max;
                    
                    if (usageRate > 0.8) {
                        LOGGER.info("建议: 连接池 [{}] 使用率较高 ({:.1f}%)，考虑增加最大连接数", 
                                   poolName, usageRate * 100);
                    } else if (usageRate < 0.1 && max > 50) {
                        LOGGER.info("建议: 连接池 [{}] 使用率较低 ({:.1f}%)，可以适当减少最大连接数", 
                                   poolName, usageRate * 100);
                    }
                }
            }
            
            // 缓冲区建议
            String bufferStatus = deviceDataBuffer.getBufferStatus();
            if (bufferStatus.contains("总丢失:")) {
                String[] parts = bufferStatus.split("总丢失:");
                if (parts.length > 1) {
                    try {
                        String droppedStr = parts[1].trim().split(",")[0].trim();
                        long dropped = Long.parseLong(droppedStr);
                        if (dropped > 0) {
                            LOGGER.info("建议: 检测到数据丢失 ({} 条)，建议增加缓冲区容量或处理线程数", dropped);
                        }
                    } catch (Exception e) {
                        // 忽略解析错误
                    }
                }
            }
            
        } catch (Exception e) {
            LOGGER.warn("生成性能建议失败: {}", e.getMessage());
        }
        
        LOGGER.info("=== 性能建议结束 ===");
    }
}
