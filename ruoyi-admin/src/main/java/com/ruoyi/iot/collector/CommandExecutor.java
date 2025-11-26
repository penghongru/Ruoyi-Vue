package com.ruoyi.iot.collector;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.iot.handler.NettyServerHandler;
import com.ruoyi.iot.util.HardwareCollectionLogger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

/**
 * 命令执行器
 * 负责发送命令到网关并接收响应
 */
@Component
public class CommandExecutor {
    private static final Logger LOGGER = LoggerFactory.getLogger("iot-collector");

    @Resource
    private HardwareCollectionLogger hardwareCollectionLogger;

    // 命令结果缓存，避免短时间内重复发送相同命令
    private final Cache<String, String> commandResultCache = CacheBuilder.newBuilder()
            .expireAfterWrite(3, TimeUnit.SECONDS)  // 3秒过期
            .maximumSize(1000)
            .build();

    /**
     * 发送命令并等待响应（已移除重试机制）
     *
     * 注意：心跳时间和读取时间的更新已移至 DeviceDataCollector.collectDataFromGateway 方法中，
     * 在整个网关采集完成后统一更新一次，避免每条指令都更新数据库造成的性能开销。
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

                // 性能优化：心跳时间和读取时间的更新已移至网关采集完成后统一处理
                // 避免每条指令都更新数据库，减少数据库压力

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