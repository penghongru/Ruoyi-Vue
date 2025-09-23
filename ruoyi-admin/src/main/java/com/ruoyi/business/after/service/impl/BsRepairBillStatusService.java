package com.ruoyi.business.after.service.impl;

import com.ruoyi.business.after.domain.BsRepairBill;
import com.ruoyi.business.after.domain.BsPartRequestBill;
import com.ruoyi.business.after.domain.BsFaultBill;
import com.ruoyi.business.after.mapper.BsRepairBillMapper;
import com.ruoyi.business.after.service.IBsPartRequestBillService;
import com.ruoyi.business.after.service.IBsFaultBillService;
import com.ruoyi.business.basic.service.IBsTenantApprovalOrderService;
import com.ruoyi.business.basic.service.IBsModuleApprovalConfigService;
import com.ruoyi.business.basic.utils.ApprovalDataFormatter;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.uuid.Seq;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;

/**
 * 维修单状态流转业务处理服务
 * 
 * @author system
 * @date 2025-09-10
 */
@Service
public class BsRepairBillStatusService {

    private static final Logger log = LoggerFactory.getLogger(BsRepairBillStatusService.class);

    @Resource
    private BsRepairBillMapper bsRepairBillMapper;

    @Resource
    private IBsPartRequestBillService bsPartRequestBillService;

    @Resource
    private IBsFaultBillService bsFaultBillService;

    @Resource
    private IBsTenantApprovalOrderService bsTenantApprovalOrderService;

    @Resource
    private IBsModuleApprovalConfigService bsModuleApprovalConfigService;

    // 维修单状态常量
    public static final String STATUS_PENDING_DISPATCH = "待派工";
    public static final String STATUS_PART_APPLYING = "配件申请中";
    public static final String STATUS_DISPATCHED = "已派工";
    public static final String STATUS_REPAIRING = "维修实施中";
    public static final String STATUS_CUSTOMER_ACCEPTANCE = "客户验收";
    public static final String STATUS_COMPLETED = "已完成";
    public static final String STATUS_CANCELLED = "已取消";

    // 审批流程类型常量
    public static final String APPROVAL_TYPE_CUSTOM = "custom";
    public static final String APPROVAL_TYPE_FIXED = "fixed";

    // 审核阶段常量
    public static final String AUDIT_STAGE_1 = "audit1";
    public static final String AUDIT_STAGE_2 = "audit2";
    public static final String AUDIT_STAGE_3 = "audit3";
    public static final String AUDIT_STAGE_4 = "audit4";

    // 故障单状态常量
    public static final String FAULT_STATUS_ACTIVE = "进行中";
    public static final String FAULT_STATUS_REPAIRING = "维修中";
    public static final String FAULT_STATUS_RESOLVED = "已解决";
    public static final String FAULT_STATUS_CANCELLED = "已取消";

    // 单据类型常量
    public static final String BILL_TYPE_TENANT = "tenant";
    public static final String BILL_TYPE_BEITENG = "beiteng";

    /**
     * 维修单取消操作
     * 状态：待派工 → 已取消
     */
    @Transactional
    public int cancelRepairBill(Long repairBillId, String reason) {
        BsRepairBill repairBill = bsRepairBillMapper.selectBsRepairBillById(repairBillId);
        if (repairBill == null) {
            throw new ServiceException("维修单不存在");
        }
        
        if (!STATUS_PENDING_DISPATCH.equals(repairBill.getRepairStatus())) {
            throw new ServiceException("只有待派工状态的维修单才能取消");
        }

        repairBill.setRepairStatus(STATUS_CANCELLED);
        repairBill.setRejectionReason(reason);
        repairBill.setUpdateBy(SecurityUtils.getUsername());
        repairBill.setUpdateTime(DateUtils.getNowDate());

        return bsRepairBillMapper.updateBsRepairBill(repairBill);
    }

    /**
     * 创建配件申请单
     * 状态：待派工 → 配件申请中
     */
    @Transactional
    public int createPartRequest(Long repairBillId, BsPartRequestBill partRequestBill) {
        BsRepairBill repairBill = bsRepairBillMapper.selectBsRepairBillById(repairBillId);
        if (repairBill == null) {
            throw new ServiceException("维修单不存在");
        }
        
        if (!STATUS_PENDING_DISPATCH.equals(repairBill.getRepairStatus())) {
            throw new ServiceException("只有待派工状态的维修单才能申请配件");
        }

        // 创建配件申请单
        partRequestBill.setRepairBillId(repairBillId);
        partRequestBill.setRepairBillCode(repairBill.getCode());
        partRequestBill.setFaultBillId(repairBill.getFaultBillId());
        partRequestBill.setFaultBillCode(repairBill.getFaultBillCode());
        partRequestBill.setProjectId(repairBill.getProjectId());
        partRequestBill.setProjectName(repairBill.getProjectName());
        partRequestBill.setDeviceId(repairBill.getDeviceId());
        partRequestBill.setDeviceName(repairBill.getDeviceName());
        partRequestBill.setAgentId(repairBill.getAgentId());
        partRequestBill.setAgentName(repairBill.getAgentName());
        partRequestBill.setCustomerId(repairBill.getCustomerId());
        partRequestBill.setCustomerName(repairBill.getCustomerName());
        partRequestBill.setPartStatus("申请中");
        partRequestBill.setRequestDate(DateUtils.getNowDate());
        partRequestBill.setCreateBy(SecurityUtils.getUsername());
        partRequestBill.setCreateTime(DateUtils.getNowDate());

        int result = bsPartRequestBillService.insertBsPartRequestBill(partRequestBill);
        
        if (result > 0) {
            // 更新维修单状态
            repairBill.setRepairStatus(STATUS_PART_APPLYING);
            repairBill.setPartApprovalStatus("配件申请中");
            repairBill.setUpdateBy(SecurityUtils.getUsername());
            repairBill.setUpdateTime(DateUtils.getNowDate());
            bsRepairBillMapper.updateBsRepairBill(repairBill);
        }

        return result;
    }

    /**
     * 配件申请成功确认
     * 状态：配件申请中 → 已派工
     */
    @Transactional
    public int confirmPartRequestSuccess(Long repairBillId) {
        BsRepairBill repairBill = bsRepairBillMapper.selectBsRepairBillById(repairBillId);
        if (repairBill == null) {
            throw new ServiceException("维修单不存在");
        }
        
        if (!STATUS_PART_APPLYING.equals(repairBill.getRepairStatus())) {
            throw new ServiceException("只有配件申请中状态的维修单才能确认配件到货");
        }

        repairBill.setRepairStatus(STATUS_DISPATCHED);
        repairBill.setPartApprovalStatus("配件已到货");
        repairBill.setUpdateBy(SecurityUtils.getUsername());
        repairBill.setUpdateTime(DateUtils.getNowDate());

        return bsRepairBillMapper.updateBsRepairBill(repairBill);
    }

    /**
     * 维修单派工操作
     * 根据派工对象不同执行不同流程
     */
    @Transactional
    public int dispatchRepairBill(Long repairBillId, String dispatchType, Long targetUserId, String targetUserName) {
        BsRepairBill repairBill = bsRepairBillMapper.selectBsRepairBillById(repairBillId);
        if (repairBill == null) {
            throw new ServiceException("维修单不存在");
        }
        
        if (!STATUS_PENDING_DISPATCH.equals(repairBill.getRepairStatus()) && 
            !STATUS_DISPATCHED.equals(repairBill.getRepairStatus())) {
            throw new ServiceException("当前状态不允许派工操作");
        }

        if ("customer".equals(dispatchType)) {
            // 派工至客户员工，创建客户自定义审批单
            repairBill.setApprovalType(APPROVAL_TYPE_CUSTOM);
            repairBill.setDispatchApprovalStatus("审核中");
            repairBill.setRepairEngineerName(targetUserName);
            repairBill.setRepairEngineerId(targetUserId);
            repairBill.setDispatchTime(DateUtils.getNowDate());

            // 创建客户审批单
            createCustomerApprovalOrder(repairBill);

        } else if ("beiteng".equals(dispatchType)) {
            // 派工至贝腾，创建再维修单
            BsRepairBill beitengRepairBill = createBeitengRepairBill(repairBill, targetUserId, targetUserName);
            
            // 原维修单状态更新
            repairBill.setRepairStatus(STATUS_REPAIRING);
            repairBill.setDispatchTime(DateUtils.getNowDate());
        }

        repairBill.setUpdateBy(SecurityUtils.getUsername());
        repairBill.setUpdateTime(DateUtils.getNowDate());

        return bsRepairBillMapper.updateBsRepairBill(repairBill);
    }

    /**
     * 创建再维修单（贝腾维修单）
     */
    private BsRepairBill createBeitengRepairBill(BsRepairBill originalBill, Long targetUserId, String targetUserName) {
        BsRepairBill beitengBill = new BsRepairBill();
        
        // 复制原维修单信息
        beitengBill.setFaultBillId(originalBill.getFaultBillId());
        beitengBill.setFaultBillCode(originalBill.getFaultBillCode());
        beitengBill.setCode(Seq.getId()); // 生成新的维修单号
        beitengBill.setBillType(BILL_TYPE_BEITENG); // 标记为再维修单
        beitengBill.setRepairType("贝腾维修");
        beitengBill.setDeviceId(originalBill.getDeviceId());
        beitengBill.setDeviceName(originalBill.getDeviceName());
        beitengBill.setAgentId(originalBill.getAgentId());
        beitengBill.setAgentName(originalBill.getAgentName());
        beitengBill.setCustomerId(originalBill.getCustomerId());
        beitengBill.setCustomerName(originalBill.getCustomerName());
        beitengBill.setCustomerContract(originalBill.getCustomerContract());
        beitengBill.setCustomerContractPhone(originalBill.getCustomerContractPhone());
        beitengBill.setProjectId(originalBill.getProjectId());
        beitengBill.setProjectName(originalBill.getProjectName());
        beitengBill.setFaultType(originalBill.getFaultType());
        beitengBill.setFaultDescription(originalBill.getFaultDescription());
        beitengBill.setFaultImg(originalBill.getFaultImg());
        
        // 设置再维修单特有信息
        beitengBill.setSourceRepairId(originalBill.getId()); // 关联原维修单
        beitengBill.setRepairStatus(STATUS_PENDING_DISPATCH);
        beitengBill.setApprovalType(APPROVAL_TYPE_FIXED); // 固定审批流程
        beitengBill.setAuditStage(AUDIT_STAGE_1); // 从审核1开始
        beitengBill.setRepairEngineerId(targetUserId);
        beitengBill.setRepairEngineerName(targetUserName);
        beitengBill.setReportTime(DateUtils.getNowDate());
        beitengBill.setCreateBy(SecurityUtils.getUsername());
        beitengBill.setCreateTime(DateUtils.getNowDate());
        beitengBill.setUpdateBy(SecurityUtils.getUsername());
        beitengBill.setUpdateTime(DateUtils.getNowDate());

        return bsRepairBillMapper.insertBsRepairBill(beitengBill) > 0 ? beitengBill : null;
    }

    /**
     * 客户派工审批完成确认
     * 状态：已派工 → 维修实施中
     */
    @Transactional
    public int confirmCustomerDispatchApproval(Long repairBillId) {
        BsRepairBill repairBill = bsRepairBillMapper.selectBsRepairBillById(repairBillId);
        if (repairBill == null) {
            throw new ServiceException("维修单不存在");
        }
        
        if (!STATUS_DISPATCHED.equals(repairBill.getRepairStatus())) {
            throw new ServiceException("只有已派工状态的维修单才能确认审批完成");
        }

        repairBill.setRepairStatus(STATUS_REPAIRING);
        repairBill.setDispatchApprovalStatus("审核通过");
        repairBill.setReceiveTime(DateUtils.getNowDate());
        repairBill.setUpdateBy(SecurityUtils.getUsername());
        repairBill.setUpdateTime(DateUtils.getNowDate());

        return bsRepairBillMapper.updateBsRepairBill(repairBill);
    }

    /**
     * 通过故障单创建维修单（报修）
     */
    @Transactional
    public Long createRepairBillFromFault(Long faultBillId) {
        BsFaultBill faultBill = bsFaultBillService.selectBsFaultBillById(faultBillId);
        if (faultBill == null) {
            throw new ServiceException("故障单不存在");
        }

        // 检查故障单状态，只有进行中的故障单才能报修
        if (!FAULT_STATUS_ACTIVE.equals(faultBill.getStatus())) {
            throw new ServiceException("只有进行中的故障单才能进行报修");
        }

        // 检查是否已经创建过维修单
        if (faultBill.getFixId() != null && faultBill.getFixId() > 0) {
            throw new ServiceException("该故障单已经创建过维修单，维修单号：" + faultBill.getFixCode());
        }

        BsRepairBill repairBill = new BsRepairBill();
        repairBill.setFaultBillId(faultBillId);
        repairBill.setFaultBillCode(faultBill.getFixCode());
        repairBill.setCode(generateRepairBillCode()); // 生成维修单号
        repairBill.setBillType(BILL_TYPE_TENANT);
        repairBill.setRepairType("故障维修");
        repairBill.setDeviceId(faultBill.getDeviceId());
        repairBill.setDeviceName(faultBill.getDeviceName());
        repairBill.setAgentId(faultBill.getAgentId());
        repairBill.setAgentName(faultBill.getAgentName());
        repairBill.setCustomerId(faultBill.getCustomerId());
        repairBill.setCustomerName(faultBill.getCustomerName());
        repairBill.setProjectId(faultBill.getProjectId());
        repairBill.setProjectName(faultBill.getProjectName());
        repairBill.setFaultType(faultBill.getType());
        repairBill.setFaultDescription(faultBill.getDescription());
        repairBill.setFaultImg(faultBill.getFaultImg());
        repairBill.setRepairStatus(STATUS_PENDING_DISPATCH);
        repairBill.setReportTime(DateUtils.getNowDate());
        repairBill.setCreateBy(SecurityUtils.getUsername());
        repairBill.setCreateTime(DateUtils.getNowDate());
        repairBill.setUpdateBy(SecurityUtils.getUsername());
        repairBill.setUpdateTime(DateUtils.getNowDate());

        int result = bsRepairBillMapper.insertBsRepairBill(repairBill);

        if (result > 0) {
            // 更新故障单关联的维修单信息和状态
            faultBill.setFixId(repairBill.getId());
            faultBill.setFixCode(repairBill.getCode());
            faultBill.setFixType("故障维修");
            faultBill.setStatus(FAULT_STATUS_REPAIRING); // 更新故障单状态为维修中
            faultBill.setUpdateBy(SecurityUtils.getUsername());
            faultBill.setUpdateTime(DateUtils.getNowDate());

            int updateResult = bsFaultBillService.updateBsFaultBill(faultBill);
            if (updateResult <= 0) {
                throw new ServiceException("更新故障单信息失败");
            }

            log.info("故障单报修成功，故障单ID: {}, 维修单ID: {}, 维修单号: {}",
                    faultBillId, repairBill.getId(), repairBill.getCode());

            return repairBill.getId();
        }

        throw new ServiceException("创建维修单失败");
    }

    /**
     * 生成维修单号
     * 格式：WX + yyyyMMdd + 4位序号
     */
    private String generateRepairBillCode() {
        String dateStr = DateUtils.dateTimeNow("yyyyMMdd");

        // 使用当前时间戳的后4位作为序号，确保基本唯一性
        long timestamp = System.currentTimeMillis();
        long seqId = timestamp % 10000;

        return "WX" + dateStr + String.format("%04d", seqId);
    }

    /**
     * 再维修单固定审批流程 - 审核1
     * 销售人员审批
     */
    @Transactional
    public int auditStage1(Long repairBillId, boolean approved, String opinion) {
        BsRepairBill repairBill = bsRepairBillMapper.selectBsRepairBillById(repairBillId);
        if (repairBill == null) {
            throw new ServiceException("维修单不存在");
        }

        if (!BILL_TYPE_BEITENG.equals(repairBill.getBillType()) ||
            !AUDIT_STAGE_1.equals(repairBill.getAuditStage())) {
            throw new ServiceException("当前状态不允许审核1操作");
        }

        if (approved) {
            repairBill.setAuditStage(AUDIT_STAGE_2);
            repairBill.setDispatchApprovalStatus("审核1通过");
        } else {
            // 审核1被驳回，返回上一个状态（待派工）
            repairBill.setRepairStatus(STATUS_PENDING_DISPATCH);
            repairBill.setDispatchApprovalStatus("审核1驳回");
            repairBill.setAuditStage(null);
        }

        repairBill.setUpdateBy(SecurityUtils.getUsername());
        repairBill.setUpdateTime(DateUtils.getNowDate());

        return bsRepairBillMapper.updateBsRepairBill(repairBill);
    }

    /**
     * 再维修单固定审批流程 - 审核2
     * 客服专员审核，需录入派工费用金额
     */
    @Transactional
    public int auditStage2(Long repairBillId, boolean approved, String opinion, Double repairAmount) {
        BsRepairBill repairBill = bsRepairBillMapper.selectBsRepairBillById(repairBillId);
        if (repairBill == null) {
            throw new ServiceException("维修单不存在");
        }

        if (!BILL_TYPE_BEITENG.equals(repairBill.getBillType()) ||
            !AUDIT_STAGE_2.equals(repairBill.getAuditStage())) {
            throw new ServiceException("当前状态不允许审核2操作");
        }

        if (approved) {
            repairBill.setAuditStage(AUDIT_STAGE_3);
            repairBill.setDispatchApprovalStatus("审核2通过");
            if (repairAmount != null) {
                repairBill.setRepairAmount(repairAmount);
            }
        } else {
            // 审核2被驳回，返回审核1
            repairBill.setAuditStage(AUDIT_STAGE_1);
            repairBill.setDispatchApprovalStatus("审核2驳回");
        }

        repairBill.setUpdateBy(SecurityUtils.getUsername());
        repairBill.setUpdateTime(DateUtils.getNowDate());

        return bsRepairBillMapper.updateBsRepairBill(repairBill);
    }

    /**
     * 再维修单固定审批流程 - 审核3
     * 生产助理审核，需录入维修人员信息
     */
    @Transactional
    public int auditStage3(Long repairBillId, boolean approved, String opinion, Long repairEngineerId, String repairEngineerName) {
        BsRepairBill repairBill = bsRepairBillMapper.selectBsRepairBillById(repairBillId);
        if (repairBill == null) {
            throw new ServiceException("维修单不存在");
        }

        if (!BILL_TYPE_BEITENG.equals(repairBill.getBillType()) ||
            !AUDIT_STAGE_3.equals(repairBill.getAuditStage())) {
            throw new ServiceException("当前状态不允许审核3操作");
        }

        if (approved) {
            repairBill.setAuditStage(AUDIT_STAGE_4);
            repairBill.setDispatchApprovalStatus("审核3通过");
            if (repairEngineerId != null) {
                repairBill.setRepairEngineerId(repairEngineerId);
            }
            if (repairEngineerName != null) {
                repairBill.setRepairEngineerName(repairEngineerName);
            }
        } else {
            // 审核3被驳回，返回审核2
            repairBill.setAuditStage(AUDIT_STAGE_2);
            repairBill.setDispatchApprovalStatus("审核3驳回");
        }

        repairBill.setUpdateBy(SecurityUtils.getUsername());
        repairBill.setUpdateTime(DateUtils.getNowDate());

        return bsRepairBillMapper.updateBsRepairBill(repairBill);
    }

    /**
     * 再维修单固定审批流程 - 审核4
     * 生产中心负责人审核
     * 状态：已派工 → 维修实施中
     */
    @Transactional
    public int auditStage4(Long repairBillId, boolean approved, String opinion) {
        BsRepairBill repairBill = bsRepairBillMapper.selectBsRepairBillById(repairBillId);
        if (repairBill == null) {
            throw new ServiceException("维修单不存在");
        }

        if (!BILL_TYPE_BEITENG.equals(repairBill.getBillType()) ||
            !AUDIT_STAGE_4.equals(repairBill.getAuditStage())) {
            throw new ServiceException("当前状态不允许审核4操作");
        }

        if (approved) {
            repairBill.setRepairStatus(STATUS_REPAIRING);
            repairBill.setDispatchApprovalStatus("审核通过");
            repairBill.setAuditStage(null); // 清空审核阶段
            repairBill.setReceiveTime(DateUtils.getNowDate());
        } else {
            // 审核4被驳回，返回审核3
            repairBill.setAuditStage(AUDIT_STAGE_3);
            repairBill.setDispatchApprovalStatus("审核4驳回");
        }

        repairBill.setUpdateBy(SecurityUtils.getUsername());
        repairBill.setUpdateTime(DateUtils.getNowDate());

        return bsRepairBillMapper.updateBsRepairBill(repairBill);
    }

    /**
     * 维修完成
     * 状态：维修实施中 → 客户验收
     */
    @Transactional
    public int completeRepair(Long repairBillId, String solveMethod, String solveImg) {
        BsRepairBill repairBill = bsRepairBillMapper.selectBsRepairBillById(repairBillId);
        if (repairBill == null) {
            throw new ServiceException("维修单不存在");
        }

        if (!STATUS_REPAIRING.equals(repairBill.getRepairStatus())) {
            throw new ServiceException("只有维修实施中状态的维修单才能完成维修");
        }

        repairBill.setRepairStatus(STATUS_CUSTOMER_ACCEPTANCE);
        repairBill.setSolveMethod(solveMethod);
        repairBill.setSolveImg(solveImg);
        repairBill.setFinishTime(DateUtils.getNowDate());
        repairBill.setUpdateBy(SecurityUtils.getUsername());
        repairBill.setUpdateTime(DateUtils.getNowDate());

        return bsRepairBillMapper.updateBsRepairBill(repairBill);
    }

    /**
     * 客户验收
     */
    @Transactional
    public int customerAcceptance(Long repairBillId, boolean accepted, Double checkRate, String checkDescription, String rejectionReason) {
        BsRepairBill repairBill = bsRepairBillMapper.selectBsRepairBillById(repairBillId);
        if (repairBill == null) {
            throw new ServiceException("维修单不存在");
        }

        if (!STATUS_CUSTOMER_ACCEPTANCE.equals(repairBill.getRepairStatus())) {
            throw new ServiceException("只有客户验收状态的维修单才能进行验收操作");
        }

        if (accepted) {
            // 验收通过
            repairBill.setRepairStatus(STATUS_COMPLETED);
            repairBill.setCheckRate(checkRate);
            repairBill.setCheckDescription(checkDescription);
            repairBill.setCheckTime(DateUtils.getNowDate());
        } else {
            // 验收失败，回到维修实施中
            repairBill.setRepairStatus(STATUS_REPAIRING);
            repairBill.setRejectionReason(rejectionReason);
        }

        repairBill.setUpdateBy(SecurityUtils.getUsername());
        repairBill.setUpdateTime(DateUtils.getNowDate());

        return bsRepairBillMapper.updateBsRepairBill(repairBill);
    }

    /**
     * 创建客户自定义审批单
     */
    private void createCustomerApprovalOrder(BsRepairBill repairBill) {
        try {
            // 构建审批内容
            String content = String.format("维修单派工审批 - 维修单号：%s，派工人员：%s",
                repairBill.getCode(), repairBill.getRepairEngineerName());

            // 构建格式化的审批数据
            String data = ApprovalDataFormatter.formatRepairBillDispatchData(repairBill);

            // 获取派工审批配置ID
            Long approvalId = getApprovalIdForDispatchRepair(repairBill.getCustomerId(), repairBill.getAgentId());

            if (approvalId != null) {
                // 创建审批单
                int result = bsTenantApprovalOrderService.createApprovalOrder(
                    approvalId,
                    "dispatch_repair",
                    repairBill.getId(),
                    content,
                    data,
                    repairBill.getCustomerId(),
                    repairBill.getCustomerName(),
                    repairBill.getAgentId(),
                    repairBill.getAgentName()
                );

                if (result > 0) {
                    log.info("维修单派工审批单创建成功，维修单ID: {}", repairBill.getId());

                    // 更新维修单状态为已派工（等待审批）
                    repairBill.setRepairStatus(STATUS_DISPATCHED);
                } else {
                    log.warn("维修单派工审批单创建失败，维修单ID: {}", repairBill.getId());
                }
            } else {
                log.warn("未找到派工审批配置，跳过审批单创建，维修单ID: {}", repairBill.getId());
                // 如果没有配置审批流程，直接设置为已派工状态
                repairBill.setRepairStatus(STATUS_DISPATCHED);
                repairBill.setDispatchApprovalStatus("无需审批");
            }

        } catch (Exception e) {
            log.error("创建维修单派工审批单失败，维修单ID: {}", repairBill.getId(), e);
            // 不抛出异常，避免影响主业务流程
            // 设置为已派工状态，但标记审批创建失败
            repairBill.setRepairStatus(STATUS_DISPATCHED);
            repairBill.setDispatchApprovalStatus("审批创建失败");
        }
    }

    /**
     * 获取派工审批配置ID
     *
     * @param customerId 客户ID
     * @param agentId 代理商ID
     * @return 审批配置ID
     */
    private Long getApprovalIdForDispatchRepair(Long customerId, Long agentId) {
        return bsModuleApprovalConfigService.getApprovalIdByTenantAndModule(customerId, agentId, "dispatch_repair");
    }
}
