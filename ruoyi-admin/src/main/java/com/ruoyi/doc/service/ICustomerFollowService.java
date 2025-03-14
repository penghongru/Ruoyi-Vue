package com.ruoyi.doc.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.doc.domain.CustomerFollow;
import com.ruoyi.doc.domain.wrapper.CustomerFollowWrapper;

/**
 * 客户跟进Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
public interface ICustomerFollowService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取客户跟进包装数据
     *
     * @return
     */
    CustomerFollowWrapper wrapper(CustomerFollow customerFollow);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(CustomerFollowWrapper wrapper, ServiceFunction<CustomerFollowWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询客户跟进
     *
     * @param id 客户跟进主键
     * @return 客户跟进
     */
    CustomerFollowWrapper selectCustomerFollowById(Long id);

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
    int insertCustomerFollow(CustomerFollowWrapper customerFollow);

    /**
     * 批量新增客户跟进
     *
     * @param customerFollowList 客户跟进集合
     * @return 结果
     */
    int insertCustomerFollowBatch(List<CustomerFollowWrapper> customerFollowList);

    /**
     * 修改客户跟进
     *
     * @param customerFollow 客户跟进
     * @return 结果
     */
    int updateCustomerFollow(CustomerFollowWrapper customerFollow);

    /**
     * 修改客户跟进 不包含子表数据
     *
     * @param customerFollow 客户跟进
     * @return 结果
     */
    int updateCustomerFollowOrigin(CustomerFollowWrapper customerFollow);

    /**
     * 批量修改客户跟进
     *
     * @param customerFollowList 客户跟进集合
     * @return 结果
     */
    int updateCustomerFollowBatch(List<CustomerFollowWrapper> customerFollowList);

    /**
     * 批量删除客户跟进 - (逻辑删除)
     *
     * @param ids 需要删除的客户跟进主键集合
     * @return 结果
     */
    int deleteCustomerFollowByIds(Long[] ids);

    /**
     * 批量删除客户跟进 - (物理删除)
     *
     * @param ids 需要删除的客户跟进主键集合
     * @return 结果
     */
    int deleteCustomerFollowByIdsReal(Long[] ids);

    /**
     * 删除客户跟进信息 - (逻辑删除)
     *
     * @param id 客户跟进主键
     * @return 结果
     */
    int deleteCustomerFollowById(Long id);

    /**
     * 删除客户跟进信息 - (物理删除)
     *
     * @param id 客户跟进主键
     * @return 结果
     */
    int deleteCustomerFollowByIdReal(Long id);
}
