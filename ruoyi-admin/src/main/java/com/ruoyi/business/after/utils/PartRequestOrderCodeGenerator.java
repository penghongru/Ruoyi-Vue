package com.ruoyi.business.after.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Component;

/**
 * 配件申请单号生成工具类
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
@Component
public class PartRequestOrderCodeGenerator {

    private static final String PREFIX = "PR";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");
    private static final AtomicInteger SEQUENCE = new AtomicInteger(1);
    private static String lastDate = "";

    /**
     * 生成配件申请单号
     * 格式：PR + yyyyMMdd + 3位序号
     * 例如：PR20250115001
     * 
     * @return 配件申请单号
     */
    public synchronized String generatePartRequestOrderCode() {
        LocalDateTime now = LocalDateTime.now();
        String currentDate = now.format(DATE_FORMATTER);
        
        // 如果日期变了，重置序号
        if (!currentDate.equals(lastDate)) {
            SEQUENCE.set(1);
            lastDate = currentDate;
        }
        
        // 生成3位序号
        int sequence = SEQUENCE.getAndIncrement();
        String sequenceStr = String.format("%03d", sequence);
        
        return PREFIX + currentDate + sequenceStr;
    }

    /**
     * 根据配件申请单号生成配件申请单号
     * 在配件申请单号基础上添加标识
     * 
     * @param partRequestBillCode 配件申请单号
     * @return 配件申请单号
     */
    public String generatePartRequestOrderCodeByBill(String partRequestBillCode) {
        if (partRequestBillCode == null || partRequestBillCode.isEmpty()) {
            return generatePartRequestOrderCode();
        }
        
        // 如果配件申请单号以PB开头，替换为PR
        if (partRequestBillCode.startsWith("PB")) {
            return "PR" + partRequestBillCode.substring(2);
        }
        
        // 否则直接添加PR前缀
        return "PR" + partRequestBillCode;
    }

    /**
     * 验证配件申请单号格式
     * 
     * @param partRequestOrderCode 配件申请单号
     * @return 是否有效
     */
    public boolean isValidPartRequestOrderCode(String partRequestOrderCode) {
        if (partRequestOrderCode == null || partRequestOrderCode.length() != 13) {
            return false;
        }
        
        // 检查前缀
        if (!partRequestOrderCode.startsWith(PREFIX)) {
            return false;
        }
        
        // 检查日期部分（8位数字）
        String datePart = partRequestOrderCode.substring(2, 10);
        if (!datePart.matches("\\d{8}")) {
            return false;
        }
        
        // 检查序号部分（3位数字）
        String sequencePart = partRequestOrderCode.substring(10);
        if (!sequencePart.matches("\\d{3}")) {
            return false;
        }
        
        return true;
    }

    /**
     * 从配件申请单号中提取日期
     * 
     * @param partRequestOrderCode 配件申请单号
     * @return 日期字符串（yyyyMMdd格式）
     */
    public String extractDateFromCode(String partRequestOrderCode) {
        if (!isValidPartRequestOrderCode(partRequestOrderCode)) {
            return null;
        }
        
        return partRequestOrderCode.substring(2, 10);
    }

    /**
     * 从配件申请单号中提取序号
     * 
     * @param partRequestOrderCode 配件申请单号
     * @return 序号
     */
    public Integer extractSequenceFromCode(String partRequestOrderCode) {
        if (!isValidPartRequestOrderCode(partRequestOrderCode)) {
            return null;
        }
        
        String sequencePart = partRequestOrderCode.substring(10);
        try {
            return Integer.parseInt(sequencePart);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * 重置序号计数器（用于测试或特殊情况）
     */
    public synchronized void resetSequence() {
        SEQUENCE.set(1);
        lastDate = "";
    }
}
