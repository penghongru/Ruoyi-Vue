package com.ruoyi.iot.util;

import org.slf4j.Logger;

import java.nio.ByteBuffer;
import java.util.Arrays;

/**
 * Modbus RTU 工具类
 * 用于处理 Modbus RTU 协议相关的操作，包括 CRC 计算、校验等
 */
public class ModbusRtuUtils {
    private static final Logger LOGGER = org.slf4j.LoggerFactory.getLogger(ModbusRtuUtils.class);
    // Modbus RTU CRC 查表法使用的表
    private static final int[] CRC_TABLE = new int[256];
    private static final char[] HEX_ARRAY = "0123456789ABCDEF".toCharArray();

    // 静态初始化 CRC 表
    static {
        for (int i = 0; i < 256; i++) {
            int crc = i;
            for (int j = 0; j < 8; j++) {
                if ((crc & 1) == 1) {
                    crc = (crc >> 1) ^ 0xA001; // 使用 Modbus 标准多项式 0xA001
                } else {
                    crc >>= 1;
                }
            }
            CRC_TABLE[i] = crc;
        }
    }

    /**
     * 计算 Modbus RTU CRC-16 校验码，使用查表法提高性能和稳定性
     *
     * @param data 需要计算 CRC 的字节数组
     * @return 计算得到的 CRC 值
     */
    public static int computeCrc(byte[] data) {
        int crc = 0xFFFF; // 初始值为 0xFFFF
        for (byte b : data) {
            int index = (crc ^ (b & 0xFF)) & 0xFF;
            crc = (crc >>> 8) ^ CRC_TABLE[index];
        }
        return crc & 0xFFFF; // 确保结果为 16 位
    }

    /**
     * 将字节数组转换为十六进制字符串
     *
     * @param bytes 字节数组
     * @return 十六进制字符串表示形式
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

    /**
     * 将十六进制字符串转换为字节数组
     *
     * @param hex 十六进制字符串
     * @return 字节数组
     */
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
     * 按照 Modbus 标准，CRC 低字节在前，高字节在后
     *
     * @param data 原始指令字节数组（不包含 CRC）
     * @return 添加 CRC 后的完整字节数组
     */
    public static byte[] addModbusCrc(byte[] data) {
        int crc = computeCrc(data);
        byte[] result = new byte[data.length + 2];
        System.arraycopy(data, 0, result, 0, data.length);
        // 按照 Modbus-RTU 规范：低字节在前，高字节在后
        result[data.length] = (byte) (crc & 0xFF);         // CRC 低字节
        result[data.length + 1] = (byte) ((crc >> 8) & 0xFF); // CRC 高字节
        
        LOGGER.debug("添加CRC: 原始数据={}, CRC值={}, 完整数据={}",
                bytesToHex(data),
                String.format("%04X", crc),
                bytesToHex(result));
                
        return result;
    }

    /**
     * 转换并添加 CRC 校验
     *
     * @param command 十六进制字符串命令
     * @return 添加 CRC 后的十六进制字符串
     */
    public static String transform(String command) {
        byte[] bytes = hexStringToBytes(command);
        byte[] addModbusCrc = addModbusCrc(bytes);
        return bytesToHex(addModbusCrc);
    }

    /**
     * 处理小端序数据转换
     *
     * @param dataStr 需要处理的数据字符串
     * @return 转换后的字符串
     */
    public static String reactLittleEnd(String dataStr) {
        if (dataStr == null || dataStr.length() < 8) {
            LOGGER.warn("小端序转换失败: 数据格式不正确 {}", dataStr);
            return dataStr;
        }
        String little = dataStr.substring(0, 4);
        String big = dataStr.substring(4);
        return big + little;
    }

    /**
     * 验证 Modbus RTU 数据帧的 CRC 校验码
     * 按照 Modbus 标准，CRC 低字节在前，高字节在后
     *
     * @param data 完整的数据帧（包含 CRC）
     * @return 校验结果，true表示校验通过
     */
    public static boolean validateCrc(byte[] data) {
        if (data == null || data.length < 2) {
            LOGGER.warn("CRC校验失败: 数据长度不足");
            return false;
        }
        
        byte[] payload = Arrays.copyOfRange(data, 0, data.length - 2);
        // 按照 Modbus-RTU 规范解析 CRC：低字节在前，高字节在后
        int receivedCrc = ((data[data.length - 1] & 0xFF) << 8) | (data[data.length - 2] & 0xFF);
        int computedCrc = computeCrc(payload);
        
        boolean result = computedCrc == receivedCrc;
        
        // 增强的调试信息
        if (!result) {
            LOGGER.warn("CRC校验失败: 接收={}, 计算={}, 数据={}",
                    String.format("%04X", receivedCrc),
                    String.format("%04X", computedCrc),
                    bytesToHex(data));
        } else {
            LOGGER.debug("CRC校验通过: 接收={}, 计算={}",
                    String.format("%04X", receivedCrc),
                    String.format("%04X", computedCrc));
        }
        
        return result;
    }
    
    /**
     * 验证使用大端序的 CRC 校验码
     * 某些非标准设备可能使用高字节在前，低字节在后的顺序
     *
     * @param data 完整的数据帧（包含 CRC）
     * @return 校验结果，true表示校验通过
     */
    public static boolean validateCrcBigEndian(byte[] data) {
        if (data == null || data.length < 2) {
            return false;
        }
        
        byte[] payload = Arrays.copyOfRange(data, 0, data.length - 2);
        // 大端序：高字节在前，低字节在后
        int receivedCrc = ((data[data.length - 2] & 0xFF) << 8) | (data[data.length - 1] & 0xFF);
        int computedCrc = computeCrc(payload);
        
        boolean result = computedCrc == receivedCrc;
        
        if (result) {
            LOGGER.debug("大端序CRC校验通过: 接收={}, 计算={}",
                    String.format("%04X", receivedCrc),
                    String.format("%04X", computedCrc));
        }
        
        return result;
    }
    
    /**
     * 双重验证方法，适用于不确定设备字节序的情况
     * 先尝试标准的小端序验证，如果失败则尝试大端序验证
     *
     * @param data 完整的数据帧（包含 CRC）
     * @return 校验结果，true表示任一校验方式通过
     */
    public static boolean validateCrcEither(byte[] data) {
        boolean standardResult = validateCrc(data);
        if (standardResult) {
            return true;
        }
        
        boolean bigEndianResult = validateCrcBigEndian(data);
        if (bigEndianResult) {
            LOGGER.info("标准CRC校验失败但大端序校验通过，可能是非标准设备");
        }
        
        return bigEndianResult;
    }
}