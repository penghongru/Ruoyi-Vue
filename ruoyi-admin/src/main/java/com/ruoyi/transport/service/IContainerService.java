package com.ruoyi.transport.service;

import com.ruoyi.transport.domain.Container;
import com.ruoyi.transport.domain.ContainerWrapper;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 集装箱Service接口
 * 
 * @author hongru
 * @date 2023-12-21
 */
public interface IContainerService {
    ContainerWrapper wrapper(Container container);

    ContainerWrapper.ContainerFeeCost calculateCost(Container wrapper);

    /**
     * 查询集装箱
     * 
     * @param id 集装箱主键
     * @return 集装箱
     */
     Container selectContainerById(Long id);

    /**
     * 查询集装箱列表
     *
     * @param  ids
     * @return 集装箱集合
     */
    List<Container> selectContainerListByIds(Long[] ids);

    /**
     * 查询集装箱列表
     * 
     * @param container 集装箱
     * @return 集装箱集合
     */
     List<Container> selectContainerList(Container container);

    /**
     * 新增集装箱
     * 
     * @param container 集装箱
     * @return 结果
     */
     Container insertContainer(Container container);

    /**
     * 修改集装箱
     * 
     * @param container 集装箱
     * @return 结果
     */
     Container updateContainer(Container container);

    /**
     * 批量删除集装箱
     * 
     * @param ids 需要删除的集装箱主键集合
     * @return 结果
     */
     int deleteContainerByIds(Long[] ids);

    /**
     * 删除集装箱信息
     * 
     * @param id 集装箱主键
     * @return 结果
     */
     int deleteContainerById(Long id);

    int countTotal(Date date);

    int importContainer(List<Map<String, String>> importInfo);

    Long selectContainerByNum(String num);
}
