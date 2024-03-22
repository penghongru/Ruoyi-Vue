package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.Policy;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 保单Mapper接口
 * 
 * @author hongru
 * @date 2024-01-04
 */
public interface PolicyMapper {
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
     * @param policy 保单
     * @return 保单集合
     */
     List<Policy> selectPolicyList(Policy policy);

    /**
     * 查询保单列表
     *
     * @param  policyIds
     * @return 保单集合
     */
     List<Policy> selectPolicyListByPolicyIds(Long[] policyIds);

    /**
     * 新增保单
     * 
     * @param policy 保单
     * @return 结果
     */
     int insertPolicy(Policy policy);

    /**
     * 修改保单
     * 
     * @param policy 保单
     * @return 结果
     */
     int updatePolicy(Policy policy);

    /**
     * 删除保单
     * 
     * @param policyId 保单主键
     * @return 结果
     */
     int deletePolicyByPolicyId(Long policyId);

    /**
     * 批量删除保单
     * 
     * @param policyIds 需要删除的数据主键集合
     * @return 结果
     */
     int deletePolicyByPolicyIds(Long[] policyIds);

    List<Policy> selectCustomerPolicyList(
            @Param("phone") String phone,
            @Param("plate") String plate,
            @Param("licence") String licence);
}
