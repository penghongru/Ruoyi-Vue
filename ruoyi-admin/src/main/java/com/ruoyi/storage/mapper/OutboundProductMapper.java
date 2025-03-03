package com.ruoyi.storage.mapper;

import java.util.List;
import com.ruoyi.storage.domain.OutboundProduct;

/**
 * 出库商品Mapper接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface OutboundProductMapper {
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
     * 修改出库商品
     * 
     * @param outboundProduct 出库商品
     * @return 结果
     */
    int updateOutboundProduct(OutboundProduct outboundProduct);

    /**
     * 删除出库商品
     * 
     * @param id 出库商品主键
     * @return 结果
     */
    int deleteOutboundProductById(Long id);

    /**
     * 批量删除出库商品
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteOutboundProductByIds(Long[] ids);
}
