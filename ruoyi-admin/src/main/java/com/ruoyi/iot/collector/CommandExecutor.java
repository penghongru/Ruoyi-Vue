package com.ruoyi.iot.collector;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.iot.gateway.GatewayCacheManager;
import com.ruoyi.iot.handler.BaseHandler;
import com.ruoyi.iot.handler.NettyServerHandler;
import com.ruoyi.iot.util.HardwareCollectionLogger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import static com.ruoyi.iot.handler.BaseHandler.gatewayChannelMap;

/**
 * 命令执行器
 * 负责发送命令到网关并接收响应
 */
@Component
public class CommandExecutor {
    private static final Logger LOGGER = LoggerFactory.getLogger("iot-collector");

    @Resource
    private GatewayCacheManager gatewayCacheManager;

    @Resource
    private HardwareCollectionLogger hardwareCollectionLogger;

    // 命令结果缓存，避免短时间内重复发送相同命令
    private final Cache<String, String> commandResultCache = CacheBuilder.newBuilder()
            .expireAfterWrite(3, TimeUnit.SECONDS)  // 10秒过期
            .maximumSize(1000)
            .build();

    /**
     * 发送命令并等待响应，带重试机制
     *
     * @param gateway 网关
     * @param command 命令
     * @return 响应结果
     */
    public String sendCommandWithRetry(BsGateway gateway, String command) {
        String cacheKey = gateway.getCode() + "_" + command;
        gatewayCacheManager.gatewayReadCache.put(gateway.getId(), new Date());
        // 先查缓存
        String cachedResponse = commandResultCache.getIfPresent(cacheKey);
        if (cachedResponse != null) {
            LOGGER.debug("命令缓存命中: {}", cacheKey);
            return cachedResponse;
        }

        // 缓存未命中，执行发送
        int maxRetries = 3;
        int retryCount = 0;
        Exception lastException = null;

        while (retryCount < maxRetries) {
            try {
                // 记录命令发送完成
                hardwareCollectionLogger.logCommandSent();

                String response = NettyServerHandler.sendCommandAndWait(gateway, command);
                if (response != null && !response.isEmpty()) {
                    // 缓存结果
                    commandResultCache.put(cacheKey, response);
                    return response;
                }

                retryCount++;
                if (retryCount == maxRetries) {
                    LOGGER.warn("网关: {} 命令执行返回为空，重试第{}次: {}", gateway.getCode(),  retryCount, command);
                }
                Thread.sleep(200 * retryCount);  // 指数退避重试
            } catch (Exception e) {
                lastException = e;
                retryCount++;
                if (retryCount == maxRetries) {
                    LOGGER.warn("网关: {} 命令执行异常，重试第{}次: {}, 异常: {}", gateway.getCode(),  retryCount, command, e.getMessage());
                }
                try {
                    Thread.sleep(200 * retryCount);  // 指数退避重试
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }

        if (lastException != null) {
            LOGGER.error("网关: {} 命令执行重试{}次后失败: {}, 异常: {}", gateway.getCode(), maxRetries, command, lastException.getMessage());
        } else {
            LOGGER.error("网关: {} 命令执行重试{}次后仍未获得有效响应: {}", gateway.getCode(), maxRetries, command);
        }

        return null;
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