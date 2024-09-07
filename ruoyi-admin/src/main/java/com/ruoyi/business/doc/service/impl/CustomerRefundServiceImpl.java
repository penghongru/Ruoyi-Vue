package com.ruoyi.business.doc.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.doc.mapper.CustomerRefundMapper;
import com.ruoyi.business.doc.domain.CustomerRefund;
import com.ruoyi.business.doc.service.ICustomerRefundService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 客户回访Service业务层处理
 *
 * @author hongru
 * @date 2024-09-08
 */
@Service
public class CustomerRefundServiceImpl implements ICustomerRefundService {
    @Resource
    private CustomerRefundMapper customerRefundMapper;

    /**
     * 查询客户回访
     *
     * @param id 客户回访主键
     * @return 客户回访
     */
    @Override
    public CustomerRefund selectCustomerRefundById(Long id) {
        return customerRefundMapper.selectCustomerRefundById(id);
    }

    /**
     * 查询客户回访列表
     *
     * @param customerRefund 客户回访
     * @return 客户回访
     */
    @Override
    public List<CustomerRefund> selectCustomerRefundList(CustomerRefund customerRefund) {
        return customerRefundMapper.selectCustomerRefundList(customerRefund);
    }

    /**
     * 新增客户回访
     *
     * @param customerRefund 客户回访
     * @return 结果
     */
    @Override
    public int insertCustomerRefund(CustomerRefund customerRefund) {
        return customerRefundMapper.insertCustomerRefund(customerRefund);
    }

    @Transactional
    @Override
    public int insertCustomerRefundBatch(List<CustomerRefund> customerRefundList) {
        return StreamUtil.of(customerRefundList)
                .mapToInt(this::insertCustomerRefund)
                .sum();
    }

    /**
     * 修改客户回访
     *
     * @param customerRefund 客户回访
     * @return 结果
     */
    @Override
    public int updateCustomerRefund(CustomerRefund customerRefund) {
        return customerRefundMapper.updateCustomerRefund(customerRefund);
    }

    @Transactional
    @Override
    public int updateCustomerRefundBatch(List<CustomerRefund> customerRefundList) {
        return StreamUtil.of(customerRefundList)
                .mapToInt(this::updateCustomerRefund)
                .sum();
    }

    /**
     * 批量删除客户回访
     *
     * @param ids 需要删除的客户回访主键
     * @return 结果
     */
    @Override
    public int deleteCustomerRefundByIds(Long[] ids) {
        return customerRefundMapper.deleteCustomerRefundByIds(ids);
    }

    /**
     * 删除客户回访信息
     *
     * @param id 客户回访主键
     * @return 结果
     */
    @Override
    public int deleteCustomerRefundById(Long id) {
        return customerRefundMapper.deleteCustomerRefundById(id);
    }
}
