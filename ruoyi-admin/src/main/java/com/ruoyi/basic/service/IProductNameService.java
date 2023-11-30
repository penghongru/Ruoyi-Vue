package com.ruoyi.basic.service;

import java.util.List;
import com.ruoyi.basic.domain.ProductName;

/**
 * 品名Service接口
 * 
 * @author hongru
 * @date 2023-11-30
 */
public interface IProductNameService {
    /**
     * 查询品名
     * 
     * @param id 品名主键
     * @return 品名
     */
     ProductName selectProductNameById(Long id);

    /**
     * 查询品名列表
     * 
     * @param productName 品名
     * @return 品名集合
     */
     List<ProductName> selectProductNameList(ProductName productName);

    /**
     * 新增品名
     * 
     * @param productName 品名
     * @return 结果
     */
     int insertProductName(ProductName productName);

    /**
     * 修改品名
     * 
     * @param productName 品名
     * @return 结果
     */
     int updateProductName(ProductName productName);

    /**
     * 批量删除品名
     * 
     * @param ids 需要删除的品名主键集合
     * @return 结果
     */
     int deleteProductNameByIds(Long[] ids);

    /**
     * 删除品名信息
     * 
     * @param id 品名主键
     * @return 结果
     */
     int deleteProductNameById(Long id);
}
