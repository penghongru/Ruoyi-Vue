package com.ruoyi.doc.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.doc.mapper.ProductCategoryMapper;
import com.ruoyi.doc.domain.ProductCategory;
import com.ruoyi.doc.service.IProductCategoryService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 商品分类Service业务层处理
 *
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class ProductCategoryServiceImpl implements IProductCategoryService {
    @Resource
    private ProductCategoryMapper productCategoryMapper;

    /**
     * 查询商品分类
     *
     * @param id 商品分类主键
     * @return 商品分类
     */
    @Override
    public ProductCategory selectProductCategoryById(Long id) {
        return productCategoryMapper.selectProductCategoryById(id);
    }

    /**
     * 查询商品分类列表
     *
     * @param productCategory 商品分类
     * @return 商品分类
     */
    @Override
    public List<ProductCategory> selectProductCategoryList(ProductCategory productCategory) {
        return productCategoryMapper.selectProductCategoryList(productCategory);
    }

    /**
     * 新增商品分类
     *
     * @param productCategory 商品分类
     * @return 结果
     */
    @Override
    public int insertProductCategory(ProductCategory productCategory) {
        return productCategoryMapper.insertProductCategory(productCategory);
    }

    @Transactional
    @Override
    public int insertProductCategoryBatch(List<ProductCategory> productCategoryList) {
        return StreamUtil.of(productCategoryList)
                .mapToInt(this::insertProductCategory)
                .sum();
    }

    /**
     * 修改商品分类
     *
     * @param productCategory 商品分类
     * @return 结果
     */
    @Override
    public int updateProductCategory(ProductCategory productCategory) {
        return productCategoryMapper.updateProductCategory(productCategory);
    }

    @Transactional
    @Override
    public int updateProductCategoryBatch(List<ProductCategory> productCategoryList) {
        return StreamUtil.of(productCategoryList)
                .mapToInt(this::updateProductCategory)
                .sum();
    }

    /**
     * 批量删除商品分类
     *
     * @param ids 需要删除的商品分类主键
     * @return 结果
     */
    @Override
    public int deleteProductCategoryByIds(Long[] ids) {
        return productCategoryMapper.deleteProductCategoryByIds(ids);
    }

    /**
     * 删除商品分类信息
     *
     * @param id 商品分类主键
     * @return 结果
     */
    @Override
    public int deleteProductCategoryById(Long id) {
        return productCategoryMapper.deleteProductCategoryById(id);
    }
}
