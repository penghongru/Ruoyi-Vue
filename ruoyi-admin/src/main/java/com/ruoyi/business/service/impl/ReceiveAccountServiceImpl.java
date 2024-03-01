package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.ReceiveAccount;
import com.ruoyi.business.mapper.ReceiveAccountMapper;
import com.ruoyi.business.service.IReceiveAccountService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 我司收款账户Service业务层处理
 * 
 * @author hongru
 * @date 2024-03-01
 */
@Service
public class ReceiveAccountServiceImpl implements IReceiveAccountService {
    @Resource
    private ReceiveAccountMapper receiveAccountMapper;

    /**
     * 查询我司收款账户
     * 
     * @param receiveAccountId 我司收款账户主键
     * @return 我司收款账户
     */
    @Override
    public ReceiveAccount selectReceiveAccountByReceiveAccountId(Long receiveAccountId) {
        return receiveAccountMapper.selectReceiveAccountByReceiveAccountId(receiveAccountId);
    }

    /**
     * 查询我司收款账户列表
     * 
     * @param receiveAccount 我司收款账户
     * @return 我司收款账户
     */
    @Override
    public List<ReceiveAccount> selectReceiveAccountList(ReceiveAccount receiveAccount) {
        return receiveAccountMapper.selectReceiveAccountList(receiveAccount);
    }

    /**
     * 新增我司收款账户
     * 
     * @param receiveAccount 我司收款账户
     * @return 结果
     */
    @Override
    public int insertReceiveAccount(ReceiveAccount receiveAccount) {
        return receiveAccountMapper.insertReceiveAccount(receiveAccount);
    }

    @Transactional
    @Override
    public int insertReceiveAccountBatch(List<ReceiveAccount> receiveAccountList) {
        return StreamUtil.of(receiveAccountList)
                .mapToInt(this::insertReceiveAccount)
                .sum();
    }

    /**
     * 修改我司收款账户
     * 
     * @param receiveAccount 我司收款账户
     * @return 结果
     */
    @Override
    public int updateReceiveAccount(ReceiveAccount receiveAccount) {
        return receiveAccountMapper.updateReceiveAccount(receiveAccount);
    }

    @Transactional
    @Override
    public int updateReceiveAccountBatch(List<ReceiveAccount> receiveAccountList) {
        return StreamUtil.of(receiveAccountList)
                .mapToInt(this::updateReceiveAccount)
                .sum();
    }

    /**
     * 批量删除我司收款账户
     * 
     * @param receiveAccountIds 需要删除的我司收款账户主键
     * @return 结果
     */
    @Override
    public int deleteReceiveAccountByReceiveAccountIds(Long[] receiveAccountIds) {
        return receiveAccountMapper.deleteReceiveAccountByReceiveAccountIds(receiveAccountIds);
    }

    /**
     * 删除我司收款账户信息
     * 
     * @param receiveAccountId 我司收款账户主键
     * @return 结果
     */
    @Override
    public int deleteReceiveAccountByReceiveAccountId(Long receiveAccountId) {
        return receiveAccountMapper.deleteReceiveAccountByReceiveAccountId(receiveAccountId);
    }
}
