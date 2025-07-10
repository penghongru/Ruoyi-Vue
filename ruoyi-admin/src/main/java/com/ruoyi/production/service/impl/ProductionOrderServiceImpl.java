package com.ruoyi.production.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.production.domain.ProductionProduct;
import com.ruoyi.production.mapper.ProductionOrderMapper;
import com.ruoyi.production.domain.ProductionOrder;
import com.ruoyi.production.service.IProductionOrderService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 生产单Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-07-11
 */
@Service
public class ProductionOrderServiceImpl extends BaseService<ProductionOrder> implements IProductionOrderService {
    @Resource
    private ProductionOrderMapper productionOrderMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        ProductionOrder query = new ProductionOrder();
        query.setCode(code);
        return Optional.of(query)
                .map(productionOrderMapper::selectProductionOrderList)
                .map(List::size)
                .orElse(0) > 0;
    }

    /**
     * 查询生产单
     *
     * @param id 生产单主键
     * @return 生产单
     */
    @Override
    public ProductionOrder selectProductionOrderById(Long id) {
        return productionOrderMapper.selectProductionOrderById(id);
    }

    /**
     * 查询生产单列表
     *
     * @param productionOrder 生产单
     * @return 生产单
     */
    @Override
    public List<ProductionOrder> selectProductionOrderList(ProductionOrder productionOrder) {
        return productionOrderMapper.selectProductionOrderList(productionOrder);
    }

    /**
     * 新增生产单
     *
     * @param productionOrder 生产单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertProductionOrder(ProductionOrder productionOrder) {
        int rows = productionOrderMapper.insertProductionOrder(productionOrder);
        insertProductionProduct(productionOrder);
        return rows;
    }

    @Transactional
    @Override
    public int insertProductionOrderBatch(List<ProductionOrder> productionOrderList) {
        return StreamUtil.of(productionOrderList)
                .mapToInt(this::insertProductionOrder)
                .sum();
    }

    /**
     * 修改生产单
     *
     * @param productionOrder 生产单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionOrder(ProductionOrder productionOrder) {
        productionOrderMapper.deleteProductionProductByProductionOrderId(productionOrder.getId());
        insertProductionProduct(productionOrder);
        productionOrder.setVersion(productionOrder.getVersion() + 1);
        return checkVersion(productionOrderMapper.updateProductionOrder(productionOrder));
    }

    /**
     * 修改生产单 不包含子表数据
     *
     * @param productionOrder 生产单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionOrderOrigin(ProductionOrder productionOrder) {
        productionOrder.setVersion(productionOrder.getVersion() + 1);
        return checkVersion(productionOrderMapper.updateProductionOrder(productionOrder));
    }

    @Transactional
    @Override
    public int updateProductionOrderBatch(List<ProductionOrder> productionOrderList) {
        return StreamUtil.of(productionOrderList)
                .mapToInt(this::updateProductionOrder)
                .sum();
    }

    /**
     * 批量删除生产单 - (逻辑删除)
     *
     * @param ids 需要删除的生产单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionOrderByIds(Long[] ids) {
        return productionOrderMapper.deleteProductionOrderByIds(ids);
    }

    /**
     * 批量删除生产单 - (物理删除)
     *
     * @param ids 需要删除的生产单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionOrderByIdsReal(Long[] ids) {
        Stream.of(ids).forEach(id -> {
            productionOrderMapper.deleteProductionProductByProductionOrderId(id);
        });
        return productionOrderMapper.deleteProductionOrderByIdsReal(ids);
    }

    /**
     * 删除生产单信息 - (逻辑删除)
     *
     * @param id 生产单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionOrderById(Long id) {
        return productionOrderMapper.deleteProductionOrderById(id);
    }

    /**
     * 删除生产单信息 - (物理删除)
     *
     * @param id 生产单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionOrderByIdReal(Long id) {
        productionOrderMapper.deleteProductionProductByProductionOrderId(id);
        return productionOrderMapper.deleteProductionOrderByIdReal(id);
    }

    /**
     * 新增生产单产品信息
     *
     * @param productionOrder 生产单对象
     */
    public void insertProductionProduct(ProductionOrder productionOrder) {
        List<ProductionProduct> productionProductList = productionOrder.getProductionProductList();
        Long id = productionOrder.getId();
        if (StringUtils.isNotNull(productionProductList)) {
            List<ProductionProduct> list = new ArrayList<ProductionProduct>();
            for (ProductionProduct productionProduct : productionProductList) {
                productionProduct.setProductionOrderId(id);
                productionProduct.setCreateBy(productionOrder.getCreateBy());
                productionProduct.setCreateTime(productionOrder.getCreateTime());
                productionProduct.setUpdateBy(productionOrder.getUpdateBy());
                productionProduct.setUpdateTime(productionOrder.getUpdateTime());
                list.add(productionProduct);
            }
            if (!list.isEmpty()) {
                productionOrderMapper.batchProductionProduct(list);
            }
        }
    }
}
