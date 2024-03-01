package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.FinanceFee;

import java.util.List;

/**
 * 财务费用Mapper接口
 * 
 * @author hongru
 * @date 2024-03-01
 */
public interface FinanceFeeMapper {
    /**
     * 查询财务费用
     * 
     * @param financeFeeId 财务费用主键
     * @return 财务费用
     */
    FinanceFee selectFinanceFeeByFinanceFeeId(Long financeFeeId);

    /**
     * 查询财务费用列表
     * 
     * @param financeFee 财务费用
     * @return 财务费用集合
     */
    List<FinanceFee> selectFinanceFeeList(FinanceFee financeFee);

    /**
     * 新增财务费用
     * 
     * @param financeFee 财务费用
     * @return 结果
     */
    int insertFinanceFee(FinanceFee financeFee);

    /**
     * 修改财务费用
     * 
     * @param financeFee 财务费用
     * @return 结果
     */
    int updateFinanceFee(FinanceFee financeFee);

    /**
     * 删除财务费用
     * 
     * @param financeFeeId 财务费用主键
     * @return 结果
     */
    int deleteFinanceFeeByFinanceFeeId(Long financeFeeId);

    /**
     * 批量删除财务费用
     * 
     * @param financeFeeIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteFinanceFeeByFinanceFeeIds(Long[] financeFeeIds);
}
