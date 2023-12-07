package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.ShipCompany;
import com.ruoyi.transport.domain.ShipCompanyWrapper;

/**
 * 船务公司Service接口
 * 
 * @author hongru
 * @date 2023-12-07
 */
public interface IShipCompanyService {
    /**
     * 查询船务公司
     * 
     * @param id 船务公司主键
     * @return 船务公司
     */
    ShipCompany selectShipCompanyById(Long id);

    /**
     * 查询船务公司列表
     * 
     * @param shipCompany 船务公司
     * @return 船务公司集合
     */
     List<ShipCompany> selectShipCompanyList(ShipCompany shipCompany);

    ShipCompanyWrapper wrapper(ShipCompany shipCompany);

    /**
     * 新增船务公司
     * 
     * @param shipCompany 船务公司
     * @return 结果
     */
     ShipCompany insertShipCompany(ShipCompanyWrapper shipCompany);

    /**
     * 修改船务公司
     * 
     * @param shipCompany 船务公司
     * @return 结果
     */
     ShipCompany updateShipCompany(ShipCompanyWrapper shipCompany);

    /**
     * 批量删除船务公司
     * 
     * @param ids 需要删除的船务公司主键集合
     * @return 结果
     */
     int deleteShipCompanyByIds(Long[] ids);

    /**
     * 删除船务公司信息
     * 
     * @param id 船务公司主键
     * @return 结果
     */
     int deleteShipCompanyById(Long id);
}
