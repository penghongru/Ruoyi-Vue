package com.ruoyi.basic.service;

import java.util.List;
import com.ruoyi.basic.domain.Company;
import com.ruoyi.basic.domain.CompanyInsert;
import com.ruoyi.basic.domain.CompanyRes;

/**
 * 公司Service接口
 * 
 * @author hongru
 * @date 2023-12-06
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

    CompanyRes wrapper(Company company);

    /**
     * 新增公司
     * 
     * @param company 公司
     * @return 结果
     */
    Company insertCompany(CompanyInsert company);

    /**
     * 修改公司
     * 
     * @param company 公司
     * @return 结果
     */
    CompanyRes updateCompany(CompanyInsert company);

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
}
