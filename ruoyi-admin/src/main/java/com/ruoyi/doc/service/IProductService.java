package com.ruoyi.doc.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.doc.domain.Product;
import com.ruoyi.doc.domain.wrapper.ProductWrapper;

/**
 * 产品管理Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
public interface IProductService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取产品管理包装数据
     *
     * @return
     */
    ProductWrapper wrapper(Product product);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(ProductWrapper wrapper, ServiceFunction<ProductWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询产品管理
     *
     * @param id 产品管理主键
     * @return 产品管理
     */
    ProductWrapper selectProductById(Long id);

    /**
     * 查询产品管理列表
     *
     * @param product 产品管理
     * @return 产品管理集合
     */
    List<Product> selectProductList(Product product);

    /**
     * 新增产品管理
     *
     * @param product 产品管理
     * @return 结果
     */
    int insertProduct(ProductWrapper product);

    /**
     * 批量新增产品管理
     *
     * @param productList 产品管理集合
     * @return 结果
     */
    int insertProductBatch(List<ProductWrapper> productList);

    /**
     * 修改产品管理
     *
     * @param product 产品管理
     * @return 结果
     */
    int updateProduct(ProductWrapper product);

    /**
     * 修改产品管理 不包含子表数据
     *
     * @param product 产品管理
     * @return 结果
     */
    int updateProductOrigin(ProductWrapper product);

    /**
     * 批量修改产品管理
     *
     * @param productList 产品管理集合
     * @return 结果
     */
    int updateProductBatch(List<ProductWrapper> productList);

    /**
     * 批量删除产品管理 - (逻辑删除)
     *
     * @param ids 需要删除的产品管理主键集合
     * @return 结果
     */
    int deleteProductByIds(Long[] ids);

    /**
     * 批量删除产品管理 - (物理删除)
     *
     * @param ids 需要删除的产品管理主键集合
     * @return 结果
     */
    int deleteProductByIdsReal(Long[] ids);

    /**
     * 删除产品管理信息 - (逻辑删除)
     *
     * @param id 产品管理主键
     * @return 结果
     */
    int deleteProductById(Long id);

    /**
     * 删除产品管理信息 - (物理删除)
     *
     * @param id 产品管理主键
     * @return 结果
     */
    int deleteProductByIdReal(Long id);
}
