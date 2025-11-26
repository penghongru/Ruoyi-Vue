package com.ruoyi.iot.collector;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.iot.service.GatewayCommandService;
import com.ruoyi.iot.util.HardwareCollectionLogger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

/**
 * 命令执行器
 * 负责发送命令到网关并接收响应
 *
 * <p>注意：此类在采集过程中被调用，调用方已持有网关锁，
 * 因此使用 GatewayCommandService.sendCommandWithoutLock() 发送命令</p>
 */
@Component
public class CommandExecutor {
    private static final Logger LOGGER = LoggerFactory.getLogger("iot-collector");

    @Resource
    private HardwareCollectionLogger hardwareCollectionLogger;

    @Resource
    private GatewayCommandService gatewayCommandService;

    // 命令结果缓存，避免短时间内重复发送相同命令
    private final Cache<String, String> commandResultCache = CacheBuilder.newBuilder()
            .expireAfterWrite(3, TimeUnit.SECONDS)  // 3秒过期
            .maximumSize(1000)
            .build();

    /**
     * 发送命令并等待响应（已移除重试机制）
     *
     * 注意：
     * 1. 此方法在采集过程中被调用，调用方已持有网关锁
     * 2. 心跳时间和读取时间的更新已移至 DeviceDataCollector.collectDataFromGateway 方法中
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
            return cachedResponse;
        }

        // 缓存未命中，执行发送（调用方已持有锁，使用 sendCommandWithoutLock）
        try {
            // 记录命令发送
            hardwareCollectionLogger.logCommandSent();

            String response = gatewayCommandService.sendCommandWithoutLock(gateway, command);
            if (response != null && !response.isEmpty()) {
                // 缓存结果
                commandResultCache.put(cacheKey, response);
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
        commandResultCache.invalidateAll();
    }
}