package com.ruoyi.finance.service.impl;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.finance.domain.ReceiveAccountDetail;
import com.ruoyi.finance.domain.ReceiveBill;
import com.ruoyi.finance.domain.ReceiveBillWrapper;
import com.ruoyi.finance.mapper.ReceiveBillMapper;
import com.ruoyi.finance.service.IReceiveAccountDetailService;
import com.ruoyi.finance.service.IReceiveBillService;
import com.ruoyi.sell.domain.SalesOrder;
import com.ruoyi.sell.service.ISalesOrderService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * 收款单Service业务层处理
 *
 * @author hongru
 * @date 2023-12-23
 */
@Service
public class ReceiveBillServiceImpl implements IReceiveBillService {
    @Resource
    private ReceiveBillMapper receiveBillMapper;

    @Resource
    private ISalesOrderService salesOrderService;

    @Resource
    private IReceiveAccountDetailService accountDetailService;

    @Override
    public ReceiveBillWrapper wrapper(ReceiveBill receiveBill) {
        ReceiveBillWrapper wrapper = new ReceiveBillWrapper();
        wrapper.copySource(receiveBill);
        if (Objects.nonNull(wrapper.getSalesOrderId())) {
            wrapper.setSalesOrderInfo(salesOrderService.wrapper(salesOrderService.selectSalesOrderById(wrapper.getSalesOrderId())));
            wrapper.setSalesTotal(
                    Optional.of(wrapper)
                            .map(ReceiveBillWrapper::getSalesOrderInfo)
                            .map(SalesOrder::getOrderUnitPrice)
                            .map(Double::parseDouble)
                            .orElse(0.0)
                            *
                            Optional.of(wrapper)
                                    .map(ReceiveBillWrapper::getSalesOrderInfo)
                                    .map(SalesOrder::getOrderCount)
                                    .map(Double::parseDouble)
                                    .orElse(0.0));
            wrapper.setSourceNum(wrapper.getSalesOrderInfo().getOrderNum());
            wrapper.setSourceCompanyName(wrapper.getSalesOrderInfo().getCustomerInfo().getName());
        }
        ReceiveAccountDetail detailQuery = new ReceiveAccountDetail();
        detailQuery.setReceiveId(wrapper.getId());
        wrapper.setPaymentValue(String.valueOf(StreamUtil.listStream(accountDetailService.selectReceiveAccountDetailList(detailQuery))
                .map(ReceiveAccountDetail::getReceive)
                .mapToDouble(Double::parseDouble)
                .sum()));
        return wrapper;
    }

    /**
     * 查询收款单
     *
     * @param id 收款单主键
     * @return 收款单
     */
    @Override
    public ReceiveBill selectReceiveBillById(Long id) {
        return receiveBillMapper.selectReceiveBillById(id);
    }

    /**
     * 查询收款单列表
     *
     * @param receiveBill 收款单
     * @return 收款单
     */
    @Override
    public List<ReceiveBill> selectReceiveBillList(ReceiveBill receiveBill) {
        return receiveBillMapper.selectReceiveBillList(receiveBill);
    }


    /**
     * 查询收款单列表
     *
     * @param ids
     * @return 收款单集合
     */
    @Override
    public List<ReceiveBill> selectReceiveBillListByIds(Long[] ids) {
        return receiveBillMapper.selectReceiveBillListByIds(ids);
    }

    /**
     * 新增收款单
     *
     * @param receiveBill 收款单
     * @return 结果
     */
    @Override
    public ReceiveBill insertReceiveBill(ReceiveBill receiveBill) {
        receiveBill.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        receiveBill.setCreateTime(DateUtils.getNowDate());
        receiveBill.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        receiveBill.setUpdateTime(DateUtils.getNowDate());
        receiveBillMapper.insertReceiveBill(receiveBill);
        return receiveBill;
    }

    /**
     * 修改收款单
     *
     * @param receiveBill 收款单
     * @return 结果
     */
    @Override
    public ReceiveBill updateReceiveBill(ReceiveBill receiveBill) {
        receiveBill.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        receiveBill.setUpdateTime(DateUtils.getNowDate());
        receiveBillMapper.updateReceiveBill(receiveBill);
        return receiveBill;
    }

    /**
     * 批量删除收款单
     *
     * @param ids 需要删除的收款单主键
     * @return 结果
     */
    @Override
    public int deleteReceiveBillByIds(Long[] ids) {
        return receiveBillMapper.deleteReceiveBillByIds(ids);
    }

    /**
     * 删除收款单信息
     *
     * @param id 收款单主键
     * @return 结果
     */
    @Override
    public int deleteReceiveBillById(Long id) {
        return receiveBillMapper.deleteReceiveBillById(id);
    }
}
