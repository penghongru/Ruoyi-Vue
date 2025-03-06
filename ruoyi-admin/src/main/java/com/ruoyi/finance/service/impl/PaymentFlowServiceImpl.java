package com.ruoyi.finance.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.finance.mapper.PaymentFlowMapper;
import com.ruoyi.finance.domain.PaymentFlow;
import com.ruoyi.finance.service.IPaymentFlowService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 收付流水Service业务层处理
 *
 * @author hongru
 * @date 2025-03-07
 */
@Service
public class PaymentFlowServiceImpl implements IPaymentFlowService {
    @Resource
    private PaymentFlowMapper paymentFlowMapper;

    /**
     * 查询收付流水
     *
     * @param id 收付流水主键
     * @return 收付流水
     */
    @Override
    public PaymentFlow selectPaymentFlowById(Long id) {
        return paymentFlowMapper.selectPaymentFlowById(id);
    }

    /**
     * 查询收付流水列表
     *
     * @param paymentFlow 收付流水
     * @return 收付流水
     */
    @Override
    public List<PaymentFlow> selectPaymentFlowList(PaymentFlow paymentFlow) {
        return paymentFlowMapper.selectPaymentFlowList(paymentFlow);
    }

    /**
     * 新增收付流水
     *
     * @param paymentFlow 收付流水
     * @return 结果
     */
    @Override
    public int insertPaymentFlow(PaymentFlow paymentFlow) {
        return paymentFlowMapper.insertPaymentFlow(paymentFlow);
    }

    @Transactional
    @Override
    public int insertPaymentFlowBatch(List<PaymentFlow> paymentFlowList) {
        return StreamUtil.of(paymentFlowList)
                .mapToInt(this::insertPaymentFlow)
                .sum();
    }

    /**
     * 修改收付流水
     *
     * @param paymentFlow 收付流水
     * @return 结果
     */
    @Override
    public int updatePaymentFlow(PaymentFlow paymentFlow) {
        return paymentFlowMapper.updatePaymentFlow(paymentFlow);
    }

    @Transactional
    @Override
    public int updatePaymentFlowBatch(List<PaymentFlow> paymentFlowList) {
        return StreamUtil.of(paymentFlowList)
                .mapToInt(this::updatePaymentFlow)
                .sum();
    }

    /**
     * 批量删除收付流水
     *
     * @param ids 需要删除的收付流水主键
     * @return 结果
     */
    @Override
    public int deletePaymentFlowByIds(Long[] ids) {
        return paymentFlowMapper.deletePaymentFlowByIds(ids);
    }

    /**
     * 删除收付流水信息
     *
     * @param id 收付流水主键
     * @return 结果
     */
    @Override
    public int deletePaymentFlowById(Long id) {
        return paymentFlowMapper.deletePaymentFlowById(id);
    }
}
