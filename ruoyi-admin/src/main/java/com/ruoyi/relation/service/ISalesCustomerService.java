package com.ruoyi.relation.service;

import java.util.List;
import com.ruoyi.relation.domain.SalesCustomer;

/**
 * 销售客户Service接口
 * 
 * @author hongru
 * @date 2023-12-01
 */
public interface ISalesCustomerService {
    /**
     * 查询销售客户
     * 
     * @param id 销售客户主键
     * @return 销售客户
     */
     SalesCustomer selectSalesCustomerById(Long id);

    /**
     * 查询销售客户列表
     * 
     * @param salesCustomer 销售客户
     * @return 销售客户集合
     */
     List<SalesCustomer> selectSalesCustomerList(SalesCustomer salesCustomer);

    /**
     * 新增销售客户
     * 
     * @param salesCustomer 销售客户
     * @return 结果
     */
     int insertSalesCustomer(SalesCustomer salesCustomer);

    /**
     * 修改销售客户
     * 
     * @param salesCustomer 销售客户
     * @return 结果
     */
     int updateSalesCustomer(SalesCustomer salesCustomer);

    /**
     * 批量删除销售客户
     * 
     * @param ids 需要删除的销售客户主键集合
     * @return 结果
     */
     int deleteSalesCustomerByIds(Long[] ids);

    /**
     * 删除销售客户信息
     * 
     * @param id 销售客户主键
     * @return 结果
     */
     int deleteSalesCustomerById(Long id);
}
