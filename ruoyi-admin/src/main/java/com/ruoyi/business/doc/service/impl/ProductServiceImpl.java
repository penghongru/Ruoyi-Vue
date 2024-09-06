package com.ruoyi.business.doc.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.doc.domain.ProductSpec;
import com.ruoyi.business.doc.mapper.ProductMapper;
import com.ruoyi.business.doc.domain.Product;
import com.ruoyi.business.doc.service.IProductService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 产品Service业务层处理
 *
 * @author hongru
 * @date 2024-09-06
 */
@Service
public class ProductServiceImpl implements IProductService {
    @Resource
    private ProductMapper productMapper;

    /**
     * 查询产品
     *
     * @param id 产品主键
     * @return 产品
     */
    @Override
    public Product selectProductById(Long id) {
        return productMapper.selectProductById(id);
    }

    /**
     * 查询产品列表
     *
     * @param product 产品
     * @return 产品
     */
    @Override
    public List<Product> selectProductList(Product product) {
        return productMapper.selectProductList(product);
    }

    /**
     * 新增产品
     *
     * @param product 产品
     * @return 结果
     */
    @Transactional
    @Override
    public int insertProduct(Product product) {
        int rows = productMapper.insertProduct(product);
        insertProductSpec(product);
        return rows;
    }

    @Transactional
    @Override
    public int insertProductBatch(List<Product> productList) {
        return StreamUtil.of(productList)
                .mapToInt(this::insertProduct)
                .sum();
    }

    /**
     * 修改产品
     *
     * @param product 产品
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProduct(Product product) {
        productMapper.deleteProductSpecByProductId(product.getId());
        insertProductSpec(product);
        return productMapper.updateProduct(product);
    }

    @Transactional
    @Override
    public int updateProductBatch(List<Product> productList) {
        return StreamUtil.of(productList)
                .mapToInt(this::updateProduct)
                .sum();
    }

    /**
     * 批量删除产品
     *
     * @param ids 需要删除的产品主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductByIds(Long[] ids) {
        productMapper.deleteProductSpecByProductIds(ids);
        return productMapper.deleteProductByIds(ids);
    }

    /**
     * 删除产品信息
     *
     * @param id 产品主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductById(Long id) {
        productMapper.deleteProductSpecByProductId(id);
        return productMapper.deleteProductById(id);
    }

    /**
     * 新增产品规格信息
     *
     * @param product 产品对象
     */
    public void insertProductSpec(Product product) {
        List<ProductSpec> productSpecList = product.getProductSpecList();
        Long id = product.getId();
        if (StringUtils.isNotNull(productSpecList)) {
            List<ProductSpec> list = new ArrayList<ProductSpec>();
            for (ProductSpec productSpec : productSpecList) {
                productSpec.setProductId(id);
                productSpec.setCreateBy(product.getCreateBy());
                productSpec.setCreateTime(product.getCreateTime());
                productSpec.setUpdateBy(product.getUpdateBy());
                productSpec.setUpdateTime(product.getUpdateTime());
                list.add(productSpec);
            }
            if (!list.isEmpty()) {
                productMapper.batchProductSpec(list);
            }
        }
    }
}
