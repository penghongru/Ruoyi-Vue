package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.ContainerPound;

/**
 * 集装箱称重Service接口
 * 
 * @author hongru
 * @date 2025-03-03
 */
public interface IContainerPoundService {
    /**
     * 查询集装箱称重
     * 
     * @param id 集装箱称重主键
     * @return 集装箱称重
     */
    ContainerPound selectContainerPoundById(Long id);

    /**
     * 查询集装箱称重列表
     * 
     * @param containerPound 集装箱称重
     * @return 集装箱称重集合
     */
    List<ContainerPound> selectContainerPoundList(ContainerPound containerPound);

    /**
     * 新增集装箱称重
     * 
     * @param containerPound 集装箱称重
     * @return 结果
     */
    int insertContainerPound(ContainerPound containerPound);

    /**
     * 批量新增集装箱称重
     *
     * @param containerPoundList 集装箱称重集合
     * @return 结果
     */
    int insertContainerPoundBatch(List<ContainerPound> containerPoundList);

    /**
     * 修改集装箱称重
     * 
     * @param containerPound 集装箱称重
     * @return 结果
     */
    int updateContainerPound(ContainerPound containerPound);

    /**
     * 批量修改集装箱称重
     * 
     * @param containerPoundList 集装箱称重集合
     * @return 结果
     */
    int updateContainerPoundBatch(List<ContainerPound> containerPoundList);

    /**
     * 批量删除集装箱称重
     * 
     * @param ids 需要删除的集装箱称重主键集合
     * @return 结果
     */
    int deleteContainerPoundByIds(Long[] ids);

    /**
     * 删除集装箱称重信息
     * 
     * @param id 集装箱称重主键
     * @return 结果
     */
    int deleteContainerPoundById(Long id);

    int deleteContainerPoundByContainerId(Long containerId);
}
