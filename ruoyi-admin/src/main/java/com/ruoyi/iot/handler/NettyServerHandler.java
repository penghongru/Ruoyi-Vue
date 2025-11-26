package com.ruoyi.iot.handler;

import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.iot.util.GatewayStatus;
import com.ruoyi.iot.util.ModbusResponseValidator;
import com.ruoyi.iot.util.ModbusRtuUtils;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.timeout.IdleState;
import io.netty.handler.timeout.IdleStateEvent;
import io.netty.util.Attribute;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * Netty服务端处理器
 *
 * <p>简化说明：</p>
 * <ul>
 *   <li>网关级别的锁已移至 GatewayLockManager 统一管理</li>
 *   <li>移除了信道锁（CHANNEL_LOCKS）和命令队列（COMMAND_QUEUES）</li>
 *   <li>同一网关下的命令串行执行由 GatewayLockManager 保证</li>
 * </ul>
 */
@ChannelHandler.Sharable
@Component
public class NettyServerHandler extends BaseHandler<Object> {
    private static final Logger LOGGER = LoggerFactory.getLogger(NettyServerHandler.class);

    /**
     * 单个指令响应超时时间（毫秒）
     * 这是指令实际发送后，等待设备响应的超时时间
     */
    private static final long COMMAND_RESPONSE_TIMEOUT = 5000;

    /**
     * 指令等待超时时间（毫秒）
     * 这是 future.get() 的兜底超时时间，防止设备完全不响应导致线程永远等待
     */
    private static final long COMMAND_WAIT_TIMEOUT = 10000;

    /**
     * 每个信道当前正在执行的任务（用于响应时间检测）
     */
    private static final Map<Channel, CommandTask> CURRENT_TASKS = new ConcurrentHashMap<>();

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, Object msg) {
        String gatewayCodeForLog = getGatewayCode(ctx.channel());
        LOGGER.info("【channelRead0】网关: {}, 收到消息类型: {}", gatewayCodeForLog, msg.getClass().getSimpleName());

        CompletableFuture<String> future = ctx.channel().attr(RESPONSE_FUTURE).get();
        if (future == null) {
            LOGGER.info("【channelRead0】网关: {}, RESPONSE_FUTURE为空，忽略此消息", gatewayCodeForLog);
            return;
        }

        try {
            byte[] rawBytes;
            // 根据消息类型进行不同处理
            if (msg instanceof ByteBuf) {
                // 处理ByteBuf类型消息（Modbus数据）
                ByteBuf buf = (ByteBuf) msg;
                rawBytes = new byte[buf.readableBytes()];
                buf.getBytes(buf.readerIndex(), rawBytes);
                // SimpleChannelInboundHandler会自动释放ByteBuf
            } else if (msg instanceof String) {
                // 处理String类型消息（心跳、注册、BT网关Modbus响应）
                String strMsg = (String) msg;
                LOGGER.debug("接收到String消息，长度: {}", strMsg.length());
                // 由于心跳和注册消息不需要CRC校验，直接返回
                if (isHeartbeatOrRegister(strMsg)) {
                    LOGGER.info("【channelRead0】网关: {}, 检测到心跳或注册消息，完成future", gatewayCodeForLog);
                    future.complete(strMsg);
                    ctx.channel().attr(RESPONSE_FUTURE).set(null);
                    return;
                }

                // 检查是否是十六进制字符串(BT网关的Modbus响应)
                if (isHexString(strMsg)) {
                    LOGGER.debug("检测到十六进制字符串响应(BT网关),直接使用");
                    String hexData = strMsg.toUpperCase();
                    processHexResponse(ctx, future, hexData, gatewayCodeForLog);
                    return;
                }

                // 否则将字符串转为字节数组(普通字符串消息)
                ByteBuf buffer = Unpooled.wrappedBuffer(strMsg.getBytes());
                try {
                    rawBytes = new byte[buffer.readableBytes()];
                    buffer.readBytes(rawBytes);
                } finally {
                    buffer.release();
                }
            } else {
                // 不支持的消息类型
                LOGGER.warn("收到不支持的消息类型: {}", msg.getClass().getName());
                return;
            }

            LOGGER.debug("消息前8个字节: {}", bytesToDebugHex(rawBytes, 8));

            // 转换为十六进制字符串
            String hexData = ModbusRtuUtils.bytesToHex(rawBytes);
            processHexResponse(ctx, future, hexData, gatewayCodeForLog);

        } catch (Exception e) {
            LOGGER.error("处理消息时发生错误", e);
        }
    }

    /**
     * 处理十六进制响应数据
     */
    private void processHexResponse(ChannelHandlerContext ctx, CompletableFuture<String> future,
                                    String hexData, String gatewayCode) {
        LOGGER.info("【processHexResponse】网关: {}, 返回数据: {}", gatewayCode, hexData);

        // 获取发送的指令
        String sentCommand = ctx.channel().attr(SENT_COMMAND).get();
        LOGGER.info("【processHexResponse】网关: {}, 发送的指令: {}", gatewayCode, sentCommand);

        // 校验响应数据
        boolean validationPassed = false;
        if (sentCommand != null && !sentCommand.isEmpty()) {
            // 提取实际的Modbus指令用于校验
            String actualModbusCommand = sentCommand;
            if (sentCommand.contains("|")) {
                String[] parts = sentCommand.split("\\|", 2);
                if (parts.length == 2) {
                    actualModbusCommand = parts[1];
                    LOGGER.debug("提取实际Modbus指令用于校验: 原始={}, 提取={}", sentCommand, actualModbusCommand);
                }
            }

            ModbusResponseValidator.ValidationResult validationResult =
                ModbusResponseValidator.validate(actualModbusCommand, hexData);

            if (validationResult.isValid()) {
                LOGGER.debug("响应数据校验通过: 网关={}", gatewayCode);
                validationPassed = true;
            } else {
                // 检查是否是站号不匹配（可能是其他设备的响应）
                String failReason = validationResult.getMessage();
                if (failReason != null && failReason.contains("站号不匹配")) {
                    // 站号不匹配，说明这是其他设备的响应，忽略它，继续等待正确的响应
                    LOGGER.warn("【响应忽略】网关: {}, 收到其他设备的响应，继续等待。原因: {}, 响应数据: {}",
                        gatewayCode, failReason, hexData);
                    // 不消费future，不清理Channel，让它继续等待正确的响应
                    return;
                }

                // 其他校验失败（如CRC错误、数据长度错误等），返回空并清理
                LOGGER.error("【校验失败】网关: {}, 原因: {}, 发送指令: {}, 响应数据: {}",
                    gatewayCode, validationResult.getMessage(), sentCommand, hexData);
                future.complete("");
                cleanupChannel(ctx);
                return;
            }
        } else {
            // 没有记录发送的指令,只进行CRC校验
            LOGGER.warn("未找到发送的指令记录,仅进行CRC校验: 网关={}", gatewayCode);
            byte[] hexBytes = hexStringToByteArray(hexData);
            if (!ModbusRtuUtils.validateCrcEither(hexBytes)) {
                LOGGER.error("CRC校验失败: 网关={}, 响应数据={}", gatewayCode, hexData);
                future.complete("");
                cleanupChannel(ctx);
                return;
            }
            validationPassed = true;
        }

        // 校验通过,检查响应时间并返回数据
        if (validationPassed) {
            CommandTask currentTask = CURRENT_TASKS.get(ctx.channel());

            if (currentTask != null && currentTask.getSendTime() != null) {
                long responseTime = System.currentTimeMillis() - currentTask.getSendTime();

                if (responseTime > COMMAND_RESPONSE_TIMEOUT) {
                    LOGGER.error("【响应超时】网关: {}, 响应时间: {}ms, 超时限制: {}ms, 指令: {}",
                            gatewayCode, responseTime, COMMAND_RESPONSE_TIMEOUT, sentCommand);
                    future.completeExceptionally(new ServiceException("终端响应超时"));
                } else {
                    LOGGER.info("【响应正常】网关: {}, 响应时间: {}ms, 指令: {}, 数据长度: {}",
                            gatewayCode, responseTime, sentCommand, hexData.length());
                    future.complete(hexData);
                }
            } else {
                LOGGER.info("【响应正常】网关: {}, 未记录发送时间，直接返回数据, 数据长度: {}",
                    gatewayCode, hexData.length());
                future.complete(hexData);
            }

            cleanupChannel(ctx);
        }
    }

    /**
     * 清理Channel属性
     */
    private void cleanupChannel(ChannelHandlerContext ctx) {
        CURRENT_TASKS.remove(ctx.channel());
        ctx.channel().attr(RESPONSE_FUTURE).set(null);
        ctx.channel().attr(SENT_COMMAND).set(null);
    }
    
    /**
     * 判断消息是否为心跳或注册消息
     */
    private boolean isHeartbeatOrRegister(String msg) {
        return msg.startsWith("4000041000") || msg.startsWith("8000041000");
    }

    /**
     * 判断字符串是否为十六进制字符串
     * 条件: 只包含0-9和A-F字符(不区分大小写),且长度为偶数
     */
    private boolean isHexString(String str) {
        if (str == null || str.isEmpty() || str.length() % 2 != 0) {
            return false;
        }
        return str.matches("^[0-9A-Fa-f]+$");
    }

    /**
     * 将字节数组的前N个字节转换为调试用的十六进制字符串
     */
    private String bytesToDebugHex(byte[] bytes, int maxLength) {
        int len = Math.min(bytes.length, maxLength);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) {
            sb.append(String.format("%02X ", bytes[i] & 0xFF));
        }
        if (bytes.length > maxLength) {
            sb.append("...");
        }
        return sb.toString();
    }

    /**
     * 发送命令并等待响应
     *
     * 注意：此方法假设调用方已经通过 GatewayLockManager 获取了网关级别的锁，
     * 因此不再需要信道级别的锁和命令队列。
     *
     * @param gateway 网关对象
     * @param command 要发送的命令
     * @return 响应数据
     */
    public static String sendCommandAndWait(BsGateway gateway, String command) {
        Long gatewayId = Long.parseLong(gateway.getId());
        Channel channel = gatewayChannelMap.get(gatewayId);

        LOGGER.info("【sendCommandAndWait开始】网关: {}, 命令: {}, channel存在: {}, 网关状态: {}",
            gateway.getCode(), command, channel != null, gateway.getGatewayStatus());

        // 检查Channel是否存在、网关是否离线、Channel是否活跃
        if (channel == null || GatewayStatus.OFFLINE.equals(gateway.getGatewayStatus()) || !channel.isActive()) {
            LOGGER.warn("【sendCommandAndWait失败】网关信道:{} 无法连接 (channel={}, status={}, isActive={})",
                gateway.getCode(),
                channel != null ? "存在" : "null",
                gateway.getGatewayStatus(),
                channel != null && channel.isActive());

            // 如果Channel存在但不活跃,从Map中移除
            if (channel != null && !channel.isActive()) {
                LOGGER.warn("网关[{}]的Channel不活跃,从gatewayChannelMap中移除", gateway.getCode());
                gatewayChannelMap.remove(gatewayId);
            }

            return "";
        }

        // 验证Channel是否真正可写
        if (!channel.isWritable()) {
            LOGGER.warn("网关[{}]的Channel不可写,可能存在网络问题", gateway.getCode());
            // 不立即返回,尝试发送命令,让底层网络栈检测连接状态
        }

        // 创建命令任务
        CompletableFuture<String> future = new CompletableFuture<>();
        CommandTask task = new CommandTask(command, future);

        // 设置响应Future
        channel.attr(RESPONSE_FUTURE).set(future);

        // 转换命令并添加CRC校验
        String originalCommand = command.replaceAll(" ","");
        String sendCommand;
        boolean isBtGateway = false;

        // 检查是否包含子网关编码前缀 (格式: {子网关编码}|{指令})
        if (originalCommand.contains("|")) {
            String[] parts = originalCommand.split("\\|", 2);
            if (parts.length == 2) {
                isBtGateway = true;
                String subGatewayCode = parts[0];
                String modbusCommand = parts[1];

                // 只对Modbus指令部分添加CRC
                String modbusWithCrc = ModbusRtuUtils.transform(modbusCommand);

                // 重新组合: {子网关编码}|{带CRC的Modbus指令}
                sendCommand = subGatewayCode + "|" + modbusWithCrc;

                LOGGER.debug("【指令发送-BT网关】网关: {}, 子网关: {}, 指令: {}",
                    gateway.getName(), subGatewayCode, modbusWithCrc);
            } else {
                // 分割失败,按普通指令处理
                sendCommand = ModbusRtuUtils.transform(originalCommand);
                LOGGER.debug("【指令发送-普通网关】网关: {}, 指令: {}", gateway.getName(), sendCommand);
            }
        } else {
            // 普通指令,直接添加CRC
            sendCommand = ModbusRtuUtils.transform(originalCommand);
            LOGGER.debug("【指令发送-普通网关】网关: {}, 指令: {}", gateway.getName(), sendCommand);
        }

        // 保存发送的指令,用于后续响应校验
        channel.attr(SENT_COMMAND).set(sendCommand);

        // 记录实际发送时间
        task.setSendTime(System.currentTimeMillis());

        // 保存当前任务
        CURRENT_TASKS.put(channel, task);

        // 根据网关类型选择发送方式
        long sendStartTime = System.currentTimeMillis();
        if (isBtGateway) {
            // BT大网关: 发送字符串格式(包含子网关编码和分隔符)
            byte[] commandBytes = sendCommand.getBytes();
            channel.writeAndFlush(Unpooled.wrappedBuffer(commandBytes));
        } else {
            // 普通网关: 发送十六进制字节数组
            byte[] commandBytes = hexStringToByteArray(sendCommand);
            channel.writeAndFlush(Unpooled.wrappedBuffer(commandBytes));
        }
        LOGGER.info("【指令已发送】网关: {}, 指令: {}, 开始等待响应...", gateway.getCode(), sendCommand);

        // 等待响应，设置兜底超时（10秒）
        try {
            String response = future.get(COMMAND_WAIT_TIMEOUT, TimeUnit.MILLISECONDS);
            long waitTime = System.currentTimeMillis() - sendStartTime;
            LOGGER.info("【收到响应】网关: {}, 指令: {}, 等待时间: {}ms, 响应长度: {}",
                gateway.getCode(), sendCommand, waitTime, response != null ? response.length() : 0);
            return response;
        } catch (TimeoutException e) {
            // 等待超时，设备完全没有响应
            LOGGER.error("网关: {} 指令等待超时! 等待时间: {}ms, 指令: {}",
                    gateway.getName(), COMMAND_WAIT_TIMEOUT, command);

            // 清理资源
            channel.attr(RESPONSE_FUTURE).set(null);
            channel.attr(SENT_COMMAND).set(null);
            CURRENT_TASKS.remove(channel);

            throw new ServiceException("设备无响应，等待超时");
        } catch (ExecutionException e) {
            // 清理资源
            channel.attr(RESPONSE_FUTURE).set(null);
            channel.attr(SENT_COMMAND).set(null);
            CURRENT_TASKS.remove(channel);

            // 提取原始异常
            Throwable cause = e.getCause();
            if (cause instanceof ServiceException) {
                throw (ServiceException) cause;
            } else {
                throw new ServiceException("指令发送执行异常: " + cause.getMessage());
            }
        } catch (InterruptedException e) {
            // 清理资源
            channel.attr(RESPONSE_FUTURE).set(null);
            channel.attr(SENT_COMMAND).set(null);
            CURRENT_TASKS.remove(channel);

            Thread.currentThread().interrupt();
            throw new ServiceException("指令发送线程异常中断");
        }
    }
    
    /**
     * 命令任务内部类，用于记录发送时间和响应Future
     */
    public static class CommandTask {
        private final String command;
        private final CompletableFuture<String> future;
        private volatile Long sendTime;  // 实际发送时间（毫秒）

        public CommandTask(String command, CompletableFuture<String> future) {
            this.command = command;
            this.future = future;
        }

        public String getCommand() {
            return command;
        }

        public CompletableFuture<String> getFuture() {
            return future;
        }

        public Long getSendTime() {
            return sendTime;
        }

        public void setSendTime(Long sendTime) {
            this.sendTime = sendTime;
        }
    }

    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        Channel channel = ctx.channel();
        LOGGER.info("客户端与服务端连接断开: {}", channel.remoteAddress());

        // 清理当前任务
        CURRENT_TASKS.remove(channel);

        // 调用父类方法
        super.channelInactive(ctx);
    }

    /**
     * 处理空闲事件
     * 当连接长时间空闲时,主动关闭连接以避免半开连接问题
     */
    @Override
    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
        if (evt instanceof IdleStateEvent) {
            IdleStateEvent event = (IdleStateEvent) evt;
            String gatewayCode = getGatewayCode(ctx.channel());

            if (event.state() == IdleState.READER_IDLE) {
                // 读空闲:60秒内没有收到数据
                LOGGER.warn("[连接空闲检测] 网关[{}]读空闲超时(60秒),主动关闭连接以避免半开连接", gatewayCode);

                // 关闭连接,会触发channelInactive进行资源清理
                ctx.close();
            } else if (event.state() == IdleState.WRITER_IDLE) {
                // 写空闲:30秒内没有发送数据
                LOGGER.debug("[连接空闲检测] 网关[{}]写空闲(30秒)", gatewayCode);
                // 写空闲不做处理,因为可能设备确实没有数据需要采集
            }
        } else {
            super.userEventTriggered(ctx, evt);
        }
    }
}