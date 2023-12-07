package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.PortRelatedUnit;
import com.ruoyi.transport.domain.PortRelatedUnitFee;

/**
 * 港口相关单位Mapper接口
 * 
 * @author hongru
 * @date 2023-12-07
 */
public interface PortRelatedUnitMapper {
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
     * 删除港口相关单位
     * 
     * @param id 港口相关单位主键
     * @return 结果
     */
     int deletePortRelatedUnitById(Long id);

    /**
     * 批量删除港口相关单位
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deletePortRelatedUnitByIds(Long[] ids);

    /**
     * 批量删除港口相关单位费用
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deletePortRelatedUnitFeeByUnitIds(Long[] ids);
    
    /**
     * 批量新增港口相关单位费用
     * 
     * @param portRelatedUnitFeeList 港口相关单位费用列表
     * @return 结果
     */
     int batchPortRelatedUnitFee(List<PortRelatedUnitFee> portRelatedUnitFeeList);
    

    /**
     * 通过港口相关单位主键删除港口相关单位费用信息
     * 
     * @param id 港口相关单位ID
     * @return 结果
     */
     int deletePortRelatedUnitFeeByUnitId(Long id);
}
