package com.ruoyi.business.device.service;

import java.util.List;
import com.ruoyi.business.device.domain.BsProduct;
import com.ruoyi.business.device.domain.wrapper.ProductWrapper;

/**
 * 产品Service接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface IBsProductService {
    /**
     * 查询产品
     * 
     * @param id 产品主键
     * @return 产品
     */
    ProductWrapper selectBsProductById(Long id);

    /**
     * 查询产品列表
     * 
     * @param bsProduct 产品
     * @return 产品集合
     */
    List<BsProduct> selectBsProductList(BsProduct bsProduct);

    /**
     * 新增产品
     * 
     * @param bsProduct 产品
     * @return 结果
     */
    int insertBsProduct(ProductWrapper bsProduct);

    /**
     * 批量新增产品
     *
     * @param bsProductList 产品集合
     * @return 结果
     */
    int insertBsProductBatch(List<ProductWrapper> bsProductList);

    /**
     * 修改产品
     * 
     * @param bsProduct 产品
     * @return 结果
     */
    int updateBsProduct(ProductWrapper bsProduct);

    /**
     * 批量修改产品
     * 
     * @param bsProductList 产品集合
     * @return 结果
     */
    int updateBsProductBatch(List<ProductWrapper> bsProductList);

    /**
     * 批量删除产品
     * 
     * @param ids 需要删除的产品主键集合
     * @return 结果
     */
    int deleteBsProductByIds(Long[] ids);

    /**
     * 删除产品信息
     * 
     * @param id 产品主键
     * @return 结果
     */
    int deleteBsProductById(Long id);
}
