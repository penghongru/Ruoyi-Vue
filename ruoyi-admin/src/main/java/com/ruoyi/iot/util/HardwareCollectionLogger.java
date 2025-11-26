package com.ruoyi.iot.util;

import com.ruoyi.iot.util.CollectionContext.CollectionStage;
import com.ruoyi.iot.util.CollectionContext.ParsedProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 硬件数据采集统一日志记录器
 * 负责记录整个硬件数据采集流程的完整日志
 * 
 * @author ruoyi
 */
@Component
public class HardwareCollectionLogger {

    private static final Logger LOGGER = LoggerFactory.getLogger("iot-hardware-collection");

    /**
     * 线程本地存储，用于保存当前线程的采集上下文
     */
    private static final ThreadLocal<CollectionContext> CONTEXT_HOLDER = new ThreadLocal<>();

    /**
     * 日志前缀
     */
    private static final String LOG_PREFIX = "[HARDWARE_COLLECTION]";

    /**
     * 开始采集流程
     */
    public CollectionContext startCollection() {
        CollectionContext context = new CollectionContext();
        CONTEXT_HOLDER.set(context);

        LOGGER.info("{} [{}] [{}] 开始硬件数据采集流程",
                LOG_PREFIX, context.getRequestId(), CollectionStage.INITIALIZED.getDescription());

        return context;
    }

    /**
     * 记录命令发送日志
     */
    public void logCommandSend(String originalCommand, String transformedCommand) {
        CollectionContext context = getCurrentContext();
        if (context == null) return;

        context.setCurrentStage(CollectionStage.COMMAND_SENDING);
        context.addCommandSent(originalCommand, transformedCommand);

        LOGGER.info("{} [{}] [{}] [网关:{}] [设备:{}] 发送命令[{}] - 原始命令: {}, 转换后命令: {}",
                LOG_PREFIX,
                context.getRequestId(),
                CollectionStage.COMMAND_SENDING.getDescription(),
                context.getGatewayCode(),
                context.getDeviceCode(),
                context.getCommands().size(),
                originalCommand,
                transformedCommand);
    }

    /**
     * 记录命令发送完成日志
     */
    public void logCommandSent() {
        CollectionContext context = getCurrentContext();
        if (context == null) return;

        context.setCurrentStage(CollectionStage.COMMAND_SENT);

        LOGGER.info("{} [{}] [{}] [网关:{}] [设备:{}] 命令发送完成，等待硬件响应...",
                LOG_PREFIX,
                context.getRequestId(),
                CollectionStage.COMMAND_SENT.getDescription(),
                context.getGatewayCode(),
                context.getDeviceCode());
    }

    /**
     * 记录响应接收日志
     */
    public void logResponseReceived(String rawResponse) {
        CollectionContext context = getCurrentContext();
        if (context == null) return;

        context.setCurrentStage(CollectionStage.RESPONSE_RECEIVED);
        context.updateLastCommandResponse(rawResponse);

        LOGGER.info("{} [{}] [{}] [网关:{}] [设备:{}] 接收硬件响应[{}] - 原始数据: {}",
                LOG_PREFIX,
                context.getRequestId(),
                CollectionStage.RESPONSE_RECEIVED.getDescription(),
                context.getGatewayCode(),
                context.getDeviceCode(),
                context.getCommands().size(),
                rawResponse);
    }

    /**
     * 记录响应解析开始日志
     */
    public void logParsingStarted() {
        CollectionContext context = getCurrentContext();
        if (context == null) return;

        context.setCurrentStage(CollectionStage.RESPONSE_PARSING);

        LOGGER.info("{} [{}] [{}] [网关:{}] [设备:{}] 开始解析硬件响应数据...",
                LOG_PREFIX,
                context.getRequestId(),
                CollectionStage.RESPONSE_PARSING.getDescription(),
                context.getGatewayCode(),
                context.getDeviceCode());
    }

    /**
     * 记录解析完成日志
     */
    public void logParsingCompleted(int propertyCount) {
        CollectionContext context = getCurrentContext();
        if (context == null) return;

        context.setCurrentStage(CollectionStage.RESPONSE_PARSED);

        LOGGER.info("{} [{}] [{}] [网关:{}] [设备:{}] 响应解析完成 - 共解析 {} 个属性",
                LOG_PREFIX,
                context.getRequestId(),
                CollectionStage.RESPONSE_PARSED.getDescription(),
                context.getGatewayCode(),
                context.getDeviceCode(),
                propertyCount);
    }

    /**
     * 记录数据模拟日志
     */
    public void logDataSimulation(int simulatedDataCount) {
        CollectionContext context = getCurrentContext();
        if (context == null) return;

        LOGGER.info("{} [{}] [数据模拟] [网关:{}] [设备:{}] 生成模拟数据 - 共生成 {} 条数据",
                LOG_PREFIX,
                context.getRequestId(),
                context.getGatewayCode(),
                context.getDeviceCode(),
                simulatedDataCount);
    }

    /**
     * 记录单个属性解析结果
     */
    public void logPropertyParsed(ParsedProperty property) {
        CollectionContext context = getCurrentContext();
        if (context == null) return;

        context.addParsedProperty(property);

        LOGGER.info("{} [{}] [{}] [网关:{}] [设备:{}] 解析属性 - 编号: {}, 名称: {}, 值: {}, 原始值: {}",
                LOG_PREFIX,
                context.getRequestId(),
                CollectionStage.RESPONSE_PARSING.getDescription(),
                context.getGatewayCode(),
                context.getDeviceCode(),
                property.getPropertyCode(),
                property.getPropertyName(),
                property.getValue(),
                property.getOriginalValue());
    }

    /**
     * 记录异常日志
     * 对于预期的超时异常使用 WARN 级别，不打印堆栈
     * 对于其他异常使用 ERROR 级别，打印完整堆栈
     */
    public void logException(String stage, String errorMessage, Throwable throwable) {
        CollectionContext context = getCurrentContext();

        // 判断是否为预期的超时异常（无响应、超时等）
        boolean isExpectedTimeout = errorMessage != null &&
                (errorMessage.contains("无响应") ||
                 errorMessage.contains("响应为空") ||
                 errorMessage.contains("超时") ||
                 errorMessage.contains("timeout"));

        if (context == null) {
            // 如果没有上下文，直接记录异常
            if (isExpectedTimeout) {
                LOGGER.warn("{} [UNKNOWN] [{}] 硬件数据采集异常: {}", LOG_PREFIX, stage, errorMessage);
            } else {
                LOGGER.error("{} [UNKNOWN] [{}] 硬件数据采集异常: {}", LOG_PREFIX, stage, errorMessage, throwable);
            }
            return;
        }

        context.setCurrentStage(CollectionStage.ERROR);
        context.addException(errorMessage);

        if (isExpectedTimeout) {
            // 预期的超时异常，使用 WARN 级别，不打印堆栈
            LOGGER.warn("{} [{}] [{}] [网关:{}] [设备:{}] {} 异常: {}",
                    LOG_PREFIX,
                    context.getRequestId(),
                    CollectionStage.ERROR.getDescription(),
                    context.getGatewayCode(),
                    context.getDeviceCode(),
                    stage,
                    errorMessage);
        } else {
            // 其他异常，使用 ERROR 级别，打印完整堆栈
            LOGGER.error("{} [{}] [{}] [网关:{}] [设备:{}] {} 异常: {}",
                    LOG_PREFIX,
                    context.getRequestId(),
                    CollectionStage.ERROR.getDescription(),
                    context.getGatewayCode(),
                    context.getDeviceCode(),
                    stage,
                    errorMessage,
                    throwable);
        }
    }

    /**
     * 记录采集完成日志
     */
    public void logCollectionCompleted() {
        CollectionContext context = getCurrentContext();
        if (context == null) return;

        context.markCompleted();

        // 生成完整的采集流程总结
        StringBuilder summary = new StringBuilder();
        summary.append(String.format("采集流程完成 - 耗时: %dms", context.getExecutionTime()));

        if (context.hasExceptions()) {
            summary.append(String.format(", 异常数: %d", context.getExceptions().size()));
        }

        if (context.hasParsedProperties()) {
            summary.append(String.format(", 解析属性数: %d", context.getParsedProperties().size()));
        }

        LOGGER.info("{} [{}] [{}] [网关:{}] [设备:{}] {}",
                LOG_PREFIX,
                context.getRequestId(),
                CollectionStage.COMPLETED.getDescription(),
                context.getGatewayCode(),
                context.getDeviceCode(),
                summary.toString());

        // 输出完整的流程日志总结
        logCollectionSummary(context);
    }

    /**
     * 获取当前上下文
     */
    public CollectionContext getCurrentContext() {
        return CONTEXT_HOLDER.get();
    }

    /**
     * 设置当前上下文（用于跨方法传递）
     */
    public void setCurrentContext(CollectionContext context) {
        CONTEXT_HOLDER.set(context);
    }

    /**
     * 输出采集流程总结
     */
    private void logCollectionSummary(CollectionContext context) {
        StringBuilder summaryLog = new StringBuilder();
        summaryLog.append("\n").append("=".repeat(100)).append("\n");
        summaryLog.append(String.format("硬件数据采集流程总结 [请求ID: %s]\n", context.getRequestId()));
        summaryLog.append("=".repeat(100)).append("\n");
        summaryLog.append(String.format("网关信息: %s (%s)\n", context.getGatewayName(), context.getGatewayCode()));
        summaryLog.append(String.format("设备信息: %s (%s)\n", context.getDeviceName(), context.getDeviceCode()));
        summaryLog.append(String.format("硬件信息: %s\n", context.getHardwareName()));
        summaryLog.append(String.format("执行耗时: %dms\n", context.getExecutionTime()));

        // 显示所有命令和响应
        if (context.getCommands() != null && !context.getCommands().isEmpty()) {
            summaryLog.append(String.format("执行指令数: %d\n", context.getCommands().size()));
            for (CollectionContext.CommandInfo commandInfo : context.getCommands()) {
                summaryLog.append(String.format("指令[%d]:\n", commandInfo.getIndex()));
                summaryLog.append(String.format("  原始命令: %s\n", commandInfo.getOriginalCommand()));
                summaryLog.append(String.format("  转换命令: %s\n", commandInfo.getTransformedCommand()));
                summaryLog.append(String.format("  硬件响应: %s\n",
                    commandInfo.getResponse() != null ? commandInfo.getResponse() : "无响应"));
            }
        } else {
            // 兼容性处理：如果没有使用新的命令列表，显示旧的单条命令
            summaryLog.append(String.format("发送命令: %s\n", context.getOriginalCommand()));
            summaryLog.append(String.format("转换命令: %s\n", context.getCommand()));
            summaryLog.append(String.format("原始响应: %s\n", context.getRawResponse()));
        }

        if (context.hasParsedProperties()) {
            summaryLog.append(String.format("解析结果 (%d个属性):\n", context.getParsedProperties().size()));
            for (ParsedProperty property : context.getParsedProperties()) {
                summaryLog.append(String.format("  - [%s] %s = %s (原始值: %s)\n",
                        property.getPropertyCode(),
                        property.getPropertyName(),
                        property.getValue(),
                        property.getOriginalValue()));
            }
        } else {
            summaryLog.append("解析结果: 无\n");
        }

        if (context.hasExceptions()) {
            summaryLog.append(String.format("异常信息 (%d个):\n", context.getExceptions().size()));
            for (String exception : context.getExceptions()) {
                summaryLog.append(String.format("  - %s\n", exception));
            }
        }

        summaryLog.append("=".repeat(100));

        LOGGER.info(summaryLog.toString());
    }

    /**
     * 结束采集流程并清理上下文
     */
    public void endCollection() {
        CollectionContext context = getCurrentContext();
        if (context != null) {
            if (context.getCurrentStage() != CollectionStage.COMPLETED &&
                    context.getCurrentStage() != CollectionStage.ERROR) {
                logCollectionCompleted();
            }
        }
        CONTEXT_HOLDER.remove();
    }
}
