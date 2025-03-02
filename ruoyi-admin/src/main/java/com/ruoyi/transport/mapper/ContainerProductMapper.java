package com.ruoyi.transport.mapper;

import com.ruoyi.transport.domain.ContainerProduct;

import java.util.List;

/**
 * 集装箱商品Mapper接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface ContainerProductMapper {
    /**
     * 查询集装箱商品
     * 
     * @param id 集装箱商品主键
     * @return 集装箱商品
     */
    ContainerProduct selectContainerProductById(Long id);

    /**
     * 查询集装箱商品列表
     * 
     * @param containerProduct 集装箱商品
     * @return 集装箱商品集合
     */
    List<ContainerProduct> selectContainerProductList(ContainerProduct containerProduct);

    /**
     * 新增集装箱商品
     * 
     * @param containerProduct 集装箱商品
     * @return 结果
     */
    int insertContainerProduct(ContainerProduct containerProduct);

    /**
     * 修改集装箱商品
     * 
     * @param containerProduct 集装箱商品
     * @return 结果
     */
    int updateContainerProduct(ContainerProduct containerProduct);

    /**
     * 删除集装箱商品
     * 
     * @param id 集装箱商品主键
     * @return 结果
     */
    int deleteContainerProductById(Long id);

    /**
     * 批量删除集装箱商品
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteContainerProductByIds(Long[] ids);
}
