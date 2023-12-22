package com.ruoyi.sell.service.impl;

import java.util.List;
import java.util.Objects;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.sell.domain.SalesOrderDetailWrapper;
import com.ruoyi.sell.service.ISalesOrderService;
import com.ruoyi.transport.service.IContainerService;
import com.ruoyi.transport.service.IShipPackageService;
import org.springframework.stereotype.Service;
import com.ruoyi.sell.mapper.SalesOrderDetailMapper;
import com.ruoyi.sell.domain.SalesOrderDetail;
import com.ruoyi.sell.service.ISalesOrderDetailService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 销售订单详情Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-22
 */
@Service
public class SalesOrderDetailServiceImpl implements ISalesOrderDetailService {
    @Resource
    private SalesOrderDetailMapper salesOrderDetailMapper;

    @Resource
    private ISalesOrderService salesOrderService;

    @Resource
    private IContainerService containerService;

    @Override
    public SalesOrderDetailWrapper wrapper(SalesOrderDetail salesOrder) {
        SalesOrderDetailWrapper wrapper = new SalesOrderDetailWrapper();
        wrapper.copySource(salesOrder);
        if (Objects.nonNull(wrapper.getSalesOrderId())) {
            wrapper.setSalesOrderInfo(salesOrderService.wrapper(salesOrderService.selectSalesOrderById(wrapper.getSalesOrderId())));
        }
        if (Objects.nonNull(wrapper.getShipPackageId())) {
            wrapper.setShipPackageInfo(containerService.wrapper(containerService.selectContainerById(wrapper.getShipPackageId())));
        }
        return wrapper;
    }

    /**
     * 查询销售订单详情
     * 
     * @param id 销售订单详情主键
     * @return 销售订单详情
     */
    @Override
    public SalesOrderDetail selectSalesOrderDetailById(Long id) {
        return salesOrderDetailMapper.selectSalesOrderDetailById(id);
    }

    /**
     * 查询销售订单详情列表
     * 
     * @param salesOrderDetail 销售订单详情
     * @return 销售订单详情
     */
    @Override
    public List<SalesOrderDetail> selectSalesOrderDetailList(SalesOrderDetail salesOrderDetail) {
        return salesOrderDetailMapper.selectSalesOrderDetailList(salesOrderDetail);
    }


    /**
     * 查询销售订单详情列表
     *
     * @param  ids
     * @return 销售订单详情集合
     */
    @Override
    public List<SalesOrderDetail> selectSalesOrderDetailListByIds(Long[] ids){
        return salesOrderDetailMapper.selectSalesOrderDetailListByIds(ids);
    }

    /**
     * 新增销售订单详情
     * 
     * @param salesOrderDetail 销售订单详情
     * @return 结果
     */
    @Override
    public SalesOrderDetail insertSalesOrderDetail(SalesOrderDetail salesOrderDetail) {
        salesOrderDetail.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesOrderDetail.setCreateTime(DateUtils.getNowDate());
        salesOrderDetail.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesOrderDetail.setUpdateTime(DateUtils.getNowDate());
        salesOrderDetailMapper.insertSalesOrderDetail(salesOrderDetail);
        return salesOrderDetail;
    }

    /**
     * 修改销售订单详情
     * 
     * @param salesOrderDetail 销售订单详情
     * @return 结果
     */
    @Override
    public SalesOrderDetail updateSalesOrderDetail(SalesOrderDetail salesOrderDetail) {
        salesOrderDetail.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesOrderDetail.setUpdateTime(DateUtils.getNowDate());
        salesOrderDetailMapper.updateSalesOrderDetail(salesOrderDetail);
        return salesOrderDetail;
    }

    /**
     * 批量删除销售订单详情
     * 
     * @param ids 需要删除的销售订单详情主键
     * @return 结果
     */
    @Override
    public int deleteSalesOrderDetailByIds(Long[] ids) {
        return salesOrderDetailMapper.deleteSalesOrderDetailByIds(ids);
    }

    /**
     * 删除销售订单详情信息
     * 
     * @param id 销售订单详情主键
     * @return 结果
     */
    @Override
    public int deleteSalesOrderDetailById(Long id) {
        return salesOrderDetailMapper.deleteSalesOrderDetailById(id);
    }
}
