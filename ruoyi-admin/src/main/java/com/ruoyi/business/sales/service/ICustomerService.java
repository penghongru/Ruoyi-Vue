package com.ruoyi.business.sales.service;

import java.util.List;
import com.ruoyi.business.sales.domain.Customer;

/**
 * 销售客户Service接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface ICustomerService {
    /**
     * 查询销售客户
     * 
     * @param id 销售客户主键
     * @return 销售客户
     */
    Customer selectCustomerById(Long id);

    /**
     * 查询销售客户列表
     * 
     * @param customer 销售客户
     * @return 销售客户集合
     */
    List<Customer> selectCustomerList(Customer customer);

    /**
     * 新增销售客户
     * 
     * @param customer 销售客户
     * @return 结果
     */
    int insertCustomer(Customer customer);

    /**
     * 批量新增销售客户
     *
     * @param customerList 销售客户集合
     * @return 结果
     */
    int insertCustomerBatch(List<Customer> customerList);

    /**
     * 修改销售客户
     * 
     * @param customer 销售客户
     * @return 结果
     */
    int updateCustomer(Customer customer);

    /**
     * 批量修改销售客户
     * 
     * @param customerList 销售客户集合
     * @return 结果
     */
    int updateCustomerBatch(List<Customer> customerList);

    /**
     * 批量删除销售客户
     * 
     * @param ids 需要删除的销售客户主键集合
     * @return 结果
     */
    int deleteCustomerByIds(Long[] ids);

    /**
     * 删除销售客户信息
     * 
     * @param id 销售客户主键
     * @return 结果
     */
    int deleteCustomerById(Long id);
}
