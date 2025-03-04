package com.ruoyi.purchase.service;

import java.util.List;
import com.ruoyi.purchase.domain.Supplier;

/**
 * 供应商管理Service接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface ISupplierService {
    /**
     * 查询供应商管理
     * 
     * @param id 供应商管理主键
     * @return 供应商管理
     */
    Supplier selectSupplierById(Long id);

    /**
     * 查询供应商管理列表
     * 
     * @param supplier 供应商管理
     * @return 供应商管理集合
     */
    List<Supplier> selectSupplierList(Supplier supplier);

    /**
     * 新增供应商管理
     * 
     * @param supplier 供应商管理
     * @return 结果
     */
    int insertSupplier(Supplier supplier);

    /**
     * 批量新增供应商管理
     *
     * @param supplierList 供应商管理集合
     * @return 结果
     */
    int insertSupplierBatch(List<Supplier> supplierList);

    /**
     * 修改供应商管理
     * 
     * @param supplier 供应商管理
     * @return 结果
     */
    int updateSupplier(Supplier supplier);

    /**
     * 批量修改供应商管理
     * 
     * @param supplierList 供应商管理集合
     * @return 结果
     */
    int updateSupplierBatch(List<Supplier> supplierList);

    /**
     * 批量删除供应商管理
     * 
     * @param ids 需要删除的供应商管理主键集合
     * @return 结果
     */
    int deleteSupplierByIds(Long[] ids);

    /**
     * 删除供应商管理信息
     * 
     * @param id 供应商管理主键
     * @return 结果
     */
    int deleteSupplierById(Long id);
}
