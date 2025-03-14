package com.ruoyi.doc.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.doc.mapper.CustomerMapper;
import com.ruoyi.doc.domain.Customer;
import com.ruoyi.doc.domain.wrapper.CustomerWrapper;
import com.ruoyi.doc.service.ICustomerService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 客户管理Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@Service
public class CustomerServiceImpl extends BaseService<CustomerWrapper> implements ICustomerService {
    @Resource
    private CustomerMapper customerMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        Customer query = new Customer();
        query.setCode(code);
        return Optional.of(query)
                .map(customerMapper::selectCustomerList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public CustomerWrapper wrapper(Customer customer) {
        CustomerWrapper wrapper = new CustomerWrapper(customer);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(CustomerWrapper wrapper, ServiceFunction<CustomerWrapper> function) {
        int result = function.apply(wrapper);
        // todo 保存子表数据
        return result;
    }

    @Override
    @Transactional
    public void deleteRel(Long id) {
        // todo 删除子表数据
    }

    /**
     * 查询客户管理
     *
     * @param id 客户管理主键
     * @return 客户管理
     */
    @Override
    public CustomerWrapper selectCustomerById(Long id) {
        return this.wrapper(customerMapper.selectCustomerById(id));
    }

    /**
     * 查询客户管理列表
     *
     * @param customer 客户管理
     * @return 客户管理
     */
    @Override
    public List<Customer> selectCustomerList(Customer customer) {
        return customerMapper.selectCustomerList(customer);
    }

    /**
     * 新增客户管理
     *
     * @param customer 客户管理
     * @return 结果
     */
    @Transactional
    @Override
    public int insertCustomer(CustomerWrapper customer) {
        customer.setTenantId(getTenantId());
        return this.addRel(customer, customerMapper::insertCustomer);
    }

    @Transactional
    @Override
    public int insertCustomerBatch(List<CustomerWrapper> customerList) {
        return StreamUtil.of(customerList)
                .mapToInt(this::insertCustomer)
                .sum();
    }

    /**
     * 修改客户管理
     *
     * @param customer 客户管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateCustomer(CustomerWrapper customer) {
        this.deleteRel(customer.getId());
        customer.setVersion(customer.getVersion() + 1);
        return checkVersion(this.addRel(customer, customerMapper::updateCustomer));
    }

    /**
     * 修改客户管理 不包含子表数据
     *
     * @param customer 客户管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateCustomerOrigin(CustomerWrapper customer) {
        customer.setVersion(customer.getVersion() + 1);
        return checkVersion(customerMapper.updateCustomer(customer));
    }

    @Transactional
    @Override
    public int updateCustomerBatch(List<CustomerWrapper> customerList) {
        return StreamUtil.of(customerList)
                .mapToInt(this::updateCustomer)
                .sum();
    }

    /**
     * 批量删除客户管理 - (逻辑删除)
     *
     * @param ids 需要删除的客户管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return customerMapper.deleteCustomerByIds(ids);
    }

    /**
     * 批量删除客户管理 - (物理删除)
     *
     * @param ids 需要删除的客户管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return customerMapper.deleteCustomerByIdsReal(ids);
    }

    /**
     * 删除客户管理信息 - (逻辑删除)
     *
     * @param id 客户管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerById(Long id) {
        this.deleteRel(id);
        return customerMapper.deleteCustomerById(id);
    }

    /**
     * 删除客户管理信息 - (物理删除)
     *
     * @param id 客户管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerByIdReal(Long id) {
        this.deleteRel(id);
        return customerMapper.deleteCustomerByIdReal(id);
    }
}
