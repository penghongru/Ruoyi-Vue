package com.ruoyi.iot.monitor;

import com.ruoyi.iot.collector.DeviceDataBuffer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 缓冲区监控服务
 * 负责监控设备数据缓冲区的健康状态，提供告警和自动调优功能
 * 
 * @author system
 * @date 2025-01-19
 */
@Service
public class BufferMonitorService {
    
    private static final Logger LOGGER = LoggerFactory.getLogger("iot-collector");
    
    @Resource
    private DeviceDataBuffer deviceDataBuffer;
    
    // 监控指标
    private final AtomicLong lastAlertTime = new AtomicLong(0);
    private final AtomicLong consecutiveHighUsage = new AtomicLong(0);
    
    // 告警阈值配置
    private static final long ALERT_INTERVAL_MS = 5 * 60 * 1000; // 5分钟告警间隔
    private static final int HIGH_USAGE_THRESHOLD = 3; // 连续高使用率次数阈值
    
    /**
     * 定期检查缓冲区状态
     * 每分钟执行一次
     */
    @Scheduled(fixedRate = 60000)
    public void checkBufferHealth() {
        try {
            String status = deviceDataBuffer.getBufferStatus();
            
            // 解析状态信息（这里简化处理，实际可以通过专门的方法获取详细指标）
            if (isHighUsage(status)) {
                handleHighUsage(status);
            } else {
                // 重置连续高使用率计数
                consecutiveHighUsage.set(0);
            }
            
            // 记录详细状态（仅在调试模式下）
            LOGGER.debug("缓冲区健康检查: {}", status);
            
        } catch (Exception e) {
            LOGGER.error("缓冲区健康检查异常: {}", e.getMessage(), e);
        }
    }
    
    /**
     * 检查是否为高使用率状态
     */
    private boolean isHighUsage(String status) {
        // 简单的字符串解析，实际应该通过专门的API获取指标
        // 这里假设状态格式为: "主缓冲区: x/y, 溢出缓冲区: a/b, ..."
        try {
            if (status.contains("主缓冲区:")) {
                String[] parts = status.split(",");
                for (String part : parts) {
                    if (part.trim().startsWith("主缓冲区:")) {
                        String bufferInfo = part.trim().substring("主缓冲区:".length()).trim();
                        String[] numbers = bufferInfo.split("/");
                        if (numbers.length == 2) {
                            int current = Integer.parseInt(numbers[0].trim());
                            int capacity = Integer.parseInt(numbers[1].trim());
                            double usage = (double) current / capacity;
                            return usage > 0.8; // 80%使用率阈值
                        }
                    }
                }
            }
        } catch (Exception e) {
            LOGGER.warn("解析缓冲区状态失败: {}", e.getMessage());
        }
        return false;
    }
    
    /**
     * 处理高使用率情况
     */
    private void handleHighUsage(String status) {
        long currentTime = System.currentTimeMillis();
        long consecutiveCount = consecutiveHighUsage.incrementAndGet();
        
        // 检查是否需要发送告警
        if (consecutiveCount >= HIGH_USAGE_THRESHOLD) {
            long lastAlert = lastAlertTime.get();
            if (currentTime - lastAlert > ALERT_INTERVAL_MS) {
                if (lastAlertTime.compareAndSet(lastAlert, currentTime)) {
                    sendHighUsageAlert(status, consecutiveCount);
                }
            }
        }
        
        LOGGER.warn("缓冲区高使用率警告 (连续{}次): {}", consecutiveCount, status);
    }
    
    /**
     * 发送高使用率告警
     */
    private void sendHighUsageAlert(String status, long consecutiveCount) {
        LOGGER.error("【严重告警】设备数据缓冲区持续高使用率！连续{}次检测到高使用率，当前状态: {}", 
                    consecutiveCount, status);
        
        // 这里可以集成告警系统，如发送邮件、短信、钉钉消息等
        // 例如：
        // alertService.sendAlert("缓冲区高使用率告警", status);
        
        // 记录到系统日志
        LOGGER.error("建议检查以下项目：");
        LOGGER.error("1. TDengine数据库连接是否正常");
        LOGGER.error("2. 数据写入性能是否存在瓶颈");
        LOGGER.error("3. 是否有大量设备同时上报数据");
        LOGGER.error("4. 考虑增加处理线程数或缓冲区容量");
    }
    
    /**
     * 获取缓冲区监控报告
     */
    public String getMonitorReport() {
        String status = deviceDataBuffer.getBufferStatus();
        long consecutiveCount = consecutiveHighUsage.get();
        long lastAlert = lastAlertTime.get();
        
        StringBuilder report = new StringBuilder();
        report.append("=== 缓冲区监控报告 ===\n");
        report.append("当前状态: ").append(status).append("\n");
        report.append("连续高使用率次数: ").append(consecutiveCount).append("\n");
        
        if (lastAlert > 0) {
            long timeSinceLastAlert = System.currentTimeMillis() - lastAlert;
            report.append("上次告警时间: ").append(timeSinceLastAlert / 1000).append("秒前\n");
        } else {
            report.append("上次告警时间: 无\n");
        }
        
        return report.toString();
    }
    
    /**
     * 重置监控指标
     */
    public void resetMetrics() {
        consecutiveHighUsage.set(0);
        lastAlertTime.set(0);
        LOGGER.info("缓冲区监控指标已重置");
    }
}
