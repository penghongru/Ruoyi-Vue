package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.PaymentBill;
import com.ruoyi.business.mapper.PaymentBillMapper;
import com.ruoyi.business.service.IPaymentBillService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 付款单Service业务层处理
 * 
 * @author hongru
 * @date 2024-03-01
 */
@Service
public class PaymentBillServiceImpl implements IPaymentBillService {
    @Resource
    private PaymentBillMapper paymentBillMapper;

    /**
     * 查询付款单
     * 
     * @param paymentBillId 付款单主键
     * @return 付款单
     */
    @Override
    public PaymentBill selectPaymentBillByPaymentBillId(Long paymentBillId) {
        return paymentBillMapper.selectPaymentBillByPaymentBillId(paymentBillId);
    }

    /**
     * 查询付款单列表
     * 
     * @param paymentBill 付款单
     * @return 付款单
     */
    @Override
    public List<PaymentBill> selectPaymentBillList(PaymentBill paymentBill) {
        return paymentBillMapper.selectPaymentBillList(paymentBill);
    }

    /**
     * 新增付款单
     * 
     * @param paymentBill 付款单
     * @return 结果
     */
    @Override
    public int insertPaymentBill(PaymentBill paymentBill) {
        return paymentBillMapper.insertPaymentBill(paymentBill);
    }

    @Transactional
    @Override
    public int insertPaymentBillBatch(List<PaymentBill> paymentBillList) {
        return StreamUtil.of(paymentBillList)
                .mapToInt(this::insertPaymentBill)
                .sum();
    }

    /**
     * 修改付款单
     * 
     * @param paymentBill 付款单
     * @return 结果
     */
    @Override
    public int updatePaymentBill(PaymentBill paymentBill) {
        return paymentBillMapper.updatePaymentBill(paymentBill);
    }

    @Transactional
    @Override
    public int updatePaymentBillBatch(List<PaymentBill> paymentBillList) {
        return StreamUtil.of(paymentBillList)
                .mapToInt(this::updatePaymentBill)
                .sum();
    }

    /**
     * 批量删除付款单
     * 
     * @param paymentBillIds 需要删除的付款单主键
     * @return 结果
     */
    @Override
    public int deletePaymentBillByPaymentBillIds(Long[] paymentBillIds) {
        return paymentBillMapper.deletePaymentBillByPaymentBillIds(paymentBillIds);
    }

    /**
     * 删除付款单信息
     * 
     * @param paymentBillId 付款单主键
     * @return 结果
     */
    @Override
    public int deletePaymentBillByPaymentBillId(Long paymentBillId) {
        return paymentBillMapper.deletePaymentBillByPaymentBillId(paymentBillId);
    }
}
