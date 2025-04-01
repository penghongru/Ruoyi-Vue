package com.ruoyi.doc.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.doc.mapper.CustomerFollowMapper;
import com.ruoyi.doc.domain.CustomerFollow;
import com.ruoyi.doc.domain.wrapper.CustomerFollowWrapper;
import com.ruoyi.doc.service.ICustomerFollowService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 客户跟进Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@Service
public class CustomerFollowServiceImpl extends BaseService<CustomerFollowWrapper> implements ICustomerFollowService {
    @Resource
    private CustomerFollowMapper customerFollowMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        CustomerFollow query = new CustomerFollow();
        query.setCode(code);
        return Optional.of(query)
                .map(customerFollowMapper::selectCustomerFollowList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public CustomerFollowWrapper wrapper(CustomerFollow customerFollow) {
        CustomerFollowWrapper wrapper = new CustomerFollowWrapper(customerFollow);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(CustomerFollowWrapper wrapper, ServiceFunction<CustomerFollowWrapper> function) {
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
     * 查询客户跟进
     *
     * @param id 客户跟进主键
     * @return 客户跟进
     */
    @Override
    public CustomerFollowWrapper selectCustomerFollowById(Long id) {
        return this.wrapper(customerFollowMapper.selectCustomerFollowById(id));
    }

    /**
     * 查询客户跟进列表
     *
     * @param customerFollow 客户跟进
     * @return 客户跟进
     */
    @Override
    public List<CustomerFollow> selectCustomerFollowList(CustomerFollow customerFollow) {
        return customerFollowMapper.selectCustomerFollowList(customerFollow);
    }

    /**
     * 新增客户跟进
     *
     * @param customerFollow 客户跟进
     * @return 结果
     */
    @Transactional
    @Override
    public int insertCustomerFollow(CustomerFollowWrapper customerFollow) {
        customerFollow.setTenantId(getTenantId());
        return this.addRel(customerFollow, customerFollowMapper::insertCustomerFollow);
    }

    @Transactional
    @Override
    public int insertCustomerFollowBatch(List<CustomerFollowWrapper> customerFollowList) {
        return StreamUtil.of(customerFollowList)
                .mapToInt(this::insertCustomerFollow)
                .sum();
    }

    /**
     * 修改客户跟进
     *
     * @param customerFollow 客户跟进
     * @return 结果
     */
    @Transactional
    @Override
    public int updateCustomerFollow(CustomerFollowWrapper customerFollow) {
        this.deleteRel(customerFollow.getId());
        customerFollow.setVersion(customerFollow.getVersion() + 1);
        return checkVersion(this.addRel(customerFollow, customerFollowMapper::updateCustomerFollow));
    }

    /**
     * 修改客户跟进 不包含子表数据
     *
     * @param customerFollow 客户跟进
     * @return 结果
     */
    @Transactional
    @Override
    public int updateCustomerFollowOrigin(CustomerFollowWrapper customerFollow) {
        customerFollow.setVersion(customerFollow.getVersion() + 1);
        return checkVersion(customerFollowMapper.updateCustomerFollow(customerFollow));
    }

    @Transactional
    @Override
    public int updateCustomerFollowBatch(List<CustomerFollowWrapper> customerFollowList) {
        return StreamUtil.of(customerFollowList)
                .mapToInt(this::updateCustomerFollow)
                .sum();
    }

    /**
     * 批量删除客户跟进 - (逻辑删除)
     *
     * @param ids 需要删除的客户跟进主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerFollowByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return customerFollowMapper.deleteCustomerFollowByIds(ids);
    }

    /**
     * 批量删除客户跟进 - (物理删除)
     *
     * @param ids 需要删除的客户跟进主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerFollowByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return customerFollowMapper.deleteCustomerFollowByIdsReal(ids);
    }

    /**
     * 删除客户跟进信息 - (逻辑删除)
     *
     * @param id 客户跟进主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerFollowById(Long id) {
        this.deleteRel(id);
        return customerFollowMapper.deleteCustomerFollowById(id);
    }

    /**
     * 删除客户跟进信息 - (物理删除)
     *
     * @param id 客户跟进主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomerFollowByIdReal(Long id) {
        this.deleteRel(id);
        return customerFollowMapper.deleteCustomerFollowByIdReal(id);
    }
}
