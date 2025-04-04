package com.ruoyi.business.approval.service;

import java.util.List;
import com.ruoyi.business.approval.domain.BsApprovalOrder;

/**
 * 审批单Service接口
 * 
 * @author hongru
 * @date 2025-04-04
 */
public interface IBsApprovalOrderService {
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
     * 批量新增审批单
     *
     * @param bsApprovalOrderList 审批单集合
     * @return 结果
     */
    int insertBsApprovalOrderBatch(List<BsApprovalOrder> bsApprovalOrderList);

    /**
     * 修改审批单
     * 
     * @param bsApprovalOrder 审批单
     * @return 结果
     */
    int updateBsApprovalOrder(BsApprovalOrder bsApprovalOrder);

    /**
     * 批量修改审批单
     * 
     * @param bsApprovalOrderList 审批单集合
     * @return 结果
     */
    int updateBsApprovalOrderBatch(List<BsApprovalOrder> bsApprovalOrderList);

    /**
     * 批量删除审批单
     * 
     * @param ids 需要删除的审批单主键集合
     * @return 结果
     */
    int deleteBsApprovalOrderByIds(Long[] ids);

    /**
     * 删除审批单信息
     * 
     * @param id 审批单主键
     * @return 结果
     */
    int deleteBsApprovalOrderById(Long id);

    String agree(Long approvalOrderId);

    String reject(Long approvalOrderId);
}
