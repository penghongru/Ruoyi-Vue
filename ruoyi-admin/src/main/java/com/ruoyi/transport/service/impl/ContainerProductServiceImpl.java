package com.ruoyi.transport.service.impl;

import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.transport.domain.ContainerProduct;
import com.ruoyi.transport.mapper.ContainerProductMapper;
import com.ruoyi.transport.service.IContainerProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 集装箱商品Service业务层处理
 *
 * @author hongru
 * @date 2025-03-02
 */
@Service
public class ContainerProductServiceImpl implements IContainerProductService {
    @Resource
    private ContainerProductMapper containerProductMapper;

    /**
     * 查询集装箱商品
     *
     * @param id 集装箱商品主键
     * @return 集装箱商品
     */
    @Override
    public ContainerProduct selectContainerProductById(Long id) {
        return containerProductMapper.selectContainerProductById(id);
    }

    /**
     * 查询集装箱商品列表
     *
     * @param containerProduct 集装箱商品
     * @return 集装箱商品
     */
    @Override
    public List<ContainerProduct> selectContainerProductList(ContainerProduct containerProduct) {
        return containerProductMapper.selectContainerProductList(containerProduct);
    }

    /**
     * 新增集装箱商品
     *
     * @param containerProduct 集装箱商品
     * @return 结果
     */
    @Override
    public int insertContainerProduct(ContainerProduct containerProduct) {
        return containerProductMapper.insertContainerProduct(containerProduct);
    }

    @Transactional
    @Override
    public int insertContainerProductBatch(List<ContainerProduct> containerProductList) {
        return StreamUtil.of(containerProductList)
                .mapToInt(this::insertContainerProduct)
                .sum();
    }

    /**
     * 修改集装箱商品
     *
     * @param containerProduct 集装箱商品
     * @return 结果
     */
    @Override
    public int updateContainerProduct(ContainerProduct containerProduct) {
        return containerProductMapper.updateContainerProduct(containerProduct);
    }

    @Transactional
    @Override
    public int updateContainerProductBatch(List<ContainerProduct> containerProductList) {
        return StreamUtil.of(containerProductList)
                .mapToInt(this::updateContainerProduct)
                .sum();
    }

    /**
     * 批量删除集装箱商品
     *
     * @param ids 需要删除的集装箱商品主键
     * @return 结果
     */
    @Override
    public int deleteContainerProductByIds(Long[] ids) {
        return containerProductMapper.deleteContainerProductByIds(ids);
    }

    /**
     * 删除集装箱商品信息
     *
     * @param id 集装箱商品主键
     * @return 结果
     */
    @Override
    public int deleteContainerProductById(Long id) {
        return containerProductMapper.deleteContainerProductById(id);
    }
}
