package com.ruoyi.business.transport.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.transport.mapper.NorthLandTransportMapper;
import com.ruoyi.business.transport.domain.NorthLandTransport;
import com.ruoyi.business.transport.service.INorthLandTransportService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 北方运输车队Service业务层处理
 *
 * @author hongru
 * @date 2025-03-02
 */
@Service
public class NorthLandTransportServiceImpl implements INorthLandTransportService {
    @Resource
    private NorthLandTransportMapper northLandTransportMapper;

    /**
     * 查询北方运输车队
     *
     * @param id 北方运输车队主键
     * @return 北方运输车队
     */
    @Override
    public NorthLandTransport selectNorthLandTransportById(Long id) {
        return northLandTransportMapper.selectNorthLandTransportById(id);
    }

    /**
     * 查询北方运输车队列表
     *
     * @param northLandTransport 北方运输车队
     * @return 北方运输车队
     */
    @Override
    public List<NorthLandTransport> selectNorthLandTransportList(NorthLandTransport northLandTransport) {
        return northLandTransportMapper.selectNorthLandTransportList(northLandTransport);
    }

    /**
     * 新增北方运输车队
     *
     * @param northLandTransport 北方运输车队
     * @return 结果
     */
    @Override
    public int insertNorthLandTransport(NorthLandTransport northLandTransport) {
        return northLandTransportMapper.insertNorthLandTransport(northLandTransport);
    }

    @Transactional
    @Override
    public int insertNorthLandTransportBatch(List<NorthLandTransport> northLandTransportList) {
        return StreamUtil.of(northLandTransportList)
                .mapToInt(this::insertNorthLandTransport)
                .sum();
    }

    /**
     * 修改北方运输车队
     *
     * @param northLandTransport 北方运输车队
     * @return 结果
     */
    @Override
    public int updateNorthLandTransport(NorthLandTransport northLandTransport) {
        return northLandTransportMapper.updateNorthLandTransport(northLandTransport);
    }

    @Transactional
    @Override
    public int updateNorthLandTransportBatch(List<NorthLandTransport> northLandTransportList) {
        return StreamUtil.of(northLandTransportList)
                .mapToInt(this::updateNorthLandTransport)
                .sum();
    }

    /**
     * 批量删除北方运输车队
     *
     * @param ids 需要删除的北方运输车队主键
     * @return 结果
     */
    @Override
    public int deleteNorthLandTransportByIds(Long[] ids) {
        return northLandTransportMapper.deleteNorthLandTransportByIds(ids);
    }

    /**
     * 删除北方运输车队信息
     *
     * @param id 北方运输车队主键
     * @return 结果
     */
    @Override
    public int deleteNorthLandTransportById(Long id) {
        return northLandTransportMapper.deleteNorthLandTransportById(id);
    }
}
