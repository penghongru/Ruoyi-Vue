package com.ruoyi.business.mapper;

import java.util.List;
import com.ruoyi.business.domain.TaxFee;

/**
 * 税费Mapper接口
 * 
 * @author hongru
 * @date 2024-05-09
 */
public interface TaxFeeMapper {
    /**
     * 查询税费
     * 
     * @param manageFeeId 税费主键
     * @return 税费
     */
    TaxFee selectTaxFeeByManageFeeId(Long manageFeeId);

    /**
     * 查询税费列表
     * 
     * @param taxFee 税费
     * @return 税费集合
     */
    List<TaxFee> selectTaxFeeList(TaxFee taxFee);

    /**
     * 新增税费
     * 
     * @param taxFee 税费
     * @return 结果
     */
    int insertTaxFee(TaxFee taxFee);

    /**
     * 修改税费
     * 
     * @param taxFee 税费
     * @return 结果
     */
    int updateTaxFee(TaxFee taxFee);

    /**
     * 删除税费
     * 
     * @param manageFeeId 税费主键
     * @return 结果
     */
    int deleteTaxFeeByManageFeeId(Long manageFeeId);

    /**
     * 批量删除税费
     * 
     * @param manageFeeIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteTaxFeeByManageFeeIds(Long[] manageFeeIds);
}
