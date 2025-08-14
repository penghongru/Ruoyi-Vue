package com.ruoyi.business.approval.service;

import java.util.List;
import com.ruoyi.business.approval.domain.BsApproval;

/**
 * 审批配置Service接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface IBsApprovalService {
    /**
     * 查询审批配置
     * 
     * @param id 审批配置主键
     * @return 审批配置
     */
    BsApproval selectBsApprovalById(Long id);

    /**
     * 查询审批配置列表
     * 
     * @param bsApproval 审批配置
     * @return 审批配置集合
     */
    List<BsApproval> selectBsApprovalList(BsApproval bsApproval);

    /**
     * 新增审批配置
     * 
     * @param bsApproval 审批配置
     * @return 结果
     */
    int insertBsApproval(BsApproval bsApproval);

    /**
     * 批量新增审批配置
     *
     * @param bsApprovalList 审批配置集合
     * @return 结果
     */
    int insertBsApprovalBatch(List<BsApproval> bsApprovalList);

    /**
     * 修改审批配置
     * 
     * @param bsApproval 审批配置
     * @return 结果
     */
    int updateBsApproval(BsApproval bsApproval);

    /**
     * 批量修改审批配置
     * 
     * @param bsApprovalList 审批配置集合
     * @return 结果
     */
    int updateBsApprovalBatch(List<BsApproval> bsApprovalList);

    /**
     * 批量删除审批配置
     * 
     * @param ids 需要删除的审批配置主键集合
     * @return 结果
     */
    int deleteBsApprovalByIds(Long[] ids);

    /**
     * 删除审批配置信息
     *
     * @param id 审批配置主键
     * @return 结果
     */
    int deleteBsApprovalById(Long id);

    /**
     * 更新审批配置状态
     *
     * @param id 审批配置主键
     * @param status 状态
     * @return 结果
     */
    int updateBsApprovalStatus(Long id, String status);
}
