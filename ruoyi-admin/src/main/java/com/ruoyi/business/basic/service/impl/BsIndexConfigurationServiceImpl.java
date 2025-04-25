package com.ruoyi.business.basic.service.impl;

import java.util.List;

import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsIndexConfigurationMapper;
import com.ruoyi.business.basic.domain.BsIndexConfiguration;
import com.ruoyi.business.basic.service.IBsIndexConfigurationService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 首页组态配置Service业务层处理
 *
 * @author hongru
 * @date 2025-04-24
 */
@Service
public class BsIndexConfigurationServiceImpl implements IBsIndexConfigurationService {
    @Resource
    private BsIndexConfigurationMapper bsIndexConfigurationMapper;
    @Resource
    private BelongUtil belongUtil;

    /**
     * 查询首页组态配置
     *
     * @param id 首页组态配置主键
     * @return 首页组态配置
     */
    @Override
    public BsIndexConfiguration selectBsIndexConfigurationById(Long id) {
        return bsIndexConfigurationMapper.selectBsIndexConfigurationById(id);
    }

    /**
     * 查询首页组态配置列表
     *
     * @param bsIndexConfiguration 首页组态配置
     * @return 首页组态配置
     */
    @Override
    public List<BsIndexConfiguration> selectBsIndexConfigurationList(BsIndexConfiguration bsIndexConfiguration) {
        return bsIndexConfigurationMapper.selectBsIndexConfigurationList(bsIndexConfiguration);
    }

    /**
     * 新增首页组态配置
     *
     * @param bsIndexConfiguration 首页组态配置
     * @return 结果
     */
    @Override
    public int insertBsIndexConfiguration(BsIndexConfiguration bsIndexConfiguration) {
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        bsIndexConfiguration.setCustomerId(customerId);
        bsIndexConfiguration.setAgentId(agentId);
        bsIndexConfiguration.setCode(Seq.getId());
        return bsIndexConfigurationMapper.insertBsIndexConfiguration(bsIndexConfiguration);
    }

    @Transactional
    @Override
    public int insertBsIndexConfigurationBatch(List<BsIndexConfiguration> bsIndexConfigurationList) {
        return StreamUtil.of(bsIndexConfigurationList)
                .mapToInt(this::insertBsIndexConfiguration)
                .sum();
    }

    /**
     * 修改首页组态配置
     *
     * @param bsIndexConfiguration 首页组态配置
     * @return 结果
     */
    @Override
    public int updateBsIndexConfiguration(BsIndexConfiguration bsIndexConfiguration) {
        return bsIndexConfigurationMapper.updateBsIndexConfiguration(bsIndexConfiguration);
    }

    @Transactional
    @Override
    public int updateBsIndexConfigurationBatch(List<BsIndexConfiguration> bsIndexConfigurationList) {
        return StreamUtil.of(bsIndexConfigurationList)
                .mapToInt(this::updateBsIndexConfiguration)
                .sum();
    }

    /**
     * 批量删除首页组态配置
     *
     * @param ids 需要删除的首页组态配置主键
     * @return 结果
     */
    @Override
    public int deleteBsIndexConfigurationByIds(Long[] ids) {
        return bsIndexConfigurationMapper.deleteBsIndexConfigurationByIds(ids);
    }

    /**
     * 删除首页组态配置信息
     *
     * @param id 首页组态配置主键
     * @return 结果
     */
    @Override
    public int deleteBsIndexConfigurationById(Long id) {
        return bsIndexConfigurationMapper.deleteBsIndexConfigurationById(id);
    }
}
