package com.ruoyi.relation.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.relation.mapper.SalesCustomerVisitRecordMapper;
import com.ruoyi.relation.domain.SalesCustomerVisitRecord;
import com.ruoyi.relation.service.ISalesCustomerVisitRecordService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 销售客户拜访记录Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-01
 */
@Service
public class SalesCustomerVisitRecordServiceImpl implements ISalesCustomerVisitRecordService {
    @Resource
    private SalesCustomerVisitRecordMapper salesCustomerVisitRecordMapper;

    /**
     * 查询销售客户拜访记录
     * 
     * @param id 销售客户拜访记录主键
     * @return 销售客户拜访记录
     */
    @Override
    public SalesCustomerVisitRecord selectSalesCustomerVisitRecordById(Long id) {
        return salesCustomerVisitRecordMapper.selectSalesCustomerVisitRecordById(id);
    }

    /**
     * 查询销售客户拜访记录列表
     * 
     * @param salesCustomerVisitRecord 销售客户拜访记录
     * @return 销售客户拜访记录
     */
    @Override
    public List<SalesCustomerVisitRecord> selectSalesCustomerVisitRecordList(SalesCustomerVisitRecord salesCustomerVisitRecord) {
        return salesCustomerVisitRecordMapper.selectSalesCustomerVisitRecordList(salesCustomerVisitRecord);
    }

    /**
     * 新增销售客户拜访记录
     * 
     * @param salesCustomerVisitRecord 销售客户拜访记录
     * @return 结果
     */
    @Override
    public int insertSalesCustomerVisitRecord(SalesCustomerVisitRecord salesCustomerVisitRecord) {
        salesCustomerVisitRecord.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesCustomerVisitRecord.setCreateTime(DateUtils.getNowDate());
        salesCustomerVisitRecord.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesCustomerVisitRecord.setUpdateTime(DateUtils.getNowDate());
        return salesCustomerVisitRecordMapper.insertSalesCustomerVisitRecord(salesCustomerVisitRecord);
    }

    /**
     * 修改销售客户拜访记录
     * 
     * @param salesCustomerVisitRecord 销售客户拜访记录
     * @return 结果
     */
    @Override
    public int updateSalesCustomerVisitRecord(SalesCustomerVisitRecord salesCustomerVisitRecord) {
        salesCustomerVisitRecord.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesCustomerVisitRecord.setUpdateTime(DateUtils.getNowDate());
        return salesCustomerVisitRecordMapper.updateSalesCustomerVisitRecord(salesCustomerVisitRecord);
    }

    /**
     * 批量删除销售客户拜访记录
     * 
     * @param ids 需要删除的销售客户拜访记录主键
     * @return 结果
     */
    @Override
    public int deleteSalesCustomerVisitRecordByIds(Long[] ids) {
        return salesCustomerVisitRecordMapper.deleteSalesCustomerVisitRecordByIds(ids);
    }

    /**
     * 删除销售客户拜访记录信息
     * 
     * @param id 销售客户拜访记录主键
     * @return 结果
     */
    @Override
    public int deleteSalesCustomerVisitRecordById(Long id) {
        return salesCustomerVisitRecordMapper.deleteSalesCustomerVisitRecordById(id);
    }
}
