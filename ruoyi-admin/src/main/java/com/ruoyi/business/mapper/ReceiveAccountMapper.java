package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.ReceiveAccount;

import java.util.List;

/**
 * 我司收款账户Mapper接口
 * 
 * @author hongru
 * @date 2024-03-01
 */
public interface ReceiveAccountMapper {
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
     * 修改我司收款账户
     * 
     * @param receiveAccount 我司收款账户
     * @return 结果
     */
    int updateReceiveAccount(ReceiveAccount receiveAccount);

    /**
     * 删除我司收款账户
     * 
     * @param receiveAccountId 我司收款账户主键
     * @return 结果
     */
    int deleteReceiveAccountByReceiveAccountId(Long receiveAccountId);

    /**
     * 批量删除我司收款账户
     * 
     * @param receiveAccountIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteReceiveAccountByReceiveAccountIds(Long[] receiveAccountIds);
}
