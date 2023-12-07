package com.ruoyi.purchase.mapper;

import java.util.List;
import com.ruoyi.purchase.domain.FinanceUnit;

/**
 * 融资单位Mapper接口
 * 
 * @author hongru
 * @date 2023-12-07
 */
public interface FinanceUnitMapper {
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
     int insertFinanceUnit(FinanceUnit financeUnit);

    /**
     * 修改融资单位
     * 
     * @param financeUnit 融资单位
     * @return 结果
     */
     int updateFinanceUnit(FinanceUnit financeUnit);

    /**
     * 删除融资单位
     * 
     * @param id 融资单位主键
     * @return 结果
     */
     int deleteFinanceUnitById(Long id);

    /**
     * 批量删除融资单位
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteFinanceUnitByIds(Long[] ids);
}
