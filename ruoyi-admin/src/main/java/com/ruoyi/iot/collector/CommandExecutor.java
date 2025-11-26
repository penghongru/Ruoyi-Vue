package com.ruoyi.iot.collector;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.iot.handler.NettyServerHandler;
import com.ruoyi.iot.service.GatewayHeartbeatService;
import com.ruoyi.iot.util.HardwareCollectionLogger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/**
 * 命令执行器
 * 负责发送命令到网关并接收响应
 */
@Component
public class CommandExecutor {
    private static final Logger LOGGER = LoggerFactory.getLogger("iot-collector");

    @Resource
    private IBsGatewayService gatewayService;

    @Resource
    private HardwareCollectionLogger hardwareCollectionLogger;

    @Resource
    private GatewayHeartbeatService gatewayHeartbeatService;

    // 命令结果缓存，避免短时间内重复发送相同命令
    private final Cache<String, String> commandResultCache = CacheBuilder.newBuilder()
            .expireAfterWrite(3, TimeUnit.SECONDS)  // 10秒过期
            .maximumSize(1000)
            .build();

    /**
     * 发送命令并等待响应（已移除重试机制）
     *
     * @param gateway 网关
     * @param command 命令
     * @return 响应结果
     */
    public String sendCommandWithRetry(BsGateway gateway, String command) {
        String cacheKey = gateway.getCode() + "_" + command;

        // 先查缓存
        String cachedResponse = commandResultCache.getIfPresent(cacheKey);
        if (cachedResponse != null) {
            LOGGER.debug("命令缓存命中: {}", cacheKey);
            // 缓存命中时没有实际与网关通信,不更新心跳时间和读取时间
            return cachedResponse;
        }

        // 缓存未命中，执行发送（不重试）
        try {
            // 记录命令发送完成
            hardwareCollectionLogger.logCommandSent();

            String response = NettyServerHandler.sendCommandAndWait(gateway, command);
            if (response != null && !response.isEmpty()) {
                // 缓存结果
                commandResultCache.put(cacheKey, response);

                // 收到网关数据响应,更新心跳时间
                // 说明: 网关在心跳包间隔周期内如果向服务器返回了数据,就不会发送心跳包
                // 因此需要将数据返回也视为"心跳",更新网关的心跳时间
                gatewayHeartbeatService.updateHeartbeatOnly(gateway, "data_collection");

                // 修复: 只有在成功收到网关响应后才更新读取时间
                // 之前的逻辑是在发送命令前就更新读取时间，导致即使网关无响应，读取时间也会被更新
                gatewayService.updateGatewayReadDateOnly(gateway.getCode(), new Date());

                return response;
            } else {
                LOGGER.warn("网关: {} 命令执行返回为空: {}", gateway.getCode(), command);
                return null;
            }
        } catch (Exception e) {
            LOGGER.error("网关: {} 命令执行异常: {}, 异常: {}", gateway.getCode(), command, e.getMessage());
            return null;
        }
    }

    /**
     * 清除命令缓存
     *
     * @param gatewayCode 网关编码
     */
    public void clearCommandCache(String gatewayCode) {
        // 实际情况下可能需要更精细的缓存清理逻辑
        commandResultCache.invalidateAll();
    }
} 