package com.ruoyi.business.doc.service;

import java.util.List;

import com.ruoyi.business.doc.domain.CustomerAfter;

/**
 * 客户售后Service接口
 *
 * @author hongru
 * @date 2024-09-08
 */
public interface ICustomerAfterService {
    /**
     * 查询客户售后
     *
     * @param id 客户售后主键
     * @return 客户售后
     */
    CustomerAfter selectCustomerAfterById(Long id);

    /**
     * 查询客户售后列表
     *
     * @param customerAfter 客户售后
     * @return 客户售后集合
     */
    List<CustomerAfter> selectCustomerAfterList(CustomerAfter customerAfter);

    /**
     * 新增客户售后
     *
     * @param customerAfter 客户售后
     * @return 结果
     */
    int insertCustomerAfter(CustomerAfter customerAfter);

    /**
     * 批量新增客户售后
     *
     * @param customerAfterList 客户售后集合
     * @return 结果
     */
    int insertCustomerAfterBatch(List<CustomerAfter> customerAfterList);

    /**
     * 修改客户售后
     *
     * @param customerAfter 客户售后
     * @return 结果
     */
    int updateCustomerAfter(CustomerAfter customerAfter);

    /**
     * 批量修改客户售后
     *
     * @param customerAfterList 客户售后集合
     * @return 结果
     */
    int updateCustomerAfterBatch(List<CustomerAfter> customerAfterList);

    /**
     * 批量删除客户售后
     *
     * @param ids 需要删除的客户售后主键集合
     * @return 结果
     */
    int deleteCustomerAfterByIds(Long[] ids);

    /**
     * 删除客户售后信息
     *
     * @param id 客户售后主键
     * @return 结果
     */
    int deleteCustomerAfterById(Long id);
}
