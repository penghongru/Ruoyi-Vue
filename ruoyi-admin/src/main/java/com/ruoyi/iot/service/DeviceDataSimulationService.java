package com.ruoyi.iot.service;

import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.iot.domain.BsDeviceData;

import java.util.List;

/**
 * 设备数据模拟服务接口
 * 用于当空压机无数据时，通过关联设备数据进行模拟
 * 
 * @author system
 * @date 2025-01-09
 */
public interface DeviceDataSimulationService {
    
    /**
     * 检查设备是否需要数据模拟
     * 
     * @param device 设备信息
     * @return 是否需要模拟
     */
    boolean needsDataSimulation(BsDevice device);
    
    /**
     * 为空压机生成模拟数据
     * 当空压机没有实际数据时，通过关联的干燥机数据进行模拟
     * 
     * @param compressorDevice 空压机设备
     * @param batchNo 批次号
     * @return 模拟的设备数据列表
     */
    List<BsDeviceData> simulateCompressorData(BsDevice compressorDevice, String batchNo);
    
    /**
     * 根据干燥机数据计算空压机的供气压力
     * 
     * @param dryerWorkPressure 干燥机工作压力
     * @param coefficient 压力系数
     * @return 计算后的供气压力
     */
    String calculateSupplyPressure(String dryerWorkPressure, java.math.BigDecimal coefficient);
    
    /**
     * 根据干燥机数据计算空压机的排气温度
     * 
     * @param dryerInletTemp 干燥机进气温度
     * @param coefficient 温度系数
     * @return 计算后的排气温度
     */
    String calculateExhaustTemperature(String dryerInletTemp, java.math.BigDecimal coefficient);
    
    /**
     * 根据干燥机数据计算空压机的油温
     * 
     * @param dryerOilTemp 干燥机油温
     * @param coefficient 油温系数
     * @return 计算后的油温
     */
    String calculateOilTemperature(String dryerOilTemp, java.math.BigDecimal coefficient);
    
    /**
     * 获取关联设备的最新数据
     * 
     * @param relatedDeviceId 关联设备ID
     * @param propertyCode 属性编码
     * @return 最新的属性值
     */
    String getLatestRelatedDeviceData(Long relatedDeviceId, String propertyCode);
}
