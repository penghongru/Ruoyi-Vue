package com.ruoyi.business.doc.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.doc.mapper.CustomerMapper;
import com.ruoyi.business.doc.domain.Customer;
import com.ruoyi.business.doc.service.ICustomerService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 客户Service业务层处理
 *
 * @author hongru
 * @date 2024-09-08
 */
@Service
public class CustomerServiceImpl implements ICustomerService {
    @Resource
    private CustomerMapper customerMapper;

    /**
     * 查询客户
     *
     * @param id 客户主键
     * @return 客户
     */
    @Override
    public Customer selectCustomerById(Long id) {
        return customerMapper.selectCustomerById(id);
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
     * 新增客户
     *
     * @param customer 客户
     * @return 结果
     */
    @Override
    public int insertCustomer(Customer customer) {
        return customerMapper.insertCustomer(customer);
    }

    @Transactional
    @Override
    public int insertCustomerBatch(List<Customer> customerList) {
        return StreamUtil.of(customerList)
                .mapToInt(this::insertCustomer)
                .sum();
    }

    /**
     * 修改客户
     *
     * @param customer 客户
     * @return 结果
     */
    @Override
    public int updateCustomer(Customer customer) {
        return customerMapper.updateCustomer(customer);
    }

    @Transactional
    @Override
    public int updateCustomerBatch(List<Customer> customerList) {
        return StreamUtil.of(customerList)
                .mapToInt(this::updateCustomer)
                .sum();
    }

    /**
     * 批量删除客户
     *
     * @param ids 需要删除的客户主键
     * @return 结果
     */
    @Override
    public int deleteCustomerByIds(Long[] ids) {
        return customerMapper.deleteCustomerByIds(ids);
    }

    /**
     * 删除客户信息
     *
     * @param id 客户主键
     * @return 结果
     */
    @Override
    public int deleteCustomerById(Long id) {
        return customerMapper.deleteCustomerById(id);
    }
}
