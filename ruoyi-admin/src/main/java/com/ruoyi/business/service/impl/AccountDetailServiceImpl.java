package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.AccountDetail;
import com.ruoyi.business.mapper.AccountDetailMapper;
import com.ruoyi.business.service.IAccountDetailService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 账户明细Service业务层处理
 * 
 * @author hongru
 * @date 2024-03-01
 */
@Service
public class AccountDetailServiceImpl implements IAccountDetailService {
    @Resource
    private AccountDetailMapper accountDetailMapper;

    /**
     * 查询账户明细
     * 
     * @param accountDetailId 账户明细主键
     * @return 账户明细
     */
    @Override
    public AccountDetail selectAccountDetailByAccountDetailId(Long accountDetailId) {
        return accountDetailMapper.selectAccountDetailByAccountDetailId(accountDetailId);
    }

    /**
     * 查询账户明细列表
     * 
     * @param accountDetail 账户明细
     * @return 账户明细
     */
    @Override
    public List<AccountDetail> selectAccountDetailList(AccountDetail accountDetail) {
        return accountDetailMapper.selectAccountDetailList(accountDetail);
    }

    /**
     * 新增账户明细
     * 
     * @param accountDetail 账户明细
     * @return 结果
     */
    @Override
    public int insertAccountDetail(AccountDetail accountDetail) {
        return accountDetailMapper.insertAccountDetail(accountDetail);
    }

    @Transactional
    @Override
    public int insertAccountDetailBatch(List<AccountDetail> accountDetailList) {
        return StreamUtil.of(accountDetailList)
                .mapToInt(this::insertAccountDetail)
                .sum();
    }

    /**
     * 修改账户明细
     * 
     * @param accountDetail 账户明细
     * @return 结果
     */
    @Override
    public int updateAccountDetail(AccountDetail accountDetail) {
        return accountDetailMapper.updateAccountDetail(accountDetail);
    }

    @Transactional
    @Override
    public int updateAccountDetailBatch(List<AccountDetail> accountDetailList) {
        return StreamUtil.of(accountDetailList)
                .mapToInt(this::updateAccountDetail)
                .sum();
    }

    /**
     * 批量删除账户明细
     * 
     * @param accountDetailIds 需要删除的账户明细主键
     * @return 结果
     */
    @Override
    public int deleteAccountDetailByAccountDetailIds(Long[] accountDetailIds) {
        return accountDetailMapper.deleteAccountDetailByAccountDetailIds(accountDetailIds);
    }

    /**
     * 删除账户明细信息
     * 
     * @param accountDetailId 账户明细主键
     * @return 结果
     */
    @Override
    public int deleteAccountDetailByAccountDetailId(Long accountDetailId) {
        return accountDetailMapper.deleteAccountDetailByAccountDetailId(accountDetailId);
    }
}
