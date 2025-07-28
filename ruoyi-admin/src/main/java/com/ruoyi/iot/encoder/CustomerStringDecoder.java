package com.ruoyi.iot.encoder;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.Charset;
import java.util.List;

/**
 * 智能数据解码器，可以自动识别并处理不同类型的数据：
 * - 对于Modbus数据，直接返回ByteBuf对象
 * - 对于普通字符串数据，返回String对象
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
        // 检查是否有数据可读
        if (!in.isReadable()) {
            return;
        }

        // 检查是否有足够的数据来判断Modbus协议（至少需要2个字节：站号+功能码）
        if (in.readableBytes() < 2) {
            return; // 数据不足，等待更多数据
        }

        // 读取前两个字节来判断是否是Modbus协议数据
        byte slaveAddress = in.getByte(in.readerIndex());     // 第1个字节：站号
        byte functionCode = in.getByte(in.readerIndex() + 1); // 第2个字节：功能码

        // 转换为无符号整数便于调试和比较
        int slaveAddr = slaveAddress & 0xFF;
        int funcCode = functionCode & 0xFF;

        // 输出原始数据用于调试
        StringBuilder hexDebug = new StringBuilder();
        int debugLen = Math.min(in.readableBytes(), 16); // 只显示前16个字节
        for (int i = 0; i < debugLen; i++) {
            hexDebug.append(String.format("%02X", in.getByte(in.readerIndex() + i) & 0xFF));
        }

        // Modbus RTU 协议检测逻辑：
        // 1. 站号范围：1-247（0x01-0xF7），0为广播地址
        boolean isValidSlaveAddress = (slaveAddr >= 0x01 && slaveAddr <= 0xF7) || slaveAddr == 0x00;

        // 2. 功能码检测：标准功能码和异常响应码
        // 标准功能码：01, 02, 03, 04, 05, 06, 0F, 10
        // 异常响应码：81, 82, 83, 84, 85, 86, 8F, 90
        boolean isValidFunctionCode = (funcCode == 0x01 || funcCode == 0x02 || funcCode == 0x03 || funcCode == 0x04 ||
                                      funcCode == 0x05 || funcCode == 0x06 || funcCode == 0x0F || funcCode == 0x10 ||
                                      funcCode == 0x81 || funcCode == 0x82 || funcCode == 0x83 || funcCode == 0x84 ||
                                      funcCode == 0x85 || funcCode == 0x86 || funcCode == 0x8F || funcCode == 0x90);

        boolean isModbusData = isValidSlaveAddress && isValidFunctionCode;
        
        if (isModbusData) {

            // 创建ByteBuf副本
            ByteBuf modbusData = in.copy();

            // 消费输入缓冲区的所有数据
            in.skipBytes(in.readableBytes());

            // 将ByteBuf添加到输出列表
            out.add(modbusData);
        } else {
            String str = in.toString(in.readerIndex(), in.readableBytes(), charset);
            out.add(str);
            // 消费输入缓冲区的所有数据
            in.skipBytes(in.readableBytes());
            LOGGER.debug("解码为字符串: {}", str);
        }
    }
}
