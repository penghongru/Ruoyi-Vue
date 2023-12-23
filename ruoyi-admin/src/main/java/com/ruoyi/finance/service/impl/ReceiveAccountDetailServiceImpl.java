package com.ruoyi.finance.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Objects;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.finance.domain.ReceiveAccountDetailWrapper;
import com.ruoyi.finance.service.ICompanyReceiveAccountService;
import com.ruoyi.finance.service.IPaymentBillService;
import com.ruoyi.finance.service.IReceiveBillService;
import org.springframework.stereotype.Service;
import com.ruoyi.finance.mapper.ReceiveAccountDetailMapper;
import com.ruoyi.finance.domain.ReceiveAccountDetail;
import com.ruoyi.finance.service.IReceiveAccountDetailService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 账户明细Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-18
 */
@Service
public class ReceiveAccountDetailServiceImpl implements IReceiveAccountDetailService {
    @Resource
    private ReceiveAccountDetailMapper receiveAccountDetailMapper;

    @Resource
    private ICompanyReceiveAccountService companyReceiveAccountService;

    @Resource
    private IPaymentBillService paymentBillService;

    @Resource
    private IReceiveBillService receiveBillService;

    @Override
    public ReceiveAccountDetailWrapper wrapper(ReceiveAccountDetail receiveAccountDetail) {
        ReceiveAccountDetailWrapper wrapper = new ReceiveAccountDetailWrapper();
        wrapper.copySource(receiveAccountDetail);
        if (Objects.nonNull(wrapper.getAccountId())) {
            wrapper.setAccountInfo(companyReceiveAccountService.selectCompanyReceiveAccountById(wrapper.getAccountId()));
        }
        if (Objects.nonNull(wrapper.getPaymentId())) {
            wrapper.setPaymentBillInfo(paymentBillService.wrapper(paymentBillService.selectPaymentBillById(wrapper.getPaymentId())));
        }
        if (Objects.nonNull(wrapper.getReceiveId())) {
            wrapper.setReceiveBillInfo(receiveBillService.wrapper(receiveBillService.selectReceiveBillById(wrapper.getReceiveId())));
        }

        return wrapper;
    }

    /**
     * 查询账户明细
     * 
     * @param id 账户明细主键
     * @return 账户明细
     */
    @Override
    public ReceiveAccountDetail selectReceiveAccountDetailById(Long id) {
        return receiveAccountDetailMapper.selectReceiveAccountDetailById(id);
    }

    /**
     * 查询账户明细列表
     * 
     * @param receiveAccountDetail 账户明细
     * @return 账户明细
     */
    @Override
    public List<ReceiveAccountDetail> selectReceiveAccountDetailList(ReceiveAccountDetail receiveAccountDetail) {
        return receiveAccountDetailMapper.selectReceiveAccountDetailList(receiveAccountDetail);
    }


    /**
     * 查询账户明细列表
     *
     * @param  ids
     * @return 账户明细集合
     */
    @Override
    public List<ReceiveAccountDetail> selectReceiveAccountDetailListByIds(Long[] ids){
        return receiveAccountDetailMapper.selectReceiveAccountDetailListByIds(ids);
    }

    /**
     * 新增账户明细
     * 
     * @param receiveAccountDetail 账户明细
     * @return 结果
     */
    @Override
    public ReceiveAccountDetail insertReceiveAccountDetail(ReceiveAccountDetail receiveAccountDetail) {
        receiveAccountDetail.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        receiveAccountDetail.setCreateTime(DateUtils.getNowDate());
        receiveAccountDetail.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        receiveAccountDetail.setUpdateTime(DateUtils.getNowDate());
        receiveAccountDetailMapper.insertReceiveAccountDetail(receiveAccountDetail);
        return receiveAccountDetail;
    }

    /**
     * 修改账户明细
     * 
     * @param receiveAccountDetail 账户明细
     * @return 结果
     */
    @Override
    public ReceiveAccountDetail updateReceiveAccountDetail(ReceiveAccountDetail receiveAccountDetail) {
        receiveAccountDetail.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        receiveAccountDetail.setUpdateTime(DateUtils.getNowDate());
        receiveAccountDetailMapper.updateReceiveAccountDetail(receiveAccountDetail);
        return receiveAccountDetail;
    }

    /**
     * 批量删除账户明细
     * 
     * @param ids 需要删除的账户明细主键
     * @return 结果
     */
    @Override
    public int deleteReceiveAccountDetailByIds(Long[] ids) {
        return receiveAccountDetailMapper.deleteReceiveAccountDetailByIds(ids);
    }

    /**
     * 删除账户明细信息
     * 
     * @param id 账户明细主键
     * @return 结果
     */
    @Override
    public int deleteReceiveAccountDetailById(Long id) {
        return receiveAccountDetailMapper.deleteReceiveAccountDetailById(id);
    }

    @Override
    public List<ReceiveAccountDetail> selectReceiveAccountDetailBetween(Date startDate, Date endDate) {
        return receiveAccountDetailMapper.selectReceiveAccountDetailBetween(startDate,endDate);
    }
}
