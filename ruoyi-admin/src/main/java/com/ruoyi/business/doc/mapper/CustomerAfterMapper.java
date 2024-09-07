package com.ruoyi.business.doc.mapper;

import java.util.List;

import com.ruoyi.business.doc.domain.CustomerAfter;

/**
 * 客户售后Mapper接口
 *
 * @author hongru
 * @date 2024-09-08
 */
public interface CustomerAfterMapper {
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
     * 修改客户售后
     *
     * @param customerAfter 客户售后
     * @return 结果
     */
    int updateCustomerAfter(CustomerAfter customerAfter);

    /**
     * 删除客户售后
     *
     * @param id 客户售后主键
     * @return 结果
     */
    int deleteCustomerAfterById(Long id);

    /**
     * 批量删除客户售后
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCustomerAfterByIds(Long[] ids);
}
