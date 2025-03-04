package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.ShipCompanyFee;

/**
 * 海运公司启运港固定费用Mapper接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface ShipCompanyFeeMapper {
    /**
     * 查询海运公司启运港固定费用
     * 
     * @param id 海运公司启运港固定费用主键
     * @return 海运公司启运港固定费用
     */
    ShipCompanyFee selectShipCompanyFeeById(Long id);

    /**
     * 查询海运公司启运港固定费用列表
     * 
     * @param shipCompanyFee 海运公司启运港固定费用
     * @return 海运公司启运港固定费用集合
     */
    List<ShipCompanyFee> selectShipCompanyFeeList(ShipCompanyFee shipCompanyFee);

    /**
     * 新增海运公司启运港固定费用
     * 
     * @param shipCompanyFee 海运公司启运港固定费用
     * @return 结果
     */
    int insertShipCompanyFee(ShipCompanyFee shipCompanyFee);

    /**
     * 修改海运公司启运港固定费用
     * 
     * @param shipCompanyFee 海运公司启运港固定费用
     * @return 结果
     */
    int updateShipCompanyFee(ShipCompanyFee shipCompanyFee);

    /**
     * 删除海运公司启运港固定费用
     * 
     * @param id 海运公司启运港固定费用主键
     * @return 结果
     */
    int deleteShipCompanyFeeById(Long id);

    /**
     * 批量删除海运公司启运港固定费用
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteShipCompanyFeeByIds(Long[] ids);
}
