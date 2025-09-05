package com.ruoyi.business.basic.service;

/**
 * 审批状态同步服务接口
 * 
 * @author hongru
 * @date 2025-01-14
 */
public interface IApprovalStatusSyncService {
    
    /**
     * 同步审批状态到基础数据记录
     * 
     * @param approvalType 审批类型
     * @param beApprovalId 待审批数据ID
     * @param approvalStatus 审批状态
     * @param approvalOrderId 审批单ID
     */
    void syncApprovalStatus(String approvalType, Long beApprovalId, String approvalStatus, Long approvalOrderId);
    
    /**
     * 审批通过时的回调处理
     * 
     * @param approvalType 审批类型
     * @param beApprovalId 待审批数据ID
     * @param approvalOrderId 审批单ID
     */
    void onApprovalApproved(String approvalType, Long beApprovalId, Long approvalOrderId);
    
    /**
     * 审批驳回时的回调处理
     * 
     * @param approvalType 审批类型
     * @param beApprovalId 待审批数据ID
     * @param approvalOrderId 审批单ID
     */
    void onApprovalRejected(String approvalType, Long beApprovalId, Long approvalOrderId);
}
