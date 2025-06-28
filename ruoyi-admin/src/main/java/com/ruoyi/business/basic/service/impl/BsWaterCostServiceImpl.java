package com.ruoyi.business.basic.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsWaterCostMapper;
import com.ruoyi.business.basic.domain.BsWaterCost;
import com.ruoyi.business.basic.service.IBsWaterCostService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 水耗Service业务层处理
 *
 * @author hongru
 * @date 2025-06-21
 */
@Service
public class BsWaterCostServiceImpl implements IBsWaterCostService {
    @Resource
    private BsWaterCostMapper bsWaterCostMapper;

    /**
     * 查询水耗
     *
     * @param id 水耗主键
     * @return 水耗
     */
    @Override
    public BsWaterCost selectBsWaterCostById(Long id) {
        return bsWaterCostMapper.selectBsWaterCostById(id);
    }

    /**
     * 查询水耗列表
     *
     * @param bsWaterCost 水耗
     * @return 水耗
     */
    @Override
    public List<BsWaterCost> selectBsWaterCostList(BsWaterCost bsWaterCost) {
        return bsWaterCostMapper.selectBsWaterCostList(bsWaterCost);
    }

    /**
     * 新增水耗
     *
     * @param bsWaterCost 水耗
     * @return 结果
     */
    @Override
    public int insertBsWaterCost(BsWaterCost bsWaterCost) {
        return bsWaterCostMapper.insertBsWaterCost(bsWaterCost);
    }

    @Transactional
    @Override
    public int insertBsWaterCostBatch(List<BsWaterCost> bsWaterCostList) {
        return StreamUtil.of(bsWaterCostList)
                .mapToInt(this::insertBsWaterCost)
                .sum();
    }

    /**
     * 修改水耗
     *
     * @param bsWaterCost 水耗
     * @return 结果
     */
    @Override
    public int updateBsWaterCost(BsWaterCost bsWaterCost) {
        return bsWaterCostMapper.updateBsWaterCost(bsWaterCost);
    }

    @Transactional
    @Override
    public int updateBsWaterCostBatch(List<BsWaterCost> bsWaterCostList) {
        return StreamUtil.of(bsWaterCostList)
                .mapToInt(this::updateBsWaterCost)
                .sum();
    }

    /**
     * 批量删除水耗
     *
     * @param ids 需要删除的水耗主键
     * @return 结果
     */
    @Override
    public int deleteBsWaterCostByIds(Long[] ids) {
        return bsWaterCostMapper.deleteBsWaterCostByIds(ids);
    }

    /**
     * 删除水耗信息
     *
     * @param id 水耗主键
     * @return 结果
     */
    @Override
    public int deleteBsWaterCostById(Long id) {
        return bsWaterCostMapper.deleteBsWaterCostById(id);
    }

    @Override
    public Double sumWaterCost(Long agentId, Long customerId, String timeStart, String timeEnd) {
        return bsWaterCostMapper.sumWaterCost(agentId,customerId,timeStart,timeEnd);
    }
}
