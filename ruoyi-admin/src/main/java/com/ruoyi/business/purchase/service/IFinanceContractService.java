package com.ruoyi.business.purchase.service;

import java.util.List;
import com.ruoyi.business.purchase.domain.FinanceContract;

/**
 * 融资协议Service接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface IFinanceContractService {
    /**
     * 查询融资协议
     * 
     * @param id 融资协议主键
     * @return 融资协议
     */
    FinanceContract selectFinanceContractById(Long id);

    /**
     * 查询融资协议列表
     * 
     * @param financeContract 融资协议
     * @return 融资协议集合
     */
    List<FinanceContract> selectFinanceContractList(FinanceContract financeContract);

    /**
     * 新增融资协议
     * 
     * @param financeContract 融资协议
     * @return 结果
     */
    int insertFinanceContract(FinanceContract financeContract);

    /**
     * 批量新增融资协议
     *
     * @param financeContractList 融资协议集合
     * @return 结果
     */
    int insertFinanceContractBatch(List<FinanceContract> financeContractList);

    /**
     * 修改融资协议
     * 
     * @param financeContract 融资协议
     * @return 结果
     */
    int updateFinanceContract(FinanceContract financeContract);

    /**
     * 批量修改融资协议
     * 
     * @param financeContractList 融资协议集合
     * @return 结果
     */
    int updateFinanceContractBatch(List<FinanceContract> financeContractList);

    /**
     * 批量删除融资协议
     * 
     * @param ids 需要删除的融资协议主键集合
     * @return 结果
     */
    int deleteFinanceContractByIds(Long[] ids);

    /**
     * 删除融资协议信息
     * 
     * @param id 融资协议主键
     * @return 结果
     */
    int deleteFinanceContractById(Long id);
}
