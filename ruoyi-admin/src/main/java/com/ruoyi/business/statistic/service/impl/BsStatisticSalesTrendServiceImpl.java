package com.ruoyi.business.statistic.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.statistic.mapper.BsStatisticSalesTrendMapper;
import com.ruoyi.business.statistic.domain.BsStatisticSalesTrend;
import com.ruoyi.business.statistic.service.IBsStatisticSalesTrendService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 销售趋势统计报表Service业务层处理
 *
 * @author hongru
 * @date 2025-02-19
 */
@Service
public class BsStatisticSalesTrendServiceImpl implements IBsStatisticSalesTrendService {
    @Resource
    private BsStatisticSalesTrendMapper bsStatisticSalesTrendMapper;

    /**
     * 查询销售趋势统计报表
     *
     * @param id 销售趋势统计报表主键
     * @return 销售趋势统计报表
     */
    @Override
    public BsStatisticSalesTrend selectBsStatisticSalesTrendById(Long id) {
        return bsStatisticSalesTrendMapper.selectBsStatisticSalesTrendById(id);
    }

    /**
     * 查询销售趋势统计报表列表
     *
     * @param bsStatisticSalesTrend 销售趋势统计报表
     * @return 销售趋势统计报表
     */
    @Override
    public List<BsStatisticSalesTrend> selectBsStatisticSalesTrendList(BsStatisticSalesTrend bsStatisticSalesTrend) {
        return bsStatisticSalesTrendMapper.selectBsStatisticSalesTrendList(bsStatisticSalesTrend);
    }

    /**
     * 新增销售趋势统计报表
     *
     * @param bsStatisticSalesTrend 销售趋势统计报表
     * @return 结果
     */
    @Override
    public int insertBsStatisticSalesTrend(BsStatisticSalesTrend bsStatisticSalesTrend) {
        return bsStatisticSalesTrendMapper.insertBsStatisticSalesTrend(bsStatisticSalesTrend);
    }

    @Transactional
    @Override
    public int insertBsStatisticSalesTrendBatch(List<BsStatisticSalesTrend> bsStatisticSalesTrendList) {
        return StreamUtil.of(bsStatisticSalesTrendList)
                .mapToInt(this::insertBsStatisticSalesTrend)
                .sum();
    }

    /**
     * 修改销售趋势统计报表
     *
     * @param bsStatisticSalesTrend 销售趋势统计报表
     * @return 结果
     */
    @Override
    public int updateBsStatisticSalesTrend(BsStatisticSalesTrend bsStatisticSalesTrend) {
        return bsStatisticSalesTrendMapper.updateBsStatisticSalesTrend(bsStatisticSalesTrend);
    }

    @Transactional
    @Override
    public int updateBsStatisticSalesTrendBatch(List<BsStatisticSalesTrend> bsStatisticSalesTrendList) {
        return StreamUtil.of(bsStatisticSalesTrendList)
                .mapToInt(this::updateBsStatisticSalesTrend)
                .sum();
    }

    /**
     * 批量删除销售趋势统计报表
     *
     * @param ids 需要删除的销售趋势统计报表主键
     * @return 结果
     */
    @Override
    public int deleteBsStatisticSalesTrendByIds(Long[] ids) {
        return bsStatisticSalesTrendMapper.deleteBsStatisticSalesTrendByIds(ids);
    }

    /**
     * 删除销售趋势统计报表信息
     *
     * @param id 销售趋势统计报表主键
     * @return 结果
     */
    @Override
    public int deleteBsStatisticSalesTrendById(Long id) {
        return bsStatisticSalesTrendMapper.deleteBsStatisticSalesTrendById(id);
    }
}
