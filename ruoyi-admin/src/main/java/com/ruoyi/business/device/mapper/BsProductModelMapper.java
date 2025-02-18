package com.ruoyi.business.device.mapper;

import java.util.List;
import com.ruoyi.business.device.domain.BsProductModel;
import org.apache.ibatis.annotations.Param;

/**
 * 产品型号Mapper接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface BsProductModelMapper {
    /**
     * 查询产品型号
     * 
     * @param id 产品型号主键
     * @return 产品型号
     */
    BsProductModel selectBsProductModelById(Long id);

    /**
     * 查询产品型号列表
     * 
     * @param bsProductModel 产品型号
     * @return 产品型号集合
     */
    List<BsProductModel> selectBsProductModelList(BsProductModel bsProductModel);

    /**
     * 新增产品型号
     * 
     * @param bsProductModel 产品型号
     * @return 结果
     */
    int insertBsProductModel(BsProductModel bsProductModel);

    /**
     * 修改产品型号
     * 
     * @param bsProductModel 产品型号
     * @return 结果
     */
    int updateBsProductModel(BsProductModel bsProductModel);

    /**
     * 删除产品型号
     * 
     * @param id 产品型号主键
     * @return 结果
     */
    int deleteBsProductModelById(Long id);

    /**
     * 批量删除产品型号
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsProductModelByIds(Long[] ids);

    int deleteModelByProductId(@Param("productId") Long productId);
}
