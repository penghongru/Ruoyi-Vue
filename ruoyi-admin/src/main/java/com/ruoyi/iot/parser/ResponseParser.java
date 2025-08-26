package com.ruoyi.iot.parser;

import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.domain.BsHardwareProperty;
import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import com.ruoyi.business.device.service.IBsProductPropertyService;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.iot.alert.AlertService;
import com.ruoyi.iot.util.ModbusRtuUtils;
import com.ruoyi.iot.util.CollectionContext;
import com.ruoyi.iot.util.HardwareCollectionLogger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 响应解析器
 * 负责解析网关返回的数据
 */
@Component
public class ResponseParser {
    private static final Logger LOGGER = LoggerFactory.getLogger("iot-collector");
    private static final DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS").withZone(ZoneOffset.UTC);
    
    @Resource
    private IBsProductPropertyService productPropertyService;
    
    @Resource
    private DataTypeConverter dataTypeConverter;
    
    @Resource
    private AlertService alertService;

    @Resource
    private HardwareCollectionLogger hardwareCollectionLogger;
    
    /**
     * 解析设备返回的数据（兼容原有方法）
     *
     * @param gateway 网关
     * @param device 设备
     * @param hardware 硬件
     * @param batchNo 批次号
     * @param command 命令
     * @param response 响应
     * @param index 指令索引
     * @return 解析后的设备数据列表
     */
    public List<BsDeviceData> parseResponse(BsGateway gateway, BsDevice device, BsHardware hardware,
                                           String batchNo, String command, String response, int index) {
        return parseResponse(gateway, device, hardware, batchNo, command, response, index, null);
    }

    /**
     * 解析设备返回的数据
     *
     * @param gateway 网关
     * @param device 设备
     * @param hardware 硬件
     * @param batchNo 批次号
     * @param command 命令
     * @param response 响应
     * @param index 指令索引
     * @param context 采集上下文
     * @return 解析后的设备数据列表
     */
    public List<BsDeviceData> parseResponse(BsGateway gateway, BsDevice device, BsHardware hardware,
                                           String batchNo, String command, String response, int index, CollectionContext context) {
        if (StringUtils.isEmpty(response)) {
            LOGGER.debug("设备响应为空: 网关={}, 设备={}, 命令={}", gateway.getName(), device.getName(), command);
            return Collections.emptyList();
        }

        // 记录解析开始
        hardwareCollectionLogger.logParsingStarted();

        return Optional.ofNullable(hardware)
                .map(BsHardware::getBsHardwarePropertyList)
                .orElse(Collections.emptyList())
                .stream()
                .map(PropertyHistory::new)
                .peek(property -> {
                    property.setConfig(productPropertyService.selectBsProductPropertyByCode(
                            hardware.getProductId(), property.getCode()));
                })
                .filter(property -> property.getReadLength() > 0)
                .filter(property -> Integer.parseInt(property.getInstructNum()) == index)
                .map(property -> {
                    Long readLocation = property.getReadLocation();
                    Long readLength = property.getReadLength();
                    
                    if (readLocation == null || readLength == null) {
                        LOGGER.debug("读取位置或长度为空: 属性={}", property.getName());
                        return null;
                    }
                    
                    int start = readLocation.intValue();
                    int end = start + readLength.intValue();
                    
                    if (start < 0 || start >= response.length() || end < 0 || end > response.length()) {
                        LOGGER.error("数据长度不足以支持解析: 发送指令={}, 返回数据={}, 设备={}, 提取参数={}, 提取索引起点={}, 提取索引终点={}",
                                command, response, device.getName(), property.getName(), start, end);
                        return null;
                    }
                    
                    String originValue = response.substring(start, end);
                    // 拷贝原始数据, 进行大小端处理判断, 原始数据不做变动
                    String dataStr = new String(originValue);
                    if ("1".equals(property.getIsLittleEnd())) {
                        dataStr = ModbusRtuUtils.reactLittleEnd(originValue);
                    }

                    // 创建设备数据对象并获取转换后的值
                    BsDeviceData deviceData = createDeviceData(gateway, device, hardware, property, batchNo, dataStr, originValue);

                    // 记录解析的属性信息（如果有上下文）
                    if (context != null && deviceData != null) {
                        CollectionContext.ParsedProperty parsedProperty = new CollectionContext.ParsedProperty();
                        parsedProperty.setPropertyCode(property.getCode());
                        parsedProperty.setPropertyName(property.getName());
                        parsedProperty.setValue(deviceData.getValue()); // 使用转换后的值
                        parsedProperty.setOriginalValue(originValue);
                        context.addParsedProperty(parsedProperty);
                    }

                    return deviceData;
                })
                .filter(Objects::nonNull)
                .peek(deviceData -> {
                    // 记录解析完成（如果有上下文）
                    if (context != null) {
                        hardwareCollectionLogger.logParsingCompleted(context.getParsedProperties().size());
                    }
                })
                .collect(Collectors.toList());
    }
    
    /**
     * 创建设备数据对象
     * 
     * @param gateway 网关
     * @param device 设备
     * @param hardware 硬件
     * @param property 属性
     * @param batchNo 批次号
     * @param data 数据
     * @param originValue 原始值
     * @return 设备数据对象
     */
    public BsDeviceData createDeviceData(BsGateway gateway, BsDevice device, BsHardware hardware, 
                                        PropertyHistory property, String batchNo, String data, String originValue) {
        try {
            BsDeviceData deviceData = new BsDeviceData();
            
            // 转换数据
            String convertedValue = dataTypeConverter.convertData(
                    property.getType(),
                    Optional.of(property).map(BsHardwareProperty::getExpandFactor).orElse(1.0),
                    Optional.of(property).map(BsHardwareProperty::getOffsetValue).orElse(0.0),
                    Optional.of(property).map(BsHardwareProperty::getSerialNumber).orElse(0L).intValue(),
                    data);
            
            deviceData.setValue(convertedValue);
            deviceData.setGatewayId(Long.parseLong(gateway.getId()));
            deviceData.setGatewayCode(gateway.getCode());
            deviceData.setGatewayName(gateway.getName());
            deviceData.setDeviceId(device.getId());
            deviceData.setDeviceCode(device.getCode());
            deviceData.setDeviceName(device.getName());
            deviceData.setHardwareId(hardware.getId());
            deviceData.setHardwareCode(hardware.getCode());
            deviceData.setHardwareName(hardware.getName());
            deviceData.setPropertyId(property.getId());
            deviceData.setPropertyCode(property.getCode());
            deviceData.setPropertyName(property.getName());
            deviceData.setPropertyUnit(property.getUnit());
            deviceData.setOriginValue(originValue);
            deviceData.setBatchNo(batchNo);
            deviceData.setFormattedDate(df.format(Instant.now()));
            
            // 异步检查告警
            alertService.addAlertTask(device, property.getConfig(), convertedValue);
            
            return deviceData;
        } catch (Exception e) {
            LOGGER.error("创建设备数据对象失败: {}", e.getMessage(), e);
            return null;
        }
    }
} 