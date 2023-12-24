package com.ruoyi.basic.mapper;

import com.ruoyi.basic.domain.Product;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 商品Mapper接口
 * 
 * @author hongru
 * @date 2023-12-11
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
     List<Product> selectProductList(Product product);

    /**
     * 查询商品列表
     *
     * @param Long[] ids
     * @return 商品集合
     */
     List<Product> selectProductListByIds(Long[] ids);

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

    Long selectProductByName(@Param("name") String name);
}
