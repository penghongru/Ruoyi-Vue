package com.ruoyi.business.basic.service.impl;

import com.ruoyi.business.basic.domain.BsCarbonEmission;
import com.ruoyi.business.basic.mapper.BsCarbonEmissionMapper;
import com.ruoyi.business.basic.service.IBsCarbonEmissionService;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 碳排放配置Service业务层处理
 *
 * @author hongru
 * @date 2025-04-23
 */
@Service
public class BsCarbonEmissionServiceImpl implements IBsCarbonEmissionService {
    @Resource
    private BsCarbonEmissionMapper bsCarbonEmissionMapper;
    @Resource
    private BelongUtil belongUtil;

    /**
     * 查询碳排放配置
     *
     * @param id 碳排放配置主键
     * @return 碳排放配置
     */
    @Override
    public BsCarbonEmission selectBsCarbonEmissionById(Long id) {
        return bsCarbonEmissionMapper.selectBsCarbonEmissionById(id);
    }

    /**
     * 查询碳排放配置列表
     *
     * @param bsCarbonEmission 碳排放配置
     * @return 碳排放配置
     */
    @Override
    public List<BsCarbonEmission> selectBsCarbonEmissionList(BsCarbonEmission bsCarbonEmission) {
        return bsCarbonEmissionMapper.selectBsCarbonEmissionList(bsCarbonEmission);
    }

    /**
     * 新增碳排放配置
     *
     * @param bsCarbonEmission 碳排放配置
     * @return 结果
     */
    @Override
    public int insertBsCarbonEmission(BsCarbonEmission bsCarbonEmission) {
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        bsCarbonEmission.setCustomerId(customerId);
        bsCarbonEmission.setAgentId(agentId);
        bsCarbonEmission.setCode(Seq.getId());
        return bsCarbonEmissionMapper.insertBsCarbonEmission(bsCarbonEmission);
    }

    @Transactional
    @Override
    public int insertBsCarbonEmissionBatch(List<BsCarbonEmission> bsCarbonEmissionList) {
        return StreamUtil.of(bsCarbonEmissionList)
                .mapToInt(this::insertBsCarbonEmission)
                .sum();
    }

    /**
     * 修改碳排放配置
     *
     * @param bsCarbonEmission 碳排放配置
     * @return 结果
     */
    @Override
    public int updateBsCarbonEmission(BsCarbonEmission bsCarbonEmission) {
        return bsCarbonEmissionMapper.updateBsCarbonEmission(bsCarbonEmission);
    }

    @Transactional
    @Override
    public int updateBsCarbonEmissionBatch(List<BsCarbonEmission> bsCarbonEmissionList) {
        return StreamUtil.of(bsCarbonEmissionList)
                .mapToInt(this::updateBsCarbonEmission)
                .sum();
    }

    /**
     * 批量删除碳排放配置
     *
     * @param ids 需要删除的碳排放配置主键
     * @return 结果
     */
    @Override
    public int deleteBsCarbonEmissionByIds(Long[] ids) {
        return bsCarbonEmissionMapper.deleteBsCarbonEmissionByIds(ids);
    }

    /**
     * 删除碳排放配置信息
     *
     * @param id 碳排放配置主键
     * @return 结果
     */
    @Override
    public int deleteBsCarbonEmissionById(Long id) {
        return bsCarbonEmissionMapper.deleteBsCarbonEmissionById(id);
    }

    @Override
    public Double getCarbonEmissionConfig(Long customerId, Long agentId) {
        return bsCarbonEmissionMapper.getCarbonEmissionConfig(customerId, agentId);
    }

    @Override
    public BsCarbonEmission getCurrentCarbonEmissionConfig(Long customerId, Long agentId) {
        return bsCarbonEmissionMapper.getCurrentCarbonEmissionConfig(customerId, agentId);
    }
}
