package com.ruoyi.business.project.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.project.mapper.BsProductMonitorMapper;
import com.ruoyi.business.project.domain.BsProductMonitor;
import com.ruoyi.business.project.service.IBsProductMonitorService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 生产管理Service业务层处理
 *
 * @author hongru
 * @date 2025-02-18
 */
@Service
public class BsProductMonitorServiceImpl implements IBsProductMonitorService {
    @Resource
    private BsProductMonitorMapper bsProductMonitorMapper;

    /**
     * 查询生产管理
     *
     * @param id 生产管理主键
     * @return 生产管理
     */
    @Override
    public BsProductMonitor selectBsProductMonitorById(Long id) {
        return bsProductMonitorMapper.selectBsProductMonitorById(id);
    }

    /**
     * 查询生产管理列表
     *
     * @param bsProductMonitor 生产管理
     * @return 生产管理
     */
    @Override
    public List<BsProductMonitor> selectBsProductMonitorList(BsProductMonitor bsProductMonitor) {
        return bsProductMonitorMapper.selectBsProductMonitorList(bsProductMonitor);
    }

    /**
     * 新增生产管理
     *
     * @param bsProductMonitor 生产管理
     * @return 结果
     */
    @Override
    public int insertBsProductMonitor(BsProductMonitor bsProductMonitor) {
        return bsProductMonitorMapper.insertBsProductMonitor(bsProductMonitor);
    }

    @Transactional
    @Override
    public int insertBsProductMonitorBatch(List<BsProductMonitor> bsProductMonitorList) {
        return StreamUtil.of(bsProductMonitorList)
                .mapToInt(this::insertBsProductMonitor)
                .sum();
    }

    /**
     * 修改生产管理
     *
     * @param bsProductMonitor 生产管理
     * @return 结果
     */
    @Override
    public int updateBsProductMonitor(BsProductMonitor bsProductMonitor) {
        return bsProductMonitorMapper.updateBsProductMonitor(bsProductMonitor);
    }

    @Transactional
    @Override
    public int updateBsProductMonitorBatch(List<BsProductMonitor> bsProductMonitorList) {
        return StreamUtil.of(bsProductMonitorList)
                .mapToInt(this::updateBsProductMonitor)
                .sum();
    }

    /**
     * 批量删除生产管理
     *
     * @param ids 需要删除的生产管理主键
     * @return 结果
     */
    @Override
    public int deleteBsProductMonitorByIds(Long[] ids) {
        return bsProductMonitorMapper.deleteBsProductMonitorByIds(ids);
    }

    /**
     * 删除生产管理信息
     *
     * @param id 生产管理主键
     * @return 结果
     */
    @Override
    public int deleteBsProductMonitorById(Long id) {
        return bsProductMonitorMapper.deleteBsProductMonitorById(id);
    }
}
