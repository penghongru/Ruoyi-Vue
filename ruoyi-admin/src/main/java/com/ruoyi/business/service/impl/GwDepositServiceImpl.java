package com.ruoyi.business.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.GwDepositMapper;
import com.ruoyi.business.domain.GwDeposit;
import com.ruoyi.business.service.IGwDepositService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 押金Service业务层处理
 * 
 * @author hongru
 * @date 2024-07-08
 */
@Service
public class GwDepositServiceImpl implements IGwDepositService {
    @Resource
    private GwDepositMapper gwDepositMapper;

    /**
     * 查询押金
     * 
     * @param depositId 押金主键
     * @return 押金
     */
    @Override
    public GwDeposit selectGwDepositByDepositId(Long depositId) {
        return gwDepositMapper.selectGwDepositByDepositId(depositId);
    }

    /**
     * 查询押金列表
     * 
     * @param gwDeposit 押金
     * @return 押金
     */
    @Override
    public List<GwDeposit> selectGwDepositList(GwDeposit gwDeposit) {
        return gwDepositMapper.selectGwDepositList(gwDeposit);
    }

    /**
     * 新增押金
     * 
     * @param gwDeposit 押金
     * @return 结果
     */
    @Override
    public int insertGwDeposit(GwDeposit gwDeposit) {
        return gwDepositMapper.insertGwDeposit(gwDeposit);
    }

    @Transactional
    @Override
    public int insertGwDepositBatch(List<GwDeposit> gwDepositList) {
        return StreamUtil.of(gwDepositList)
                .mapToInt(this::insertGwDeposit)
                .sum();
    }

    /**
     * 修改押金
     * 
     * @param gwDeposit 押金
     * @return 结果
     */
    @Override
    public int updateGwDeposit(GwDeposit gwDeposit) {
        return gwDepositMapper.updateGwDeposit(gwDeposit);
    }

    @Transactional
    @Override
    public int updateGwDepositBatch(List<GwDeposit> gwDepositList) {
        return StreamUtil.of(gwDepositList)
                .mapToInt(this::updateGwDeposit)
                .sum();
    }

    /**
     * 批量删除押金
     * 
     * @param depositIds 需要删除的押金主键
     * @return 结果
     */
    @Override
    public int deleteGwDepositByDepositIds(Long[] depositIds) {
        return gwDepositMapper.deleteGwDepositByDepositIds(depositIds);
    }

    /**
     * 删除押金信息
     * 
     * @param depositId 押金主键
     * @return 结果
     */
    @Override
    public int deleteGwDepositByDepositId(Long depositId) {
        return gwDepositMapper.deleteGwDepositByDepositId(depositId);
    }
}
