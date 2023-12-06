package com.ruoyi.basic.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.ruoyi.basic.domain.*;
import com.ruoyi.basic.mapper.AppendixMapper;
import com.ruoyi.basic.mapper.RelCompanyAppendixMapper;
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
    public CompanyRes wrapper(Company company) {
        CompanyRes res = new CompanyRes(company);
        RelCompanyAppendix relQuery = new RelCompanyAppendix();
        relQuery.setCompanyId(company.getId());
        List<RelCompanyAppendix> relCompanyAppendices = relCompanyAppendixMapper.selectRelCompanyAppendixList(relQuery);
        res.setImgList(new ArrayList<>());
        res.setFileList(new ArrayList<>());
        for (RelCompanyAppendix rel : relCompanyAppendices) {
            Appendix appendix = appendixMapper.selectAppendixById(rel.getAppendixId());
            if (imgTypeList.contains(appendix.getType())) {
                res.getImgList().add(appendix);
            } else if (fileTypeList.contains(appendix.getType())) {
                res.getFileList().add(appendix);
            }
        }


        return res;
    }

    /**
     * 新增公司
     * 
     * @param company 公司
     * @return 结果
     */
    @Transactional
    @Override
    public CompanyRes insertCompany(CompanyInsert company) {
        company.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        company.setCreateTime(DateUtils.getNowDate());
        company.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        company.setUpdateTime(DateUtils.getNowDate());
        companyMapper.insertCompany(company);
        return new CompanyRes(company);
    }

    private void insertAppendixList(CompanyInsert company) {
        for (Appendix appendix : company.getImgList()) {
            setInsertInfo(appendix);
            appendixMapper.insertAppendix(appendix);
            relCompanyAppendixMapper.insertRelCompanyAppendix(new RelCompanyAppendix(company.getId(), appendix.getId()));
        }
        for (Appendix appendix : company.getFileList()) {
            setInsertInfo(appendix);
            appendixMapper.insertAppendix(appendix);
            relCompanyAppendixMapper.insertRelCompanyAppendix(new RelCompanyAppendix(company.getId(), appendix.getId()));
        }
    }

    private void setInsertInfo(Appendix appendix) {
        appendix.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        appendix.setCreateTime(DateUtils.getNowDate());
        appendix.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        appendix.setUpdateTime(DateUtils.getNowDate());
    }

    /**
     * 修改公司
     * 
     * @param company 公司
     * @return 结果
     */
    @Transactional
    @Override
    public CompanyRes updateCompany(CompanyInsert company) {
        company.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        company.setUpdateTime(DateUtils.getNowDate());
        companyMapper.updateCompany(company);
        deleteAppendixList(company);
        insertAppendixList(company);
        return new CompanyRes(company);
    }


    private void deleteAppendixList(CompanyInsert company) {
        for (Appendix appendix : company.getImgList()) {
            appendixMapper.deleteAppendixById(appendix.getId());
            relCompanyAppendixMapper.deleteRelCompanyAppendixByCompanyId(company.getId());
        }
        for (Appendix appendix : company.getFileList()) {
            appendixMapper.insertAppendix(appendix);
            relCompanyAppendixMapper.deleteRelCompanyAppendixByCompanyId(company.getId());
        }
    }

    /**
     * 批量删除公司
     * 
     * @param ids 需要删除的公司主键
     * @return 结果
     */
    @Override
    public int deleteCompanyByIds(Long[] ids) {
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
        return companyMapper.deleteCompanyById(id);
    }
}
