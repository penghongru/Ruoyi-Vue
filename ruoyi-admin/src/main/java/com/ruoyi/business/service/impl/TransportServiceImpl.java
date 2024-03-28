package com.ruoyi.business.service.impl;

import com.ruoyi.business.config.FeeTemplateConfig;
import com.ruoyi.business.domain.Container;
import com.ruoyi.business.domain.Transport;
import com.ruoyi.business.domain.request.body.ContainerQuery;
import com.ruoyi.business.domain.request.body.TransportWrapper;
import com.ruoyi.business.mapper.ContainerMapper;
import com.ruoyi.business.mapper.PurchaseOrderMapper;
import com.ruoyi.business.mapper.SalesOrderMapper;
import com.ruoyi.business.mapper.TransportMapper;
import com.ruoyi.business.service.ITransportService;
import com.ruoyi.business.utils.CalculateService;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collections;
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
    @Resource
    private ContainerMapper containerMapper;
    @Resource
    private PurchaseOrderMapper purchaseOrderMapper;
    @Resource
    private SalesOrderMapper salesOrderMapper;
    @Resource
    private CalculateService calculateService;

    /**
     * 查询运输
     *
     * @param transportId 运输主键
     * @return 运输
     */
    @Override
    public TransportWrapper selectTransportByTransportId(Long transportId) {
        Transport transport = transportMapper.selectTransportByTransportId(transportId);
        TransportWrapper transportWrapper = new TransportWrapper();
        transportWrapper.copySource(transport);
        ContainerQuery containerQuery = new ContainerQuery();
        containerQuery.setTransportOrderId(transportId);
        transportWrapper.setContainers(containerMapper.selectContainerList(containerQuery));
        transportWrapper.setPurchaseOrders(purchaseOrderMapper.selectPurchaseByTransportId(transportId));
        transportWrapper.setSalesOrders(salesOrderMapper.selectSalesOrderByTransportId(transportId));
        calculateService.statisticsTransport(transportWrapper);
        return transportWrapper;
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
    @Transactional
    @Override
    public int insertTransport(TransportWrapper transport) {
        int result = transportMapper.insertTransport(transport);
        addRel(transport);
        return result;
    }

    private void addRel(TransportWrapper transportWrapper) {
        List<Long> containerIds = Optional.ofNullable(transportWrapper)
                .map(TransportWrapper::getContainers)
                .orElse(Collections.emptyList())
                .stream()
                .map(Container::getContainerId)
                .collect(Collectors.toList());
        if (transportWrapper == null || containerIds.isEmpty()) {
            return;
        }
        transportMapper.addContainer(transportWrapper.getTransportId(), containerIds);
    }

    private void deleteRel(Long transportId) {
        transportMapper.deleteContainer(transportId, null);
    }

    @Transactional
    @Override
    public int insertTransportBatch(List<TransportWrapper> transportList) {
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
    @Transactional
    @Override
    public int updateTransport(TransportWrapper transport) {
        deleteRel(transport.getTransportId());
        int result = transportMapper.updateTransport(transport);
        addRel(transport);
        return result;
    }

    @Transactional
    @Override
    public int updateTransportBatch(List<TransportWrapper> transportList) {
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
        for (Long transportId : transportIds) {
            deleteRel(transportId);
        }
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
        deleteRel(transportId);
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
