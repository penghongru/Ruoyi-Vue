package com.ruoyi.finance.service.impl;

import java.util.List;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.finance.domain.ReceiveBillWrapper;
import com.ruoyi.finance.service.ICompanyReceiveAccountService;
import com.ruoyi.sell.service.ISalesOrderService;
import org.springframework.stereotype.Service;
import com.ruoyi.finance.mapper.ReceiveBillMapper;
import com.ruoyi.finance.domain.ReceiveBill;
import com.ruoyi.finance.service.IReceiveBillService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 收款单Service业务层处理
 *
 * @author hongru
 * @date 2023-12-18
 */
@Service
public class ReceiveBillServiceImpl implements IReceiveBillService {
    @Resource
    private ReceiveBillMapper receiveBillMapper;

    @Resource
    private ISalesOrderService salesOrderService;

    @Resource
    private ICompanyReceiveAccountService companyReceiveAccountService;

    @Override
    public ReceiveBillWrapper wrapper(ReceiveBill paymentBill) {
        ReceiveBillWrapper wrapper = new ReceiveBillWrapper();
        wrapper.copySource(paymentBill);
        wrapper.setCompanyReceiveAccountInfo(companyReceiveAccountService.selectCompanyReceiveAccountById(wrapper.getAccountId()));
        wrapper.setSalesOrderInfo(salesOrderService.wrapper(salesOrderService.selectSalesOrderById(wrapper.getSalesOrderId())));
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
