package com.ruoyi.basic.service.impl;

import com.ruoyi.basic.domain.Company;
import com.ruoyi.basic.domain.CompanyWrapper;
import com.ruoyi.basic.mapper.CompanyMapper;
import com.ruoyi.basic.service.IAppendixService;
import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.basic.service.ISalesAreaService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 公司Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-19
 */
@Service
public class CompanyServiceImpl implements ICompanyService {
    @Resource
    private CompanyMapper companyMapper;

    @Resource
    private IAppendixService appendixService;

    @Resource
    private ISalesAreaService salesAreaService;

    @Resource
    private ISysUserService sysUserService;


    @Override
    public CompanyWrapper wrapper(Company company) {
        CompanyWrapper wrapper = new CompanyWrapper();
        wrapper.copySource(company);
        if (wrapper.getPrincipal() != null) {
            wrapper.setPrincipalInfo(sysUserService.selectUserById(wrapper.getPrincipal()));
        }
        if (wrapper.getStartPortId() != null && wrapper.getStartPortId() != 0) {
            wrapper.setStartPortInfo(wrapper(selectCompanyById(wrapper.getStartPortId())));
        }
        if (wrapper.getDeliveryPortId() != null && wrapper.getDeliveryPortId() != 0) {
            wrapper.setDeliveryPortInfo(wrapper(selectCompanyById(wrapper.getDeliveryPortId())));
        }
        if (wrapper.getSaleAreaId() != null && wrapper.getSaleAreaId() != 0) {
            wrapper.setSalesAreaInfo(salesAreaService.wrapper(salesAreaService.selectSalesAreaById(wrapper.getSaleAreaId())));
        }
        appendixService.wrapper(company, wrapper);
        return wrapper;
    }

    /**
     * 查询公司
     * 
     * @param id 公司主键
     * @return 公司
     */
    @Override
    public Company selectCompanyById(Long id) {
        return companyMapper.selectCompanyById(id);
    }

    /**
     * 查询公司列表
     * 
     * @param company 公司
     * @return 公司
     */
    @Override
    public List<Company> selectCompanyList(Company company) {
        return companyMapper.selectCompanyList(company);
    }


    /**
     * 新增公司
     * 
     * @param company 公司
     * @return 结果
     */
    @Transactional
    @Override
    public CompanyWrapper insertCompany(CompanyWrapper company) {
        company.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        company.setCreateTime(DateUtils.getNowDate());
        company.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        company.setUpdateTime(DateUtils.getNowDate());
        companyMapper.insertCompany(company);
        appendixService.insertAppendixList(company);
        return new CompanyWrapper(company);
    }

    /**
     * 修改公司
     * 
     * @param company 公司
     * @return 结果
     */
    @Transactional
    @Override
    public CompanyWrapper updateCompany(CompanyWrapper company) {
        company.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        company.setUpdateTime(DateUtils.getNowDate());
        companyMapper.updateCompany(company);
        appendixService.updateAppendixList(company);
        return new CompanyWrapper(company);
    }

    /**
     * 批量删除公司
     * 
     * @param ids 需要删除的公司主键
     * @return 结果
     */
    @Override
    public int deleteCompanyByIds(Long[] ids) {
        for (Long id : ids) {
            appendixService.deleteAppendixList(wrapper(selectCompanyById(id)));
        }
        return companyMapper.deleteCompanyByIds(ids);
    }

    /**
     * 删除公司信息
     * 
     * @param id 公司主键
     * @return 结果
     */
    @Override
    public int deleteCompanyById(Long id) {
        appendixService.deleteAppendixList(wrapper(selectCompanyById(id)));
        return companyMapper.deleteCompanyById(id);
    }

    @Override
    public Long selectCompanyByName(String name) {
        return companyMapper.selectCompanyByName(name);
    }
}
