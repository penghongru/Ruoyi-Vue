package com.ruoyi.basic.mapper;

import com.ruoyi.basic.domain.Company;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 公司Mapper接口
 * 
 * @author hongru
 * @date 2023-12-19
 */
public interface CompanyMapper {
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

    /**
     * 查询公司列表
     *
     * @param  ids
     * @return 公司集合
     */
     List<Company> selectCompanyListByIds(Long[] ids);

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
     * @param id 公司主键
     * @return 结果
     */
     int deleteCompanyById(Long id);

    /**
     * 批量删除公司
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteCompanyByIds(Long[] ids);

    Long selectCompanyByName(@Param("name") String name);
}
