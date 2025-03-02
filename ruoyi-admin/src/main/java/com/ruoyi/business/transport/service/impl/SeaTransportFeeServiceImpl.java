package com.ruoyi.business.transport.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.transport.mapper.SeaTransportFeeMapper;
import com.ruoyi.business.transport.domain.SeaTransportFee;
import com.ruoyi.business.transport.service.ISeaTransportFeeService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 海运公司启运港固定费用Service业务层处理
 *
 * @author hongru
 * @date 2025-03-02
 */
@Service
public class SeaTransportFeeServiceImpl implements ISeaTransportFeeService {
    @Resource
    private SeaTransportFeeMapper seaTransportFeeMapper;

    /**
     * 查询海运公司启运港固定费用
     *
     * @param id 海运公司启运港固定费用主键
     * @return 海运公司启运港固定费用
     */
    @Override
    public SeaTransportFee selectSeaTransportFeeById(Long id) {
        return seaTransportFeeMapper.selectSeaTransportFeeById(id);
    }

    /**
     * 查询海运公司启运港固定费用列表
     *
     * @param seaTransportFee 海运公司启运港固定费用
     * @return 海运公司启运港固定费用
     */
    @Override
    public List<SeaTransportFee> selectSeaTransportFeeList(SeaTransportFee seaTransportFee) {
        return seaTransportFeeMapper.selectSeaTransportFeeList(seaTransportFee);
    }

    /**
     * 新增海运公司启运港固定费用
     *
     * @param seaTransportFee 海运公司启运港固定费用
     * @return 结果
     */
    @Override
    public int insertSeaTransportFee(SeaTransportFee seaTransportFee) {
        return seaTransportFeeMapper.insertSeaTransportFee(seaTransportFee);
    }

    @Transactional
    @Override
    public int insertSeaTransportFeeBatch(List<SeaTransportFee> seaTransportFeeList) {
        return StreamUtil.of(seaTransportFeeList)
                .mapToInt(this::insertSeaTransportFee)
                .sum();
    }

    /**
     * 修改海运公司启运港固定费用
     *
     * @param seaTransportFee 海运公司启运港固定费用
     * @return 结果
     */
    @Override
    public int updateSeaTransportFee(SeaTransportFee seaTransportFee) {
        return seaTransportFeeMapper.updateSeaTransportFee(seaTransportFee);
    }

    @Transactional
    @Override
    public int updateSeaTransportFeeBatch(List<SeaTransportFee> seaTransportFeeList) {
        return StreamUtil.of(seaTransportFeeList)
                .mapToInt(this::updateSeaTransportFee)
                .sum();
    }

    /**
     * 批量删除海运公司启运港固定费用
     *
     * @param ids 需要删除的海运公司启运港固定费用主键
     * @return 结果
     */
    @Override
    public int deleteSeaTransportFeeByIds(Long[] ids) {
        return seaTransportFeeMapper.deleteSeaTransportFeeByIds(ids);
    }

    /**
     * 删除海运公司启运港固定费用信息
     *
     * @param id 海运公司启运港固定费用主键
     * @return 结果
     */
    @Override
    public int deleteSeaTransportFeeById(Long id) {
        return seaTransportFeeMapper.deleteSeaTransportFeeById(id);
    }
}
