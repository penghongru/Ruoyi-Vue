package com.ruoyi.business.doc.service;

import java.util.List;

import com.ruoyi.business.doc.domain.CustomerFollow;

/**
 * 客户跟进Service接口
 *
 * @author hongru
 * @date 2024-09-08
 */
public interface ICustomerFollowService {
    /**
     * 查询客户跟进
     *
     * @param id 客户跟进主键
     * @return 客户跟进
     */
    CustomerFollow selectCustomerFollowById(Long id);

    /**
     * 查询客户跟进列表
     *
     * @param customerFollow 客户跟进
     * @return 客户跟进集合
     */
    List<CustomerFollow> selectCustomerFollowList(CustomerFollow customerFollow);

    /**
     * 新增客户跟进
     *
     * @param customerFollow 客户跟进
     * @return 结果
     */
    int insertCustomerFollow(CustomerFollow customerFollow);

    /**
     * 批量新增客户跟进
     *
     * @param customerFollowList 客户跟进集合
     * @return 结果
     */
    int insertCustomerFollowBatch(List<CustomerFollow> customerFollowList);

    /**
     * 修改客户跟进
     *
     * @param customerFollow 客户跟进
     * @return 结果
     */
    int updateCustomerFollow(CustomerFollow customerFollow);

    /**
     * 批量修改客户跟进
     *
     * @param customerFollowList 客户跟进集合
     * @return 结果
     */
    int updateCustomerFollowBatch(List<CustomerFollow> customerFollowList);

    /**
     * 批量删除客户跟进
     *
     * @param ids 需要删除的客户跟进主键集合
     * @return 结果
     */
    int deleteCustomerFollowByIds(Long[] ids);

    /**
     * 删除客户跟进信息
     *
     * @param id 客户跟进主键
     * @return 结果
     */
    int deleteCustomerFollowById(Long id);
}
