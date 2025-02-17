package com.ruoyi.business.approval.mapper;

import java.util.List;
import com.ruoyi.business.approval.domain.BsApprovalOrderProcess;

/**
 * 审批单流程Mapper接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface BsApprovalOrderProcessMapper {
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
     * 修改审批单流程
     * 
     * @param bsApprovalOrderProcess 审批单流程
     * @return 结果
     */
    int updateBsApprovalOrderProcess(BsApprovalOrderProcess bsApprovalOrderProcess);

    /**
     * 删除审批单流程
     * 
     * @param id 审批单流程主键
     * @return 结果
     */
    int deleteBsApprovalOrderProcessById(Long id);

    /**
     * 批量删除审批单流程
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsApprovalOrderProcessByIds(Long[] ids);
}
