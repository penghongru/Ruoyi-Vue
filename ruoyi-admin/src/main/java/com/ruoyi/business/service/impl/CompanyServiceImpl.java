package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.Company;
import com.ruoyi.business.mapper.CompanyMapper;
import com.ruoyi.business.service.ICompanyService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 公司Service业务层处理
 * 
 * @author hongru
 * @date 2024-03-01
 */
@Service
public class CompanyServiceImpl implements ICompanyService {
    @Resource
    private CompanyMapper companyMapper;

    /**
     * 查询公司
     * 
     * @param companyId 公司主键
     * @return 公司
     */
    @Override
    public Company selectCompanyByCompanyId(Long companyId) {
        return companyMapper.selectCompanyByCompanyId(companyId);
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
    @Override
    public int insertCompany(Company company) {
        return companyMapper.insertCompany(company);
    }

    @Transactional
    @Override
    public int insertCompanyBatch(List<Company> companyList) {
        return StreamUtil.of(companyList)
                .mapToInt(this::insertCompany)
                .sum();
    }

    /**
     * 修改公司
     * 
     * @param company 公司
     * @return 结果
     */
    @Override
    public int updateCompany(Company company) {
        return companyMapper.updateCompany(company);
    }

    @Transactional
    @Override
    public int updateCompanyBatch(List<Company> companyList) {
        return StreamUtil.of(companyList)
                .mapToInt(this::updateCompany)
                .sum();
    }

    /**
     * 批量删除公司
     * 
     * @param companyIds 需要删除的公司主键
     * @return 结果
     */
    @Override
    public int deleteCompanyByCompanyIds(Long[] companyIds) {
        return companyMapper.deleteCompanyByCompanyIds(companyIds);
    }

    /**
     * 删除公司信息
     * 
     * @param companyId 公司主键
     * @return 结果
     */
    @Override
    public int deleteCompanyByCompanyId(Long companyId) {
        return companyMapper.deleteCompanyByCompanyId(companyId);
    }
}
