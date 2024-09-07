package com.ruoyi.business.doc.service;

import java.util.List;

import com.ruoyi.business.doc.domain.CustomerRefund;

/**
 * 客户回访Service接口
 *
 * @author hongru
 * @date 2024-09-08
 */
public interface ICustomerRefundService {
    /**
     * 查询客户回访
     *
     * @param id 客户回访主键
     * @return 客户回访
     */
    CustomerRefund selectCustomerRefundById(Long id);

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
    int insertCustomerRefund(CustomerRefund customerRefund);

    /**
     * 批量新增客户回访
     *
     * @param customerRefundList 客户回访集合
     * @return 结果
     */
    int insertCustomerRefundBatch(List<CustomerRefund> customerRefundList);

    /**
     * 修改客户回访
     *
     * @param customerRefund 客户回访
     * @return 结果
     */
    int updateCustomerRefund(CustomerRefund customerRefund);

    /**
     * 批量修改客户回访
     *
     * @param customerRefundList 客户回访集合
     * @return 结果
     */
    int updateCustomerRefundBatch(List<CustomerRefund> customerRefundList);

    /**
     * 批量删除客户回访
     *
     * @param ids 需要删除的客户回访主键集合
     * @return 结果
     */
    int deleteCustomerRefundByIds(Long[] ids);

    /**
     * 删除客户回访信息
     *
     * @param id 客户回访主键
     * @return 结果
     */
    int deleteCustomerRefundById(Long id);
}
