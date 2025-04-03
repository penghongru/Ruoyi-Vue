package com.ruoyi.iot.handler;

import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.common.exception.ServiceException;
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

import java.util.Arrays;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@ChannelHandler.Sharable
@Component
public class NettyServerHandler extends BaseHandler<String> {
    private static final Logger LOGGER = LoggerFactory.getLogger(NettyServerHandler.class);

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, String msg) {
        LOGGER.debug("NettyServerHandler收到消息: 长度={}", msg.length());
        
        Optional.of(ctx).map(ChannelHandlerContext::channel)
                .map(channel -> channel.attr(RESPONSE_FUTURE))
                .map(Attribute::get)
                .ifPresent(future -> {
                    ByteBuf buffer = Unpooled.wrappedBuffer(msg.getBytes());
                    byte[] rawBytes = new byte[buffer.readableBytes()];
                    buffer.readBytes(rawBytes);

                    LOGGER.debug("消息前8个字节: {}", bytesToDebugHex(rawBytes, 8));

                    String hexData = ModbusRtuUtils.bytesToHex(rawBytes);
                    LOGGER.info("接收到网关 {} 返回数据:{}", Optional.of(ctx).map(ChannelHandlerContext::channel).map(channel -> channel.attr(GATEWAY_CODE).get()).orElse(""), hexData);
                    future.complete(hexData);
                    ctx.channel().attr(RESPONSE_FUTURE).set(null);
                    buffer.release();
                });
    }

    private boolean validateCrc(byte[] data) {
        if (data.length < 2) return false;
        byte[] payload = Arrays.copyOfRange(data, 0, data.length - 2);
        int receivedCrc = ((data[data.length - 1] & 0xFF) << 8) | (data[data.length - 2] & 0xFF);
        int computedCrc = ModbusRtuUtils.computeCrc(payload);

        return (computedCrc & 0xFFFF) == receivedCrc;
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
        Channel channel = gatewayChannelMap.get(gateway.getId());
        if (channel == null) {
            LOGGER.info("网关信道:{} 不存在", gateway.getCode());
            return "";
        }
        if ("离线".equals(gateway.getGatewayStatus()) || !channel.isActive()) {
            LOGGER.info("网关信道:{} 已离线", gateway.getCode());
            return "";
        }
        CompletableFuture<String> future = new CompletableFuture<>();
        channel.attr(RESPONSE_FUTURE).set(future);
        String sendCommand = ModbusRtuUtils.transform(command).replaceAll(" ", "");
        LOGGER.info("向网关: {} 发送指令:{}", gateway.getName(), sendCommand);
        channel.writeAndFlush(Unpooled.wrappedBuffer(hexStringToByteArray(sendCommand)));
        try {
            return future.get(5, TimeUnit.SECONDS);
        } catch (TimeoutException e) {
            throw new ServiceException("终端响应超时");
        } catch (ExecutionException e) {
            throw new ServiceException("指令发送执行异常");
        } catch (InterruptedException e) {
            throw new ServiceException("指令发送线程异常中断");
        }
    }
}