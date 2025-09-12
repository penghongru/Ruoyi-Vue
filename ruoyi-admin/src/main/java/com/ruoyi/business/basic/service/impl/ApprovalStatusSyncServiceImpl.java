package com.ruoyi.business.basic.service.impl;

import com.ruoyi.business.basic.domain.*;
import com.ruoyi.business.basic.service.*;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.statistic.service.impl.IndexBasicService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * 审批状态同步服务实现
 * 
 * @author hongru
 * @date 2025-01-14
 */
@Service
public class ApprovalStatusSyncServiceImpl implements IApprovalStatusSyncService {
    
    private static final Logger log = LoggerFactory.getLogger(ApprovalStatusSyncServiceImpl.class);
    
    @Resource
    private IBsProductionRecordService bsProductionRecordService;
    
    @Resource
    private IBsMaterialCostRecordService bsMaterialCostRecordService;
    
    @Resource
    private IBsDeviceStopRecordService bsDeviceStopRecordService;
    
    @Resource
    private IBsElectricityCostService bsElectricityCostService;
    
    @Resource
    private IBsWaterCostService bsWaterCostService;

    @Resource
    private IndexBasicService indexBasicService;

    
    @Override
    public void syncApprovalStatus(String approvalType, Long beApprovalId, String approvalStatus, Long approvalOrderId) {
        try {
            log.info("开始同步审批状态，审批类型: {}, 数据ID: {}, 状态: {}", approvalType, beApprovalId, approvalStatus);
            
            switch (approvalType) {
                case "production_record":
                    syncProductionRecordStatus(beApprovalId, approvalStatus, approvalOrderId);
                    break;
                case "material_cost":
                    syncMaterialCostStatus(beApprovalId, approvalStatus, approvalOrderId);
                    break;
                case "device_stop":
                    syncDeviceStopStatus(beApprovalId, approvalStatus, approvalOrderId);
                    break;
                case "electricity_cost":
                    syncElectricityCostStatus(beApprovalId, approvalStatus, approvalOrderId);
                    break;
                case "water_cost":
                    syncWaterCostStatus(beApprovalId, approvalStatus, approvalOrderId);
                    break;
                default:
                    log.warn("未知的审批类型: {}", approvalType);
            }
            
            log.info("审批状态同步完成，审批类型: {}, 数据ID: {}", approvalType, beApprovalId);
            
        } catch (Exception e) {
            log.error("同步审批状态失败，审批类型: {}, 数据ID: {}", approvalType, beApprovalId, e);
        }
    }
    
    @Override
    public void onApprovalApproved(String approvalType, Long beApprovalId, Long approvalOrderId) {
        syncApprovalStatus(approvalType, beApprovalId, "approved", approvalOrderId);
    }
    
    @Override
    public void onApprovalRejected(String approvalType, Long beApprovalId, Long approvalOrderId) {
        syncApprovalStatus(approvalType, beApprovalId, "rejected", approvalOrderId);
    }
    
    /**
     * 同步产值记录审批状态
     */
    private void syncProductionRecordStatus(Long recordId, String approvalStatus, Long approvalOrderId) {
        BsProductionRecord record = bsProductionRecordService.selectBsProductionRecordById(recordId);
        if (record != null) {
            record.setApprovalStatus(approvalStatus);
            record.setApprovalOrderId(approvalOrderId);
            bsProductionRecordService.updateBsProductionRecord(record);
            indexBasicService.clearProductionValueDayCache(DateUtils.parseDateToStr("yyyy-MM-dd", record.getRecordDay()));
            log.info("产值记录审批状态已更新，记录ID: {}, 状态: {}", recordId, approvalStatus);
        } else {
            log.warn("产值记录不存在，记录ID: {}", recordId);
        }
    }
    
    /**
     * 同步物料损耗审批状态
     */
    private void syncMaterialCostStatus(Long recordId, String approvalStatus, Long approvalOrderId) {
        BsMaterialCostRecord record = bsMaterialCostRecordService.selectBsMaterialCostRecordById(recordId);
        if (record != null) {
            record.setApprovalStatus(approvalStatus);
            record.setApprovalOrderId(approvalOrderId);
            bsMaterialCostRecordService.updateBsMaterialCostRecord(record);
            indexBasicService.clearMaterialCostDayCache(DateUtils.parseDateToStr("yyyy-MM-dd", record.getDay()));
            log.info("物料损耗记录审批状态已更新，记录ID: {}, 状态: {}", recordId, approvalStatus);
        } else {
            log.warn("物料损耗记录不存在，记录ID: {}", recordId);
        }
    }
    
    /**
     * 同步设备停机记录审批状态
     */
    private void syncDeviceStopStatus(Long recordId, String approvalStatus, Long approvalOrderId) {
        BsDeviceStopRecord record = bsDeviceStopRecordService.selectBsDeviceStopRecordById(recordId);
        if (record != null) {
            record.setApprovalStatus(approvalStatus);
            record.setApprovalOrderId(approvalOrderId);
            bsDeviceStopRecordService.updateBsDeviceStopRecord(record);
            indexBasicService.clearDeviceStopRateDayCache(DateUtils.parseDateToStr("yyyy-MM-dd", record.getStartTime()));
            log.info("设备停机记录审批状态已更新，记录ID: {}, 状态: {}", recordId, approvalStatus);
        } else {
            log.warn("设备停机记录不存在，记录ID: {}", recordId);
        }
    }
    
    /**
     * 同步电耗审批状态
     */
    private void syncElectricityCostStatus(Long recordId, String approvalStatus, Long approvalOrderId) {
        BsElectricityCost record = bsElectricityCostService.selectBsElectricityCostById(recordId);
        if (record != null) {
            record.setApprovalStatus(approvalStatus);
            record.setApprovalOrderId(approvalOrderId);
            bsElectricityCostService.updateBsElectricityCost(record);
            indexBasicService.clearElectricityCostDayCache(DateUtils.parseDateToStr("yyyy-MM-dd", record.getRecordDay()));
            log.info("电耗记录审批状态已更新，记录ID: {}, 状态: {}", recordId, approvalStatus);
        } else {
            log.warn("电耗记录不存在，记录ID: {}", recordId);
        }
    }
    
    /**
     * 同步水耗审批状态
     */
    private void syncWaterCostStatus(Long recordId, String approvalStatus, Long approvalOrderId) {
        BsWaterCost record = bsWaterCostService.selectBsWaterCostById(recordId);
        if (record != null) {
            record.setApprovalStatus(approvalStatus);
            record.setApprovalOrderId(approvalOrderId);
            bsWaterCostService.updateBsWaterCost(record);
            indexBasicService.clearWaterCostDayCache(DateUtils.parseDateToStr("yyyy-MM-dd", record.getRecordDay()));
            log.info("水耗记录审批状态已更新，记录ID: {}, 状态: {}", recordId, approvalStatus);
        } else {
            log.warn("水耗记录不存在，记录ID: {}", recordId);
        }
    }
}
