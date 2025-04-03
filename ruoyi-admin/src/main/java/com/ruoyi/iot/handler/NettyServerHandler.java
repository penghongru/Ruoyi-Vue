package com.ruoyi.iot.handler;

import com.google.common.primitives.Bytes;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.iot.util.ModbusRtuUtils;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.Attribute;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collectors;

@ChannelHandler.Sharable
@Component
public class NettyServerHandler extends BaseHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(NettyServerHandler.class);

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, String msg) {
        Optional.of(ctx).map(ChannelHandlerContext::channel).map(channel -> channel.attr(RESPONSE_FUTURE)).map(Attribute::get).ifPresent(future -> {
            String format = Bytes.asList(msg.getBytes())
                    .stream()
                    .map(data -> String.format("%02X", data))
                    .collect(Collectors.joining(""));
            LOGGER.info("接收到网关 {} 返回数据:{}",Optional.of(ctx).map(ChannelHandlerContext::channel).map(channel -> channel.attr(GATEWAY_CODE).get()).orElse(""), format);
            future.complete(format);
            ctx.channel().attr(RESPONSE_FUTURE).set(null);
        });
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
        channel.writeAndFlush(sendCommand);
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