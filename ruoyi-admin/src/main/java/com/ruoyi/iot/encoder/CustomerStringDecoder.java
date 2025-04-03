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

        // 读取数据的前几个字节来判断是否是Modbus协议数据
        byte firstByte = in.getByte(in.readerIndex());
        
        // 尝试检测数据类型
        // 01: 读线圈 03: 读寄存器 05: 写单个线圈 06: 写单个寄存器 10: 写多个寄存器 
        // 81: 异常响应(读线圈) 83: 异常响应(读寄存器) 等
        boolean isModbusData = (firstByte == 0x01 || firstByte == 0x03 || 
                                firstByte == 0x05 || firstByte == 0x06 || 
                                firstByte == 0x10 || firstByte == (byte)0x81 || 
                                firstByte == (byte)0x83 || firstByte == (byte)0x85 || 
                                firstByte == (byte)0x86 || firstByte == (byte)0x90);
        
        if (isModbusData) {
            // 作为Modbus数据处理 - 直接返回ByteBuf
            LOGGER.debug("检测到Modbus数据，作为ByteBuf传递");
            
            // 关键优化：使用copy()而不是duplicate()来创建一个全新的ByteBuf
            // copy()创建一个全新的ByteBuf，不共享底层内存，引用计数独立管理
            // 这避免了原始ByteBuf的释放对复制出的ByteBuf的影响
            ByteBuf modbusData = in.copy();
            
            // 消费输入缓冲区的所有数据
            in.skipBytes(in.readableBytes());
            
            // 将ByteBuf添加到输出列表中，只有一个引用计数，后续处理器使用完毕后会自动释放
            out.add(modbusData);
        } else {
            // 作为普通字符串处理
            String str = in.toString(in.readerIndex(), in.readableBytes(), charset);
            out.add(str);
            // 消费输入缓冲区的所有数据
            in.skipBytes(in.readableBytes());
            LOGGER.debug("解码为字符串: {}", str);
        }
    }
}
