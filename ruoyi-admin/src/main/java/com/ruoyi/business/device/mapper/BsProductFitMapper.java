package com.ruoyi.business.device.mapper;

import java.util.List;
import com.ruoyi.business.device.domain.BsProductFit;
import org.apache.ibatis.annotations.Param;

/**
 * 产品配件Mapper接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface BsProductFitMapper {
    /**
     * 查询产品配件
     * 
     * @param id 产品配件主键
     * @return 产品配件
     */
    BsProductFit selectBsProductFitById(Long id);

    /**
     * 查询产品配件列表
     * 
     * @param bsProductFit 产品配件
     * @return 产品配件集合
     */
    List<BsProductFit> selectBsProductFitList(BsProductFit bsProductFit);

    /**
     * 新增产品配件
     * 
     * @param bsProductFit 产品配件
     * @return 结果
     */
    int insertBsProductFit(BsProductFit bsProductFit);

    /**
     * 修改产品配件
     * 
     * @param bsProductFit 产品配件
     * @return 结果
     */
    int updateBsProductFit(BsProductFit bsProductFit);

    /**
     * 删除产品配件
     * 
     * @param id 产品配件主键
     * @return 结果
     */
    int deleteBsProductFitById(Long id);

    /**
     * 批量删除产品配件
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsProductFitByIds(Long[] ids);

    int deleteFitByProductId(@Param("productId") Long productId);

    List<BsProductFit> selectBsProductFitListByDeviceId(Long deviceId);
}
