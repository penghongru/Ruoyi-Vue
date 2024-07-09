package com.ruoyi.doc.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.doc.mapper.ProductTypeMapper;
import com.ruoyi.doc.domain.ProductType;
import com.ruoyi.doc.service.IProductTypeService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 商品类别Service业务层处理
 *
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class ProductTypeServiceImpl implements IProductTypeService {
    @Resource
    private ProductTypeMapper productTypeMapper;

    /**
     * 查询商品类别
     *
     * @param id 商品类别主键
     * @return 商品类别
     */
    @Override
    public ProductType selectProductTypeById(Long id) {
        return productTypeMapper.selectProductTypeById(id);
    }

    /**
     * 查询商品类别列表
     *
     * @param productType 商品类别
     * @return 商品类别
     */
    @Override
    public List<ProductType> selectProductTypeList(ProductType productType) {
        return productTypeMapper.selectProductTypeList(productType);
    }

    /**
     * 新增商品类别
     *
     * @param productType 商品类别
     * @return 结果
     */
    @Override
    public int insertProductType(ProductType productType) {
        return productTypeMapper.insertProductType(productType);
    }

    @Transactional
    @Override
    public int insertProductTypeBatch(List<ProductType> productTypeList) {
        return StreamUtil.of(productTypeList)
                .mapToInt(this::insertProductType)
                .sum();
    }

    /**
     * 修改商品类别
     *
     * @param productType 商品类别
     * @return 结果
     */
    @Override
    public int updateProductType(ProductType productType) {
        return productTypeMapper.updateProductType(productType);
    }

    @Transactional
    @Override
    public int updateProductTypeBatch(List<ProductType> productTypeList) {
        return StreamUtil.of(productTypeList)
                .mapToInt(this::updateProductType)
                .sum();
    }

    /**
     * 批量删除商品类别
     *
     * @param ids 需要删除的商品类别主键
     * @return 结果
     */
    @Override
    public int deleteProductTypeByIds(Long[] ids) {
        return productTypeMapper.deleteProductTypeByIds(ids);
    }

    /**
     * 删除商品类别信息
     *
     * @param id 商品类别主键
     * @return 结果
     */
    @Override
    public int deleteProductTypeById(Long id) {
        return productTypeMapper.deleteProductTypeById(id);
    }
}
