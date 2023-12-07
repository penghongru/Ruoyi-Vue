package com.ruoyi.purchase.service;

import java.util.List;
import com.ruoyi.purchase.domain.Supplier;
import com.ruoyi.purchase.domain.SupplierWrapper;

/**
 * 供应商Service接口
 * 
 * @author hongru
 * @date 2023-12-07
 */
public interface ISupplierService {
    SupplierWrapper wrapper(Supplier supplier);

    /**
     * 查询供应商
     * 
     * @param id 供应商主键
     * @return 供应商
     */
     Supplier selectSupplierById(Long id);

    /**
     * 查询供应商列表
     * 
     * @param supplier 供应商
     * @return 供应商集合
     */
     List<Supplier> selectSupplierList(Supplier supplier);

    /**
     * 新增供应商
     * 
     * @param supplier 供应商
     * @return 结果
     */
    SupplierWrapper insertSupplier(SupplierWrapper supplier);

    /**
     * 修改供应商
     * 
     * @param supplier 供应商
     * @return 结果
     */
    SupplierWrapper updateSupplier(SupplierWrapper supplier);

    /**
     * 批量删除供应商
     * 
     * @param ids 需要删除的供应商主键集合
     * @return 结果
     */
     int deleteSupplierByIds(Long[] ids);

    /**
     * 删除供应商信息
     * 
     * @param id 供应商主键
     * @return 结果
     */
     int deleteSupplierById(Long id);
}
