package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.ShipCompany;

/**
 * 船务公司Mapper接口
 * 
 * @author hongru
 * @date 2023-12-07
 */
public interface ShipCompanyMapper {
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

    /**
     * 新增船务公司
     * 
     * @param shipCompany 船务公司
     * @return 结果
     */
     int insertShipCompany(ShipCompany shipCompany);

    /**
     * 修改船务公司
     * 
     * @param shipCompany 船务公司
     * @return 结果
     */
     int updateShipCompany(ShipCompany shipCompany);

    /**
     * 删除船务公司
     * 
     * @param id 船务公司主键
     * @return 结果
     */
     int deleteShipCompanyById(Long id);

    /**
     * 批量删除船务公司
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteShipCompanyByIds(Long[] ids);
}
