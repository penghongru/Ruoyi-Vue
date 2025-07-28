package com.ruoyi.iot.schedule;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.ruoyi.business.device.domain.*;
import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import com.ruoyi.business.device.service.*;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.business.iot.service.IBsDeviceDataService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.iot.handler.NettyServerHandler;
import com.ruoyi.iot.util.GatewayStatus;
import com.ruoyi.iot.util.ModbusRtuUtils;
import com.ruoyi.iot.util.ThreadPoolUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * IOT监控类
 * 
 * @deprecated 此类已废弃，请使用新的拆分类代替：
 * - {@link com.ruoyi.iot.schedule.IotMonitorScheduler} 调度器
 * - {@link com.ruoyi.iot.gateway.GatewayCacheManager} 网关缓存管理
 * - {@link com.ruoyi.iot.collector.DeviceDataCollector} 设备数据采集
 * - {@link com.ruoyi.iot.collector.DeviceDataBuffer} 设备数据缓冲
 * - {@link com.ruoyi.iot.parser.ResponseParser} 响应解析器
 * - {@link com.ruoyi.iot.parser.DataTypeConverter} 数据类型转换器
 * - {@link com.ruoyi.iot.alert.AlertService} 告警服务
 * - {@link com.ruoyi.iot.collector.CommandExecutor} 命令执行器
 */
@Deprecated
@Component("iotMonitorOld")
public class IotMonitor {
    private static final Logger LOGGER = LoggerFactory.getLogger(IotMonitor.class);
    // 读取计数
    private static Map<String, Integer> readCountMap = new ConcurrentHashMap<>();
    // 网关缓存
    private static final Map<String, BsGateway> GATEWAY_MAP = new ConcurrentHashMap<>();

    @Value("${iot.port}")
    private int port;
    @Resource
    private IBsGatewayService gatewayService;
    @Resource
    private IBsHardwareService hardwareService;
    @Resource(name = "bsDeviceDataServiceImpl")
    private IBsDeviceDataService deviceDataService;
    @Resource
    private IBsDeviceService deviceService;
    @Resource
    private IBsProductPropertyService productPropertyService;
    @Resource
    private IBsDeviceAlertService deviceAlertService;

    /**
     * 缓存加载状态
     */
    private boolean isCacheLoading = false;

    public Map<String, BsGateway> getGatewayCache() {
        return GATEWAY_MAP;
    }

    /**
     * 清理过期数据
     *
     * @param dayOffset 清理dayOffset天前的数据
     */
    public void cleanExpireData(Integer dayOffset) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.add(Calendar.DATE, -dayOffset);
        Date flagDate = cal.getTime();
        String flagDateStr = DateUtils.parseDateToStr("yyyy-MM-dd", flagDate) + " 00:00:00";
        int affect = deviceDataService.deleteDataBefore(DateUtils.parseDate(flagDateStr));
        LOGGER.info("清理 {} 条过期数据", affect);
    }

    /**
     * 执行终端数据查询, 通过定时任务框架 quartz 调用
     * 
     * @deprecated 请使用 {@link IotMonitorScheduler#monitor()} 代替
     */
    @Deprecated
    public void monitor() {
        if (port != 9000) {
            LOGGER.info("当前端口非9000端口, 跳过当前采集");
            return;
        }
        if (isCacheLoading) {
            LOGGER.info("网关缓存正在加载中, 跳过当前采集");
            return;
        }
        if (GATEWAY_MAP.isEmpty()) {
            isCacheLoading = true;
            LOGGER.info("开始加载网关缓存");
            // 初始化网关缓存
            BsGateway query = new BsGateway();
//             query.setGatewayStatus(GatewayStatus.RUNNING);
            GATEWAY_MAP.putAll(Optional.ofNullable(gatewayService.selectBsGatewayList(query))
                    .orElse(Collections.emptyList())
                    .stream()
                    .map(gateway -> gatewayService.selectBsGatewayById(gateway.getId()))
                    .collect(Collectors.toMap(BsGateway::getCode, v -> v)));
            isCacheLoading = false;
            LOGGER.info("网关缓存加载完成");
        }
        List<BsDeviceData> dataList = GATEWAY_MAP.values().stream()
                .filter(gateway -> "运行".equals(gateway.getGatewayStatus()))
                .filter(gateway -> {
                    Integer readCount = Optional.ofNullable(readCountMap.get(gateway.getCode())).orElse(0);
                    Long interval = Optional.of(gateway).map(BsGateway::getReadInterval).filter(v -> v != 0L).orElse(60L);
                    if (readCount % interval == 0) {
                        LOGGER.info("网关: {} 开始读取数据", gateway.getName());
                        readCountMap.put(gateway.getCode(), 1);
                        return true;
                    } else {
                        readCountMap.put(gateway.getCode(), readCount + 1);
                        return false;
                    }
                })
//                .filter(gateway -> Integer.parseInt(Optional.of(gateway).map(BsGateway::getSignStrength).orElse("0")) > 0)
                .flatMap(gateway -> trans2Device(gateway).stream())
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        if (!dataList.isEmpty()) {
            deviceDataService.insertBsDeviceDataBatch(dataList);
        }
    }

    /**
     * 将网关转换为设备进行数据采集
     * @param gateway
     * @return
     * 
     * @deprecated 请使用 {@link com.ruoyi.iot.collector.DeviceDataCollector#collectDataFromGateway(BsGateway)} 代替
     */
    @Deprecated
    public List<BsDeviceData> trans2Device(BsGateway gateway) {
        return Optional.ofNullable(gateway)
                .map(BsGateway::getId)
                .map(gatewayId -> {
                    BsDevice query = new BsDevice();
                    query.setGatewayId(gatewayId);
                    return query;
                })
                .map(deviceService::selectBsDeviceList)
                .orElse(Collections.emptyList())
                .stream()
                .parallel()
                .flatMap(device -> readData(gateway, device).stream())
                .collect(Collectors.toList());
    }

    /**
     * 采集设备数据
     * @param gateway
     * @param device
     * @return
     * 
     * @deprecated 请使用 {@link com.ruoyi.iot.collector.DeviceDataCollector#collectDataFromDevice(BsGateway, BsDevice)} 代替
     */
    @Deprecated
    public List<BsDeviceData> readData(BsGateway gateway, BsDevice device) {
        BsHardware hardware = hardwareService.selectBsHardwareById(device.getHardwareId());
        String batchNo = DateUtils.parseDateToStr("yyyyMMddHHmmssSSS", new Date());
        List<String> commands = Optional.ofNullable(hardware)
                .map(BsHardware::getReadCommand)
                .filter(StringUtils::isNotEmpty)
                .map(readCommand -> {
                    LOGGER.info("解析数据读取指令: {}",readCommand);
                    return Arrays.stream(readCommand.replace("[", "").replace("]", "").split(","))
                            .map(command -> command.replaceAll("\"",""))
                            .collect(Collectors.toList());
                })
                .orElse(Collections.emptyList())
                .stream()
                .map(String::valueOf)
                .collect(Collectors.toList());
        List<BsDeviceData> deviceData = new ArrayList<>();
        if (commands.isEmpty()) {
            LOGGER.info("设备: {} 没有配置数据读取指令", device.getName());
            return deviceData;
        }
        for (int index = 0; index < commands.size(); index++) {
            try {
                deviceData.addAll(parseData(gateway, device, hardware, batchNo, formatCmdCode(device, commands.get(index)), index + 1));
            } catch (Exception e) {
                LOGGER.error("向 网关: {}  设备: {} 发送命令: {} 执行失败, 原因: {}", gateway.getName(), device.getName(), formatCmdCode(device, commands.get(index)), e.getMessage());
            }
        }
        return deviceData;
    }

    /**
     * 处理指令子网关编码问题
     *
     * @param device
     * @param command
     * @return
     * 
     * @deprecated 请使用 {@link com.ruoyi.iot.collector.DeviceDataCollector#formatCmdCode(BsDevice, String)} 代替
     */
    @Deprecated
    public String formatCmdCode(BsDevice device, String command) {
        String cmdCode = device.getCmdCode();
        if (StringUtils.isEmpty(cmdCode)) {
            cmdCode = "01";
        }
        if (cmdCode.length() == 1) {
            cmdCode = "0" + cmdCode;
        }
        return cmdCode + command.substring(2);
    }

    /**
     * 解析设备返回数据
     * @param gateway
     * @param device
     * @param hardware
     * @param batchNo
     * @param command
     * @param index
     * @return
     * 
     * @deprecated 请使用 {@link com.ruoyi.iot.parser.ResponseParser#parseResponse(BsGateway, BsDevice, BsHardware, String, String, String, int)} 代替
     */
    @Deprecated
    public List<BsDeviceData> parseData(BsGateway gateway, BsDevice device, BsHardware hardware, String batchNo, String command, int index) {
        String response = NettyServerHandler.sendCommandAndWait(gateway, command);
        return Optional.ofNullable(hardware)
                .map(BsHardware::getBsHardwarePropertyList)
                .orElse(Collections.emptyList())
                .stream()
                .map(PropertyHistory::new)
                .peek(property -> {
                    property.setConfig(productPropertyService.selectBsProductPropertyByCode(hardware.getProductId(),property.getCode()));
                })
                .filter(property -> property.getReadLength() > 0)
                .filter(property -> Integer.parseInt(property.getInstructNum()) == index)
                .map(property -> {
                    Long readLocation = property.getReadLocation();
                    Long readLength = property.getReadLength();
                    if (readLocation == null || readLength == null) {
                        return null;
                    }
                    int start = readLocation.intValue();
                    int end = start + readLength.intValue();
                    if (StringUtils.isEmpty(response)) {
                        return null;
                    }
                    if (start < 0 || start >= response.length() || end < 0 || end > response.length()) {
                        LOGGER.error("数据长度不足以支持解析,发送指令:{},返回数据:{},设备:{}, 提取参数:{}, 提取索引起点:{},提取索引终点:{}", command, response, device.getName(), property.getName(), start, end);
                        return null;
                    }
                    String originValue = response.substring(readLocation.intValue(), readLocation.intValue() + readLength.intValue());
                    // 拷贝原始数据, 进行大小端处理判断, 原始数据不做变动
                    String dataStr = new String(originValue);
                    if ("1".equals(property.getIsLittleEnd())) {
                        dataStr = ModbusRtuUtils.reactLittleEnd(originValue);
                    }
                    return storageData(gateway, device, hardware, property, batchNo, dataStr, originValue);
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    /**
     * @deprecated 请使用 {@link com.ruoyi.iot.parser.ResponseParser#createDeviceData(BsGateway, BsDevice, BsHardware, PropertyHistory, String, String, String)} 代替
     */
    @Deprecated
    public BsDeviceData storageData(BsGateway gateway, BsDevice device, BsHardware hardware, PropertyHistory property, String batchNo, String data, String originValue) {
        BsDeviceData deviceData = new BsDeviceData();
        deviceData.setValue(analysisData(property.getType(), Optional.of(property).map(BsHardwareProperty::getExpandFactor).orElse(1.0), property.getSerialNumber().intValue(), data));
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
        ThreadPoolUtil.execute(() -> alertCheck(device, property.getConfig(), deviceData.getValue()));
        return deviceData;
    }

    /**
     * @deprecated 请使用 {@link com.ruoyi.iot.alert.AlertService#addAlertTask(BsDevice, BsProductProperty, String)} 代替
     */
    @Deprecated
    public void alertCheck(BsDevice device, BsProductProperty productProperty, String value) {
        if ("0".equals(productProperty.getIsAlarm())) {
            return;
        }
        String alarm3 = productProperty.getAlarm3();
        if (StringUtils.isNotEmpty(alarm3)) {
            if (checkAlarm(alarm3, value, device)) {
                return;
            }
        }
        String alarm2 = productProperty.getAlarm2();
        if (StringUtils.isNotEmpty(alarm2)) {
            if (checkAlarm(alarm2, value, device)) {
                return;
            }
        }
        String alarm1 = productProperty.getAlarm1();
        if (StringUtils.isNotEmpty(alarm1)) {
            checkAlarm(alarm1, value, device);
        }
    }

    /**
     * @deprecated 请使用 {@link com.ruoyi.iot.alert.AlertService#checkAlarm(String, String, BsDevice)} 代替
     */
    @Deprecated
    public boolean checkAlarm(String alarm, String value, BsDevice device) {
        String[] split = alarm.split("\\|");
        String alarmMsg = split[1];
        String[] alarmCondition = split[0].split(",");
        List<BsDeviceAlert> alertList = new ArrayList<>();
        for (int i = 0; i < alarmCondition.length; i++) {
            String condition = alarmCondition[i];
            boolean result = false;
            if (condition.startsWith(">=")) {
                result = Double.parseDouble(value) >= Double.parseDouble(condition.substring(2));
            } else if (condition.startsWith("<=")) {
                result = Double.parseDouble(value) <= Double.parseDouble(condition.substring(2));
            } else if (condition.startsWith("==")) {
                result = Double.parseDouble(value) == Double.parseDouble(condition.substring(2));
            } else if (condition.startsWith(">")) {
                result = Double.parseDouble(value) > Double.parseDouble(condition.substring(1));
            } else if (condition.startsWith("<")) {
                result = Double.parseDouble(value) < Double.parseDouble(condition.substring(1));
            }
            if (result) {
                BsDeviceAlert alert = new BsDeviceAlert();
                alert.setAlertTime(DateUtils.getNowDate());
                alert.setAlertLevel(String.valueOf(i));
                alert.setAlertDesc(alarmMsg);
                alert.setDeviceId(device.getId());
                alert.setDeviceName(device.getName());
                deviceAlertService.insertBsDeviceAlert(alert);
                alertList.add(alert);
            }
        }
        if (!alertList.isEmpty()) {
            deviceAlertService.insertBsDeviceAlertBatch(alertList);
            return true;
        }
        return false;
    }

    /**
     * @deprecated 请使用 {@link com.ruoyi.iot.parser.DataTypeConverter#convertData(String, Double, int, String)} 代替
     */
    @Deprecated
    public String analysisData(String type, Double expandFactor, int serialNumber, String data) {
        switch (type) {
            case "BCD码":
                return Lists.newArrayList(Splitter.fixedLength(4).split(this.hexToBinary(data)))
                        .stream()
                        .map(
                                s -> Long.parseLong(s, 2)
                        )
                        .map(String::valueOf)
                        .collect(Collectors.joining());
            case "时间12位":
                return DateUtils.parseDateToStr("HH:mm:ss", DateUtils.parseDate(Lists.newArrayList(Splitter.fixedLength(4).split(this.hexToBinary(data)))
                        .stream()
                        .map(
                                s -> Long.parseLong(s, 2)
                        )
                        .map(String::valueOf)
                        .collect(Collectors.joining())));
            case "时间戳":
                return DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", new Date(Long.parseLong(data, 16)));
            case "无符号整数":
                // 使用BigDecimal避免浮点数精度问题
                BigDecimal unsignedResult = new BigDecimal(Integer.parseUnsignedInt(data, 16))
                    .multiply(new BigDecimal(String.valueOf(expandFactor)))
                    .setScale(4, RoundingMode.HALF_UP);
                return unsignedResult.stripTrailingZeros().toPlainString();
            case "有符号整数":
                // 使用BigDecimal避免浮点数精度问题
                BigDecimal signedResult = new BigDecimal(Integer.parseInt(data, 16))
                    .multiply(new BigDecimal(String.valueOf(expandFactor)))
                    .setScale(4, RoundingMode.HALF_UP);
                return signedResult.stripTrailingZeros().toPlainString();
            case "浮点值":
                // 使用BigDecimal避免浮点数精度问题
                float floatValue = Float.intBitsToFloat(Integer.parseUnsignedInt(data, 16));
                BigDecimal result = new BigDecimal(String.valueOf(floatValue))
                    .multiply(new BigDecimal(String.valueOf(expandFactor)))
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
     * @deprecated 请使用 {@link com.ruoyi.iot.parser.DataTypeConverter#hexToBinary(String)} 代替
     */
    @Deprecated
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
     * @deprecated 请使用 {@link com.ruoyi.iot.parser.DataTypeConverter#binaryToHex(String)} 代替
     */
    @Deprecated
    private static final String[] BIN_TO_HEX = {
            "0", "1", "2", "3", "4", "5", "6", "7",
            "8", "9", "A", "B", "C", "D", "E", "F"
    };

    /**
     * @deprecated 请使用 {@link com.ruoyi.iot.parser.DataTypeConverter#binaryToHex(String)} 代替
     */
    @Deprecated
    public static String binaryToHexByTable(String binaryStr) {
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
