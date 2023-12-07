package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.Fleet;

/**
 * 车队Mapper接口
 * 
 * @author hongru
 * @date 2023-12-07
 */
public interface FleetMapper {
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
     int insertFleet(Fleet fleet);

    /**
     * 修改车队
     * 
     * @param fleet 车队
     * @return 结果
     */
     int updateFleet(Fleet fleet);

    /**
     * 删除车队
     * 
     * @param id 车队主键
     * @return 结果
     */
     int deleteFleetById(Long id);

    /**
     * 批量删除车队
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteFleetByIds(Long[] ids);
}
