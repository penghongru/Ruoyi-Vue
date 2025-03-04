package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.ShipCompany;

/**
 * 海运公司Service接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface IShipCompanyService {
    /**
     * 查询海运公司
     * 
     * @param id 海运公司主键
     * @return 海运公司
     */
    ShipCompany selectShipCompanyById(Long id);

    /**
     * 查询海运公司列表
     * 
     * @param shipCompany 海运公司
     * @return 海运公司集合
     */
    List<ShipCompany> selectShipCompanyList(ShipCompany shipCompany);

    /**
     * 新增海运公司
     * 
     * @param shipCompany 海运公司
     * @return 结果
     */
    int insertShipCompany(ShipCompany shipCompany);

    /**
     * 批量新增海运公司
     *
     * @param shipCompanyList 海运公司集合
     * @return 结果
     */
    int insertShipCompanyBatch(List<ShipCompany> shipCompanyList);

    /**
     * 修改海运公司
     * 
     * @param shipCompany 海运公司
     * @return 结果
     */
    int updateShipCompany(ShipCompany shipCompany);

    /**
     * 批量修改海运公司
     * 
     * @param shipCompanyList 海运公司集合
     * @return 结果
     */
    int updateShipCompanyBatch(List<ShipCompany> shipCompanyList);

    /**
     * 批量删除海运公司
     * 
     * @param ids 需要删除的海运公司主键集合
     * @return 结果
     */
    int deleteShipCompanyByIds(Long[] ids);

    /**
     * 删除海运公司信息
     * 
     * @param id 海运公司主键
     * @return 结果
     */
    int deleteShipCompanyById(Long id);
}
