package com.ruoyi.basic.service;

import java.util.List;
import com.ruoyi.basic.domain.TransportFleet;

/**
 * 运输车队Service接口
 * 
 * @author hongru
 * @date 2023-11-30
 */
public interface ITransportFleetService {
    /**
     * 查询运输车队
     * 
     * @param id 运输车队主键
     * @return 运输车队
     */
     TransportFleet selectTransportFleetById(Long id);

    /**
     * 查询运输车队列表
     * 
     * @param transportFleet 运输车队
     * @return 运输车队集合
     */
     List<TransportFleet> selectTransportFleetList(TransportFleet transportFleet);

    /**
     * 新增运输车队
     * 
     * @param transportFleet 运输车队
     * @return 结果
     */
     int insertTransportFleet(TransportFleet transportFleet);

    /**
     * 修改运输车队
     * 
     * @param transportFleet 运输车队
     * @return 结果
     */
     int updateTransportFleet(TransportFleet transportFleet);

    /**
     * 批量删除运输车队
     * 
     * @param ids 需要删除的运输车队主键集合
     * @return 结果
     */
     int deleteTransportFleetByIds(Long[] ids);

    /**
     * 删除运输车队信息
     * 
     * @param id 运输车队主键
     * @return 结果
     */
     int deleteTransportFleetById(Long id);
}
