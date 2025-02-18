package com.ruoyi.business.device.mapper;

import java.util.List;
import com.ruoyi.business.device.domain.BsProduct;

/**
 * 产品Mapper接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface BsProductMapper {
    /**
     * 查询产品
     * 
     * @param id 产品主键
     * @return 产品
     */
    BsProduct selectBsProductById(Long id);

    /**
     * 查询产品列表
     * 
     * @param bsProduct 产品
     * @return 产品集合
     */
    List<BsProduct> selectBsProductList(BsProduct bsProduct);

    /**
     * 新增产品
     * 
     * @param bsProduct 产品
     * @return 结果
     */
    int insertBsProduct(BsProduct bsProduct);

    /**
     * 修改产品
     * 
     * @param bsProduct 产品
     * @return 结果
     */
    int updateBsProduct(BsProduct bsProduct);

    /**
     * 删除产品
     * 
     * @param id 产品主键
     * @return 结果
     */
    int deleteBsProductById(Long id);

    /**
     * 批量删除产品
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsProductByIds(Long[] ids);
}
