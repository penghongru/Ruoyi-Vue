package com.ruoyi.business.statistic.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.statistic.mapper.BsStatisticAirCompressMapper;
import com.ruoyi.business.statistic.domain.BsStatisticAirCompress;
import com.ruoyi.business.statistic.service.IBsStatisticAirCompressService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 压缩空气能耗及质量统计报表Service业务层处理
 *
 * @author hongru
 * @date 2025-02-19
 */
@Service
public class BsStatisticAirCompressServiceImpl implements IBsStatisticAirCompressService {
    @Resource
    private BsStatisticAirCompressMapper bsStatisticAirCompressMapper;

    /**
     * 查询压缩空气能耗及质量统计报表
     *
     * @param id 压缩空气能耗及质量统计报表主键
     * @return 压缩空气能耗及质量统计报表
     */
    @Override
    public BsStatisticAirCompress selectBsStatisticAirCompressById(Long id) {
        return bsStatisticAirCompressMapper.selectBsStatisticAirCompressById(id);
    }

    /**
     * 查询压缩空气能耗及质量统计报表列表
     *
     * @param bsStatisticAirCompress 压缩空气能耗及质量统计报表
     * @return 压缩空气能耗及质量统计报表
     */
    @Override
    public List<BsStatisticAirCompress> selectBsStatisticAirCompressList(BsStatisticAirCompress bsStatisticAirCompress) {
        return bsStatisticAirCompressMapper.selectBsStatisticAirCompressList(bsStatisticAirCompress);
    }

    /**
     * 新增压缩空气能耗及质量统计报表
     *
     * @param bsStatisticAirCompress 压缩空气能耗及质量统计报表
     * @return 结果
     */
    @Override
    public int insertBsStatisticAirCompress(BsStatisticAirCompress bsStatisticAirCompress) {
        return bsStatisticAirCompressMapper.insertBsStatisticAirCompress(bsStatisticAirCompress);
    }

    @Transactional
    @Override
    public int insertBsStatisticAirCompressBatch(List<BsStatisticAirCompress> bsStatisticAirCompressList) {
        return StreamUtil.of(bsStatisticAirCompressList)
                .mapToInt(this::insertBsStatisticAirCompress)
                .sum();
    }

    /**
     * 修改压缩空气能耗及质量统计报表
     *
     * @param bsStatisticAirCompress 压缩空气能耗及质量统计报表
     * @return 结果
     */
    @Override
    public int updateBsStatisticAirCompress(BsStatisticAirCompress bsStatisticAirCompress) {
        return bsStatisticAirCompressMapper.updateBsStatisticAirCompress(bsStatisticAirCompress);
    }

    @Transactional
    @Override
    public int updateBsStatisticAirCompressBatch(List<BsStatisticAirCompress> bsStatisticAirCompressList) {
        return StreamUtil.of(bsStatisticAirCompressList)
                .mapToInt(this::updateBsStatisticAirCompress)
                .sum();
    }

    /**
     * 批量删除压缩空气能耗及质量统计报表
     *
     * @param ids 需要删除的压缩空气能耗及质量统计报表主键
     * @return 结果
     */
    @Override
    public int deleteBsStatisticAirCompressByIds(Long[] ids) {
        return bsStatisticAirCompressMapper.deleteBsStatisticAirCompressByIds(ids);
    }

    /**
     * 删除压缩空气能耗及质量统计报表信息
     *
     * @param id 压缩空气能耗及质量统计报表主键
     * @return 结果
     */
    @Override
    public int deleteBsStatisticAirCompressById(Long id) {
        return bsStatisticAirCompressMapper.deleteBsStatisticAirCompressById(id);
    }
}
