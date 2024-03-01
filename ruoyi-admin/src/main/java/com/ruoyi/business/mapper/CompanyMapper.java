package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.Company;

import java.util.List;

/**
 * 公司Mapper接口
 * 
 * @author hongru
 * @date 2024-03-01
 */
public interface CompanyMapper {
    /**
     * 查询公司
     * 
     * @param companyId 公司主键
     * @return 公司
     */
    Company selectCompanyByCompanyId(Long companyId);

    /**
     * 查询公司列表
     * 
     * @param company 公司
     * @return 公司集合
     */
    List<Company> selectCompanyList(Company company);

    /**
     * 新增公司
     * 
     * @param company 公司
     * @return 结果
     */
    int insertCompany(Company company);

    /**
     * 修改公司
     * 
     * @param company 公司
     * @return 结果
     */
    int updateCompany(Company company);

    /**
     * 删除公司
     * 
     * @param companyId 公司主键
     * @return 结果
     */
    int deleteCompanyByCompanyId(Long companyId);

    /**
     * 批量删除公司
     * 
     * @param companyIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCompanyByCompanyIds(Long[] companyIds);
}
