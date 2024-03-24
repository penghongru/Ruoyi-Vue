package com.ruoyi.business.service;

import com.ruoyi.business.domain.FinanceAgreement;
import com.ruoyi.business.domain.response.FinanceAgreementWrapper;

import java.util.List;

/**
 * 融资协议Service接口
 *
 * @author hongru
 * @date 2024-03-01
 */
public interface IFinanceAgreementService {
    /**
     * 查询融资协议
     *
     * @param financeAgreementId 融资协议主键
     * @return 融资协议
     */
    FinanceAgreementWrapper selectFinanceAgreementByFinanceAgreementId(Long financeAgreementId);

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
    int insertFinanceAgreement(FinanceAgreement financeAgreement);

    /**
     * 批量新增融资协议
     *
     * @param financeAgreementList 融资协议集合
     * @return 结果
     */
    int insertFinanceAgreementBatch(List<FinanceAgreement> financeAgreementList);

    /**
     * 修改融资协议
     *
     * @param financeAgreement 融资协议
     * @return 结果
     */
    int updateFinanceAgreement(FinanceAgreement financeAgreement);

    /**
     * 批量修改融资协议
     *
     * @param financeAgreementList 融资协议集合
     * @return 结果
     */
    int updateFinanceAgreementBatch(List<FinanceAgreement> financeAgreementList);

    /**
     * 批量删除融资协议
     *
     * @param financeAgreementIds 需要删除的融资协议主键集合
     * @return 结果
     */
    int deleteFinanceAgreementByFinanceAgreementIds(Long[] financeAgreementIds);

    /**
     * 删除融资协议信息
     *
     * @param financeAgreementId 融资协议主键
     * @return 结果
     */
    int deleteFinanceAgreementByFinanceAgreementId(Long financeAgreementId);
}
