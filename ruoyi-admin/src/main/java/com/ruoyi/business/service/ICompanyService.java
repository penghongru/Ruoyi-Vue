package com.ruoyi.business.service;

import com.ruoyi.business.domain.Company;
import com.ruoyi.business.domain.response.CompanyReceiveBill;
import com.ruoyi.business.domain.response.StorageStock;

import java.util.List;

/**
 * 公司Service接口
 *
 * @author hongru
 * @date 2024-03-01
 */
public interface ICompanyService {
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
     * 批量新增公司
     *
     * @param companyList 公司集合
     * @return 结果
     */
    int insertCompanyBatch(List<Company> companyList);

    /**
     * 修改公司
     *
     * @param company 公司
     * @return 结果
     */
    int updateCompany(Company company);

    /**
     * 批量修改公司
     *
     * @param companyList 公司集合
     * @return 结果
     */
    int updateCompanyBatch(List<Company> companyList);

    /**
     * 批量删除公司
     *
     * @param companyIds 需要删除的公司主键集合
     * @return 结果
     */
    int deleteCompanyByCompanyIds(Long[] companyIds);

    /**
     * 删除公司信息
     *
     * @param companyId 公司主键
     * @return 结果
     */
    int deleteCompanyByCompanyId(Long companyId);

    List<StorageStock> selectStockList(Company company);

    List<CompanyReceiveBill> selectReceiveBill(Company company);
}
