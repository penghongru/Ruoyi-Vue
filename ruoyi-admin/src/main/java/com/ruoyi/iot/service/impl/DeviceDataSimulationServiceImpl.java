package com.ruoyi.iot.service.impl;

import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.business.iot.service.IBsDeviceDataService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.iot.service.DeviceDataSimulationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * 设备数据模拟服务实现
 *
 * @author system
 * @date 2025-01-09
 */
@Service
public class DeviceDataSimulationServiceImpl implements DeviceDataSimulationService {

    private static final Logger LOGGER = LoggerFactory.getLogger(DeviceDataSimulationServiceImpl.class);

    @Resource
    private IBsDeviceService deviceService;

    @Resource(name = "bsDeviceDataServiceImpl")
    private IBsDeviceDataService deviceDataService;

    @Resource
    private com.ruoyi.business.device.service.IBsGatewayService gatewayService;

    @Resource
    private com.ruoyi.business.device.service.IBsHardwareService hardwareService;

    // 从配置文件读取属性编码映射
    @Value("${device.simulation.compressor.supply-pressure-code:supply_pressure}")
    private String supplyPressureCode;

    @Value("${device.simulation.compressor.exhaust-temp-code:exhaust_temp}")
    private String exhaustTempCode;

    @Value("${device.simulation.compressor.oil-temp-code:oil_temp}")
    private String oilTempCode;

    @Value("${device.simulation.dryer.work-pressure-code:work_pressure}")
    private String dryerWorkPressureCode;

    @Value("${device.simulation.dryer.inlet-temp-code:inlet_temp}")
    private String dryerInletTempCode;

    @Value("${device.simulation.dryer.oil-temp-code:oil_temp}")
    private String dryerOilTempCode;

    @Override
    public boolean needsDataSimulation(BsDevice device) {
        // 检查是否开启了设备关联功能
        if (!"1".equals(device.getIsDeviceRelated())) {
            return false;
        }

        // 检查是否有关联的干燥机
        if (device.getRelatedDryerId() == null) {
            return false;
        }

        // 可以添加更多条件，比如检查设备类型是否为空压机
        // 这里假设通过产品标识或其他方式判断

        return true;
    }

    @Override
    public List<BsDeviceData> simulateCompressorData(BsDevice compressorDevice, String batchNo) {
        List<BsDeviceData> simulatedData = new ArrayList<>();

        try {
            // 获取关联的干燥机设备
            BsDevice dryerDevice = deviceService.selectBsDeviceById(compressorDevice.getRelatedDryerId());
            if (dryerDevice == null) {
                LOGGER.warn("空压机设备[{}]关联的干燥机[{}]不存在",
                        compressorDevice.getName(), compressorDevice.getRelatedDryerId());
                return simulatedData;
            }

            LOGGER.debug("开始为空压机[{}]通过关联干燥机[{}]生成模拟数据",
                    compressorDevice.getName(), dryerDevice.getName());

            // 获取干燥机的工作压力数据并计算空压机供气压力
            String dryerWorkPressure = getLatestRelatedDeviceData(dryerDevice.getId(), dryerWorkPressureCode);
            if (StringUtils.isNotEmpty(dryerWorkPressure)) {
                String supplyPressure = calculateSupplyPressure(dryerWorkPressure,
                        compressorDevice.getWorkPressureCoefficient());
                simulatedData.add(createDeviceData(compressorDevice, supplyPressureCode,
                        "供气压力", "MPa", supplyPressure, batchNo));
            }

            // 获取干燥机的进气温度数据并计算空压机排气温度
            String dryerInletTemp = getLatestRelatedDeviceData(dryerDevice.getId(), dryerInletTempCode);
            if (StringUtils.isNotEmpty(dryerInletTemp)) {
                String exhaustTemp = calculateExhaustTemperature(dryerInletTemp,
                        compressorDevice.getInletTempCoefficient());
                simulatedData.add(createDeviceData(compressorDevice, exhaustTempCode,
                        "排气温度", "℃", exhaustTemp, batchNo));
            }

            // 获取干燥机的油温数据并计算空压机油温
            String dryerOilTemp = getLatestRelatedDeviceData(dryerDevice.getId(), dryerOilTempCode);
            if (StringUtils.isNotEmpty(dryerOilTemp)) {
                String oilTemp = calculateOilTemperature(dryerOilTemp,
                        compressorDevice.getOilTempCoefficient());
                simulatedData.add(createDeviceData(compressorDevice, oilTempCode,
                        "油温", "℃", oilTemp, batchNo));
            }

            LOGGER.debug("为空压机[{}]生成了{}条模拟数据", compressorDevice.getName(), simulatedData.size());

        } catch (Exception e) {
            LOGGER.error("为空压机[{}]生成模拟数据时发生异常: {}", compressorDevice.getName(), e.getMessage(), e);
        }

        return simulatedData;
    }

    @Override
    public String calculateSupplyPressure(String dryerWorkPressure, BigDecimal coefficient) {
        try {
            if (StringUtils.isEmpty(dryerWorkPressure) || coefficient == null) {
                return null;
            }

            BigDecimal pressure = new BigDecimal(dryerWorkPressure);
            BigDecimal result = pressure.multiply(coefficient).setScale(2, RoundingMode.HALF_UP);
            return result.toString();
        } catch (NumberFormatException e) {
            LOGGER.warn("计算供气压力时数值格式错误: dryerWorkPressure={}, coefficient={}",
                    dryerWorkPressure, coefficient);
            return null;
        }
    }

    @Override
    public String calculateExhaustTemperature(String dryerInletTemp, BigDecimal coefficient) {
        try {
            if (StringUtils.isEmpty(dryerInletTemp) || coefficient == null) {
                return null;
            }

            BigDecimal temp = new BigDecimal(dryerInletTemp);
            BigDecimal result = temp.multiply(coefficient).setScale(1, RoundingMode.HALF_UP);
            return result.toString();
        } catch (NumberFormatException e) {
            LOGGER.warn("计算排气温度时数值格式错误: dryerInletTemp={}, coefficient={}",
                    dryerInletTemp, coefficient);
            return null;
        }
    }

    @Override
    public String calculateOilTemperature(String dryerOilTemp, BigDecimal coefficient) {
        try {
            if (StringUtils.isEmpty(dryerOilTemp) || coefficient == null) {
                return null;
            }

            BigDecimal temp = new BigDecimal(dryerOilTemp);
            BigDecimal result = temp.multiply(coefficient).setScale(1, RoundingMode.HALF_UP);
            return result.toString();
        } catch (NumberFormatException e) {
            LOGGER.warn("计算油温时数值格式错误: dryerOilTemp={}, coefficient={}",
                    dryerOilTemp, coefficient);
            return null;
        }
    }

    @Override
    public String getLatestRelatedDeviceData(Long relatedDeviceId, String propertyCode) {
        try {
            // 构建查询条件
            BsDeviceData query = new BsDeviceData();
            query.setDeviceId(relatedDeviceId);
            query.setPropertyCode(propertyCode);

            // 查询最新的一条数据
            List<BsDeviceData> dataList = deviceDataService.selectBsDeviceDataList(query);
            if (dataList != null && !dataList.isEmpty()) {
                // 按时间倒序排序，取最新的一条
                BsDeviceData latestData = dataList.stream()
                        .filter(data -> data.getLoadDate() != null)
                        .max((d1, d2) -> d1.getLoadDate().compareTo(d2.getLoadDate()))
                        .orElse(dataList.get(0));
                return latestData.getValue();
            }
        } catch (Exception e) {
            LOGGER.error("获取关联设备[{}]属性[{}]最新数据时发生异常: {}",
                    relatedDeviceId, propertyCode, e.getMessage(), e);
        }

        return null;
    }

    /**
     * 创建设备数据对象
     */
    private BsDeviceData createDeviceData(BsDevice device, String propertyCode, String propertyName,
                                          String unit, String value, String batchNo) {
        BsDeviceData deviceData = new BsDeviceData();
        deviceData.setDeviceId(device.getId());
        deviceData.setDeviceCode(device.getCode());
        deviceData.setDeviceName(device.getName());
        deviceData.setPropertyCode(propertyCode);
        deviceData.setPropertyName(propertyName);
        deviceData.setPropertyUnit(unit);
        deviceData.setValue(value);
        deviceData.setOriginValue(value);
        deviceData.setBatchNo(batchNo);
        deviceData.setLoadDate(DateUtils.getNowDate());

        // 修复：设置formattedDate，避免TDengine插入时出现'null'错误
        deviceData.setFormattedDate(DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss.SSS", DateUtils.getNowDate()));

        // 修复：设置网关信息（包括gatewayCode，避免表名中出现unknown）
        if (device.getGatewayId() != null) {
            try {
                Long gatewayId = Long.parseLong(device.getGatewayId());
                deviceData.setGatewayId(gatewayId);
                deviceData.setGatewayName(device.getGatewayName());

                // 查询网关获取gatewayCode
                com.ruoyi.business.device.domain.BsGateway gateway = gatewayService.selectBsGatewayById(String.valueOf(gatewayId));
                if (gateway != null) {
                    deviceData.setGatewayCode(gateway.getCode());
                } else {
                    LOGGER.warn("未找到网关信息: gatewayId={}", gatewayId);
                }
            } catch (Exception e) {
                LOGGER.error("设置网关信息失败: deviceId={}, gatewayId={}", device.getId(), device.getGatewayId(), e);
            }
        }

        // 修复：设置硬件信息（包括hardwareCode，避免表名中出现unknown）
        if (device.getHardwareId() != null) {
            try {
                deviceData.setHardwareId(device.getHardwareId());

                // 查询硬件获取hardwareCode和hardwareName
                BsHardware hardware = hardwareService.selectBsHardwareById(device.getHardwareId());
                if (hardware != null) {
                    deviceData.setHardwareCode(hardware.getCode());
                    deviceData.setHardwareName(hardware.getName());

                    // 修复：设置propertyId（从硬件属性列表中查找）
                    if (hardware.getBsHardwarePropertyList() != null) {
                        hardware.getBsHardwarePropertyList().stream()
                            .filter(prop -> propertyCode.equals(prop.getCode()))
                            .findFirst()
                            .ifPresent(prop -> deviceData.setPropertyId(prop.getId()));
                    }
                } else {
                    LOGGER.warn("未找到硬件信息: hardwareId={}", device.getHardwareId());
                }
            } catch (Exception e) {
                LOGGER.error("设置硬件信息失败: deviceId={}, hardwareId={}", device.getId(), device.getHardwareId(), e);
            }
        }

        return deviceData;
    }
}
