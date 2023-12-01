package com.ruoyi.relation.service;

import java.util.List;
import com.ruoyi.relation.domain.SalesCustomerVisitRecord;

/**
 * 销售客户拜访记录Service接口
 * 
 * @author hongru
 * @date 2023-12-01
 */
public interface ISalesCustomerVisitRecordService {
    /**
     * 查询销售客户拜访记录
     * 
     * @param id 销售客户拜访记录主键
     * @return 销售客户拜访记录
     */
     SalesCustomerVisitRecord selectSalesCustomerVisitRecordById(Long id);

    /**
     * 查询销售客户拜访记录列表
     * 
     * @param salesCustomerVisitRecord 销售客户拜访记录
     * @return 销售客户拜访记录集合
     */
     List<SalesCustomerVisitRecord> selectSalesCustomerVisitRecordList(SalesCustomerVisitRecord salesCustomerVisitRecord);

    /**
     * 新增销售客户拜访记录
     * 
     * @param salesCustomerVisitRecord 销售客户拜访记录
     * @return 结果
     */
     int insertSalesCustomerVisitRecord(SalesCustomerVisitRecord salesCustomerVisitRecord);

    /**
     * 修改销售客户拜访记录
     * 
     * @param salesCustomerVisitRecord 销售客户拜访记录
     * @return 结果
     */
     int updateSalesCustomerVisitRecord(SalesCustomerVisitRecord salesCustomerVisitRecord);

    /**
     * 批量删除销售客户拜访记录
     * 
     * @param ids 需要删除的销售客户拜访记录主键集合
     * @return 结果
     */
     int deleteSalesCustomerVisitRecordByIds(Long[] ids);

    /**
     * 删除销售客户拜访记录信息
     * 
     * @param id 销售客户拜访记录主键
     * @return 结果
     */
     int deleteSalesCustomerVisitRecordById(Long id);
}
