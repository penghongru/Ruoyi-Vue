package com.ruoyi.transport.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.transport.mapper.SouthLogisticsMapper;
import com.ruoyi.transport.domain.SouthLogistics;
import com.ruoyi.transport.service.ISouthLogisticsService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 南方物流公司Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
 */
@Service
public class SouthLogisticsServiceImpl implements ISouthLogisticsService {
    @Resource
    private SouthLogisticsMapper southLogisticsMapper;

    /**
     * 查询南方物流公司
     *
     * @param id 南方物流公司主键
     * @return 南方物流公司
     */
    @Override
    public SouthLogistics selectSouthLogisticsById(Long id) {
        return southLogisticsMapper.selectSouthLogisticsById(id);
    }

    /**
     * 查询南方物流公司列表
     *
     * @param southLogistics 南方物流公司
     * @return 南方物流公司
     */
    @Override
    public List<SouthLogistics> selectSouthLogisticsList(SouthLogistics southLogistics) {
        return southLogisticsMapper.selectSouthLogisticsList(southLogistics);
    }

    /**
     * 新增南方物流公司
     *
     * @param southLogistics 南方物流公司
     * @return 结果
     */
    @Override
    public int insertSouthLogistics(SouthLogistics southLogistics) {
        return southLogisticsMapper.insertSouthLogistics(southLogistics);
    }

    @Transactional
    @Override
    public int insertSouthLogisticsBatch(List<SouthLogistics> southLogisticsList) {
        return StreamUtil.of(southLogisticsList)
                .mapToInt(this::insertSouthLogistics)
                .sum();
    }

    /**
     * 修改南方物流公司
     *
     * @param southLogistics 南方物流公司
     * @return 结果
     */
    @Override
    public int updateSouthLogistics(SouthLogistics southLogistics) {
        return southLogisticsMapper.updateSouthLogistics(southLogistics);
    }

    @Transactional
    @Override
    public int updateSouthLogisticsBatch(List<SouthLogistics> southLogisticsList) {
        return StreamUtil.of(southLogisticsList)
                .mapToInt(this::updateSouthLogistics)
                .sum();
    }

    /**
     * 批量删除南方物流公司
     *
     * @param ids 需要删除的南方物流公司主键
     * @return 结果
     */
    @Override
    public int deleteSouthLogisticsByIds(Long[] ids) {
        return southLogisticsMapper.deleteSouthLogisticsByIds(ids);
    }

    /**
     * 删除南方物流公司信息
     *
     * @param id 南方物流公司主键
     * @return 结果
     */
    @Override
    public int deleteSouthLogisticsById(Long id) {
        return southLogisticsMapper.deleteSouthLogisticsById(id);
    }
}
