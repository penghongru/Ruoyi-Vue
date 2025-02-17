package com.ruoyi.business.approval.service;

import java.util.List;
import com.ruoyi.business.approval.domain.BsApprovalOrderProcess;

/**
 * 审批单流程Service接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface IBsApprovalOrderProcessService {
    /**
     * 查询审批单流程
     * 
     * @param id 审批单流程主键
     * @return 审批单流程
     */
    BsApprovalOrderProcess selectBsApprovalOrderProcessById(Long id);

    /**
     * 查询审批单流程列表
     * 
     * @param bsApprovalOrderProcess 审批单流程
     * @return 审批单流程集合
     */
    List<BsApprovalOrderProcess> selectBsApprovalOrderProcessList(BsApprovalOrderProcess bsApprovalOrderProcess);

    /**
     * 新增审批单流程
     * 
     * @param bsApprovalOrderProcess 审批单流程
     * @return 结果
     */
    int insertBsApprovalOrderProcess(BsApprovalOrderProcess bsApprovalOrderProcess);

    /**
     * 批量新增审批单流程
     *
     * @param bsApprovalOrderProcessList 审批单流程集合
     * @return 结果
     */
    int insertBsApprovalOrderProcessBatch(List<BsApprovalOrderProcess> bsApprovalOrderProcessList);

    /**
     * 修改审批单流程
     * 
     * @param bsApprovalOrderProcess 审批单流程
     * @return 结果
     */
    int updateBsApprovalOrderProcess(BsApprovalOrderProcess bsApprovalOrderProcess);

    /**
     * 批量修改审批单流程
     * 
     * @param bsApprovalOrderProcessList 审批单流程集合
     * @return 结果
     */
    int updateBsApprovalOrderProcessBatch(List<BsApprovalOrderProcess> bsApprovalOrderProcessList);

    /**
     * 批量删除审批单流程
     * 
     * @param ids 需要删除的审批单流程主键集合
     * @return 结果
     */
    int deleteBsApprovalOrderProcessByIds(Long[] ids);

    /**
     * 删除审批单流程信息
     * 
     * @param id 审批单流程主键
     * @return 结果
     */
    int deleteBsApprovalOrderProcessById(Long id);
}
