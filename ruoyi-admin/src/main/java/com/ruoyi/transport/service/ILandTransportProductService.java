package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.LandTransportProduct;

/**
 * 陆运单商品Service接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface ILandTransportProductService {
    /**
     * 查询陆运单商品
     * 
     * @param id 陆运单商品主键
     * @return 陆运单商品
     */
    LandTransportProduct selectLandTransportProductById(Long id);

    /**
     * 查询陆运单商品列表
     * 
     * @param landTransportProduct 陆运单商品
     * @return 陆运单商品集合
     */
    List<LandTransportProduct> selectLandTransportProductList(LandTransportProduct landTransportProduct);

    /**
     * 新增陆运单商品
     * 
     * @param landTransportProduct 陆运单商品
     * @return 结果
     */
    int insertLandTransportProduct(LandTransportProduct landTransportProduct);

    /**
     * 批量新增陆运单商品
     *
     * @param landTransportProductList 陆运单商品集合
     * @return 结果
     */
    int insertLandTransportProductBatch(List<LandTransportProduct> landTransportProductList);

    /**
     * 修改陆运单商品
     * 
     * @param landTransportProduct 陆运单商品
     * @return 结果
     */
    int updateLandTransportProduct(LandTransportProduct landTransportProduct);

    /**
     * 批量修改陆运单商品
     * 
     * @param landTransportProductList 陆运单商品集合
     * @return 结果
     */
    int updateLandTransportProductBatch(List<LandTransportProduct> landTransportProductList);

    /**
     * 批量删除陆运单商品
     * 
     * @param ids 需要删除的陆运单商品主键集合
     * @return 结果
     */
    int deleteLandTransportProductByIds(Long[] ids);

    /**
     * 删除陆运单商品信息
     * 
     * @param id 陆运单商品主键
     * @return 结果
     */
    int deleteLandTransportProductById(Long id);
}
