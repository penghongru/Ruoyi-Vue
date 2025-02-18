package com.ruoyi.business.device.service;

import java.util.List;
import com.ruoyi.business.device.domain.BsProductModel;

/**
 * 产品型号Service接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface IBsProductModelService {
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
     * 批量新增产品型号
     *
     * @param bsProductModelList 产品型号集合
     * @return 结果
     */
    int insertBsProductModelBatch(List<BsProductModel> bsProductModelList);

    /**
     * 修改产品型号
     * 
     * @param bsProductModel 产品型号
     * @return 结果
     */
    int updateBsProductModel(BsProductModel bsProductModel);

    /**
     * 批量修改产品型号
     * 
     * @param bsProductModelList 产品型号集合
     * @return 结果
     */
    int updateBsProductModelBatch(List<BsProductModel> bsProductModelList);

    /**
     * 批量删除产品型号
     * 
     * @param ids 需要删除的产品型号主键集合
     * @return 结果
     */
    int deleteBsProductModelByIds(Long[] ids);

    /**
     * 删除产品型号信息
     * 
     * @param id 产品型号主键
     * @return 结果
     */
    int deleteBsProductModelById(Long id);
}
