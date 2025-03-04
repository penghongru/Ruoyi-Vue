package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.ShipCompanyFee;

/**
 * 海运公司启运港固定费用Service接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface IShipCompanyFeeService {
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
     * 批量新增海运公司启运港固定费用
     *
     * @param shipCompanyFeeList 海运公司启运港固定费用集合
     * @return 结果
     */
    int insertShipCompanyFeeBatch(List<ShipCompanyFee> shipCompanyFeeList);

    /**
     * 修改海运公司启运港固定费用
     * 
     * @param shipCompanyFee 海运公司启运港固定费用
     * @return 结果
     */
    int updateShipCompanyFee(ShipCompanyFee shipCompanyFee);

    /**
     * 批量修改海运公司启运港固定费用
     * 
     * @param shipCompanyFeeList 海运公司启运港固定费用集合
     * @return 结果
     */
    int updateShipCompanyFeeBatch(List<ShipCompanyFee> shipCompanyFeeList);

    /**
     * 批量删除海运公司启运港固定费用
     * 
     * @param ids 需要删除的海运公司启运港固定费用主键集合
     * @return 结果
     */
    int deleteShipCompanyFeeByIds(Long[] ids);

    /**
     * 删除海运公司启运港固定费用信息
     * 
     * @param id 海运公司启运港固定费用主键
     * @return 结果
     */
    int deleteShipCompanyFeeById(Long id);
}
