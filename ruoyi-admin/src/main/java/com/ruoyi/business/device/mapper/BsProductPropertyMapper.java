package com.ruoyi.business.device.mapper;

import java.util.List;
import com.ruoyi.business.device.domain.BsProductProperty;
import org.apache.ibatis.annotations.Param;

/**
 * 产品属性Mapper接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface BsProductPropertyMapper {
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
     * 修改产品属性
     * 
     * @param bsProductProperty 产品属性
     * @return 结果
     */
    int updateBsProductProperty(BsProductProperty bsProductProperty);

    /**
     * 删除产品属性
     * 
     * @param id 产品属性主键
     * @return 结果
     */
    int deleteBsProductPropertyById(Long id);

    /**
     * 批量删除产品属性
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsProductPropertyByIds(Long[] ids);

    int deletePropertyByProductId(@Param("productId") Long productId);

    BsProductProperty selectBsProductPropertyByNo(@Param("productId") Long productId, @Param("code") String code);
}
