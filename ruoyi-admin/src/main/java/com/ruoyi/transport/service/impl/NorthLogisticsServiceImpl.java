package com.ruoyi.transport.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.transport.mapper.NorthLogisticsMapper;
import com.ruoyi.transport.domain.NorthLogistics;
import com.ruoyi.transport.service.INorthLogisticsService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 北方物流公司Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
 */
@Service
public class NorthLogisticsServiceImpl implements INorthLogisticsService {
    @Resource
    private NorthLogisticsMapper northLogisticsMapper;

    /**
     * 查询北方物流公司
     *
     * @param id 北方物流公司主键
     * @return 北方物流公司
     */
    @Override
    public NorthLogistics selectNorthLogisticsById(Long id) {
        return northLogisticsMapper.selectNorthLogisticsById(id);
    }

    /**
     * 查询北方物流公司列表
     *
     * @param northLogistics 北方物流公司
     * @return 北方物流公司
     */
    @Override
    public List<NorthLogistics> selectNorthLogisticsList(NorthLogistics northLogistics) {
        return northLogisticsMapper.selectNorthLogisticsList(northLogistics);
    }

    /**
     * 新增北方物流公司
     *
     * @param northLogistics 北方物流公司
     * @return 结果
     */
    @Override
    public int insertNorthLogistics(NorthLogistics northLogistics) {
        return northLogisticsMapper.insertNorthLogistics(northLogistics);
    }

    @Transactional
    @Override
    public int insertNorthLogisticsBatch(List<NorthLogistics> northLogisticsList) {
        return StreamUtil.of(northLogisticsList)
                .mapToInt(this::insertNorthLogistics)
                .sum();
    }

    /**
     * 修改北方物流公司
     *
     * @param northLogistics 北方物流公司
     * @return 结果
     */
    @Override
    public int updateNorthLogistics(NorthLogistics northLogistics) {
        return northLogisticsMapper.updateNorthLogistics(northLogistics);
    }

    @Transactional
    @Override
    public int updateNorthLogisticsBatch(List<NorthLogistics> northLogisticsList) {
        return StreamUtil.of(northLogisticsList)
                .mapToInt(this::updateNorthLogistics)
                .sum();
    }

    /**
     * 批量删除北方物流公司
     *
     * @param ids 需要删除的北方物流公司主键
     * @return 结果
     */
    @Override
    public int deleteNorthLogisticsByIds(Long[] ids) {
        return northLogisticsMapper.deleteNorthLogisticsByIds(ids);
    }

    /**
     * 删除北方物流公司信息
     *
     * @param id 北方物流公司主键
     * @return 结果
     */
    @Override
    public int deleteNorthLogisticsById(Long id) {
        return northLogisticsMapper.deleteNorthLogisticsById(id);
    }
}
