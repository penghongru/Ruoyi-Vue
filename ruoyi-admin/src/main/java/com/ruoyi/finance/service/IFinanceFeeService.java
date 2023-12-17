package com.ruoyi.finance.service;

import java.util.List;
import com.ruoyi.finance.domain.FinanceFee;
import com.ruoyi.finance.domain.FinanceFeeWrapper;

/**
 * 财务费用Service接口
 * 
 * @author hongru
 * @date 2023-12-18
 */
public interface IFinanceFeeService {
    FinanceFeeWrapper wrapper(FinanceFee receiveAccountDetail);

    /**
     * 查询财务费用
     * 
     * @param id 财务费用主键
     * @return 财务费用
     */
     FinanceFee selectFinanceFeeById(Long id);

    /**
     * 查询财务费用列表
     *
     * @param  ids
     * @return 财务费用集合
     */
    List<FinanceFee> selectFinanceFeeListByIds(Long[] ids);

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
     FinanceFee insertFinanceFee(FinanceFee financeFee);

    /**
     * 修改财务费用
     * 
     * @param financeFee 财务费用
     * @return 结果
     */
     FinanceFee updateFinanceFee(FinanceFee financeFee);

    /**
     * 批量删除财务费用
     * 
     * @param ids 需要删除的财务费用主键集合
     * @return 结果
     */
     int deleteFinanceFeeByIds(Long[] ids);

    /**
     * 删除财务费用信息
     * 
     * @param id 财务费用主键
     * @return 结果
     */
     int deleteFinanceFeeById(Long id);
}
