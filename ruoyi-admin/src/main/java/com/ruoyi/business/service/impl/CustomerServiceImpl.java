package com.ruoyi.business.service.impl;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.business.mapper.CustomerMapper;
import com.ruoyi.business.domain.Customer;
import com.ruoyi.business.service.ICustomerService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * 客户Service业务层处理
 *
 * @author hongru
 * @date 2024-03-06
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
    @Override
    public Customer insertCustomer(Customer customer) {
        customer.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        customer.setCreateTime(DateUtils.getNowDate());
        customer.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        customer.setUpdateTime(DateUtils.getNowDate());
        customerMapper.insertCustomer(customer);
        return customer;
    }

    /**
     * 修改客户
     *
     * @param customer 客户
     * @return 结果
     */
    @Override
    public Customer updateCustomer(Customer customer) {
        customer.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        customer.setUpdateTime(DateUtils.getNowDate());
        customerMapper.updateCustomer(customer);
        return customer;
    }

    /**
     * 批量删除客户
     *
     * @param customerIds 需要删除的客户主键
     * @return 结果
     */
    @Override
    public int deleteCustomerByCustomerIds(Long[] customerIds) {
        return customerMapper.deleteCustomerByCustomerIds(customerIds);
    }

    /**
     * 删除客户信息
     *
     * @param customerId 客户主键
     * @return 结果
     */
    @Override
    public int deleteCustomerByCustomerId(Long customerId) {
        return customerMapper.deleteCustomerByCustomerId(customerId);
    }

    @Transactional
    @Override
    public String importCustomer(List<Customer> customers) {
        Optional.ofNullable(customers)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .forEach(this::insertCustomer);
        return "success";
    }
}
