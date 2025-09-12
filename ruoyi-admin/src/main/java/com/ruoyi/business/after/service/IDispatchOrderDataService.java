package com.ruoyi.business.after.service;

import com.ruoyi.business.after.domain.dto.DispatchOrderDTO;
import com.ruoyi.common.core.domain.AjaxResult;

/**
 * 派工单数据服务接口
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
public interface IDispatchOrderDataService {

    /**
     * 根据维修单ID生成派工单数据
     * 
     * @param repairBillId 维修单ID
     * @return 派工单数据
     */
    AjaxResult generateDispatchOrderData(Long repairBillId);

    /**
     * 根据维修单ID获取派工单数据DTO
     * 
     * @param repairBillId 维修单ID
     * @return 派工单数据DTO
     */
    DispatchOrderDTO getDispatchOrderDTO(Long repairBillId);

    /**
     * 验证维修单是否可以生成派工单
     * 
     * @param repairBillId 维修单ID
     * @return 验证结果
     */
    AjaxResult validateRepairBillForDispatch(Long repairBillId);

    /**
     * 根据维修单编号生成派工单数据
     * 
     * @param repairBillCode 维修单编号
     * @return 派工单数据
     */
    AjaxResult generateDispatchOrderDataByCode(String repairBillCode);
}
