package com.ruoyi.business.after.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.after.domain.BsPartRequestBill;
import com.ruoyi.business.after.domain.BsPartRequestBillDetail;
import com.ruoyi.business.after.domain.BsPartRequestBillStatusLog;
import com.ruoyi.business.after.mapper.BsPartRequestBillMapper;
import com.ruoyi.business.after.mapper.BsPartRequestBillDetailMapper;
import com.ruoyi.business.after.mapper.BsPartRequestBillStatusLogMapper;
import com.ruoyi.business.after.service.IBsPartRequestBillStatusService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;

/**
 * 配件申请单状态流转Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
@Service
public class BsPartRequestBillStatusServiceImpl implements IBsPartRequestBillStatusService {
    
    private static final Logger log = LoggerFactory.getLogger(BsPartRequestBillStatusServiceImpl.class);

    @Resource
    private BsPartRequestBillMapper partRequestBillMapper;

    @Resource
    private BsPartRequestBillDetailMapper partRequestBillDetailMapper;

    @Resource
    private BsPartRequestBillStatusLogMapper partRequestBillStatusLogMapper;

    // 审批阶段常量
    private static final String STAGE_SALES_REVIEW = "sales_review";
    private static final String STAGE_SERVICE_REVIEW = "service_review";
    private static final String STAGE_FINANCE_REVIEW = "finance_review";
    private static final String STAGE_WAREHOUSE_OUT = "warehouse_out";

    // 审批状态常量
    private static final String STATUS_PENDING = "pending";
    private static final String STATUS_PROCESSING = "processing";
    private static final String STATUS_APPROVED = "approved";
    private static final String STATUS_REJECTED = "rejected";
    private static final String STATUS_COMPLETED = "completed";

    // 操作类型常量
    private static final String OPERATION_APPROVE = "approve";
    private static final String OPERATION_REJECT = "reject";
    private static final String OPERATION_RETURN = "return";
    private static final String OPERATION_COMPLETE = "complete";

    // 财务审核金额阈值
    private static final BigDecimal FINANCE_REVIEW_THRESHOLD = new BigDecimal("1000.00");

    @Override
    @Transactional
    public AjaxResult salesReview(Long partRequestBillId, boolean approved, String opinion, 
                                 String faultDescription, String faultImages) {
        try {
            BsPartRequestBill partRequestBill = partRequestBillMapper.selectBsPartRequestBillById(partRequestBillId);
            if (partRequestBill == null) {
                return AjaxResult.error("配件申请单不存在");
            }

            if (!STAGE_SALES_REVIEW.equals(partRequestBill.getApprovalStage())) {
                return AjaxResult.error("当前不是销售审核阶段");
            }

            String fromStage = partRequestBill.getApprovalStage();
            String fromStatus = partRequestBill.getApprovalStatus();
            
            // 更新审核信息
            partRequestBill.setSalesReviewerId(SecurityUtils.getUserId());
            partRequestBill.setSalesReviewerName(SecurityUtils.getUsername());
            partRequestBill.setSalesReviewTime(new Date());
            partRequestBill.setSalesReviewOpinion(opinion);
            
            // 更新故障信息
            if (StringUtils.isNotEmpty(faultDescription)) {
                partRequestBill.setFaultDescription(faultDescription);
            }
            if (StringUtils.isNotEmpty(faultImages)) {
                partRequestBill.setFaultImages(faultImages);
            }

            if (approved) {
                // 审核通过，进入下一阶段
                partRequestBill.setApprovalStage(STAGE_SERVICE_REVIEW);
                partRequestBill.setApprovalStatus(STATUS_PENDING);
                
                // 记录日志
                recordStatusLog(partRequestBill, fromStage, STAGE_SERVICE_REVIEW, 
                              fromStatus, STATUS_PENDING, OPERATION_APPROVE, opinion);
                
                log.info("配件申请单[{}]销售审核通过，进入客服审核阶段", partRequestBill.getCode());
            } else {
                // 审核1被驳回，修改状态为'已驳回'
                partRequestBill.setApprovalStatus(STATUS_REJECTED);
                
                // 记录日志
                recordStatusLog(partRequestBill, fromStage, fromStage, 
                              fromStatus, STATUS_REJECTED, OPERATION_REJECT, opinion);
                
                log.info("配件申请单[{}]销售审核被驳回", partRequestBill.getCode());
            }

            partRequestBillMapper.updateBsPartRequestBill(partRequestBill);
            
            return AjaxResult.success("销售审核操作成功");
            
        } catch (Exception e) {
            log.error("销售审核操作失败", e);
            return AjaxResult.error("销售审核操作失败：" + e.getMessage());
        }
    }

    @Override
    @Transactional
    public AjaxResult serviceReview(Long partRequestBillId, boolean approved, String opinion, 
                                   List<BsPartRequestBillDetail> partDetails) {
        try {
            BsPartRequestBill partRequestBill = partRequestBillMapper.selectBsPartRequestBillById(partRequestBillId);
            if (partRequestBill == null) {
                return AjaxResult.error("配件申请单不存在");
            }

            if (!STAGE_SERVICE_REVIEW.equals(partRequestBill.getApprovalStage())) {
                return AjaxResult.error("当前不是客服审核阶段");
            }

            String fromStage = partRequestBill.getApprovalStage();
            String fromStatus = partRequestBill.getApprovalStatus();
            
            // 更新审核信息
            partRequestBill.setServiceReviewerId(SecurityUtils.getUserId());
            partRequestBill.setServiceReviewerName(SecurityUtils.getUsername());
            partRequestBill.setServiceReviewTime(new Date());
            partRequestBill.setServiceReviewOpinion(opinion);

            if (approved) {
                // 保存配件明细
                if (partDetails != null && !partDetails.isEmpty()) {
                    // 先删除原有明细
                    partRequestBillDetailMapper.deleteByPartRequestBillId(partRequestBillId);
                    
                    // 插入新明细
                    for (BsPartRequestBillDetail detail : partDetails) {
                        detail.setPartRequestBillId(partRequestBillId);
                        detail.setCreateBy(SecurityUtils.getUsername());
                        detail.setCreateTime(new Date());
                        partRequestBillDetailMapper.insertBsPartRequestBillDetail(detail);
                    }
                    
                    // 计算总金额
                    BigDecimal totalAmount = calculateTotalAmount(partDetails);
                    partRequestBill.setTotalAmount(totalAmount);
                    
                    // 判断下一阶段
                    String nextStage = getNextStage(STAGE_SERVICE_REVIEW, totalAmount);
                    partRequestBill.setApprovalStage(nextStage);
                    partRequestBill.setApprovalStatus(STATUS_PENDING);
                    
                    // 记录日志
                    recordStatusLog(partRequestBill, fromStage, nextStage, 
                                  fromStatus, STATUS_PENDING, OPERATION_APPROVE, opinion);
                    
                    log.info("配件申请单[{}]客服审核通过，总金额{}元，进入{}阶段", 
                            partRequestBill.getCode(), totalAmount, nextStage);
                } else {
                    return AjaxResult.error("配件明细不能为空");
                }
            } else {
                // 客服审核被驳回，返回销售审核阶段
                partRequestBill.setApprovalStage(STAGE_SALES_REVIEW);
                partRequestBill.setApprovalStatus(STATUS_PENDING);
                
                // 记录日志
                recordStatusLog(partRequestBill, fromStage, STAGE_SALES_REVIEW, 
                              fromStatus, STATUS_PENDING, OPERATION_RETURN, opinion);
                
                log.info("配件申请单[{}]客服审核被驳回，返回销售审核阶段", partRequestBill.getCode());
            }

            partRequestBillMapper.updateBsPartRequestBill(partRequestBill);
            
            return AjaxResult.success("客服审核操作成功");
            
        } catch (Exception e) {
            log.error("客服审核操作失败", e);
            return AjaxResult.error("客服审核操作失败：" + e.getMessage());
        }
    }

    @Override
    @Transactional
    public AjaxResult financeReview(Long partRequestBillId, boolean approved, String opinion) {
        try {
            BsPartRequestBill partRequestBill = partRequestBillMapper.selectBsPartRequestBillById(partRequestBillId);
            if (partRequestBill == null) {
                return AjaxResult.error("配件申请单不存在");
            }

            if (!STAGE_FINANCE_REVIEW.equals(partRequestBill.getApprovalStage())) {
                return AjaxResult.error("当前不是财务审核阶段");
            }

            String fromStage = partRequestBill.getApprovalStage();
            String fromStatus = partRequestBill.getApprovalStatus();
            
            // 更新审核信息
            partRequestBill.setFinanceReviewerId(SecurityUtils.getUserId());
            partRequestBill.setFinanceReviewerName(SecurityUtils.getUsername());
            partRequestBill.setFinanceReviewTime(new Date());
            partRequestBill.setFinanceReviewOpinion(opinion);

            if (approved) {
                // 财务审核通过，进入出库阶段
                partRequestBill.setApprovalStage(STAGE_WAREHOUSE_OUT);
                partRequestBill.setApprovalStatus(STATUS_PENDING);
                
                // 记录日志
                recordStatusLog(partRequestBill, fromStage, STAGE_WAREHOUSE_OUT, 
                              fromStatus, STATUS_PENDING, OPERATION_APPROVE, opinion);
                
                log.info("配件申请单[{}]财务审核通过，进入出库阶段", partRequestBill.getCode());
            } else {
                // 财务审核被驳回，返回客服审核阶段
                partRequestBill.setApprovalStage(STAGE_SERVICE_REVIEW);
                partRequestBill.setApprovalStatus(STATUS_PENDING);
                
                // 记录日志
                recordStatusLog(partRequestBill, fromStage, STAGE_SERVICE_REVIEW, 
                              fromStatus, STATUS_PENDING, OPERATION_RETURN, opinion);
                
                log.info("配件申请单[{}]财务审核被驳回，返回客服审核阶段", partRequestBill.getCode());
            }

            partRequestBillMapper.updateBsPartRequestBill(partRequestBill);
            
            return AjaxResult.success("财务审核操作成功");
            
        } catch (Exception e) {
            log.error("财务审核操作失败", e);
            return AjaxResult.error("财务审核操作失败：" + e.getMessage());
        }
    }

    @Override
    @Transactional
    public AjaxResult warehouseOut(Long partRequestBillId, String opinion) {
        try {
            BsPartRequestBill partRequestBill = partRequestBillMapper.selectBsPartRequestBillById(partRequestBillId);
            if (partRequestBill == null) {
                return AjaxResult.error("配件申请单不存在");
            }

            if (!STAGE_WAREHOUSE_OUT.equals(partRequestBill.getApprovalStage())) {
                return AjaxResult.error("当前不是出库阶段");
            }

            String fromStage = partRequestBill.getApprovalStage();
            String fromStatus = partRequestBill.getApprovalStatus();
            
            // 更新出库信息
            partRequestBill.setWarehouseOperatorId(SecurityUtils.getUserId());
            partRequestBill.setWarehouseOperatorName(SecurityUtils.getUsername());
            partRequestBill.setWarehouseOutTime(new Date());
            partRequestBill.setWarehouseOutOpinion(opinion);
            partRequestBill.setDispatchDate(new Date()); // 设置发货时间
            
            // 完成流程
            partRequestBill.setApprovalStatus(STATUS_COMPLETED);
            
            // 记录日志
            recordStatusLog(partRequestBill, fromStage, fromStage, 
                          fromStatus, STATUS_COMPLETED, OPERATION_COMPLETE, opinion);
            
            partRequestBillMapper.updateBsPartRequestBill(partRequestBill);
            
            log.info("配件申请单[{}]出库完成", partRequestBill.getCode());
            
            return AjaxResult.success("配件出库操作成功");
            
        } catch (Exception e) {
            log.error("配件出库操作失败", e);
            return AjaxResult.error("配件出库操作失败：" + e.getMessage());
        }
    }

    @Override
    @Transactional
    public AjaxResult rejectApplication(Long partRequestBillId, String currentStage, String opinion) {
        try {
            BsPartRequestBill partRequestBill = partRequestBillMapper.selectBsPartRequestBillById(partRequestBillId);
            if (partRequestBill == null) {
                return AjaxResult.error("配件申请单不存在");
            }

            String fromStage = partRequestBill.getApprovalStage();
            String fromStatus = partRequestBill.getApprovalStatus();

            if (STAGE_SALES_REVIEW.equals(currentStage)) {
                // 审核1被驳回，修改状态为'已驳回'
                partRequestBill.setApprovalStatus(STATUS_REJECTED);
                partRequestBill.setSalesReviewerId(SecurityUtils.getUserId());
                partRequestBill.setSalesReviewerName(SecurityUtils.getUsername());
                partRequestBill.setSalesReviewTime(new Date());
                partRequestBill.setSalesReviewOpinion(opinion);

                recordStatusLog(partRequestBill, fromStage, fromStage,
                              fromStatus, STATUS_REJECTED, OPERATION_REJECT, opinion);

                log.info("配件申请单[{}]在销售审核阶段被驳回", partRequestBill.getCode());
            } else {
                // 后续流程被驳回，返回上一流程
                String previousStage = getPreviousStage(currentStage);
                partRequestBill.setApprovalStage(previousStage);
                partRequestBill.setApprovalStatus(STATUS_PENDING);

                // 根据当前阶段设置审核人信息
                if (STAGE_SERVICE_REVIEW.equals(currentStage)) {
                    partRequestBill.setServiceReviewerId(SecurityUtils.getUserId());
                    partRequestBill.setServiceReviewerName(SecurityUtils.getUsername());
                    partRequestBill.setServiceReviewTime(new Date());
                    partRequestBill.setServiceReviewOpinion(opinion);
                } else if (STAGE_FINANCE_REVIEW.equals(currentStage)) {
                    partRequestBill.setFinanceReviewerId(SecurityUtils.getUserId());
                    partRequestBill.setFinanceReviewerName(SecurityUtils.getUsername());
                    partRequestBill.setFinanceReviewTime(new Date());
                    partRequestBill.setFinanceReviewOpinion(opinion);
                }

                recordStatusLog(partRequestBill, fromStage, previousStage,
                              fromStatus, STATUS_PENDING, OPERATION_RETURN, opinion);

                log.info("配件申请单[{}]在{}阶段被驳回，返回{}阶段",
                        partRequestBill.getCode(), currentStage, previousStage);
            }

            partRequestBillMapper.updateBsPartRequestBill(partRequestBill);

            return AjaxResult.success("驳回操作成功");

        } catch (Exception e) {
            log.error("驳回操作失败", e);
            return AjaxResult.error("驳回操作失败：" + e.getMessage());
        }
    }

    @Override
    public AjaxResult getPartRequestBillDetail(Long partRequestBillId) {
        try {
            BsPartRequestBill partRequestBill = partRequestBillMapper.selectBsPartRequestBillById(partRequestBillId);
            if (partRequestBill == null) {
                return AjaxResult.error("配件申请单不存在");
            }

            // 获取配件明细
            List<BsPartRequestBillDetail> partDetails = partRequestBillDetailMapper.selectByPartRequestBillId(partRequestBillId);

            // 获取流转日志
            List<BsPartRequestBillStatusLog> statusLogs = getStatusLogs(partRequestBillId);

            Map<String, Object> result = new HashMap<>();
            result.put("partRequestBill", partRequestBill);
            result.put("partDetails", partDetails);
            result.put("statusLogs", statusLogs);

            return AjaxResult.success(result);

        } catch (Exception e) {
            log.error("获取配件申请单详情失败", e);
            return AjaxResult.error("获取配件申请单详情失败：" + e.getMessage());
        }
    }

    @Override
    public List<BsPartRequestBillStatusLog> getStatusLogs(Long partRequestBillId) {
        return partRequestBillStatusLogMapper.selectByPartRequestBillId(partRequestBillId);
    }

    @Override
    public boolean needFinanceReview(BigDecimal totalAmount) {
        return totalAmount != null && totalAmount.compareTo(FINANCE_REVIEW_THRESHOLD) > 0;
    }

    @Override
    public String getNextStage(String currentStage, BigDecimal totalAmount) {
        switch (currentStage) {
            case STAGE_SALES_REVIEW:
                return STAGE_SERVICE_REVIEW;
            case STAGE_SERVICE_REVIEW:
                return needFinanceReview(totalAmount) ? STAGE_FINANCE_REVIEW : STAGE_WAREHOUSE_OUT;
            case STAGE_FINANCE_REVIEW:
                return STAGE_WAREHOUSE_OUT;
            default:
                return currentStage;
        }
    }

    @Override
    public String getPreviousStage(String currentStage) {
        switch (currentStage) {
            case STAGE_SERVICE_REVIEW:
                return STAGE_SALES_REVIEW;
            case STAGE_FINANCE_REVIEW:
                return STAGE_SERVICE_REVIEW;
            case STAGE_WAREHOUSE_OUT:
                return STAGE_FINANCE_REVIEW; // 这里可能需要根据是否经过财务审核来判断
            default:
                return currentStage;
        }
    }

    @Override
    @Transactional
    public void recordStatusLog(BsPartRequestBill partRequestBill, String fromStage, String toStage,
                               String fromStatus, String toStatus, String operationType, String opinion) {
        try {
            BsPartRequestBillStatusLog statusLog = new BsPartRequestBillStatusLog();
            statusLog.setPartRequestBillId(partRequestBill.getId());
            statusLog.setPartRequestBillCode(partRequestBill.getCode());
            statusLog.setFromStage(fromStage);
            statusLog.setToStage(toStage);
            statusLog.setFromStatus(fromStatus);
            statusLog.setToStatus(toStatus);
            statusLog.setOperatorId(SecurityUtils.getUserId());
            statusLog.setOperatorName(SecurityUtils.getUsername());
            statusLog.setOperationType(operationType);
            statusLog.setOpinion(opinion);
            statusLog.setOperationTime(new Date());
            statusLog.setCreateBy(SecurityUtils.getUsername());
            statusLog.setCreateTime(new Date());

            partRequestBillStatusLogMapper.insertBsPartRequestBillStatusLog(statusLog);

        } catch (Exception e) {
            log.error("记录状态流转日志失败", e);
        }
    }

    @Override
    public BigDecimal calculateTotalAmount(List<BsPartRequestBillDetail> partDetails) {
        if (partDetails == null || partDetails.isEmpty()) {
            return BigDecimal.ZERO;
        }

        return partDetails.stream()
                .filter(detail -> detail.getTotalPrice() != null)
                .map(BsPartRequestBillDetail::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
