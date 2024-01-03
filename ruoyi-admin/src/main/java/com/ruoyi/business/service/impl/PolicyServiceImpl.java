package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.Policy;
import com.ruoyi.business.mapper.PolicyMapper;
import com.ruoyi.business.service.IPolicyService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 保单Service业务层处理
 * 
 * @author hongru
 * @date 2024-01-04
 */
@Service
public class PolicyServiceImpl implements IPolicyService {
    @Resource
    private PolicyMapper policyMapper;

    /**
     * 查询保单
     * 
     * @param policyId 保单主键
     * @return 保单
     */
    @Override
    public Policy selectPolicyByPolicyId(Long policyId) {
        return policyMapper.selectPolicyByPolicyId(policyId);
    }

    /**
     * 查询保单列表
     * 
     * @param policy 保单
     * @return 保单
     */
    @Override
    public List<Policy> selectPolicyList(Policy policy) {
        return policyMapper.selectPolicyList(policy);
    }


    /**
     * 查询保单列表
     *
     * @param  policyIds
     * @return 保单集合
     */
    @Override
    public List<Policy> selectPolicyListByPolicyIds(Long[] policyIds){
        return policyMapper.selectPolicyListByPolicyIds(policyIds);
    }

    /**
     * 新增保单
     * 
     * @param policy 保单
     * @return 结果
     */
    @Override
    public Policy insertPolicy(Policy policy) {
        policy.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        policy.setCreateTime(DateUtils.getNowDate());
        policy.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        policy.setUpdateTime(DateUtils.getNowDate());
        policyMapper.insertPolicy(policy);
        return policy;
    }

    /**
     * 修改保单
     * 
     * @param policy 保单
     * @return 结果
     */
    @Override
    public Policy updatePolicy(Policy policy) {
        policy.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        policy.setUpdateTime(DateUtils.getNowDate());
        policyMapper.updatePolicy(policy);
        return policy;
    }

    /**
     * 批量删除保单
     * 
     * @param policyIds 需要删除的保单主键
     * @return 结果
     */
    @Override
    public int deletePolicyByPolicyIds(Long[] policyIds) {
        return policyMapper.deletePolicyByPolicyIds(policyIds);
    }

    /**
     * 删除保单信息
     * 
     * @param policyId 保单主键
     * @return 结果
     */
    @Override
    public int deletePolicyByPolicyId(Long policyId) {
        return policyMapper.deletePolicyByPolicyId(policyId);
    }
}
