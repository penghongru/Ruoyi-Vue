package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.PaymentBill;

import java.util.List;

/**
 * 付款单Mapper接口
 * 
 * @author hongru
 * @date 2024-03-01
 */
public interface PaymentBillMapper {
    /**
     * 查询付款单
     * 
     * @param paymentBillId 付款单主键
     * @return 付款单
     */
    PaymentBill selectPaymentBillByPaymentBillId(Long paymentBillId);

    /**
     * 查询付款单列表
     * 
     * @param paymentBill 付款单
     * @return 付款单集合
     */
    List<PaymentBill> selectPaymentBillList(PaymentBill paymentBill);

    /**
     * 新增付款单
     * 
     * @param paymentBill 付款单
     * @return 结果
     */
    int insertPaymentBill(PaymentBill paymentBill);

    /**
     * 修改付款单
     * 
     * @param paymentBill 付款单
     * @return 结果
     */
    int updatePaymentBill(PaymentBill paymentBill);

    /**
     * 删除付款单
     * 
     * @param paymentBillId 付款单主键
     * @return 结果
     */
    int deletePaymentBillByPaymentBillId(Long paymentBillId);

    /**
     * 批量删除付款单
     * 
     * @param paymentBillIds 需要删除的数据主键集合
     * @return 结果
     */
    int deletePaymentBillByPaymentBillIds(Long[] paymentBillIds);
}
