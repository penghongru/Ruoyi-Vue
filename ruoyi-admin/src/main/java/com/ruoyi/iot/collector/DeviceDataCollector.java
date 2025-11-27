package com.ruoyi.iot.collector;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.business.device.service.IBsHardwareService;
import com.ruoyi.business.iot.cache.DeviceDataCacheManager;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.iot.lock.GatewayLockManager;
import com.ruoyi.iot.parser.ResponseParser;
import com.ruoyi.iot.service.DeviceDataSimulationService;
import com.ruoyi.iot.util.DeviceStatus;
import com.ruoyi.iot.util.GatewayStatus;
import com.ruoyi.iot.util.HardwareCollectionLogger;
import com.ruoyi.iot.util.CollectionContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 设备数据采集器
 * 负责采集设备数据
 */
@Component
public class DeviceDataCollector {
    private static final Logger LOGGER = LoggerFactory.getLogger("iot-collector");

    // 硬件信息缓存
    private LoadingCache<Long, BsHardware> hardwareCache;

    // 硬件缓存配置
    @Value("${iot.hardware.cache.max-size:1000}")
    private int hardwareCacheMaxSize;
    @Value("${iot.hardware.cache.expire-minutes:60}")
    private int hardwareCacheExpireMinutes;

    @Resource
    private IBsDeviceService deviceService;

    @Resource
    private IBsHardwareService hardwareService;

    @Resource
    private IBsGatewayService gatewayService;

    @Resource
    private CommandExecutor commandExecutor;

    @Resource
    private ResponseParser responseParser;

    @Resource
    private DeviceDataSimulationService deviceDataSimulationService;

    @Resource
    private HardwareCollectionLogger hardwareCollectionLogger;

    @Resource
    private GatewayLockManager gatewayLockManager;

    @Resource
    private DeviceDataCacheManager deviceDataCacheManager;

    /**
     * 初始化硬件信息缓存
     */
    @PostConstruct
    public void init() {
        hardwareCache = CacheBuilder.newBuilder()
                .maximumSize(hardwareCacheMaxSize)
                .expireAfterWrite(hardwareCacheExpireMinutes, TimeUnit.MINUTES)
                .recordStats()  // 记录缓存统计信息
                .build(new CacheLoader<Long, BsHardware>() {
                    @Override
                    public BsHardware load(Long hardwareId) throws Exception {
                        LOGGER.debug("从数据库加载硬件信息: hardwareId={}", hardwareId);
                        BsHardware hardware = hardwareService.selectBsHardwareById(hardwareId);
                        if (hardware == null) {
                            throw new Exception("硬件不存在: hardwareId=" + hardwareId);
                        }
                        return hardware;
                    }
                });

        LOGGER.info("硬件信息缓存已初始化: maxSize={}, expireMinutes={}",
                hardwareCacheMaxSize, hardwareCacheExpireMinutes);
    }

    /**
     * 刷新硬件缓存
     *
     * @param hardwareId 硬件ID，如果为null则刷新所有缓存
     */
    public void refreshHardwareCache(Long hardwareId) {
        if (hardwareId == null) {
            hardwareCache.invalidateAll();
            LOGGER.info("已刷新所有硬件缓存");
        } else {
            hardwareCache.invalidate(hardwareId);
            LOGGER.info("已刷新硬件缓存: hardwareId={}", hardwareId);
        }
    }

    /**
     * 获取硬件缓存统计信息
     */
    public String getHardwareCacheStats() {
        return hardwareCache.stats().toString();
    }
    
    /**
     * 采集网关下所有设备的数据
     * 使用 GatewayLockManager 统一管理锁，确保同一网关在同一时间只有一个采集任务在执行
     *
     * @param gateway 网关
     * @return 采集到的设备数据列表
     */
    public List<BsDeviceData> collectDataFromGateway(BsGateway gateway) {
        // ✅ 跳过BT开头的大网关（Android App会自动采集并上报子网关数据）
        if (gateway.getCode() != null && gateway.getCode().startsWith("BT")) {
            LOGGER.info(">>> 跳过BT大网关[{} ({})]的数据采集，该网关由Android App自动采集上报",
                    gateway.getName(), gateway.getCode());
            return Collections.emptyList();
        }

        String gatewayId = gateway.getId();

        // 使用 GatewayLockManager 获取锁并执行采集
        List<BsDeviceData> result = gatewayLockManager.executeForCollection(gatewayId,
            () -> doCollectDataFromGateway(gateway));

        if (result == null) {
            LOGGER.warn(">>> 获取网关[{} ({})]锁超时，跳过本次采集（可能有其他采集任务正在执行）",
                gateway.getName(), gateway.getCode());
            return Collections.emptyList();
        }

        return result;
    }

    /**
     * 执行实际的网关数据采集逻辑（已持有网关锁）
     */
    private List<BsDeviceData> doCollectDataFromGateway(BsGateway gateway) {
        try {
            // 查询网关下的所有设备
            BsDevice query = new BsDevice();
            query.setGatewayId(gateway.getId());
            List<BsDevice> deviceList = deviceService.selectBsDeviceList(query);

            if (deviceList.isEmpty()) {
                LOGGER.debug("网关[{}]下没有设备", gateway.getName());
                return Collections.emptyList();
            }

            // 串行采集设备数据
            List<BsDeviceData> result = new ArrayList<>();
            int successCount = 0;
            int failCount = 0;

            LOGGER.info(">>> 开始采集网关[{} ({})]下的{}台设备数据",
                    gateway.getName(), gateway.getCode(), deviceList.size());
            long startTime = System.currentTimeMillis();

            for (int i = 0; i < deviceList.size(); i++) {
                BsDevice device = deviceList.get(i);
                try {
                    LOGGER.info(">>> 开始采集设备[{}/{}]: {} (设备编号: {}, 485编号: {})",
                            i + 1, deviceList.size(), device.getName(),
                            device.getCode(), device.getCmdCode());

                    // 直接调用内部方法，不需要再获取锁
                    List<BsDeviceData> data = doCollectDataFromDevice(gateway, device);

                    if (data != null && !data.isEmpty()) {
                        result.addAll(data);
                        successCount++;
                        LOGGER.info(">>> 设备[{} ({})]采集成功，获取{}条数据",
                                device.getName(), device.getCode(), data.size());
                    } else {
                        LOGGER.warn(">>> 设备[{} ({})]采集结果为空",
                                device.getName(), device.getCode());
                    }

                    LOGGER.info(">>> 设备[{}/{}]采集完成，准备采集下一个设备", i + 1, deviceList.size());
                } catch (Exception e) {
                    failCount++;
                    LOGGER.error(">>> 采集设备[{} ({})]数据异常: {}",
                            device.getName(), device.getCode(), e.getMessage(), e);
                }
            }

            LOGGER.info(">>> for 循环已结束，共处理{}台设备", deviceList.size());

            long endTime = System.currentTimeMillis();
            long totalTime = endTime - startTime;

            LOGGER.info(">>> 网关[{} ({})]采集完成: 总设备数={}, 成功={}, 失败={}, 总数据量={}, 耗时={}ms",
                    gateway.getName(), gateway.getCode(), deviceList.size(),
                    successCount, failCount, result.size(), totalTime);

            // 采集成功后更新读取时间和状态（不更新心跳时间）
            // 心跳时间只由心跳包更新，读取时间由数据采集/实时读取/App上报更新
            if (successCount > 0) {
                try {
                    Date now = new Date();
                    gatewayService.updateGatewayReadDateAndStatusOnly(gateway.getCode(), now, GatewayStatus.RUNNING);
                    LOGGER.debug(">>> 网关[{}]读取时间和状态已更新", gateway.getCode());
                } catch (Exception e) {
                    LOGGER.warn(">>> 更新网关[{}]读取时间和状态失败: {}", gateway.getCode(), e.getMessage());
                }
            }

            return result;
        } catch (Exception e) {
            LOGGER.error("采集网关[{}]数据异常: {}", gateway.getName(), e.getMessage(), e);
            return Collections.emptyList();
        }
    }

    /**
     * 计算网关采集的动态超时时间
     *
     * @param deviceList 设备列表
     * @return 超时时间（秒）
     */
    private long calculateGatewayCollectionTimeout(List<BsDevice> deviceList) {
        // 单个指令的超时时间（秒）
        final int SINGLE_COMMAND_TIMEOUT = 3;
        // 安全系数（考虑网络延迟、锁等待等因素）
        final double SAFETY_FACTOR = 1.5;
        // 默认每设备指令数（当无法获取硬件信息时使用）
        final int DEFAULT_COMMANDS_PER_DEVICE = 2;
        // 最小超时时间（秒）
        final long MIN_TIMEOUT = 30;
        // 最大超时时间（秒）
        final long MAX_TIMEOUT = 300;

        try {
            // 统计所有设备的指令总数
            int totalCommands = 0;

            for (BsDevice device : deviceList) {
                if (device == null || device.getHardwareId() == null) {
                    totalCommands += DEFAULT_COMMANDS_PER_DEVICE;
                    continue;
                }

                try {
                    // 获取硬件信息
                    BsHardware hardware = hardwareService.selectBsHardwareById(device.getHardwareId());
                    if (hardware != null && StringUtils.isNotEmpty(hardware.getReadCommand())) {
                        // 解析读取命令数量
                        int commandCount = parseCommandCount(hardware.getReadCommand());
                        totalCommands += commandCount;

                        LOGGER.debug("设备[{}]硬件[{}]配置了{}条读取指令",
                                device.getName(), hardware.getName(), commandCount);
                    } else {
                        totalCommands += DEFAULT_COMMANDS_PER_DEVICE;
                    }
                } catch (Exception e) {
                    LOGGER.warn("获取设备[{}]硬件信息失败，使用默认指令数", device.getName(), e);
                    totalCommands += DEFAULT_COMMANDS_PER_DEVICE;
                }
            }

            // 计算超时时间
            // 公式：总指令数 × 单指令超时时间 × 安全系数
            long calculatedTimeout = (long) (totalCommands * SINGLE_COMMAND_TIMEOUT * SAFETY_FACTOR);

            // 限制在最小和最大值之间
            long finalTimeout = Math.max(MIN_TIMEOUT, Math.min(MAX_TIMEOUT, calculatedTimeout));

            LOGGER.debug("网关采集超时计算: 设备数={}, 总指令数={}, 计算超时={}秒, 最终超时={}秒",
                    deviceList.size(), totalCommands, calculatedTimeout, finalTimeout);

            return finalTimeout;

        } catch (Exception e) {
            LOGGER.error("计算动态超时时间失败，使用默认最小超时时间", e);
            return MIN_TIMEOUT;
        }
    }

    /**
     * 解析读取命令数量
     *
     * @param readCommand 读取命令JSON字符串，格式如：["cmd1", "cmd2"]
     * @return 命令数量
     */
    private int parseCommandCount(String readCommand) {
        final int DEFAULT_COMMANDS_PER_DEVICE = 2;

        if (StringUtils.isEmpty(readCommand)) {
            return DEFAULT_COMMANDS_PER_DEVICE;
        }

        try {
            // 移除方括号和引号，按逗号分割
            String cleaned = readCommand.replace("[", "").replace("]", "").replace("\"", "");
            String[] commands = cleaned.split(",");

            // 过滤空字符串
            int count = 0;
            for (String cmd : commands) {
                if (StringUtils.isNotEmpty(cmd.trim())) {
                    count++;
                }
            }

            return count > 0 ? count : DEFAULT_COMMANDS_PER_DEVICE;

        } catch (Exception e) {
            LOGGER.warn("解析读取命令失败: {}", readCommand, e);
            return DEFAULT_COMMANDS_PER_DEVICE;
        }
    }
    
    /**
     * 采集单个设备的数据（外部调用入口）
     * 使用 GatewayLockManager 统一管理锁，确保同一网关在同一时间只有一个采集任务在执行
     *
     * @param gateway 网关
     * @param device 设备
     * @return 采集到的设备数据列表
     */
    public List<BsDeviceData> collectDataFromDevice(BsGateway gateway, BsDevice device) {
        String gatewayId = gateway.getId();

        // 使用 GatewayLockManager 获取锁并执行采集
        List<BsDeviceData> result = gatewayLockManager.executeForCollection(gatewayId,
            () -> doCollectDataFromDevice(gateway, device));

        if (result == null) {
            LOGGER.warn(">>> 获取网关[{} ({})]锁超时，跳过设备[{}]采集",
                gateway.getName(), gateway.getCode(), device.getName());
            return Collections.emptyList();
        }

        // 采集成功后更新网关读取时间和状态（不更新心跳时间）
        if (result != null && !result.isEmpty()) {
            try {
                Date now = new Date();
                gatewayService.updateGatewayReadDateAndStatusOnly(gateway.getCode(), now, GatewayStatus.RUNNING);
                LOGGER.debug(">>> 设备[{}]采集完成，网关[{}]读取时间和状态已更新",
                    device.getName(), gateway.getCode());
            } catch (Exception e) {
                LOGGER.warn(">>> 更新网关[{}]读取时间和状态失败: {}",
                    gateway.getCode(), e.getMessage());
            }
        }

        return result;
    }

    /**
     * 执行实际的设备数据采集逻辑（已持有网关锁）
     * 内部方法，由 collectDataFromDevice 和 doCollectDataFromGateway 调用
     */
    private List<BsDeviceData> doCollectDataFromDevice(BsGateway gateway, BsDevice device) {
        // 开始硬件数据采集流程
        CollectionContext context = hardwareCollectionLogger.startCollection();

        try {
            // 从缓存获取设备对应的硬件
            BsHardware hardware = null;
            try {
                hardware = hardwareCache.get(device.getHardwareId());
            } catch (ExecutionException e) {
                LOGGER.error("从缓存获取硬件信息失败: hardwareId={}, error={}",
                        device.getHardwareId(), e.getMessage());
                hardwareCollectionLogger.logException("设备验证", "设备未关联硬件", null);
                return Collections.emptyList();
            }

            if (hardware == null) {
                hardwareCollectionLogger.logException("设备验证", "设备未关联硬件", null);
                return Collections.emptyList();
            }

            // 设置采集上下文
            context.setGateway(gateway);
            context.setDevice(device);
            context.setHardware(hardware);

            // 生成批次号
            String batchNo = DateUtils.parseDateToStr("yyyyMMddHHmmssSSS", DateUtils.getNowDate());

            // 解析读取命令
            List<String> commands = parseCommands(hardware);
            if (commands.isEmpty()) {
                hardwareCollectionLogger.logException("命令解析", "设备没有配置数据读取指令", null);
                return Collections.emptyList();
            }

            // 执行命令并解析响应
            List<BsDeviceData> deviceData = new ArrayList<>();
            boolean hasRealData = false;

            for (int index = 0; index < commands.size(); index++) {
                try {
                    String originalCommand = commands.get(index);
                    String command = formatCmdCode(device, originalCommand);

                    // 记录命令发送日志
                    hardwareCollectionLogger.logCommandSend(originalCommand, command);

                    String response = commandExecutor.sendCommandWithRetry(gateway, command);

                    // 记录响应接收日志
                    if (response != null) {
                        hardwareCollectionLogger.logResponseReceived(response);

                        List<BsDeviceData> parsedData = responseParser.parseResponse(
                                gateway, device, hardware, batchNo, command, response, index + 1, context);
                        if (parsedData != null && !parsedData.isEmpty()) {
                            deviceData.addAll(parsedData);
                            hasRealData = true;
                        }
                    } else {
                        hardwareCollectionLogger.logException("命令执行", "硬件无响应或响应为空", null);
                    }
                } catch (Exception e) {
                    hardwareCollectionLogger.logException("命令执行",
                        String.format("向网关[%s]设备[%s]发送命令[%s]执行失败: %s",
                            gateway.getName(), device.getName(), commands.get(index), e.getMessage()), e);
                }
            }

            // 如果没有获取到实际数据，且设备支持数据模拟，则生成模拟数据
            if (!hasRealData && deviceDataSimulationService.needsDataSimulation(device)) {
                List<BsDeviceData> simulatedData = deviceDataSimulationService.simulateCompressorData(device, batchNo);
                if (simulatedData != null && !simulatedData.isEmpty()) {
                    deviceData.addAll(simulatedData);
                    hardwareCollectionLogger.logDataSimulation(simulatedData.size());
                }
            }

            // 记录采集完成
            hardwareCollectionLogger.logCollectionCompleted();

            // 采集成功后刷新设备数据缓存并更新设备状态
            if (!deviceData.isEmpty()) {
                try {
                    deviceDataCacheManager.refreshCache(device.getId(), deviceData);
                    LOGGER.debug("设备[{}]数据缓存已刷新，数据条数: {}", device.getName(), deviceData.size());
                } catch (Exception e) {
                    LOGGER.warn("刷新设备[{}]数据缓存失败: {}", device.getName(), e.getMessage());
                }

                // 更新设备状态为运行，并记录最后数据时间
                try {
                    Date now = new Date();
                    deviceService.updateDeviceDataTimeAndStatusOnly(device.getCode(), now, DeviceStatus.RUNNING);
                    LOGGER.debug("设备[{}]状态已更新为运行，最后数据时间: {}", device.getName(), now);
                } catch (Exception e) {
                    LOGGER.warn("更新设备[{}]状态失败: {}", device.getName(), e.getMessage());
                }
            }

            return deviceData;
        } catch (Exception e) {
            hardwareCollectionLogger.logException("数据采集",
                String.format("采集设备[%s]数据异常: %s", device.getName(), e.getMessage()), e);
            return Collections.emptyList();
        } finally {
            // 结束采集流程并输出完整日志
            hardwareCollectionLogger.endCollection();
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
}