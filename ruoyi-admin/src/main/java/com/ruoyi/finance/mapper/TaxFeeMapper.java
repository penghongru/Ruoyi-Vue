package com.ruoyi.finance.mapper;

import java.util.List;
import com.ruoyi.finance.domain.TaxFee;

/**
 * 税费Mapper接口
 * 
 * @author hongru
 * @date 2025-03-06
 */
public interface TaxFeeMapper {
    /**
     * 查询税费
     * 
     * @param id 税费主键
     * @return 税费
     */
    TaxFee selectTaxFeeById(Long id);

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
     * @param id 税费主键
     * @return 结果
     */
    int deleteTaxFeeById(Long id);

    /**
     * 批量删除税费
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteTaxFeeByIds(Long[] ids);
}
