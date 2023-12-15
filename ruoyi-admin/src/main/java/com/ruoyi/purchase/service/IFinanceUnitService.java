package com.ruoyi.purchase.service;

import java.util.List;
import com.ruoyi.purchase.domain.FinanceUnit;
import com.ruoyi.purchase.domain.FinanceUnitWrapper;
import com.ruoyi.purchase.domain.PurchaseOrderCost;

/**
 * 融资单位Service接口
 * 
 * @author hongru
 * @date 2023-12-07
 */
public interface IFinanceUnitService {
    FinanceUnitWrapper wrapper(FinanceUnit financeUnit);

    /**
     * 查询融资单位
     * 
     * @param id 融资单位主键
     * @return 融资单位
     */
     FinanceUnit selectFinanceUnitById(Long id);

    /**
     * 查询融资单位列表
     * 
     * @param financeUnit 融资单位
     * @return 融资单位集合
     */
     List<FinanceUnit> selectFinanceUnitList(FinanceUnit financeUnit);

    /**
     * 新增融资单位
     * 
     * @param financeUnit 融资单位
     * @return 结果
     */
    FinanceUnitWrapper insertFinanceUnit(FinanceUnitWrapper financeUnit);

    /**
     * 修改融资单位
     * 
     * @param financeUnit 融资单位
     * @return 结果
     */
    FinanceUnitWrapper updateFinanceUnit(FinanceUnitWrapper financeUnit);

    /**
     * 批量删除融资单位
     * 
     * @param ids 需要删除的融资单位主键集合
     * @return 结果
     */
     int deleteFinanceUnitByIds(Long[] ids);

    /**
     * 删除融资单位信息
     * 
     * @param id 融资单位主键
     * @return 结果
     */
     int deleteFinanceUnitById(Long id);

    interface IPurchaseOrderCostService {
        /**
         * 计算采购单成本
         * @param id 采购单id
         * @return 成本
         */
        PurchaseOrderCost calculate(Long id);
    }
}
