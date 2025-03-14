package com.ruoyi.doc.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.doc.domain.CustomerAfter;
import com.ruoyi.doc.domain.wrapper.CustomerAfterWrapper;

/**
 * 客户售后Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
public interface ICustomerAfterService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取客户售后包装数据
     *
     * @return
     */
    CustomerAfterWrapper wrapper(CustomerAfter customerAfter);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(CustomerAfterWrapper wrapper, ServiceFunction<CustomerAfterWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询客户售后
     *
     * @param id 客户售后主键
     * @return 客户售后
     */
    CustomerAfterWrapper selectCustomerAfterById(Long id);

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
    int insertCustomerAfter(CustomerAfterWrapper customerAfter);

    /**
     * 批量新增客户售后
     *
     * @param customerAfterList 客户售后集合
     * @return 结果
     */
    int insertCustomerAfterBatch(List<CustomerAfterWrapper> customerAfterList);

    /**
     * 修改客户售后
     *
     * @param customerAfter 客户售后
     * @return 结果
     */
    int updateCustomerAfter(CustomerAfterWrapper customerAfter);

    /**
     * 修改客户售后 不包含子表数据
     *
     * @param customerAfter 客户售后
     * @return 结果
     */
    int updateCustomerAfterOrigin(CustomerAfterWrapper customerAfter);

    /**
     * 批量修改客户售后
     *
     * @param customerAfterList 客户售后集合
     * @return 结果
     */
    int updateCustomerAfterBatch(List<CustomerAfterWrapper> customerAfterList);

    /**
     * 批量删除客户售后 - (逻辑删除)
     *
     * @param ids 需要删除的客户售后主键集合
     * @return 结果
     */
    int deleteCustomerAfterByIds(Long[] ids);

    /**
     * 批量删除客户售后 - (物理删除)
     *
     * @param ids 需要删除的客户售后主键集合
     * @return 结果
     */
    int deleteCustomerAfterByIdsReal(Long[] ids);

    /**
     * 删除客户售后信息 - (逻辑删除)
     *
     * @param id 客户售后主键
     * @return 结果
     */
    int deleteCustomerAfterById(Long id);

    /**
     * 删除客户售后信息 - (物理删除)
     *
     * @param id 客户售后主键
     * @return 结果
     */
    int deleteCustomerAfterByIdReal(Long id);
}
