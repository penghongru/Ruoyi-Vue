package com.ruoyi.iot.handler;

import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.spring.SpringUtils;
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

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

@ChannelHandler.Sharable
@Component
public class NettyServerHandler extends BaseHandler<Object> {
    private static final Logger LOGGER = LoggerFactory.getLogger(NettyServerHandler.class);

    // 信道锁获取超时时间（毫秒）
    // 当队列为空时使用，如果3秒还获取不到锁，说明网关可能有问题
    private static final long CHANNEL_LOCK_TIMEOUT = 3000;

    // 单个指令响应超时时间（毫秒）
    // 这是指令实际发送后，等待设备响应的超时时间
    // 不包含排队等待时间（排队等待由批量采集超时兜底）
    // 注：从3000ms调整为5000ms，因为某些Modbus设备响应时间较长，3秒偏短
    private static final long COMMAND_RESPONSE_TIMEOUT = 5000;

    // 指令等待超时时间（毫秒）
    // 这是 future.get() 的兜底超时时间，防止设备完全不响应导致线程永远等待
    // 设置为 10 秒，给设备足够的响应时间
    private static final long COMMAND_WAIT_TIMEOUT = 10000;

    // 每个信道的互斥锁，确保同一时间只有一个线程在操作同一个信道
    private static final Map<Channel, Lock> CHANNEL_LOCKS = new ConcurrentHashMap<>();

    // 每个信道的命令队列
    private static final Map<Channel, LinkedBlockingQueue<CommandTask>> COMMAND_QUEUES = new ConcurrentHashMap<>();

    // 每个信道当前正在执行的任务
    private static final Map<Channel, CommandTask> CURRENT_TASKS = new ConcurrentHashMap<>();

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, Object msg) {
        LOGGER.debug("NettyServerHandler收到消息类型: {}", msg.getClass().getSimpleName());
        Optional.of(ctx).map(ChannelHandlerContext::channel)
                .map(channel -> channel.attr(RESPONSE_FUTURE))
                .map(Attribute::get)
                .ifPresent(future -> {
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
                                LOGGER.debug("检测到心跳或注册消息，无需CRC校验");
                                future.complete(strMsg);
                                ctx.channel().attr(RESPONSE_FUTURE).set(null);

                                // 信道完成了一个响应，异步检查是否有下一个待处理的指令
                                // 使用异步方式避免与 sendCommandAndWait 的锁竞争
                                processNextCommandInQueueAsync(ctx.channel());
                                return;
                            }

                            // 检查是否是十六进制字符串(BT网关的Modbus响应)
                            // 判断条件: 只包含0-9和A-F字符,且长度为偶数
                            if (isHexString(strMsg)) {
                                LOGGER.debug("检测到十六进制字符串响应(BT网关),直接使用");
                                // 直接使用十六进制字符串,不需要转换
                                String hexData = strMsg.toUpperCase();
                                String gatewayCode = Optional.of(ctx).map(ChannelHandlerContext::channel)
                                        .map(channel -> channel.attr(GATEWAY_CODE).get())
                                        .orElse("");

                                LOGGER.info("接收到网关 {} 返回数据:{}", gatewayCode, hexData);

                                // 获取发送的指令
                                String sentCommand = ctx.channel().attr(SENT_COMMAND).get();

                                // 校验响应数据
                                boolean validationPassed = false;
                                if (sentCommand != null && !sentCommand.isEmpty()) {
                                    // 提取实际的Modbus指令用于校验
                                    // 如果指令包含子网关编码(格式: {子网关编码}|{Modbus指令}),提取Modbus部分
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
                                        LOGGER.error("响应数据校验失败: 网关={}, 原因={}, 发送指令={}, 实际Modbus指令={}, 响应数据={}",
                                            gatewayCode, validationResult.getMessage(), sentCommand, actualModbusCommand, hexData);

                                        // 校验失败,不解析数据,返回空字符串
                                        future.complete("");
                                        ctx.channel().attr(RESPONSE_FUTURE).set(null);
                                        ctx.channel().attr(SENT_COMMAND).set(null);

                                        // 异步处理下一个命令
                                        processNextCommandInQueueAsync(ctx.channel());
                                        return;
                                    }
                                } else {
                                    // 没有记录发送的指令,只进行CRC校验
                                    LOGGER.warn("未找到发送的指令记录,仅进行CRC校验: 网关={}", gatewayCode);
                                    // 将十六进制字符串转为字节数组进行CRC校验
                                    byte[] hexBytes = hexStringToByteArray(hexData);
                                    if (!ModbusRtuUtils.validateCrcEither(hexBytes)) {
                                        LOGGER.error("CRC校验失败: 网关={}, 响应数据={}", gatewayCode, hexData);

                                        // CRC校验失败,返回空字符串
                                        future.complete("");
                                        ctx.channel().attr(RESPONSE_FUTURE).set(null);
                                        ctx.channel().attr(SENT_COMMAND).set(null);

                                        // 异步处理下一个命令
                                        processNextCommandInQueueAsync(ctx.channel());
                                        return;
                                    }
                                    validationPassed = true;
                                }

                                // 校验通过,检查响应时间并返回数据
                                if (validationPassed) {
                                    // 检查响应时间（从指令实际发送到收到响应的时间）
                                    CommandTask currentTask = CURRENT_TASKS.get(ctx.channel());

                                    if (currentTask != null && currentTask.getSendTime() != null) {
                                        long responseTime = System.currentTimeMillis() - currentTask.getSendTime();

                                        if (responseTime > COMMAND_RESPONSE_TIMEOUT) {
                                            LOGGER.error("网关: {} 指令响应超时! 响应时间: {}ms, 超时限制: {}ms, 指令: {}",
                                                    gatewayCode, responseTime, COMMAND_RESPONSE_TIMEOUT, sentCommand);
                                            future.completeExceptionally(new ServiceException("终端响应超时"));
                                        } else {
                                            LOGGER.debug("网关: {} 指令响应正常, 响应时间: {}ms, 指令: {}",
                                                    gatewayCode, responseTime, sentCommand);
                                            future.complete(hexData);
                                        }
                                    } else {
                                        // 没有记录发送时间，直接返回数据
                                        LOGGER.debug("网关: {} 未记录发送时间，直接返回数据", gatewayCode);
                                        future.complete(hexData);
                                    }

                                    // 清理当前任务
                                    CURRENT_TASKS.remove(ctx.channel());
                                    ctx.channel().attr(RESPONSE_FUTURE).set(null);
                                    ctx.channel().attr(SENT_COMMAND).set(null);

                                    // 信道完成了一个响应，异步检查是否有下一个待处理的指令
                                    processNextCommandInQueueAsync(ctx.channel());
                                }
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
                        String gatewayCode = Optional.of(ctx).map(ChannelHandlerContext::channel)
                                .map(channel -> channel.attr(GATEWAY_CODE).get())
                                .orElse("");

                        LOGGER.info("接收到网关 {} 返回数据:{}", gatewayCode, hexData);

                        // 获取发送的指令
                        String sentCommand = ctx.channel().attr(SENT_COMMAND).get();

                        // 校验响应数据
                        boolean validationPassed = false;
                        if (sentCommand != null && !sentCommand.isEmpty()) {
                            // 提取实际的Modbus指令用于校验
                            // 如果指令包含子网关编码(格式: {子网关编码}|{Modbus指令}),提取Modbus部分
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
                                LOGGER.error("响应数据校验失败: 网关={}, 原因={}, 发送指令={}, 实际Modbus指令={}, 响应数据={}",
                                    gatewayCode, validationResult.getMessage(), sentCommand, actualModbusCommand, hexData);

                                // 校验失败,不解析数据,返回空字符串
                                future.complete("");
                                ctx.channel().attr(RESPONSE_FUTURE).set(null);
                                ctx.channel().attr(SENT_COMMAND).set(null);

                                // 异步处理下一个命令
                                processNextCommandInQueueAsync(ctx.channel());
                                return;
                            }
                        } else {
                            // 没有记录发送的指令,只进行CRC校验
                            LOGGER.warn("未找到发送的指令记录,仅进行CRC校验: 网关={}", gatewayCode);
                            if (!ModbusRtuUtils.validateCrcEither(rawBytes)) {
                                LOGGER.error("CRC校验失败: 网关={}, 响应数据={}", gatewayCode, hexData);

                                // CRC校验失败,返回空字符串
                                future.complete("");
                                ctx.channel().attr(RESPONSE_FUTURE).set(null);
                                ctx.channel().attr(SENT_COMMAND).set(null);

                                // 异步处理下一个命令
                                processNextCommandInQueueAsync(ctx.channel());
                                return;
                            }
                            validationPassed = true;
                        }

                        // 校验通过,检查响应时间并返回数据
                        if (validationPassed) {
                            // 检查响应时间（从指令实际发送到收到响应的时间）
                            CommandTask currentTask = CURRENT_TASKS.get(ctx.channel());

                            if (currentTask != null && currentTask.getSendTime() != null) {
                                long responseTime = System.currentTimeMillis() - currentTask.getSendTime();

                                if (responseTime > COMMAND_RESPONSE_TIMEOUT) {
                                    LOGGER.error("网关: {} 指令响应超时! 响应时间: {}ms, 超时限制: {}ms, 指令: {}",
                                            gatewayCode, responseTime, COMMAND_RESPONSE_TIMEOUT, sentCommand);
                                    future.completeExceptionally(new ServiceException("终端响应超时"));
                                } else {
                                    LOGGER.debug("网关: {} 指令响应正常, 响应时间: {}ms, 指令: {}",
                                            gatewayCode, responseTime, sentCommand);
                                    future.complete(hexData);
                                }
                            } else {
                                // 没有记录发送时间，直接返回数据
                                LOGGER.debug("网关: {} 未记录发送时间，直接返回数据", gatewayCode);
                                future.complete(hexData);
                            }

                            // 清理当前任务
                            CURRENT_TASKS.remove(ctx.channel());
                            ctx.channel().attr(RESPONSE_FUTURE).set(null);
                            ctx.channel().attr(SENT_COMMAND).set(null);

                            // 信道完成了一个响应，异步检查是否有下一个待处理的指令
                            processNextCommandInQueueAsync(ctx.channel());
                        }
                    } catch (Exception e) {
                        LOGGER.error("处理消息时发生错误", e);
                    }
                });
    }
    
    /**
     * 异步处理信道队列中的下一个命令
     * 使用 channel.eventLoop().execute() 延迟执行，避免与 sendCommandAndWait 的锁竞争
     * @param channel 信道
     */
    private static void processNextCommandInQueueAsync(Channel channel) {
        if (channel != null && channel.isActive()) {
            // 使用 eventLoop 异步执行，给 sendCommandAndWait 时间释放锁
            channel.eventLoop().execute(() -> processNextCommandInQueue(channel));
        }
    }

    /**
     * 处理信道队列中的下一个命令
     * @param channel 信道
     */
    private static void processNextCommandInQueue(Channel channel) {
        // 获取锁以确保线程安全
        Lock lock = getOrCreateLock(channel);
        boolean lockAcquired = false;

        try {
            // 尝试获取锁，避免长时间阻塞
            lockAcquired = lock.tryLock(CHANNEL_LOCK_TIMEOUT, TimeUnit.MILLISECONDS);
            if (!lockAcquired) {
                LOGGER.warn("获取信道锁超时，无法处理队列中的下一个命令");
                return;
            }

            // 获取命令队列
            LinkedBlockingQueue<CommandTask> queue = getOrCreateCommandQueue(channel);

            // 如果队列为空，直接返回
            if (queue.isEmpty()) {
                return;
            }

            // 获取但不移除队列头部元素
            CommandTask nextTask = queue.peek();
            if (nextTask != null && channel.attr(RESPONSE_FUTURE).get() == null) {
                // 确保当前没有活跃的请求，然后处理下一个任务
                try {
                    // 标记为处理中并从队列移除
                    if (queue.remove(nextTask)) {
                        // 设置新的Future
                        channel.attr(RESPONSE_FUTURE).set(nextTask.getFuture());

                        // 转换命令并添加CRC校验（需要区分BT网关和普通网关）
                        String originalCommand = nextTask.getCommand().replaceAll(" ","");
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

                                LOGGER.debug("从队列处理下一条指令(BT网关)，子网关: {}, 指令: {}", subGatewayCode, modbusWithCrc);
                            } else {
                                // 分割失败,按普通指令处理
                                sendCommand = ModbusRtuUtils.transform(originalCommand);
                            }
                        } else {
                            // 普通指令,直接添加CRC
                            sendCommand = ModbusRtuUtils.transform(originalCommand);
                        }

                        LOGGER.debug("从队列处理下一条指令，向网关发送指令: {}", sendCommand);

                        // 保存发送的指令,用于后续响应校验
                        channel.attr(SENT_COMMAND).set(sendCommand);

                        // 记录实际发送时间
                        nextTask.setSendTime(System.currentTimeMillis());

                        // 保存当前任务
                        CURRENT_TASKS.put(channel, nextTask);

                        // 根据网关类型选择发送方式
                        if (isBtGateway) {
                            // BT大网关: 发送字符串格式(包含子网关编码和分隔符)
                            byte[] commandBytes = sendCommand.getBytes();
                            channel.writeAndFlush(Unpooled.wrappedBuffer(commandBytes));
                        } else {
                            // 普通网关: 发送十六进制字节数组
                            byte[] commandBytes = hexStringToByteArray(sendCommand);
                            channel.writeAndFlush(Unpooled.wrappedBuffer(commandBytes));
                        }
                    }
                } catch (Exception e) {
                    LOGGER.error("处理队列中的下一条指令失败", e);
                    nextTask.getFuture().completeExceptionally(
                            new ServiceException("处理队列中的指令失败: " + e.getMessage()));
                    // 清理当前任务
                    CURRENT_TASKS.remove(channel);
                    // 出错后继续处理下一条
                    processNextCommandInQueue(channel);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LOGGER.error("获取信道锁时被中断", e);
        } finally {
            if (lockAcquired) {
                lock.unlock();
            }
        }
    }
    
    /**
     * 获取或创建信道的互斥锁
     * @param channel 信道
     * @return 信道的互斥锁
     */
    private static Lock getOrCreateLock(Channel channel) {
        return CHANNEL_LOCKS.computeIfAbsent(channel, k -> new ReentrantLock());
    }
    
    /**
     * 获取或创建信道的命令队列
     * @param channel 信道
     * @return 信道的命令队列
     */
    @SuppressWarnings("unchecked")
    private static LinkedBlockingQueue<CommandTask> getOrCreateCommandQueue(Channel channel) {
        LinkedBlockingQueue<CommandTask> queue = null;
        Attribute<Object> attr = channel.attr(COMMAND_QUEUE);
        Object existingQueue = attr.get();
        
        if (existingQueue != null) {
            if (existingQueue instanceof LinkedBlockingQueue) {
                // 尝试类型转换，如果成功则返回现有队列
                try {
                    queue = (LinkedBlockingQueue<CommandTask>) existingQueue;
                } catch (ClassCastException e) {
                    LOGGER.warn("命令队列类型不匹配，将创建新队列", e);
                }
            }
        }
        
        if (queue == null) {
            queue = new LinkedBlockingQueue<>();
            attr.set(queue);
        }
        
        return queue;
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

    public static String sendCommandAndWait(BsGateway gateway, String command) {
        Long gatewayId = Long.parseLong(gateway.getId());
        Channel channel = gatewayChannelMap.get(gatewayId);

        // 第一层检查:Channel是否存在、网关是否离线、Channel是否活跃
        if (channel == null || GatewayStatus.OFFLINE.equals(gateway.getGatewayStatus()) || !channel.isActive()) {
            LOGGER.info("网关信道:{} 无法连接 (channel={}, status={}, isActive={})",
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

        // 第二层检查:验证Channel是否真正可写
        if (!channel.isWritable()) {
            LOGGER.warn("网关[{}]的Channel不可写,可能存在网络问题", gateway.getCode());
            // 不立即返回,尝试发送命令,让底层网络栈检测连接状态
        }

        // 获取该信道的互斥锁
        Lock lock = getOrCreateLock(channel);
        boolean lockAcquired = false;

        try {
            // 获取命令队列
            LinkedBlockingQueue<CommandTask> commandQueue = getOrCreateCommandQueue(channel);

            // 检查队列是否为空，决定锁获取策略
            boolean queueEmpty = commandQueue.isEmpty();

            if (queueEmpty) {
                // 队列为空，使用短超时（3秒）
                // 如果3秒还获取不到锁，说明网关可能有问题
                lockAcquired = lock.tryLock(CHANNEL_LOCK_TIMEOUT, TimeUnit.MILLISECONDS);
                if (!lockAcquired) {
                    throw new ServiceException("获取信道锁超时，请稍后重试");
                }
            } else {
                // 队列不为空，使用阻塞等待
                // 由批量采集超时兜底，避免因排队等待而超时
                lock.lock();
                lockAcquired = true;
            }

            // 创建命令任务
            CompletableFuture<String> future = new CompletableFuture<>();
            CommandTask task = new CommandTask(command, future);

            // 获取当前活跃的Future
            CompletableFuture<String> activeFuture = channel.attr(RESPONSE_FUTURE).get();

            if (activeFuture == null) {
                // 没有活跃请求，直接处理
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

                        LOGGER.info("【指令发送-BT网关】网关: {}", gateway.getName());
                        LOGGER.info("【指令发送-BT网关】子网关编码: {}", subGatewayCode);
                        LOGGER.info("【指令发送-BT网关】Modbus指令(无CRC): {}", modbusCommand);
                        LOGGER.info("【指令发送-BT网关】Modbus指令(有CRC): {}", modbusWithCrc);
                        LOGGER.info("【指令发送-BT网关】最终发送: {}", sendCommand);
                    } else {
                        // 分割失败,按普通指令处理
                        sendCommand = ModbusRtuUtils.transform(originalCommand);
                        LOGGER.info("【指令发送-普通网关】网关: {}", gateway.getName());
                        LOGGER.info("【指令发送-普通网关】原始指令: {}", originalCommand);
                        LOGGER.info("【指令发送-普通网关】添加CRC后: {}", sendCommand);
                    }
                } else {
                    // 普通指令,直接添加CRC
                    sendCommand = ModbusRtuUtils.transform(originalCommand);
                    LOGGER.info("【指令发送-普通网关】网关: {}", gateway.getName());
                    LOGGER.info("【指令发送-普通网关】原始指令: {}", originalCommand);
                    LOGGER.info("【指令发送-普通网关】添加CRC后: {}", sendCommand);
                }

                // 保存发送的指令,用于后续响应校验
                channel.attr(SENT_COMMAND).set(sendCommand);

                // 记录实际发送时间
                task.setSendTime(System.currentTimeMillis());

                // 保存当前任务
                CURRENT_TASKS.put(channel, task);

                // 根据网关类型选择发送方式
                if (isBtGateway) {
                    // BT大网关: 发送字符串格式(包含子网关编码和分隔符)
                    byte[] commandBytes = sendCommand.getBytes();
                    LOGGER.info("【指令发送-BT网关】发送字符串字节数组长度: {} 字节", commandBytes.length);
                    channel.writeAndFlush(Unpooled.wrappedBuffer(commandBytes));
                } else {
                    // 普通网关: 发送十六进制字节数组(原有逻辑)
                    byte[] commandBytes = hexStringToByteArray(sendCommand);
                    LOGGER.info("【指令发送-普通网关】发送十六进制字节数组长度: {} 字节", commandBytes.length);
                    channel.writeAndFlush(Unpooled.wrappedBuffer(commandBytes));
                }
            } else {
                // 已有活跃请求，加入队列等待
                commandQueue.offer(task);
                LOGGER.info("网关: {} 当前有活跃请求，指令已加入队列，等待处理，队列长度: {}",
                        gateway.getName(), commandQueue.size());
            }

            // 等待响应，设置兜底超时（10秒）
            // 说明：
            // 1. 如果设备在5秒内响应，channelRead0 会检查响应时间，正常返回
            // 2. 如果设备在5-10秒内响应，channelRead0 会抛出"响应超时"异常
            // 3. 如果设备在10秒内完全不响应，future.get() 会抛出 TimeoutException
            // 4. 整体超时由批量采集超时兜底
            try {
                return future.get(COMMAND_WAIT_TIMEOUT, TimeUnit.MILLISECONDS);
            } catch (TimeoutException e) {
                // 等待超时，设备完全没有响应
                LOGGER.error("网关: {} 指令等待超时! 等待时间: {}ms, 指令: {}",
                        gateway.getName(), COMMAND_WAIT_TIMEOUT, command);

                // 清理资源
                channel.attr(RESPONSE_FUTURE).set(null);
                channel.attr(SENT_COMMAND).set(null);
                CURRENT_TASKS.remove(channel);
                processNextCommandInQueue(channel);

                throw new ServiceException("设备无响应，等待超时");
            } catch (ExecutionException e) {
                // 检查是否是当前活跃的任务
                if (channel.attr(RESPONSE_FUTURE).get() == future) {
                    channel.attr(RESPONSE_FUTURE).set(null);
                    channel.attr(SENT_COMMAND).set(null);
                    CURRENT_TASKS.remove(channel);
                    processNextCommandInQueue(channel);
                }

                // 提取原始异常
                Throwable cause = e.getCause();
                if (cause instanceof ServiceException) {
                    throw (ServiceException) cause;
                } else {
                    throw new ServiceException("指令发送执行异常: " + cause.getMessage());
                }
            } catch (InterruptedException e) {
                // 检查是否是当前活跃的任务
                if (channel.attr(RESPONSE_FUTURE).get() == future) {
                    channel.attr(RESPONSE_FUTURE).set(null);
                    channel.attr(SENT_COMMAND).set(null);
                    CURRENT_TASKS.remove(channel);
                    processNextCommandInQueue(channel);
                }

                Thread.currentThread().interrupt();
                throw new ServiceException("指令发送线程异常中断");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ServiceException("获取信道锁时线程被中断");
        } finally {
            if (lockAcquired) {
                lock.unlock();
            }
        }
    }
    
    /**
     * 命令任务内部类，用于队列管理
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

        // 移除通道锁和相关资源
        CHANNEL_LOCKS.remove(channel);
        COMMAND_QUEUES.remove(channel);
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