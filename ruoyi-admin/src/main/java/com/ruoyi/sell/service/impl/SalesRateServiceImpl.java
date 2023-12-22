package com.ruoyi.sell.service.impl;

import java.util.List;

import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.sell.domain.SalesRateWrapper;
import com.ruoyi.sell.service.ICustomerService;
import com.ruoyi.sell.service.ISalesOrderService;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import com.ruoyi.sell.mapper.SalesRateMapper;
import com.ruoyi.sell.domain.SalesRate;
import com.ruoyi.sell.service.ISalesRateService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 销售评分Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-17
 */
@Service
public class SalesRateServiceImpl implements ISalesRateService {
    @Resource
    private SalesRateMapper salesRateMapper;

    @Resource
    private ISalesOrderService salesOrderService;

    @Resource
    private ICompanyService companyService;

    @Resource
    private ISysUserService sysUserService;

    @Override
    public SalesRateWrapper wrapper(SalesRate salesOrder) {
        SalesRateWrapper wrapper = new SalesRateWrapper();
        wrapper.copySource(salesOrder);
        wrapper.setSalesOrderInfo(salesOrderService.wrapper(salesOrderService.selectSalesOrderById(wrapper.getSalesId())));
        wrapper.setCustomerInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getCustomerId())));
        wrapper.setEvaluateInfo(sysUserService.selectUserById(wrapper.getEvaluateUserId()));
        return wrapper;
    }

    /**
     * 查询销售评分
     * 
     * @param id 销售评分主键
     * @return 销售评分
     */
    @Override
    public SalesRate selectSalesRateById(Long id) {
        return salesRateMapper.selectSalesRateById(id);
    }

    /**
     * 查询销售评分列表
     * 
     * @param salesRate 销售评分
     * @return 销售评分
     */
    @Override
    public List<SalesRate> selectSalesRateList(SalesRate salesRate) {
        return salesRateMapper.selectSalesRateList(salesRate);
    }


    /**
     * 查询销售评分列表
     *
     * @param  ids
     * @return 销售评分集合
     */
    @Override
    public List<SalesRate> selectSalesRateListByIds(Long[] ids){
        return salesRateMapper.selectSalesRateListByIds(ids);
    }

    /**
     * 新增销售评分
     * 
     * @param salesRate 销售评分
     * @return 结果
     */
    @Override
    public SalesRate insertSalesRate(SalesRate salesRate) {
        salesRate.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesRate.setCreateTime(DateUtils.getNowDate());
        salesRate.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesRate.setUpdateTime(DateUtils.getNowDate());
        salesRateMapper.insertSalesRate(salesRate);
        return salesRate;
    }

    /**
     * 修改销售评分
     * 
     * @param salesRate 销售评分
     * @return 结果
     */
    @Override
    public SalesRate updateSalesRate(SalesRate salesRate) {
        salesRate.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesRate.setUpdateTime(DateUtils.getNowDate());
        salesRateMapper.updateSalesRate(salesRate);
        return salesRate;
    }

    /**
     * 批量删除销售评分
     * 
     * @param ids 需要删除的销售评分主键
     * @return 结果
     */
    @Override
    public int deleteSalesRateByIds(Long[] ids) {
        return salesRateMapper.deleteSalesRateByIds(ids);
    }

    /**
     * 删除销售评分信息
     * 
     * @param id 销售评分主键
     * @return 结果
     */
    @Override
    public int deleteSalesRateById(Long id) {
        return salesRateMapper.deleteSalesRateById(id);
    }
}
