package com.ruoyi.business.after.service;

import io.swagger.annotations.ApiModel;

/**
 * 审批权限判断服务接口
 * 
 * @author system
 * @date 2025-01-15
 */
@ApiModel(value = "审批权限判断服务")
public interface IApprovalPermissionService {

    /**
     * 判断当前用户是否可以审批维修单
     * 
     * @param repairBillId 维修单ID
     * @param auditStage 当前审批阶段 (audit1/audit2/audit3/audit4)
     * @return 是否可以审批
     */
    boolean canApproveRepairBill(Long repairBillId, String auditStage);

    /**
     * 判断当前用户是否可以审批配件申请单
     * 
     * @param partRequestBillId 配件申请单ID
     * @param approvalStage 当前审批阶段 (sales_review/service_review/finance_review/warehouse_out)
     * @return 是否可以审批
     */
    boolean canApprovePartRequestBill(Long partRequestBillId, String approvalStage);

    /**
     * 判断用户是否有指定角色权限
     * 
     * @param roleKey 角色权限字符
     * @return 是否有权限
     */
    boolean hasRolePermission(String roleKey);

    /**
     * 判断当前用户是否为设备的销售联系人
     * 
     * @param deviceId 设备ID
     * @return 是否为销售联系人
     */
    boolean isDeviceSalesContact(Long deviceId);
}
