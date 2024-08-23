package com.ruoyi.doc.service.impl;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.doc.domain.Product;
import com.ruoyi.doc.domain.ProductQuery;
import com.ruoyi.doc.mapper.ProductMapper;
import com.ruoyi.doc.service.IProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * 商品Service业务层处理
 *
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class ProductServiceImpl implements IProductService {
    @Resource
    private ProductMapper productMapper;

    /**
     * 查询商品
     *
     * @param id 商品主键
     * @return 商品
     */
    @Override
    public Product selectProductById(Long id) {
        return productMapper.selectProductById(id);
    }

    /**
     * 查询商品列表
     *
     * @param product 商品
     * @return 商品
     */
    @Override
    public List<Product> selectProductList(ProductQuery product) {
        return productMapper.selectProductList(product);
    }

    /**
     * 新增商品
     *
     * @param product 商品
     * @return 结果
     */
    @Override
    public int insertProduct(Product product) {
        ProductQuery query = new ProductQuery();
        List<Product> products = productMapper.selectProductList(query);
        query.setJan(product.getJan());
        if (StreamUtil.of(products).findAny().isPresent()) {
            throw new ServiceException("当前已存在jan = " + product.getJan() + " 的商品");
        }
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
     * 修改商品
     *
     * @param product 商品
     * @return 结果
     */
    @Override
    public int updateProduct(Product product) {
        ProductQuery query = new ProductQuery();
        List<Product> products = productMapper.selectProductList(query);
        query.setJan(product.getJan());

        if (StreamUtil.of(products).count() == 1 && !Objects.equals(products.get(0).getId(), product.getId())) {
            throw new ServiceException("当前已存在jan = " + product.getJan() + " 的商品");
        } else if (StreamUtil.of(products).count() > 1) {
            throw new ServiceException("当前已存在jan = " + product.getJan() + " 的商品");
        }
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
     * 批量删除商品
     *
     * @param ids 需要删除的商品主键
     * @return 结果
     */
    @Override
    public int deleteProductByIds(Long[] ids) {
        return productMapper.deleteProductByIds(ids);
    }

    /**
     * 删除商品信息
     *
     * @param id 商品主键
     * @return 结果
     */
    @Override
    public int deleteProductById(Long id) {
        return productMapper.deleteProductById(id);
    }
}
