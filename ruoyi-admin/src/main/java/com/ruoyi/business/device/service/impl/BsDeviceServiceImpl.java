package com.ruoyi.business.device.service.impl;

import com.alibaba.fastjson2.JSONArray;
import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.service.IBsAgentService;
import com.ruoyi.business.basic.service.IBsEndCustomerService;
import com.ruoyi.business.device.domain.*;
import com.ruoyi.business.device.domain.wrapper.DeviceMonitor;
import com.ruoyi.business.device.domain.wrapper.ProductWrapper;
import com.ruoyi.business.device.mapper.BsDeviceMapper;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.business.device.service.IBsHardwareService;
import com.ruoyi.business.device.service.IBsProductFitService;
import com.ruoyi.business.device.service.IBsProductPropertyService;
import com.ruoyi.business.device.service.IBsProductService;
import com.ruoyi.business.iot.service.AsyncRefreshRealTimeDataService;
import com.ruoyi.business.iot.service.RealTimeDataCacheService;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.iot.util.ModbusRtuUtils;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.utils.BelongUtil;
import com.ruoyi.utils.Belong;
import com.ruoyi.constants.BelongType;
import com.ruoyi.constants.SpecialUser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.constants.CommandConstant;
import com.ruoyi.iot.collector.DeviceDataCollector;
import com.ruoyi.iot.service.GatewayCommandService;
import com.ruoyi.iot.util.GatewayStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.device.mapper.BsDeviceMapper;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.service.IBsDeviceService;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 设备管理Service业务层处理
 *
 * @author hongru
 * @date 2025-06-21
 */
@DataSource(DataSourceType.MASTER)
@Service
public class BsDeviceServiceImpl implements IBsDeviceService {
    private static final Map<Long, List<BsDevice>> GATEWAY_DEVICE_CACHE = new HashMap<>();

    @Resource
    private BsDeviceMapper bsDeviceMapper;
    @Resource
    private IBsGatewayService gatewayService;
    @Resource
    private DeviceDataCollector deviceDataCollector;
    @Resource
    private IBsProductFitService productFitService;
    @Resource
    private IBsHardwareService hardwareService;
    @Resource
    private ISysUserService sysUserService;
    @Resource
    private BelongUtil belongUtil;
    @Resource
    private IBsProductPropertyService productPropertyService;
    @Resource
    private IBsEndCustomerService endCustomerService;
    @Resource
    private IBsAgentService agentService;
    @Resource
    private IBsProductService productService;
    @Resource
    private RealTimeDataCacheService realTimeDataCacheService;
    @Resource
    private AsyncRefreshRealTimeDataService asyncRefreshRealTimeDataService;
    @Resource
    private GatewayCommandService gatewayCommandService;

    @Override
    public boolean checkCodeExist(String code) {
        return bsDeviceMapper.selectBsDeviceByCode(code) != null;
    }

    public boolean checkAuthorization(BsDevice device) {
        Long userId;
        try {
            userId = SecurityUtils.getUserId();
        } catch (Exception e) {
            userId = null;
        }
        if (userId == null) {
            return false;
        }
        return Optional.ofNullable(device)
                .map(BsDevice::getAuthorizeUser)
                .map(author -> Arrays.stream(Optional.of(author).orElse("").split(",")).collect(Collectors.toSet()))
                .orElse(Collections.emptySet()).contains(String.valueOf(userId));
    }

    /**
     * 查询设备管理
     *
     * @param id 设备管理主键
     * @return 设备管理
     */
    @Override
    public BsDevice selectBsDeviceById(Long id) {
        return Optional.ofNullable(bsDeviceMapper.selectBsDeviceById(id))
                .map(device -> {
                    device.setParams(ImmutableMap.of("authorization", checkAuthorization(device)));

                    // 如果客户没有配置设备告警，则根据产品属性构造默认告警配置
                    if ((device.getBsDeviceAlarmList() == null || device.getBsDeviceAlarmList().isEmpty())
                            && device.getProductId() != null) {
                        List<BsDeviceAlarm> defaultAlarms = constructDefaultDeviceAlarms(device);
                        device.setBsDeviceAlarmList(defaultAlarms);
                    }

                    return device;
                })
                .orElse(null);
    }

    /**
     * 根据产品属性构造默认设备告警配置
     *
     * @param device 设备对象
     * @return 默认告警配置列表
     */
    private List<BsDeviceAlarm> constructDefaultDeviceAlarms(BsDevice device) {
        // 查询产品的所有属性
        BsProductProperty queryParam = new BsProductProperty();
        queryParam.setProductId(device.getProductId());
        queryParam.setAllowCustomerAlarm("1"); // 只查询允许客户配置告警的属性

        List<BsProductProperty> properties = productPropertyService.selectBsProductPropertyList(queryParam);

        // 构造默认告警配置
        return StreamUtil.of(properties)
                .map(property -> {
                    BsDeviceAlarm alarm = new BsDeviceAlarm();
                    alarm.setProductId(device.getProductId());
                    alarm.setProductPropertyId(property.getId());
                    alarm.setDeviceId(device.getId());
                    alarm.setCode(property.getCode());
                    alarm.setName(property.getName());
                    alarm.setUnit(property.getUnit());
                    alarm.setMax(property.getMax());
                    alarm.setMin(property.getMin());
                    alarm.setIcon(property.getIcon());
                    alarm.setGro(property.getGro());
                    alarm.setType(property.getType());
                    alarm.setAlarm1(property.getAlarm1());
                    alarm.setAlarm2(property.getAlarm2());
                    alarm.setAlarm3(property.getAlarm3());
                    alarm.setIsAlarm("0"); // 默认关闭
                    alarm.setDelFlag("0");
                    return alarm;
                })
                .collect(Collectors.toList());
    }

    /**
     * 查询设备管理列表
     *
     * @param bsDevice 设备管理
     * @return 设备管理
     */
    @Override
    public List<BsDevice> selectBsDeviceList(BsDevice bsDevice) {
        List<BsDevice> deviceList = Optional.ofNullable(bsDeviceMapper.selectBsDeviceList(bsDevice))
                .orElse(Collections.emptyList());
        deviceList.forEach(obj -> obj.setParams(ImmutableMap.of("authorization", checkAuthorization(obj))));
        return deviceList;
    }

    @Override
    public List<BsDevice> selectBsDeviceList(Long gatewayId) {
        List<BsDevice> deviceList = GATEWAY_DEVICE_CACHE.get(gatewayId);
        if (deviceList == null || deviceList.isEmpty()) {
            BsDevice device = new BsDevice();
            device.setGatewayId(String.valueOf(gatewayId));
            deviceList = selectBsDeviceList(device);
            if (deviceList != null && !deviceList.isEmpty()) {
                GATEWAY_DEVICE_CACHE.put(gatewayId, deviceList);
            }
        }
        return deviceList;
    }

    /**
     * 新增设备管理
     *
     * @param bsDevice 设备管理
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsDevice(BsDevice bsDevice) {
        if (checkCodeExist(bsDevice.getCode())) {
            throw new ServiceException("设备编码已存在");
        }
        // 根据硬件ID自动填充产品ID
        fillProductIdFromHardware(bsDevice);
        // 同步终端客户和代理商名称
        syncCustomerAndAgentNames(bsDevice);
        // 校验末端压力开关的租户唯一性
        validatePressureSwitchUniqueness(bsDevice, null);
        // 自动设置设备关联状态
        setDeviceRelatedStatus(bsDevice);
        // 自动填充销售人员信息
        autoFillSalesInfo(bsDevice);
        // 校验BT网关设备的子网关编码
        validateSubGatewayCode(bsDevice);
        int rows = bsDeviceMapper.insertBsDevice(bsDevice);
        insertBsDeviceAlarm(bsDevice);

        // 新增成功后清除设备缓存
        if (rows > 0) {
            realTimeDataCacheService.evictDevice(bsDevice.getId());
        }

        return rows;
    }

    @Transactional
    @Override
    public int insertBsDeviceBatch(List<BsDevice> bsDeviceList) {
        return StreamUtil.of(bsDeviceList)
                .mapToInt(this::insertBsDevice)
                .sum();
    }

    /**
     * 修改设备管理
     *
     * @param bsDevice 设备管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBsDevice(BsDevice bsDevice) {
        // 根据硬件ID自动填充产品ID
        fillProductIdFromHardware(bsDevice);
        // 同步终端客户和代理商名称
        syncCustomerAndAgentNames(bsDevice);
        // 校验末端压力开关的租户唯一性（编辑时排除自己）
        validatePressureSwitchUniqueness(bsDevice, bsDevice.getId());
        // 自动设置设备关联状态
        setDeviceRelatedStatus(bsDevice);
        // 校验BT网关设备的子网关编码
        validateSubGatewayCode(bsDevice);
        bsDeviceMapper.deleteBsDeviceAlarmByDeviceId(bsDevice.getId());
        insertBsDeviceAlarm(bsDevice);
        int rows = bsDeviceMapper.updateBsDevice(bsDevice);

        // 修改成功后清除设备缓存
        if (rows > 0) {
            realTimeDataCacheService.evictDevice(bsDevice.getId());
        }

        return rows;
    }

    @Transactional
    @Override
    public int updateBsDeviceBatch(List<BsDevice> bsDeviceList) {
        return StreamUtil.of(bsDeviceList)
                .mapToInt(this::updateBsDevice)
                .sum();
    }

    /**
     * 批量删除设备管理
     *
     * @param ids 需要删除的设备管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsDeviceByIds(Long[] ids) {
        bsDeviceMapper.deleteBsDeviceAlarmByDeviceIds(ids);
        int rows = bsDeviceMapper.deleteBsDeviceByIds(ids);

        // 删除成功后清除设备缓存
        if (rows > 0) {
            for (Long id : ids) {
                realTimeDataCacheService.evictDevice(id);
                asyncRefreshRealTimeDataService.evictCache(id);
            }
        }

        return rows;
    }

    /**
     * 删除设备管理信息
     *
     * @param id 设备管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsDeviceById(Long id) {
        bsDeviceMapper.deleteBsDeviceAlarmByDeviceId(id);
        int rows = bsDeviceMapper.deleteBsDeviceById(id);

        // 删除成功后清除设备缓存
        if (rows > 0) {
            realTimeDataCacheService.evictDevice(id);
            asyncRefreshRealTimeDataService.evictCache(id);
        }

        return rows;
    }

    /**
     * 新增设备告警信息
     *
     * @param bsDevice 设备管理对象
     */
    public void insertBsDeviceAlarm(BsDevice bsDevice) {
        List<BsDeviceAlarm> bsDeviceAlarmList = bsDevice.getBsDeviceAlarmList();
        Long id = bsDevice.getId();
        if (StringUtils.isNotNull(bsDeviceAlarmList)) {
            List<BsDeviceAlarm> list = new ArrayList<BsDeviceAlarm>();
            for (BsDeviceAlarm bsDeviceAlarm : bsDeviceAlarmList) {
                bsDeviceAlarm.setDeviceId(id);
                bsDeviceAlarm.setCreateBy(bsDevice.getCreateBy());
                bsDeviceAlarm.setCreateTime(bsDevice.getCreateTime());
                bsDeviceAlarm.setUpdateBy(bsDevice.getUpdateBy());
                bsDeviceAlarm.setUpdateTime(bsDevice.getUpdateTime());
                list.add(bsDeviceAlarm);
            }
            if (!list.isEmpty()) {
                bsDeviceMapper.batchBsDeviceAlarm(list);
            }
        }
    }

    @Override
    public String sendCommand(String id, String command) {
        long deviceId = Long.parseLong(id);
        BsDevice device = selectBsDeviceById(deviceId);
        BsGateway gateway = gatewayService.selectBsGatewayByDeviceId(deviceId);

        if (gateway == null || !GatewayStatus.RUNNING.equals(gateway.getGatewayStatus())) {
            throw new ServiceException("当前网关不在线或不存在");
        }

        // 如果是BT网关,添加子网关编码前缀
        String finalCommand = formatCommandForBtGateway(device, gateway, command);

        return gatewayCommandService.sendCommand(gateway, finalCommand);
    }

    @Override
    public List<DeviceMonitor> selectMonitorDeviceList(DeviceMonitor deviceMonitor) {
        if (StringUtils.isNotEmpty(deviceMonitor.getGatewayStatus())) {
            List<String> statusList = Arrays.stream(deviceMonitor.getGatewayStatus().split(",")).collect(Collectors.toList());
            if (!statusList.isEmpty()) {
                deviceMonitor.setStatusList(statusList);
            }
        }
        if (StringUtils.isNotEmpty(deviceMonitor.getProductIds())) {
            List<Long> productIds = Arrays.stream(deviceMonitor.getProductIds().split(",")).map(Long::parseLong).collect(Collectors.toList());
            if (!productIds.isEmpty()) {
                deviceMonitor.setProductIdList(productIds);
            }
        }
        return bsDeviceMapper.selectMonitorDeviceList(deviceMonitor);
    }

    @Override
    public List<DeviceMonitor> selectMonitorDeviceListWithAuth(DeviceMonitor deviceMonitor) {
        // 如果是超级管理员，直接查询所有设备（不需要权限控制）
        if (SecurityUtils.getDeptId() == SpecialUser.ADMIN_ID) {
            return selectMonitorDeviceList(deviceMonitor);
        }

        // 获取当前用户ID
        Long currentUserId;
        try {
            currentUserId = SecurityUtils.getUserId();
        } catch (Exception e) {
            return Collections.emptyList();
        }

        // 将当前用户ID传递给Mapper，在SQL层面进行权限控制
        // 权限逻辑：(归属范围 AND 授权判断) OR 销售人员判断
        deviceMonitor.getParams().put("currentUserId", currentUserId);

        return bsDeviceMapper.selectMonitorDeviceListWithAuth(deviceMonitor);
    }

    @Override
    public int releaseGateway(BsDevice device) {
        return bsDeviceMapper.releaseGateway(device.getId());
    }

    @Override
    public String toGrantAuthorization(Long userId, Long deviceId) {
        return Optional.ofNullable(selectBsDeviceById(deviceId))
                .map(device -> {
                    String authorizeUser = Optional.ofNullable(device.getAuthorizeUser()).orElse("");
                    Set<String> autorUserIds = Stream.of(authorizeUser.split(",")).collect(Collectors.toSet());
                    autorUserIds.add(String.valueOf(userId));
                    device.setAuthorizeUser(String.join(",", autorUserIds));
                    bsDeviceMapper.updateBsDevice(device);
                    return "success";
                })
                .orElseThrow(() -> new ServiceException("设备不存在"));
    }

    @Override
    public String cancelAuthorization(Long userId, Long deviceId) {
        return Optional.ofNullable(selectBsDeviceById(deviceId))
                .map(device -> {
                    String authorizeUser = Optional.ofNullable(device.getAuthorizeUser()).orElse("");
                    Set<String> autorUserIds = Stream.of(authorizeUser.split(",")).collect(Collectors.toSet());
                    autorUserIds.remove(String.valueOf(userId));
                    device.setAuthorizeUser(String.join(",", autorUserIds));
                    bsDeviceMapper.updateBsDevice(device);
                    return "success";
                })
                .orElseThrow(() -> new ServiceException("设备不存在"));
    }

    @Override
    public String sendDeviceCommand(Long deviceId, String command) {
        BsDevice device = Optional.ofNullable(selectBsDeviceById(deviceId))
                .orElseThrow(() -> new ServiceException("设备不存在"));

        BsGateway gateway = Optional.ofNullable(device.getGatewayId())
                .map(gatewayService::selectBsGatewayById)
                .orElseThrow(() -> new ServiceException("网关不存在或离线"));

        String formatCommand = deviceDataCollector.formatCmdCode(device, command);
        // 如果是BT网关,添加子网关编码前缀
        String finalCommand = formatCommandForBtGateway(device, gateway, formatCommand);

        return gatewayCommandService.sendCommand(gateway, finalCommand);
    }

    @Override
    public List<BsProductFit> getDeviceParts(Long deviceId) {
        return productFitService.selectBsProductFitListByDeviceId(deviceId);
    }

    @Override
    public String sendPropertySetCommand(Long deviceId, Long propertyId, String value) {
        // 1. 查询设备信息
        BsDevice device = Optional.ofNullable(selectBsDeviceById(deviceId))
                .orElseThrow(() -> new ServiceException("设备不存在"));

        // 2. 获取设备站号
        String cmdCode = Optional.ofNullable(device.getCmdCode())
                .orElseThrow(() -> new ServiceException("设备站号为空"));

        String commandStand = String.format("%02x", Integer.parseInt(cmdCode));

        // 3. 通过设备ID和产品属性ID直接查询硬件属性，获取设置地址
        BsHardware hardware = hardwareService.selectBsHardwareById(device.getHardwareId());
        String readCommand = hardware.getReadCommand();
        if (StringUtils.isEmpty(readCommand)) {
            throw new ServiceException("设备读取命令不能为空");
        }
        List<String> commands;
        try {
            commands = JSONArray.parseArray(readCommand).stream().map(String::valueOf).toList();
        } catch (Exception e) {
            throw new ServiceException("设备读取命令格式错误:" + readCommand);
        }
        BsHardwareProperty hardwareProperty = hardwareService.selectPropertyByDeviceIdAndProductPropertyId(deviceId, propertyId);
        if (hardwareProperty == null) {
            throw new ServiceException("设备属性不存在");
        }
        Long serialNumber = hardwareProperty.getSerialNumber();
        String commandReadStart = commands.get(serialNumber.intValue()).substring(4, 8);
        int readStart = Integer.parseInt(commandReadStart, 16);
        Long readLocation = Optional.ofNullable(hardwareService.selectPropertyByDeviceIdAndProductPropertyId(deviceId, propertyId))
                .map(BsHardwareProperty::getReadLocation)
                .orElseThrow(() -> new ServiceException("硬件属性参数读取地址不能为空"));
        long settleAddress = (readLocation - 6) / 4 + readStart;
        String commandAddress = String.format("%04x", settleAddress);
        // 4. 格式化设置值
        String commandValue = Optional.ofNullable(value)
                .map(String::trim)
                .filter(StringUtils::isNotEmpty)
                .map(v -> String.format("%04x", Integer.parseInt(v)))
                .orElseThrow(() -> new ServiceException("设置值不能为空"));

        // 5. 构建设置命令
        String setCommand = String.format(CommandConstant.PROPERTY_SET_TEMPLATE, commandStand, commandAddress, commandValue);

        // 6. 从缓存获取网关信息并发送命令
        BsGateway gateway = Optional.ofNullable(device.getGatewayId())
                .map(realTimeDataCacheService::getGateway)
                .orElseThrow(() -> new ServiceException("网关不存在"));

        // 检查网关状态
        if (!"运行".equals(gateway.getGatewayStatus())) {
            throw new ServiceException("网关离线，无法发送命令");
        }

        return gatewayCommandService.sendCommand(gateway, setCommand);
    }

    @Override
    public Map<String, Long> getDeviceStatus(List<Long> deviceIds, Long customerId, Long agentId) {
        return bsDeviceMapper.getDeviceStatus(deviceIds, customerId, agentId);
    }

    @Override
    public Map<String, Object> getDeviceStatusByProductType(List<Long> deviceIds, Long customerId, Long agentId) {
        // 查询当前用户归属下的所有设备
        BsDevice deviceQuery = new BsDevice();
        deviceQuery.setCustomerId(customerId);
        deviceQuery.setAgentId(agentId);
        List<BsDevice> devices = selectBsDeviceList(deviceQuery);

        // 初始化统计计数器
        Map<String, Long> stats = new HashMap<>();
        stats.put("dryer_running", 0L);
        stats.put("dryer_shutdown", 0L);
        stats.put("dryer_offline", 0L);
        stats.put("dryer_maintain", 0L);
        stats.put("dryer_fault", 0L);
        stats.put("compressor_running", 0L);
        stats.put("compressor_shutdown", 0L);
        stats.put("compressor_offline", 0L);
        stats.put("compressor_maintain", 0L);
        stats.put("compressor_fault", 0L);

        // 遍历设备进行统计
        for (BsDevice device : devices) {
            // 获取产品类型
            String productType = getProductType(device);
            if (productType == null) {
                continue;
            }

            // 获取设备状态
            String deviceStatus = getDeviceStatus(device);

            // 根据产品类型和设备状态进行统计
            String key = productType + "_" + deviceStatus;
            stats.put(key, stats.getOrDefault(key, 0L) + 1);
        }

        return new HashMap<>(stats);
    }

    /**
     * 获取产品类型（空压机/干燥机）
     */
    private String getProductType(BsDevice device) {
        if (device.getHardwareId() == null) {
            return null;
        }

        // 从缓存获取硬件信息
        BsHardware hardware = realTimeDataCacheService.getHardware(device.getHardwareId());
        if (hardware == null || hardware.getProductId() == null) {
            return null;
        }

        // 从缓存获取产品信息
        BsProduct product = realTimeDataCacheService.getProduct(hardware.getProductId());
        if (product == null || product.getFlag() == null) {
            return null;
        }

        // 返回产品类型的英文标识
        if ("空压机".equals(product.getFlag())) {
            return "compressor";
        } else if ("干燥机".equals(product.getFlag())) {
            return "dryer";
        }

        return null;
    }

    /**
     * 获取设备状态（运行/停机/离线/维护/故障）
     * 优先级：停机 > 维护 > 网关状态
     */
    private String getDeviceStatus(BsDevice device) {
        // 1. 检查是否停机
        if ("1".equals(device.getIsFix())) {
            return "shutdown";
        }

        // 2. 检查是否维护
        if ("1".equals(device.getIsMaintain())) {
            return "maintain";
        }

        // 3. 从缓存获取网关状态
        if (device.getGatewayId() == null) {
            return "offline";
        }

        BsGateway gateway = realTimeDataCacheService.getGateway(device.getGatewayId());
        if (gateway == null || gateway.getGatewayStatus() == null) {
            return "offline";
        }

        // 4. 根据网关状态返回设备状态
        String gatewayStatus = gateway.getGatewayStatus();
        switch (gatewayStatus) {
            case "运行":
                return "running";
            case "离线":
                return "offline";
            case "故障":
                return "fault";
            default:
                return "offline";
        }
    }

    @Override
    public String getDeviceCurrentStatus(Long deviceId) {
        if (deviceId == null) {
            return "未知";
        }

        // 1. 查询设备信息
        BsDevice device = selectBsDeviceById(deviceId);
        if (device == null) {
            return "未知";
        }

        // 2. 优先判断设备自身状态
        // 停机状态（维修中）
        if ("1".equals(device.getIsFix())) {
            return "停机";
        }

        // 维护状态（保养中）
        if ("1".equals(device.getIsMaintain())) {
            return "维护";
        }

        // 3. 根据网关状态判断
        if (device.getGatewayId() != null) {
            BsGateway gateway = gatewayService.selectBsGatewayById(device.getGatewayId());
            if (gateway != null && StringUtils.isNotEmpty(gateway.getGatewayStatus())) {
                // 网关状态：运行/离线/故障
                return gateway.getGatewayStatus();
            }
        }

        // 4. 默认返回离线
        return "离线";
    }

    @Override
    public Map<String, Integer> getDeviceTypeDistributed(Long agentId) {
        List<Map<String, Object>> result = bsDeviceMapper.getDeviceTypeDistributed(agentId);
        Map<String, Integer> distributionMap = new HashMap<>();
        
        Optional.ofNullable(result)
                .orElse(Collections.emptyList())
                .forEach(item -> {
                    String deviceType = (String) item.get("product_name");
                    Integer count = Optional.ofNullable(item.get("count"))
                            .filter(Number.class::isInstance)
                            .map(Number.class::cast)
                            .map(Number::intValue)
                            .orElse(0);
                    
                    if (StringUtils.isNotEmpty(deviceType)) {
                        distributionMap.put(deviceType, count);
                    }
                });
        
        return distributionMap;
    }

    @Override
    public Map<String, Integer> getDeviceIndustryDistributed(Long agentId) {
        List<Map<String, Object>> result = bsDeviceMapper.getDeviceIndustryDistributed(agentId);
        Map<String, Integer> distributionMap = new HashMap<>();
        
        Optional.ofNullable(result)
                .orElse(Collections.emptyList())
                .forEach(item -> {
                    String deviceType = (String) item.get("industry");
                    Integer count = Optional.ofNullable(item.get("count"))
                            .filter(Number.class::isInstance)
                            .map(Number.class::cast)
                            .map(Number::intValue)
                            .orElse(0);
                    
                    if (StringUtils.isNotEmpty(deviceType)) {
                        distributionMap.put(deviceType, count);
                    }
                });
        
        return distributionMap;
    }

    @Override
    public Integer countGateWayDevice(String gatewayId) {
        return bsDeviceMapper.countGateWayDevice(gatewayId);
    }

    @Override
    public List<Long> getBelongDeviceIds(BsDevice deviceQuery) {
        return bsDeviceMapper.getBelongDeviceIds(deviceQuery);
    }

    @Override
    public List<Long> getBelongBIDeviceIds(Long agentId) {
        return bsDeviceMapper.getBelongBIDeviceIds(agentId);
    }

    @Override
    public int updateDeviceBelongByGatewayId(String gatewayId, Long customerId, String customerName,
                                           Long agentId, String agentName, Long projectId, String projectName,
                                           String updateBy, Date updateTime) {
        return bsDeviceMapper.updateDeviceBelongByGatewayId(gatewayId, customerId, customerName,
                                                           agentId, agentName, projectId, projectName,
                                                           updateBy, updateTime);
    }

    @Override
    public List<BsProductAlarm> getFaultList(Long deviceId) {
        return bsDeviceMapper.getFaultList(deviceId);
    }

    /**
     * 自动设置设备关联状态
     * 当设备有关联电表或干燥机时，自动将 is_device_related 设置为 1
     *
     * @param bsDevice 设备对象
     */
    private void setDeviceRelatedStatus(BsDevice bsDevice) {
        if (bsDevice == null) {
            return;
        }

        // 检查是否有关联设备
        boolean hasRelatedDevice = (bsDevice.getRelatedMeterId() != null) ||
                                  (bsDevice.getRelatedDryerId() != null) ||
                                  (StringUtils.isNotEmpty(bsDevice.getRelatedMeterCode())) ||
                                  (StringUtils.isNotEmpty(bsDevice.getRelatedDryerCode()));

        // 自动设置关联状态
        bsDevice.setIsDeviceRelated(hasRelatedDevice ? "1" : "0");

        // 如果没有关联设备，清空系数字段
        if (!hasRelatedDevice) {
            bsDevice.setWorkPressureCoefficient(null);
            bsDevice.setInletTempCoefficient(null);
            bsDevice.setOilTempCoefficient(null);
        } else {
            // 如果有关联设备但系数为空，设置默认值
            if (bsDevice.getWorkPressureCoefficient() == null) {
                bsDevice.setWorkPressureCoefficient(new java.math.BigDecimal("1.0000"));
            }
            if (bsDevice.getInletTempCoefficient() == null) {
                bsDevice.setInletTempCoefficient(new java.math.BigDecimal("1.0000"));
            }
            if (bsDevice.getOilTempCoefficient() == null) {
                bsDevice.setOilTempCoefficient(new java.math.BigDecimal("1.0000"));
            }
        }
    }

    @Override
    public List<SysUser> getEmployeeList() {
        // 获取当前用户的归属信息
        Belong belong = belongUtil.getBelong();

        SysUser userQuery = new SysUser();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            userQuery.setDeptId(belong.getEndCustomer().getDeptId());
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            userQuery.setDeptId(belong.getAgent().getDeptId());
        }
        // 系统用户：不设置 deptId，查询所有用户

        return sysUserService.selectUserList(userQuery);
    }

    @Override
    public List<SysUser> getEmployeeListByDept(Long deptId) {
        // 直接通过Mapper查询，避免数据权限过滤
        return bsDeviceMapper.selectUserListByDeptId(deptId);
    }

    @Override
    public List<SysUser> getEmployeeListByCustomer(Long customerId) {
        // 根据客户ID获取部门ID，然后查询员工列表
        Long deptId = bsDeviceMapper.selectDeptIdByCustomerId(customerId);
        if (deptId != null) {
            return bsDeviceMapper.selectUserListByDeptId(deptId);
        }
        return Collections.emptyList();
    }

    @Override
    public List<SysUser> getDeviceAuthorizedUsers(Long deviceId) {
        BsDevice device = selectBsDeviceById(deviceId);
        if (device == null || StringUtils.isEmpty(device.getAuthorizeUser())) {
            return Collections.emptyList();
        }

        String[] userIds = device.getAuthorizeUser().split(",");
        List<SysUser> authorizedUsers = new ArrayList<>();

        for (String userIdStr : userIds) {
            if (StringUtils.isNotEmpty(userIdStr.trim())) {
                try {
                    Long userId = Long.valueOf(userIdStr.trim());
                    SysUser user = sysUserService.selectUserById(userId);
                    if (user != null) {
                        authorizedUsers.add(user);
                    }
                } catch (NumberFormatException e) {
                    // 忽略无效的用户ID
                }
            }
        }

        return authorizedUsers;
    }

    @Override
    public String batchGrantAuthorization(Long userId, List<Long> deviceIds) {
        if (deviceIds == null || deviceIds.isEmpty()) {
            return "设备列表不能为空";
        }

        int successCount = 0;
        for (Long deviceId : deviceIds) {
            try {
                toGrantAuthorization(userId, deviceId);
                successCount++;
            } catch (Exception e) {
                // 记录错误但继续处理其他设备
                System.err.println("设备授权失败，设备ID: " + deviceId + ", 错误: " + e.getMessage());
            }
        }

        return String.format("批量授权完成，成功: %d, 总数: %d", successCount, deviceIds.size());
    }

    @Override
    public String batchCancelAuthorization(Long userId, List<Long> deviceIds) {
        if (deviceIds == null || deviceIds.isEmpty()) {
            return "设备列表不能为空";
        }

        int successCount = 0;
        for (Long deviceId : deviceIds) {
            try {
                cancelAuthorization(userId, deviceId);
                successCount++;
            } catch (Exception e) {
                // 记录错误但继续处理其他设备
                System.err.println("取消设备授权失败，设备ID: " + deviceId + ", 错误: " + e.getMessage());
            }
        }

        return String.format("批量取消授权完成，成功: %d, 总数: %d", successCount, deviceIds.size());
    }

    /**
     * 同步终端客户和代理商名称
     * 根据customerId和agentId自动获取对应的名称并设置到设备对象中
     *
     * @param bsDevice 设备对象
     */
    private void syncCustomerAndAgentNames(BsDevice bsDevice) {
        // 同步终端客户名称
        if (bsDevice.getCustomerId() != null) {
            BsEndCustomer endCustomer = endCustomerService.selectBsEndCustomerById(bsDevice.getCustomerId());
            if (endCustomer != null) {
                bsDevice.setCustomerName(endCustomer.getName());
            }
        }

        // 同步代理商名称
        if (bsDevice.getAgentId() != null) {
            BsAgent agent = agentService.selectBsAgentById(bsDevice.getAgentId());
            if (agent != null) {
                bsDevice.setAgentName(agent.getName());
            }
        }
    }

    /**
     * 校验末端压力开关的租户唯一性
     * 注意: 排气压力开关已取消唯一性限制,允许同一租户下多个设备开启
     *
     * @param bsDevice 设备对象
     * @param excludeDeviceId 排除的设备ID（编辑时排除自己，新增时传null）
     */
    private void validatePressureSwitchUniqueness(BsDevice bsDevice, Long excludeDeviceId) {
        // 如果客户ID为空，无法校验租户唯一性
        if (bsDevice.getCustomerId() == null) {
            return;
        }

        // 排气压力开关已取消唯一性限制,允许同一租户下多个设备开启
        // 不再校验排气压力开关

        // 校验末端压力开关
        if ("1".equals(bsDevice.getIsTerminalPressure())) {
            List<BsDevice> existingDevices = bsDeviceMapper.selectTerminalPressureDevices(
                    bsDevice.getCustomerId(), excludeDeviceId);
            if (!existingDevices.isEmpty()) {
                BsDevice existingDevice = existingDevices.get(0);
                throw new ServiceException(String.format(
                        "该租户下已有设备【%s】开启了末端压力开关，一个租户只能有一个设备开启末端压力",
                        existingDevice.getName()));
            }
        }
    }

    /**
     * 校验BT网关设备的子网关编码
     * BT网关下的设备必须配置子网关编码
     *
     * @param bsDevice 设备对象
     */
    private void validateSubGatewayCode(BsDevice bsDevice) {
        // 如果网关ID为空，无需校验
        if (bsDevice.getGatewayId() == null) {
            return;
        }

        // 查询网关信息
        BsGateway gateway = gatewayService.selectBsGatewayById(bsDevice.getGatewayId());
        if (gateway == null) {
            return;
        }

        // 判断是否为BT网关（网关编号以"BT"开头）
        if (gateway.getCode() != null && gateway.getCode().startsWith("BT")) {
            // BT网关下的设备必须配置子网关编码
            if (StringUtils.isEmpty(bsDevice.getSubGatewayCode())) {
                throw new ServiceException("大网关设备必须配置子网关编码");
            }
        }
    }

    /**
     * 为BT网关格式化指令
     * 如果是BT网关,在指令前添加子网关编码前缀: {子网关编码}|{指令}
     *
     * @param device 设备对象
     * @param gateway 网关对象
     * @param command 原始指令
     * @return 格式化后的指令
     */
    private String formatCommandForBtGateway(BsDevice device, BsGateway gateway, String command) {
        // 如果网关或设备为空,直接返回原始指令
        if (gateway == null || device == null) {
            return command;
        }

        // 判断是否为BT网关（网关编号以"BT"开头）
        if (gateway.getCode() != null && gateway.getCode().startsWith("BT")) {
            // BT网关必须有子网关编码
            if (StringUtils.isEmpty(device.getSubGatewayCode())) {
                throw new ServiceException("大网关设备必须配置子网关编码");
            }
            // 添加子网关编码前缀
            return device.getSubGatewayCode() + "|" + command;
        }

        // 普通网关,返回原始指令
        return command;
    }

    /**
     * 根据设备ID集合批量查询设备
     *
     * @param deviceIds 设备ID集合
     * @return 设备列表
     */
    @Override
    public List<BsDevice> selectBsDeviceByIds(List<Long> deviceIds) {
        if (deviceIds == null || deviceIds.isEmpty()) {
            return new ArrayList<>();
        }
        return bsDeviceMapper.selectBsDeviceByIds(deviceIds);
    }

    /**
     * 根据设备ID获取对应的产品信息
     *
     * @param deviceId 设备ID
     * @return 产品信息(包含产品属性、型号、配件、告警等完整信息)
     */
    @Override
    public ProductWrapper getProductByDeviceId(Long deviceId) {
        // 1. 查询设备信息
        BsDevice device = selectBsDeviceById(deviceId);
        if (device == null) {
            throw new ServiceException("设备不存在");
        }

        // 2. 获取设备的产品ID
        Long productId = device.getProductId();
        if (productId == null) {
            throw new ServiceException("设备未关联产品");
        }

        // 3. 查询产品信息(包含产品属性、型号、配件、告警等完整信息)
        return productService.selectBsProductById(productId);
    }

    /**
     * 根据硬件ID自动填充产品ID
     * 如果设备有硬件ID,则从硬件信息中获取产品ID并填充到设备中
     *
     * @param bsDevice 设备对象
     */
    private void fillProductIdFromHardware(BsDevice bsDevice) {
        if (bsDevice == null || bsDevice.getHardwareId() == null) {
            return;
        }

        // 查询硬件信息
        BsHardware hardware = hardwareService.selectBsHardwareById(bsDevice.getHardwareId());
        if (hardware != null && hardware.getProductId() != null) {
            // 自动填充产品ID和产品名称
            bsDevice.setProductId(hardware.getProductId());
            bsDevice.setProductName(hardware.getProductName());
        }
    }

    /**
     * 自动填充设备的销售人员信息
     * 优先级：终端客户 > 渠道伙伴
     *
     * @param bsDevice 设备对象
     */
    private void autoFillSalesInfo(BsDevice bsDevice) {
        // 如果已经有销售人员信息，不自动填充
        if (bsDevice.getSalesId() != null) {
            return;
        }

        // 优先从终端客户获取
        if (bsDevice.getCustomerId() != null) {
            BsEndCustomer customer = endCustomerService.selectBsEndCustomerById(bsDevice.getCustomerId());
            if (customer != null && customer.getSalesId() != null) {
                bsDevice.setSalesId(customer.getSalesId());
                bsDevice.setSalesName(customer.getSalesName());
                return;
            }
        }

        // 其次从渠道伙伴获取
        if (bsDevice.getAgentId() != null) {
            BsAgent agent = agentService.selectBsAgentById(bsDevice.getAgentId());
            if (agent != null && agent.getSalesId() != null) {
                bsDevice.setSalesId(agent.getSalesId());
                bsDevice.setSalesName(agent.getSalesName());
            }
        }
    }

    /**
     * 根据网关编码查询设备列表
     *
     * @param gatewayCode 网关编码
     * @return 设备列表
     */
    @Override
    public List<DeviceMonitor> selectDeviceListByGatewayCode(String gatewayCode) {
        return bsDeviceMapper.selectDeviceListByGatewayCode(gatewayCode);
    }

    /**
     * 根据产品标识和归属条件查询设备ID列表
     *
     * @param productFlag 产品标识（如：干燥机、空压机）
     * @param customerId 客户ID（可选）
     * @param agentId 渠道伙伴ID（可选）
     * @return 设备ID列表
     */
    @Override
    public List<Long> selectDeviceIdsByProductFlag(String productFlag, Long customerId, Long agentId) {
        return bsDeviceMapper.selectDeviceIdsByProductFlag(productFlag, customerId, agentId);
    }

    /**
     * 更新设备数据时间和状态（采集成功时调用）
     *
     * @param deviceCode 设备编码
     * @param lastDataTime 最后数据时间
     * @param deviceStatus 设备状态
     * @return 更新结果
     */
    @Override
    public int updateDeviceDataTimeAndStatusOnly(String deviceCode, Date lastDataTime, String deviceStatus) {
        return bsDeviceMapper.updateDeviceDataTimeAndStatusOnly(deviceCode, lastDataTime, deviceStatus);
    }

    /**
     * 批量更新超时设备为离线状态
     *
     * @param timeoutSeconds 超时秒数
     * @return 更新的记录数
     */
    @Override
    public int updateOfflineDevicesByTimeout(int timeoutSeconds) {
        return bsDeviceMapper.updateOfflineDevicesByTimeout(timeoutSeconds);
    }

    /**
     * 查询超时设备数量
     *
     * @param timeoutSeconds 超时秒数
     * @return 超时设备数量
     */
    @Override
    public int countTimeoutDevices(int timeoutSeconds) {
        return bsDeviceMapper.countTimeoutDevices(timeoutSeconds);
    }

}
