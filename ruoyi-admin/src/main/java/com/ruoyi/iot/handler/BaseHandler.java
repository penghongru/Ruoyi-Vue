package com.ruoyi.iot.handler;

import com.google.common.base.Splitter;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.Lists;
import io.netty.channel.Channel;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.util.AttributeKey;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public abstract class BaseHandler extends SimpleChannelInboundHandler<String> {
    public static final AttributeKey<Long> DEVICE_ID = AttributeKey.valueOf("DEVICE_ID");
    public static final AttributeKey<String> DEVICE_CODE = AttributeKey.valueOf("DEVICE_CODE");
    public static final AttributeKey<Long> GATEWAY_ID = AttributeKey.valueOf("GATEWAY_ID");
    public static final AttributeKey<String> GATEWAY_CODE = AttributeKey.valueOf("GATEWAY_CODE");
    public static final AttributeKey<CompletableFuture<String>> RESPONSE_FUTURE = AttributeKey.valueOf("RESPONSE_FUTURE");

    protected static final BiMap<Long, Channel> deviceChannelMap = HashBiMap.create();

    private static final char[] HEX_ARRAY = "0123456789ABCDEF".toCharArray();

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


    // 字符串 → 十六进制（性能优化）
    public static String stringToHexFast(String input) {
        byte[] bytes = input.getBytes(StandardCharsets.UTF_8);
        char[] hexChars = new char[bytes.length * 2];
        for (int i = 0; i < bytes.length; i++) {
            int value = bytes[i] & 0xFF;
            hexChars[i * 2] = HEX_ARRAY[value >>> 4];    // 高4位
            hexChars[i * 2 + 1] = HEX_ARRAY[value & 0x0F]; // 低4位
        }
        return new String(hexChars);
    }

    public static String hexToDecimal(String hex) {
        hex = hex.replaceFirst("^0x", "").replaceFirst("^#", ""); // 清理前缀
        if (!hex.matches("[0-9A-Fa-f]+")) {
            throw new NumberFormatException("非法十六进制字符");
        }
        try {
            // 尝试用 Long 解析（处理大部分情况）
            return String.valueOf(Long.parseLong(hex, 16));
        } catch (NumberFormatException e) {
            // 若超出 Long 范围，使用 BigInteger
            BigInteger bigInt = new BigInteger(hex, 16);
            return bigInt.toString();
        }
    }

    public static List<String> splitByStream(String input, int length) {
        return Lists.newArrayList(Splitter.fixedLength(length).split(input));
    }


}
