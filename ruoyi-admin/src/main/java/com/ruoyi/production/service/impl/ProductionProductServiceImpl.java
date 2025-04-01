package com.ruoyi.production.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.production.mapper.ProductionProductMapper;
import com.ruoyi.production.domain.ProductionProduct;
import com.ruoyi.production.domain.wrapper.ProductionProductWrapper;
import com.ruoyi.production.service.IProductionProductService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 生产单产品Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Service
public class ProductionProductServiceImpl extends BaseService<ProductionProductWrapper> implements IProductionProductService {
    @Resource
    private ProductionProductMapper productionProductMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        ProductionProduct query = new ProductionProduct();
        query.setCode(code);
        return Optional.of(query)
                .map(productionProductMapper::selectProductionProductList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public ProductionProductWrapper wrapper(ProductionProduct productionProduct) {
        ProductionProductWrapper wrapper = new ProductionProductWrapper(productionProduct);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(ProductionProductWrapper wrapper, ServiceFunction<ProductionProductWrapper> function) {
        int result = function.apply(wrapper);
        // todo 保存子表数据
        return result;
    }

    @Override
    @Transactional
    public void deleteRel(Long id) {
        // todo 删除子表数据
    }

    /**
     * 查询生产单产品
     *
     * @param id 生产单产品主键
     * @return 生产单产品
     */
    @Override
    public ProductionProductWrapper selectProductionProductById(Long id) {
        return this.wrapper(productionProductMapper.selectProductionProductById(id));
    }

    /**
     * 查询生产单产品列表
     *
     * @param productionProduct 生产单产品
     * @return 生产单产品
     */
    @Override
    public List<ProductionProduct> selectProductionProductList(ProductionProduct productionProduct) {
        return productionProductMapper.selectProductionProductList(productionProduct);
    }

    /**
     * 新增生产单产品
     *
     * @param productionProduct 生产单产品
     * @return 结果
     */
    @Transactional
    @Override
    public int insertProductionProduct(ProductionProductWrapper productionProduct) {
        productionProduct.setTenantId(getTenantId());
        return this.addRel(productionProduct, productionProductMapper::insertProductionProduct);
    }

    @Transactional
    @Override
    public int insertProductionProductBatch(List<ProductionProductWrapper> productionProductList) {
        return StreamUtil.of(productionProductList)
                .mapToInt(this::insertProductionProduct)
                .sum();
    }

    /**
     * 修改生产单产品
     *
     * @param productionProduct 生产单产品
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionProduct(ProductionProductWrapper productionProduct) {
        this.deleteRel(productionProduct.getId());
        productionProduct.setVersion(productionProduct.getVersion() + 1);
        return checkVersion(this.addRel(productionProduct, productionProductMapper::updateProductionProduct));
    }

    /**
     * 修改生产单产品 不包含子表数据
     *
     * @param productionProduct 生产单产品
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionProductOrigin(ProductionProductWrapper productionProduct) {
        productionProduct.setVersion(productionProduct.getVersion() + 1);
        return checkVersion(productionProductMapper.updateProductionProduct(productionProduct));
    }

    @Transactional
    @Override
    public int updateProductionProductBatch(List<ProductionProductWrapper> productionProductList) {
        return StreamUtil.of(productionProductList)
                .mapToInt(this::updateProductionProduct)
                .sum();
    }

    /**
     * 批量删除生产单产品 - (逻辑删除)
     *
     * @param ids 需要删除的生产单产品主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionProductByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return productionProductMapper.deleteProductionProductByIds(ids);
    }

    /**
     * 批量删除生产单产品 - (物理删除)
     *
     * @param ids 需要删除的生产单产品主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionProductByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return productionProductMapper.deleteProductionProductByIdsReal(ids);
    }

    /**
     * 删除生产单产品信息 - (逻辑删除)
     *
     * @param id 生产单产品主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionProductById(Long id) {
        this.deleteRel(id);
        return productionProductMapper.deleteProductionProductById(id);
    }

    /**
     * 删除生产单产品信息 - (物理删除)
     *
     * @param id 生产单产品主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionProductByIdReal(Long id) {
        this.deleteRel(id);
        return productionProductMapper.deleteProductionProductByIdReal(id);
    }
}
