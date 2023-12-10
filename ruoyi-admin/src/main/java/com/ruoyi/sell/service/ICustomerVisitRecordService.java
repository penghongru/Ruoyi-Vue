package com.ruoyi.sell.service;

import java.util.List;
import com.ruoyi.sell.domain.CustomerVisitRecord;
import com.ruoyi.sell.domain.CustomerVisitRecordWrapper;

/**
 * 销售客户拜访记录Service接口
 * 
 * @author hongru
 * @date 2023-12-10
 */
public interface ICustomerVisitRecordService {
    CustomerVisitRecordWrapper wrapper(CustomerVisitRecord supplierVisitRecord);

    /**
     * 查询销售客户拜访记录
     * 
     * @param id 销售客户拜访记录主键
     * @return 销售客户拜访记录
     */
     CustomerVisitRecord selectCustomerVisitRecordById(Long id);

    /**
     * 查询销售客户拜访记录列表
     * 
     * @param customerVisitRecord 销售客户拜访记录
     * @return 销售客户拜访记录集合
     */
     List<CustomerVisitRecord> selectCustomerVisitRecordList(CustomerVisitRecord customerVisitRecord);

    /**
     * 新增销售客户拜访记录
     * 
     * @param customerVisitRecord 销售客户拜访记录
     * @return 结果
     */
     CustomerVisitRecord insertCustomerVisitRecord(CustomerVisitRecord customerVisitRecord);

    /**
     * 修改销售客户拜访记录
     * 
     * @param customerVisitRecord 销售客户拜访记录
     * @return 结果
     */
     CustomerVisitRecord updateCustomerVisitRecord(CustomerVisitRecord customerVisitRecord);

    /**
     * 批量删除销售客户拜访记录
     * 
     * @param ids 需要删除的销售客户拜访记录主键集合
     * @return 结果
     */
     int deleteCustomerVisitRecordByIds(Long[] ids);

    /**
     * 删除销售客户拜访记录信息
     * 
     * @param id 销售客户拜访记录主键
     * @return 结果
     */
     int deleteCustomerVisitRecordById(Long id);
}
