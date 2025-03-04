package com.ruoyi.basic.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.basic.mapper.ProductMapper;
import com.ruoyi.basic.domain.Product;
import com.ruoyi.basic.service.IProductService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 商品管理Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
 */
@Service
public class ProductServiceImpl implements IProductService {
    @Resource
    private ProductMapper productMapper;

    /**
     * 查询商品管理
     *
     * @param id 商品管理主键
     * @return 商品管理
     */
    @Override
    public Product selectProductById(Long id) {
        return productMapper.selectProductById(id);
    }

    /**
     * 查询商品管理列表
     *
     * @param product 商品管理
     * @return 商品管理
     */
    @Override
    public List<Product> selectProductList(Product product) {
        return productMapper.selectProductList(product);
    }

    /**
     * 新增商品管理
     *
     * @param product 商品管理
     * @return 结果
     */
    @Override
    public int insertProduct(Product product) {
        return productMapper.insertProduct(product);
    }

    @Transactional
    @Override
    public int insertProductBatch(List<Product> productList) {
        return StreamUtil.of(productList)
                .mapToInt(this::insertProduct)
                .sum();
    }

    /**
     * 修改商品管理
     *
     * @param product 商品管理
     * @return 结果
     */
    @Override
    public int updateProduct(Product product) {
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
     * 批量删除商品管理
     *
     * @param ids 需要删除的商品管理主键
     * @return 结果
     */
    @Override
    public int deleteProductByIds(Long[] ids) {
        return productMapper.deleteProductByIds(ids);
    }

    /**
     * 删除商品管理信息
     *
     * @param id 商品管理主键
     * @return 结果
     */
    @Override
    public int deleteProductById(Long id) {
        return productMapper.deleteProductById(id);
    }
}
