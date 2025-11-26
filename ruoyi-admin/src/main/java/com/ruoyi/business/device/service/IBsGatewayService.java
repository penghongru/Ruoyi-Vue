package com.ruoyi.business.device.service;

import java.util.List;
import com.ruoyi.business.device.domain.BsGateway;

/**
 * 网关管理Service接口
 *
 * @author hongru
 * @date 2025-04-04
 */
public interface IBsGatewayService {
    boolean checkCodeExist(String code);
    /**
     * 查询网关管理
     *
     * @param id 网关管理主键
     * @return 网关管理
     */
    BsGateway selectBsGatewayById(String id);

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
     * 批量新增网关管理
     *
     * @param bsGatewayList 网关管理集合
     * @return 结果
     */
    int insertBsGatewayBatch(List<BsGateway> bsGatewayList);

    /**
     * 修改网关管理
     *
     * @param bsGateway 网关管理
     * @return 结果
     */
    int updateBsGateway(BsGateway bsGateway);

    /**
     * 批量修改网关管理
     *
     * @param bsGatewayList 网关管理集合
     * @return 结果
     */
    int updateBsGatewayBatch(List<BsGateway> bsGatewayList);

    /**
     * 批量删除网关管理
     *
     * @param ids 需要删除的网关管理主键集合
     * @return 结果
     */
    int deleteBsGatewayByIds(Long[] ids);

    /**
     * 删除网关管理信息
     *
     * @param id 网关管理主键
     * @return 结果
     */
    int deleteBsGatewayById(Long id);

    String sendCommand(String id, String command);

    BsGateway selectBsGatewayByCode(String gatewayCode);

    BsGateway selectBsGatewayByDeviceId(Long deviceId);

    int updateBsGatewayOrigin(BsGateway gateway);

    BsGateway fillListData(BsGateway bsGateway);

    void refreshGatewayStatus(String gatewayCode);

    int insertBsGatewayOrigin(BsGateway gateway);

    // ==================== 性能优化：专用字段更新方法 ====================

    /**
     * 更新网关读取时间（性能优化方法）
     * 适用场景：数据采集时更新读取时间
     * 优势：只更新read_date字段，避免全表更新和不必要的业务逻辑
     *
     * @param gatewayCode 网关编码
     * @param readDate 读取时间
     * @return 结果
     */
    int updateGatewayReadDateOnly(String gatewayCode, java.util.Date readDate);

    /**
     * 更新网关心跳时间（性能优化方法）
     * 适用场景：收到心跳包或数据响应时更新心跳时间
     * 优势：只更新heartbeat_date字段，避免全表更新和不必要的业务逻辑
     *
     * @param gatewayCode 网关编码
     * @param heartbeatDate 心跳时间
     * @return 结果
     */
    int updateGatewayHeartbeatOnly(String gatewayCode, java.util.Date heartbeatDate);

    /**
     * 更新网关状态（性能优化方法）
     * 适用场景：心跳超时检测、状态变更
     * 优势：只更新gateway_status字段，避免全表更新和不必要的业务逻辑
     *
     * @param gatewayCode 网关编码
     * @param status 网关状态
     * @return 结果
     */
    int updateGatewayStatusOnly(String gatewayCode, String status);

    /**
     * 更新网关心跳时间和状态（性能优化方法）
     * 适用场景：收到心跳包时同时更新心跳时间和状态
     * 优势：只更新heartbeat_date和gateway_status字段，避免全表更新和不必要的业务逻辑
     *
     * @param gatewayCode 网关编码
     * @param heartbeatDate 心跳时间
     * @param status 网关状态
     * @return 结果
     */
    int updateGatewayHeartbeatAndStatusOnly(String gatewayCode, java.util.Date heartbeatDate, String status);

    /**
     * 更新网关读取时间和状态（性能优化方法）
     * 适用场景：数据采集成功、实时数据获取成功、App上报数据时更新
     * 优势：只更新read_date和gateway_status字段，避免全表更新和不必要的业务逻辑
     *
     * @param gatewayCode 网关编码
     * @param readDate 读取时间
     * @param status 网关状态
     * @return 结果
     */
    int updateGatewayReadDateAndStatusOnly(String gatewayCode, java.util.Date readDate, String status);
}
