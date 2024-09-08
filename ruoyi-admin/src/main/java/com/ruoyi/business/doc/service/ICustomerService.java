package com.ruoyi.business.doc.service;

import java.util.List;

import com.ruoyi.business.doc.domain.Customer;

/**
 * 客户Service接口
 *
 * @author hongru
 * @date 2024-09-08
 */
public interface ICustomerService {
    /**
     * 查询客户
     *
     * @param id 客户主键
     * @return 客户
     */
    Customer selectCustomerById(Long id);

    /**
     * 查询客户列表
     *
     * @param customer 客户
     * @return 客户集合
     */
    List<Customer> selectCustomerList(Customer customer);

    /**
     * 新增客户
     *
     * @param customer 客户
     * @return 结果
     */
    int insertCustomer(Customer customer);

    /**
     * 批量新增客户
     *
     * @param customerList 客户集合
     * @return 结果
     */
    int insertCustomerBatch(List<Customer> customerList);

    /**
     * 修改客户
     *
     * @param customer 客户
     * @return 结果
     */
    int updateCustomer(Customer customer);

    /**
     * 批量修改客户
     *
     * @param customerList 客户集合
     * @return 结果
     */
    int updateCustomerBatch(List<Customer> customerList);

    /**
     * 批量删除客户
     *
     * @param ids 需要删除的客户主键集合
     * @return 结果
     */
    int deleteCustomerByIds(Long[] ids);

    /**
     * 删除客户信息
     *
     * @param id 客户主键
     * @return 结果
     */
    int deleteCustomerById(Long id);
}
