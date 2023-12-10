package com.ruoyi.sell.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.sell.domain.CustomerVisitRecordWrapper;
import com.ruoyi.sell.service.ICustomerService;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import com.ruoyi.sell.mapper.CustomerVisitRecordMapper;
import com.ruoyi.sell.domain.CustomerVisitRecord;
import com.ruoyi.sell.service.ICustomerVisitRecordService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 销售客户拜访记录Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-10
 */
@Service
public class CustomerVisitRecordServiceImpl implements ICustomerVisitRecordService {
    @Resource
    private CustomerVisitRecordMapper customerVisitRecordMapper;

    @Resource
    private ICustomerService customerService;

    @Resource
    private ISysUserService userService;


    @Override
    public CustomerVisitRecordWrapper wrapper(CustomerVisitRecord supplierVisitRecord) {
        CustomerVisitRecordWrapper wrapper = new CustomerVisitRecordWrapper();
        wrapper.copySource(supplierVisitRecord);
        wrapper.setPrincipalInfo(userService.selectUserById(wrapper.getPrincipal()));
        wrapper.setCustomerInfo(customerService.wrapper(customerService.selectCustomerById(wrapper.getCustomerId())));
        return wrapper;
    }

    /**
     * 查询销售客户拜访记录
     * 
     * @param id 销售客户拜访记录主键
     * @return 销售客户拜访记录
     */
    @Override
    public CustomerVisitRecord selectCustomerVisitRecordById(Long id) {
        return customerVisitRecordMapper.selectCustomerVisitRecordById(id);
    }

    /**
     * 查询销售客户拜访记录列表
     * 
     * @param customerVisitRecord 销售客户拜访记录
     * @return 销售客户拜访记录
     */
    @Override
    public List<CustomerVisitRecord> selectCustomerVisitRecordList(CustomerVisitRecord customerVisitRecord) {
        return customerVisitRecordMapper.selectCustomerVisitRecordList(customerVisitRecord);
    }

    /**
     * 新增销售客户拜访记录
     * 
     * @param customerVisitRecord 销售客户拜访记录
     * @return 结果
     */
    @Override
    public CustomerVisitRecord insertCustomerVisitRecord(CustomerVisitRecord customerVisitRecord) {
        customerVisitRecord.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        customerVisitRecord.setCreateTime(DateUtils.getNowDate());
        customerVisitRecord.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        customerVisitRecord.setUpdateTime(DateUtils.getNowDate());
        customerVisitRecordMapper.insertCustomerVisitRecord(customerVisitRecord);
        return customerVisitRecord;
    }

    /**
     * 修改销售客户拜访记录
     * 
     * @param customerVisitRecord 销售客户拜访记录
     * @return 结果
     */
    @Override
    public CustomerVisitRecord updateCustomerVisitRecord(CustomerVisitRecord customerVisitRecord) {
        customerVisitRecord.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        customerVisitRecord.setUpdateTime(DateUtils.getNowDate());
        customerVisitRecordMapper.updateCustomerVisitRecord(customerVisitRecord);
        return customerVisitRecord;
    }

    /**
     * 批量删除销售客户拜访记录
     * 
     * @param ids 需要删除的销售客户拜访记录主键
     * @return 结果
     */
    @Override
    public int deleteCustomerVisitRecordByIds(Long[] ids) {
        return customerVisitRecordMapper.deleteCustomerVisitRecordByIds(ids);
    }

    /**
     * 删除销售客户拜访记录信息
     * 
     * @param id 销售客户拜访记录主键
     * @return 结果
     */
    @Override
    public int deleteCustomerVisitRecordById(Long id) {
        return customerVisitRecordMapper.deleteCustomerVisitRecordById(id);
    }
}
