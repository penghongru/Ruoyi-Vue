package com.ruoyi.sell.service.impl;

import java.util.List;
import java.util.Objects;

import com.ruoyi.basic.service.IAppendixService;
import com.ruoyi.basic.service.IPortService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.sell.domain.CustomerWrapper;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import com.ruoyi.sell.mapper.CustomerMapper;
import com.ruoyi.sell.domain.Customer;
import com.ruoyi.sell.service.ICustomerService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 销售客户Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-10
 */
@Service
public class CustomerServiceImpl implements ICustomerService {
    @Resource
    private CustomerMapper customerMapper;

    @Resource
    private IAppendixService appendixService;

    @Resource
    private ISysUserService userService;
    @Resource
    private IPortService portService;


    @Override
    public CustomerWrapper wrapper(Customer customer) {
        CustomerWrapper wrapper = appendixService.wrapper(customer, new CustomerWrapper());
        if (Objects.nonNull(wrapper.getPrincipal())) {
            wrapper.setPrincipalInfo(userService.selectUserById(wrapper.getPrincipal()));
        }
        if (Objects.nonNull(wrapper.getShipPortId())) {
            wrapper.setPortInfo(portService.wrapper(portService.selectPortById(wrapper.getShipPortId())));
        }
        return wrapper;
    }

    /**
     * 查询销售客户
     * 
     * @param id 销售客户主键
     * @return 销售客户
     */
    @Override
    public Customer selectCustomerById(Long id) {
        return customerMapper.selectCustomerById(id);
    }

    /**
     * 查询销售客户列表
     * 
     * @param customer 销售客户
     * @return 销售客户
     */
    @Override
    public List<Customer> selectCustomerList(Customer customer) {
        return customerMapper.selectCustomerList(customer);
    }

    /**
     * 新增销售客户
     * 
     * @param customer 销售客户
     * @return 结果
     */
    @Override
    public CustomerWrapper insertCustomer(CustomerWrapper customer) {
        customer.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        customer.setCreateTime(DateUtils.getNowDate());
        customer.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        customer.setUpdateTime(DateUtils.getNowDate());
        customerMapper.insertCustomer(customer);
        appendixService.insertAppendixList(customer);
        return customer;
    }

    /**
     * 修改销售客户
     * 
     * @param customer 销售客户
     * @return 结果
     */
    @Override
    public CustomerWrapper updateCustomer(CustomerWrapper customer) {
        customer.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        customer.setUpdateTime(DateUtils.getNowDate());
        customerMapper.updateCustomer(customer);
        appendixService.updateAppendixList(customer);
        return customer;
    }

    /**
     * 批量删除销售客户
     * 
     * @param ids 需要删除的销售客户主键
     * @return 结果
     */
    @Override
    public int deleteCustomerByIds(Long[] ids) {
        for (Long id : ids) {
            appendixService.deleteAppendixList(wrapper(selectCustomerById(id)));
        }
        return customerMapper.deleteCustomerByIds(ids);
    }

    /**
     * 删除销售客户信息
     * 
     * @param id 销售客户主键
     * @return 结果
     */
    @Override
    public int deleteCustomerById(Long id) {
        appendixService.deleteAppendixList(wrapper(selectCustomerById(id)));
        return customerMapper.deleteCustomerById(id);
    }
}
