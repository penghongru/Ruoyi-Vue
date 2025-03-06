package com.ruoyi.finance.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.finance.mapper.BankAccountMapper;
import com.ruoyi.finance.domain.BankAccount;
import com.ruoyi.finance.service.IBankAccountService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 账户信息Service业务层处理
 *
 * @author hongru
 * @date 2025-03-06
 */
@Service
public class BankAccountServiceImpl implements IBankAccountService {
    @Resource
    private BankAccountMapper bankAccountMapper;

    /**
     * 查询账户信息
     *
     * @param id 账户信息主键
     * @return 账户信息
     */
    @Override
    public BankAccount selectBankAccountById(Long id) {
        return bankAccountMapper.selectBankAccountById(id);
    }

    /**
     * 查询账户信息列表
     *
     * @param bankAccount 账户信息
     * @return 账户信息
     */
    @Override
    public List<BankAccount> selectBankAccountList(BankAccount bankAccount) {
        return bankAccountMapper.selectBankAccountList(bankAccount);
    }

    /**
     * 新增账户信息
     *
     * @param bankAccount 账户信息
     * @return 结果
     */
    @Override
    public int insertBankAccount(BankAccount bankAccount) {
        return bankAccountMapper.insertBankAccount(bankAccount);
    }

    @Transactional
    @Override
    public int insertBankAccountBatch(List<BankAccount> bankAccountList) {
        return StreamUtil.of(bankAccountList)
                .mapToInt(this::insertBankAccount)
                .sum();
    }

    /**
     * 修改账户信息
     *
     * @param bankAccount 账户信息
     * @return 结果
     */
    @Override
    public int updateBankAccount(BankAccount bankAccount) {
        return bankAccountMapper.updateBankAccount(bankAccount);
    }

    @Transactional
    @Override
    public int updateBankAccountBatch(List<BankAccount> bankAccountList) {
        return StreamUtil.of(bankAccountList)
                .mapToInt(this::updateBankAccount)
                .sum();
    }

    /**
     * 批量删除账户信息
     *
     * @param ids 需要删除的账户信息主键
     * @return 结果
     */
    @Override
    public int deleteBankAccountByIds(Long[] ids) {
        return bankAccountMapper.deleteBankAccountByIds(ids);
    }

    /**
     * 删除账户信息信息
     *
     * @param id 账户信息主键
     * @return 结果
     */
    @Override
    public int deleteBankAccountById(Long id) {
        return bankAccountMapper.deleteBankAccountById(id);
    }
}
