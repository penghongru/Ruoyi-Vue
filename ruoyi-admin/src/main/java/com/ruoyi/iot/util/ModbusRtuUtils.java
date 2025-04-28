package com.ruoyi.iot.util;

import org.slf4j.Logger;

import java.nio.ByteBuffer;
import java.util.Arrays;



public class ModbusRtuUtils {
    private static final Logger LOGGER = org.slf4j.LoggerFactory.getLogger(ModbusRtuUtils.class);
    private static final int[] CRC_TABLE = new int[256];
    private static final char[] HEX_ARRAY = "0123456789ABCDEF".toCharArray();

    static {
        for (int i = 0; i < 256; i++) {
            int crc = i;
            for (int j = 0; j < 8; j++) {
                if ((crc & 1) == 1) {
                    crc = (crc >> 1) ^ 0xA001;
                } else {
                    crc >>= 1;
                }
            }
            CRC_TABLE[i] = crc;
        }
    }

    public static int computeCrc(byte[] data) {
        int crc = 0xFFFF;
        for (byte b : data) {
            crc ^= (b & 0xFF);
            for (int i = 0; i < 8; i++) {
                if ((crc & 0x0001) != 0) {
                    crc = (crc >> 1) ^ 0xA001; // 多项式修正[10](@ref)
                } else {
                    crc >>= 1;
                }
            }
        }
        return crc;
    }

    /**
     * 将字节数组转换为十六进制字符串
     */
    public static String bytesToHex(byte[] bytes) {
        char[] hexChars = new char[bytes.length * 2];
        for (int i = 0; i < bytes.length; i++) {
            int v = bytes[i] & 0xFF;
            hexChars[i * 2] = HEX_ARRAY[v >>> 4];
            hexChars[i * 2 + 1] = HEX_ARRAY[v & 0x0F];
        }
        return new String(hexChars);
    }

    public static byte[] hexStringToBytes(String hex) {
        hex = hex.replaceAll("\\s+", "");
        byte[] bytes = new byte[hex.length() / 2];
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) Integer.parseInt(hex.substring(i * 2, i * 2 + 2), 16);
        }
        return bytes;
    }

    /**
     * 为 Modbus RTU 指令添加 CRC-16 校验码
     *
     * @param data 原始指令字节数组（不包含 CRC）
     * @return 添加 CRC 后的完整字节数组
     */
    public static byte[] addModbusCrc(byte[] data) {
        int crc = computeCrc(data);
        // 将 CRC 附加到数据末尾（低位在前）
        return ByteBuffer.allocate(data.length + 2)
                .put(data)
                .put((byte) (crc & 0xFF))      // CRC 低位
                .put((byte) ((crc >> 8) & 0xFF)) // CRC 高位
                .array();
    }

    public static String transform(String command) {
        byte[] bytes = hexStringToBytes(command);
        byte[] addModbusCrc = addModbusCrc(bytes);
        return bytesToHex(addModbusCrc);
    }

    public static String reactLittleEnd(String dataStr) {
        String little = dataStr.substring(0, 4);
        String big = dataStr.substring(4);
        return big + little;
    }


    public static boolean validateCrc(byte[] data) {
        if (data.length < 2) return false;
        byte[] payload = Arrays.copyOfRange(data, 0, data.length - 2);
        int receivedCrc = ((data[data.length - 1] & 0xFF) << 8) | (data[data.length - 2] & 0xFF);
        int computedCrc = ModbusRtuUtils.computeCrc(payload);

        boolean result = (computedCrc & 0xFFFF) == receivedCrc;

        // 打印CRC校验信息用于调试
        LOGGER.debug("CRC检验: 接收={}, 计算={}, 结果={}",
                Integer.toHexString(receivedCrc),
                Integer.toHexString(computedCrc & 0xFFFF),
                result);

        return result;
    }
}