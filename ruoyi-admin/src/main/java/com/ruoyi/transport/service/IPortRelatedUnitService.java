package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.PortRelatedUnit;
import com.ruoyi.transport.domain.PortRelatedUnitWrapper;

/**
 * 港口相关单位Service接口
 * 
 * @author hongru
 * @date 2023-12-07
 */
public interface IPortRelatedUnitService {
    PortRelatedUnitWrapper wrapper(PortRelatedUnit port);

    /**
     * 查询港口相关单位
     * 
     * @param id 港口相关单位主键
     * @return 港口相关单位
     */
     PortRelatedUnit selectPortRelatedUnitById(Long id);

    /**
     * 查询港口相关单位列表
     * 
     * @param portRelatedUnit 港口相关单位
     * @return 港口相关单位集合
     */
     List<PortRelatedUnit> selectPortRelatedUnitList(PortRelatedUnit portRelatedUnit);

    /**
     * 新增港口相关单位
     * 
     * @param portRelatedUnit 港口相关单位
     * @return 结果
     */
    PortRelatedUnitWrapper insertPortRelatedUnit(PortRelatedUnitWrapper portRelatedUnit);

    /**
     * 修改港口相关单位
     * 
     * @param portRelatedUnit 港口相关单位
     * @return 结果
     */
    PortRelatedUnitWrapper updatePortRelatedUnit(PortRelatedUnitWrapper portRelatedUnit);

    /**
     * 批量删除港口相关单位
     * 
     * @param ids 需要删除的港口相关单位主键集合
     * @return 结果
     */
     int deletePortRelatedUnitByIds(Long[] ids);

    /**
     * 删除港口相关单位信息
     * 
     * @param id 港口相关单位主键
     * @return 结果
     */
     int deletePortRelatedUnitById(Long id);
}
