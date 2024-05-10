package com.ruoyi.business.service;

import com.ruoyi.business.domain.*;
import com.ruoyi.business.domain.request.body.ContainerQuery;
import com.ruoyi.business.domain.request.body.ContainerStatusBatch;
import com.ruoyi.business.domain.request.body.ContainerWrapper;

import java.util.List;
import java.util.Map;

/**
 * 集装箱Service接口
 *
 * @author hongru
 * @date 2024-03-12
 */
public interface IContainerService {
    List<PurchaseOrder> selectPurchaseOrderByContainerId(Long containerId);

    List<Transport> selectTransportByContainerId(Long containerId);

    List<Quality> selectQualityByContainerId(Long containerId);

    List<Pound> selectPoundByContainerId(Long containerId);

    List<StorageOrder> selectStorageOrderByContainerId(Long containerId);

    List<OutboundOrder> selectOutboundOrderByContainerId(Long containerId);

    List<SalesOrder> selectSalesOrderByContainerId(Long containerId);

    /**
     * 查询集装箱
     *
     * @param containerId 集装箱主键
     * @return 集装箱
     */
    ContainerWrapper selectContainerByContainerId(Long containerId);

    /**
     * 查询集装箱列表
     *
     * @param container 集装箱
     * @return 集装箱集合
     */
    List<Container> selectContainerList(ContainerQuery container);

    /**
     * 新增集装箱
     *
     * @param container 集装箱
     * @return 结果
     */
    int insertContainer(ContainerWrapper container);

    /**
     * 批量新增集装箱
     *
     * @param containerList 集装箱集合
     * @return 结果
     */
    int insertContainerBatch(List<ContainerWrapper> containerList);

    /**
     * 修改集装箱
     *
     * @param container 集装箱
     * @return 结果
     */
    int updateContainer(ContainerWrapper container);

    /**
     * 批量修改集装箱
     *
     * @param containerList 集装箱集合
     * @return 结果
     */
    int updateContainerBatch(List<ContainerWrapper> containerList);

    /**
     * 批量删除集装箱
     *
     * @param containerIds 需要删除的集装箱主键集合
     * @return 结果
     */
    int deleteContainerByContainerIds(Long[] containerIds);

    /**
     * 删除集装箱信息
     *
     * @param containerId 集装箱主键
     * @return 结果
     */
    int deleteContainerByContainerId(Long containerId);

    int updateContainerStatusBatch(ContainerStatusBatch containerStatusBatch);
}
