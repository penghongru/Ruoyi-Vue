package com.ruoyi.business.after.service.impl;

import java.util.List;
import java.util.Date;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.stereotype.Service;
import com.ruoyi.business.after.mapper.BsRepairBillStatusLogMapper;
import com.ruoyi.business.after.domain.BsRepairBillStatusLog;
import com.ruoyi.business.after.service.IBsRepairBillStatusLogService;

import javax.annotation.Resource;

/**
 * 维修单状态流转日志Service业务层处理
 *
 * @author system
 * @date 2025-09-10
 */
@Service
public class BsRepairBillStatusLogServiceImpl implements IBsRepairBillStatusLogService {
    @Resource
    private BsRepairBillStatusLogMapper bsRepairBillStatusLogMapper;

    /**
     * 查询维修单状态流转日志
     *
     * @param id 维修单状态流转日志主键
     * @return 维修单状态流转日志
     */
    @Override
    public BsRepairBillStatusLog selectBsRepairBillStatusLogById(Long id) {
        return bsRepairBillStatusLogMapper.selectBsRepairBillStatusLogById(id);
    }

    /**
     * 查询维修单状态流转日志列表
     *
     * @param bsRepairBillStatusLog 维修单状态流转日志
     * @return 维修单状态流转日志
     */
    @Override
    public List<BsRepairBillStatusLog> selectBsRepairBillStatusLogList(BsRepairBillStatusLog bsRepairBillStatusLog) {
        return bsRepairBillStatusLogMapper.selectBsRepairBillStatusLogList(bsRepairBillStatusLog);
    }

    /**
     * 根据维修单ID查询状态流转日志
     *
     * @param repairBillId 维修单ID
     * @return 维修单状态流转日志集合
     */
    @Override
    public List<BsRepairBillStatusLog> selectBsRepairBillStatusLogByRepairBillId(Long repairBillId) {
        return bsRepairBillStatusLogMapper.selectBsRepairBillStatusLogByRepairBillId(repairBillId);
    }

    /**
     * 新增维修单状态流转日志
     *
     * @param bsRepairBillStatusLog 维修单状态流转日志
     * @return 结果
     */
    @Override
    public int insertBsRepairBillStatusLog(BsRepairBillStatusLog bsRepairBillStatusLog) {
        return bsRepairBillStatusLogMapper.insertBsRepairBillStatusLog(bsRepairBillStatusLog);
    }

    /**
     * 修改维修单状态流转日志
     *
     * @param bsRepairBillStatusLog 维修单状态流转日志
     * @return 结果
     */
    @Override
    public int updateBsRepairBillStatusLog(BsRepairBillStatusLog bsRepairBillStatusLog) {
        return bsRepairBillStatusLogMapper.updateBsRepairBillStatusLog(bsRepairBillStatusLog);
    }

    /**
     * 批量删除维修单状态流转日志
     *
     * @param ids 需要删除的维修单状态流转日志主键
     * @return 结果
     */
    @Override
    public int deleteBsRepairBillStatusLogByIds(Long[] ids) {
        return bsRepairBillStatusLogMapper.deleteBsRepairBillStatusLogByIds(ids);
    }

    /**
     * 删除维修单状态流转日志信息
     *
     * @param id 维修单状态流转日志主键
     * @return 结果
     */
    @Override
    public int deleteBsRepairBillStatusLogById(Long id) {
        return bsRepairBillStatusLogMapper.deleteBsRepairBillStatusLogById(id);
    }

    /**
     * 记录维修单状态流转日志
     *
     * @param repairBillId 维修单ID
     * @param repairBillCode 维修单号
     * @param fromStatus 原状态
     * @param toStatus 目标状态
     * @param operationType 操作类型
     * @param operationReason 操作原因
     * @param remark 备注
     * @return 结果
     */
    @Override
    public int logStatusChange(Long repairBillId, String repairBillCode, String fromStatus, String toStatus, 
                              String operationType, String operationReason, String remark) {
        BsRepairBillStatusLog statusLog = new BsRepairBillStatusLog();
        statusLog.setRepairBillId(repairBillId);
        statusLog.setRepairBillCode(repairBillCode);
        statusLog.setFromStatus(fromStatus);
        statusLog.setToStatus(toStatus);
        statusLog.setOperationType(operationType);
        statusLog.setOperationReason(operationReason);
        statusLog.setOperatorId(SecurityUtils.getUserId());
        statusLog.setOperatorName(SecurityUtils.getUsername());
        statusLog.setOperationTime(DateUtils.getNowDate());
        statusLog.setRemark(remark);
        
        return bsRepairBillStatusLogMapper.insertBsRepairBillStatusLog(statusLog);
    }
}
