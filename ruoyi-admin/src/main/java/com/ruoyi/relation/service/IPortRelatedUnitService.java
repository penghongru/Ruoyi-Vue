package com.ruoyi.relation.service;

import java.util.List;
import com.ruoyi.relation.domain.PortRelatedUnit;

/**
 * 港口相关单位Service接口
 * 
 * @author hongru
 * @date 2023-12-01
 */
public interface IPortRelatedUnitService {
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
     int insertPortRelatedUnit(PortRelatedUnit portRelatedUnit);

    /**
     * 修改港口相关单位
     * 
     * @param portRelatedUnit 港口相关单位
     * @return 结果
     */
     int updatePortRelatedUnit(PortRelatedUnit portRelatedUnit);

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
