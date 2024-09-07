package com.ruoyi.business.doc.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.doc.mapper.CustomerAfterMapper;
import com.ruoyi.business.doc.domain.CustomerAfter;
import com.ruoyi.business.doc.service.ICustomerAfterService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 客户售后Service业务层处理
 *
 * @author hongru
 * @date 2024-09-08
 */
@Service
public class CustomerAfterServiceImpl implements ICustomerAfterService {
    @Resource
    private CustomerAfterMapper customerAfterMapper;

    /**
     * 查询客户售后
     *
     * @param id 客户售后主键
     * @return 客户售后
     */
    @Override
    public CustomerAfter selectCustomerAfterById(Long id) {
        return customerAfterMapper.selectCustomerAfterById(id);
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
    @Override
    public int insertCustomerAfter(CustomerAfter customerAfter) {
        return customerAfterMapper.insertCustomerAfter(customerAfter);
    }

    @Transactional
    @Override
    public int insertCustomerAfterBatch(List<CustomerAfter> customerAfterList) {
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
    @Override
    public int updateCustomerAfter(CustomerAfter customerAfter) {
        return customerAfterMapper.updateCustomerAfter(customerAfter);
    }

    @Transactional
    @Override
    public int updateCustomerAfterBatch(List<CustomerAfter> customerAfterList) {
        return StreamUtil.of(customerAfterList)
                .mapToInt(this::updateCustomerAfter)
                .sum();
    }

    /**
     * 批量删除客户售后
     *
     * @param ids 需要删除的客户售后主键
     * @return 结果
     */
    @Override
    public int deleteCustomerAfterByIds(Long[] ids) {
        return customerAfterMapper.deleteCustomerAfterByIds(ids);
    }

    /**
     * 删除客户售后信息
     *
     * @param id 客户售后主键
     * @return 结果
     */
    @Override
    public int deleteCustomerAfterById(Long id) {
        return customerAfterMapper.deleteCustomerAfterById(id);
    }
}
