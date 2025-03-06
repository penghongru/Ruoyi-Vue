package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.ContainerUseCount;

/**
 * 集装箱使用次数Service接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface IContainerUseCountService {
    /**
     * 查询集装箱使用次数
     * 
     * @param containerCode 集装箱使用次数主键
     * @return 集装箱使用次数
     */
    ContainerUseCount selectContainerUseCountByContainerCode(String containerCode);

    /**
     * 查询集装箱使用次数列表
     * 
     * @param containerUseCount 集装箱使用次数
     * @return 集装箱使用次数集合
     */
    List<ContainerUseCount> selectContainerUseCountList(ContainerUseCount containerUseCount);

    /**
     * 新增集装箱使用次数
     * 
     * @param containerUseCount 集装箱使用次数
     * @return 结果
     */
    int insertContainerUseCount(ContainerUseCount containerUseCount);

    /**
     * 批量新增集装箱使用次数
     *
     * @param containerUseCountList 集装箱使用次数集合
     * @return 结果
     */
    int insertContainerUseCountBatch(List<ContainerUseCount> containerUseCountList);

    /**
     * 修改集装箱使用次数
     * 
     * @param containerUseCount 集装箱使用次数
     * @return 结果
     */
    int updateContainerUseCount(ContainerUseCount containerUseCount);

    /**
     * 批量修改集装箱使用次数
     * 
     * @param containerUseCountList 集装箱使用次数集合
     * @return 结果
     */
    int updateContainerUseCountBatch(List<ContainerUseCount> containerUseCountList);

    /**
     * 批量删除集装箱使用次数
     * 
     * @param containerCodes 需要删除的集装箱使用次数主键集合
     * @return 结果
     */
    int deleteContainerUseCountByContainerCodes(String[] containerCodes);

    /**
     * 删除集装箱使用次数信息
     * 
     * @param containerCode 集装箱使用次数主键
     * @return 结果
     */
    int deleteContainerUseCountByContainerCode(String containerCode);
}
