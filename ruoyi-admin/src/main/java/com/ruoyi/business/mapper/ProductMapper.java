package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.Product;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 商品Mapper接口
 *
 * @author hongru
 * @date 2024-03-01
 */
public interface ProductMapper {
    /**
     * 查询商品
     *
     * @param productId 商品主键
     * @return 商品
     */
    Product selectProductByProductId(Long productId);

    List<Product> selectStockProductListByCompanyId(@Param("companyId") long companyId);

    /**
     * 查询商品列表
     *
     * @param product 商品
     * @return 商品集合
     */
    List<Product> selectProductList(Product product);

    /**
     * 新增商品
     *
     * @param product 商品
     * @return 结果
     */
    int insertProduct(Product product);

    /**
     * 修改商品
     *
     * @param product 商品
     * @return 结果
     */
    int updateProduct(Product product);

    /**
     * 删除商品
     *
     * @param productId 商品主键
     * @return 结果
     */
    int deleteProductByProductId(Long productId);

    /**
     * 批量删除商品
     *
     * @param productIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductByProductIds(Long[] productIds);
}
