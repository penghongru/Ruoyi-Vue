package com.ruoyi.storage.service;

import java.util.List;
import com.ruoyi.storage.domain.OutboundOrderProduct;

/**
 * 出库商品Service接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface IOutboundOrderProductService {
    /**
     * 查询出库商品
     * 
     * @param id 出库商品主键
     * @return 出库商品
     */
    OutboundOrderProduct selectOutboundOrderProductById(Long id);

    /**
     * 查询出库商品列表
     * 
     * @param outboundOrderProduct 出库商品
     * @return 出库商品集合
     */
    List<OutboundOrderProduct> selectOutboundOrderProductList(OutboundOrderProduct outboundOrderProduct);

    /**
     * 新增出库商品
     * 
     * @param outboundOrderProduct 出库商品
     * @return 结果
     */
    int insertOutboundOrderProduct(OutboundOrderProduct outboundOrderProduct);

    /**
     * 批量新增出库商品
     *
     * @param outboundOrderProductList 出库商品集合
     * @return 结果
     */
    int insertOutboundOrderProductBatch(List<OutboundOrderProduct> outboundOrderProductList);

    /**
     * 修改出库商品
     * 
     * @param outboundOrderProduct 出库商品
     * @return 结果
     */
    int updateOutboundOrderProduct(OutboundOrderProduct outboundOrderProduct);

    /**
     * 批量修改出库商品
     * 
     * @param outboundOrderProductList 出库商品集合
     * @return 结果
     */
    int updateOutboundOrderProductBatch(List<OutboundOrderProduct> outboundOrderProductList);

    /**
     * 批量删除出库商品
     * 
     * @param ids 需要删除的出库商品主键集合
     * @return 结果
     */
    int deleteOutboundOrderProductByIds(Long[] ids);

    /**
     * 删除出库商品信息
     * 
     * @param id 出库商品主键
     * @return 结果
     */
    int deleteOutboundOrderProductById(Long id);
}
