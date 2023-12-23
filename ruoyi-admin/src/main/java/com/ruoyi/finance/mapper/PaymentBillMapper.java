package com.ruoyi.finance.mapper;

import java.util.List;
import com.ruoyi.finance.domain.PaymentBill;

/**
 * 付款单Mapper接口
 * 
 * @author hongru
 * @date 2023-12-23
 */
public interface PaymentBillMapper {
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
     * @param paymentBill 付款单
     * @return 付款单集合
     */
     List<PaymentBill> selectPaymentBillList(PaymentBill paymentBill);

    /**
     * 查询付款单列表
     *
     * @param  ids
     * @return 付款单集合
     */
     List<PaymentBill> selectPaymentBillListByIds(Long[] ids);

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
     * @param id 付款单主键
     * @return 结果
     */
     int deletePaymentBillById(Long id);

    /**
     * 批量删除付款单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deletePaymentBillByIds(Long[] ids);
}
