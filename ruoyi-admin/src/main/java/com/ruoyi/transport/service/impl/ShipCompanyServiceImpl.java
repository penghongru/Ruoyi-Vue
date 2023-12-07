package com.ruoyi.transport.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.ShipCompanyMapper;
import com.ruoyi.transport.domain.ShipCompany;
import com.ruoyi.transport.service.IShipCompanyService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 船务公司Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-07
 */
@Service
public class ShipCompanyServiceImpl implements IShipCompanyService {
    @Resource
    private ShipCompanyMapper shipCompanyMapper;

    /**
     * 查询船务公司
     * 
     * @param id 船务公司主键
     * @return 船务公司
     */
    @Override
    public ShipCompany selectShipCompanyById(Long id) {
        return shipCompanyMapper.selectShipCompanyById(id);
    }

    /**
     * 查询船务公司列表
     * 
     * @param shipCompany 船务公司
     * @return 船务公司
     */
    @Override
    public List<ShipCompany> selectShipCompanyList(ShipCompany shipCompany) {
        return shipCompanyMapper.selectShipCompanyList(shipCompany);
    }

    /**
     * 新增船务公司
     * 
     * @param shipCompany 船务公司
     * @return 结果
     */
    @Override
    public ShipCompany insertShipCompany(ShipCompany shipCompany) {
        shipCompany.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipCompany.setCreateTime(DateUtils.getNowDate());
        shipCompany.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipCompany.setUpdateTime(DateUtils.getNowDate());
        shipCompanyMapper.insertShipCompany(shipCompany);
        return shipCompany;
    }

    /**
     * 修改船务公司
     * 
     * @param shipCompany 船务公司
     * @return 结果
     */
    @Override
    public ShipCompany updateShipCompany(ShipCompany shipCompany) {
        shipCompany.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipCompany.setUpdateTime(DateUtils.getNowDate());
        shipCompanyMapper.updateShipCompany(shipCompany);
        return shipCompany;
    }

    /**
     * 批量删除船务公司
     * 
     * @param ids 需要删除的船务公司主键
     * @return 结果
     */
    @Override
    public int deleteShipCompanyByIds(Long[] ids) {
        return shipCompanyMapper.deleteShipCompanyByIds(ids);
    }

    /**
     * 删除船务公司信息
     * 
     * @param id 船务公司主键
     * @return 结果
     */
    @Override
    public int deleteShipCompanyById(Long id) {
        return shipCompanyMapper.deleteShipCompanyById(id);
    }
}
