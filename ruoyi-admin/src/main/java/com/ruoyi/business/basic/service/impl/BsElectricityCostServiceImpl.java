package com.ruoyi.business.basic.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsElectricityCostMapper;
import com.ruoyi.business.basic.domain.BsElectricityCost;
import com.ruoyi.business.basic.service.IBsElectricityCostService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 电耗Service业务层处理
 *
 * @author hongru
 * @date 2025-06-21
 */
@Service
public class BsElectricityCostServiceImpl implements IBsElectricityCostService {
    @Resource
    private BsElectricityCostMapper bsElectricityCostMapper;

    /**
     * 查询电耗
     *
     * @param id 电耗主键
     * @return 电耗
     */
    @Override
    public BsElectricityCost selectBsElectricityCostById(Long id) {
        return bsElectricityCostMapper.selectBsElectricityCostById(id);
    }

    /**
     * 查询电耗列表
     *
     * @param bsElectricityCost 电耗
     * @return 电耗
     */
    @Override
    public List<BsElectricityCost> selectBsElectricityCostList(BsElectricityCost bsElectricityCost) {
        return bsElectricityCostMapper.selectBsElectricityCostList(bsElectricityCost);
    }

    /**
     * 新增电耗
     *
     * @param bsElectricityCost 电耗
     * @return 结果
     */
    @Override
    public int insertBsElectricityCost(BsElectricityCost bsElectricityCost) {
        return bsElectricityCostMapper.insertBsElectricityCost(bsElectricityCost);
    }

    @Transactional
    @Override
    public int insertBsElectricityCostBatch(List<BsElectricityCost> bsElectricityCostList) {
        return StreamUtil.of(bsElectricityCostList)
                .mapToInt(this::insertBsElectricityCost)
                .sum();
    }

    /**
     * 修改电耗
     *
     * @param bsElectricityCost 电耗
     * @return 结果
     */
    @Override
    public int updateBsElectricityCost(BsElectricityCost bsElectricityCost) {
        return bsElectricityCostMapper.updateBsElectricityCost(bsElectricityCost);
    }

    @Transactional
    @Override
    public int updateBsElectricityCostBatch(List<BsElectricityCost> bsElectricityCostList) {
        return StreamUtil.of(bsElectricityCostList)
                .mapToInt(this::updateBsElectricityCost)
                .sum();
    }

    /**
     * 批量删除电耗
     *
     * @param ids 需要删除的电耗主键
     * @return 结果
     */
    @Override
    public int deleteBsElectricityCostByIds(Long[] ids) {
        return bsElectricityCostMapper.deleteBsElectricityCostByIds(ids);
    }

    /**
     * 删除电耗信息
     *
     * @param id 电耗主键
     * @return 结果
     */
    @Override
    public int deleteBsElectricityCostById(Long id) {
        return bsElectricityCostMapper.deleteBsElectricityCostById(id);
    }

    @Override
    public Double sumElectricityCost(Long agentId, Long customerId, String timeStart, String timeEnd) {
        return bsElectricityCostMapper.sumElectricityCost(agentId, customerId, timeStart, timeEnd);
    }
}
