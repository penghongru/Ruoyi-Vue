package com.ruoyi.business.after.service.impl;

import com.ruoyi.business.after.domain.BsRepairBill;
import com.ruoyi.business.after.domain.BsPartRequestBill;
import com.ruoyi.business.after.mapper.BsRepairBillMapper;
import com.ruoyi.business.after.service.IBsRepairBillService;
import com.ruoyi.business.after.service.IApprovalPermissionService;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 维修单Service业务层处理
 *
 * @author hongru
 * @date 2025-04-15
 */
@Service
public class BsRepairBillServiceImpl implements IBsRepairBillService {
    @Resource
    private BsRepairBillMapper bsRepairBillMapper;

    @Resource
    private BsRepairBillStatusService bsRepairBillStatusService;

    @Resource
    private IApprovalPermissionService approvalPermissionService;

    /**
     * 查询维修单
     *
     * @param id 维修单主键
     * @return 维修单
     */
    @Override
    public BsRepairBill selectBsRepairBillById(Long id) {
        return bsRepairBillMapper.selectBsRepairBillById(id);
    }

    /**
     * 查询维修单列表
     *
     * @param bsRepairBill 维修单
     * @return 维修单
     */
    @Override
    public List<BsRepairBill> selectBsRepairBillList(BsRepairBill bsRepairBill) {
        List<BsRepairBill> list = bsRepairBillMapper.selectBsRepairBillList(bsRepairBill);

        // 为每个维修单设置当前用户是否可审批
        if (list != null && !list.isEmpty()) {
            for (BsRepairBill repairBill : list) {
                boolean canApprove = false;

                // 只有在固定审批流程且有审批阶段时才判断权限
                if ("fixed".equals(repairBill.getApprovalType()) &&
                    StringUtils.isNotEmpty(repairBill.getAuditStage())) {
                    canApprove = approvalPermissionService.canApproveRepairBill(
                        repairBill.getId(), repairBill.getAuditStage());
                }

                repairBill.setCanApprove(canApprove);
            }
        }

        return list;
    }

    /**
     * 新增维修单
     *
     * @param bsRepairBill 维修单
     * @return 结果
     */
    @Override
    public int insertBsRepairBill(BsRepairBill bsRepairBill) {
        bsRepairBill.setCode(Seq.getId());
        return bsRepairBillMapper.insertBsRepairBill(bsRepairBill);
    }

    @Transactional
    @Override
    public int insertBsRepairBillBatch(List<BsRepairBill> bsRepairBillList) {
        return StreamUtil.of(bsRepairBillList)
                .mapToInt(this::insertBsRepairBill)
                .sum();
    }

    /**
     * 修改维修单
     *
     * @param bsRepairBill 维修单
     * @return 结果
     */
    @Override
    public int updateBsRepairBill(BsRepairBill bsRepairBill) {
        return bsRepairBillMapper.updateBsRepairBill(bsRepairBill);
    }

    @Transactional
    @Override
    public int updateBsRepairBillBatch(List<BsRepairBill> bsRepairBillList) {
        return StreamUtil.of(bsRepairBillList)
                .mapToInt(this::updateBsRepairBill)
                .sum();
    }

    /**
     * 批量删除维修单
     *
     * @param ids 需要删除的维修单主键
     * @return 结果
     */
    @Override
    public int deleteBsRepairBillByIds(Long[] ids) {
        return bsRepairBillMapper.deleteBsRepairBillByIds(ids);
    }

    /**
     * 删除维修单信息
     *
     * @param id 维修单主键
     * @return 结果
     */
    @Override
    public int deleteBsRepairBillById(Long id) {
        return bsRepairBillMapper.deleteBsRepairBillById(id);
    }

    // ==================== 维修单状态流转相关接口实现 ====================

    @Override
    public int cancelRepairBill(Long repairBillId, String reason) {
        return bsRepairBillStatusService.cancelRepairBill(repairBillId, reason);
    }

    @Override
    public int createPartRequest(Long repairBillId, BsPartRequestBill partRequestBill) {
        return bsRepairBillStatusService.createPartRequest(repairBillId, partRequestBill);
    }

    @Override
    public int confirmPartRequestSuccess(Long repairBillId) {
        return bsRepairBillStatusService.confirmPartRequestSuccess(repairBillId);
    }

    @Override
    public int dispatchRepairBill(Long repairBillId, String dispatchType, Long targetUserId, String targetUserName) {
        return bsRepairBillStatusService.dispatchRepairBill(repairBillId, dispatchType, targetUserId, targetUserName);
    }

    @Override
    public int confirmCustomerDispatchApproval(Long repairBillId) {
        return bsRepairBillStatusService.confirmCustomerDispatchApproval(repairBillId);
    }

    @Override
    public int auditStage1(Long repairBillId, boolean approved, String opinion) {
        return bsRepairBillStatusService.auditStage1(repairBillId, approved, opinion);
    }

    @Override
    public int auditStage2(Long repairBillId, boolean approved, String opinion, Double repairAmount) {
        return bsRepairBillStatusService.auditStage2(repairBillId, approved, opinion, repairAmount);
    }

    @Override
    public int auditStage3(Long repairBillId, boolean approved, String opinion, Long repairEngineerId, String repairEngineerName) {
        return bsRepairBillStatusService.auditStage3(repairBillId, approved, opinion, repairEngineerId, repairEngineerName);
    }

    @Override
    public int auditStage4(Long repairBillId, boolean approved, String opinion) {
        return bsRepairBillStatusService.auditStage4(repairBillId, approved, opinion);
    }

    @Override
    public int completeRepair(Long repairBillId, String solveMethod, String solveImg) {
        return bsRepairBillStatusService.completeRepair(repairBillId, solveMethod, solveImg);
    }

    @Override
    public int customerAcceptance(Long repairBillId, boolean accepted, Double checkRate, String checkDescription, String rejectionReason) {
        return bsRepairBillStatusService.customerAcceptance(repairBillId, accepted, checkRate, checkDescription, rejectionReason);
    }

    @Override
    @Transactional
    public Long createRepairBillFromFault(Long faultBillId) {
        return bsRepairBillStatusService.createRepairBillFromFault(faultBillId);
    }
}
