package com.ruoyi.business.sales.mapper;

import java.util.List;
import com.ruoyi.business.sales.domain.Customer;

/**
 * 销售客户Mapper接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface CustomerMapper {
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
     * 修改销售客户
     * 
     * @param customer 销售客户
     * @return 结果
     */
    int updateCustomer(Customer customer);

    /**
     * 删除销售客户
     * 
     * @param id 销售客户主键
     * @return 结果
     */
    int deleteCustomerById(Long id);

    /**
     * 批量删除销售客户
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCustomerByIds(Long[] ids);
}
