package com.ruoyi.business.after.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Component;

/**
 * 派工单号生成工具类
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
@Component
public class DispatchOrderCodeGenerator {

    private static final String PREFIX = "DW";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");
    private static final AtomicInteger SEQUENCE = new AtomicInteger(1);
    private static String lastDate = "";

    /**
     * 生成派工单号
     * 格式：DW + yyyyMMdd + 3位序号
     * 例如：DW20250115001
     * 
     * @return 派工单号
     */
    public synchronized String generateDispatchOrderCode() {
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
     * 根据维修单号生成派工单号
     * 在维修单号基础上添加派工标识
     * 
     * @param repairBillCode 维修单号
     * @return 派工单号
     */
    public String generateDispatchOrderCodeByRepairBill(String repairBillCode) {
        if (repairBillCode == null || repairBillCode.isEmpty()) {
            return generateDispatchOrderCode();
        }
        
        // 如果维修单号以RB开头，替换为DW
        if (repairBillCode.startsWith("RB")) {
            return "DW" + repairBillCode.substring(2);
        }
        
        // 否则直接添加DW前缀
        return "DW" + repairBillCode;
    }

    /**
     * 验证派工单号格式
     * 
     * @param dispatchOrderCode 派工单号
     * @return 是否有效
     */
    public boolean isValidDispatchOrderCode(String dispatchOrderCode) {
        if (dispatchOrderCode == null || dispatchOrderCode.length() != 13) {
            return false;
        }
        
        // 检查前缀
        if (!dispatchOrderCode.startsWith(PREFIX)) {
            return false;
        }
        
        // 检查日期部分（8位数字）
        String datePart = dispatchOrderCode.substring(2, 10);
        if (!datePart.matches("\\d{8}")) {
            return false;
        }
        
        // 检查序号部分（3位数字）
        String sequencePart = dispatchOrderCode.substring(10);
        if (!sequencePart.matches("\\d{3}")) {
            return false;
        }
        
        return true;
    }

    /**
     * 从派工单号中提取日期
     * 
     * @param dispatchOrderCode 派工单号
     * @return 日期字符串（yyyyMMdd格式）
     */
    public String extractDateFromCode(String dispatchOrderCode) {
        if (!isValidDispatchOrderCode(dispatchOrderCode)) {
            return null;
        }
        
        return dispatchOrderCode.substring(2, 10);
    }

    /**
     * 从派工单号中提取序号
     * 
     * @param dispatchOrderCode 派工单号
     * @return 序号
     */
    public Integer extractSequenceFromCode(String dispatchOrderCode) {
        if (!isValidDispatchOrderCode(dispatchOrderCode)) {
            return null;
        }
        
        String sequencePart = dispatchOrderCode.substring(10);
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
