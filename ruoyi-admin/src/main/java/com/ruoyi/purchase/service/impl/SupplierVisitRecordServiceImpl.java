package com.ruoyi.purchase.service.impl;

import java.util.List;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.purchase.domain.SupplierVisitRecordWrapper;
import com.ruoyi.purchase.service.ISupplierService;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import com.ruoyi.purchase.mapper.SupplierVisitRecordMapper;
import com.ruoyi.purchase.domain.SupplierVisitRecord;
import com.ruoyi.purchase.service.ISupplierVisitRecordService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 供应商拜访记录Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-08
 */
@Service
public class SupplierVisitRecordServiceImpl implements ISupplierVisitRecordService {
    @Resource
    private SupplierVisitRecordMapper supplierVisitRecordMapper;

    @Resource
    private ISupplierService supplierService;

    @Resource
    private ISysUserService userService;


    @Override
    public SupplierVisitRecordWrapper wrapper(SupplierVisitRecord supplierVisitRecord) {
        SupplierVisitRecordWrapper wrapper = new SupplierVisitRecordWrapper();
        wrapper.copySource(supplierVisitRecord);
        wrapper.setPrincipalInfo(userService.selectUserById(wrapper.getPrincipal()));
        wrapper.setSupplierInfo(supplierService.selectSupplierById(wrapper.getSupplierId()));
        return wrapper;
    }

    /**
     * 查询供应商拜访记录
     * 
     * @param id 供应商拜访记录主键
     * @return 供应商拜访记录
     */
    @Override
    public SupplierVisitRecord selectSupplierVisitRecordById(Long id) {
        return supplierVisitRecordMapper.selectSupplierVisitRecordById(id);
    }

    /**
     * 查询供应商拜访记录列表
     * 
     * @param supplierVisitRecord 供应商拜访记录
     * @return 供应商拜访记录
     */
    @Override
    public List<SupplierVisitRecord> selectSupplierVisitRecordList(SupplierVisitRecord supplierVisitRecord) {
        return supplierVisitRecordMapper.selectSupplierVisitRecordList(supplierVisitRecord);
    }

    /**
     * 新增供应商拜访记录
     * 
     * @param supplierVisitRecord 供应商拜访记录
     * @return 结果
     */
    @Override
    public SupplierVisitRecord insertSupplierVisitRecord(SupplierVisitRecord supplierVisitRecord) {
        supplierVisitRecord.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        supplierVisitRecord.setCreateTime(DateUtils.getNowDate());
        supplierVisitRecord.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        supplierVisitRecord.setUpdateTime(DateUtils.getNowDate());
        supplierVisitRecordMapper.insertSupplierVisitRecord(supplierVisitRecord);
        return supplierVisitRecord;
    }

    /**
     * 修改供应商拜访记录
     * 
     * @param supplierVisitRecord 供应商拜访记录
     * @return 结果
     */
    @Override
    public SupplierVisitRecord updateSupplierVisitRecord(SupplierVisitRecord supplierVisitRecord) {
        supplierVisitRecord.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        supplierVisitRecord.setUpdateTime(DateUtils.getNowDate());
        supplierVisitRecordMapper.updateSupplierVisitRecord(supplierVisitRecord);
        return supplierVisitRecord;
    }

    /**
     * 批量删除供应商拜访记录
     * 
     * @param ids 需要删除的供应商拜访记录主键
     * @return 结果
     */
    @Override
    public int deleteSupplierVisitRecordByIds(Long[] ids) {
        return supplierVisitRecordMapper.deleteSupplierVisitRecordByIds(ids);
    }

    /**
     * 删除供应商拜访记录信息
     * 
     * @param id 供应商拜访记录主键
     * @return 结果
     */
    @Override
    public int deleteSupplierVisitRecordById(Long id) {
        return supplierVisitRecordMapper.deleteSupplierVisitRecordById(id);
    }
}
