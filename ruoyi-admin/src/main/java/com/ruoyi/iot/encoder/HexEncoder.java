package com.ruoyi.iot.encoder;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

public class HexEncoder extends MessageToByteEncoder<String> {
    @Override
    protected void encode(ChannelHandlerContext ctx, String hexStr, ByteBuf out) {
        byte[] data = hexStringToBytes(hexStr);
        out.writeBytes(data);
    }
    
    public static byte[] hexStringToBytes(String hexStr) {
        if (hexStr.length() % 2 != 0) {
            hexStr = "0" + hexStr; // 补足偶数长度
        }
        byte[] data = new byte[hexStr.length() / 2];
        for (int i = 0; i < data.length; i++) {
            int index = i * 2;
            data[i] = (byte) ((Character.digit(hexStr.charAt(index), 16) << 4)
                    + Character.digit(hexStr.charAt(index + 1), 16));
        }
        return data;
    }
}