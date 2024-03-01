package com.ruoyi.business.service;

import com.ruoyi.business.domain.SaleArea;

import java.util.List;

/**
 * 销售区域Service接口
 * 
 * @author hongru
 * @date 2024-03-01
 */
public interface ISaleAreaService {
    /**
     * 查询销售区域
     * 
     * @param saleAreaId 销售区域主键
     * @return 销售区域
     */
    SaleArea selectSaleAreaBySaleAreaId(Long saleAreaId);

    /**
     * 查询销售区域列表
     * 
     * @param saleArea 销售区域
     * @return 销售区域集合
     */
    List<SaleArea> selectSaleAreaList(SaleArea saleArea);

    /**
     * 新增销售区域
     * 
     * @param saleArea 销售区域
     * @return 结果
     */
    int insertSaleArea(SaleArea saleArea);

    /**
     * 批量新增销售区域
     *
     * @param saleAreaList 销售区域集合
     * @return 结果
     */
    int insertSaleAreaBatch(List<SaleArea> saleAreaList);

    /**
     * 修改销售区域
     * 
     * @param saleArea 销售区域
     * @return 结果
     */
    int updateSaleArea(SaleArea saleArea);

    /**
     * 批量修改销售区域
     * 
     * @param saleAreaList 销售区域集合
     * @return 结果
     */
    int updateSaleAreaBatch(List<SaleArea> saleAreaList);

    /**
     * 批量删除销售区域
     * 
     * @param saleAreaIds 需要删除的销售区域主键集合
     * @return 结果
     */
    int deleteSaleAreaBySaleAreaIds(Long[] saleAreaIds);

    /**
     * 删除销售区域信息
     * 
     * @param saleAreaId 销售区域主键
     * @return 结果
     */
    int deleteSaleAreaBySaleAreaId(Long saleAreaId);
}
