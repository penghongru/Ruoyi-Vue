package com.ruoyi.business.device.mapper;

import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.domain.BsGatewayDevice;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 网关管理Mapper接口
 *
 * @author hongru
 * @date 2025-02-18
 */
public interface BsGatewayMapper {
    /**
     * 查询网关管理
     *
     * @param id 网关管理主键
     * @return 网关管理
     */
    BsGateway selectBsGatewayById(Long id);

    /**
     * 查询网关管理列表
     *
     * @param bsGateway 网关管理
     * @return 网关管理集合
     */
    List<BsGateway> selectBsGatewayList(BsGateway bsGateway);

    /**
     * 新增网关管理
     *
     * @param bsGateway 网关管理
     * @return 结果
     */
    int insertBsGateway(BsGateway bsGateway);

    /**
     * 修改网关管理
     *
     * @param bsGateway 网关管理
     * @return 结果
     */
    int updateBsGateway(BsGateway bsGateway);

    /**
     * 删除网关管理
     *
     * @param id 网关管理主键
     * @return 结果
     */
    int deleteBsGatewayById(Long id);

    /**
     * 批量删除网关管理
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsGatewayByIds(Long[] ids);

    /**
     * 批量删除网关设备
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsGatewayDeviceByGatewayIds(Long[] ids);

    /**
     * 批量新增网关设备
     *
     * @param bsGatewayDeviceList 网关设备列表
     * @return 结果
     */
    int batchBsGatewayDevice(List<BsGatewayDevice> bsGatewayDeviceList);


    /**
     * 通过网关管理主键删除网关设备信息
     *
     * @param id 网关管理ID
     * @return 结果
     */
    int deleteBsGatewayDeviceByGatewayId(Long id);

    BsGateway selectBsGatewayByCode(@Param("code") String code);

    BsGateway selectBsGatewayByDeviceId(@Param("deviceId") Long deviceId);

    /**
     * 更新网关坐标
     *
     * @param code 网关编码
     * @param coordinate 坐标(经度,纬度)
     * @return 结果
     */
    int updateGatewayCoordinate(@Param("code") String code, @Param("coordinate") String coordinate);

    /**
     * 更新网关签到信息
     *
     * @param gateway 网关信息
     * @return 结果
     */
    int updateGatewaySignInfo(BsGateway gateway);

    /**
     * 更新网关心跳信息
     *
     * @param gateway 网关信息
     * @return 结果
     */
    int updateGatewayHeartbeatInfo(BsGateway gateway);

    // ==================== 性能优化：专用字段更新方法 ====================

    /**
     * 更新网关读取时间（性能优化：只更新read_date字段）
     * 适用场景：数据采集时更新读取时间
     *
     * @param code 网关编码
     * @param readDate 读取时间
     * @return 结果
     */
    int updateGatewayReadDate(@Param("code") String code, @Param("readDate") java.util.Date readDate);

    /**
     * 更新网关心跳时间（性能优化：只更新heartbeat_date字段）
     * 适用场景：收到心跳包或数据响应时更新心跳时间
     *
     * @param code 网关编码
     * @param heartbeatDate 心跳时间
     * @return 结果
     */
    int updateGatewayHeartbeat(@Param("code") String code, @Param("heartbeatDate") java.util.Date heartbeatDate);

    /**
     * 更新网关状态（性能优化：只更新gateway_status字段）
     * 适用场景：心跳超时检测、状态变更
     *
     * @param code 网关编码
     * @param status 网关状态
     * @return 结果
     */
    int updateGatewayStatus(@Param("code") String code, @Param("status") String status);

    /**
     * 更新网关心跳时间和状态（性能优化：只更新heartbeat_date和gateway_status字段）
     * 适用场景：收到心跳包时同时更新心跳时间和状态
     *
     * @param code 网关编码
     * @param heartbeatDate 心跳时间
     * @param status 网关状态
     * @return 结果
     */
    int updateGatewayHeartbeatAndStatus(@Param("code") String code,
                                        @Param("heartbeatDate") java.util.Date heartbeatDate,
                                        @Param("status") String status);

    /**
     * 更新网关读取时间和状态（性能优化：只更新read_date和gateway_status字段）
     * 适用场景：数据采集成功、实时数据获取成功、App上报数据时更新
     *
     * @param code 网关编码
     * @param readDate 读取时间
     * @param status 网关状态
     * @return 结果
     */
    int updateGatewayReadDateAndStatus(@Param("code") String code,
                                       @Param("readDate") java.util.Date readDate,
                                       @Param("status") String status);
}
