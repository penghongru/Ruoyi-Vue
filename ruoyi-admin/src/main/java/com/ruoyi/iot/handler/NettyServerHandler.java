package com.ruoyi.iot.handler;

import com.alibaba.fastjson2.JSONObject;
import com.google.common.base.CharMatcher;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.common.exception.ServiceException;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.util.Attribute;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import static com.ruoyi.iot.handler.BaseHandler.*;

@ChannelHandler.Sharable
@Component
public class NettyServerHandler extends SimpleChannelInboundHandler<String> {
    private static final Logger LOGGER = LoggerFactory.getLogger(NettyServerHandler.class);

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, String msg) {
        Optional.of(ctx).map(ChannelHandlerContext::channel).map(channel -> channel.attr(RESPONSE_FUTURE)).map(Attribute::get).ifPresent(future -> {
            future.complete(msg);
            ctx.channel().attr(RESPONSE_FUTURE).set(null);
        });
    }


    public String sendCommandAndWait(BsDevice device, String command) {
        Channel channel = deviceChannelMap.get(device.getId());
        if (channel == null) {
            throw new ServiceException("设备信道:" + device.getCode() + " 不存在");
        }
        if (!channel.isActive()) {
            throw new ServiceException("设备:" + device.getCode() + " 已离线");
        }
        CompletableFuture<String> future = new CompletableFuture<>();
        channel.attr(RESPONSE_FUTURE).set(future);
        channel.writeAndFlush(command);
        try {
            return future.get(5, TimeUnit.SECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            throw new ServiceException("等待数据返回失败：" + e.getMessage());
        }
    }

}