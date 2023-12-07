package com.ruoyi.transport.service;

import java.util.List;

import com.ruoyi.basic.domain.Port;
import com.ruoyi.transport.domain.Fleet;
import com.ruoyi.transport.domain.FleetWrapper;

/**
 * 车队Service接口
 * 
 * @author hongru
 * @date 2023-12-07
 */
public interface IFleetService {
    FleetWrapper wrapper(Fleet port);

    /**
     * 查询车队
     * 
     * @param id 车队主键
     * @return 车队
     */
     Fleet selectFleetById(Long id);

    /**
     * 查询车队列表
     * 
     * @param fleet 车队
     * @return 车队集合
     */
     List<Fleet> selectFleetList(Fleet fleet);

    /**
     * 新增车队
     * 
     * @param fleet 车队
     * @return 结果
     */
     Fleet insertFleet(FleetWrapper fleet);

    /**
     * 修改车队
     * 
     * @param fleet 车队
     * @return 结果
     */
     Fleet updateFleet(FleetWrapper fleet);

    /**
     * 批量删除车队
     * 
     * @param ids 需要删除的车队主键集合
     * @return 结果
     */
     int deleteFleetByIds(Long[] ids);

    /**
     * 删除车队信息
     * 
     * @param id 车队主键
     * @return 结果
     */
     int deleteFleetById(Long id);
}
