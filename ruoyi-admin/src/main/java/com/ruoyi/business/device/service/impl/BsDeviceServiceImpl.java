package com.ruoyi.business.device.service.impl;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.domain.BsHardwareProperty;
import com.ruoyi.business.device.domain.BsProductFit;
import com.ruoyi.business.device.domain.wrapper.DeviceMonitor;
import com.ruoyi.business.device.mapper.BsDeviceMapper;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.business.device.service.IBsHardwareService;
import com.ruoyi.business.device.service.IBsProductFitService;
import com.ruoyi.common.annotation.DataSource;
import com.ruoyi.common.enums.DataSourceType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StreamUtil;
import java.util.ArrayList;
import java.util.Map;

import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.constants.CommandConstant;
import com.ruoyi.iot.collector.DeviceDataCollector;
import com.ruoyi.iot.handler.NettyServerHandler;
import com.ruoyi.iot.util.GatewayStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.device.domain.BsDeviceAlarm;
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
        BsDevice device = bsDeviceMapper.selectBsDeviceById(id);
        Optional.ofNullable(device).ifPresent(obj -> obj.setParams(ImmutableMap.of("authorization", checkAuthorization(obj))));
        return bsDeviceMapper.selectBsDeviceById(id);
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
            device.setGatewayId(gatewayId);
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
        int rows = bsDeviceMapper.insertBsDevice(bsDevice);
        insertBsDeviceAlarm(bsDevice);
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
        bsDeviceMapper.deleteBsDeviceAlarmByDeviceId(bsDevice.getId());
        insertBsDeviceAlarm(bsDevice);
        return bsDeviceMapper.updateBsDevice(bsDevice);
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
        return bsDeviceMapper.deleteBsDeviceByIds(ids);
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
        return bsDeviceMapper.deleteBsDeviceById(id);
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
        BsGateway gateway = gatewayService.selectBsGatewayByDeviceId(deviceId);
        if (!GatewayStatus.RUNNING.equals(gateway.getGatewayStatus())) {
            throw new ServiceException("当前网关不在线");
        }
        return NettyServerHandler.sendCommandAndWait(gateway, command);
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
    public int releaseGateway(BsDevice device) {
        return bsDeviceMapper.releaseGateway(device.getId());
    }

    @Override
    public String toGrantAuthorization(Long userId, Long deviceId) {
        BsDevice device = selectBsDeviceById(deviceId);
        String authorizeUser = device.getAuthorizeUser();
        if (StringUtils.isEmpty(authorizeUser)) {
            authorizeUser = "";
        }
        Set<String> autorUserIds = Stream.of(authorizeUser.split(",")).collect(Collectors.toSet());
        autorUserIds.add(String.valueOf(userId));
        device.setAuthorizeUser(String.join(",", autorUserIds));
        bsDeviceMapper.updateBsDevice(device);
        return "success";
    }

    @Override
    public String cancelAuthorization(Long userId, Long deviceId) {
        BsDevice device = selectBsDeviceById(deviceId);
        String authorizeUser = device.getAuthorizeUser();
        if (StringUtils.isEmpty(authorizeUser)) {
            authorizeUser = "";
        }
        Set<String> autorUserIds = Stream.of(authorizeUser.split(",")).collect(Collectors.toSet());
        autorUserIds.remove(String.valueOf(userId));
        device.setAuthorizeUser(String.join(",", autorUserIds));
        bsDeviceMapper.updateBsDevice(device);
        return "success";
    }

    @Override
    public String sendDeviceCommand(Long deviceId, String command) {
        BsDevice device = selectBsDeviceById(deviceId);
        String formatCommand = deviceDataCollector.formatCmdCode(device, command);
        BsGateway gateway = gatewayService.selectBsGatewayById(device.getGatewayId());
        return NettyServerHandler.sendCommandAndWait(gateway, formatCommand);
    }

    @Override
    public List<BsProductFit> getDeviceParts(Long deviceId) {
        return productFitService.selectBsProductFitListByDeviceId(deviceId);
    }

    @Override
    public String sendPropertySetCommand(Long deviceId, Long propertyId, String value) {
        BsDevice device = selectBsDeviceById(deviceId);
        String cmdCode = device.getCmdCode();
        String commandStand = String.format("%02x", Integer.parseInt(cmdCode));
        if (StringUtils.isEmpty(commandStand)) {
            throw new ServiceException("设备站号为空");
        }
        String commandAddress = Optional.ofNullable(propertyId)
                .map(hardwareService::selectPropertyById)
                .map(BsHardwareProperty::getSettleAddress)
                .orElse("");
        if (StringUtils.isEmpty(commandAddress)) {
            throw new ServiceException("属性设置地址为空");
        }
        if (StringUtils.isEmpty(value)) {
            throw new ServiceException("设置值不能为空");
        }
        String commandValue = String.format("%04x", Integer.parseInt(value.trim()));
        String setCommand = String.format(CommandConstant.PROPERTY_SET_TEMPLATE, commandStand, commandAddress, commandValue);
        BsGateway gateway = gatewayService.selectBsGatewayById(device.getGatewayId());
        return NettyServerHandler.sendCommandAndWait(gateway, setCommand);
    }

    @Override
    public Map<String, Long> getDeviceStatus(List<Long> deviceIds, Long customerId, Long agentId) {
        return bsDeviceMapper.getDeviceStatus(deviceIds, customerId, agentId);
    }

    @Override
    public Map<String, Integer> getDeviceTypeDistributed(Long agentId) {
        List<Map<String, Object>> result = bsDeviceMapper.getDeviceTypeDistributed(agentId);
        Map<String, Integer> distributionMap = new HashMap<>();
        for (Map<String, Object> item : result) {
            String deviceType = (String) item.get("product_name");
            Integer count = ((Number) item.get("count")).intValue();
            distributionMap.put(deviceType, count);
        }
        distributionMap.remove(null);
        return distributionMap;
    }

    @Override
    public Map<String, Integer> getDeviceIndustryDistributed(Long agentId) {
        List<Map<String, Object>> result = bsDeviceMapper.getDeviceIndustryDistributed(agentId);

        Map<String, Integer> distributionMap = new HashMap<>();
        for (Map<String, Object> item : result) {
            String deviceType = (String) item.get("industry");
            Integer count = ((Number) item.get("count")).intValue();
            distributionMap.put(deviceType, count);
        }
        distributionMap.remove(null);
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

}
