package com.ruoyi.relation.mapper;

import java.util.List;
import com.ruoyi.relation.domain.SalesCustomerVisitRecord;

/**
 * 销售客户拜访记录Mapper接口
 * 
 * @author hongru
 * @date 2023-12-01
 */
public interface SalesCustomerVisitRecordMapper {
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
     * 删除销售客户拜访记录
     * 
     * @param id 销售客户拜访记录主键
     * @return 结果
     */
     int deleteSalesCustomerVisitRecordById(Long id);

    /**
     * 批量删除销售客户拜访记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteSalesCustomerVisitRecordByIds(Long[] ids);
}
