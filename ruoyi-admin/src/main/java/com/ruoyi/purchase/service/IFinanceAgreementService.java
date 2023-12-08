package com.ruoyi.purchase.service;

import java.util.List;
import com.ruoyi.purchase.domain.FinanceAgreement;
import com.ruoyi.purchase.domain.FinanceAgreementWrapper;

/**
 * 融资协议Service接口
 * 
 * @author hongru
 * @date 2023-12-08
 */
public interface IFinanceAgreementService {
    FinanceAgreementWrapper wrapper(FinanceAgreement financeAgreement);

    /**
     * 查询融资协议
     * 
     * @param id 融资协议主键
     * @return 融资协议
     */
     FinanceAgreement selectFinanceAgreementById(Long id);

    /**
     * 查询融资协议列表
     * 
     * @param financeAgreement 融资协议
     * @return 融资协议集合
     */
     List<FinanceAgreement> selectFinanceAgreementList(FinanceAgreement financeAgreement);

    /**
     * 新增融资协议
     * 
     * @param financeAgreement 融资协议
     * @return 结果
     */
     FinanceAgreement insertFinanceAgreement(FinanceAgreement financeAgreement);

    /**
     * 修改融资协议
     * 
     * @param financeAgreement 融资协议
     * @return 结果
     */
     FinanceAgreement updateFinanceAgreement(FinanceAgreement financeAgreement);

    /**
     * 批量删除融资协议
     * 
     * @param ids 需要删除的融资协议主键集合
     * @return 结果
     */
     int deleteFinanceAgreementByIds(Long[] ids);

    /**
     * 删除融资协议信息
     * 
     * @param id 融资协议主键
     * @return 结果
     */
     int deleteFinanceAgreementById(Long id);
}
