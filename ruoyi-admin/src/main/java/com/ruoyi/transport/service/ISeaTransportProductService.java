package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.SeaTransportProduct;

/**
 * 海运单商品Service接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface ISeaTransportProductService {
    /**
     * 查询海运单商品
     * 
     * @param id 海运单商品主键
     * @return 海运单商品
     */
    SeaTransportProduct selectSeaTransportProductById(Long id);

    /**
     * 查询海运单商品列表
     * 
     * @param seaTransportProduct 海运单商品
     * @return 海运单商品集合
     */
    List<SeaTransportProduct> selectSeaTransportProductList(SeaTransportProduct seaTransportProduct);

    /**
     * 新增海运单商品
     * 
     * @param seaTransportProduct 海运单商品
     * @return 结果
     */
    int insertSeaTransportProduct(SeaTransportProduct seaTransportProduct);

    /**
     * 批量新增海运单商品
     *
     * @param seaTransportProductList 海运单商品集合
     * @return 结果
     */
    int insertSeaTransportProductBatch(List<SeaTransportProduct> seaTransportProductList);

    /**
     * 修改海运单商品
     * 
     * @param seaTransportProduct 海运单商品
     * @return 结果
     */
    int updateSeaTransportProduct(SeaTransportProduct seaTransportProduct);

    /**
     * 批量修改海运单商品
     * 
     * @param seaTransportProductList 海运单商品集合
     * @return 结果
     */
    int updateSeaTransportProductBatch(List<SeaTransportProduct> seaTransportProductList);

    /**
     * 批量删除海运单商品
     * 
     * @param ids 需要删除的海运单商品主键集合
     * @return 结果
     */
    int deleteSeaTransportProductByIds(Long[] ids);

    /**
     * 删除海运单商品信息
     * 
     * @param id 海运单商品主键
     * @return 结果
     */
    int deleteSeaTransportProductById(Long id);
}
