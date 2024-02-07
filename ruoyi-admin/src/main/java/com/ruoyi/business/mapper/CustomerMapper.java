package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.Car;
import com.ruoyi.business.domain.Customer;

import java.util.List;

/**
 * 客户Mapper接口
 * 
 * @author hongru
 * @date 2024-01-04
 */
public interface CustomerMapper {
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
     * @param customer 客户
     * @return 客户集合
     */
     List<Customer> selectCustomerList(Customer customer);

    /**
     * 查询客户列表
     *
     * @param  customerIds
     * @return 客户集合
     */
     List<Customer> selectCustomerListByCustomerIds(Long[] customerIds);

    /**
     * 新增客户
     * 
     * @param customer 客户
     * @return 结果
     */
     int insertCustomer(Customer customer);

    /**
     * 修改客户
     * 
     * @param customer 客户
     * @return 结果
     */
     int updateCustomer(Customer customer);

    /**
     * 删除客户
     * 
     * @param customerId 客户主键
     * @return 结果
     */
     int deleteCustomerByCustomerId(Long customerId);

    /**
     * 批量删除客户
     * 
     * @param customerIds 需要删除的数据主键集合
     * @return 结果
     */
     int deleteCustomerByCustomerIds(Long[] customerIds);

    /**
     * 批量删除车辆
     * 
     * @param customerIds 需要删除的数据主键集合
     * @return 结果
     */
     int deleteCarByCustomerIds(Long[] customerIds);
    
    /**
     * 批量新增车辆
     * 
     * @param carList 车辆列表
     * @return 结果
     */
     int batchCar(List<Car> carList);
    

    /**
     * 通过客户主键删除车辆信息
     * 
     * @param customerId 客户ID
     * @return 结果
     */
     int deleteCarByCustomerId(Long customerId);

    Customer selectCustomerByPhone(String phone);
}
