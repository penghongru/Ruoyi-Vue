package com.ruoyi.relation.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.relation.mapper.SupplierVisitRecordMapper;
import com.ruoyi.relation.domain.SupplierVisitRecord;
import com.ruoyi.relation.service.ISupplierVisitRecordService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 供应商拜访记录Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-01
 */
@Service
public class SupplierVisitRecordServiceImpl implements ISupplierVisitRecordService {
    @Resource
    private SupplierVisitRecordMapper supplierVisitRecordMapper;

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
    public int insertSupplierVisitRecord(SupplierVisitRecord supplierVisitRecord) {
        supplierVisitRecord.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        supplierVisitRecord.setCreateTime(DateUtils.getNowDate());
        supplierVisitRecord.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        supplierVisitRecord.setUpdateTime(DateUtils.getNowDate());
        return supplierVisitRecordMapper.insertSupplierVisitRecord(supplierVisitRecord);
    }

    /**
     * 修改供应商拜访记录
     * 
     * @param supplierVisitRecord 供应商拜访记录
     * @return 结果
     */
    @Override
    public int updateSupplierVisitRecord(SupplierVisitRecord supplierVisitRecord) {
        supplierVisitRecord.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        supplierVisitRecord.setUpdateTime(DateUtils.getNowDate());
        return supplierVisitRecordMapper.updateSupplierVisitRecord(supplierVisitRecord);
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
