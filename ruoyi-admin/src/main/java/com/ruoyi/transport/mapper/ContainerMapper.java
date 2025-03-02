package com.ruoyi.transport.mapper;

import com.ruoyi.transport.domain.Container;
import com.ruoyi.transport.domain.ContainerProduct;

import java.util.List;

/**
 * 集装箱Mapper接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface ContainerMapper {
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
     * @param id 集装箱主键
     * @return 结果
     */
    int deleteContainerById(Long id);

    /**
     * 批量删除集装箱
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteContainerByIds(Long[] ids);

    /**
     * 批量删除集装箱商品
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteContainerProductByContainerIds(Long[] ids);
    
    /**
     * 批量新增集装箱商品
     * 
     * @param containerProductList 集装箱商品列表
     * @return 结果
     */
    int batchContainerProduct(List<ContainerProduct> containerProductList);
    

    /**
     * 通过集装箱主键删除集装箱商品信息
     * 
     * @param id 集装箱ID
     * @return 结果
     */
    int deleteContainerProductByContainerId(Long id);
}
