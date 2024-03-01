package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.SaleArea;
import com.ruoyi.business.mapper.SaleAreaMapper;
import com.ruoyi.business.service.ISaleAreaService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 销售区域Service业务层处理
 * 
 * @author hongru
 * @date 2024-03-01
 */
@Service
public class SaleAreaServiceImpl implements ISaleAreaService {
    @Resource
    private SaleAreaMapper saleAreaMapper;

    /**
     * 查询销售区域
     * 
     * @param saleAreaId 销售区域主键
     * @return 销售区域
     */
    @Override
    public SaleArea selectSaleAreaBySaleAreaId(Long saleAreaId) {
        return saleAreaMapper.selectSaleAreaBySaleAreaId(saleAreaId);
    }

    /**
     * 查询销售区域列表
     * 
     * @param saleArea 销售区域
     * @return 销售区域
     */
    @Override
    public List<SaleArea> selectSaleAreaList(SaleArea saleArea) {
        return saleAreaMapper.selectSaleAreaList(saleArea);
    }

    /**
     * 新增销售区域
     * 
     * @param saleArea 销售区域
     * @return 结果
     */
    @Override
    public int insertSaleArea(SaleArea saleArea) {
        return saleAreaMapper.insertSaleArea(saleArea);
    }

    @Transactional
    @Override
    public int insertSaleAreaBatch(List<SaleArea> saleAreaList) {
        return StreamUtil.of(saleAreaList)
                .mapToInt(this::insertSaleArea)
                .sum();
    }

    /**
     * 修改销售区域
     * 
     * @param saleArea 销售区域
     * @return 结果
     */
    @Override
    public int updateSaleArea(SaleArea saleArea) {
        return saleAreaMapper.updateSaleArea(saleArea);
    }

    @Transactional
    @Override
    public int updateSaleAreaBatch(List<SaleArea> saleAreaList) {
        return StreamUtil.of(saleAreaList)
                .mapToInt(this::updateSaleArea)
                .sum();
    }

    /**
     * 批量删除销售区域
     * 
     * @param saleAreaIds 需要删除的销售区域主键
     * @return 结果
     */
    @Override
    public int deleteSaleAreaBySaleAreaIds(Long[] saleAreaIds) {
        return saleAreaMapper.deleteSaleAreaBySaleAreaIds(saleAreaIds);
    }

    /**
     * 删除销售区域信息
     * 
     * @param saleAreaId 销售区域主键
     * @return 结果
     */
    @Override
    public int deleteSaleAreaBySaleAreaId(Long saleAreaId) {
        return saleAreaMapper.deleteSaleAreaBySaleAreaId(saleAreaId);
    }
}
