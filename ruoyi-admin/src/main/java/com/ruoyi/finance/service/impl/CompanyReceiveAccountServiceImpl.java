package com.ruoyi.finance.service.impl;

import java.util.List;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.finance.domain.CompanyReceiveAccountWrapper;
import com.ruoyi.finance.domain.ReceiveAccountDetail;
import com.ruoyi.finance.service.IReceiveAccountDetailService;
import org.springframework.stereotype.Service;
import com.ruoyi.finance.mapper.CompanyReceiveAccountMapper;
import com.ruoyi.finance.domain.CompanyReceiveAccount;
import com.ruoyi.finance.service.ICompanyReceiveAccountService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 我司收款账户Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-18
 */
@Service
public class CompanyReceiveAccountServiceImpl implements ICompanyReceiveAccountService {
    @Resource
    private CompanyReceiveAccountMapper companyReceiveAccountMapper;

    @Resource
    private IReceiveAccountDetailService detailService;


    @Override
    public CompanyReceiveAccountWrapper wrapper(CompanyReceiveAccount companyReceiveAccount) {
        CompanyReceiveAccountWrapper wrapper = new CompanyReceiveAccountWrapper();
        wrapper.copySource(companyReceiveAccount);
        ReceiveAccountDetail detailQuery = new ReceiveAccountDetail();
        detailQuery.setAccountId(companyReceiveAccount.getId());
        List<ReceiveAccountDetail> receiveAccountDetails = detailService.selectReceiveAccountDetailList(detailQuery);
        wrapper.setPay(StreamUtil.listStream(receiveAccountDetails)
                .map(ReceiveAccountDetail::getPayment)
                .mapToDouble(Double::parseDouble)
                .sum());
        wrapper.setReceive(StreamUtil.listStream(receiveAccountDetails)
                .map(ReceiveAccountDetail::getReceive)
                .mapToDouble(Double::parseDouble)
                .sum());
        wrapper.setBalance(wrapper.getReceive() - wrapper.getPay());
        return wrapper;
    }

    /**
     * 查询我司收款账户
     * 
     * @param id 我司收款账户主键
     * @return 我司收款账户
     */
    @Override
    public CompanyReceiveAccount selectCompanyReceiveAccountById(Long id) {
        return companyReceiveAccountMapper.selectCompanyReceiveAccountById(id);
    }

    /**
     * 查询我司收款账户列表
     * 
     * @param companyReceiveAccount 我司收款账户
     * @return 我司收款账户
     */
    @Override
    public List<CompanyReceiveAccount> selectCompanyReceiveAccountList(CompanyReceiveAccount companyReceiveAccount) {
        return companyReceiveAccountMapper.selectCompanyReceiveAccountList(companyReceiveAccount);
    }


    /**
     * 查询我司收款账户列表
     *
     * @param  ids
     * @return 我司收款账户集合
     */
    @Override
    public List<CompanyReceiveAccount> selectCompanyReceiveAccountListByIds(Long[] ids){
        return companyReceiveAccountMapper.selectCompanyReceiveAccountListByIds(ids);
    }

    /**
     * 新增我司收款账户
     * 
     * @param companyReceiveAccount 我司收款账户
     * @return 结果
     */
    @Override
    public CompanyReceiveAccount insertCompanyReceiveAccount(CompanyReceiveAccount companyReceiveAccount) {
        companyReceiveAccount.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        companyReceiveAccount.setCreateTime(DateUtils.getNowDate());
        companyReceiveAccount.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        companyReceiveAccount.setUpdateTime(DateUtils.getNowDate());
        companyReceiveAccountMapper.insertCompanyReceiveAccount(companyReceiveAccount);
        return companyReceiveAccount;
    }

    /**
     * 修改我司收款账户
     * 
     * @param companyReceiveAccount 我司收款账户
     * @return 结果
     */
    @Override
    public CompanyReceiveAccount updateCompanyReceiveAccount(CompanyReceiveAccount companyReceiveAccount) {
        companyReceiveAccount.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        companyReceiveAccount.setUpdateTime(DateUtils.getNowDate());
        companyReceiveAccountMapper.updateCompanyReceiveAccount(companyReceiveAccount);
        return companyReceiveAccount;
    }

    /**
     * 批量删除我司收款账户
     * 
     * @param ids 需要删除的我司收款账户主键
     * @return 结果
     */
    @Override
    public int deleteCompanyReceiveAccountByIds(Long[] ids) {
        return companyReceiveAccountMapper.deleteCompanyReceiveAccountByIds(ids);
    }

    /**
     * 删除我司收款账户信息
     * 
     * @param id 我司收款账户主键
     * @return 结果
     */
    @Override
    public int deleteCompanyReceiveAccountById(Long id) {
        return companyReceiveAccountMapper.deleteCompanyReceiveAccountById(id);
    }
}
