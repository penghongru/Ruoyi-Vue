package com.ruoyi.business.device.service;

import java.util.List;
import com.ruoyi.business.device.domain.BsProductFit;

/**
 * 产品配件Service接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface IBsProductFitService {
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
     * 批量新增产品配件
     *
     * @param bsProductFitList 产品配件集合
     * @return 结果
     */
    int insertBsProductFitBatch(List<BsProductFit> bsProductFitList);

    /**
     * 修改产品配件
     * 
     * @param bsProductFit 产品配件
     * @return 结果
     */
    int updateBsProductFit(BsProductFit bsProductFit);

    /**
     * 批量修改产品配件
     * 
     * @param bsProductFitList 产品配件集合
     * @return 结果
     */
    int updateBsProductFitBatch(List<BsProductFit> bsProductFitList);

    /**
     * 批量删除产品配件
     * 
     * @param ids 需要删除的产品配件主键集合
     * @return 结果
     */
    int deleteBsProductFitByIds(Long[] ids);

    /**
     * 删除产品配件信息
     * 
     * @param id 产品配件主键
     * @return 结果
     */
    int deleteBsProductFitById(Long id);

    List<BsProductFit> selectBsProductFitListByDeviceId(Long deviceId);
}
