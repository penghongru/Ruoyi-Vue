package com.ruoyi.relation.mapper;

import java.util.List;
import com.ruoyi.relation.domain.FinancingCompany;

/**
 * 融资公司Mapper接口
 * 
 * @author hongru
 * @date 2023-12-01
 */
public interface FinancingCompanyMapper {
    /**
     * 查询融资公司
     * 
     * @param id 融资公司主键
     * @return 融资公司
     */
     FinancingCompany selectFinancingCompanyById(Long id);

    /**
     * 查询融资公司列表
     * 
     * @param financingCompany 融资公司
     * @return 融资公司集合
     */
     List<FinancingCompany> selectFinancingCompanyList(FinancingCompany financingCompany);

    /**
     * 新增融资公司
     * 
     * @param financingCompany 融资公司
     * @return 结果
     */
     int insertFinancingCompany(FinancingCompany financingCompany);

    /**
     * 修改融资公司
     * 
     * @param financingCompany 融资公司
     * @return 结果
     */
     int updateFinancingCompany(FinancingCompany financingCompany);

    /**
     * 删除融资公司
     * 
     * @param id 融资公司主键
     * @return 结果
     */
     int deleteFinancingCompanyById(Long id);

    /**
     * 批量删除融资公司
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteFinancingCompanyByIds(Long[] ids);
}
