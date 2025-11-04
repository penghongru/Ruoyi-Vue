package com.ruoyi.business.basic.service.impl;

import java.util.List;
import java.util.Optional;

import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsElectricityTariffMapper;
import com.ruoyi.business.basic.domain.BsElectricityTariff;
import com.ruoyi.business.basic.service.IBsElectricityTariffService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 电费配置Service业务层处理
 *
 * @author hongru
 * @date 2025-04-24
 */
@Service
public class BsElectricityTariffServiceImpl implements IBsElectricityTariffService {
    @Resource
    private BsElectricityTariffMapper bsElectricityTariffMapper;
    @Resource
    private BelongUtil belongUtil;

    /**
     * 查询电费配置
     *
     * @param id 电费配置主键
     * @return 电费配置
     */
    @Override
    public BsElectricityTariff selectBsElectricityTariffById(Long id) {
        return bsElectricityTariffMapper.selectBsElectricityTariffById(id);
    }

    /**
     * 查询电费配置列表
     *
     * @param bsElectricityTariff 电费配置
     * @return 电费配置
     */
    @Override
    public List<BsElectricityTariff> selectBsElectricityTariffList(BsElectricityTariff bsElectricityTariff) {
        return bsElectricityTariffMapper.selectBsElectricityTariffList(bsElectricityTariff);
    }

    /**
     * 新增电费配置
     *
     * @param bsElectricityTariff 电费配置
     * @return 结果
     */
    @Override
    public int insertBsElectricityTariff(BsElectricityTariff bsElectricityTariff) {
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        bsElectricityTariff.setCustomerId(customerId);
        bsElectricityTariff.setAgentId(agentId);
        bsElectricityTariff.setCode(Seq.getId());
        return bsElectricityTariffMapper.insertBsElectricityTariff(bsElectricityTariff);
    }

    @Transactional
    @Override
    public int insertBsElectricityTariffBatch(List<BsElectricityTariff> bsElectricityTariffList) {
        return StreamUtil.of(bsElectricityTariffList)
                .mapToInt(this::insertBsElectricityTariff)
                .sum();
    }

    /**
     * 修改电费配置
     *
     * @param bsElectricityTariff 电费配置
     * @return 结果
     */
    @Override
    public int updateBsElectricityTariff(BsElectricityTariff bsElectricityTariff) {
        return bsElectricityTariffMapper.updateBsElectricityTariff(bsElectricityTariff);
    }

    @Transactional
    @Override
    public int updateBsElectricityTariffBatch(List<BsElectricityTariff> bsElectricityTariffList) {
        return StreamUtil.of(bsElectricityTariffList)
                .mapToInt(this::updateBsElectricityTariff)
                .sum();
    }

    /**
     * 批量删除电费配置
     *
     * @param ids 需要删除的电费配置主键
     * @return 结果
     */
    @Override
    public int deleteBsElectricityTariffByIds(Long[] ids) {
        return bsElectricityTariffMapper.deleteBsElectricityTariffByIds(ids);
    }

    /**
     * 删除电费配置信息
     *
     * @param id 电费配置主键
     * @return 结果
     */
    @Override
    public int deleteBsElectricityTariffById(Long id) {
        return bsElectricityTariffMapper.deleteBsElectricityTariffById(id);
    }

    @Override
    public Double getElectricityTariff(Long agentId, Long customerId) {
        return Optional.ofNullable(bsElectricityTariffMapper.getElectricityTariff(agentId, customerId)).orElse(1.0);
    }

    @Override
    public BsElectricityTariff getElectricityTariffBelong(Long agentId, Long customerId) {
        return bsElectricityTariffMapper.selectBsElectricityTariffBelong(agentId, customerId);
    }
}
