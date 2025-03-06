package com.ruoyi.finance.service;

import java.util.List;
import com.ruoyi.finance.domain.PaymentFlow;

/**
 * 收付流水Service接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface IPaymentFlowService {
    /**
     * 查询收付流水
     * 
     * @param id 收付流水主键
     * @return 收付流水
     */
    PaymentFlow selectPaymentFlowById(Long id);

    /**
     * 查询收付流水列表
     * 
     * @param paymentFlow 收付流水
     * @return 收付流水集合
     */
    List<PaymentFlow> selectPaymentFlowList(PaymentFlow paymentFlow);

    /**
     * 新增收付流水
     * 
     * @param paymentFlow 收付流水
     * @return 结果
     */
    int insertPaymentFlow(PaymentFlow paymentFlow);

    /**
     * 批量新增收付流水
     *
     * @param paymentFlowList 收付流水集合
     * @return 结果
     */
    int insertPaymentFlowBatch(List<PaymentFlow> paymentFlowList);

    /**
     * 修改收付流水
     * 
     * @param paymentFlow 收付流水
     * @return 结果
     */
    int updatePaymentFlow(PaymentFlow paymentFlow);

    /**
     * 批量修改收付流水
     * 
     * @param paymentFlowList 收付流水集合
     * @return 结果
     */
    int updatePaymentFlowBatch(List<PaymentFlow> paymentFlowList);

    /**
     * 批量删除收付流水
     * 
     * @param ids 需要删除的收付流水主键集合
     * @return 结果
     */
    int deletePaymentFlowByIds(Long[] ids);

    /**
     * 删除收付流水信息
     * 
     * @param id 收付流水主键
     * @return 结果
     */
    int deletePaymentFlowById(Long id);
}
