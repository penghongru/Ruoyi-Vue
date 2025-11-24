package com.ruoyi.iot.schedule;

import com.google.common.collect.BiMap;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.iot.handler.BaseHandler;
import com.ruoyi.iot.util.GatewayStatus;
import io.netty.channel.Channel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Channel清理定时任务
 * 定期检查并清理失效的Channel,避免半开连接问题
 * 
 * @author ruoyi
 */
@Component
public class ChannelCleanupTask {
    private static final Logger LOGGER = LoggerFactory.getLogger(ChannelCleanupTask.class);
    
    @Resource
    private IBsGatewayService gatewayService;
    
    /**
     * 定期清理失效的Channel
     * 每5分钟执行一次
     */
    @Scheduled(cron = "0 */5 * * * ?")
    public void cleanupInactiveChannels() {
        try {
            LOGGER.info("[Channel清理] 开始清理失效的Channel...");
            
            BiMap<Long, Channel> gatewayChannelMap = BaseHandler.gatewayChannelMap;
            int totalChannels = gatewayChannelMap.size();
            int inactiveCount = 0;
            int cleanedCount = 0;
            
            // 收集需要清理的网关ID
            List<Long> gatewayIdsToClean = new ArrayList<>();
            
            // 遍历所有Channel,检查是否活跃
            for (Map.Entry<Long, Channel> entry : gatewayChannelMap.entrySet()) {
                Long gatewayId = entry.getKey();
                Channel channel = entry.getValue();
                
                // 检查Channel是否活跃
                if (channel == null || !channel.isActive()) {
                    inactiveCount++;
                    gatewayIdsToClean.add(gatewayId);
                    
                    String gatewayCode = BaseHandler.getGatewayCode(channel);
                    LOGGER.warn("[Channel清理] 发现失效Channel: gatewayId={}, gatewayCode={}, isActive={}", 
                        gatewayId, gatewayCode, channel != null && channel.isActive());
                }
            }
            
            // 清理失效的Channel
            for (Long gatewayId : gatewayIdsToClean) {
                try {
                    Channel channel = gatewayChannelMap.remove(gatewayId);
                    if (channel != null) {
                        String gatewayCode = BaseHandler.getGatewayCode(channel);
                        
                        // 尝试关闭Channel
                        try {
                            if (channel.isOpen()) {
                                channel.close();
                            }
                        } catch (Exception e) {
                            LOGGER.warn("[Channel清理] 关闭Channel失败: gatewayCode={}, error={}", 
                                gatewayCode, e.getMessage());
                        }
                        
                        // 更新网关状态为离线
                        updateGatewayStatusToOffline(gatewayCode);
                        
                        cleanedCount++;
                        LOGGER.info("[Channel清理] 已清理失效Channel: gatewayId={}, gatewayCode={}", 
                            gatewayId, gatewayCode);
                    }
                } catch (Exception e) {
                    LOGGER.error("[Channel清理] 清理Channel异常: gatewayId={}, error={}", 
                        gatewayId, e.getMessage(), e);
                }
            }
            
            LOGGER.info("[Channel清理] 清理完成: 总数={}, 失效数={}, 已清理={}", 
                totalChannels, inactiveCount, cleanedCount);
                
        } catch (Exception e) {
            LOGGER.error("[Channel清理] 清理任务执行异常: {}", e.getMessage(), e);
        }
    }
    
    /**
     * 更新网关状态为离线
     * 
     * @param gatewayCode 网关编码
     */
    private void updateGatewayStatusToOffline(String gatewayCode) {
        try {
            if (gatewayCode == null || gatewayCode.isEmpty()) {
                return;
            }
            
            BsGateway gateway = gatewayService.selectBsGatewayByCode(gatewayCode);
            if (gateway != null && !GatewayStatus.OFFLINE.equals(gateway.getGatewayStatus())) {
                int updateResult = gatewayService.updateGatewayStatusOnly(gatewayCode, GatewayStatus.OFFLINE);
                if (updateResult > 0) {
                    LOGGER.info("[Channel清理] 网关[{}]状态已更新为离线", gatewayCode);
                } else {
                    LOGGER.warn("[Channel清理] 网关[{}]状态更新失败", gatewayCode);
                }
            }
        } catch (Exception e) {
            LOGGER.error("[Channel清理] 更新网关状态异常: gatewayCode={}, error={}", 
                gatewayCode, e.getMessage());
        }
    }
    
    /**
     * 打印Channel统计信息
     * 每10分钟执行一次
     */
    @Scheduled(cron = "0 */10 * * * ?")
    public void printChannelStatistics() {
        try {
            BiMap<Long, Channel> gatewayChannelMap = BaseHandler.gatewayChannelMap;
            int totalChannels = gatewayChannelMap.size();
            int activeChannels = 0;
            int inactiveChannels = 0;
            
            for (Channel channel : gatewayChannelMap.values()) {
                if (channel != null && channel.isActive()) {
                    activeChannels++;
                } else {
                    inactiveChannels++;
                }
            }
            
            LOGGER.info("[Channel统计] 总连接数={}, 活跃连接={}, 失效连接={}", 
                totalChannels, activeChannels, inactiveChannels);
                
        } catch (Exception e) {
            LOGGER.error("[Channel统计] 统计异常: {}", e.getMessage());
        }
    }
}

