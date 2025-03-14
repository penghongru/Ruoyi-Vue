package com.ruoyi.doc.mapper;

import java.util.List;

import com.ruoyi.doc.domain.Customer;

/**
 * 客户管理Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
public interface CustomerMapper {
    /**
     * 查询客户管理
     *
     * @param id 客户管理主键
     * @return 客户管理
     */
    Customer selectCustomerById(Long id);

    /**
     * 查询客户管理列表
     *
     * @param customer 客户管理
     * @return 客户管理集合
     */
    List<Customer> selectCustomerList(Customer customer);

    /**
     * 新增客户管理
     *
     * @param customer 客户管理
     * @return 结果
     */
    int insertCustomer(Customer customer);

    /**
     * 修改客户管理
     *
     * @param customer 客户管理
     * @return 结果
     */
    int updateCustomer(Customer customer);

    /**
     * 删除客户管理 - (逻辑删除)
     *
     * @param id 客户管理主键
     * @return 结果
     */
    int deleteCustomerById(Long id);

    /**
     * 删除客户管理 - (物理删除)
     *
     * @param id 客户管理主键
     * @return 结果
     */
    int deleteCustomerByIdReal(Long id);

    /**
     * 批量删除客户管理 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCustomerByIds(Long[] ids);

    /**
     * 批量删除客户管理 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCustomerByIdsReal(Long[] ids);
}
