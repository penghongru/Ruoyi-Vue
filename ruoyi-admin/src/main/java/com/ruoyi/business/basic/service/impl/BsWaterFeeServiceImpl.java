package com.ruoyi.business.basic.service.impl;

import java.util.List;
import java.util.Optional;

import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsWaterFeeMapper;
import com.ruoyi.business.basic.domain.BsWaterFee;
import com.ruoyi.business.basic.service.IBsWaterFeeService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 水费配置Service业务层处理
 *
 * @author hongru
 * @date 2025-04-24
 */
@Service
public class BsWaterFeeServiceImpl implements IBsWaterFeeService {
    @Resource
    private BsWaterFeeMapper bsWaterFeeMapper;
    @Resource
    private BelongUtil belongUtil;

    /**
     * 查询水费配置
     *
     * @param id 水费配置主键
     * @return 水费配置
     */
    @Override
    public BsWaterFee selectBsWaterFeeById(Long id) {
        return bsWaterFeeMapper.selectBsWaterFeeById(id);
    }

    /**
     * 查询水费配置列表
     *
     * @param bsWaterFee 水费配置
     * @return 水费配置
     */
    @Override
    public List<BsWaterFee> selectBsWaterFeeList(BsWaterFee bsWaterFee) {
        return bsWaterFeeMapper.selectBsWaterFeeList(bsWaterFee);
    }

    /**
     * 新增水费配置
     *
     * @param bsWaterFee 水费配置
     * @return 结果
     */
    @Override
    public int insertBsWaterFee(BsWaterFee bsWaterFee) {
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        bsWaterFee.setCustomerId(customerId);
        bsWaterFee.setAgentId(agentId);
        bsWaterFee.setCode(Seq.getId());
        return bsWaterFeeMapper.insertBsWaterFee(bsWaterFee);
    }

    @Transactional
    @Override
    public int insertBsWaterFeeBatch(List<BsWaterFee> bsWaterFeeList) {
        return StreamUtil.of(bsWaterFeeList)
                .mapToInt(this::insertBsWaterFee)
                .sum();
    }

    /**
     * 修改水费配置
     *
     * @param bsWaterFee 水费配置
     * @return 结果
     */
    @Override
    public int updateBsWaterFee(BsWaterFee bsWaterFee) {
        return bsWaterFeeMapper.updateBsWaterFee(bsWaterFee);
    }

    @Transactional
    @Override
    public int updateBsWaterFeeBatch(List<BsWaterFee> bsWaterFeeList) {
        return StreamUtil.of(bsWaterFeeList)
                .mapToInt(this::updateBsWaterFee)
                .sum();
    }

    /**
     * 批量删除水费配置
     *
     * @param ids 需要删除的水费配置主键
     * @return 结果
     */
    @Override
    public int deleteBsWaterFeeByIds(Long[] ids) {
        return bsWaterFeeMapper.deleteBsWaterFeeByIds(ids);
    }

    /**
     * 删除水费配置信息
     *
     * @param id 水费配置主键
     * @return 结果
     */
    @Override
    public int deleteBsWaterFeeById(Long id) {
        return bsWaterFeeMapper.deleteBsWaterFeeById(id);
    }

    @Override
    public Double getWaterFee(Long agentId, Long customerId) {
        return Optional.ofNullable(bsWaterFeeMapper.getWaterFee(agentId, customerId)).orElse(1.0);
    }
}
