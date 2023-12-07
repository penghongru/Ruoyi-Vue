package com.ruoyi.purchase.mapper;

import java.util.List;
import com.ruoyi.purchase.domain.SupplierVisitRecord;

/**
 * 供应商拜访记录Mapper接口
 * 
 * @author hongru
 * @date 2023-12-08
 */
public interface SupplierVisitRecordMapper {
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
     int insertSupplierVisitRecord(SupplierVisitRecord supplierVisitRecord);

    /**
     * 修改供应商拜访记录
     * 
     * @param supplierVisitRecord 供应商拜访记录
     * @return 结果
     */
     int updateSupplierVisitRecord(SupplierVisitRecord supplierVisitRecord);

    /**
     * 删除供应商拜访记录
     * 
     * @param id 供应商拜访记录主键
     * @return 结果
     */
     int deleteSupplierVisitRecordById(Long id);

    /**
     * 批量删除供应商拜访记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteSupplierVisitRecordByIds(Long[] ids);
}
