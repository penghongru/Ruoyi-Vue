package com.ruoyi.business.doc.mapper;

import java.util.List;

import com.ruoyi.business.doc.domain.CustomerFollow;

/**
 * 客户跟进Mapper接口
 *
 * @author hongru
 * @date 2024-09-08
 */
public interface CustomerFollowMapper {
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
     * 修改客户跟进
     *
     * @param customerFollow 客户跟进
     * @return 结果
     */
    int updateCustomerFollow(CustomerFollow customerFollow);

    /**
     * 删除客户跟进
     *
     * @param id 客户跟进主键
     * @return 结果
     */
    int deleteCustomerFollowById(Long id);

    /**
     * 批量删除客户跟进
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCustomerFollowByIds(Long[] ids);
}
