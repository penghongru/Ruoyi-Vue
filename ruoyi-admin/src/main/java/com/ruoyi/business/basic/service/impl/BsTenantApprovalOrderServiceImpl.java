package com.ruoyi.business.basic.service.impl;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.basic.domain.BsTenantApproval;
import com.ruoyi.business.basic.domain.BsTenantApprovalOrder;
import com.ruoyi.business.basic.domain.BsTenantApprovalOrderProcess;
import com.ruoyi.business.basic.domain.BsTenantApprovalStep;
import com.ruoyi.business.basic.mapper.BsTenantApprovalMapper;
import com.ruoyi.business.basic.mapper.BsTenantApprovalOrderMapper;
import com.ruoyi.business.basic.service.IBsTenantApprovalOrderService;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.SecurityUtils;

/**
 * 租户审批单Service业务层处理
 * 
 * @author hongru
 * @date 2025-01-14
 */
@Service
public class BsTenantApprovalOrderServiceImpl implements IBsTenantApprovalOrderService {
    @Resource
    private BsTenantApprovalOrderMapper bsTenantApprovalOrderMapper;
    
    @Resource
    private BsTenantApprovalMapper bsTenantApprovalMapper;

    /**
     * 查询租户审批单
     * 
     * @param id 租户审批单主键
     * @return 租户审批单
     */
    @Override
    public BsTenantApprovalOrder selectBsTenantApprovalOrderById(Long id) {
        BsTenantApprovalOrder order = bsTenantApprovalOrderMapper.selectBsTenantApprovalOrderById(id);
        if (order != null) {
            // 查询流程信息
            List<BsTenantApprovalOrderProcess> processList = bsTenantApprovalOrderMapper.selectBsTenantApprovalOrderProcessByOrderId(id);
            order.setBsTenantApprovalOrderProcessList(processList);
        }
        return order;
    }

    /**
     * 查询租户审批单列表
     * 
     * @param bsTenantApprovalOrder 租户审批单
     * @return 租户审批单
     */
    @Override
    public List<BsTenantApprovalOrder> selectBsTenantApprovalOrderList(BsTenantApprovalOrder bsTenantApprovalOrder) {
        return bsTenantApprovalOrderMapper.selectBsTenantApprovalOrderList(bsTenantApprovalOrder);
    }

    /**
     * 新增租户审批单
     * 
     * @param bsTenantApprovalOrder 租户审批单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsTenantApprovalOrder(BsTenantApprovalOrder bsTenantApprovalOrder) {
        // 生成审批单编号
        if (StringUtils.isEmpty(bsTenantApprovalOrder.getCode())) {
            bsTenantApprovalOrder.setCode(generateCode());
        }
        
        int rows = bsTenantApprovalOrderMapper.insertBsTenantApprovalOrder(bsTenantApprovalOrder);
        insertBsTenantApprovalOrderProcess(bsTenantApprovalOrder);
        return rows;
    }

    /**
     * 修改租户审批单
     * 
     * @param bsTenantApprovalOrder 租户审批单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBsTenantApprovalOrder(BsTenantApprovalOrder bsTenantApprovalOrder) {
        bsTenantApprovalOrderMapper.deleteBsTenantApprovalOrderProcessByOrderId(bsTenantApprovalOrder.getId());
        insertBsTenantApprovalOrderProcess(bsTenantApprovalOrder);
        return bsTenantApprovalOrderMapper.updateBsTenantApprovalOrder(bsTenantApprovalOrder);
    }

    /**
     * 批量删除租户审批单
     * 
     * @param ids 需要删除的租户审批单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsTenantApprovalOrderByIds(Long[] ids) {
        bsTenantApprovalOrderMapper.deleteBsTenantApprovalOrderProcessByOrderIds(ids);
        return bsTenantApprovalOrderMapper.deleteBsTenantApprovalOrderByIds(ids);
    }

    /**
     * 删除租户审批单信息
     * 
     * @param id 租户审批单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsTenantApprovalOrderById(Long id) {
        bsTenantApprovalOrderMapper.deleteBsTenantApprovalOrderProcessByOrderId(id);
        return bsTenantApprovalOrderMapper.deleteBsTenantApprovalOrderById(id);
    }

    /**
     * 查询当前用户待审批的租户审批单列表
     *
     * @param userId 用户ID
     * @return 租户审批单集合
     */
    @Override
    public List<BsTenantApprovalOrder> selectPendingApprovalOrdersByUserId(Long userId) {
        return bsTenantApprovalOrderMapper.selectPendingApprovalOrdersByUserId(userId);
    }

    /**
     * 查询租户审批单流程列表
     *
     * @param approvalOrderId 租户审批单ID
     * @return 租户审批单流程集合
     */
    @Override
    public List<BsTenantApprovalOrderProcess> selectBsTenantApprovalOrderProcessByOrderId(Long approvalOrderId) {
        return bsTenantApprovalOrderMapper.selectBsTenantApprovalOrderProcessByOrderId(approvalOrderId);
    }

    /**
     * 根据审批类型和数据ID查询审批单
     *
     * @param approvalType 审批类型
     * @param beApprovalId 待审批数据ID
     * @return 租户审批单
     */
    @Override
    public BsTenantApprovalOrder selectBsTenantApprovalOrderByTypeAndDataId(String approvalType, Long beApprovalId) {
        return bsTenantApprovalOrderMapper.selectBsTenantApprovalOrderByTypeAndDataId(approvalType, beApprovalId);
    }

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
    @Transactional
    @Override
    public int createApprovalOrder(Long approvalId, String approvalType, Long beApprovalId, String content, String data,
                                  Long customerId, String customerName, Long agentId, String agentName) {
        // 查询审批配置
        BsTenantApproval approval = bsTenantApprovalMapper.selectBsTenantApprovalById(approvalId);
        if (approval == null) {
            throw new RuntimeException("审批配置不存在");
        }

        // 创建审批单
        BsTenantApprovalOrder order = new BsTenantApprovalOrder();
        order.setCode(generateCode());
        order.setApprovalId(approvalId);
        order.setApprovalName(approval.getName());
        order.setApprovalType(approvalType);
        order.setBeApprovalId(beApprovalId);
        order.setContent(content);
        order.setData(data);
        order.setCustomerId(customerId);
        order.setCustomerName(customerName);
        order.setAgentId(agentId);
        order.setAgentName(agentName);
        order.setStatus("pending");
        order.setApplierId(SecurityUtils.getUserId());
        order.setApplierName(SecurityUtils.getUsername());
        order.setApplyTime(new Date());
        order.setPreApprovalCount(0);
        order.setCreateBy(SecurityUtils.getUsername());
        order.setCreateTime(new Date());

        // 查询审批步骤，创建流程
        List<BsTenantApprovalStep> stepList = approval.getBsTenantApprovalStepList();
        if (stepList != null && !stepList.isEmpty()) {
            // 设置第一个审批人为当前审批人
            BsTenantApprovalStep firstStep = stepList.get(0);
            order.setCurrentApprovalPeopleId(firstStep.getApprovalPeopleId());
            order.setCurrentApprovalPeopleName(firstStep.getApprovalPeopleName());
            order.setCurrentProcessName(firstStep.getName());
        }

        int result = bsTenantApprovalOrderMapper.insertBsTenantApprovalOrder(order);
        
        // 创建流程记录
        if (stepList != null && !stepList.isEmpty()) {
            for (BsTenantApprovalStep step : stepList) {
                BsTenantApprovalOrderProcess process = new BsTenantApprovalOrderProcess();
                process.setApprovalOrderId(order.getId());
                process.setStepId(step.getId());
                process.setName(step.getName());
                process.setApprovalPeopleId(step.getApprovalPeopleId());
                process.setApprovalPeopleName(step.getApprovalPeopleName());
                process.setSortWeight(step.getSortWeight());
                process.setStatus("pending");
                process.setCreateBy(SecurityUtils.getUsername());
                process.setCreateTime(new Date());
                
                order.getBsTenantApprovalOrderProcessList().add(process);
            }
            insertBsTenantApprovalOrderProcess(order);
        }

        return result;
    }

    /**
     * 审批通过
     *
     * @param approvalOrderId 审批单ID
     * @return 结果
     */
    @Override
    public int agree(Long approvalOrderId) {
        return agreeWithOpinion(approvalOrderId, "同意");
    }

    /**
     * 审批驳回
     *
     * @param approvalOrderId 审批单ID
     * @return 结果
     */
    @Override
    public int reject(Long approvalOrderId) {
        return rejectWithOpinion(approvalOrderId, "驳回");
    }

    /**
     * 审批通过（带意见）
     *
     * @param approvalOrderId 审批单ID
     * @param opinion 审批意见
     * @return 结果
     */
    @Transactional
    @Override
    public int agreeWithOpinion(Long approvalOrderId, String opinion) {
        BsTenantApprovalOrder order = selectBsTenantApprovalOrderById(approvalOrderId);
        if (order == null) {
            throw new RuntimeException("审批单不存在");
        }

        Long currentUserId = SecurityUtils.getUserId();
        if (!currentUserId.equals(order.getCurrentApprovalPeopleId())) {
            throw new RuntimeException("您不是当前审批人，无法执行此操作");
        }

        // 更新当前流程状态
        List<BsTenantApprovalOrderProcess> processList = order.getBsTenantApprovalOrderProcessList();
        BsTenantApprovalOrderProcess currentProcess = null;
        BsTenantApprovalOrderProcess nextProcess = null;
        
        for (int i = 0; i < processList.size(); i++) {
            BsTenantApprovalOrderProcess process = processList.get(i);
            if (currentUserId.equals(process.getApprovalPeopleId()) && "pending".equals(process.getStatus())) {
                currentProcess = process;
                currentProcess.setStatus("approved");
                currentProcess.setApprovalTime(new Date());
                currentProcess.setApprovalOpinion(opinion);
                
                // 查找下一个流程
                if (i + 1 < processList.size()) {
                    nextProcess = processList.get(i + 1);
                }
                break;
            }
        }

        if (currentProcess == null) {
            throw new RuntimeException("未找到当前审批流程");
        }

        // 更新审批单状态
        order.setPreApprovalCount(order.getPreApprovalCount() + 1);
        
        if (nextProcess != null) {
            // 还有下一步审批
            order.setCurrentProcessId(nextProcess.getId());
            order.setCurrentProcessName(nextProcess.getName());
            order.setCurrentApprovalPeopleId(nextProcess.getApprovalPeopleId());
            order.setCurrentApprovalPeopleName(nextProcess.getApprovalPeopleName());
            order.setStatus("processing");
        } else {
            // 审批完成
            order.setCurrentProcessId(null);
            order.setCurrentProcessName(null);
            order.setCurrentApprovalPeopleId(null);
            order.setCurrentApprovalPeopleName(null);
            order.setStatus("approved");
        }

        return bsTenantApprovalOrderMapper.updateBsTenantApprovalOrderCurrentProcess(order);
    }

    /**
     * 审批驳回（带意见）
     *
     * @param approvalOrderId 审批单ID
     * @param opinion 审批意见
     * @return 结果
     */
    @Transactional
    @Override
    public int rejectWithOpinion(Long approvalOrderId, String opinion) {
        BsTenantApprovalOrder order = selectBsTenantApprovalOrderById(approvalOrderId);
        if (order == null) {
            throw new RuntimeException("审批单不存在");
        }

        Long currentUserId = SecurityUtils.getUserId();
        if (!currentUserId.equals(order.getCurrentApprovalPeopleId())) {
            throw new RuntimeException("您不是当前审批人，无法执行此操作");
        }

        // 更新当前流程状态
        List<BsTenantApprovalOrderProcess> processList = order.getBsTenantApprovalOrderProcessList();
        for (BsTenantApprovalOrderProcess process : processList) {
            if (currentUserId.equals(process.getApprovalPeopleId()) && "pending".equals(process.getStatus())) {
                process.setStatus("rejected");
                process.setApprovalTime(new Date());
                process.setApprovalOpinion(opinion);
                break;
            }
        }

        // 更新审批单状态为驳回
        order.setStatus("rejected");
        order.setCurrentProcessId(null);
        order.setCurrentProcessName(null);
        order.setCurrentApprovalPeopleId(null);
        order.setCurrentApprovalPeopleName(null);

        return bsTenantApprovalOrderMapper.updateBsTenantApprovalOrderCurrentProcess(order);
    }

    /**
     * 生成租户审批单编号
     *
     * @return 编号
     */
    @Override
    public String generateCode() {
        String prefix = "TAO" + new SimpleDateFormat("yyyyMMdd").format(new Date());
        String maxCode = bsTenantApprovalOrderMapper.selectMaxCodeByPrefix(prefix);
        
        if (StringUtils.isEmpty(maxCode)) {
            return prefix + "001";
        } else {
            String numberPart = maxCode.substring(prefix.length());
            int nextNumber = Integer.parseInt(numberPart) + 1;
            return prefix + String.format("%03d", nextNumber);
        }
    }

    /**
     * 新增租户审批单流程信息
     * 
     * @param bsTenantApprovalOrder 租户审批单对象
     */
    public void insertBsTenantApprovalOrderProcess(BsTenantApprovalOrder bsTenantApprovalOrder) {
        List<BsTenantApprovalOrderProcess> bsTenantApprovalOrderProcessList = bsTenantApprovalOrder.getBsTenantApprovalOrderProcessList();
        Long id = bsTenantApprovalOrder.getId();
        if (StringUtils.isNotNull(bsTenantApprovalOrderProcessList)) {
            List<BsTenantApprovalOrderProcess> list = bsTenantApprovalOrderProcessList;
            for (BsTenantApprovalOrderProcess bsTenantApprovalOrderProcess : list) {
                bsTenantApprovalOrderProcess.setApprovalOrderId(id);
            }
            if (list.size() > 0) {
                bsTenantApprovalOrderMapper.batchBsTenantApprovalOrderProcess(list);
            }
        }
    }
}
