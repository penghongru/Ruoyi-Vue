package com.ruoyi.iot.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Modbus响应数据校验工具类
 * 用于校验网关返回的Modbus响应数据是否与发送的指令匹配
 * 
 * @author ruoyi
 * @date 2025-10-21
 */
public class ModbusResponseValidator {
    private static final Logger LOGGER = LoggerFactory.getLogger(ModbusResponseValidator.class);
    
    /**
     * 校验响应数据的完整性和正确性
     * 
     * 校验规则:
     * 1. 站号匹配: 响应的站号必须与发送指令的站号一致
     * 2. 功能码匹配: 响应的功能码必须与发送指令的功能码一致
     * 3. 数据长度匹配: 响应的数据长度必须与发送指令请求的寄存器数量匹配
     * 4. CRC校验: 响应数据的CRC校验必须通过
     * 
     * Modbus RTU 指令格式:
     * - 发送: [站号(1字节)][功能码(1字节)][起始地址(2字节)][寄存器数量(2字节)][CRC(2字节)]
     * - 响应: [站号(1字节)][功能码(1字节)][字节数(1字节)][数据(N字节)][CRC(2字节)]
     * 
     * 数据长度计算:
     * - 每个寄存器占2字节
     * - 如果请求读取16个寄存器(0x0010),则响应数据长度应为32字节(0x20)
     * 
     * @param sentCommand 发送的指令(十六进制字符串,包含CRC)
     * @param response 接收到的响应(十六进制字符串,包含CRC)
     * @return 校验结果对象
     */
    public static ValidationResult validate(String sentCommand, String response) {
        try {
            // 1. 基本格式校验
            if (sentCommand == null || sentCommand.isEmpty()) {
                return ValidationResult.fail("发送指令为空");
            }
            
            if (response == null || response.isEmpty()) {
                return ValidationResult.fail("响应数据为空");
            }
            
            // 移除空格并转大写
            sentCommand = sentCommand.replaceAll("\\s+", "").toUpperCase();
            response = response.replaceAll("\\s+", "").toUpperCase();
            
            // 2. 长度校验
            if (sentCommand.length() < 16) {
                return ValidationResult.fail("发送指令长度不足(最少8字节,16个十六进制字符)");
            }
            
            if (response.length() < 10) {
                return ValidationResult.fail("响应数据长度不足(最少5字节,10个十六进制字符)");
            }
            
            // 3. 解析发送指令
            String sentStationId = sentCommand.substring(0, 2);
            String sentFunctionCode = sentCommand.substring(2, 4);
            String sentRegisterCount = sentCommand.length() >= 12 ? sentCommand.substring(8, 12) : "";
            
            // 4. 解析响应数据
            String respStationId = response.substring(0, 2);
            String respFunctionCode = response.substring(2, 4);
            String respDataLength = response.length() >= 6 ? response.substring(4, 6) : "";
            
            LOGGER.debug("指令解析 - 站号:{}, 功能码:{}, 寄存器数:{}", 
                sentStationId, sentFunctionCode, sentRegisterCount);
            LOGGER.debug("响应解析 - 站号:{}, 功能码:{}, 数据长度:{}", 
                respStationId, respFunctionCode, respDataLength);
            
            // 5. 站号匹配校验
            if (!sentStationId.equals(respStationId)) {
                return ValidationResult.fail(String.format(
                    "站号不匹配: 发送=%s, 响应=%s", sentStationId, respStationId));
            }
            
            // 6. 功能码匹配校验
            if (!sentFunctionCode.equals(respFunctionCode)) {
                // 检查是否是异常响应(功能码最高位为1)
                int sentFunc = Integer.parseInt(sentFunctionCode, 16);
                int respFunc = Integer.parseInt(respFunctionCode, 16);
                
                if (respFunc == (sentFunc | 0x80)) {
                    // 这是一个异常响应
                    String exceptionCode = response.length() >= 6 ? response.substring(4, 6) : "未知";
                    return ValidationResult.fail(String.format(
                        "设备返回异常响应: 功能码=%s, 异常码=%s", respFunctionCode, exceptionCode));
                }
                
                return ValidationResult.fail(String.format(
                    "功能码不匹配: 发送=%s, 响应=%s", sentFunctionCode, respFunctionCode));
            }
            
            // 7. 数据长度匹配校验(仅对读取指令进行校验)
            // 功能码03(读保持寄存器)和04(读输入寄存器)需要校验数据长度
            if ("03".equals(sentFunctionCode) || "04".equals(sentFunctionCode)) {
                if (sentRegisterCount.isEmpty() || respDataLength.isEmpty()) {
                    return ValidationResult.fail("无法解析寄存器数量或响应数据长度");
                }
                
                try {
                    // 解析寄存器数量(十六进制)
                    int registerCount = Integer.parseInt(sentRegisterCount, 16);
                    // 解析响应数据长度(十六进制)
                    int dataLength = Integer.parseInt(respDataLength, 16);
                    
                    // 每个寄存器占2字节
                    int expectedDataLength = registerCount * 2;
                    
                    if (dataLength != expectedDataLength) {
                        return ValidationResult.fail(String.format(
                            "数据长度不匹配: 请求%d个寄存器(期望%d字节), 响应%d字节",
                            registerCount, expectedDataLength, dataLength));
                    }
                    
                    // 校验响应总长度: 站号(1) + 功能码(1) + 字节数(1) + 数据(N) + CRC(2)
                    int expectedTotalLength = (1 + 1 + 1 + dataLength + 2) * 2; // 转换为十六进制字符数
                    if (response.length() != expectedTotalLength) {
                        return ValidationResult.fail(String.format(
                            "响应总长度不匹配: 期望%d个字符, 实际%d个字符",
                            expectedTotalLength, response.length()));
                    }
                } catch (NumberFormatException e) {
                    return ValidationResult.fail("解析寄存器数量或数据长度失败: " + e.getMessage());
                }
            }
            
            // 8. CRC校验
            byte[] responseBytes = ModbusRtuUtils.hexStringToBytes(response);
            if (!ModbusRtuUtils.validateCrcEither(responseBytes)) {
                return ValidationResult.fail("CRC校验失败");
            }
            
            // 所有校验通过
            return ValidationResult.success();
            
        } catch (Exception e) {
            LOGGER.error("响应校验异常", e);
            return ValidationResult.fail("校验过程发生异常: " + e.getMessage());
        }
    }
    
    /**
     * 校验结果类
     */
    public static class ValidationResult {
        private final boolean valid;
        private final String message;
        
        private ValidationResult(boolean valid, String message) {
            this.valid = valid;
            this.message = message;
        }
        
        public static ValidationResult success() {
            return new ValidationResult(true, "校验通过");
        }
        
        public static ValidationResult fail(String message) {
            return new ValidationResult(false, message);
        }
        
        public boolean isValid() {
            return valid;
        }
        
        public String getMessage() {
            return message;
        }
        
        @Override
        public String toString() {
            return valid ? "校验通过" : "校验失败: " + message;
        }
    }
    
    /**
     * 从十六进制字符串中提取站号
     * 
     * @param hexCommand 十六进制指令字符串
     * @return 站号(十六进制字符串)
     */
    public static String extractStationId(String hexCommand) {
        if (hexCommand == null || hexCommand.length() < 2) {
            return "";
        }
        return hexCommand.substring(0, 2).toUpperCase();
    }
    
    /**
     * 从十六进制字符串中提取功能码
     * 
     * @param hexCommand 十六进制指令字符串
     * @return 功能码(十六进制字符串)
     */
    public static String extractFunctionCode(String hexCommand) {
        if (hexCommand == null || hexCommand.length() < 4) {
            return "";
        }
        return hexCommand.substring(2, 4).toUpperCase();
    }
    
    /**
     * 从十六进制字符串中提取寄存器数量
     * 
     * @param hexCommand 十六进制指令字符串
     * @return 寄存器数量(十六进制字符串)
     */
    public static String extractRegisterCount(String hexCommand) {
        if (hexCommand == null || hexCommand.length() < 12) {
            return "";
        }
        return hexCommand.substring(8, 12).toUpperCase();
    }
    
    /**
     * 从响应中提取数据长度
     * 
     * @param hexResponse 十六进制响应字符串
     * @return 数据长度(十六进制字符串)
     */
    public static String extractDataLength(String hexResponse) {
        if (hexResponse == null || hexResponse.length() < 6) {
            return "";
        }
        return hexResponse.substring(4, 6).toUpperCase();
    }
    
    /**
     * 判断响应是否是异常响应
     * 
     * @param hexResponse 十六进制响应字符串
     * @return true-异常响应, false-正常响应
     */
    public static boolean isExceptionResponse(String hexResponse) {
        if (hexResponse == null || hexResponse.length() < 4) {
            return false;
        }
        
        try {
            String functionCode = hexResponse.substring(2, 4);
            int funcCode = Integer.parseInt(functionCode, 16);
            // 异常响应的功能码最高位为1
            return (funcCode & 0x80) != 0;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * 获取异常响应的异常码
     * 
     * @param hexResponse 十六进制响应字符串
     * @return 异常码(十六进制字符串),如果不是异常响应则返回空字符串
     */
    public static String getExceptionCode(String hexResponse) {
        if (!isExceptionResponse(hexResponse) || hexResponse.length() < 6) {
            return "";
        }
        return hexResponse.substring(4, 6).toUpperCase();
    }
}

