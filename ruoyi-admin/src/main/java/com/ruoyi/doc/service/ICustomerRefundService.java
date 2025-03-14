package com.ruoyi.doc.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.doc.domain.CustomerRefund;
import com.ruoyi.doc.domain.wrapper.CustomerRefundWrapper;

/**
 * 客户回访Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
public interface ICustomerRefundService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取客户回访包装数据
     *
     * @return
     */
    CustomerRefundWrapper wrapper(CustomerRefund customerRefund);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(CustomerRefundWrapper wrapper, ServiceFunction<CustomerRefundWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询客户回访
     *
     * @param id 客户回访主键
     * @return 客户回访
     */
    CustomerRefundWrapper selectCustomerRefundById(Long id);

    /**
     * 查询客户回访列表
     *
     * @param customerRefund 客户回访
     * @return 客户回访集合
     */
    List<CustomerRefund> selectCustomerRefundList(CustomerRefund customerRefund);

    /**
     * 新增客户回访
     *
     * @param customerRefund 客户回访
     * @return 结果
     */
    int insertCustomerRefund(CustomerRefundWrapper customerRefund);

    /**
     * 批量新增客户回访
     *
     * @param customerRefundList 客户回访集合
     * @return 结果
     */
    int insertCustomerRefundBatch(List<CustomerRefundWrapper> customerRefundList);

    /**
     * 修改客户回访
     *
     * @param customerRefund 客户回访
     * @return 结果
     */
    int updateCustomerRefund(CustomerRefundWrapper customerRefund);

    /**
     * 修改客户回访 不包含子表数据
     *
     * @param customerRefund 客户回访
     * @return 结果
     */
    int updateCustomerRefundOrigin(CustomerRefundWrapper customerRefund);

    /**
     * 批量修改客户回访
     *
     * @param customerRefundList 客户回访集合
     * @return 结果
     */
    int updateCustomerRefundBatch(List<CustomerRefundWrapper> customerRefundList);

    /**
     * 批量删除客户回访 - (逻辑删除)
     *
     * @param ids 需要删除的客户回访主键集合
     * @return 结果
     */
    int deleteCustomerRefundByIds(Long[] ids);

    /**
     * 批量删除客户回访 - (物理删除)
     *
     * @param ids 需要删除的客户回访主键集合
     * @return 结果
     */
    int deleteCustomerRefundByIdsReal(Long[] ids);

    /**
     * 删除客户回访信息 - (逻辑删除)
     *
     * @param id 客户回访主键
     * @return 结果
     */
    int deleteCustomerRefundById(Long id);

    /**
     * 删除客户回访信息 - (物理删除)
     *
     * @param id 客户回访主键
     * @return 结果
     */
    int deleteCustomerRefundByIdReal(Long id);
}
