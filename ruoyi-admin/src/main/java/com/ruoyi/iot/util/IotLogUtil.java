package com.ruoyi.iot.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * IOT日志工具类
 * 提供统一的日志输出控制，减少冗余日志
 * 
 * @author system
 * @date 2025-01-09
 */
@Component
public class IotLogUtil {
    
    private static final Logger COLLECTOR_LOGGER = LoggerFactory.getLogger("iot-collector");
    
    @Value("${iot.logging.verbose:false}")
    private boolean verboseLogging;
    
    @Value("${iot.logging.heartbeat:false}")
    private boolean heartbeatLogging;
    
    @Value("${iot.logging.command:false}")
    private boolean commandLogging;
    
    @Value("${iot.logging.parser:false}")
    private boolean parserLogging;
    
    @Value("${iot.logging.data-threshold:50}")
    private int dataThreshold;
    
    /**
     * 记录采集相关的信息日志
     * 
     * @param message 日志消息
     * @param args 参数
     */
    public void logCollectorInfo(String message, Object... args) {
        if (verboseLogging) {
            COLLECTOR_LOGGER.info(message, args);
        } else {
            COLLECTOR_LOGGER.debug(message, args);
        }
    }
    
    /**
     * 记录采集相关的警告日志
     * 
     * @param message 日志消息
     * @param args 参数
     */
    public void logCollectorWarn(String message, Object... args) {
        COLLECTOR_LOGGER.warn(message, args);
    }
    
    /**
     * 记录采集相关的错误日志
     * 
     * @param message 日志消息
     * @param throwable 异常
     * @param args 参数
     */
    public void logCollectorError(String message, Throwable throwable, Object... args) {
        COLLECTOR_LOGGER.error(message, throwable, args);
    }
    
    /**
     * 记录心跳相关日志
     * 
     * @param message 日志消息
     * @param args 参数
     */
    public void logHeartbeat(String message, Object... args) {
        if (heartbeatLogging) {
            COLLECTOR_LOGGER.info(message, args);
        } else {
            COLLECTOR_LOGGER.debug(message, args);
        }
    }
    
    /**
     * 记录命令执行相关日志
     * 
     * @param message 日志消息
     * @param args 参数
     */
    public void logCommand(String message, Object... args) {
        if (commandLogging) {
            COLLECTOR_LOGGER.info(message, args);
        } else {
            COLLECTOR_LOGGER.debug(message, args);
        }
    }
    
    /**
     * 记录数据解析相关日志
     * 
     * @param message 日志消息
     * @param args 参数
     */
    public void logParser(String message, Object... args) {
        if (parserLogging) {
            COLLECTOR_LOGGER.info(message, args);
        } else {
            COLLECTOR_LOGGER.debug(message, args);
        }
    }
    
    /**
     * 根据数据量决定是否记录日志
     * 
     * @param dataCount 数据数量
     * @param message 日志消息
     * @param args 参数
     */
    public void logDataProcessing(int dataCount, String message, Object... args) {
        if (dataCount > dataThreshold) {
            COLLECTOR_LOGGER.info(message, args);
        } else {
            COLLECTOR_LOGGER.debug(message, args);
        }
    }
    
    /**
     * 记录重要的业务日志（始终输出）
     * 
     * @param message 日志消息
     * @param args 参数
     */
    public void logImportant(String message, Object... args) {
        COLLECTOR_LOGGER.info(message, args);
    }
    
    /**
     * 记录调试日志
     * 
     * @param message 日志消息
     * @param args 参数
     */
    public void logDebug(String message, Object... args) {
        COLLECTOR_LOGGER.debug(message, args);
    }
    
    /**
     * 检查是否启用详细日志
     * 
     * @return 是否启用详细日志
     */
    public boolean isVerboseEnabled() {
        return verboseLogging;
    }
    
    /**
     * 检查是否启用心跳日志
     * 
     * @return 是否启用心跳日志
     */
    public boolean isHeartbeatEnabled() {
        return heartbeatLogging;
    }
    
    /**
     * 检查是否启用命令日志
     * 
     * @return 是否启用命令日志
     */
    public boolean isCommandEnabled() {
        return commandLogging;
    }
    
    /**
     * 检查是否启用解析日志
     * 
     * @return 是否启用解析日志
     */
    public boolean isParserEnabled() {
        return parserLogging;
    }
}
