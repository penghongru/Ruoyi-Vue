package com.ruoyi.purchase.service;

import java.util.List;
import com.ruoyi.purchase.domain.SupplierVisitRecord;
import com.ruoyi.purchase.domain.SupplierVisitRecordWrapper;

/**
 * 供应商拜访记录Service接口
 * 
 * @author hongru
 * @date 2023-12-08
 */
public interface ISupplierVisitRecordService {
    SupplierVisitRecordWrapper wrapper(SupplierVisitRecord supplierVisitRecord);

    /**
     * 查询供应商拜访记录
     * 
     * @param id 供应商拜访记录主键
     * @return 供应商拜访记录
     */
     SupplierVisitRecord selectSupplierVisitRecordById(Long id);

    /**
     * 查询供应商拜访记录列表
     * 
     * @param supplierVisitRecord 供应商拜访记录
     * @return 供应商拜访记录集合
     */
     List<SupplierVisitRecord> selectSupplierVisitRecordList(SupplierVisitRecord supplierVisitRecord);

    /**
     * 新增供应商拜访记录
     * 
     * @param supplierVisitRecord 供应商拜访记录
     * @return 结果
     */
     SupplierVisitRecord insertSupplierVisitRecord(SupplierVisitRecord supplierVisitRecord);

    /**
     * 修改供应商拜访记录
     * 
     * @param supplierVisitRecord 供应商拜访记录
     * @return 结果
     */
     SupplierVisitRecord updateSupplierVisitRecord(SupplierVisitRecord supplierVisitRecord);

    /**
     * 批量删除供应商拜访记录
     * 
     * @param ids 需要删除的供应商拜访记录主键集合
     * @return 结果
     */
     int deleteSupplierVisitRecordByIds(Long[] ids);

    /**
     * 删除供应商拜访记录信息
     * 
     * @param id 供应商拜访记录主键
     * @return 结果
     */
     int deleteSupplierVisitRecordById(Long id);
}
