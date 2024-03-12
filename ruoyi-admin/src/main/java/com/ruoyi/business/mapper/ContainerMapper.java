package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.Container;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 集装箱Mapper接口
 *
 * @author hongru
 * @date 2024-03-12
 */
public interface ContainerMapper {
    /**
     * 查询集装箱
     *
     * @param containerId 集装箱主键
     * @return 集装箱
     */
    Container selectContainerByContainerId(Long containerId);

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
    int insertContainer(Container container);

    /**
     * 修改集装箱
     *
     * @param container 集装箱
     * @return 结果
     */
    int updateContainer(Container container);

    /**
     * 删除集装箱
     *
     * @param containerId 集装箱主键
     * @return 结果
     */
    int deleteContainerByContainerId(Long containerId);

    /**
     * 批量删除集装箱
     *
     * @param containerIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteContainerByContainerIds(Long[] containerIds);

    List<Container> selectContainerByPurchaseOrderId(@Param("purchaseOrderId") Long purchaseOrderId);
}
