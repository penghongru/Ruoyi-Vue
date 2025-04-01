package com.ruoyi.doc.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.doc.mapper.CustomerRefundMapper;
import com.ruoyi.doc.domain.CustomerRefund;
import com.ruoyi.doc.domain.wrapper.CustomerRefundWrapper;
import com.ruoyi.doc.service.ICustomerRefundService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 客户回访Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@Service
public class CustomerRefundServiceImpl extends BaseService<CustomerRefundWrapper> implements ICustomerRefundService {
    @Resource
    private CustomerRefundMapper customerRefundMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        CustomerRefund query = new CustomerRefund();
        query.setCode(code);
        return Optional.of(query)
                .map(customerRefundMapper::selectCustomerRefundList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public CustomerRefundWrapper wrapper(CustomerRefund customerRefund) {
        CustomerRefundWrapper wrapper = new CustomerRefundWrapper(customerRefund);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(CustomerRefundWrapper wrapper, ServiceFunction<CustomerRefundWrapper> function) {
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
     * 查询客户回访
     *
     * @param id 客户回访主键
     * @return 客户回访
     */
    @Override
    public CustomerRefundWrapper selectCustomerRefundById(Long id) {
        return this.wrapper(customerRefundMapper.selectCustomerRefundById(id));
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
    @Transactional
    @Override
    public int insertCustomerRefund(CustomerRefundWrapper customerRefund) {
        customerRefund.setTenantId(getTenantId());
        return this.addRel(customerRefund, customerRefundMapper::insertCustomerRefund);
    }

    @Transactional
    @Override
    public int insertCustomerRefundBatch(List<CustomerRefundWrapper> customerRefundList) {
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
    @Transactional
    @Override
    public int updateCustomerRefund(CustomerRefundWrapper customerRefund) {
        this.deleteRel(customerRefund.getId());
        customerRefund.setVersion(customerRefund.getVersion() + 1);
        return checkVersion(this.addRel(customerRefund, customerRefundMapper::updateCustomerRefund));
    }

    /**
     * 修改客户回访 不包含子表数据
     *
     * @param customerRefund 客户回访
     * @return 结果
     */
    @Transactional
    @Override
    public int updateCustomerRefundOrigin(CustomerRefundWrapper customerRefund) {
        customerRefund.setVersion(customerRefund.getVersion() + 1);
        return checkVersion(customerRefundMapper.updateCustomerRefund(customerRefund));
    }

    @Transactional
    @Override
    public int updateCustomerRefundBatch(List<CustomerRefundWrapper> customerRefundList) {
        return StreamUtil.of(customerRefundList)
                .mapToInt(this::updateCustomerRefund)
                .sum();
    }

    /**
     * 批量删除客户回访 - (逻辑删除)
     *
     * @param ids 需要删除的客户回访主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerRefundByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return customerRefundMapper.deleteCustomerRefundByIds(ids);
    }

    /**
     * 批量删除客户回访 - (物理删除)
     *
     * @param ids 需要删除的客户回访主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerRefundByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return customerRefundMapper.deleteCustomerRefundByIdsReal(ids);
    }

    /**
     * 删除客户回访信息 - (逻辑删除)
     *
     * @param id 客户回访主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerRefundById(Long id) {
        this.deleteRel(id);
        return customerRefundMapper.deleteCustomerRefundById(id);
    }

    /**
     * 删除客户回访信息 - (物理删除)
     *
     * @param id 客户回访主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerRefundByIdReal(Long id) {
        this.deleteRel(id);
        return customerRefundMapper.deleteCustomerRefundByIdReal(id);
    }
}
