package com.ruoyi.iot.collector;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsHardwareService;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.iot.parser.ResponseParser;
import com.ruoyi.iot.service.DeviceDataSimulationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collectors;

/**
 * 设备数据采集器
 * 负责采集设备数据
 */
@Component
public class DeviceDataCollector {
    private static final Logger LOGGER = LoggerFactory.getLogger(DeviceDataCollector.class);
    
    @Resource
    private IBsDeviceService deviceService;
    
    @Resource
    private IBsHardwareService hardwareService;
    
    @Resource
    private CommandExecutor commandExecutor;
    
    @Resource
    private ResponseParser responseParser;

    @Resource
    private DeviceDataSimulationService deviceDataSimulationService;

    // 采集线程池配置
    @Value("${iot.collector.corePoolSize:10}")
    private int collectorCorePoolSize;
    
    @Value("${iot.collector.maxPoolSize:20}")
    private int collectorMaxPoolSize;
    
    @Value("${iot.collector.queueCapacity:3000}")
    private int collectorQueueCapacity;
    
    @Value("${iot.collector.timeout:30}")
    private int collectorTimeoutSeconds;
    
    // 采集线程池
    private ThreadPoolExecutor collectorThreadPool;
    
    /**
     * 初始化线程池
     */
    @PostConstruct
    public void init() {
        collectorThreadPool = new ThreadPoolExecutor(
                collectorCorePoolSize,
                collectorMaxPoolSize,
                60, TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(collectorQueueCapacity),
                new ThreadFactoryBuilder().setNameFormat("device-collector-%d").build(),
                new ThreadPoolExecutor.CallerRunsPolicy());
        
        LOGGER.info("设备数据采集线程池已初始化，核心线程数={}, 最大线程数={}, 队列容量={}",
                   collectorCorePoolSize, collectorMaxPoolSize, collectorQueueCapacity);
    }
    
    /**
     * 采集网关下所有设备的数据
     * 
     * @param gateway 网关
     * @return 采集到的设备数据列表
     */
    public List<BsDeviceData> collectDataFromGateway(BsGateway gateway) {
        try {
            // 查询网关下的所有设备
            BsDevice query = new BsDevice();
            query.setGatewayId(Long.parseLong(gateway.getId()));
            List<BsDevice> deviceList = deviceService.selectBsDeviceList(query);
            
            if (deviceList.isEmpty()) {
                LOGGER.info("网关[{}]下没有设备", gateway.getName());
                return Collections.emptyList();
            }
            
            // 并发采集设备数据
            List<Future<List<BsDeviceData>>> futures = new ArrayList<>();
            for (BsDevice device : deviceList) {
                futures.add(collectorThreadPool.submit(() -> collectDataFromDevice(gateway, deviceService.selectBsDeviceById(device.getId()))));
            }
            
            // 合并结果
            List<BsDeviceData> result = new ArrayList<>();
            for (Future<List<BsDeviceData>> future : futures) {
                try {
                    List<BsDeviceData> data = future.get(collectorTimeoutSeconds, TimeUnit.SECONDS);
                    if (data != null && !data.isEmpty()) {
                        result.addAll(data);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    LOGGER.error("采集设备数据被中断", e);
                } catch (ExecutionException e) {
                    LOGGER.error("采集设备数据执行异常", e);
                } catch (TimeoutException e) {
                    LOGGER.error("采集设备数据超时", e);
                    future.cancel(true);
                }
            }
            
            return result;
        } catch (Exception e) {
            LOGGER.error("采集网关[{}]数据异常: {}", gateway.getName(), e.getMessage(), e);
            return Collections.emptyList();
        }
    }
    
    /**
     * 采集单个设备的数据
     * 
     * @param gateway 网关
     * @param device 设备
     * @return 采集到的设备数据列表
     */
    public List<BsDeviceData> collectDataFromDevice(BsGateway gateway, BsDevice device) {
        try {
            // 获取设备对应的硬件
            BsHardware hardware = hardwareService.selectBsHardwareById(device.getHardwareId());
            if (hardware == null) {
                LOGGER.warn("设备[{}]未关联硬件", device.getName());
                return Collections.emptyList();
            }
            
            // 生成批次号
            String batchNo = DateUtils.parseDateToStr("yyyyMMddHHmmssSSS", DateUtils.getNowDate());
            
            // 解析读取命令
            List<String> commands = parseCommands(hardware);
            if (commands.isEmpty()) {
                LOGGER.info("设备[{}]没有配置数据读取指令", device.getName());
                return Collections.emptyList();
            }
            
            // 尝试合并命令（简单实现，实际可能需要根据具体协议进行更复杂的合并）
            // 这里只是示例，实际代码可以根据需要实现
            // List<String> mergedCommands = mergeCommands(commands, device);
            
            // 执行命令并解析响应
            List<BsDeviceData> deviceData = new ArrayList<>();
            boolean hasRealData = false;

            for (int index = 0; index < commands.size(); index++) {
                try {
                    String command = formatCmdCode(device, commands.get(index));
                    String response = commandExecutor.sendCommandWithRetry(gateway, command);

                    if (response != null) {
                        List<BsDeviceData> parsedData = responseParser.parseResponse(
                                gateway, device, hardware, batchNo, command, response, index + 1);
                        if (parsedData != null && !parsedData.isEmpty()) {
                            deviceData.addAll(parsedData);
                            hasRealData = true;
                        }
                    }
                } catch (Exception e) {
                    LOGGER.error("向网关[{}]设备[{}]发送命令[{}]执行失败: {}",
                              gateway.getName(), device.getName(), commands.get(index), e.getMessage());
                }
            }

            // 如果没有获取到实际数据，且设备支持数据模拟，则生成模拟数据
            if (!hasRealData && deviceDataSimulationService.needsDataSimulation(device)) {
                LOGGER.info("设备[{}]无实际数据，开始生成模拟数据", device.getName());
                List<BsDeviceData> simulatedData = deviceDataSimulationService.simulateCompressorData(device, batchNo);
                if (simulatedData != null && !simulatedData.isEmpty()) {
                    deviceData.addAll(simulatedData);
                    LOGGER.info("为设备[{}]生成了{}条模拟数据", device.getName(), simulatedData.size());
                }
            }
            
            return deviceData;
        } catch (Exception e) {
            LOGGER.error("采集设备[{}]数据异常: {}", device.getName(), e.getMessage(), e);
            return Collections.emptyList();
        }
    }
    
    /**
     * 解析硬件的读取命令
     * 
     * @param hardware 硬件
     * @return 命令列表
     */
    private List<String> parseCommands(BsHardware hardware) {
        return Optional.ofNullable(hardware)
                .map(BsHardware::getReadCommand)
                .filter(StringUtils::isNotEmpty)
                .map(readCommand -> {
                    LOGGER.debug("解析数据读取指令: {}", readCommand);
                    return Arrays.stream(readCommand.replace("[", "").replace("]", "").split(","))
                            .map(command -> command.replaceAll("\"", ""))
                            .collect(Collectors.toList());
                })
                .orElse(Collections.emptyList())
                .stream()
                .map(String::valueOf)
                .collect(Collectors.toList());
    }
    
    /**
     * 格式化命令编码
     * 
     * @param device 设备
     * @param command 原始命令
     * @return 格式化后的命令
     */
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
     * 合并命令以减少网络交互（示例实现）
     * 
     * @param commands 原始命令列表
     * @param device 设备
     * @return 合并后的命令列表
     */
    private List<String> mergeCommands(List<String> commands, BsDevice device) {
        // 实际合并逻辑需要根据具体协议实现
        // 这里只是一个空实现
        return commands;
    }
    
    /**
     * 关闭资源
     */
    public void shutdown() {
        if (collectorThreadPool != null && !collectorThreadPool.isShutdown()) {
            collectorThreadPool.shutdown();
            try {
                if (!collectorThreadPool.awaitTermination(5, TimeUnit.SECONDS)) {
                    collectorThreadPool.shutdownNow();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                collectorThreadPool.shutdownNow();
            }
        }
    }
} 