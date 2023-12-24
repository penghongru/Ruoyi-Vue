package com.ruoyi.basic.service.impl;

import com.ruoyi.basic.domain.Product;
import com.ruoyi.basic.mapper.ProductMapper;
import com.ruoyi.basic.service.IProductService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 商品Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-11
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
    public List<Product> selectProductList(Product product) {
        return productMapper.selectProductList(product);
    }


    /**
     * 查询商品列表
     *
     * @param  ids
     * @return 商品集合
     */
    @Override
    public List<Product> selectProductListByIds(Long[] ids){
        return productMapper.selectProductListByIds(ids);
    }

    /**
     * 新增商品
     * 
     * @param product 商品
     * @return 结果
     */
    @Override
    public Product insertProduct(Product product) {
        product.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        product.setCreateTime(DateUtils.getNowDate());
        product.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        product.setUpdateTime(DateUtils.getNowDate());
        productMapper.insertProduct(product);
        return product;
    }

    /**
     * 修改商品
     * 
     * @param product 商品
     * @return 结果
     */
    @Override
    public Product updateProduct(Product product) {
        product.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        product.setUpdateTime(DateUtils.getNowDate());
        productMapper.updateProduct(product);
        return product;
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

    @Override
    public Long selectProductByName(String name) {
        return productMapper.selectProductByName(name);
    }
}
