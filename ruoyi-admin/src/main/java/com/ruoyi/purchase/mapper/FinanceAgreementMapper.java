package com.ruoyi.purchase.mapper;

import java.util.List;
import com.ruoyi.purchase.domain.FinanceAgreement;
import com.ruoyi.purchase.domain.FinanceAgreementExt;

/**
 * 融资协议Mapper接口
 * 
 * @author hongru
 * @date 2023-12-08
 */
public interface FinanceAgreementMapper {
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
     * @param id 融资协议主键
     * @return 结果
     */
     int deleteFinanceAgreementById(Long id);

    /**
     * 批量删除融资协议
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteFinanceAgreementByIds(Long[] ids);

    /**
     * 批量删除融资协议拓展费用
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteFinanceAgreementExtByAgreementIds(Long[] ids);
    
    /**
     * 批量新增融资协议拓展费用
     * 
     * @param financeAgreementExtList 融资协议拓展费用列表
     * @return 结果
     */
     int batchFinanceAgreementExt(List<FinanceAgreementExt> financeAgreementExtList);
    

    /**
     * 通过融资协议主键删除融资协议拓展费用信息
     * 
     * @param id 融资协议ID
     * @return 结果
     */
     int deleteFinanceAgreementExtByAgreementId(Long id);
}
