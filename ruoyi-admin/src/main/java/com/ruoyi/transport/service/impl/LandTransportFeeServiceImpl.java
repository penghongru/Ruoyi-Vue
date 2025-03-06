package com.ruoyi.transport.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.transport.mapper.LandTransportFeeMapper;
import com.ruoyi.transport.domain.LandTransportFee;
import com.ruoyi.transport.service.ILandTransportFeeService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 陆运单费用Service业务层处理
 *
 * @author hongru
 * @date 2025-03-07
 */
@Service
public class LandTransportFeeServiceImpl implements ILandTransportFeeService {
    @Resource
    private LandTransportFeeMapper landTransportFeeMapper;

    /**
     * 查询陆运单费用
     *
     * @param id 陆运单费用主键
     * @return 陆运单费用
     */
    @Override
    public LandTransportFee selectLandTransportFeeById(Long id) {
        return landTransportFeeMapper.selectLandTransportFeeById(id);
    }

    /**
     * 查询陆运单费用列表
     *
     * @param landTransportFee 陆运单费用
     * @return 陆运单费用
     */
    @Override
    public List<LandTransportFee> selectLandTransportFeeList(LandTransportFee landTransportFee) {
        return landTransportFeeMapper.selectLandTransportFeeList(landTransportFee);
    }

    /**
     * 新增陆运单费用
     *
     * @param landTransportFee 陆运单费用
     * @return 结果
     */
    @Override
    public int insertLandTransportFee(LandTransportFee landTransportFee) {
        return landTransportFeeMapper.insertLandTransportFee(landTransportFee);
    }

    @Transactional
    @Override
    public int insertLandTransportFeeBatch(List<LandTransportFee> landTransportFeeList) {
        return StreamUtil.of(landTransportFeeList)
                .mapToInt(this::insertLandTransportFee)
                .sum();
    }

    /**
     * 修改陆运单费用
     *
     * @param landTransportFee 陆运单费用
     * @return 结果
     */
    @Override
    public int updateLandTransportFee(LandTransportFee landTransportFee) {
        return landTransportFeeMapper.updateLandTransportFee(landTransportFee);
    }

    @Transactional
    @Override
    public int updateLandTransportFeeBatch(List<LandTransportFee> landTransportFeeList) {
        return StreamUtil.of(landTransportFeeList)
                .mapToInt(this::updateLandTransportFee)
                .sum();
    }

    /**
     * 批量删除陆运单费用
     *
     * @param ids 需要删除的陆运单费用主键
     * @return 结果
     */
    @Override
    public int deleteLandTransportFeeByIds(Long[] ids) {
        return landTransportFeeMapper.deleteLandTransportFeeByIds(ids);
    }

    /**
     * 删除陆运单费用信息
     *
     * @param id 陆运单费用主键
     * @return 结果
     */
    @Override
    public int deleteLandTransportFeeById(Long id) {
        return landTransportFeeMapper.deleteLandTransportFeeById(id);
    }
}
