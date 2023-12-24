package com.ruoyi.basic.service;

import com.ruoyi.basic.domain.Company;
import com.ruoyi.basic.domain.CompanyWrapper;

import java.util.List;

/**
 * 公司Service接口
 * 
 * @author hongru
 * @date 2023-12-19
 */
public interface ICompanyService {
    /**
     * 查询公司
     * 
     * @param id 公司主键
     * @return 公司
     */
     Company selectCompanyById(Long id);

    /**
     * 查询公司列表
     * 
     * @param company 公司
     * @return 公司集合
     */
     List<Company> selectCompanyList(Company company);

    CompanyWrapper wrapper(Company company);

    /**
     * 新增公司
     * 
     * @param company 公司
     * @return 结果
     */
    CompanyWrapper insertCompany(CompanyWrapper company);

    /**
     * 修改公司
     * 
     * @param company 公司
     * @return 结果
     */
    CompanyWrapper updateCompany(CompanyWrapper company);

    /**
     * 批量删除公司
     * 
     * @param ids 需要删除的公司主键集合
     * @return 结果
     */
     int deleteCompanyByIds(Long[] ids);

    /**
     * 删除公司信息
     * 
     * @param id 公司主键
     * @return 结果
     */
     int deleteCompanyById(Long id);

    Long selectCompanyByName(String name);
}
