package com.ruoyi.iot.encoder;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.Charset;
import java.util.List;

/**
 * 自定义字符串解码器，可以同时处理普通字符串和Modbus二进制数据
 */
public class CustomerStringDecoder extends ByteToMessageDecoder {
    private static final Logger LOGGER = LoggerFactory.getLogger(CustomerStringDecoder.class);
    private final Charset charset;

    public CustomerStringDecoder() {
        this(Charset.defaultCharset());
    }

    public CustomerStringDecoder(Charset charset) {
        this.charset = charset;
    }

    @Override
    protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) throws Exception {
        try {
            // 检查是否有数据可读
            if (!in.isReadable()) {
                return;
            }

            // 保存读取位置，不影响原始数据
            in.markReaderIndex();

            // 读取数据的前几个字节来判断是否是Modbus协议数据
            byte firstByte = in.getByte(in.readerIndex());
            
            // 尝试检测数据类型
            // 01: 读线圈 03: 读寄存器 05: 写单个线圈 06: 写单个寄存器 10: 写多个寄存器
            boolean isModbusData = (firstByte == 0x01 || firstByte == 0x03 || 
                                    firstByte == 0x05 || firstByte == 0x06 || 
                                    firstByte == 0x10);
            
            // 重置读取位置
            in.resetReaderIndex();

            if (isModbusData) {
                // 作为Modbus数据处理（保持原始ByteBuf）
                LOGGER.debug("检测到Modbus数据");
                // 复制一份ByteBuf传递给下一个处理器，避免影响原始数据
                ByteBuf copy = in.copy();
                out.add(copy.toString(charset));
                // 消费输入缓冲区的所有数据
                in.skipBytes(in.readableBytes());
            } else {
                // 作为普通字符串处理
                String str = in.toString(in.readerIndex(), in.readableBytes(), charset);
                out.add(str);
                // 消费输入缓冲区的所有数据
                in.skipBytes(in.readableBytes());
                LOGGER.debug("解码为字符串: {}", str);
            }
        } catch (Exception e) {
            LOGGER.error("解码过程中发生错误", e);
            // 将错误传递给下一个处理器
            ctx.fireExceptionCaught(e);
        }
    }
}
