package com.ruoyi.finance.mapper;

import java.util.List;
import com.ruoyi.finance.domain.CompanyReceiveAccount;

/**
 * 我司收款账户Mapper接口
 * 
 * @author hongru
 * @date 2023-12-18
 */
public interface CompanyReceiveAccountMapper {
    /**
     * 查询我司收款账户
     * 
     * @param id 我司收款账户主键
     * @return 我司收款账户
     */
     CompanyReceiveAccount selectCompanyReceiveAccountById(Long id);

    /**
     * 查询我司收款账户列表
     * 
     * @param companyReceiveAccount 我司收款账户
     * @return 我司收款账户集合
     */
     List<CompanyReceiveAccount> selectCompanyReceiveAccountList(CompanyReceiveAccount companyReceiveAccount);

    /**
     * 查询我司收款账户列表
     *
     * @param  ids
     * @return 我司收款账户集合
     */
     List<CompanyReceiveAccount> selectCompanyReceiveAccountListByIds(Long[] ids);

    /**
     * 新增我司收款账户
     * 
     * @param companyReceiveAccount 我司收款账户
     * @return 结果
     */
     int insertCompanyReceiveAccount(CompanyReceiveAccount companyReceiveAccount);

    /**
     * 修改我司收款账户
     * 
     * @param companyReceiveAccount 我司收款账户
     * @return 结果
     */
     int updateCompanyReceiveAccount(CompanyReceiveAccount companyReceiveAccount);

    /**
     * 删除我司收款账户
     * 
     * @param id 我司收款账户主键
     * @return 结果
     */
     int deleteCompanyReceiveAccountById(Long id);

    /**
     * 批量删除我司收款账户
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteCompanyReceiveAccountByIds(Long[] ids);
}
