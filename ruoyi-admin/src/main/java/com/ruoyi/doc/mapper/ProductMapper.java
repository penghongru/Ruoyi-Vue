package com.ruoyi.doc.mapper;

import com.ruoyi.business.domain.ProductBusinessQuery;
import com.ruoyi.business.domain.ProductBusinessStatistic;
import com.ruoyi.business.domain.StockQuery;
import com.ruoyi.business.domain.StockSum;
import com.ruoyi.doc.domain.Product;
import com.ruoyi.doc.domain.ProductQuery;

import java.util.List;

/**
 * 商品Mapper接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface ProductMapper {
    /**
     * 查询商品
     *
     * @param id 商品主键
     * @return 商品
     */
    Product selectProductById(Long id);

    /**
     * 查询商品列表
     *
     * @param product 商品
     * @return 商品集合
     */
    List<Product> selectProductList(ProductQuery product);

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
     * @param id 商品主键
     * @return 结果
     */
    int deleteProductById(Long id);

    /**
     * 批量删除商品
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductByIds(Long[] ids);

    List<StockSum> sumProductStock();

    /**
     * 分页查询库存
     *
     * @param query 查询条件
     * @return 库存列表
     */
    List<StockSum> pageProductStock(StockQuery query);

    /**
     * 查询库存总数
     *
     * @param query 查询条件
     * @return 总数
     */
    Long countProductStock(StockQuery query);

    List<ProductBusinessStatistic> statisticBusiness(ProductBusinessQuery query);
}
