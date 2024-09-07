package com.ruoyi.business.doc.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.doc.mapper.CustomerFollowMapper;
import com.ruoyi.business.doc.domain.CustomerFollow;
import com.ruoyi.business.doc.service.ICustomerFollowService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 客户跟进Service业务层处理
 *
 * @author hongru
 * @date 2024-09-08
 */
@Service
public class CustomerFollowServiceImpl implements ICustomerFollowService {
    @Resource
    private CustomerFollowMapper customerFollowMapper;

    /**
     * 查询客户跟进
     *
     * @param id 客户跟进主键
     * @return 客户跟进
     */
    @Override
    public CustomerFollow selectCustomerFollowById(Long id) {
        return customerFollowMapper.selectCustomerFollowById(id);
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
    @Override
    public int insertCustomerFollow(CustomerFollow customerFollow) {
        return customerFollowMapper.insertCustomerFollow(customerFollow);
    }

    @Transactional
    @Override
    public int insertCustomerFollowBatch(List<CustomerFollow> customerFollowList) {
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
    @Override
    public int updateCustomerFollow(CustomerFollow customerFollow) {
        return customerFollowMapper.updateCustomerFollow(customerFollow);
    }

    @Transactional
    @Override
    public int updateCustomerFollowBatch(List<CustomerFollow> customerFollowList) {
        return StreamUtil.of(customerFollowList)
                .mapToInt(this::updateCustomerFollow)
                .sum();
    }

    /**
     * 批量删除客户跟进
     *
     * @param ids 需要删除的客户跟进主键
     * @return 结果
     */
    @Override
    public int deleteCustomerFollowByIds(Long[] ids) {
        return customerFollowMapper.deleteCustomerFollowByIds(ids);
    }

    /**
     * 删除客户跟进信息
     *
     * @param id 客户跟进主键
     * @return 结果
     */
    @Override
    public int deleteCustomerFollowById(Long id) {
        return customerFollowMapper.deleteCustomerFollowById(id);
    }
}
