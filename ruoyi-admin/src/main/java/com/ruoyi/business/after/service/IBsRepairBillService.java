package com.ruoyi.business.after.service;

import java.util.List;
import com.ruoyi.business.after.domain.BsRepairBill;
import com.ruoyi.business.after.domain.BsPartRequestBill;

/**
 * 维修单Service接口
 * 
 * @author hongru
 * @date 2025-04-15
 */
public interface IBsRepairBillService {
    /**
     * 查询维修单
     * 
     * @param id 维修单主键
     * @return 维修单
     */
    BsRepairBill selectBsRepairBillById(Long id);

    /**
     * 查询维修单列表
     * 
     * @param bsRepairBill 维修单
     * @return 维修单集合
     */
    List<BsRepairBill> selectBsRepairBillList(BsRepairBill bsRepairBill);

    /**
     * 新增维修单
     * 
     * @param bsRepairBill 维修单
     * @return 结果
     */
    int insertBsRepairBill(BsRepairBill bsRepairBill);

    /**
     * 批量新增维修单
     *
     * @param bsRepairBillList 维修单集合
     * @return 结果
     */
    int insertBsRepairBillBatch(List<BsRepairBill> bsRepairBillList);

    /**
     * 修改维修单
     * 
     * @param bsRepairBill 维修单
     * @return 结果
     */
    int updateBsRepairBill(BsRepairBill bsRepairBill);

    /**
     * 批量修改维修单
     * 
     * @param bsRepairBillList 维修单集合
     * @return 结果
     */
    int updateBsRepairBillBatch(List<BsRepairBill> bsRepairBillList);

    /**
     * 批量删除维修单
     * 
     * @param ids 需要删除的维修单主键集合
     * @return 结果
     */
    int deleteBsRepairBillByIds(Long[] ids);

    /**
     * 删除维修单信息
     *
     * @param id 维修单主键
     * @return 结果
     */
    int deleteBsRepairBillById(Long id);

    // ==================== 维修单状态流转相关接口 ====================

    /**
     * 维修单取消操作
     * 状态：待派工 → 已取消
     *
     * @param repairBillId 维修单ID
     * @param reason 取消原因
     * @return 结果
     */
    int cancelRepairBill(Long repairBillId, String reason);

    /**
     * 创建配件申请单
     * 状态：待派工 → 配件申请中
     *
     * @param repairBillId 维修单ID
     * @param partRequestBill 配件申请单信息
     * @return 结果
     */
    int createPartRequest(Long repairBillId, BsPartRequestBill partRequestBill);

    /**
     * 配件申请成功确认
     * 状态：配件申请中 → 已派工
     *
     * @param repairBillId 维修单ID
     * @return 结果
     */
    int confirmPartRequestSuccess(Long repairBillId);

    /**
     * 维修单派工操作
     * 根据派工对象不同执行不同流程
     *
     * @param repairBillId 维修单ID
     * @param dispatchType 派工类型：customer-客户员工，beiteng-贝腾
     * @param targetUserId 目标用户ID
     * @param targetUserName 目标用户名称
     * @return 结果
     */
    int dispatchRepairBill(Long repairBillId, String dispatchType, Long targetUserId, String targetUserName);

    /**
     * 客户派工审批完成确认
     * 状态：已派工 → 维修实施中
     *
     * @param repairBillId 维修单ID
     * @return 结果
     */
    int confirmCustomerDispatchApproval(Long repairBillId);

    /**
     * 再维修单固定审批流程 - 审核1
     * 销售人员审批
     *
     * @param repairBillId 维修单ID
     * @param approved 是否通过
     * @param opinion 审批意见
     * @return 结果
     */
    int auditStage1(Long repairBillId, boolean approved, String opinion);

    /**
     * 再维修单固定审批流程 - 审核2
     * 客服专员审核，需录入派工费用金额
     *
     * @param repairBillId 维修单ID
     * @param approved 是否通过
     * @param opinion 审批意见
     * @param repairAmount 派工费用金额
     * @return 结果
     */
    int auditStage2(Long repairBillId, boolean approved, String opinion, Double repairAmount);

    /**
     * 再维修单固定审批流程 - 审核3
     * 生产助理审核，需录入维修人员信息
     *
     * @param repairBillId 维修单ID
     * @param approved 是否通过
     * @param opinion 审批意见
     * @param repairEngineerId 维修工程师ID
     * @param repairEngineerName 维修工程师姓名
     * @return 结果
     */
    int auditStage3(Long repairBillId, boolean approved, String opinion, Long repairEngineerId, String repairEngineerName);

    /**
     * 再维修单固定审批流程 - 审核4
     * 生产中心负责人审核
     * 状态：已派工 → 维修实施中
     *
     * @param repairBillId 维修单ID
     * @param approved 是否通过
     * @param opinion 审批意见
     * @return 结果
     */
    int auditStage4(Long repairBillId, boolean approved, String opinion);

    /**
     * 维修完成
     * 状态：维修实施中 → 客户验收
     *
     * @param repairBillId 维修单ID
     * @param solveMethod 解决方案
     * @param solveImg 解决图片
     * @return 结果
     */
    int completeRepair(Long repairBillId, String solveMethod, String solveImg);

    /**
     * 客户验收
     *
     * @param repairBillId 维修单ID
     * @param accepted 是否验收通过
     * @param checkRate 验收评分
     * @param checkDescription 验收描述
     * @param rejectionReason 验收失败原因（验收不通过时必填）
     * @return 结果
     */
    int customerAcceptance(Long repairBillId, boolean accepted, Double checkRate, String checkDescription, String rejectionReason);

    /**
     * 通过故障单创建维修单
     *
     * @param faultBillId 故障单ID
     * @return 维修单ID
     */
    Long createRepairBillFromFault(Long faultBillId);
}
