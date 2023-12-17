package com.ruoyi.finance.service;

import java.util.List;
import com.ruoyi.finance.domain.PaymentBill;
import com.ruoyi.finance.domain.PaymentBillWrapper;

/**
 * 付款单Service接口
 * 
 * @author hongru
 * @date 2023-12-18
 */
public interface IPaymentBillService {
    PaymentBillWrapper wrapper(PaymentBill paymentBill);

    /**
     * 查询付款单
     * 
     * @param id 付款单主键
     * @return 付款单
     */
     PaymentBill selectPaymentBillById(Long id);

    /**
     * 查询付款单列表
     *
     * @param  ids
     * @return 付款单集合
     */
    List<PaymentBill> selectPaymentBillListByIds(Long[] ids);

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
     PaymentBill insertPaymentBill(PaymentBill paymentBill);

    /**
     * 修改付款单
     * 
     * @param paymentBill 付款单
     * @return 结果
     */
     PaymentBill updatePaymentBill(PaymentBill paymentBill);

    /**
     * 批量删除付款单
     * 
     * @param ids 需要删除的付款单主键集合
     * @return 结果
     */
     int deletePaymentBillByIds(Long[] ids);

    /**
     * 删除付款单信息
     * 
     * @param id 付款单主键
     * @return 结果
     */
     int deletePaymentBillById(Long id);
}
