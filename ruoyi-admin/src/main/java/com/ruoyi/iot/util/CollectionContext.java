package com.ruoyi.iot.util;

import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.domain.BsHardware;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * 硬件数据采集上下文
 * 用于记录整个采集流程的信息，便于日志追踪
 * 
 * @author ruoyi
 */
public class CollectionContext {
    
    /**
     * 请求唯一标识符
     */
    private final String requestId;
    
    /**
     * 网关信息
     */
    private BsGateway gateway;
    
    /**
     * 设备信息
     */
    private BsDevice device;
    
    /**
     * 硬件信息
     */
    private BsHardware hardware;
    
    /**
     * 发送的命令
     */
    private String command;
    
    /**
     * 原始命令（未转换）
     */
    private String originalCommand;
    
    /**
     * 硬件返回的原始数据
     */
    private String rawResponse;
    
    /**
     * 解析出的属性信息列表
     */
    private List<ParsedProperty> parsedProperties;
    
    /**
     * 异常信息列表
     */
    private List<String> exceptions;
    
    /**
     * 开始时间
     */
    private long startTime;
    
    /**
     * 结束时间
     */
    private long endTime;
    
    /**
     * 当前处理阶段
     */
    private CollectionStage currentStage;
    
    public CollectionContext() {
        this.requestId = generateRequestId();
        this.parsedProperties = new ArrayList<>();
        this.exceptions = new ArrayList<>();
        this.startTime = System.currentTimeMillis();
        this.currentStage = CollectionStage.INITIALIZED;
    }
    
    /**
     * 生成请求ID
     */
    private String generateRequestId() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
    }
    
    /**
     * 添加异常信息
     */
    public void addException(String exception) {
        if (exception != null && !exception.trim().isEmpty()) {
            this.exceptions.add(exception);
        }
    }
    
    /**
     * 添加解析的属性
     */
    public void addParsedProperty(ParsedProperty property) {
        if (property != null) {
            this.parsedProperties.add(property);
        }
    }
    
    /**
     * 标记完成
     */
    public void markCompleted() {
        this.endTime = System.currentTimeMillis();
        this.currentStage = CollectionStage.COMPLETED;
    }
    
    /**
     * 获取执行耗时（毫秒）
     */
    public long getExecutionTime() {
        long end = endTime > 0 ? endTime : System.currentTimeMillis();
        return end - startTime;
    }
    
    /**
     * 获取网关编号
     */
    public String getGatewayCode() {
        return gateway != null ? gateway.getCode() : "UNKNOWN";
    }
    
    /**
     * 获取网关名称
     */
    public String getGatewayName() {
        return gateway != null ? gateway.getName() : "UNKNOWN";
    }
    
    /**
     * 获取设备编号
     */
    public String getDeviceCode() {
        return device != null ? device.getCode() : "UNKNOWN";
    }
    
    /**
     * 获取设备名称
     */
    public String getDeviceName() {
        return device != null ? device.getName() : "UNKNOWN";
    }
    
    /**
     * 获取硬件名称
     */
    public String getHardwareName() {
        return hardware != null ? hardware.getName() : "UNKNOWN";
    }
    
    /**
     * 是否有异常
     */
    public boolean hasExceptions() {
        return exceptions != null && !exceptions.isEmpty();
    }
    
    /**
     * 是否有解析的属性
     */
    public boolean hasParsedProperties() {
        return parsedProperties != null && !parsedProperties.isEmpty();
    }
    
    // Getters and Setters
    public String getRequestId() {
        return requestId;
    }
    
    public BsGateway getGateway() {
        return gateway;
    }
    
    public void setGateway(BsGateway gateway) {
        this.gateway = gateway;
    }
    
    public BsDevice getDevice() {
        return device;
    }
    
    public void setDevice(BsDevice device) {
        this.device = device;
    }
    
    public BsHardware getHardware() {
        return hardware;
    }
    
    public void setHardware(BsHardware hardware) {
        this.hardware = hardware;
    }
    
    public String getCommand() {
        return command;
    }
    
    public void setCommand(String command) {
        this.command = command;
    }
    
    public String getOriginalCommand() {
        return originalCommand;
    }
    
    public void setOriginalCommand(String originalCommand) {
        this.originalCommand = originalCommand;
    }
    
    public String getRawResponse() {
        return rawResponse;
    }
    
    public void setRawResponse(String rawResponse) {
        this.rawResponse = rawResponse;
    }
    
    public List<ParsedProperty> getParsedProperties() {
        return parsedProperties;
    }
    
    public void setParsedProperties(List<ParsedProperty> parsedProperties) {
        this.parsedProperties = parsedProperties;
    }
    
    public List<String> getExceptions() {
        return exceptions;
    }
    
    public void setExceptions(List<String> exceptions) {
        this.exceptions = exceptions;
    }
    
    public long getStartTime() {
        return startTime;
    }
    
    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }
    
    public long getEndTime() {
        return endTime;
    }
    
    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }
    
    public CollectionStage getCurrentStage() {
        return currentStage;
    }
    
    public void setCurrentStage(CollectionStage currentStage) {
        this.currentStage = currentStage;
    }
    
    /**
     * 采集阶段枚举
     */
    public enum CollectionStage {
        INITIALIZED("初始化"),
        COMMAND_SENDING("命令发送中"),
        COMMAND_SENT("命令已发送"),
        RESPONSE_RECEIVED("响应已接收"),
        RESPONSE_PARSING("响应解析中"),
        RESPONSE_PARSED("响应解析完成"),
        COMPLETED("采集完成"),
        ERROR("异常");
        
        private final String description;
        
        CollectionStage(String description) {
            this.description = description;
        }
        
        public String getDescription() {
            return description;
        }
    }
    
    /**
     * 解析的属性信息
     */
    public static class ParsedProperty {
        private String propertyCode;
        private String propertyName;
        private String value;
        private String originalValue;
        private String dataType;
        private int serialNumber;
        
        // Getters and Setters
        public String getPropertyCode() {
            return propertyCode;
        }
        
        public void setPropertyCode(String propertyCode) {
            this.propertyCode = propertyCode;
        }
        
        public String getPropertyName() {
            return propertyName;
        }
        
        public void setPropertyName(String propertyName) {
            this.propertyName = propertyName;
        }
        
        public String getValue() {
            return value;
        }
        
        public void setValue(String value) {
            this.value = value;
        }
        
        public String getOriginalValue() {
            return originalValue;
        }
        
        public void setOriginalValue(String originalValue) {
            this.originalValue = originalValue;
        }
        
        public String getDataType() {
            return dataType;
        }
        
        public void setDataType(String dataType) {
            this.dataType = dataType;
        }
        
        public int getSerialNumber() {
            return serialNumber;
        }
        
        public void setSerialNumber(int serialNumber) {
            this.serialNumber = serialNumber;
        }
        
        @Override
        public String toString() {
            return String.format("[%s]%s=%s", propertyCode, propertyName, value);
        }
    }
}
