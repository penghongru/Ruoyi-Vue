package com.ruoyi.business.device.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsDeviceAlarm;
import com.ruoyi.business.device.domain.BsProductAlarm;
import com.ruoyi.business.device.domain.wrapper.DeviceMonitor;
import com.ruoyi.common.core.domain.entity.SysUser;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * 设备管理Mapper接口
 * 
 * @author hongru
 * @date 2025-06-21
 */
public interface BsDeviceMapper {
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

    /**
     * 新增设备管理
     * 
     * @param bsDevice 设备管理
     * @return 结果
     */
    int insertBsDevice(BsDevice bsDevice);

    /**
     * 修改设备管理
     * 
     * @param bsDevice 设备管理
     * @return 结果
     */
    int updateBsDevice(BsDevice bsDevice);

    /**
     * 删除设备管理
     * 
     * @param id 设备管理主键
     * @return 结果
     */
    int deleteBsDeviceById(Long id);

    /**
     * 批量删除设备管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsDeviceByIds(Long[] ids);

    /**
     * 批量删除设备告警
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsDeviceAlarmByDeviceIds(Long[] ids);
    
    /**
     * 批量新增设备告警
     * 
     * @param bsDeviceAlarmList 设备告警列表
     * @return 结果
     */
    int batchBsDeviceAlarm(List<BsDeviceAlarm> bsDeviceAlarmList);
    

    /**
     * 通过设备管理主键删除设备告警信息
     * 
     * @param id 设备管理ID
     * @return 结果
     */
    int deleteBsDeviceAlarmByDeviceId(Long id);


    BsDevice selectBsDeviceByCode(@Param("code") String code);

    List<DeviceMonitor> selectMonitorDeviceList(DeviceMonitor deviceMonitor);

    @Update("update bs_device set gateway_id = null, gateway_name = null where id = #{deviceId}")
    int releaseGateway(@Param("deviceId") Long deviceId);

    Map<String, Long> getDeviceStatus(@Param("deviceIds") List<Long> deviceIds, @Param("customerId") Long customerId, @Param("agentId") Long agentId);

    /**
     * 获取设备状态统计（按产品类型分组）
     * @param deviceIds 设备ID列表
     * @param customerId 终端客户ID
     * @param agentId 渠道伙伴ID
     * @return 设备状态统计数据
     */
    Map<String, Object> getDeviceStatusByProductType(
            @Param("deviceIds") List<Long> deviceIds,
            @Param("customerId") Long customerId,
            @Param("agentId") Long agentId);

    List<Map<String, Object>> getDeviceTypeDistributed(@Param("agentId")Long agentId);

    List<Map<String, Object>> getDeviceIndustryDistributed(@Param("agentId")Long agentId);

    Integer countGateWayDevice(@Param("gatewayId") String gatewayId);

    List<Long> getBelongDeviceIds(BsDevice deviceQuery);

    List<Long> getBelongBIDeviceIds(@Param("agentId") Long agentId);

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
    int updateDeviceBelongByGatewayId(@Param("gatewayId") String gatewayId,
                                     @Param("customerId") Long customerId,
                                     @Param("customerName") String customerName,
                                     @Param("agentId") Long agentId,
                                     @Param("agentName") String agentName,
                                     @Param("projectId") Long projectId,
                                     @Param("projectName") String projectName,
                                     @Param("updateBy") String updateBy,
                                     @Param("updateTime") java.util.Date updateTime);

    /**
     * 根据网关编码查询设备列表
     *
     * @param gatewayCode 网关编码
     * @return 设备列表
     */
    List<DeviceMonitor> selectDeviceListByGatewayCode(@Param("gatewayCode") String gatewayCode);

    /**
     * 根据部门ID查询用户列表（无数据权限过滤）
     *
     * @param deptId 部门ID
     * @return 用户列表
     */
    List<SysUser> selectUserListByDeptId(@Param("deptId") Long deptId);

    /**
     * 根据客户ID查询部门ID
     *
     * @param customerId 客户ID
     * @return 部门ID
     */
    Long selectDeptIdByCustomerId(@Param("customerId") Long customerId);

    List<BsProductAlarm> getFaultList(Long deviceId);

    /**
     * 查询租户下已开启排气压力的设备（排除指定设备ID）
     *
     * @param customerId 客户ID
     * @param excludeDeviceId 排除的设备ID（编辑时排除自己）
     * @return 已开启排气压力的设备列表
     */
    List<BsDevice> selectExhaustPressureDevices(@Param("customerId") Long customerId,
                                                @Param("excludeDeviceId") Long excludeDeviceId);

    /**
     * 查询租户下已开启末端压力的设备（排除指定设备ID）
     *
     * @param customerId 客户ID
     * @param excludeDeviceId 排除的设备ID（编辑时排除自己）
     * @return 已开启末端压力的设备列表
     */
    List<BsDevice> selectTerminalPressureDevices(@Param("customerId") Long customerId,
                                                 @Param("excludeDeviceId") Long excludeDeviceId);

    /**
     * 根据设备ID集合批量查询设备
     *
     * @param deviceIds 设备ID集合
     * @return 设备列表
     */
    List<BsDevice> selectBsDeviceByIds(@Param("deviceIds") List<Long> deviceIds);

    /**
     * 根据渠道伙伴ID批量更新设备的销售人员信息（仅直属设备，customer_id为空）
     *
     * @param agentId 渠道伙伴ID
     * @param salesId 销售人员ID
     * @param salesName 销售人员名称
     * @return 更新的记录数
     */
    int updateSalesByAgentId(@Param("agentId") Long agentId,
                             @Param("salesId") Long salesId,
                             @Param("salesName") String salesName);

    /**
     * 根据渠道伙伴ID批量更新设备的销售人员信息（包括终端客户的设备）
     *
     * @param agentId 渠道伙伴ID
     * @param salesId 销售人员ID
     * @param salesName 销售人员名称
     * @return 更新的记录数
     */
    int updateSalesByAgentIdIncludeCustomer(@Param("agentId") Long agentId,
                                            @Param("salesId") Long salesId,
                                            @Param("salesName") String salesName);

    /**
     * 根据终端客户ID批量更新设备的销售人员信息
     *
     * @param customerId 终端客户ID
     * @param salesId 销售人员ID
     * @param salesName 销售人员名称
     * @return 更新的记录数
     */
    int updateSalesByCustomerId(@Param("customerId") Long customerId,
                                @Param("salesId") Long salesId,
                                @Param("salesName") String salesName);

    /**
     * 查询设备监控列表（带权限控制）
     * 权限逻辑：(归属范围 AND 授权判断) OR 销售人员判断
     *
     * @param deviceMonitor 查询条件
     * @return 设备监控列表
     */
    List<DeviceMonitor> selectMonitorDeviceListWithAuth(@Param("deviceMonitor") DeviceMonitor deviceMonitor);

    /**
     * 根据产品标识和归属条件查询设备ID列表
     *
     * @param productFlag 产品标识（如：干燥机、空压机）
     * @param customerId 客户ID（可选）
     * @param agentId 渠道伙伴ID（可选）
     * @return 设备ID列表
     */
    List<Long> selectDeviceIdsByProductFlag(@Param("productFlag") String productFlag,
                                            @Param("customerId") Long customerId,
                                            @Param("agentId") Long agentId);

    /**
     * 仅更新设备状态
     *
     * @param deviceCode 设备编码
     * @param deviceStatus 设备状态
     * @return 更新结果
     */
    int updateDeviceStatusOnly(@Param("deviceCode") String deviceCode,
                               @Param("deviceStatus") String deviceStatus);

    /**
     * 更新设备数据时间和状态
     *
     * @param deviceCode 设备编码
     * @param lastDataTime 最后数据时间
     * @param deviceStatus 设备状态
     * @return 更新结果
     */
    int updateDeviceDataTimeAndStatusOnly(@Param("deviceCode") String deviceCode,
                                          @Param("lastDataTime") java.util.Date lastDataTime,
                                          @Param("deviceStatus") String deviceStatus);

    /**
     * 批量更新超时设备为离线状态
     *
     * @param timeoutSeconds 超时秒数
     * @return 更新的记录数
     */
    int updateOfflineDevicesByTimeout(@Param("timeoutSeconds") int timeoutSeconds);

    /**
     * 查询超时设备数量
     *
     * @param timeoutSeconds 超时秒数
     * @return 超时设备数量
     */
    int countTimeoutDevices(@Param("timeoutSeconds") int timeoutSeconds);
}

