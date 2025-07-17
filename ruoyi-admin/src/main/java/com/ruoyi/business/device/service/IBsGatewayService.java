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
}
