package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.ContainerStatus;

/**
 * 集装箱状态Service接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface IContainerStatusService {
    /**
     * 查询集装箱状态
     * 
     * @param containerCode 集装箱状态主键
     * @return 集装箱状态
     */
    ContainerStatus selectContainerStatusByContainerCode(String containerCode);

    /**
     * 查询集装箱状态列表
     * 
     * @param containerStatus 集装箱状态
     * @return 集装箱状态集合
     */
    List<ContainerStatus> selectContainerStatusList(ContainerStatus containerStatus);

    /**
     * 新增集装箱状态
     * 
     * @param containerStatus 集装箱状态
     * @return 结果
     */
    int insertContainerStatus(ContainerStatus containerStatus);

    /**
     * 批量新增集装箱状态
     *
     * @param containerStatusList 集装箱状态集合
     * @return 结果
     */
    int insertContainerStatusBatch(List<ContainerStatus> containerStatusList);

    /**
     * 修改集装箱状态
     * 
     * @param containerStatus 集装箱状态
     * @return 结果
     */
    int updateContainerStatus(ContainerStatus containerStatus);

    /**
     * 批量修改集装箱状态
     * 
     * @param containerStatusList 集装箱状态集合
     * @return 结果
     */
    int updateContainerStatusBatch(List<ContainerStatus> containerStatusList);

    /**
     * 批量删除集装箱状态
     * 
     * @param containerCodes 需要删除的集装箱状态主键集合
     * @return 结果
     */
    int deleteContainerStatusByContainerCodes(String[] containerCodes);

    /**
     * 删除集装箱状态信息
     * 
     * @param containerCode 集装箱状态主键
     * @return 结果
     */
    int deleteContainerStatusByContainerCode(String containerCode);
}
