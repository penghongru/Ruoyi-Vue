package com.ruoyi.business.service;

import com.ruoyi.business.domain.PaymentBill;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 付款单Service接口
 *
 * @author hongru
 * @date 2024-03-01
 */
public interface IPaymentBillService {

    @Transactional
    AjaxResult createPaymentBillByOrder(String paymentType, Long originId);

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
     * 批量新增付款单
     *
     * @param paymentBillList 付款单集合
     * @return 结果
     */
    int insertPaymentBillBatch(List<PaymentBill> paymentBillList);

    /**
     * 修改付款单
     *
     * @param paymentBill 付款单
     * @return 结果
     */
    int updatePaymentBill(PaymentBill paymentBill);

    /**
     * 批量修改付款单
     *
     * @param paymentBillList 付款单集合
     * @return 结果
     */
    int updatePaymentBillBatch(List<PaymentBill> paymentBillList);

    /**
     * 批量删除付款单
     *
     * @param paymentBillIds 需要删除的付款单主键集合
     * @return 结果
     */
    int deletePaymentBillByPaymentBillIds(Long[] paymentBillIds);

    /**
     * 删除付款单信息
     *
     * @param paymentBillId 付款单主键
     * @return 结果
     */
    int deletePaymentBillByPaymentBillId(Long paymentBillId);

    int refreshBillFee(Long paymentBillId);
}
