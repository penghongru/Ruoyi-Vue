package com.ruoyi.iot.schedule;

import com.alibaba.fastjson2.JSONArray;
import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.domain.BsHardwareProperty;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.business.device.service.IBsHardwareService;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.business.iot.service.IBsDeviceDataService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.iot.handler.NettyServerHandler;
import com.ruoyi.iot.util.ModbusRtuUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@Component("iotMonitor")
public class IotMonitor {
    private static final Logger LOGGER = LoggerFactory.getLogger(IotMonitor.class);
    // 读取计数
    private static Map<String, Integer> readCountMap = new HashMap<>();
    // 网关缓存
    private static List<BsGateway> gatewayCache = new ArrayList<>();
    @Resource
    private IBsGatewayService gatewayService;
    @Resource
    private IBsHardwareService hardwareService;
    @Resource(name = "bsDeviceDataServiceImpl")
    private IBsDeviceDataService deviceDataService;
    @Resource
    private ThreadPoolTaskExecutor executor;
    @Resource
    private IBsDeviceService deviceService;

    /**
     * 清楚网关缓存
     */
    public void cleanGatewayCache() {
        gatewayCache.clear();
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
     */
    @Scheduled(cron = "* * * * * ?")
    public void monitor() {
        if (gatewayCache.isEmpty()) {
            BsGateway query = new BsGateway();
            // query.setGatewayStatus("正常");
            gatewayCache.addAll(Optional.ofNullable(gatewayService.selectBsGatewayList(query))
                    .orElse(Collections.emptyList())
                    .stream()
                    .map(gateway -> gatewayService.selectBsGatewayById(gateway.getId()))
                    .collect(Collectors.toList()));
        }
        gatewayCache.stream()
                .filter(gateway -> {
                    Integer readCount = Optional.ofNullable(readCountMap.get(gateway.getCode())).orElse(0);
                    if (readCount % gateway.getReadInterval() == 0) {
                        LOGGER.info("网关: {} 开始读取数据", gateway.getName());
                        readCountMap.put(gateway.getCode(), 1);
                        return true;
                    } else {
                        readCountMap.put(gateway.getCode(), readCount + 1);
                        return false;
                    }
                })
//                .filter(gateway -> Integer.parseInt(Optional.of(gateway).map(BsGateway::getSignStrength).orElse("0")) > 0)
                .forEach(this::trans2Device);
    }

    public void trans2Device(BsGateway gateway) {
        Optional.ofNullable(gateway)
                .map(BsGateway::getId)
                .map(gatewayId -> {
                    BsDevice query = new BsDevice();
                    query.setGatewayId(gatewayId);
                    return query;
                })
                .map(deviceService::selectBsDeviceList)
                .orElse(Collections.emptyList())
                .forEach(device -> {
                    executor.execute(() -> {
                        try {
                            readData(gateway, device);
                        } catch (Exception e) {
                            LOGGER.error("执行网关: {} 设备: {} 读取数据失败, 原因: {}", gateway.getName(), device.getName(), e.getMessage());
                        }
                    });
                });
    }

    public void readData(BsGateway gateway, BsDevice device) {
        BsHardware hardware = hardwareService.selectBsHardwareById(device.getHardwareId());
        String batchNo = DateUtils.parseDateToStr("yyyyMMddHHmmssSSS", new Date());
        List<String> commands = Optional.ofNullable(hardware)
                .map(BsHardware::getReadCommand)
                .filter(StringUtils::isNotEmpty)
                .map(readCommand -> JSONArray.parseArray(readCommand, String.class))
                .orElse(Collections.emptyList());
        for (int index = 0; index < commands.size(); index++) {
            try {
                parseData(gateway, device, hardware, batchNo, formatCmdCode(device, commands.get(index)), index + 1);
            } catch (Exception e) {
                LOGGER.error("向 网关: {}  设备: {} 发送命令: {} 执行失败, 原因: {}", gateway.getName(), device.getName(), formatCmdCode(device, commands.get(index)), e.getMessage());
            }
        }
    }

    /**
     * 处理指令子网关编码问题
     * @param device
     * @param command
     * @return
     */
    private String formatCmdCode(BsDevice device, String command) {
        String cmdCode = device.getCmdCode();
        if (cmdCode.length() == 1) {
            cmdCode = "0" + cmdCode;
        }
        return cmdCode + command.substring(2);
    }

    public void parseData(BsGateway gateway, BsDevice device, BsHardware hardware, String batchNo, String command, int index) {
        String response = NettyServerHandler.sendCommandAndWait(gateway, command);
        Optional.ofNullable(hardware)
                .map(BsHardware::getBsHardwarePropertyList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(property -> property.getReadLength() > 0)
                .filter(property -> Integer.parseInt(property.getInstructNum()) == index)
                .forEach(property -> {
                    Long readLocation = property.getReadLocation();
                    Long readLength = property.getReadLength();
                    if (readLocation == null || readLength == null) {
                        return;
                    }
                    int start = readLocation.intValue();
                    int end = start + readLength.intValue();
                    if (StringUtils.isEmpty(response)) {
                        return;
                    }
                    if (start < 0 || start >= response.length() || end < 0 || end > response.length()) {
                        LOGGER.error("数据长度不足以支持解析,发送指令:{},返回数据:{},设备:{}, 提取参数:{}, 提取索引起点:{},提取索引终点:{}", command, response, device.getName(), property.getName(), start, end);
                        return;
                    }
                    String originValue = response.substring(readLocation.intValue(), readLocation.intValue() + readLength.intValue());
                    // 拷贝原始数据, 进行大小端处理判断, 原始数据不做变动
                    String dataStr = new String(originValue);
                    if ("1".equals(property.getIsLittleEnd())) {
                        dataStr = ModbusRtuUtils.reactLittleEnd(originValue);
                    }
                    storageData(gateway, device, hardware, property, batchNo, dataStr, originValue);
                });
    }

    public void storageData(BsGateway gateway, BsDevice device, BsHardware hardware, BsHardwareProperty property, String batchNo, String data, String originValue) {
        BsDeviceData deviceData = new BsDeviceData();
        deviceData.setValue(analysisData(property.getType(), Optional.of(property).map(BsHardwareProperty::getExpandFactor).orElse(1.0), property.getSerialNumber().intValue(), data));
        deviceData.setGatewayId(gateway.getId());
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
        deviceDataService.insertBsDeviceData(deviceData);
    }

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
                return String.valueOf(Integer.parseUnsignedInt(data, 16) * expandFactor);
            case "有符号整数":
                return String.valueOf(Integer.parseInt(data, 16) * expandFactor);
            case "浮点值":
                return String.format("%.6f", Float.intBitsToFloat(Integer.parseUnsignedInt(data, 16)) * expandFactor);
            case "位序值":
                StringBuilder builder = new StringBuilder(data);
                return builder.reverse().charAt(serialNumber) + "";
            case "开关值":
            default:
                return data;
        }
    }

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

    private static final String[] BIN_TO_HEX = {
            "0", "1", "2", "3", "4", "5", "6", "7",
            "8", "9", "A", "B", "C", "D", "E", "F"
    };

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
