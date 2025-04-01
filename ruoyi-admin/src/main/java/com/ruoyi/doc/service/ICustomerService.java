package com.ruoyi.doc.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.doc.domain.Customer;
import com.ruoyi.doc.domain.wrapper.CustomerWrapper;

/**
 * 客户管理Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
public interface ICustomerService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取客户管理包装数据
     *
     * @return
     */
    CustomerWrapper wrapper(Customer customer);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(CustomerWrapper wrapper, ServiceFunction<CustomerWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询客户管理
     *
     * @param id 客户管理主键
     * @return 客户管理
     */
    CustomerWrapper selectCustomerById(Long id);

    /**
     * 查询客户管理列表
     *
     * @param customer 客户管理
     * @return 客户管理集合
     */
    List<Customer> selectCustomerList(Customer customer);

    /**
     * 新增客户管理
     *
     * @param customer 客户管理
     * @return 结果
     */
    int insertCustomer(CustomerWrapper customer);

    /**
     * 批量新增客户管理
     *
     * @param customerList 客户管理集合
     * @return 结果
     */
    int insertCustomerBatch(List<CustomerWrapper> customerList);

    /**
     * 修改客户管理
     *
     * @param customer 客户管理
     * @return 结果
     */
    int updateCustomer(CustomerWrapper customer);

    /**
     * 修改客户管理 不包含子表数据
     *
     * @param customer 客户管理
     * @return 结果
     */
    int updateCustomerOrigin(CustomerWrapper customer);

    /**
     * 批量修改客户管理
     *
     * @param customerList 客户管理集合
     * @return 结果
     */
    int updateCustomerBatch(List<CustomerWrapper> customerList);

    /**
     * 批量删除客户管理 - (逻辑删除)
     *
     * @param ids 需要删除的客户管理主键集合
     * @return 结果
     */
    int deleteCustomerByIds(Long[] ids);

    /**
     * 批量删除客户管理 - (物理删除)
     *
     * @param ids 需要删除的客户管理主键集合
     * @return 结果
     */
    int deleteCustomerByIdsReal(Long[] ids);

    /**
     * 删除客户管理信息 - (逻辑删除)
     *
     * @param id 客户管理主键
     * @return 结果
     */
    int deleteCustomerById(Long id);

    /**
     * 删除客户管理信息 - (物理删除)
     *
     * @param id 客户管理主键
     * @return 结果
     */
    int deleteCustomerByIdReal(Long id);
}
