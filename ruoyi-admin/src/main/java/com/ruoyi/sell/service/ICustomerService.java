package com.ruoyi.sell.service;

import java.util.List;
import com.ruoyi.sell.domain.Customer;
import com.ruoyi.sell.domain.CustomerWrapper;

/**
 * 销售客户Service接口
 * 
 * @author hongru
 * @date 2023-12-10
 */
public interface ICustomerService {
    CustomerWrapper wrapper(Customer customer);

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
    CustomerWrapper insertCustomer(CustomerWrapper customer);

    /**
     * 修改销售客户
     * 
     * @param customer 销售客户
     * @return 结果
     */
    CustomerWrapper updateCustomer(CustomerWrapper customer);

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
