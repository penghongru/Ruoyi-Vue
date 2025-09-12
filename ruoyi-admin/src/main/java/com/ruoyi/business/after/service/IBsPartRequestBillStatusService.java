package com.ruoyi.business.after.service;

import com.ruoyi.business.after.domain.BsPartRequestBill;
import com.ruoyi.business.after.domain.BsPartRequestBillDetail;
import com.ruoyi.business.after.domain.BsPartRequestBillStatusLog;
import com.ruoyi.common.core.domain.AjaxResult;
import java.util.List;

/**
 * 配件申请单状态流转Service接口
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
public interface IBsPartRequestBillStatusService {

    /**
     * 销售审核 - 审核1
     * 故障设备所属渠道伙伴/终端客户的销售人员审批
     * 判断是否同意更换，审核故障描述，图片是否清晰
     * 
     * @param partRequestBillId 配件申请单ID
     * @param approved 是否通过（true-通过，false-驳回）
     * @param opinion 审核意见
     * @param faultDescription 故障描述
     * @param faultImages 故障图片（JSON格式）
     * @return 操作结果
     */
    AjaxResult salesReview(Long partRequestBillId, boolean approved, String opinion, 
                          String faultDescription, String faultImages);

    /**
     * 客服审核 - 审核2
     * 客服专员审批，在配件申请中添加配件明细
     * 
     * @param partRequestBillId 配件申请单ID
     * @param approved 是否通过（true-通过，false-驳回）
     * @param opinion 审核意见
     * @param partDetails 配件明细列表
     * @return 操作结果
     */
    AjaxResult serviceReview(Long partRequestBillId, boolean approved, String opinion, 
                           List<BsPartRequestBillDetail> partDetails);

    /**
     * 财务审核 - 审核3
     * 如果配件申请单的费用金额超过1000元，则需要财务人员审批
     * 如果低于1000元，则跳过该阶段审批
     * 
     * @param partRequestBillId 配件申请单ID
     * @param approved 是否通过（true-通过，false-驳回）
     * @param opinion 审核意见
     * @return 操作结果
     */
    AjaxResult financeReview(Long partRequestBillId, boolean approved, String opinion);

    /**
     * 配件出库
     * 需要配件库存管理员操作，进行配件出库
     * 
     * @param partRequestBillId 配件申请单ID
     * @param opinion 出库备注
     * @return 操作结果
     */
    AjaxResult warehouseOut(Long partRequestBillId, String opinion);

    /**
     * 驳回操作
     * 如果是审核1被驳回，则修改配件申请单状态为'已驳回'
     * 如果是后续流程被驳回，则返回上一流程
     * 
     * @param partRequestBillId 配件申请单ID
     * @param currentStage 当前审批阶段
     * @param opinion 驳回意见
     * @return 操作结果
     */
    AjaxResult rejectApplication(Long partRequestBillId, String currentStage, String opinion);

    /**
     * 获取配件申请单详情（包含明细和流转日志）
     * 
     * @param partRequestBillId 配件申请单ID
     * @return 配件申请单详情
     */
    AjaxResult getPartRequestBillDetail(Long partRequestBillId);

    /**
     * 获取配件申请单流转日志
     * 
     * @param partRequestBillId 配件申请单ID
     * @return 流转日志列表
     */
    List<BsPartRequestBillStatusLog> getStatusLogs(Long partRequestBillId);

    /**
     * 检查是否需要财务审核
     * 费用超过1000元需要财务审核
     * 
     * @param totalAmount 总费用
     * @return 是否需要财务审核
     */
    boolean needFinanceReview(java.math.BigDecimal totalAmount);

    /**
     * 获取下一个审批阶段
     * 
     * @param currentStage 当前阶段
     * @param totalAmount 总费用（用于判断是否需要财务审核）
     * @return 下一个审批阶段
     */
    String getNextStage(String currentStage, java.math.BigDecimal totalAmount);

    /**
     * 获取上一个审批阶段
     * 
     * @param currentStage 当前阶段
     * @return 上一个审批阶段
     */
    String getPreviousStage(String currentStage);

    /**
     * 记录状态流转日志
     * 
     * @param partRequestBill 配件申请单
     * @param fromStage 原阶段
     * @param toStage 目标阶段
     * @param fromStatus 原状态
     * @param toStatus 目标状态
     * @param operationType 操作类型
     * @param opinion 操作意见
     */
    void recordStatusLog(BsPartRequestBill partRequestBill, String fromStage, String toStage,
                        String fromStatus, String toStatus, String operationType, String opinion);

    /**
     * 计算配件明细总金额
     * 
     * @param partDetails 配件明细列表
     * @return 总金额
     */
    java.math.BigDecimal calculateTotalAmount(List<BsPartRequestBillDetail> partDetails);
}
