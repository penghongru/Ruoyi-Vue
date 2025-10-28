package com.ruoyi.business.basic.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.business.basic.domain.BsTenantApprovalOrder;
import com.ruoyi.business.basic.domain.BsTenantApprovalOrderProcess;

/**
 * 租户审批单Service接口
 * 
 * @author hongru
 * @date 2025-01-14
 */
public interface IBsTenantApprovalOrderService {
    /**
     * 查询租户审批单
     * 
     * @param id 租户审批单主键
     * @return 租户审批单
     */
    BsTenantApprovalOrder selectBsTenantApprovalOrderById(Long id);

    /**
     * 查询租户审批单列表
     * 
     * @param bsTenantApprovalOrder 租户审批单
     * @return 租户审批单集合
     */
    List<BsTenantApprovalOrder> selectBsTenantApprovalOrderList(BsTenantApprovalOrder bsTenantApprovalOrder);

    /**
     * 新增租户审批单
     * 
     * @param bsTenantApprovalOrder 租户审批单
     * @return 结果
     */
    int insertBsTenantApprovalOrder(BsTenantApprovalOrder bsTenantApprovalOrder);

    /**
     * 修改租户审批单
     * 
     * @param bsTenantApprovalOrder 租户审批单
     * @return 结果
     */
    int updateBsTenantApprovalOrder(BsTenantApprovalOrder bsTenantApprovalOrder);

    /**
     * 批量删除租户审批单
     * 
     * @param ids 需要删除的租户审批单主键集合
     * @return 结果
     */
    int deleteBsTenantApprovalOrderByIds(Long[] ids);

    /**
     * 删除租户审批单信息
     * 
     * @param id 租户审批单主键
     * @return 结果
     */
    int deleteBsTenantApprovalOrderById(Long id);

    /**
     * 查询当前用户待审批的租户审批单列表
     *
     * @param userId 用户ID
     * @return 租户审批单集合
     */
    List<BsTenantApprovalOrder> selectPendingApprovalOrdersByUserId(Long userId);

    /**
     * 查询租户审批单流程列表
     *
     * @param approvalOrderId 租户审批单ID
     * @return 租户审批单流程集合
     */
    List<BsTenantApprovalOrderProcess> selectBsTenantApprovalOrderProcessByOrderId(Long approvalOrderId);

    /**
     * 根据审批类型和数据ID查询审批单
     *
     * @param approvalType 审批类型
     * @param beApprovalId 待审批数据ID
     * @return 租户审批单
     */
    BsTenantApprovalOrder selectBsTenantApprovalOrderByTypeAndDataId(String approvalType, Long beApprovalId);

    /**
     * 创建审批单
     *
     * @param approvalId 审批配置ID
     * @param approvalType 审批类型
     * @param beApprovalId 待审批数据ID
     * @param content 审批内容
     * @param data 审批数据
     * @param customerId 客户ID
     * @param customerName 客户名称
     * @param agentId 代理商ID
     * @param agentName 代理商名称
     * @return 结果
     */
    int createApprovalOrder(Long approvalId, String approvalType, Long beApprovalId, String content, String data, 
                           Long customerId, String customerName, Long agentId, String agentName);

    /**
     * 审批通过
     *
     * @param approvalOrderId 审批单ID
     * @return 结果
     */
    int agree(Long approvalOrderId);

    /**
     * 审批驳回
     *
     * @param approvalOrderId 审批单ID
     * @return 结果
     */
    int reject(Long approvalOrderId);

    /**
     * 审批通过（带意见）
     *
     * @param approvalOrderId 审批单ID
     * @param opinion 审批意见
     * @return 结果
     */
    int agreeWithOpinion(Long approvalOrderId, String opinion);

    /**
     * 审批驳回（带意见）
     *
     * @param approvalOrderId 审批单ID
     * @param opinion 审批意见
     * @return 结果
     */
    int rejectWithOpinion(Long approvalOrderId, String opinion);

    /**
     * 生成租户审批单编号
     *
     * @return 编号
     */
    String generateCode();

    /**
     * 根据审批类型获取可审批的数据列表
     *
     * @param approvalType 审批类型
     * @param keyword 搜索关键词
     * @return 数据列表
     */
    List<Map<String, Object>> getApprovalDataList(String approvalType, String keyword);

    /**
     * 更新审批单的数据和内容
     * 只更新状态为pending或processing的审批单
     *
     * @param approvalOrderId 审批单ID
     * @param data 审批数据
     * @param content 审批内容
     * @return 结果
     */
    int updateApprovalOrderData(Long approvalOrderId, String data, String content);
}
