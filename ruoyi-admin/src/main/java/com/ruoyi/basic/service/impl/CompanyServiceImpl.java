package com.ruoyi.basic.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.ruoyi.basic.domain.*;
import com.ruoyi.basic.mapper.AppendixMapper;
import com.ruoyi.basic.mapper.RelCompanyAppendixMapper;
import com.ruoyi.basic.service.IAppendixService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.stereotype.Service;
import com.ruoyi.basic.mapper.CompanyMapper;
import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * 公司Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-06
 */
@Service
public class CompanyServiceImpl implements ICompanyService {
    @Resource
    private CompanyMapper companyMapper;

    @Resource
    private IAppendixService appendixService;

    @Resource
    private AppendixMapper appendixMapper;

    @Resource
    private RelCompanyAppendixMapper relCompanyAppendixMapper;

    private List<String> imgTypeList = Stream.of("png", "jpg", "jpeg")
            .collect(Collectors.toList());

    private List<String> fileTypeList = Stream.of("doc", "xls","xlsx", "ppt", "txt", "pdf")
            .collect(Collectors.toList());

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

    @Override
    public CompanyWrapper wrapper(Company company) {
        return appendixService.wrapper(company, new CompanyWrapper());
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
}
