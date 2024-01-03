package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.Car;
import com.ruoyi.business.domain.Customer;
import com.ruoyi.business.mapper.CustomerMapper;
import com.ruoyi.business.service.ICustomerService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * 客户Service业务层处理
 * 
 * @author hongru
 * @date 2024-01-04
 */
@Service
public class CustomerServiceImpl implements ICustomerService {
    @Resource
    private CustomerMapper customerMapper;

    /**
     * 查询客户
     * 
     * @param customerId 客户主键
     * @return 客户
     */
    @Override
    public Customer selectCustomerByCustomerId(Long customerId) {
        return customerMapper.selectCustomerByCustomerId(customerId);
    }

    /**
     * 查询客户列表
     * 
     * @param customer 客户
     * @return 客户
     */
    @Override
    public List<Customer> selectCustomerList(Customer customer) {
        return customerMapper.selectCustomerList(customer);
    }


    /**
     * 查询客户列表
     *
     * @param  customerIds
     * @return 客户集合
     */
    @Override
    public List<Customer> selectCustomerListByCustomerIds(Long[] customerIds){
        return customerMapper.selectCustomerListByCustomerIds(customerIds);
    }

    /**
     * 新增客户
     * 
     * @param customer 客户
     * @return 结果
     */
    @Transactional
    @Override
    public Customer insertCustomer(Customer customer) {
        customer.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        customer.setCreateTime(DateUtils.getNowDate());
        customer.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        customer.setUpdateTime(DateUtils.getNowDate());
        int rows = customerMapper.insertCustomer(customer);
        insertCar(customer);
        return customer;
    }

    /**
     * 修改客户
     * 
     * @param customer 客户
     * @return 结果
     */
    @Transactional
    @Override
    public Customer updateCustomer(Customer customer) {
        customer.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        customer.setUpdateTime(DateUtils.getNowDate());
        customerMapper.deleteCarByCustomerId(customer.getCustomerId());
        insertCar(customer);
        customerMapper.updateCustomer(customer);
        return customer;
    }

    /**
     * 批量删除客户
     * 
     * @param customerIds 需要删除的客户主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerByCustomerIds(Long[] customerIds) {
        customerMapper.deleteCarByCustomerIds(customerIds);
        return customerMapper.deleteCustomerByCustomerIds(customerIds);
    }

    /**
     * 删除客户信息
     * 
     * @param customerId 客户主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerByCustomerId(Long customerId) {
        customerMapper.deleteCarByCustomerId(customerId);
        return customerMapper.deleteCustomerByCustomerId(customerId);
    }

    /**
     * 新增车辆信息
     * 
     * @param customer 客户对象
     */
    public void insertCar(Customer customer) {
        List<Car> carList = customer.getCarList();
        Long customerId = customer.getCustomerId();
        if (StringUtils.isNotNull(carList)) {
            List<Car> list = new ArrayList<Car>();
            for (Car car : carList){
                car.setCustomerId(customerId);
                list.add(car);
            }
            if (list.size() > 0) {
                customerMapper.batchCar(list);
            }
        }
    }
}
