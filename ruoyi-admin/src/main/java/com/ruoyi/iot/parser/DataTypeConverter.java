package com.ruoyi.iot.parser;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 数据类型转换器
 * 负责各种数据类型的解析和转换
 */
@Component
public class DataTypeConverter {
    
    private static final String[] BIN_TO_HEX = {
            "0", "1", "2", "3", "4", "5", "6", "7",
            "8", "9", "A", "B", "C", "D", "E", "F"
    };
    
    /**
     * 根据数据类型进行转换（兼容旧版本，不使用偏移量）
     * @param type 数据类型
     * @param expandFactor 扩展因子
     * @param serialNumber 序列号
     * @param data 数据
     * @return 转换后的数据
     */
    public String convertData(String type, Double expandFactor, int serialNumber, String data) {
        return convertData(type, expandFactor, 0.0, serialNumber, data);
    }

    /**
     * 根据数据类型进行转换
     * @param type 数据类型
     * @param expandFactor 扩展因子
     * @param offsetValue 偏移量
     * @param serialNumber 序列号
     * @param data 数据
     * @return 转换后的数据
     */
    public String convertData(String type, Double expandFactor, Double offsetValue, int serialNumber, String data) {
        switch (type) {
            case "BCD码":
                return Lists.newArrayList(Splitter.fixedLength(4).split(this.hexToBinary(data)))
                        .stream()
                        .map(s -> Long.parseLong(s, 2))
                        .map(String::valueOf)
                        .collect(Collectors.joining());
                        
            case "时间12位":
                return DateUtils.parseDateToStr("HH:mm:ss", DateUtils.parseDate(Lists.newArrayList(Splitter.fixedLength(4).split(this.hexToBinary(data)))
                        .stream()
                        .map(s -> Long.parseLong(s, 2))
                        .map(String::valueOf)
                        .collect(Collectors.joining())));
                        
            case "时间戳":
                return DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", new Date(Long.parseLong(data, 16)));
                
            case "无符号整数":
                // 使用BigDecimal避免浮点数精度问题
                BigDecimal unsignedResult = new BigDecimal(Long.parseUnsignedLong(data, 16))
                    .multiply(new BigDecimal(String.valueOf(expandFactor)))
                    .add(new BigDecimal(String.valueOf(offsetValue != null ? offsetValue : 0.0)))
                    .setScale(4, RoundingMode.HALF_UP);
                return unsignedResult.stripTrailingZeros().toPlainString();

            case "有符号整数":
                // 使用BigDecimal避免浮点数精度问题
                BigDecimal signedResult = new BigDecimal((short)Integer.parseUnsignedInt(data, 16))
                    .multiply(new BigDecimal(String.valueOf(expandFactor)))
                    .add(new BigDecimal(String.valueOf(offsetValue != null ? offsetValue : 0.0)))
                    .setScale(4, RoundingMode.HALF_UP);
                return signedResult.stripTrailingZeros().toPlainString();
                
            case "浮点值":
                // 使用BigDecimal避免浮点数精度问题
                float floatValue = Float.intBitsToFloat(Integer.parseUnsignedInt(data, 16));
                BigDecimal result = new BigDecimal(String.valueOf(floatValue))
                    .multiply(new BigDecimal(String.valueOf(expandFactor)))
                    .add(new BigDecimal(String.valueOf(offsetValue != null ? offsetValue : 0.0)))
                    .setScale(4, RoundingMode.HALF_UP);
                return result.stripTrailingZeros().toPlainString();
                
            case "位序值":
                StringBuilder builder = new StringBuilder(data);
                return builder.reverse().charAt(serialNumber) + "";
                
            case "开关值":
            default:
                return data;
        }
    }
    
    /**
     * 十六进制转二进制
     * @param hex 十六进制字符串
     * @return 二进制字符串
     */
    public String hexToBinary(String hex) {
        hex = hex.toUpperCase();
        StringBuilder binary = new StringBuilder();
        Map<Character, String> hexToBinMap = new HashMap<>();
        hexToBinMap.put('0', "0000");
        hexToBinMap.put('1', "0001");
        hexToBinMap.put('2', "0010");
        hexToBinMap.put('3', "0011");
        hexToBinMap.put('4', "0100");
        hexToBinMap.put('5', "0101");
        hexToBinMap.put('6', "0110");
        hexToBinMap.put('7', "0111");
        hexToBinMap.put('8', "1000");
        hexToBinMap.put('9', "1001");
        hexToBinMap.put('A', "1010");
        hexToBinMap.put('B', "1011");
        hexToBinMap.put('C', "1100");
        hexToBinMap.put('D', "1101");
        hexToBinMap.put('E', "1110");
        hexToBinMap.put('F', "1111");
        for (char c : hex.toCharArray()) {
            binary.append(hexToBinMap.get(c));
        }
        return binary.toString();
    }
    
    /**
     * 二进制转十六进制
     * @param binaryStr 二进制字符串
     * @return 十六进制字符串
     */
    public String binaryToHex(String binaryStr) {
        int paddedLength = (binaryStr.length() + 3) / 4 * 4; // 计算补零后长度
        binaryStr = String.format("%" + paddedLength + "s", binaryStr)
                .replace(' ', '0');                  // 左侧补零

        StringBuilder hex = new StringBuilder();
        for (int i = 0; i < paddedLength; i += 4) {
            String group = binaryStr.substring(i, i + 4);
            int index = Integer.parseInt(group, 2);          // 二进制转索引
            hex.append(BIN_TO_HEX[index]);                   // 直接查表
        }
        return hex.toString();
    }
} 