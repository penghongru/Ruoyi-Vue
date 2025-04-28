package com.ruoyi.iot.handler;

import com.google.common.base.Splitter;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.Lists;
import io.netty.channel.Channel;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.util.AttributeKey;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public abstract class BaseHandler<T> extends SimpleChannelInboundHandler<T> {
    public static final AttributeKey<Long> GATEWAY_ID = AttributeKey.valueOf("GATEWAY_ID");
    public static final AttributeKey<String> GATEWAY_CODE = AttributeKey.valueOf("GATEWAY_CODE");
    public static final AttributeKey<CompletableFuture<String>> RESPONSE_FUTURE = AttributeKey.valueOf("RESPONSE_FUTURE");
    public static final AttributeKey<Object> COMMAND_QUEUE = AttributeKey.valueOf("COMMAND_QUEUE");

    protected static final BiMap<Long, Channel> gatewayChannelMap = HashBiMap.create();

    private static final char[] HEX_ARRAY = "0123456789ABCDEF".toCharArray();

    public static String getGatewayCode(Channel channel) {
        return channel.attr(GATEWAY_CODE).get();
    }

    public static Long getGatewayId(Channel channel) {
        return channel.attr(GATEWAY_ID).get();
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

    public static byte[] hexStringToByteArray(String hex) {
        hex = hex.toUpperCase().replaceAll("\\s+", "");
        if (hex.length() % 2 != 0) {
            throw new IllegalArgumentException("Hex string length must be even");
        }

        byte[] bytes = new byte[hex.length() / 2];
        for (int i = 0; i < bytes.length; i++) {
            int high = Character.digit(hex.charAt(i*2), 16);
            int low = Character.digit(hex.charAt(i*2+1), 16);
            if (high == -1 || low == -1) {
                throw new IllegalArgumentException("Invalid hex char at position " + i*2);
            }
            bytes[i] = (byte) ((high << 4) | low);
        }
        return bytes;
    }

    // 新增字节序转换方法
    public static byte[] swapByteOrder(byte[] data, int wordSize) {
        ByteBuffer buffer = ByteBuffer.wrap(data);
        ByteBuffer result = ByteBuffer.allocate(data.length);

        for (int i=0; i<data.length; i+=wordSize*2) {
            byte[] segment = new byte[wordSize*2];
            buffer.get(segment);
            for (int j=segment.length-1; j>=0; j--) {
                result.put(segment[j]);
            }
        }
        return result.array();
    }
}
