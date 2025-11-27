package com.ruoyi.business.device.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsProductAlarm;
import com.ruoyi.business.device.domain.BsProductFit;
import com.ruoyi.business.device.domain.wrapper.DeviceMonitor;
import com.ruoyi.business.device.domain.wrapper.ProductWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;

/**
 * 设备管理Service接口
 * 
 * @author hongru
 * @date 2025-06-21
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

    List<DeviceMonitor> selectMonitorDeviceListWithAuth(DeviceMonitor deviceMonitor);

    int releaseGateway(BsDevice device);

    String toGrantAuthorization(Long userId, Long deviceId);

    String cancelAuthorization(Long userId, Long deviceId);

    List<SysUser> getEmployeeList();

    List<SysUser> getEmployeeListByDept(Long deptId);

    List<SysUser> getEmployeeListByCustomer(Long customerId);

    List<SysUser> getDeviceAuthorizedUsers(Long deviceId);

    String batchGrantAuthorization(Long userId, List<Long> deviceIds);

    String batchCancelAuthorization(Long userId, List<Long> deviceIds);

    String sendDeviceCommand(Long deviceId, String command);

    List<BsProductFit> getDeviceParts(Long deviceId);

    String sendPropertySetCommand(Long deviceId, Long propertyId, String value);

    Map<String, Long> getDeviceStatus(List<Long> deviceIds, Long customerId, Long agentId);

    /**
     * 获取设备状态统计（按产品类型分组）
     * @param deviceIds 设备ID列表
     * @param customerId 终端客户ID
     * @param agentId 渠道伙伴ID
     * @return 设备状态统计数据
     */
    Map<String, Object> getDeviceStatusByProductType(List<Long> deviceIds, Long customerId, Long agentId);

    /**
     * 获取单个设备的当前状态
     * 状态优先级：停机 > 维护 > 网关状态（运行/离线/故障）
     * @param deviceId 设备ID
     * @return 设备状态：运行/停机/离线/维护/故障
     */
    String getDeviceCurrentStatus(Long deviceId);

    Map<String, Integer> getDeviceTypeDistributed(Long agentId);

    Map<String, Integer> getDeviceIndustryDistributed(Long agentId);

    Integer countGateWayDevice(String gatewayId);

    List<Long> getBelongDeviceIds(BsDevice deviceQuery);

    List<Long> getBelongBIDeviceIds(Long agentId);

    /**
     * 根据网关ID批量更新设备归属信息
     *
     * @param gatewayId 网关ID
     * @param customerId 客户ID
     * @param customerName 客户名称
     * @param agentId 代理商ID
     * @param agentName 代理商名称
     * @param projectId 项目ID
     * @param projectName 项目名称
     * @param updateBy 更新人
     * @param updateTime 更新时间
     * @return 更新结果
     */
    int updateDeviceBelongByGatewayId(String gatewayId, Long customerId, String customerName,
                                     Long agentId, String agentName, Long projectId, String projectName,
                                     String updateBy, java.util.Date updateTime);

    List<BsProductAlarm> getFaultList(Long deviceId);

    /**
     * 根据设备ID集合批量查询设备
     *
     * @param deviceIds 设备ID集合
     * @return 设备列表
     */
    List<BsDevice> selectBsDeviceByIds(List<Long> deviceIds);

    /**
     * 根据设备ID获取对应的产品信息
     *
     * @param deviceId 设备ID
     * @return 产品信息(包含产品属性、型号、配件、告警等完整信息)
     */
    ProductWrapper getProductByDeviceId(Long deviceId);

    /**
     * 根据网关编码查询设备列表
     *
     * @param gatewayCode 网关编码
     * @return 设备列表
     */
    List<DeviceMonitor> selectDeviceListByGatewayCode(String gatewayCode);

    /**
     * 根据产品标识和归属条件查询设备ID列表
     *
     * @param productFlag 产品标识（如：干燥机、空压机）
     * @param customerId 客户ID（可选）
     * @param agentId 渠道伙伴ID（可选）
     * @return 设备ID列表
     */
    List<Long> selectDeviceIdsByProductFlag(String productFlag, Long customerId, Long agentId);

    /**
     * 更新设备数据时间和状态（采集成功时调用）
     *
     * @param deviceCode 设备编码
     * @param lastDataTime 最后数据时间
     * @param deviceStatus 设备状态
     * @return 更新结果
     */
    int updateDeviceDataTimeAndStatusOnly(String deviceCode, java.util.Date lastDataTime, String deviceStatus);

    /**
     * 批量更新超时设备为离线状态
     *
     * @param timeoutSeconds 超时秒数
     * @return 更新的记录数
     */
    int updateOfflineDevicesByTimeout(int timeoutSeconds);

    /**
     * 查询超时设备数量
     *
     * @param timeoutSeconds 超时秒数
     * @return 超时设备数量
     */
    int countTimeoutDevices(int timeoutSeconds);
}
