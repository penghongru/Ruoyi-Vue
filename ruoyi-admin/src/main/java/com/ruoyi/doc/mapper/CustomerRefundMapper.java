package com.ruoyi.doc.mapper;

import java.util.List;

import com.ruoyi.doc.domain.CustomerRefund;

/**
 * 客户回访Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
public interface CustomerRefundMapper {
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
     * 修改客户回访
     * 
     * @param customerRefund 客户回访
     * @return 结果
     */
    int updateCustomerRefund(CustomerRefund customerRefund);

    /**
     * 删除客户回访 - (逻辑删除)
     * 
     * @param id 客户回访主键
     * @return 结果
     */
    int deleteCustomerRefundById(Long id);

    /**
     * 删除客户回访 - (物理删除)
     *
     * @param id 客户回访主键
     * @return 结果
     */
    int deleteCustomerRefundByIdReal(Long id);

    /**
     * 批量删除客户回访 - (逻辑删除)
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCustomerRefundByIds(Long[] ids);

    /**
     * 批量删除客户回访 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCustomerRefundByIdsReal(Long[] ids);
}
