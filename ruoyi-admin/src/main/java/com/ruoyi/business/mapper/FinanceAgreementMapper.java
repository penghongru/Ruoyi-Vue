package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.FinanceAgreement;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 融资协议Mapper接口
 *
 * @author hongru
 * @date 2024-03-01
 */
public interface FinanceAgreementMapper {
    /**
     * 查询融资协议
     *
     * @param financeAgreementId 融资协议主键
     * @return 融资协议
     */
    FinanceAgreement selectFinanceAgreementByFinanceAgreementId(Long financeAgreementId);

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
     * 修改融资协议
     *
     * @param financeAgreement 融资协议
     * @return 结果
     */
    int updateFinanceAgreement(FinanceAgreement financeAgreement);

    /**
     * 删除融资协议
     *
     * @param financeAgreementId 融资协议主键
     * @return 结果
     */
    int deleteFinanceAgreementByFinanceAgreementId(Long financeAgreementId);

    /**
     * 批量删除融资协议
     *
     * @param financeAgreementIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteFinanceAgreementByFinanceAgreementIds(Long[] financeAgreementIds);

    List<FinanceAgreement> selectFinanceAgreementByPurchaseOrderId(@Param("purchaseOrderId") Long purchaseOrderId);
}
