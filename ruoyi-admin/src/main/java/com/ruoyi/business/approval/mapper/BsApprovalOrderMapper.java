package com.ruoyi.business.approval.mapper;

import java.util.List;
import com.ruoyi.business.approval.domain.BsApprovalOrder;
import com.ruoyi.business.approval.domain.BsApprovalOrderProcess;

/**
 * 审批单Mapper接口
 * 
 * @author hongru
 * @date 2025-04-04
 */
public interface BsApprovalOrderMapper {
    /**
     * 查询审批单
     * 
     * @param id 审批单主键
     * @return 审批单
     */
    BsApprovalOrder selectBsApprovalOrderById(Long id);

    /**
     * 查询审批单列表
     * 
     * @param bsApprovalOrder 审批单
     * @return 审批单集合
     */
    List<BsApprovalOrder> selectBsApprovalOrderList(BsApprovalOrder bsApprovalOrder);

    /**
     * 新增审批单
     * 
     * @param bsApprovalOrder 审批单
     * @return 结果
     */
    int insertBsApprovalOrder(BsApprovalOrder bsApprovalOrder);

    /**
     * 修改审批单
     * 
     * @param bsApprovalOrder 审批单
     * @return 结果
     */
    int updateBsApprovalOrder(BsApprovalOrder bsApprovalOrder);

    /**
     * 删除审批单
     * 
     * @param id 审批单主键
     * @return 结果
     */
    int deleteBsApprovalOrderById(Long id);

    /**
     * 批量删除审批单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsApprovalOrderByIds(Long[] ids);

    /**
     * 批量删除审批单流程
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsApprovalOrderProcessByApprovalOrderIds(Long[] ids);
    
    /**
     * 批量新增审批单流程
     * 
     * @param bsApprovalOrderProcessList 审批单流程列表
     * @return 结果
     */
    int batchBsApprovalOrderProcess(List<BsApprovalOrderProcess> bsApprovalOrderProcessList);
    

    /**
     * 通过审批单主键删除审批单流程信息
     * 
     * @param id 审批单ID
     * @return 结果
     */
    int deleteBsApprovalOrderProcessByApprovalOrderId(Long id);
}
