package com.ruoyi.iot.encoder;

import com.ruoyi.iot.util.ModbusRtuUtils;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.Charset;
import java.util.List;

/**
 * 智能数据解码器，可以自动识别并处理不同类型的数据：
 * - 对于Modbus数据，根据协议格式等待完整数据后返回ByteBuf对象
 * - 对于普通字符串数据，返回String对象
 *
 * 修复TCP粘包/拆包问题：
 * - 对于Modbus响应，根据功能码和数据长度字段计算期望长度
 * - 等待完整数据到达后再处理，避免数据截断
 * - 增加CRC预校验，过滤残留的垃圾数据
 * - 增加缓冲区溢出保护，防止无限等待
 */
public class CustomerStringDecoder extends ByteToMessageDecoder {
    private static final Logger LOGGER = LoggerFactory.getLogger(CustomerStringDecoder.class);
    private final Charset charset;

    /**
     * Modbus响应最大等待长度（字节）
     * 防止异常数据导致无限等待
     */
    private static final int MAX_MODBUS_FRAME_LENGTH = 256;

    /**
     * 缓冲区最大累积字节数
     * 如果累积数据超过此值，说明有问题，需要清理
     */
    private static final int MAX_BUFFER_SIZE = 512;

    /**
     * 最大连续跳过字节数
     * 防止在垃圾数据中无限循环
     */
    private static final int MAX_SKIP_BYTES = 50;

    /**
     * 当前连续跳过的字节数
     */
    private int consecutiveSkipCount = 0;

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

        // 缓冲区溢出保护：如果累积数据过多，清空缓冲区
        if (in.readableBytes() > MAX_BUFFER_SIZE) {
            LOGGER.warn("缓冲区累积数据过多({}字节)，可能存在解析问题，清空缓冲区", in.readableBytes());
            in.skipBytes(in.readableBytes());
            consecutiveSkipCount = 0;
            return;
        }

        // 检查是否有足够的数据来判断协议类型（至少需要3个字节：站号+功能码+数据长度）
        if (in.readableBytes() < 3) {
            return; // 数据不足，等待更多数据
        }

        // 读取前三个字节来判断是否是Modbus协议数据
        byte slaveAddress = in.getByte(in.readerIndex());     // 第1个字节：站号
        byte functionCode = in.getByte(in.readerIndex() + 1); // 第2个字节：功能码
        byte dataLength = in.getByte(in.readerIndex() + 2);   // 第3个字节：数据长度

        // 转换为无符号整数
        int slaveAddr = slaveAddress & 0xFF;
        int funcCode = functionCode & 0xFF;
        int dataLen = dataLength & 0xFF;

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
            // 计算Modbus响应的期望长度
            int expectedLength = calculateModbusResponseLength(funcCode, dataLen);

            // 检查期望长度是否合理
            if (expectedLength > MAX_MODBUS_FRAME_LENGTH) {
                LOGGER.warn("Modbus响应期望长度异常: {}字节, 功能码: 0x{}, 数据长度字段: {}, 跳过此字节",
                    expectedLength, String.format("%02X", funcCode), dataLen);
                skipByteWithProtection(in);
                return;
            }

            // 检查期望长度是否过小（可能是残留垃圾数据）
            if (expectedLength < 5) {
                // Modbus最小响应长度为5字节（异常响应），小于5字节说明是垃圾数据
                LOGGER.debug("检测到可能的垃圾数据，期望长度{}字节过小，跳过1字节", expectedLength);
                skipByteWithProtection(in);
                return;
            }

            // 检查是否收到完整数据
            int availableBytes = in.readableBytes();
            if (availableBytes < expectedLength) {
                // 数据不完整，检查是否等待时间过长
                // 如果缓冲区中有超过期望长度一半的数据，但CRC校验失败，可能是帧边界错误
                if (availableBytes > expectedLength / 2 && availableBytes >= 5) {
                    // 尝试用当前可用数据进行CRC校验
                    byte[] partialBytes = new byte[availableBytes];
                    in.getBytes(in.readerIndex(), partialBytes);

                    // 检查是否有完整的短帧（可能是其他设备的响应）
                    int shortFrameLength = findValidFrame(partialBytes);
                    if (shortFrameLength > 0 && shortFrameLength < expectedLength) {
                        LOGGER.info("在等待长帧时发现短帧({}字节)，优先处理短帧", shortFrameLength);
                        expectedLength = shortFrameLength;
                    } else {
                        // 继续等待更多数据
                        LOGGER.debug("Modbus数据不完整，等待更多数据: 期望{}字节, 当前{}字节, 功能码: 0x{}",
                            expectedLength, availableBytes, String.format("%02X", funcCode));
                        return;
                    }
                } else {
                    // 数据不完整，等待更多数据
                    LOGGER.debug("Modbus数据不完整，等待更多数据: 期望{}字节, 当前{}字节, 功能码: 0x{}",
                        expectedLength, availableBytes, String.format("%02X", funcCode));
                    return;
                }
            }

            // CRC预校验：验证数据完整性，过滤残留垃圾数据
            byte[] frameBytes = new byte[expectedLength];
            in.getBytes(in.readerIndex(), frameBytes);

            if (!ModbusRtuUtils.validateCrcEither(frameBytes)) {
                // CRC校验失败，可能是残留的垃圾数据，跳过第一个字节重新尝试
                LOGGER.debug("CRC预校验失败，跳过1字节垃圾数据，数据: {}",
                    ModbusRtuUtils.bytesToHex(frameBytes));
                skipByteWithProtection(in);
                return;
            }

            // CRC校验通过，重置跳过计数
            consecutiveSkipCount = 0;

            LOGGER.debug("Modbus数据完整且CRC校验通过: 期望{}字节, 实际{}字节, 功能码: 0x{}",
                expectedLength, availableBytes, String.format("%02X", funcCode));

            // 只读取期望长度的数据（处理粘包情况）
            ByteBuf modbusData = in.readBytes(expectedLength);

            // 将ByteBuf添加到输出列表
            out.add(modbusData);
        } else {
            // 非Modbus数据，作为字符串处理
            String str = in.toString(in.readerIndex(), in.readableBytes(), charset);
            out.add(str);
            // 消费输入缓冲区的所有数据
            in.skipBytes(in.readableBytes());
            consecutiveSkipCount = 0;
            LOGGER.debug("解码为字符串: {}", str);
        }
    }

    /**
     * 带保护的跳过字节
     * 防止在垃圾数据中无限循环
     */
    private void skipByteWithProtection(ByteBuf in) {
        consecutiveSkipCount++;
        if (consecutiveSkipCount > MAX_SKIP_BYTES) {
            LOGGER.warn("连续跳过字节数过多({}次)，清空缓冲区", consecutiveSkipCount);
            in.skipBytes(in.readableBytes());
            consecutiveSkipCount = 0;
        } else {
            in.skipBytes(1);
        }
    }

    /**
     * 在字节数组中查找有效的Modbus帧
     *
     * @param data 字节数组
     * @return 有效帧的长度，如果没有找到返回0
     */
    private int findValidFrame(byte[] data) {
        if (data.length < 5) {
            return 0;
        }

        int funcCode = data[1] & 0xFF;
        int dataLen = data[2] & 0xFF;

        // 计算期望长度
        int expectedLength = calculateModbusResponseLength(funcCode, dataLen);

        // 检查是否有足够的数据
        if (expectedLength > data.length || expectedLength < 5 || expectedLength > MAX_MODBUS_FRAME_LENGTH) {
            return 0;
        }

        // 提取帧数据并验证CRC
        byte[] frameBytes = new byte[expectedLength];
        System.arraycopy(data, 0, frameBytes, 0, expectedLength);

        if (ModbusRtuUtils.validateCrcEither(frameBytes)) {
            return expectedLength;
        }

        return 0;
    }

    /**
     * 根据功能码计算Modbus响应的期望长度
     *
     * @param funcCode 功能码
     * @param dataLen 数据长度字段的值
     * @return 期望的响应总长度（字节）
     */
    private int calculateModbusResponseLength(int funcCode, int dataLen) {
        // 异常响应：站号(1) + 功能码(1) + 异常码(1) + CRC(2) = 5字节
        if (funcCode >= 0x80) {
            return 5;
        }

        switch (funcCode) {
            case 0x01: // 读线圈状态
            case 0x02: // 读离散输入
            case 0x03: // 读保持寄存器
            case 0x04: // 读输入寄存器
                // 响应格式：站号(1) + 功能码(1) + 数据长度(1) + 数据(N) + CRC(2)
                // 总长度 = 3 + N + 2 = N + 5
                return dataLen + 5;

            case 0x05: // 写单个线圈
            case 0x06: // 写单个寄存器
                // 响应格式：站号(1) + 功能码(1) + 地址(2) + 值(2) + CRC(2) = 8字节
                return 8;

            case 0x0F: // 写多个线圈
            case 0x10: // 写多个寄存器
                // 响应格式：站号(1) + 功能码(1) + 起始地址(2) + 数量(2) + CRC(2) = 8字节
                return 8;

            default:
                // 未知功能码，使用数据长度字段计算
                return dataLen + 5;
        }
    }
}
