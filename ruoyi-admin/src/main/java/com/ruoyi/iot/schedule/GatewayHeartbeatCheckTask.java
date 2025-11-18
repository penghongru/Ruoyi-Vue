package com.ruoyi.iot.schedule;

import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.iot.gateway.GatewayCacheManager;
import com.ruoyi.iot.util.GatewayStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 网关心跳检测定时任务
 *
 * 功能说明：
 * 1. 每分钟检查一次所有网关的心跳时间和读取时间
 * 2. 离线判断逻辑：心跳时间和读取时间都超过 180 秒（3分钟）才判定为离线
 * 3. 原因：App调用设备数据上报接口时会更新读取时间,但不会发送心跳包
 * 4. 心跳包发送间隔：60秒，允许遗漏3次（即 180秒）
 *
 * @author hongru
 * @date 2025-01-13
 */
@Component
public class GatewayHeartbeatCheckTask {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(GatewayHeartbeatCheckTask.class);
    
    /**
     * 心跳超时阈值（毫秒）
     * 心跳间隔 60秒 × 3次 = 180秒 = 180000毫秒
     */
    private static final long HEARTBEAT_TIMEOUT_MILLIS = 180000L;

    @Resource
    private IBsGatewayService gatewayService;

    @Resource
    private GatewayCacheManager gatewayCacheManager;
    
    /**
     * 检查网关心跳超时
     * 每分钟执行一次
     */
    @Scheduled(cron = "0 * * * * ?")
    public void checkGatewayHeartbeat() {
        try {
            LOGGER.info("[网关心跳检测] 开始检查网关心跳超时");
            
            // 查询所有网关
            BsGateway queryParam = new BsGateway();
            List<BsGateway> allGateways = gatewayService.selectBsGatewayList(queryParam);
            
            if (allGateways == null || allGateways.isEmpty()) {
                LOGGER.info("[网关心跳检测] 没有找到任何网关");
                return;
            }
            
            LOGGER.info("[网关心跳检测] 共找到 {} 个网关，开始检查", allGateways.size());
            
            int offlineCount = 0;
            long currentTime = System.currentTimeMillis();
            
            for (BsGateway gateway : allGateways) {
                try {
                    // 检查网关心跳超时
                    if (isHeartbeatTimeout(gateway, currentTime)) {
                        // 只有当前状态不是"离线"时才更新
                        if (!GatewayStatus.OFFLINE.equals(gateway.getGatewayStatus())) {
                            LOGGER.warn("[网关心跳检测] 网关[{}]心跳超时，最后心跳时间: {}，当前状态: {}，即将设置为离线",
                                gateway.getCode(),
                                gateway.getHeartbeatDate(),
                                gateway.getGatewayStatus());

                            // 性能优化：只更新gateway_status字段，避免全表更新和不必要的业务逻辑
                            int updateResult = gatewayService.updateGatewayStatusOnly(
                                gateway.getCode(), GatewayStatus.OFFLINE);

                            if (updateResult > 0) {
                                LOGGER.info("[网关心跳检测] 网关[{}]已设置为离线（心跳超时）", gateway.getCode());
                                offlineCount++;
                            } else {
                                LOGGER.warn("[网关心跳检测] 网关[{}]状态更新失败，数据库更新结果: {}",
                                    gateway.getCode(), updateResult);
                            }
                        } else {
                            LOGGER.info("[网关心跳检测] 网关[{}]已经是离线状态，跳过更新", gateway.getCode());
                        }
                    } else {
                        LOGGER.info("[网关心跳检测] 网关[{}]心跳正常，最后心跳时间: {}，当前状态: {}",
                            gateway.getCode(),
                            gateway.getHeartbeatDate(),
                            gateway.getGatewayStatus());
                    }
                } catch (Exception e) {
                    LOGGER.error("[网关心跳检测] 检查网关[{}]心跳时发生异常: {}", 
                        gateway.getCode(), e.getMessage(), e);
                }
            }
            
            if (offlineCount > 0) {
                LOGGER.info("[网关心跳检测] 本次检查完成，共 {} 个网关，{} 个网关因心跳超时被设置为离线",
                    allGateways.size(), offlineCount);
            } else {
                LOGGER.info("[网关心跳检测] 本次检查完成，共 {} 个网关，所有网关心跳正常", allGateways.size());
            }
            
        } catch (Exception e) {
            LOGGER.error("[网关心跳检测] 检查网关心跳时发生异常: {}", e.getMessage(), e);
        }
    }
    
    /**
     * 判断网关心跳是否超时
     *
     * 离线判断逻辑：
     * 1. 优先检查读取时间(readDate)，如果读取时间在阈值内，说明网关在线（App正在上报数据）
     * 2. 如果读取时间超时，再检查心跳时间(heartbeatDate)
     * 3. 只有当读取时间和心跳时间都超时时，才判定为离线
     *
     * 原因：App调用设备数据上报接口时会更新读取时间，但不会发送心跳包
     *
     * @param gateway 网关对象
     * @param currentTime 当前时间（毫秒）
     * @return true-超时，false-未超时
     */
    private boolean isHeartbeatTimeout(BsGateway gateway, long currentTime) {
        Date heartbeatDate = gateway.getHeartbeatDate();
        Date readDate = gateway.getReadDate();

        // 1. 优先检查读取时间
        if (readDate != null) {
            long readTime = readDate.getTime();
            long readTimeDiff = currentTime - readTime;

            LOGGER.info("[网关心跳检测] 网关[{}]读取时间差: {} 毫秒 ({} 秒)",
                gateway.getCode(), readTimeDiff, readTimeDiff / 1000);

            // 如果读取时间在阈值内，说明网关在线（App正在上报数据）
            if (readTimeDiff < HEARTBEAT_TIMEOUT_MILLIS) {
                LOGGER.info("[网关心跳检测] 网关[{}]读取时间正常，判定为在线", gateway.getCode());
                return false;
            }
        }

        // 2. 读取时间超时或不存在，检查心跳时间
        if (heartbeatDate == null) {
            // 如果没有心跳时间，检查注册时间
            Date signDate = gateway.getSignDate();

            // 如果也没有注册时间，认为超时
            if (signDate == null) {
                LOGGER.warn("[网关心跳检测] 网关[{}]没有心跳时间、读取时间和注册时间记录，判定为超时",
                    gateway.getCode());
                return true;
            }

            // 计算注册时间差（毫秒）
            long signTime = signDate.getTime();
            long signTimeDiff = currentTime - signTime;

            // 如果注册时间在 5 分钟内，认为是刚注册的网关，不判定为超时
            // 给网关足够的时间发送第一个心跳包（心跳间隔 60 秒 + 缓冲时间）
            long registerGracePeriod = 300000L; // 5 分钟 = 300 秒 = 300000 毫秒

            if (signTimeDiff < registerGracePeriod) {
                LOGGER.info("[网关心跳检测] 网关[{}]没有心跳时间记录，但注册时间在 {} 秒内，暂不判定为超时",
                    gateway.getCode(), signTimeDiff / 1000);
                return false;
            } else {
                LOGGER.warn("[网关心跳检测] 网关[{}]没有心跳时间记录，且注册时间已超过 {} 秒，判定为超时",
                    gateway.getCode(), signTimeDiff / 1000);
                return true;
            }
        }

        // 3. 计算心跳时间差（毫秒）
        long heartbeatTime = heartbeatDate.getTime();
        long heartbeatTimeDiff = currentTime - heartbeatTime;

        LOGGER.info("[网关心跳检测] 网关[{}]心跳时间差: {} 毫秒 ({} 秒)，超时阈值: {} 毫秒 ({} 秒)",
            gateway.getCode(),
            heartbeatTimeDiff,
            heartbeatTimeDiff / 1000,
            HEARTBEAT_TIMEOUT_MILLIS,
            HEARTBEAT_TIMEOUT_MILLIS / 1000);

        // 4. 如果心跳时间差超过阈值，认为超时
        if (heartbeatTimeDiff >= HEARTBEAT_TIMEOUT_MILLIS) {
            LOGGER.warn("[网关心跳检测] 网关[{}]读取时间和心跳时间都超时，判定为离线", gateway.getCode());
            return true;
        }

        return false;
    }

}

