package com.ruoyi.basic.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.basic.mapper.ShippingCompanyMapper;
import com.ruoyi.basic.domain.ShippingCompany;
import com.ruoyi.basic.service.IShippingCompanyService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 船务公司Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-01
 */
@Service
public class ShippingCompanyServiceImpl implements IShippingCompanyService {
    @Resource
    private ShippingCompanyMapper shippingCompanyMapper;

    /**
     * 查询船务公司
     * 
     * @param id 船务公司主键
     * @return 船务公司
     */
    @Override
    public ShippingCompany selectShippingCompanyById(Long id) {
        return shippingCompanyMapper.selectShippingCompanyById(id);
    }

    /**
     * 查询船务公司列表
     * 
     * @param shippingCompany 船务公司
     * @return 船务公司
     */
    @Override
    public List<ShippingCompany> selectShippingCompanyList(ShippingCompany shippingCompany) {
        return shippingCompanyMapper.selectShippingCompanyList(shippingCompany);
    }

    /**
     * 新增船务公司
     * 
     * @param shippingCompany 船务公司
     * @return 结果
     */
    @Override
    public int insertShippingCompany(ShippingCompany shippingCompany) {
        shippingCompany.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shippingCompany.setCreateTime(DateUtils.getNowDate());
        shippingCompany.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shippingCompany.setUpdateTime(DateUtils.getNowDate());
        return shippingCompanyMapper.insertShippingCompany(shippingCompany);
    }

    /**
     * 修改船务公司
     * 
     * @param shippingCompany 船务公司
     * @return 结果
     */
    @Override
    public int updateShippingCompany(ShippingCompany shippingCompany) {
        shippingCompany.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shippingCompany.setUpdateTime(DateUtils.getNowDate());
        return shippingCompanyMapper.updateShippingCompany(shippingCompany);
    }

    /**
     * 批量删除船务公司
     * 
     * @param ids 需要删除的船务公司主键
     * @return 结果
     */
    @Override
    public int deleteShippingCompanyByIds(Long[] ids) {
        return shippingCompanyMapper.deleteShippingCompanyByIds(ids);
    }

    /**
     * 删除船务公司信息
     * 
     * @param id 船务公司主键
     * @return 结果
     */
    @Override
    public int deleteShippingCompanyById(Long id) {
        return shippingCompanyMapper.deleteShippingCompanyById(id);
    }
}
