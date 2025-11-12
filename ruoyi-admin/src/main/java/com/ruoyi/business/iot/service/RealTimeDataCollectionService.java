package com.ruoyi.business.iot.service;

import com.google.common.collect.ImmutableList;
import com.ruoyi.business.device.domain.*;
import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.business.device.service.IBsProductService;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.iot.collector.DeviceDataCollector;
import com.ruoyi.iot.util.GatewayStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collectors;

/**
 * 实时数据采集服务
 * 专门用于实时数据查询接口，不存储数据到TDengine
 *
 * @author system
 * @date 2025-01-18
 */
@Service
public class RealTimeDataCollectionService {
    private static final Logger log = LoggerFactory.getLogger(RealTimeDataCollectionService.class);

    @Resource
    private RealTimeDataCacheService cacheService;

    @Resource
    private DeviceDataCollector deviceDataCollector;

    @Resource
    private IBsDeviceService deviceService;

    @Resource
    private IBsProductService productService;

    @Resource
    private IBsGatewayService gatewayService;



    /**
     * 实时采集设备数据并返回格式化结果
     *
     * @param deviceId 设备ID
     * @return 格式化的属性历史数据列表
     */
    public List<PropertyHistory> collectRealTimeData(Long deviceId) {
        if (deviceId == null) {
            log.warn("设备ID为空，无法采集实时数据");
            return Collections.emptyList();
        }

        try {
            // 1. 获取设备信息（带缓存）
            BsDevice device = cacheService.getDevice(deviceId);
            if (device == null) {
                log.warn("设备不存在: {}", deviceId);
                return Collections.emptyList();
            }

            // 2. 获取网关信息（带缓存）
            BsGateway gateway = cacheService.getGateway(device.getGatewayId());
            if (gateway == null) {
                log.warn("设备关联的网关不存在: deviceId={}, gatewayId={}", deviceId, device.getGatewayId());
                return Collections.emptyList();
            }

            // 3. 获取硬件信息（带缓存）
            BsHardware hardware = cacheService.getHardware(device.getHardwareId());
            if (hardware == null) {
                log.warn("设备关联的硬件不存在: deviceId={}, hardwareId={}", deviceId, device.getHardwareId());
                return Collections.emptyList();
            }

            // 4. 检查硬件属性列表
            List<BsHardwareProperty> propertyList = hardware.getBsHardwarePropertyList();
            if (propertyList == null || propertyList.isEmpty()) {
                log.warn("硬件没有配置属性: hardwareId={}", hardware.getId());
                return Collections.emptyList();
            }

            // 5. 实时采集设备数据
            log.info("开始实时采集设备数据: deviceId={}, deviceName={}", deviceId, device.getName());
            List<BsDeviceData> freshData = null;

            try {
                freshData = deviceDataCollector.collectDataFromDevice(gateway, device);
            } catch (Exception e) {
                // 捕获采集过程中的异常（包括超时异常）
                log.error("采集设备数据异常: deviceId={}, deviceName={}, error={}",
                    deviceId, device.getName(), e.getMessage());

                // 检查是否是超时异常
                if (e.getMessage() != null && e.getMessage().contains("终端响应超时")) {
                    // 将网关状态设置为故障
                    handleGatewayTimeout(gateway);
                    // 向上抛出异常，让接口返回错误信息
                    throw new ServiceException("硬件设备响应超时");
                }

                // 其他异常也抛出
                throw new ServiceException("设备数据采集失败: " + e.getMessage());
            }

            if (freshData == null || freshData.isEmpty()) {
                log.warn("未采集到设备数据: deviceId={}, deviceName={}", deviceId, device.getName());

                // 将网关状态设置为故障
                handleGatewayTimeout(gateway);

                // 抛出异常，让接口返回错误信息
                throw new ServiceException("硬件设备响应超时");
            } else {
                cacheService.cacheDeviceData(device, freshData);
            }

            log.info("成功采集到设备数据: deviceId={}, dataCount={}", deviceId, freshData.size());

            // 6. 构建主设备返回结果
            List<PropertyHistory> deviceData = buildPropertyHistoryList(hardware, propertyList, freshData);

            // 7. 检查是否有关联电表，如果有则同时采集电表数据并合并
            // 注意：关联设备数据读取只对'空压机'设备生效
            if (isCompressorDevice(device) && hasRelatedMeter(device)) {
                BsDevice meterDevice = findRelatedMeterDevice(device);

                if (meterDevice != null) {
                    // 检查主设备和电表是否在同一网关
                    boolean sameGateway = device.getGatewayId().equals(meterDevice.getGatewayId());

                    List<PropertyHistory> meterData = null;

                    if (!sameGateway) {
                        // 不同网关，异步采集（并行）
                        log.info("主设备和电表在不同网关，异步采集: deviceId={}, deviceGateway={}, meterId={}, meterGateway={}",
                            device.getId(), device.getGatewayId(), meterDevice.getId(), meterDevice.getGatewayId());

                        try {
                            // 使用CompletableFuture异步采集电表数据
                            CompletableFuture<List<PropertyHistory>> meterFuture =
                                CompletableFuture.supplyAsync(() -> collectRelatedMeterData(device));

                            // 等待电表数据采集完成，最多等待8秒
                            meterData = meterFuture.get(8, TimeUnit.SECONDS);

                            if (meterData != null && !meterData.isEmpty()) {
                                log.info("异步采集电表数据成功: deviceId={}, meterId={}, meterDataCount={}",
                                    device.getId(), meterDevice.getId(), meterData.size());
                            } else {
                                log.warn("异步采集电表数据为空: deviceId={}, meterId={}",
                                    device.getId(), meterDevice.getId());
                            }
                        } catch (TimeoutException e) {
                            log.warn("异步采集电表数据超时: deviceId={}, meterId={}, timeout=8s",
                                device.getId(), meterDevice.getId());
                        } catch (Exception e) {
                            log.error("异步采集电表数据异常: deviceId={}, meterId={}",
                                device.getId(), meterDevice.getId(), e);
                        }
                    } else {
                        // 同一网关，串行采集（保持现有逻辑，避免并发发送命令）
                        log.info("主设备和电表在同一网关，串行采集: deviceId={}, meterId={}, gatewayId={}",
                            device.getId(), meterDevice.getId(), device.getGatewayId());

                        meterData = collectRelatedMeterData(device);

                        if (meterData != null && !meterData.isEmpty()) {
                            log.info("串行采集电表数据成功: deviceId={}, meterId={}, meterDataCount={}",
                                device.getId(), meterDevice.getId(), meterData.size());
                        } else {
                            log.warn("串行采集电表数据为空: deviceId={}, meterId={}",
                                device.getId(), meterDevice.getId());
                        }
                    }

                    // 合并主设备数据和电表数据
                    if (meterData != null && !meterData.isEmpty()) {
                        List<PropertyHistory> combinedData = new ArrayList<>(deviceData);
                        combinedData.addAll(meterData);
                        log.info("合并设备和关联电表数据: deviceId={}, 主设备数据条数={}, 电表数据条数={}",
                                 deviceId, deviceData.size(), meterData.size());
                        return combinedData;
                    }
                }
            }

            return deviceData;

        } catch (ServiceException e) {
            // ServiceException 直接抛出，让上层处理
            log.error("实时采集设备数据失败: deviceId={}", deviceId, e);
            throw e;
        } catch (Exception e) {
            // 其他异常记录日志并返回空集合
            log.error("实时采集设备数据失败: deviceId={}", deviceId, e);
            return Collections.emptyList();
        }
    }

    /**
     * 构建属性历史数据列表
     *
     * @param hardware       硬件信息
     * @param propertyList   属性列表
     * @param deviceDataList 采集到的设备数据
     * @return 属性历史数据列表
     */
    private List<PropertyHistory> buildPropertyHistoryList(BsHardware hardware,
                                                           List<BsHardwareProperty> propertyList,
                                                           List<BsDeviceData> deviceDataList) {
        try {
            // 1. 批量获取产品属性配置（带缓存）
            List<String> propertyCodes = propertyList.stream()
                    .map(BsHardwareProperty::getCode)
                    .collect(Collectors.toList());

            Map<String, BsProductProperty> productConfigMap = cacheService.getProductPropertyConfig(
                    hardware.getProductId(), propertyCodes);

            // 2. 将采集到的数据按属性ID分组
            Map<Long, BsDeviceData> dataMap = deviceDataList.stream()
                    .collect(Collectors.toMap(
                            BsDeviceData::getPropertyId,
                            data -> data,
                            (existing, replacement) -> replacement // 如果有重复，使用最新的
                    ));

            // 3. 构建PropertyHistory列表
            Date currentTime = new Date();
            return propertyList.stream()
                    .map(hardwareProperty -> {
                        PropertyHistory propertyHistory = new PropertyHistory(hardwareProperty);

                        // 设置产品属性配置
                        BsProductProperty config = productConfigMap.get(hardwareProperty.getCode());
                        propertyHistory.setConfig(config);

                        // 设置采集到的数据
                        BsDeviceData deviceData = dataMap.get(hardwareProperty.getId());
                        if (deviceData != null) {
                            propertyHistory.setLoadDate(deviceData.getLoadDate());
                            propertyHistory.setHistory(ImmutableList.of(deviceData));
                        } else {
                            // 没有采集到该属性的数据，设置当前时间但没有历史数据
                            propertyHistory.setLoadDate(currentTime);
                            propertyHistory.setHistory(Collections.emptyList());
                        }

                        return propertyHistory;
                    })
                    .collect(Collectors.toList());

        } catch (Exception e) {
            log.error("构建属性历史数据列表失败", e);
            return Collections.emptyList();
        }
    }


    /**
     * 从原始数据构建PropertyHistory列表
     *
     * @param device  设备
     * @param rawData 原始采集数据
     * @return PropertyHistory列表
     */
    public List<PropertyHistory> buildPropertyHistoryFromRawData(BsDevice device, List<BsDeviceData> rawData) {
        try {
            BsHardware hardware = cacheService.getHardware(device.getHardwareId());
            if (hardware == null) {
                log.warn("设备{}关联的硬件不存在", device.getName());
                return Collections.emptyList();
            }

            List<BsHardwareProperty> propertyList = hardware.getBsHardwarePropertyList();
            if (propertyList == null || propertyList.isEmpty()) {
                log.warn("硬件{}没有配置属性", hardware.getName());
                return Collections.emptyList();
            }

            return buildPropertyHistoryList(hardware, propertyList, rawData);

        } catch (Exception e) {
            log.error("构建设备{}的PropertyHistory失败", device.getName(), e);
            return Collections.emptyList();
        }
    }

    /**
     * 构建空的PropertyHistory列表（当没有采集到数据时）
     *
     * @param device 设备
     * @return 空的PropertyHistory列表
     */
    public List<PropertyHistory> buildEmptyPropertyHistory(BsDevice device) {
        try {
            BsHardware hardware = cacheService.getHardware(device.getHardwareId());
            if (hardware == null) {
                log.warn("设备{}关联的硬件不存在", device.getName());
                return Collections.emptyList();
            }

            List<BsHardwareProperty> propertyList = hardware.getBsHardwarePropertyList();
            if (propertyList == null || propertyList.isEmpty()) {
                log.warn("硬件{}没有配置属性", hardware.getName());
                return Collections.emptyList();
            }

            return buildPropertyHistoryList(hardware, propertyList, Collections.emptyList());

        } catch (Exception e) {
            log.error("构建设备{}的空PropertyHistory失败", device.getName(), e);
            return Collections.emptyList();
        }
    }

    /**
     * 判断设备是否为空压机
     * 通过设备关联的产品的flag字段判断
     *
     * @param device 设备信息
     * @return 是否为空压机设备
     */
    private boolean isCompressorDevice(BsDevice device) {
        try {
            // 1. 检查设备是否有产品ID
            if (device.getProductId() == null) {
                log.debug("设备{}没有关联产品，不是空压机设备", device.getName());
                return false;
            }

            // 2. 查询产品信息
            BsProduct product = cacheService.getProduct(device.getProductId());
            if (product == null) {
                log.warn("设备{}关联的产品不存在: productId={}", device.getName(), device.getProductId());
                return false;
            }

            // 3. 判断产品的flag字段是否为"空压机"
            boolean isCompressor = "空压机".equals(product.getFlag());
            log.debug("设备{}的产品标识为: {}, 是否为空压机: {}",
                     device.getName(), product.getFlag(), isCompressor);

            return isCompressor;

        } catch (Exception e) {
            log.error("判断设备{}是否为空压机时发生异常", device.getName(), e);
            return false;
        }
    }

    /**
     * 检查设备是否有关联电表
     *
     * @param device 设备信息
     * @return 是否有关联电表
     */
    private boolean hasRelatedMeter(BsDevice device) {
        return (device.getRelatedMeterId() != null && device.getRelatedMeterId() > 0) ||
               (StringUtils.isNotEmpty(device.getRelatedMeterCode()));
    }

    /**
     * 采集关联电表的实时数据
     *
     * @param device 主设备信息
     * @return 关联电表的实时数据列表
     */
    private List<PropertyHistory> collectRelatedMeterData(BsDevice device) {
        try {
            // 1. 根据关联信息查找电表设备
            BsDevice meterDevice = findRelatedMeterDevice(device);
            if (meterDevice == null) {
                log.warn("未找到关联电表设备: deviceId={}, relatedMeterId={}, relatedMeterCode={}",
                         device.getId(), device.getRelatedMeterId(), device.getRelatedMeterCode());
                return Collections.emptyList();
            }

            // 2. 获取电表设备的网关信息
            BsGateway meterGateway = cacheService.getGateway(meterDevice.getGatewayId());
            if (meterGateway == null) {
                log.warn("电表设备关联的网关不存在: meterId={}, gatewayId={}",
                         meterDevice.getId(), meterDevice.getGatewayId());
                return Collections.emptyList();
            }

            // 3. 获取电表设备的硬件信息
            BsHardware meterHardware = cacheService.getHardware(meterDevice.getHardwareId());
            if (meterHardware == null) {
                log.warn("电表设备关联的硬件不存在: meterId={}, hardwareId={}",
                         meterDevice.getId(), meterDevice.getHardwareId());
                return Collections.emptyList();
            }

            // 4. 检查硬件属性列表
            List<BsHardwareProperty> meterPropertyList = meterHardware.getBsHardwarePropertyList();
            if (meterPropertyList == null || meterPropertyList.isEmpty()) {
                log.warn("电表硬件没有配置属性: hardwareId={}", meterHardware.getId());
                return Collections.emptyList();
            }

            // 5. 实时采集电表数据
            log.info("开始采集关联电表数据: meterId={}, meterName={}", meterDevice.getId(), meterDevice.getName());
            List<BsDeviceData> meterFreshData = deviceDataCollector.collectDataFromDevice(meterGateway, meterDevice);

            if (meterFreshData == null || meterFreshData.isEmpty()) {
                log.warn("未采集到电表数据: meterId={}", meterDevice.getId());
                return Collections.emptyList();
            }

            log.info("成功采集到电表数据: meterId={}, dataCount={}", meterDevice.getId(), meterFreshData.size());

            // 6. 构建电表数据返回结果
            return buildPropertyHistoryList(meterHardware, meterPropertyList, meterFreshData);

        } catch (Exception e) {
            log.error("采集关联电表数据失败: deviceId={}, relatedMeterId={}, relatedMeterCode={}",
                      device.getId(), device.getRelatedMeterId(), device.getRelatedMeterCode(), e);
            return Collections.emptyList();
        }
    }

    /**
     * 根据关联信息查找电表设备
     *
     * @param device 主设备信息
     * @return 关联的电表设备
     */
    private BsDevice findRelatedMeterDevice(BsDevice device) {
        try {
            // 直接使用relatedMeterId查找电表设备
            if (device.getRelatedMeterId() != null && device.getRelatedMeterId() > 0) {
                BsDevice meterDevice = cacheService.getDevice(device.getRelatedMeterId());
                if (meterDevice != null) {
                    log.debug("找到关联电表设备: deviceId={}, meterId={}, meterName={}",
                             device.getId(), meterDevice.getId(), meterDevice.getName());
                    return meterDevice;
                } else {
                    log.warn("关联电表设备不存在: deviceId={}, relatedMeterId={}",
                            device.getId(), device.getRelatedMeterId());
                }
            }

            return null;

        } catch (Exception e) {
            log.error("查找关联电表设备失败: deviceId={}, relatedMeterId={}",
                      device.getId(), device.getRelatedMeterId(), e);
            return null;
        }
    }

    /**
     * 处理网关超时，将网关状态设置为故障
     *
     * @param gateway 网关对象
     */
    private void handleGatewayTimeout(BsGateway gateway) {
//        try {
//            if (gateway == null) {
//                log.warn("网关对象为空，无法更新状态");
//                return;
//            }
//
//            // 检查当前网关状态是否已经是故障
//            if (GatewayStatus.ERROR.equals(gateway.getGatewayStatus())) {
//                log.debug("网关[{}]状态已经是故障，无需重复更新", gateway.getName());
//                return;
//            }
//
//            log.warn("检测到硬件设备响应超时或无数据，将网关[{}]状态设置为故障", gateway.getName());
//
//            // 更新网关状态为故障
//            gateway.setGatewayStatus(GatewayStatus.ERROR);
//            gatewayService.updateBsGatewayOrigin(gateway);
//
//            log.info("网关[{}]状态已更新为故障", gateway.getName());
//
//        } catch (Exception e) {
//            log.error("更新网关[{}]状态为故障时发生异常: {}",
//                gateway != null ? gateway.getName() : "unknown", e.getMessage(), e);
//        }
    }
}
