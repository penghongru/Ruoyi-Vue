package com.ruoyi.business.service;

import com.ruoyi.business.domain.ReceiveAccount;

import java.util.List;

/**
 * 我司收款账户Service接口
 * 
 * @author hongru
 * @date 2024-03-01
 */
public interface IReceiveAccountService {
    /**
     * 查询我司收款账户
     * 
     * @param receiveAccountId 我司收款账户主键
     * @return 我司收款账户
     */
    ReceiveAccount selectReceiveAccountByReceiveAccountId(Long receiveAccountId);

    /**
     * 查询我司收款账户列表
     * 
     * @param receiveAccount 我司收款账户
     * @return 我司收款账户集合
     */
    List<ReceiveAccount> selectReceiveAccountList(ReceiveAccount receiveAccount);

    /**
     * 新增我司收款账户
     * 
     * @param receiveAccount 我司收款账户
     * @return 结果
     */
    int insertReceiveAccount(ReceiveAccount receiveAccount);

    /**
     * 批量新增我司收款账户
     *
     * @param receiveAccountList 我司收款账户集合
     * @return 结果
     */
    int insertReceiveAccountBatch(List<ReceiveAccount> receiveAccountList);

    /**
     * 修改我司收款账户
     * 
     * @param receiveAccount 我司收款账户
     * @return 结果
     */
    int updateReceiveAccount(ReceiveAccount receiveAccount);

    /**
     * 批量修改我司收款账户
     * 
     * @param receiveAccountList 我司收款账户集合
     * @return 结果
     */
    int updateReceiveAccountBatch(List<ReceiveAccount> receiveAccountList);

    /**
     * 批量删除我司收款账户
     * 
     * @param receiveAccountIds 需要删除的我司收款账户主键集合
     * @return 结果
     */
    int deleteReceiveAccountByReceiveAccountIds(Long[] receiveAccountIds);

    /**
     * 删除我司收款账户信息
     * 
     * @param receiveAccountId 我司收款账户主键
     * @return 结果
     */
    int deleteReceiveAccountByReceiveAccountId(Long receiveAccountId);
}
