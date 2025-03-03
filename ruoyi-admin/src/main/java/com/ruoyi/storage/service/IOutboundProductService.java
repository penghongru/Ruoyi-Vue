package com.ruoyi.storage.service;

import java.util.List;
import com.ruoyi.storage.domain.OutboundProduct;

/**
 * 出库商品Service接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface IOutboundProductService {
    /**
     * 查询出库商品
     * 
     * @param id 出库商品主键
     * @return 出库商品
     */
    OutboundProduct selectOutboundProductById(Long id);

    /**
     * 查询出库商品列表
     * 
     * @param outboundProduct 出库商品
     * @return 出库商品集合
     */
    List<OutboundProduct> selectOutboundProductList(OutboundProduct outboundProduct);

    /**
     * 新增出库商品
     * 
     * @param outboundProduct 出库商品
     * @return 结果
     */
    int insertOutboundProduct(OutboundProduct outboundProduct);

    /**
     * 批量新增出库商品
     *
     * @param outboundProductList 出库商品集合
     * @return 结果
     */
    int insertOutboundProductBatch(List<OutboundProduct> outboundProductList);

    /**
     * 修改出库商品
     * 
     * @param outboundProduct 出库商品
     * @return 结果
     */
    int updateOutboundProduct(OutboundProduct outboundProduct);

    /**
     * 批量修改出库商品
     * 
     * @param outboundProductList 出库商品集合
     * @return 结果
     */
    int updateOutboundProductBatch(List<OutboundProduct> outboundProductList);

    /**
     * 批量删除出库商品
     * 
     * @param ids 需要删除的出库商品主键集合
     * @return 结果
     */
    int deleteOutboundProductByIds(Long[] ids);

    /**
     * 删除出库商品信息
     * 
     * @param id 出库商品主键
     * @return 结果
     */
    int deleteOutboundProductById(Long id);
}
