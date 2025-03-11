package com.ruoyi.iot.handler;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import io.netty.channel.Channel;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.util.AttributeKey;

import java.util.concurrent.CompletableFuture;

public abstract class BaseHandler extends SimpleChannelInboundHandler<String> {

    public static final AttributeKey<Long> DEVICE_ID = AttributeKey.valueOf("DEVICE_ID");
    public static final AttributeKey<String> DEVICE_CODE = AttributeKey.valueOf("DEVICE_CODE");
    public static final AttributeKey<Long> GATEWAY_ID = AttributeKey.valueOf("GATEWAY_ID");
    public static final AttributeKey<String> GATEWAY_CODE = AttributeKey.valueOf("GATEWAY_CODE");
    public static final AttributeKey<CompletableFuture<String>> RESPONSE_FUTURE = AttributeKey.valueOf("RESPONSE_FUTURE");

    protected static final BiMap<Long, Channel> deviceChannelMap = HashBiMap.create();

    public static String getGatewayCode(Channel channel) {
        return channel.attr(GATEWAY_CODE).get();
    }

    public static Long getChannelDeviceId(Channel channel) {
        return channel.attr(DEVICE_ID).get();
    }

    public static Long getGatewayId(Channel channel) {
        return channel.attr(GATEWAY_ID).get();
    }

    public static String getDeviceCode(Channel channel) {
        return channel.attr(DEVICE_CODE).get();
    }


}
