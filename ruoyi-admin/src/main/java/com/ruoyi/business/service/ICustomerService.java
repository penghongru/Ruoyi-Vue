package com.ruoyi.business.service;

import com.ruoyi.business.domain.Customer;

import java.util.List;

/**
 * 客户Service接口
 * 
 * @author hongru
 * @date 2024-01-04
 */
public interface ICustomerService {
    /**
     * 查询客户
     * 
     * @param customerId 客户主键
     * @return 客户
     */
     Customer selectCustomerByCustomerId(Long customerId);

    /**
     * 查询客户列表
     *
     * @param  customerIds
     * @return 客户集合
     */
    List<Customer> selectCustomerListByCustomerIds(Long[] customerIds);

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
     Customer insertCustomer(Customer customer);

    /**
     * 修改客户
     * 
     * @param customer 客户
     * @return 结果
     */
     Customer updateCustomer(Customer customer);

    /**
     * 批量删除客户
     * 
     * @param customerIds 需要删除的客户主键集合
     * @return 结果
     */
     int deleteCustomerByCustomerIds(Long[] customerIds);

    /**
     * 删除客户信息
     * 
     * @param customerId 客户主键
     * @return 结果
     */
     int deleteCustomerByCustomerId(Long customerId);

    String importCustomer(List<Customer> customers);
}
