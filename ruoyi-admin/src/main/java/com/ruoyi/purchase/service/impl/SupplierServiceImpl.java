package com.ruoyi.purchase.service.impl;

import java.util.List;

import com.ruoyi.basic.service.IAppendixService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.purchase.domain.SupplierWrapper;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import com.ruoyi.purchase.mapper.SupplierMapper;
import com.ruoyi.purchase.domain.Supplier;
import com.ruoyi.purchase.service.ISupplierService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 供应商Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-07
 */
@Service
public class SupplierServiceImpl implements ISupplierService {
    @Resource
    private SupplierMapper supplierMapper;

    @Resource
    private IAppendixService appendixService;

    @Resource
    private ISysUserService userService;


    @Override
    public SupplierWrapper wrapper(Supplier supplier) {
        SupplierWrapper wrapper = appendixService.wrapper(supplier, new SupplierWrapper());
        userService.selectUserById(wrapper.getPrincipal());
        wrapper.setPrincipalInfo(userService.selectUserById(wrapper.getPrincipal()));
        return wrapper;
    }

    /**
     * 查询供应商
     * 
     * @param id 供应商主键
     * @return 供应商
     */
    @Override
    public Supplier selectSupplierById(Long id) {
        return supplierMapper.selectSupplierById(id);
    }

    /**
     * 查询供应商列表
     * 
     * @param supplier 供应商
     * @return 供应商
     */
    @Override
    public List<Supplier> selectSupplierList(Supplier supplier) {
        return supplierMapper.selectSupplierList(supplier);
    }

    /**
     * 新增供应商
     * 
     * @param supplier 供应商
     * @return 结果
     */
    @Override
    public SupplierWrapper insertSupplier(SupplierWrapper supplier) {
        supplier.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        supplier.setCreateTime(DateUtils.getNowDate());
        supplier.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        supplier.setUpdateTime(DateUtils.getNowDate());
        supplierMapper.insertSupplier(supplier);
        appendixService.insertAppendixList(supplier);
        return supplier;
    }

    /**
     * 修改供应商
     * 
     * @param supplier 供应商
     * @return 结果
     */
    @Override
    public SupplierWrapper updateSupplier(SupplierWrapper supplier) {
        supplier.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        supplier.setUpdateTime(DateUtils.getNowDate());
        supplierMapper.updateSupplier(supplier);
        appendixService.updateAppendixList(supplier);
        return supplier;
    }

    /**
     * 批量删除供应商
     * 
     * @param ids 需要删除的供应商主键
     * @return 结果
     */
    @Override
    public int deleteSupplierByIds(Long[] ids) {
        for (Long id : ids) {
            appendixService.deleteAppendixList(wrapper(selectSupplierById(id)));
        }
        return supplierMapper.deleteSupplierByIds(ids);
    }

    /**
     * 删除供应商信息
     * 
     * @param id 供应商主键
     * @return 结果
     */
    @Override
    public int deleteSupplierById(Long id) {
        appendixService.deleteAppendixList(wrapper(selectSupplierById(id)));
        return supplierMapper.deleteSupplierById(id);
    }
}
