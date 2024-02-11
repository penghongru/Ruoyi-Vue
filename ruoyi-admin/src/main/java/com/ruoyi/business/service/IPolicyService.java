package com.ruoyi.business.service;

import com.ruoyi.business.domain.Policy;
import com.ruoyi.business.domain.PolicyPdfImport;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

/**
 * 保单Service接口
 * 
 * @author hongru
 * @date 2024-01-04
 */
public interface IPolicyService {
    /**
     * 查询保单
     * 
     * @param policyId 保单主键
     * @return 保单
     */
     Policy selectPolicyByPolicyId(Long policyId);

    /**
     * 查询保单列表
     *
     * @param  policyIds
     * @return 保单集合
     */
    List<Policy> selectPolicyListByPolicyIds(Long[] policyIds);

    /**
     * 查询保单列表
     * 
     * @param policy 保单
     * @return 保单集合
     */
     List<Policy> selectPolicyList(Policy policy);

    /**
     * 新增保单
     * 
     * @param policy 保单
     * @return 结果
     */
     Policy insertPolicy(Policy policy);

    /**
     * 修改保单
     * 
     * @param policy 保单
     * @return 结果
     */
     Policy updatePolicy(Policy policy);

    /**
     * 批量删除保单
     * 
     * @param policyIds 需要删除的保单主键集合
     * @return 结果
     */
     int deletePolicyByPolicyIds(Long[] policyIds);

    /**
     * 删除保单信息
     * 
     * @param policyId 保单主键
     * @return 结果
     */
     int deletePolicyByPolicyId(Long policyId);

    /**
     * pdf 导入
     * @param pdfImport 导入信息
     * @return 导入条数
     */
    int importPdf(PolicyPdfImport pdfImport);

    boolean importPdf(List<MultipartFile> multipartFiles) throws IOException;

    List<Policy> customerPolicyList(Long customerId);
}
