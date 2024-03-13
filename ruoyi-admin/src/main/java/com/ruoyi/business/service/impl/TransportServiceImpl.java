package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.Transport;
import com.ruoyi.business.mapper.TransportMapper;
import com.ruoyi.business.service.ITransportService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 运输Service业务层处理
 *
 * @author hongru
 * @date 2024-03-12
 */
@Service
public class TransportServiceImpl implements ITransportService {
    @Resource
    private TransportMapper transportMapper;

    /**
     * 查询运输
     *
     * @param transportId 运输主键
     * @return 运输
     */
    @Override
    public Transport selectTransportByTransportId(Long transportId) {
        return transportMapper.selectTransportByTransportId(transportId);
    }

    /**
     * 查询运输列表
     *
     * @param transport 运输
     * @return 运输
     */
    @Override
    public List<Transport> selectTransportList(Transport transport) {
        return transportMapper.selectTransportList(transport);
    }

    /**
     * 新增运输
     *
     * @param transport 运输
     * @return 结果
     */
    @Override
    public int insertTransport(Transport transport) {
        return transportMapper.insertTransport(transport);
    }

    @Transactional
    @Override
    public int insertTransportBatch(List<Transport> transportList) {
        return StreamUtil.of(transportList)
                .mapToInt(this::insertTransport)
                .sum();
    }

    /**
     * 修改运输
     *
     * @param transport 运输
     * @return 结果
     */
    @Override
    public int updateTransport(Transport transport) {
        return transportMapper.updateTransport(transport);
    }

    @Transactional
    @Override
    public int updateTransportBatch(List<Transport> transportList) {
        return StreamUtil.of(transportList)
                .mapToInt(this::updateTransport)
                .sum();
    }

    /**
     * 批量删除运输
     *
     * @param transportIds 需要删除的运输主键
     * @return 结果
     */
    @Override
    public int deleteTransportByTransportIds(Long[] transportIds) {
        return transportMapper.deleteTransportByTransportIds(transportIds);
    }

    /**
     * 删除运输信息
     *
     * @param transportId 运输主键
     * @return 结果
     */
    @Override
    public int deleteTransportByTransportId(Long transportId) {
        return transportMapper.deleteTransportByTransportId(transportId);
    }

    @Override
    public int addContainer(Long transportId, String containerIds) {
        List<Long> containerIdList = Optional.of(containerIds)
                .map(ids -> ids.split(","))
                .map(Stream::of)
                .orElse(Stream.empty())
                .map(Long::parseLong)
                .collect(Collectors.toList());
        return transportMapper.addContainer(transportId, containerIdList);
    }

    @Override
    public int deleteContainer(Long transportId, String containerIds) {
        List<Long> containerIdList = Optional.of(containerIds)
                .map(ids -> ids.split(","))
                .map(Stream::of)
                .orElse(Stream.empty())
                .map(Long::parseLong)
                .collect(Collectors.toList());
        return transportMapper.deleteContainer(transportId, containerIdList);
    }
}
