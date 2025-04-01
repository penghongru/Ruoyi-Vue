package com.ruoyi.doc.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.doc.mapper.CustomerAfterMapper;
import com.ruoyi.doc.domain.CustomerAfter;
import com.ruoyi.doc.domain.wrapper.CustomerAfterWrapper;
import com.ruoyi.doc.service.ICustomerAfterService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 客户售后Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@Service
public class CustomerAfterServiceImpl extends BaseService<CustomerAfterWrapper> implements ICustomerAfterService {
    @Resource
    private CustomerAfterMapper customerAfterMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        CustomerAfter query = new CustomerAfter();
        query.setCode(code);
        return Optional.of(query)
                .map(customerAfterMapper::selectCustomerAfterList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public CustomerAfterWrapper wrapper(CustomerAfter customerAfter) {
        CustomerAfterWrapper wrapper = new CustomerAfterWrapper(customerAfter);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(CustomerAfterWrapper wrapper, ServiceFunction<CustomerAfterWrapper> function) {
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
     * 查询客户售后
     *
     * @param id 客户售后主键
     * @return 客户售后
     */
    @Override
    public CustomerAfterWrapper selectCustomerAfterById(Long id) {
        return this.wrapper(customerAfterMapper.selectCustomerAfterById(id));
    }

    /**
     * 查询客户售后列表
     *
     * @param customerAfter 客户售后
     * @return 客户售后
     */
    @Override
    public List<CustomerAfter> selectCustomerAfterList(CustomerAfter customerAfter) {
        return customerAfterMapper.selectCustomerAfterList(customerAfter);
    }

    /**
     * 新增客户售后
     *
     * @param customerAfter 客户售后
     * @return 结果
     */
    @Transactional
    @Override
    public int insertCustomerAfter(CustomerAfterWrapper customerAfter) {
        customerAfter.setTenantId(getTenantId());
        return this.addRel(customerAfter, customerAfterMapper::insertCustomerAfter);
    }

    @Transactional
    @Override
    public int insertCustomerAfterBatch(List<CustomerAfterWrapper> customerAfterList) {
        return StreamUtil.of(customerAfterList)
                .mapToInt(this::insertCustomerAfter)
                .sum();
    }

    /**
     * 修改客户售后
     *
     * @param customerAfter 客户售后
     * @return 结果
     */
    @Transactional
    @Override
    public int updateCustomerAfter(CustomerAfterWrapper customerAfter) {
        this.deleteRel(customerAfter.getId());
        customerAfter.setVersion(customerAfter.getVersion() + 1);
        return checkVersion(this.addRel(customerAfter, customerAfterMapper::updateCustomerAfter));
    }

    /**
     * 修改客户售后 不包含子表数据
     *
     * @param customerAfter 客户售后
     * @return 结果
     */
    @Transactional
    @Override
    public int updateCustomerAfterOrigin(CustomerAfterWrapper customerAfter) {
        customerAfter.setVersion(customerAfter.getVersion() + 1);
        return checkVersion(customerAfterMapper.updateCustomerAfter(customerAfter));
    }

    @Transactional
    @Override
    public int updateCustomerAfterBatch(List<CustomerAfterWrapper> customerAfterList) {
        return StreamUtil.of(customerAfterList)
                .mapToInt(this::updateCustomerAfter)
                .sum();
    }

    /**
     * 批量删除客户售后 - (逻辑删除)
     *
     * @param ids 需要删除的客户售后主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerAfterByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return customerAfterMapper.deleteCustomerAfterByIds(ids);
    }

    /**
     * 批量删除客户售后 - (物理删除)
     *
     * @param ids 需要删除的客户售后主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerAfterByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return customerAfterMapper.deleteCustomerAfterByIdsReal(ids);
    }

    /**
     * 删除客户售后信息 - (逻辑删除)
     *
     * @param id 客户售后主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerAfterById(Long id) {
        this.deleteRel(id);
        return customerAfterMapper.deleteCustomerAfterById(id);
    }

    /**
     * 删除客户售后信息 - (物理删除)
     *
     * @param id 客户售后主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerAfterByIdReal(Long id) {
        this.deleteRel(id);
        return customerAfterMapper.deleteCustomerAfterByIdReal(id);
    }
}
