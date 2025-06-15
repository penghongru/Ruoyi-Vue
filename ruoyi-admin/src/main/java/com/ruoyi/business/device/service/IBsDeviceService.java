package com.ruoyi.business.device.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsProductFit;
import com.ruoyi.business.device.domain.wrapper.DeviceMonitor;

/**
 * 设备管理Service接口
 * 
 * @author hongru
 * @date 2025-02-19
 */
public interface IBsDeviceService {
    boolean checkCodeExist(String code);

    /**
     * 查询设备管理
     * 
     * @param id 设备管理主键
     * @return 设备管理
     */
    BsDevice selectBsDeviceById(Long id);

    /**
     * 查询设备管理列表
     * 
     * @param bsDevice 设备管理
     * @return 设备管理集合
     */
    List<BsDevice> selectBsDeviceList(BsDevice bsDevice);

    List<BsDevice> selectBsDeviceList(Long gatewayId);

    /**
     * 新增设备管理
     * 
     * @param bsDevice 设备管理
     * @return 结果
     */
    int insertBsDevice(BsDevice bsDevice);

    /**
     * 批量新增设备管理
     *
     * @param bsDeviceList 设备管理集合
     * @return 结果
     */
    int insertBsDeviceBatch(List<BsDevice> bsDeviceList);

    /**
     * 修改设备管理
     * 
     * @param bsDevice 设备管理
     * @return 结果
     */
    int updateBsDevice(BsDevice bsDevice);

    /**
     * 批量修改设备管理
     * 
     * @param bsDeviceList 设备管理集合
     * @return 结果
     */
    int updateBsDeviceBatch(List<BsDevice> bsDeviceList);

    /**
     * 批量删除设备管理
     * 
     * @param ids 需要删除的设备管理主键集合
     * @return 结果
     */
    int deleteBsDeviceByIds(Long[] ids);

    /**
     * 删除设备管理信息
     * 
     * @param id 设备管理主键
     * @return 结果
     */
    int deleteBsDeviceById(Long id);

    String sendCommand(String id, String command);

    List<DeviceMonitor> selectMonitorDeviceList(DeviceMonitor deviceMonitor);

    int releaseGateway(BsDevice device);

    String toGrantAuthorization(Long userId, Long deviceId);

    String cancelAuthorization(Long userId, Long deviceId);

    String sendDeviceCommand(Long deviceId, String command);

    List<BsProductFit> getDeviceParts(Long deviceId);

    String sendPropertySetCommand(Long deviceId, Long propertyId, String value);

    Map<String, Long> getDeviceStatus(List<Long> deviceIds, Long customerId, Long agentId);

    Map<String, Integer> getDeviceTypeDistributed(Long agentId);

    Map<String, Integer> getDeviceIndustryDistributed(Long agentId);

    Integer countGateWayDevice(String gatewayId);

    List<Long> getBelongDeviceIds(BsDevice deviceQuery);

    List<Long> getBelongBIDeviceIds(Long agentId);
}
