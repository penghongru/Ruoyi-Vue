package com.ruoyi.business.after.service;

import java.util.List;
import com.ruoyi.business.after.domain.BsRepairBillStatusLog;

/**
 * 维修单状态流转日志Service接口
 * 
 * @author system
 * @date 2025-09-10
 */
public interface IBsRepairBillStatusLogService {
    /**
     * 查询维修单状态流转日志
     * 
     * @param id 维修单状态流转日志主键
     * @return 维修单状态流转日志
     */
    BsRepairBillStatusLog selectBsRepairBillStatusLogById(Long id);

    /**
     * 查询维修单状态流转日志列表
     * 
     * @param bsRepairBillStatusLog 维修单状态流转日志
     * @return 维修单状态流转日志集合
     */
    List<BsRepairBillStatusLog> selectBsRepairBillStatusLogList(BsRepairBillStatusLog bsRepairBillStatusLog);

    /**
     * 根据维修单ID查询状态流转日志
     * 
     * @param repairBillId 维修单ID
     * @return 维修单状态流转日志集合
     */
    List<BsRepairBillStatusLog> selectBsRepairBillStatusLogByRepairBillId(Long repairBillId);

    /**
     * 新增维修单状态流转日志
     * 
     * @param bsRepairBillStatusLog 维修单状态流转日志
     * @return 结果
     */
    int insertBsRepairBillStatusLog(BsRepairBillStatusLog bsRepairBillStatusLog);

    /**
     * 修改维修单状态流转日志
     * 
     * @param bsRepairBillStatusLog 维修单状态流转日志
     * @return 结果
     */
    int updateBsRepairBillStatusLog(BsRepairBillStatusLog bsRepairBillStatusLog);

    /**
     * 批量删除维修单状态流转日志
     * 
     * @param ids 需要删除的维修单状态流转日志主键集合
     * @return 结果
     */
    int deleteBsRepairBillStatusLogByIds(Long[] ids);

    /**
     * 删除维修单状态流转日志信息
     * 
     * @param id 维修单状态流转日志主键
     * @return 结果
     */
    int deleteBsRepairBillStatusLogById(Long id);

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
    int logStatusChange(Long repairBillId, String repairBillCode, String fromStatus, String toStatus, 
                       String operationType, String operationReason, String remark);
}
