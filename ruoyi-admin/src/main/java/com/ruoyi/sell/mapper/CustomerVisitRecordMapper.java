package com.ruoyi.sell.mapper;

import java.util.List;
import com.ruoyi.sell.domain.CustomerVisitRecord;

/**
 * 销售客户拜访记录Mapper接口
 * 
 * @author hongru
 * @date 2023-12-10
 */
public interface CustomerVisitRecordMapper {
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
     int insertCustomerVisitRecord(CustomerVisitRecord customerVisitRecord);

    /**
     * 修改销售客户拜访记录
     * 
     * @param customerVisitRecord 销售客户拜访记录
     * @return 结果
     */
     int updateCustomerVisitRecord(CustomerVisitRecord customerVisitRecord);

    /**
     * 删除销售客户拜访记录
     * 
     * @param id 销售客户拜访记录主键
     * @return 结果
     */
     int deleteCustomerVisitRecordById(Long id);

    /**
     * 批量删除销售客户拜访记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteCustomerVisitRecordByIds(Long[] ids);
}
