package com.ruoyi.business.basic.service.impl;

import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;
import java.util.Objects;
import java.util.Collections;
import javax.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.basic.domain.BsTenantApproval;
import com.ruoyi.business.basic.domain.BsTenantApprovalOrder;
import com.ruoyi.business.basic.domain.BsTenantApprovalOrderProcess;
import com.ruoyi.business.basic.domain.BsTenantApprovalStep;
import com.ruoyi.business.basic.mapper.BsTenantApprovalMapper;
import com.ruoyi.business.basic.mapper.BsTenantApprovalOrderMapper;
import com.ruoyi.business.basic.service.IBsTenantApprovalOrderService;
import com.ruoyi.business.basic.service.IBsTenantApprovalService;
import com.ruoyi.business.basic.service.IApprovalStatusSyncService;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.core.domain.entity.SysUser;

/**
 * 租户审批单Service业务层处理
 * 
 * @author hongru
 * @date 2025-01-14
 */
@Service
public class BsTenantApprovalOrderServiceImpl implements IBsTenantApprovalOrderService {

    private static final Logger log = LoggerFactory.getLogger(BsTenantApprovalOrderServiceImpl.class);

    @Resource
    private BsTenantApprovalOrderMapper bsTenantApprovalOrderMapper;

    @Resource
    private BsTenantApprovalMapper bsTenantApprovalMapper;

    @Resource
    private IBsTenantApprovalService tenantApprovalService;

    @Resource
    private IApprovalStatusSyncService approvalStatusSyncService;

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

        // 设置基本信息
        bsTenantApprovalOrder.setStatus("processing");
        bsTenantApprovalOrder.setApplyTime(DateUtils.getNowDate());
        bsTenantApprovalOrder.setApplierId(SecurityUtils.getUserId());
        String applierName = Optional.ofNullable(SecurityUtils.getLoginUser())
                .map(LoginUser::getUser)
                .map(SysUser::getNickName)
                .orElse("未知用户");
        bsTenantApprovalOrder.setApplierName(applierName);

        // 获取审批配置信息
        Long approvalId = bsTenantApprovalOrder.getApprovalId();
        if (Objects.isNull(approvalId)) {
            throw new ServiceException("审批单必须关联审批配置");
        }

        BsTenantApproval approval = tenantApprovalService.selectBsTenantApprovalById(approvalId);
        if (Objects.isNull(approval)) {
            throw new ServiceException("审批配置不存在");
        }

        bsTenantApprovalOrder.setApprovalName(approval.getName());

        // 获取审批步骤并设置当前审批人
        List<BsTenantApprovalStep> stepList = Optional.of(approval)
                .map(BsTenantApproval::getBsTenantApprovalStepList)
                .orElse(Collections.emptyList());

        if (stepList.isEmpty()) {
            throw new ServiceException("审批配置中未找到审批步骤");
        }

        // 按排序权重排序
        stepList.sort(Comparator.comparingInt(a -> a.getSortWeight().intValue()));

        // 设置第一个审批人为当前审批人
        BsTenantApprovalStep firstStep = stepList.get(0);
        bsTenantApprovalOrder.setCurrentApprovalPeopleId(firstStep.getApprovalPeopleId());
        bsTenantApprovalOrder.setCurrentApprovalPeopleName(firstStep.getApprovalPeopleName());
        bsTenantApprovalOrder.setCurrentProcessName(firstStep.getName());
        bsTenantApprovalOrder.setPreApprovalCount(stepList.size());

        // 先插入审批单
        int rows = bsTenantApprovalOrderMapper.insertBsTenantApprovalOrder(bsTenantApprovalOrder);

        // 创建审批流程列表
        List<BsTenantApprovalOrderProcess> processList = buildApprovalProcessList(bsTenantApprovalOrder.getId(), stepList);
        bsTenantApprovalOrder.setBsTenantApprovalOrderProcessList(processList);

        // 插入审批流程
        insertBsTenantApprovalOrderProcess(bsTenantApprovalOrder);

        // 查询插入后的流程，获取第一个流程的ID并更新审批单
        BsTenantApprovalOrder updatedOrder = bsTenantApprovalOrderMapper.selectBsTenantApprovalOrderById(bsTenantApprovalOrder.getId());
        if (updatedOrder != null && updatedOrder.getBsTenantApprovalOrderProcessList() != null && !updatedOrder.getBsTenantApprovalOrderProcessList().isEmpty()) {
            List<BsTenantApprovalOrderProcess> insertedProcessList = updatedOrder.getBsTenantApprovalOrderProcessList();
            insertedProcessList.sort(Comparator.comparingInt(a -> a.getSortWeight().intValue()));
            BsTenantApprovalOrderProcess firstProcess = insertedProcessList.get(0);

            // 更新审批单的当前流程ID
            bsTenantApprovalOrder.setCurrentProcessId(firstProcess.getId());
            bsTenantApprovalOrderMapper.updateBsTenantApprovalOrderCurrentProcess(bsTenantApprovalOrder);
        }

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
    @Transactional(rollbackFor = Exception.class)
    @Override
    public int createApprovalOrder(Long approvalId, String approvalType, Long beApprovalId, String content, String data,
                                  Long customerId, String customerName, Long agentId, String agentName) {

        log.info("开始创建审批单，审批配置ID: {}, 审批类型: {}, 待审批数据ID: {}", approvalId, approvalType, beApprovalId);

        try {
            // 参数验证
            validateCreateApprovalOrderParams(approvalId, approvalType, beApprovalId, content, customerId, customerName, agentId, agentName);

            // 检查是否已存在相同的审批单
            BsTenantApprovalOrder existingOrder = bsTenantApprovalOrderMapper.selectBsTenantApprovalOrderByTypeAndDataId(approvalType, beApprovalId);
            if (existingOrder != null && ("pending".equals(existingOrder.getStatus()) || "processing".equals(existingOrder.getStatus()))) {
                throw new ServiceException("该数据已存在进行中的审批单，请勿重复提交");
            }

            // 查询审批配置
            BsTenantApproval approval = bsTenantApprovalMapper.selectBsTenantApprovalById(approvalId);
            if (approval == null) {
                throw new ServiceException("审批配置不存在，ID: " + approvalId);
            }

            if (!"1".equals(approval.getStatus())) {
                throw new ServiceException("审批配置已禁用，无法创建审批单");
            }

            // 创建审批单
            BsTenantApprovalOrder order = buildApprovalOrder(approval, approvalType, beApprovalId, content, data,
                                                           customerId, customerName, agentId, agentName);

            // 查询审批步骤，创建流程
            List<BsTenantApprovalStep> stepList = approval.getBsTenantApprovalStepList();
            if (stepList == null || stepList.isEmpty()) {
                throw new ServiceException("审批配置未设置审批步骤");
            }

            // 按排序权重排序
            stepList.sort(Comparator.comparingInt(a -> a.getSortWeight().intValue()));

            // 设置第一个审批人为当前审批人
            BsTenantApprovalStep firstStep = stepList.get(0);
            order.setCurrentApprovalPeopleId(firstStep.getApprovalPeopleId());
            order.setCurrentApprovalPeopleName(firstStep.getApprovalPeopleName());
            order.setCurrentProcessName(firstStep.getName());

            // 插入审批单
            int result = bsTenantApprovalOrderMapper.insertBsTenantApprovalOrder(order);
            if (result <= 0) {
                throw new ServiceException("创建审批单失败");
            }

            // 创建流程记录
            List<BsTenantApprovalOrderProcess> processList = buildApprovalProcessList(order.getId(), stepList);
            order.setBsTenantApprovalOrderProcessList(processList);
            insertBsTenantApprovalOrderProcess(order);

            // 同步审批单ID到基础数据记录
            try {
                approvalStatusSyncService.syncApprovalStatus(approvalType, beApprovalId, "processing", order.getId());
            } catch (Exception e) {
                log.error("同步审批单ID到基础数据记录失败，审批单ID: {}", order.getId(), e);
                // 不抛出异常，避免影响审批单创建
            }

            log.info("审批单创建成功，审批单ID: {}, 编号: {}", order.getId(), order.getCode());
            return result;

        } catch (ServiceException e) {
            log.error("创建审批单失败: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("创建审批单异常", e);
            throw new ServiceException("创建审批单失败: " + e.getMessage());
        }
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
    @Transactional(rollbackFor = Exception.class)
    @Override
    public int agreeWithOpinion(Long approvalOrderId, String opinion) {
        log.info("开始审批通过操作，审批单ID: {}, 审批人: {}", approvalOrderId, SecurityUtils.getUsername());

        try {
            // 参数验证
            if (approvalOrderId == null) {
                throw new ServiceException("审批单ID不能为空");
            }
            if (StringUtils.isEmpty(opinion)) {
                opinion = "同意";
            }

            // 获取审批单详情
            BsTenantApprovalOrder order = selectBsTenantApprovalOrderById(approvalOrderId);
            if (order == null) {
                throw new ServiceException("审批单不存在，ID: " + approvalOrderId);
            }

            // 验证审批单状态
            if (!"processing".equals(order.getStatus())) {
                throw new ServiceException("审批单状态不是审批中，当前状态: " + order.getStatus());
            }

            // 验证审批权限
            Long currentUserId = SecurityUtils.getUserId();
            if (!currentUserId.equals(order.getCurrentApprovalPeopleId())) {
                throw new ServiceException("您不是当前审批人，无法执行此操作");
            }

            // 查找并更新当前流程状态
            List<BsTenantApprovalOrderProcess> processList = order.getBsTenantApprovalOrderProcessList();
            if (processList == null || processList.isEmpty()) {
                throw new ServiceException("审批流程不存在");
            }

            // 按排序权重排序
            processList.sort(Comparator.comparingInt(a -> a.getSortWeight().intValue()));

            BsTenantApprovalOrderProcess currentProcess = null;
            BsTenantApprovalOrderProcess nextProcess = null;

            for (int i = 0; i < processList.size(); i++) {
                BsTenantApprovalOrderProcess process = processList.get(i);
                if (currentUserId.equals(process.getApprovalPeopleId()) &&
                    ("pending".equals(process.getStatus()) || "processing".equals(process.getStatus()))) {
                    currentProcess = process;

                    // 查找下一个待处理的流程
                    for (int j = i + 1; j < processList.size(); j++) {
                        if ("pending".equals(processList.get(j).getStatus())) {
                            nextProcess = processList.get(j);
                            break;
                        }
                    }
                    break;
                }
            }

            if (currentProcess == null) {
                throw new ServiceException("未找到当前审批流程或流程已处理");
            }

            // 更新当前流程状态
            Date approvalTime = new Date();
            currentProcess.setStatus("approved");
            currentProcess.setApprovalTime(approvalTime);
            currentProcess.setApprovalOpinion(opinion);
            currentProcess.setUpdateBy(SecurityUtils.getUsername());
            currentProcess.setUpdateTime(approvalTime);

            // 更新审批单状态
            order.setPreApprovalCount(order.getPreApprovalCount() + 1);
            order.setUpdateBy(SecurityUtils.getUsername());
            order.setUpdateTime(approvalTime);

            // 更新当前流程状态到数据库
            updateProcessStatus(currentProcess);

            if (nextProcess != null) {
                // 还有下一步审批
                nextProcess.setStatus("processing");
                nextProcess.setUpdateBy(SecurityUtils.getUsername());
                nextProcess.setUpdateTime(approvalTime);

                // 更新下一个流程状态到数据库
                updateProcessStatus(nextProcess);

                order.setCurrentProcessId(nextProcess.getId());
                order.setCurrentProcessName(nextProcess.getName());
                order.setCurrentApprovalPeopleId(nextProcess.getApprovalPeopleId());
                order.setCurrentApprovalPeopleName(nextProcess.getApprovalPeopleName());
                order.setStatus("processing");

                log.info("审批单流转到下一步，下一审批人: {}", nextProcess.getApprovalPeopleName());
            } else {
                // 审批完成
                order.setCurrentProcessId(null);
                order.setCurrentProcessName(null);
                order.setCurrentApprovalPeopleId(null);
                order.setCurrentApprovalPeopleName(null);
                order.setStatus("approved");

                log.info("审批单审批完成，审批单ID: {}", approvalOrderId);

                // 同步审批状态到基础数据记录
                try {
                    approvalStatusSyncService.onApprovalApproved(order.getApprovalType(), order.getBeApprovalId(), order.getId());
                } catch (Exception e) {
                    log.error("同步审批通过状态失败，审批单ID: {}", approvalOrderId, e);
                    // 不抛出异常，避免影响审批流程
                }
            }

            // 更新数据库
            int result = bsTenantApprovalOrderMapper.updateBsTenantApprovalOrderCurrentProcess(order);
            if (result <= 0) {
                throw new ServiceException("更新审批单状态失败");
            }

            // 更新流程状态
            updateProcessStatus(currentProcess);
            if (nextProcess != null) {
                updateProcessStatus(nextProcess);
            }

            log.info("审批通过操作完成，审批单ID: {}", approvalOrderId);
            return result;

        } catch (ServiceException e) {
            log.error("审批通过操作失败: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("审批通过操作异常", e);
            throw new ServiceException("审批通过操作失败: " + e.getMessage());
        }
    }

    /**
     * 审批驳回（带意见）
     *
     * @param approvalOrderId 审批单ID
     * @param opinion 审批意见
     * @return 结果
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public int rejectWithOpinion(Long approvalOrderId, String opinion) {
        log.info("开始审批驳回操作，审批单ID: {}, 审批人: {}", approvalOrderId, SecurityUtils.getUsername());

        try {
            // 参数验证
            if (approvalOrderId == null) {
                throw new ServiceException("审批单ID不能为空");
            }
            if (StringUtils.isEmpty(opinion)) {
                throw new ServiceException("驳回意见不能为空");
            }

            // 获取审批单详情
            BsTenantApprovalOrder order = selectBsTenantApprovalOrderById(approvalOrderId);
            if (order == null) {
                throw new ServiceException("审批单不存在，ID: " + approvalOrderId);
            }

            // 验证审批单状态
            if (!"processing".equals(order.getStatus())) {
                throw new ServiceException("审批单状态不是审批中，当前状态: " + order.getStatus());
            }

            // 验证审批权限
            Long currentUserId = SecurityUtils.getUserId();
            if (!currentUserId.equals(order.getCurrentApprovalPeopleId())) {
                throw new ServiceException("您不是当前审批人，无法执行此操作");
            }

            // 查找并更新当前流程状态
            List<BsTenantApprovalOrderProcess> processList = order.getBsTenantApprovalOrderProcessList();
            if (processList == null || processList.isEmpty()) {
                throw new ServiceException("审批流程不存在");
            }

            BsTenantApprovalOrderProcess currentProcess = null;
            for (BsTenantApprovalOrderProcess process : processList) {
                if (currentUserId.equals(process.getApprovalPeopleId()) &&
                    ("pending".equals(process.getStatus()) || "processing".equals(process.getStatus()))) {
                    currentProcess = process;
                    break;
                }
            }

            if (currentProcess == null) {
                throw new ServiceException("未找到当前审批流程或流程已处理");
            }

            // 更新当前流程状态
            Date rejectTime = new Date();
            currentProcess.setStatus("rejected");
            currentProcess.setApprovalTime(rejectTime);
            currentProcess.setApprovalOpinion(opinion);
            currentProcess.setUpdateBy(SecurityUtils.getUsername());
            currentProcess.setUpdateTime(rejectTime);

            // 更新审批单状态为驳回
            order.setStatus("rejected");
            order.setCurrentProcessId(null);
            order.setCurrentProcessName(null);
            order.setCurrentApprovalPeopleId(null);
            order.setCurrentApprovalPeopleName(null);
            order.setUpdateBy(SecurityUtils.getUsername());
            order.setUpdateTime(rejectTime);

            // 更新数据库
            int result = bsTenantApprovalOrderMapper.updateBsTenantApprovalOrderCurrentProcess(order);
            if (result <= 0) {
                throw new ServiceException("更新审批单状态失败");
            }

            // 更新流程状态
            updateProcessStatus(currentProcess);

            // 同步审批状态到基础数据记录
            try {
                approvalStatusSyncService.onApprovalRejected(order.getApprovalType(), order.getBeApprovalId(), order.getId());
            } catch (Exception e) {
                log.error("同步审批驳回状态失败，审批单ID: {}", approvalOrderId, e);
                // 不抛出异常，避免影响审批流程
            }

            log.info("审批驳回操作完成，审批单ID: {}", approvalOrderId);
            return result;

        } catch (ServiceException e) {
            log.error("审批驳回操作失败: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("审批驳回操作异常", e);
            throw new ServiceException("审批驳回操作失败: " + e.getMessage());
        }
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
                // 清空ID，让数据库自动生成
                bsTenantApprovalOrderProcess.setId(null);
                bsTenantApprovalOrderProcess.setApprovalOrderId(id);
            }
            if (list.size() > 0) {
                bsTenantApprovalOrderMapper.batchBsTenantApprovalOrderProcess(list);
            }
        }
    }

    /**
     * 验证创建审批单参数
     */
    private void validateCreateApprovalOrderParams(Long approvalId, String approvalType, Long beApprovalId,
                                                  String content, Long customerId, String customerName,
                                                  Long agentId, String agentName) {
        if (approvalId == null) {
            throw new ServiceException("审批配置ID不能为空");
        }
        if (StringUtils.isEmpty(approvalType)) {
            throw new ServiceException("审批类型不能为空");
        }
        if (beApprovalId == null) {
            throw new ServiceException("待审批数据ID不能为空");
        }
        if (StringUtils.isEmpty(content)) {
            throw new ServiceException("审批内容不能为空");
        }

        // 客户ID和代理商ID不能同时为空，但可以其中一个为空
        if (customerId == null && agentId == null) {
            throw new ServiceException("客户ID和代理商ID不能同时为空");
        }

        // 如果客户ID不为空，则客户名称也不能为空
        if (customerId != null && StringUtils.isEmpty(customerName)) {
            throw new ServiceException("客户名称不能为空");
        }

        // 如果代理商ID不为空，则代理商名称也不能为空
        if (agentId != null && StringUtils.isEmpty(agentName)) {
            throw new ServiceException("代理商名称不能为空");
        }
    }

    /**
     * 构建审批单对象
     */
    private BsTenantApprovalOrder buildApprovalOrder(BsTenantApproval approval, String approvalType, Long beApprovalId,
                                                   String content, String data, Long customerId, String customerName,
                                                   Long agentId, String agentName) {
        BsTenantApprovalOrder order = new BsTenantApprovalOrder();
        order.setCode(generateCode());
        order.setApprovalId(approval.getId());
        order.setApprovalName(approval.getName());
        order.setApprovalType(approvalType);
        order.setBeApprovalId(beApprovalId);
        order.setContent(content);
        order.setData(data);
        order.setCustomerId(customerId);
        order.setCustomerName(customerName);
        order.setAgentId(agentId);
        order.setAgentName(agentName);
        order.setStatus("processing");
        order.setApplierId(SecurityUtils.getUserId());
        // 使用用户昵称而不是登录账号
        String applierName = Optional.ofNullable(SecurityUtils.getLoginUser())
                .map(LoginUser::getUser)
                .map(SysUser::getNickName)
                .orElse("未知用户");
        order.setApplierName(applierName);
        order.setApplyTime(new Date());
        order.setPreApprovalCount(0);
        order.setCreateBy(SecurityUtils.getUsername());
        order.setCreateTime(new Date());
        order.setDelFlag("0");
        return order;
    }

    /**
     * 构建审批流程列表
     */
    private List<BsTenantApprovalOrderProcess> buildApprovalProcessList(Long orderId, List<BsTenantApprovalStep> stepList) {
        List<BsTenantApprovalOrderProcess> processList = new ArrayList<>();
        String username = SecurityUtils.getUsername();
        Date nowDate = new Date();

        for (int i = 0; i < stepList.size(); i++) {
            BsTenantApprovalStep step = stepList.get(i);
            BsTenantApprovalOrderProcess process = new BsTenantApprovalOrderProcess();
            process.setApprovalOrderId(orderId);
            process.setStepId(step.getId());
            process.setName(step.getName());
            process.setApprovalPeopleId(step.getApprovalPeopleId());
            process.setApprovalPeopleName(step.getApprovalPeopleName());
            process.setSortWeight(step.getSortWeight());
            // 第一个步骤设为处理中，其他设为待处理
            process.setStatus(i == 0 ? "processing" : "pending");
            process.setCreateBy(username);
            process.setCreateTime(nowDate);
            process.setUpdateBy(username);
            process.setUpdateTime(nowDate);
            process.setDelFlag("0");

            processList.add(process);
        }

        return processList;
    }

    /**
     * 更新流程状态
     */
    private void updateProcessStatus(BsTenantApprovalOrderProcess process) {
        try {
            int result = bsTenantApprovalOrderMapper.updateBsTenantApprovalOrderProcess(process);
            if (result <= 0) {
                log.warn("更新流程状态失败，流程ID: {}", process.getId());
                throw new ServiceException("更新流程状态失败");
            }
            log.info("更新流程状态成功，流程ID: {}, 状态: {}", process.getId(), process.getStatus());
        } catch (Exception e) {
            log.error("更新流程状态异常，流程ID: {}", process.getId(), e);
            throw new ServiceException("更新流程状态失败: " + e.getMessage());
        }
    }

    /**
     * 根据审批类型获取可审批的数据列表
     *
     * @param approvalType 审批类型
     * @param keyword 搜索关键词
     * @return 数据列表
     */
    @Override
    public List<Map<String, Object>> getApprovalDataList(String approvalType, String keyword) {
        // 获取当前用户的租户信息
        Long currentDeptId = SecurityUtils.getDeptId();
        try {
            log.info("开始获取审批数据列表，审批类型: {}, 关键词: {}", approvalType, keyword);

            if (currentDeptId == null) {
                throw new ServiceException("无法获取当前用户租户信息");
            }

            log.info("当前用户租户ID: {}", currentDeptId);

            // 根据审批类型查询对应的数据
            List<Map<String, Object>> dataList = new ArrayList<>();

            switch (approvalType) {
                case "production_record":
                    log.info("查询产值记录数据");
                    dataList = bsTenantApprovalOrderMapper.selectProductionRecordData(currentDeptId, keyword);
                    break;
                case "material_loss":
                case "material_cost":
                    log.info("查询物料损耗数据");
                    dataList = bsTenantApprovalOrderMapper.selectMaterialLossData(currentDeptId, keyword);
                    break;
                case "device_downtime":
                case "device_stop":
                    log.info("查询设备停机记录数据");
                    dataList = bsTenantApprovalOrderMapper.selectDeviceDowntimeData(currentDeptId, keyword);
                    break;
                case "power_consumption":
                case "electricity_cost":
                    log.info("查询电耗数据");
                    dataList = bsTenantApprovalOrderMapper.selectPowerConsumptionData(currentDeptId, keyword);
                    break;
                case "water_consumption":
                case "water_cost":
                    log.info("查询水耗数据");
                    dataList = bsTenantApprovalOrderMapper.selectWaterConsumptionData(currentDeptId, keyword);
                    break;
                default:
                    log.warn("未知的审批类型: {}", approvalType);
                    break;
            }

            log.info("查询到 {} 条数据", dataList.size());
            return dataList;

        } catch (Exception e) {
            log.error("获取审批数据列表失败，审批类型: {}, 租户ID: {}", approvalType, currentDeptId, e);
            throw new ServiceException("获取审批数据列表失败: " + e.getMessage());
        }
    }

    /**
     * 更新审批单的数据和内容
     * 只更新状态为pending或processing的审批单
     *
     * @param approvalOrderId 审批单ID
     * @param data 审批数据
     * @param content 审批内容
     * @return 结果
     */
    @Override
    public int updateApprovalOrderData(Long approvalOrderId, String data, String content) {
        if (approvalOrderId == null) {
            log.warn("审批单ID为空，无法更新审批单数据");
            return 0;
        }

        try {
            int result = bsTenantApprovalOrderMapper.updateApprovalOrderData(approvalOrderId, data, content);
            if (result > 0) {
                log.info("成功更新审批单数据，审批单ID: {}", approvalOrderId);
            } else {
                log.warn("未更新审批单数据，可能审批单不存在或状态不允许更新，审批单ID: {}", approvalOrderId);
            }
            return result;
        } catch (Exception e) {
            log.error("更新审批单数据失败，审批单ID: {}", approvalOrderId, e);
            throw new ServiceException("更新审批单数据失败: " + e.getMessage());
        }
    }
}
