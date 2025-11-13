package com.ruoyi.iot.service;

import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.iot.gateway.GatewayCacheManager;
import com.ruoyi.iot.util.GatewayStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;

/**
 * 网关心跳服务
 * 
 * 功能说明:
 * 1. 统一管理网关心跳时间的更新
 * 2. 支持多种心跳来源:
 *    - 心跳包 (HeartbeatHandler)
 *    - 数据采集响应 (CommandExecutor)
 *    - 实时数据读取响应
 * 
 * 业务逻辑:
 * - 网关在心跳包间隔周期内,如果向服务器返回了数据,就不会发送心跳包
 * - 因此需要将数据返回也视为"心跳",更新网关的心跳时间
 * - 心跳超时检测定时任务会根据心跳时间判断网关是否离线
 * 
 * @author hongru
 * @date 2025-01-13
 */
@Service
public class GatewayHeartbeatService {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(GatewayHeartbeatService.class);
    
    @Resource
    private IBsGatewayService gatewayService;
    
    @Resource
    private GatewayCacheManager gatewayCacheManager;
    
    /**
     * 更新网关心跳时间
     * 
     * 适用场景:
     * 1. 收到心跳包时
     * 2. 收到数据采集响应时
     * 3. 收到实时数据读取响应时
     * 
     * @param gateway 网关对象
     * @param source 心跳来源 (heartbeat/data_collection/realtime_read)
     */
    public void updateHeartbeat(BsGateway gateway, String source) {
        if (gateway == null) {
            LOGGER.warn("[网关心跳] 网关对象为空,无法更新心跳时间");
            return;
        }
        
        try {
            // 更新心跳时间
            Date now = new Date();
            gateway.setHeartbeatDate(now);
            
            // 如果网关当前是离线状态,收到数据后应该恢复为运行状态
            if (GatewayStatus.OFFLINE.equals(gateway.getGatewayStatus())) {
                LOGGER.info("[网关心跳] 网关[{}]从离线状态恢复为运行状态,心跳来源: {}",
                    gateway.getCode(), source);
                gateway.setGatewayStatus(GatewayStatus.RUNNING);
            }
            
            // 更新数据库
            int updateResult = gatewayService.updateBsGatewayOrigin(gateway);
            
            if (updateResult > 0) {
                LOGGER.debug("[网关心跳] 网关[{}]心跳时间已更新,来源: {}, 时间: {}",
                    gateway.getCode(), source, now);
                
                // 同步更新缓存
                updateGatewayCache(gateway);
            } else {
                LOGGER.warn("[网关心跳] 网关[{}]心跳时间更新失败,数据库更新结果: {}",
                    gateway.getCode(), updateResult);
            }
            
        } catch (Exception e) {
            LOGGER.error("[网关心跳] 更新网关[{}]心跳时间时发生异常,来源: {}, 错误: {}",
                gateway.getCode(), source, e.getMessage(), e);
        }
    }
    
    /**
     * 更新网关心跳时间(仅更新心跳时间,不改变网关状态)
     * 
     * 适用场景:
     * 1. 收到数据采集响应时(网关已经是运行状态)
     * 2. 不希望改变网关当前状态,只更新心跳时间
     * 
     * @param gateway 网关对象
     * @param source 心跳来源
     */
    public void updateHeartbeatOnly(BsGateway gateway, String source) {
        if (gateway == null) {
            LOGGER.warn("[网关心跳] 网关对象为空,无法更新心跳时间");
            return;
        }
        
        try {
            // 只更新心跳时间,不改变网关状态
            Date now = new Date();
            gateway.setHeartbeatDate(now);
            
            // 更新数据库
            int updateResult = gatewayService.updateBsGatewayOrigin(gateway);
            
            if (updateResult > 0) {
                LOGGER.debug("[网关心跳] 网关[{}]心跳时间已更新,来源: {}, 时间: {}",
                    gateway.getCode(), source, now);
                
                // 同步更新缓存
                updateGatewayCache(gateway);
            } else {
                LOGGER.warn("[网关心跳] 网关[{}]心跳时间更新失败,数据库更新结果: {}",
                    gateway.getCode(), updateResult);
            }
            
        } catch (Exception e) {
            LOGGER.error("[网关心跳] 更新网关[{}]心跳时间时发生异常,来源: {}, 错误: {}",
                gateway.getCode(), source, e.getMessage(), e);
        }
    }
    
    /**
     * 更新缓存中的网关状态和心跳时间
     * 
     * @param gateway 网关对象
     */
    private void updateGatewayCache(BsGateway gateway) {
        try {
            BsGateway cachedGateway = gatewayCacheManager.getGatewayCache().get(gateway.getCode());
            
            if (cachedGateway != null) {
                // 更新缓存中的网关状态和心跳时间
                cachedGateway.setGatewayStatus(gateway.getGatewayStatus());
                cachedGateway.setHeartbeatDate(gateway.getHeartbeatDate());
                
                LOGGER.debug("[网关心跳] 已同步更新缓存中的网关[{}]心跳时间",
                    gateway.getCode());
            } else {
                LOGGER.warn("[网关心跳] 缓存中未找到网关[{}],无法更新缓存", gateway.getCode());
            }
        } catch (Exception e) {
            LOGGER.error("[网关心跳] 更新缓存中的网关[{}]心跳时间时发生异常: {}",
                gateway.getCode(), e.getMessage(), e);
        }
    }
}

