package com.ruoyi.business.device.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.business.device.domain.BsProductProperty;

/**
 * 产品属性Service接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface IBsProductPropertyService {
    /**
     * 查询产品属性
     * 
     * @param id 产品属性主键
     * @return 产品属性
     */
    BsProductProperty selectBsProductPropertyById(Long id);

    /**
     * 查询产品属性列表
     * 
     * @param bsProductProperty 产品属性
     * @return 产品属性集合
     */
    List<BsProductProperty> selectBsProductPropertyList(BsProductProperty bsProductProperty);

    /**
     * 新增产品属性
     * 
     * @param bsProductProperty 产品属性
     * @return 结果
     */
    int insertBsProductProperty(BsProductProperty bsProductProperty);

    /**
     * 批量新增产品属性
     *
     * @param bsProductPropertyList 产品属性集合
     * @return 结果
     */
    int insertBsProductPropertyBatch(List<BsProductProperty> bsProductPropertyList);

    /**
     * 修改产品属性
     * 
     * @param bsProductProperty 产品属性
     * @return 结果
     */
    int updateBsProductProperty(BsProductProperty bsProductProperty);

    /**
     * 批量修改产品属性
     * 
     * @param bsProductPropertyList 产品属性集合
     * @return 结果
     */
    int updateBsProductPropertyBatch(List<BsProductProperty> bsProductPropertyList);

    /**
     * 批量删除产品属性
     * 
     * @param ids 需要删除的产品属性主键集合
     * @return 结果
     */
    int deleteBsProductPropertyByIds(Long[] ids);

    /**
     * 删除产品属性信息
     * 
     * @param id 产品属性主键
     * @return 结果
     */
    int deleteBsProductPropertyById(Long id);

    BsProductProperty selectBsProductPropertyByCode(Long productId,String code);

    /**
     * 批量查询产品属性配置
     * 
     * @param productId 产品ID
     * @param codes 属性代码列表
     * @return 属性代码 -> 配置对象的映射
     */
    Map<String, BsProductProperty> batchSelectByProductIdAndCodes(Long productId, List<String> codes);
}
