package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.ContainerQuality;

/**
 * 集装箱质检Service接口
 * 
 * @author hongru
 * @date 2025-03-03
 */
public interface IContainerQualityService {
    /**
     * 查询集装箱质检
     * 
     * @param id 集装箱质检主键
     * @return 集装箱质检
     */
    ContainerQuality selectContainerQualityById(Long id);

    /**
     * 查询集装箱质检列表
     * 
     * @param containerQuality 集装箱质检
     * @return 集装箱质检集合
     */
    List<ContainerQuality> selectContainerQualityList(ContainerQuality containerQuality);

    /**
     * 新增集装箱质检
     * 
     * @param containerQuality 集装箱质检
     * @return 结果
     */
    int insertContainerQuality(ContainerQuality containerQuality);

    /**
     * 批量新增集装箱质检
     *
     * @param containerQualityList 集装箱质检集合
     * @return 结果
     */
    int insertContainerQualityBatch(List<ContainerQuality> containerQualityList);

    /**
     * 修改集装箱质检
     * 
     * @param containerQuality 集装箱质检
     * @return 结果
     */
    int updateContainerQuality(ContainerQuality containerQuality);

    /**
     * 批量修改集装箱质检
     * 
     * @param containerQualityList 集装箱质检集合
     * @return 结果
     */
    int updateContainerQualityBatch(List<ContainerQuality> containerQualityList);

    /**
     * 批量删除集装箱质检
     * 
     * @param ids 需要删除的集装箱质检主键集合
     * @return 结果
     */
    int deleteContainerQualityByIds(Long[] ids);

    /**
     * 删除集装箱质检信息
     * 
     * @param id 集装箱质检主键
     * @return 结果
     */
    int deleteContainerQualityById(Long id);

    int deleteContainerQualityByIContainerId(Long containerId);
}
