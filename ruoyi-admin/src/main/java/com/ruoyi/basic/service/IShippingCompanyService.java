package com.ruoyi.basic.service;

import java.util.List;
import com.ruoyi.basic.domain.ShippingCompany;

/**
 * 船务公司Service接口
 * 
 * @author hongru
 * @date 2023-12-01
 */
public interface IShippingCompanyService {
    /**
     * 查询船务公司
     * 
     * @param id 船务公司主键
     * @return 船务公司
     */
     ShippingCompany selectShippingCompanyById(Long id);

    /**
     * 查询船务公司列表
     * 
     * @param shippingCompany 船务公司
     * @return 船务公司集合
     */
     List<ShippingCompany> selectShippingCompanyList(ShippingCompany shippingCompany);

    /**
     * 新增船务公司
     * 
     * @param shippingCompany 船务公司
     * @return 结果
     */
     int insertShippingCompany(ShippingCompany shippingCompany);

    /**
     * 修改船务公司
     * 
     * @param shippingCompany 船务公司
     * @return 结果
     */
     int updateShippingCompany(ShippingCompany shippingCompany);

    /**
     * 批量删除船务公司
     * 
     * @param ids 需要删除的船务公司主键集合
     * @return 结果
     */
     int deleteShippingCompanyByIds(Long[] ids);

    /**
     * 删除船务公司信息
     * 
     * @param id 船务公司主键
     * @return 结果
     */
     int deleteShippingCompanyById(Long id);
}
