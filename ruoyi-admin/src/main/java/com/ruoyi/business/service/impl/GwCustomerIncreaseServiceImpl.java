package com.ruoyi.business.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.GwCustomerIncreaseMapper;
import com.ruoyi.business.domain.GwCustomerIncrease;
import com.ruoyi.business.service.IGwCustomerIncreaseService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 会员增长Service业务层处理
 *
 * @author hongru
 * @date 2024-07-08
 */
@Service
public class GwCustomerIncreaseServiceImpl implements IGwCustomerIncreaseService {
    @Resource
    private GwCustomerIncreaseMapper gwCustomerIncreaseMapper;

    /**
     * 查询会员增长
     *
     * @param customerIncreaseId 会员增长主键
     * @return 会员增长
     */
    @Override
    public GwCustomerIncrease selectGwCustomerIncreaseByCustomerIncreaseId(Long customerIncreaseId) {
        return gwCustomerIncreaseMapper.selectGwCustomerIncreaseByCustomerIncreaseId(customerIncreaseId);
    }

    /**
     * 查询会员增长列表
     *
     * @param gwCustomerIncrease 会员增长
     * @return 会员增长
     */
    @Override
    public List<GwCustomerIncrease> selectGwCustomerIncreaseList(GwCustomerIncrease gwCustomerIncrease) {
        return gwCustomerIncreaseMapper.selectGwCustomerIncreaseList(gwCustomerIncrease);
    }

    /**
     * 新增会员增长
     *
     * @param gwCustomerIncrease 会员增长
     * @return 结果
     */
    @Override
    public int insertGwCustomerIncrease(GwCustomerIncrease gwCustomerIncrease) {
        return gwCustomerIncreaseMapper.insertGwCustomerIncrease(gwCustomerIncrease);
    }

    @Transactional
    @Override
    public int insertGwCustomerIncreaseBatch(List<GwCustomerIncrease> gwCustomerIncreaseList) {
        return StreamUtil.of(gwCustomerIncreaseList)
                .mapToInt(this::insertGwCustomerIncrease)
                .sum();
    }

    /**
     * 修改会员增长
     *
     * @param gwCustomerIncrease 会员增长
     * @return 结果
     */
    @Override
    public int updateGwCustomerIncrease(GwCustomerIncrease gwCustomerIncrease) {
        return gwCustomerIncreaseMapper.updateGwCustomerIncrease(gwCustomerIncrease);
    }

    @Transactional
    @Override
    public int updateGwCustomerIncreaseBatch(List<GwCustomerIncrease> gwCustomerIncreaseList) {
        return StreamUtil.of(gwCustomerIncreaseList)
                .mapToInt(this::updateGwCustomerIncrease)
                .sum();
    }

    /**
     * 批量删除会员增长
     *
     * @param customerIncreaseIds 需要删除的会员增长主键
     * @return 结果
     */
    @Override
    public int deleteGwCustomerIncreaseByCustomerIncreaseIds(Long[] customerIncreaseIds) {
        return gwCustomerIncreaseMapper.deleteGwCustomerIncreaseByCustomerIncreaseIds(customerIncreaseIds);
    }

    /**
     * 删除会员增长信息
     *
     * @param customerIncreaseId 会员增长主键
     * @return 结果
     */
    @Override
    public int deleteGwCustomerIncreaseByCustomerIncreaseId(Long customerIncreaseId) {
        return gwCustomerIncreaseMapper.deleteGwCustomerIncreaseByCustomerIncreaseId(customerIncreaseId);
    }

    @Override
    public Integer sumIncreaseTotal(GwCustomerIncrease gwCustomerIncrease) {
        gwCustomerIncrease.setAudit("2");
        return Optional.ofNullable(gwCustomerIncreaseMapper.sumIncreaseTotal(gwCustomerIncrease)).orElse(0);
    }
}
