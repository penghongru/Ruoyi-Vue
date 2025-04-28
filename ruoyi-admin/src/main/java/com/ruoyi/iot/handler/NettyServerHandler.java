package com.ruoyi.iot.handler;

import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.iot.util.GatewayStatus;
import com.ruoyi.iot.util.ModbusRtuUtils;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.Attribute;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@ChannelHandler.Sharable
@Component
public class NettyServerHandler extends BaseHandler<Object> {
    private static final Logger LOGGER = LoggerFactory.getLogger(NettyServerHandler.class);
    // 信道指令锁超时时间（毫秒）
    private static final long CHANNEL_LOCK_TIMEOUT = 3000;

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
                            // 处理String类型消息（心跳、注册）
                            String strMsg = (String) msg;
                            LOGGER.debug("接收到String消息，长度: {}", strMsg.length());
                            // 由于心跳和注册消息不需要CRC校验，直接返回
                            if (isHeartbeatOrRegister(strMsg)) {
                                LOGGER.debug("检测到心跳或注册消息，无需CRC校验");
                                future.complete(strMsg);
                                ctx.channel().attr(RESPONSE_FUTURE).set(null);
                                return;
                            }
                            // 否则将字符串转为字节数组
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
                        // CRC校验
                        if (!ModbusRtuUtils.validateCrcEither(rawBytes)) {
                            LOGGER.warn("来自网关 {} 的CRC校验失败", getGatewayCode(ctx.channel()));
                            return;
                        }
                        String hexData = ModbusRtuUtils.bytesToHex(rawBytes);
                        LOGGER.info("接收到网关 {} 返回数据:{}", 
                                Optional.of(ctx).map(ChannelHandlerContext::channel)
                                       .map(channel -> channel.attr(GATEWAY_CODE).get())
                                       .orElse(""), 
                                hexData);
                        future.complete(hexData);
                        ctx.channel().attr(RESPONSE_FUTURE).set(null);
                    } catch (Exception e) {
                        LOGGER.error("处理消息时发生错误", e);
                    }
                });
    }
    
    /**
     * 判断消息是否为心跳或注册消息
     */
    private boolean isHeartbeatOrRegister(String msg) {
        return msg.startsWith("4000041000") || msg.startsWith("8000041000");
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
        Channel channel = gatewayChannelMap.get(Long.parseLong(gateway.getId()));
        if (channel == null|| GatewayStatus.OFFLINE.equals(gateway.getGatewayStatus()) || !channel.isActive()) {
            LOGGER.info("网关信道:{} 无法连接", gateway.getCode());
            if (!GatewayStatus.OFFLINE.equals(gateway.getGatewayStatus())) {
                gateway.setGatewayStatus(GatewayStatus.OFFLINE);
                SpringUtils.getBean(IBsGatewayService.class).updateBsGatewayOrigin(gateway);
            }
            return "";
        }
        
        // 检查信道是否有等待返回的数据，如果有则需要等待
        CompletableFuture<String> existingFuture = channel.attr(RESPONSE_FUTURE).get();
        if (existingFuture != null) {
            LOGGER.info("网关: {} 检测到上一条指令尚未返回，等待响应后再发送新指令", gateway.getName());
            try {
                // 等待上一条指令返回，设置超时避免永久阻塞
                existingFuture.get(CHANNEL_LOCK_TIMEOUT, TimeUnit.MILLISECONDS);
                LOGGER.info("网关: {} 上一条指令已返回，继续发送新指令", gateway.getName());
            } catch (TimeoutException e) {
                // 超时，清除旧的future，确保不会永久阻塞
                LOGGER.warn("网关: {} 等待上一条指令响应超时，强制发送新指令", gateway.getName());
                channel.attr(RESPONSE_FUTURE).set(null);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new ServiceException("等待网关响应被中断");
            } catch (ExecutionException e) {
                LOGGER.warn("网关: {} 上一条指令执行异常: {}", gateway.getName(), e.getMessage());
                channel.attr(RESPONSE_FUTURE).set(null);
            }
        }
        
        // 创建新的future并设置到信道属性
        CompletableFuture<String> future = new CompletableFuture<>();
        channel.attr(RESPONSE_FUTURE).set(future);
        
        // 转换命令并添加CRC校验
        String sendCommand = ModbusRtuUtils.transform(command.replaceAll(" ",""));
        LOGGER.info("向网关: {} 发送指令:{}", gateway.getName(), sendCommand);
        
        // 转换为字节数组并发送
        byte[] commandBytes = hexStringToByteArray(sendCommand);
        LOGGER.debug("发送字节: {}", Arrays.toString(commandBytes));
        
        channel.writeAndFlush(Unpooled.wrappedBuffer(commandBytes));
        
        try {
            return future.get(3, TimeUnit.SECONDS);
        } catch (TimeoutException e) {
            // 超时情况下，清除future避免阻塞后续指令
            channel.attr(RESPONSE_FUTURE).set(null);
            throw new ServiceException("终端响应超时");
        } catch (ExecutionException e) {
            // 执行异常情况下，清除future
            channel.attr(RESPONSE_FUTURE).set(null);
            throw new ServiceException("指令发送执行异常");
        } catch (InterruptedException e) {
            // 中断情况下，清除future
            channel.attr(RESPONSE_FUTURE).set(null);
            Thread.currentThread().interrupt();
            throw new ServiceException("指令发送线程异常中断");
        }
    }
}