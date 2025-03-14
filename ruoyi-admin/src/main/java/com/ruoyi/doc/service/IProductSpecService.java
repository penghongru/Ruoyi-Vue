package com.ruoyi.doc.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.doc.domain.ProductSpec;
import com.ruoyi.doc.domain.wrapper.ProductSpecWrapper;

/**
 * 产品规格管理Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
public interface IProductSpecService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取产品规格管理包装数据
     *
     * @return
     */
    ProductSpecWrapper wrapper(ProductSpec productSpec);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(ProductSpecWrapper wrapper, ServiceFunction<ProductSpecWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询产品规格管理
     *
     * @param id 产品规格管理主键
     * @return 产品规格管理
     */
    ProductSpecWrapper selectProductSpecById(Long id);

    /**
     * 查询产品规格管理列表
     *
     * @param productSpec 产品规格管理
     * @return 产品规格管理集合
     */
    List<ProductSpec> selectProductSpecList(ProductSpec productSpec);

    /**
     * 新增产品规格管理
     *
     * @param productSpec 产品规格管理
     * @return 结果
     */
    int insertProductSpec(ProductSpecWrapper productSpec);

    /**
     * 批量新增产品规格管理
     *
     * @param productSpecList 产品规格管理集合
     * @return 结果
     */
    int insertProductSpecBatch(List<ProductSpecWrapper> productSpecList);

    /**
     * 修改产品规格管理
     *
     * @param productSpec 产品规格管理
     * @return 结果
     */
    int updateProductSpec(ProductSpecWrapper productSpec);

    /**
     * 修改产品规格管理 不包含子表数据
     *
     * @param productSpec 产品规格管理
     * @return 结果
     */
    int updateProductSpecOrigin(ProductSpecWrapper productSpec);

    /**
     * 批量修改产品规格管理
     *
     * @param productSpecList 产品规格管理集合
     * @return 结果
     */
    int updateProductSpecBatch(List<ProductSpecWrapper> productSpecList);

    /**
     * 批量删除产品规格管理 - (逻辑删除)
     *
     * @param ids 需要删除的产品规格管理主键集合
     * @return 结果
     */
    int deleteProductSpecByIds(Long[] ids);

    /**
     * 批量删除产品规格管理 - (物理删除)
     *
     * @param ids 需要删除的产品规格管理主键集合
     * @return 结果
     */
    int deleteProductSpecByIdsReal(Long[] ids);

    /**
     * 删除产品规格管理信息 - (逻辑删除)
     *
     * @param id 产品规格管理主键
     * @return 结果
     */
    int deleteProductSpecById(Long id);

    /**
     * 删除产品规格管理信息 - (物理删除)
     *
     * @param id 产品规格管理主键
     * @return 结果
     */
    int deleteProductSpecByIdReal(Long id);
}
