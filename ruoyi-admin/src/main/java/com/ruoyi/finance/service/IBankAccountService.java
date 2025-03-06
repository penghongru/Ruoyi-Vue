package com.ruoyi.finance.service;

import java.util.List;
import com.ruoyi.finance.domain.BankAccount;

/**
 * 账户信息Service接口
 * 
 * @author hongru
 * @date 2025-03-06
 */
public interface IBankAccountService {
    /**
     * 查询账户信息
     * 
     * @param id 账户信息主键
     * @return 账户信息
     */
    BankAccount selectBankAccountById(Long id);

    /**
     * 查询账户信息列表
     * 
     * @param bankAccount 账户信息
     * @return 账户信息集合
     */
    List<BankAccount> selectBankAccountList(BankAccount bankAccount);

    /**
     * 新增账户信息
     * 
     * @param bankAccount 账户信息
     * @return 结果
     */
    int insertBankAccount(BankAccount bankAccount);

    /**
     * 批量新增账户信息
     *
     * @param bankAccountList 账户信息集合
     * @return 结果
     */
    int insertBankAccountBatch(List<BankAccount> bankAccountList);

    /**
     * 修改账户信息
     * 
     * @param bankAccount 账户信息
     * @return 结果
     */
    int updateBankAccount(BankAccount bankAccount);

    /**
     * 批量修改账户信息
     * 
     * @param bankAccountList 账户信息集合
     * @return 结果
     */
    int updateBankAccountBatch(List<BankAccount> bankAccountList);

    /**
     * 批量删除账户信息
     * 
     * @param ids 需要删除的账户信息主键集合
     * @return 结果
     */
    int deleteBankAccountByIds(Long[] ids);

    /**
     * 删除账户信息信息
     * 
     * @param id 账户信息主键
     * @return 结果
     */
    int deleteBankAccountById(Long id);
}
