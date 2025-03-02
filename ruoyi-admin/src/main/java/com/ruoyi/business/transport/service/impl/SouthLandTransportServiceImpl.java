package com.ruoyi.business.transport.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.transport.mapper.SouthLandTransportMapper;
import com.ruoyi.business.transport.domain.SouthLandTransport;
import com.ruoyi.business.transport.service.ISouthLandTransportService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 南方物流公司Service业务层处理
 *
 * @author hongru
 * @date 2025-03-02
 */
@Service
public class SouthLandTransportServiceImpl implements ISouthLandTransportService {
    @Resource
    private SouthLandTransportMapper southLandTransportMapper;

    /**
     * 查询南方物流公司
     *
     * @param id 南方物流公司主键
     * @return 南方物流公司
     */
    @Override
    public SouthLandTransport selectSouthLandTransportById(Long id) {
        return southLandTransportMapper.selectSouthLandTransportById(id);
    }

    /**
     * 查询南方物流公司列表
     *
     * @param southLandTransport 南方物流公司
     * @return 南方物流公司
     */
    @Override
    public List<SouthLandTransport> selectSouthLandTransportList(SouthLandTransport southLandTransport) {
        return southLandTransportMapper.selectSouthLandTransportList(southLandTransport);
    }

    /**
     * 新增南方物流公司
     *
     * @param southLandTransport 南方物流公司
     * @return 结果
     */
    @Override
    public int insertSouthLandTransport(SouthLandTransport southLandTransport) {
        return southLandTransportMapper.insertSouthLandTransport(southLandTransport);
    }

    @Transactional
    @Override
    public int insertSouthLandTransportBatch(List<SouthLandTransport> southLandTransportList) {
        return StreamUtil.of(southLandTransportList)
                .mapToInt(this::insertSouthLandTransport)
                .sum();
    }

    /**
     * 修改南方物流公司
     *
     * @param southLandTransport 南方物流公司
     * @return 结果
     */
    @Override
    public int updateSouthLandTransport(SouthLandTransport southLandTransport) {
        return southLandTransportMapper.updateSouthLandTransport(southLandTransport);
    }

    @Transactional
    @Override
    public int updateSouthLandTransportBatch(List<SouthLandTransport> southLandTransportList) {
        return StreamUtil.of(southLandTransportList)
                .mapToInt(this::updateSouthLandTransport)
                .sum();
    }

    /**
     * 批量删除南方物流公司
     *
     * @param ids 需要删除的南方物流公司主键
     * @return 结果
     */
    @Override
    public int deleteSouthLandTransportByIds(Long[] ids) {
        return southLandTransportMapper.deleteSouthLandTransportByIds(ids);
    }

    /**
     * 删除南方物流公司信息
     *
     * @param id 南方物流公司主键
     * @return 结果
     */
    @Override
    public int deleteSouthLandTransportById(Long id) {
        return southLandTransportMapper.deleteSouthLandTransportById(id);
    }
}
