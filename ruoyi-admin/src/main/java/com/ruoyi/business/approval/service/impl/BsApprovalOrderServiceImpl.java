package com.ruoyi.business.approval.service.impl;

import com.ruoyi.business.approval.domain.BsApproval;
import com.ruoyi.business.approval.domain.BsApprovalOrder;
import com.ruoyi.business.approval.domain.BsApprovalOrderProcess;
import com.ruoyi.business.approval.domain.BsApprovalStep;
import com.ruoyi.business.approval.mapper.BsApprovalOrderMapper;
import com.ruoyi.business.approval.service.IBsApprovalOrderProcessService;
import com.ruoyi.business.approval.service.IBsApprovalOrderService;
import com.ruoyi.business.approval.service.IBsApprovalService;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.Seq;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 审批单Service业务层处理
 *
 * @author hongru
 * @date 2025-04-04
 */
@Service
public class BsApprovalOrderServiceImpl implements IBsApprovalOrderService {
    @Resource
    private BsApprovalOrderMapper bsApprovalOrderMapper;
    @Resource
    private IBsApprovalService approvalService;
    @Resource
    private IBsApprovalOrderProcessService approvalOrderProcessService;

    /**
     * 查询审批单
     *
     * @param id 审批单主键
     * @return 审批单
     */
    @Override
    public BsApprovalOrder selectBsApprovalOrderById(Long id) {
        return bsApprovalOrderMapper.selectBsApprovalOrderById(id);
    }

    /**
     * 查询审批单列表
     *
     * @param bsApprovalOrder 审批单
     * @return 审批单
     */
    @Override
    public List<BsApprovalOrder> selectBsApprovalOrderList(BsApprovalOrder bsApprovalOrder) {
        return bsApprovalOrderMapper.selectBsApprovalOrderList(bsApprovalOrder);
    }

    /**
     * 新增审批单
     *
     * @param bsApprovalOrder 审批单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsApprovalOrder(BsApprovalOrder bsApprovalOrder) {
        bsApprovalOrder.setCode(Seq.getId("AO"));
        bsApprovalOrder.setStatus("审批中");
        Long approvalId = bsApprovalOrder.getApprovalId();
        if (Objects.isNull(approvalId)) {
            throw new ServiceException("审批单必添审批配置的id");
        }
        BsApproval approval = approvalService.selectBsApprovalById(approvalId);
        if (Objects.isNull(approval)) {
            throw new ServiceException("审批配置的id错误, 没有查询到对应的审批配置");
        }
        List<BsApprovalStep> stepList = Optional.of(approval)
                .map(BsApproval::getBsApprovalStepList)
                .orElse(Collections.emptyList());
        bsApprovalOrder.setPreApprovalCount((long) stepList.size());
        BsApprovalStep firstStep = stepList.stream().min((o1, o2) -> (int) (o1.getSortWeight() - o2.getSortWeight()))
                .orElse(null);
        if (Objects.isNull(firstStep)) {
            throw new ServiceException("审批配置中未找到排序为1的审批步骤, 请确认审批配置是否正确");
        }
        bsApprovalOrder.setCurrentProcessId(firstStep.getId());
        bsApprovalOrder.setCurrentProcessName(firstStep.getName());
        bsApprovalOrder.setCurrentApprovalPeopleId(firstStep.getApprovalPeopleId());
        bsApprovalOrder.setCurrentApprovalPeopleName(firstStep.getApprovalPeopleName());
        bsApprovalOrder.setApplyTime(DateUtils.getNowDate());
        bsApprovalOrder.setApplierId(SecurityUtils.getUserId());
        String applierName = Optional.ofNullable(SecurityUtils.getLoginUser())
                .map(LoginUser::getUser)
                .map(SysUser::getNickName)
                .orElse("未知用户");
        bsApprovalOrder.setApplierName(applierName);
        return bsApprovalOrderMapper.insertBsApprovalOrder(bsApprovalOrder);
    }

    @Transactional
    @Override
    public int insertBsApprovalOrderBatch(List<BsApprovalOrder> bsApprovalOrderList) {
        return StreamUtil.of(bsApprovalOrderList)
                .mapToInt(this::insertBsApprovalOrder)
                .sum();
    }

    /**
     * 修改审批单
     *
     * @param bsApprovalOrder 审批单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBsApprovalOrder(BsApprovalOrder bsApprovalOrder) {
        return bsApprovalOrderMapper.updateBsApprovalOrder(bsApprovalOrder);
    }

    @Transactional
    @Override
    public int updateBsApprovalOrderBatch(List<BsApprovalOrder> bsApprovalOrderList) {
        return StreamUtil.of(bsApprovalOrderList)
                .mapToInt(this::updateBsApprovalOrder)
                .sum();
    }

    /**
     * 批量删除审批单
     *
     * @param ids 需要删除的审批单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsApprovalOrderByIds(Long[] ids) {
        bsApprovalOrderMapper.deleteBsApprovalOrderProcessByApprovalOrderIds(ids);
        return bsApprovalOrderMapper.deleteBsApprovalOrderByIds(ids);
    }

    /**
     * 删除审批单信息
     *
     * @param id 审批单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsApprovalOrderById(Long id) {
        bsApprovalOrderMapper.deleteBsApprovalOrderProcessByApprovalOrderId(id);
        return bsApprovalOrderMapper.deleteBsApprovalOrderById(id);
    }

    @Transactional
    @Override
    public String agree(Long approvalOrderId) {
        if (Objects.isNull(approvalOrderId)) {
            throw new ServiceException("审批单id不能为空");
        }
        BsApprovalOrder approvalOrder = selectBsApprovalOrderById(approvalOrderId);
        if (Objects.isNull(approvalOrder)) {
            throw new ServiceException("审批单不存在");
        }
        if (!"审批中".equals(approvalOrder.getStatus())) {
            throw new ServiceException("审批单状态不是审批中, 不可审批");
        }
        Long currentApprovalPeopleId = approvalOrder.getCurrentApprovalPeopleId();
        if (!Objects.equals(SecurityUtils.getUserId(), currentApprovalPeopleId)) {
            throw new ServiceException("当前操作人不是当前节点审批人");
        }
        approvalOrder.setPreApprovalCount(approvalOrder.getPreApprovalCount() - 1);
        if (approvalOrder.getPreApprovalCount() == 0) {
            approvalOrder.setStatus("已通过");
        } else {
            approvalOrder.setStatus("审批中");
        }
        // 获取审批步骤map
        Map<Long, BsApprovalStep> stepMap = Optional.of(approvalOrder)
                .map(BsApprovalOrder::getApprovalId)
                .map(approvalService::selectBsApprovalById)
                .map(BsApproval::getBsApprovalStepList)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(BsApprovalStep::getId, v -> v));
        // 构造审批记录并存储
        Long currentProcessId = approvalOrder.getCurrentProcessId();
        BsApprovalStep approvalStep = Optional.ofNullable(stepMap.get(currentProcessId))
                .orElseThrow(() -> new ServiceException("当前审批步骤不存在"));
        
        BsApprovalOrderProcess process = new BsApprovalOrderProcess();
        process.setApprovalOrderId(approvalOrderId);
        process.setStepId(approvalStep.getId());
        process.setName(approvalStep.getName());
        process.setAmount(approvalStep.getAmount());
        process.setApprovalPeopleId(SecurityUtils.getUserId());
        
        String approvalPeopleName = Optional.ofNullable(SecurityUtils.getLoginUser())
                .map(LoginUser::getUser)
                .map(SysUser::getNickName)
                .orElse("未知用户");
        process.setApprovalPeopleName(approvalPeopleName);
        
        process.setStatus("同意");
        process.setApprovalDate(DateUtils.getNowDate());
        process.setDelFlag("0");
        approvalOrderProcessService.insertBsApprovalOrderProcess(process);
        // 获取下一步的审批信息
        if (approvalOrder.getPreApprovalCount() == 0) {
            // 已经是最后一个审批
            return "success";
        }
        Long currentSortWeight = Optional.ofNullable(approvalStep.getSortWeight())
                .orElseThrow(() -> new ServiceException("当前审批步骤排序权重不能为空"));
        
        stepMap.values().stream()
                .filter(step -> Objects.equals(step.getSortWeight(), currentSortWeight + 1))
                .findFirst()
                .ifPresent(nextStep -> {
                    approvalOrder.setCurrentProcessId(nextStep.getId());
                    approvalOrder.setCurrentProcessName(nextStep.getName());
                    approvalOrder.setCurrentApprovalPeopleId(nextStep.getApprovalPeopleId());
                    approvalOrder.setCurrentApprovalPeopleName(nextStep.getApprovalPeopleName());
                });
        updateBsApprovalOrder(approvalOrder);
        return "success";
    }

    @Transactional
    @Override
    public String reject(Long approvalOrderId) {
        if (Objects.isNull(approvalOrderId)) {
            throw new ServiceException("审批单id不能为空");
        }
        BsApprovalOrder approvalOrder = selectBsApprovalOrderById(approvalOrderId);
        if (Objects.isNull(approvalOrder)) {
            throw new ServiceException("审批单不存在");
        }
        if (!"审批中".equals(approvalOrder.getStatus())) {
            throw new ServiceException("审批单状态不是审批中, 不可驳回");
        }
        Long currentApprovalPeopleId = approvalOrder.getCurrentApprovalPeopleId();
        if (!Objects.equals(SecurityUtils.getUserId(), currentApprovalPeopleId)) {
            throw new ServiceException("当前操作人不是当前节点审批人");
        }
        approvalOrder.setStatus("已拒绝");
        // 获取审批步骤map
        Map<Long, BsApprovalStep> stepMap = Optional.of(approvalOrder)
                .map(BsApprovalOrder::getApprovalId)
                .map(approvalService::selectBsApprovalById)
                .map(BsApproval::getBsApprovalStepList)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(BsApprovalStep::getId, v -> v));
        // 构造审批记录并存储
        Long currentProcessId = approvalOrder.getCurrentProcessId();
        BsApprovalStep approvalStep = Optional.ofNullable(stepMap.get(currentProcessId))
                .orElseThrow(() -> new ServiceException("当前审批步骤不存在"));
        
        BsApprovalOrderProcess process = new BsApprovalOrderProcess();
        process.setApprovalOrderId(approvalOrderId);
        process.setStepId(approvalStep.getId());
        process.setName(approvalStep.getName());
        process.setAmount(approvalStep.getAmount());
        process.setApprovalPeopleId(SecurityUtils.getUserId());
        
        String approvalPeopleName = Optional.ofNullable(SecurityUtils.getLoginUser())
                .map(LoginUser::getUser)
                .map(SysUser::getNickName)
                .orElse("未知用户");
        process.setApprovalPeopleName(approvalPeopleName);
        
        process.setStatus("已拒绝");
        process.setApprovalDate(DateUtils.getNowDate());
        process.setDelFlag("0");
        approvalOrderProcessService.insertBsApprovalOrderProcess(process);
        updateBsApprovalOrder(approvalOrder);
        return "success";
    }

    /**
     * 新增审批单流程信息
     *
     * @param bsApprovalOrder 审批单对象
     */
    public void insertBsApprovalOrderProcess(BsApprovalOrder bsApprovalOrder) {
        List<BsApprovalOrderProcess> bsApprovalOrderProcessList = bsApprovalOrder.getBsApprovalOrderProcessList();
        Long id = bsApprovalOrder.getId();
        if (StringUtils.isNotNull(bsApprovalOrderProcessList)) {
            List<BsApprovalOrderProcess> list = new ArrayList<BsApprovalOrderProcess>();
            for (BsApprovalOrderProcess bsApprovalOrderProcess : bsApprovalOrderProcessList) {
                bsApprovalOrderProcess.setApprovalOrderId(id);
                bsApprovalOrderProcess.setCreateBy(bsApprovalOrder.getCreateBy());
                bsApprovalOrderProcess.setCreateTime(bsApprovalOrder.getCreateTime());
                bsApprovalOrderProcess.setUpdateBy(bsApprovalOrder.getUpdateBy());
                bsApprovalOrderProcess.setUpdateTime(bsApprovalOrder.getUpdateTime());
                list.add(bsApprovalOrderProcess);
            }
            if (!list.isEmpty()) {
                bsApprovalOrderMapper.batchBsApprovalOrderProcess(list);
            }
        }
    }
}
