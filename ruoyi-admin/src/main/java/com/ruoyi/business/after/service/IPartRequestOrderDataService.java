package com.ruoyi.business.after.service;

import com.ruoyi.business.after.domain.dto.PartRequestOrderDTO;
import com.ruoyi.common.core.domain.AjaxResult;

/**
 * 配件申请单数据服务接口
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
public interface IPartRequestOrderDataService {

    /**
     * 根据配件申请单ID生成配件申请单数据
     * 
     * @param partRequestBillId 配件申请单ID
     * @return 配件申请单数据
     */
    AjaxResult generatePartRequestOrderData(Long partRequestBillId);

    /**
     * 根据配件申请单编号生成配件申请单数据
     * 
     * @param partRequestBillCode 配件申请单编号
     * @return 配件申请单数据
     */
    AjaxResult generatePartRequestOrderDataByCode(String partRequestBillCode);

    /**
     * 验证配件申请单是否可以生成配件申请单
     * 
     * @param partRequestBillId 配件申请单ID
     * @return 验证结果
     */
    AjaxResult validatePartRequestOrder(Long partRequestBillId);

    /**
     * 组装配件申请单数据
     * 
     * @param partRequestBillId 配件申请单ID
     * @return 配件申请单数据传输对象
     */
    PartRequestOrderDTO assemblePartRequestOrderData(Long partRequestBillId);
}
